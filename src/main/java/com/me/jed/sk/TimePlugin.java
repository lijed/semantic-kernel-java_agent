package com.me.jed.sk;

import com.microsoft.semantickernel.semanticfunctions.annotations.DefineKernelFunction;
import com.microsoft.semantickernel.semanticfunctions.annotations.KernelFunctionParameter;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class TimePlugin {

    @DefineKernelFunction(name = "now", description = "Gets the current date and time in the given time zone")
    public String now(
            @KernelFunctionParameter(name = "zone", description = "IANA time zone id, e.g. Asia/Shanghai", defaultValue = "Asia/Shanghai")
            String zone) {
        return LocalDateTime.now(ZoneId.of(zone)).toString();
    }
}
