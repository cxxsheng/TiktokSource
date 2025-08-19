package com.ss.avframework.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public enum AudioDiagnosisLevel {
    AudioDiagnosisLevelNormal(0),
    AudioDiagnosisLevelLow(-1),
    AudioDiagnosisLevelHigh(-2);

    public final int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append("(");
        sb.append(this.value);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static AudioDiagnosisLevel fromId(int i) {
        for (AudioDiagnosisLevel audioDiagnosisLevel : values()) {
            if (audioDiagnosisLevel.value() == i) {
                return audioDiagnosisLevel;
            }
        }
        return AudioDiagnosisLevelNormal;
    }

    AudioDiagnosisLevel(int i) {
        this.value = i;
    }
}
