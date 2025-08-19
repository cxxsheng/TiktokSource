package com.lynx.tasm.performance;

import com.lynx.react.bridge.JavaOnlyMap;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class TimingOption {
    public final String pipelineOrigin;
    public final HashMap<String, Long> timingInfo = new HashMap<>();

    public JavaOnlyMap toJavaOnlyMap() {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("pipelineOrigin", this.pipelineOrigin);
        javaOnlyMap.putMap("timestampMap", JavaOnlyMap.from(this.timingInfo));
        return javaOnlyMap;
    }

    public TimingOption(String str) {
        this.pipelineOrigin = str;
    }

    public void setTiming(String str, long j) {
        this.timingInfo.put(str, Long.valueOf(j * 1000));
    }
}
