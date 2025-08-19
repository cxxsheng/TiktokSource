package com.bytedance.bdp.app.miniapp.render.renderer.base.constant;

/* loaded from: classes4.dex */
public enum RenderType {
    WEB(0, "webview", "web"),
    ANNIE(2, "annie", "annie");

    public final int id;
    public final String reportName;
    public final String typeName;

    public final int getId() {
        return this.id;
    }

    public final String getReportName() {
        return this.reportName;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    RenderType(int i, String str, String str2) {
        this.id = i;
        this.typeName = str;
        this.reportName = str2;
    }
}
