package com.example.framework.dto.request;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskRequestDto {

    @NotNull
    private String title;

    private String description;

    @NotNull
    private Boolean completed;
}
