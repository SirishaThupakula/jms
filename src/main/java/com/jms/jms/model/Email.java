package com.jms.jms.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Email
{
    private String to;
    private String message;

    @Override
    public String toString() {
        return String.format("Email{to=%s, body=%s}", getTo(), getMessage());
    }

}
