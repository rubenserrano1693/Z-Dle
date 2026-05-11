package com.zdle.demo.entities.DTO;

import java.util.List;

import com.zdle.demo.entities.Characters;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DragonBallResponseDTO {

    private List<Characters> items;
    private MetaDTO meta;

    @Data
    public static class MetaDTO {
        private int totalItems;
        private int itemCount;
        private int itemsPerPage;
        private int totalPages;
        private int currentPage;
    }
}
