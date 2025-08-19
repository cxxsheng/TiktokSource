package com.tt.miniapp.report.usability.model;

/* loaded from: classes4.dex */
public enum DiagnoseType {
    BLANK("blank"),
    FEEDBACK("feedback"),
    NATIVE_DIAGNOSIS("egg"),
    PARTIAL_BLANK("partial_blank");

    public final String descriptor;

    @Override // java.lang.Enum
    public String toString() {
        return this.descriptor;
    }

    DiagnoseType(String str) {
        this.descriptor = str;
    }
}
