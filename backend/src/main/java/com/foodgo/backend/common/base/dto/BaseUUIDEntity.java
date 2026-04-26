package com.foodgo.backend.common.base.dto;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.UUID;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;

@MappedSuperclass
@Getter
@Setter
@EqualsAndHashCode(of = "id")
public abstract class BaseUUIDEntity implements Serializable {
  @Id
  @UuidGenerator(style = UuidGenerator.Style.AUTO)
  @JdbcTypeCode(Types.VARCHAR)
  @Column(name = "id", updatable = false, nullable = false, length = 36)
  private UUID id;

  @Column(nullable = true)
  private Boolean isDeleted = false;
}
