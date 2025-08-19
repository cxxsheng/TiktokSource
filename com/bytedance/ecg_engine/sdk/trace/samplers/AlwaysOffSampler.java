package com.bytedance.ecg_engine.sdk.trace.samplers;

import X.AbstractC2330931G5w;
import X.C1G5G;
import X.C1G62;
import X.C1G6L;
import X.InterfaceC2330831G5m;
import com.bytedance.ecg_engine.api.trace.SpanKind;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class AlwaysOffSampler implements InterfaceC2330831G5m {
    public static final /* synthetic */ AlwaysOffSampler[] $VALUES;
    public static final AlwaysOffSampler INSTANCE;

    @Override // X.InterfaceC2330831G5m
    public String getDescription() {
        return "AlwaysOffSampler";
    }

    @Override // java.lang.Enum
    public String toString() {
        return getDescription();
    }

    static {
        AlwaysOffSampler alwaysOffSampler = new AlwaysOffSampler();
        INSTANCE = alwaysOffSampler;
        $VALUES = new AlwaysOffSampler[]{alwaysOffSampler};
    }

    public static AlwaysOffSampler[] values() {
        return (AlwaysOffSampler[]) $VALUES.clone();
    }

    public static AlwaysOffSampler valueOf(String str) {
        return (AlwaysOffSampler) Enum.valueOf(AlwaysOffSampler.class, str);
    }

    @Override // X.InterfaceC2330831G5m
    public C1G6L shouldSample(C1G62 c1g62, String str, String str2, SpanKind spanKind, C1G5G c1g5g, List<Object> list) {
        return AbstractC2330931G5w.LIZIZ;
    }
}
