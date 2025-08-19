package com.bytedance.salamander.anniex;

/* loaded from: classes26.dex */
public enum SLEndToEndStage {
    Begin(0),
    LoadContainerFail(1),
    LoadTemplateStart(2),
    LoadTemplateFail(3),
    LoadTemplateEnd(4),
    LoadEngineFail(5),
    LoadFail(6),
    LoadSuccess(7),
    DataUpdate(8);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    SLEndToEndStage(long j) {
        this.value = j;
    }
}
