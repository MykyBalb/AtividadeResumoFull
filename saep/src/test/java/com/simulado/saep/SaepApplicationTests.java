package com.simulado.saep;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.simulado.saep.controller.StudentController;
import com.simulado.saep.model.Student;
import com.simulado.saep.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
class SaepApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private StudentRepository studentRepository;

	private Student studentMock;

	@Autowired
	private ObjectMapper objectMapper;

	@BeforeEach
	void setup() {
		studentMock = new Student();
		studentMock.setId(1L);
		studentMock.setName("Gallo");
		studentMock.setAge(18);
		studentMock.setEmail("gallinho@gmail.com");
		studentMock.setRegistered(true);
	}

	@Test
	void testCreateStudent() throws Exception {
		when(studentRepository.save(any(Student.class))).thenReturn(studentMock);

		mockMvc.perform(post("/api/school")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(studentMock)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Gallo"));
	}

	@Test
	void testFindAllStudents() throws Exception {
		List<Student> students = Arrays.asList(studentMock);
		when(studentRepository.findAll()).thenReturn(students);

		mockMvc.perform(get("/api/school"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("Gallo"));
	}

	@Test
	void testFindById() throws Exception {
		when(studentRepository.findById(1L)).thenReturn(Optional.of(studentMock));

		mockMvc.perform(get("/api/school/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Gallo"));
	}

	@Test
	void testUpdateStudent() throws Exception {
		Student updatedStudent = new Student();
		updatedStudent.setName("Gallo Atualizado");
		updatedStudent.setAge(19);
		updatedStudent.setEmail("gallinhoatualizado@gmail.com");
		updatedStudent.setRegistered(false);

		when(studentRepository.findById(1L)).thenReturn(Optional.of(studentMock));
		when(studentRepository.save(any(Student.class))).thenReturn(updatedStudent);

		mockMvc.perform(put("/api/school/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(updatedStudent)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Gallo Atualizado"))
				.andExpect(jsonPath("$.age").value(19));
	}

	@Test
	void testDeleteStudent() throws Exception {
		doNothing().when(studentRepository).deleteById(1L);

		mockMvc.perform(delete("/api/school/1"))
				.andExpect(status().isOk());
	}
}