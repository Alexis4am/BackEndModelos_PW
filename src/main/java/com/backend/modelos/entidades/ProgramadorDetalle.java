package com.backend.modelos.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "PW_PROGRAMADOR_DETALLES")
@NoArgsConstructor
@AllArgsConstructor

public class ProgramadorDetalle {

    @Id
    @Column(name = "det_id")
    private Integer id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "det_programador_id")
    private Usuario usuario;

    @Column(name = "det_especialidad", length = 50)
    private String especialidad;

    @Column(name = "det_biografia_breve", columnDefinition = "TEXT")
    private String biografiaBreve;

    @Column(name = "det_telefono", length = 15)
    private String telefono;

    @Column(name = "det_link_linkedin", length = 512)
    private String linkLinkedin;

    @Column(name = "det_link_github", length = 512)
    private String linkGithub;

}
