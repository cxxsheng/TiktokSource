package com.bytedance.salamander.anniex;

/* loaded from: classes26.dex */
public enum SLEndToEndErrorCode {
    LoadContainerFail(0),
    LoadEngineFail(1),
    LoadTemplateFail(2),
    EngineRenderFail(3);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    SLEndToEndErrorCode(long j) {
        this.value = j;
    }
}
