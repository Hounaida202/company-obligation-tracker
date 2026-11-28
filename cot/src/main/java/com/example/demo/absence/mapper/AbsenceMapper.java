package com.example.demo.absence.mapper;

import com.example.demo.absence.dto.AbsenceDto;
import com.example.demo.absence.entity.Absence;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AbsenceMapper {
    AbsenceDto toDto(Absence absence);

    Absence toEntity(AbsenceDto dto);
}
