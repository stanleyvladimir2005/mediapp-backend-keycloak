package com.mitocode.serviceImpl;

import com.mitocode.model.ConsultExam;
import com.mitocode.repo.IConsultExamRepo;
import com.mitocode.service.IConsultExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsultExamServiceImpl implements IConsultExamService {

	private final IConsultExamRepo repo;
	
	@Override
	public List<ConsultExam> getExamsByConsult(Integer idConsulta) {
		return repo.getExamsByConsult(idConsulta);
	}
}