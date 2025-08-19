package com.tt.miniapp.lynx;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class StartUpParam {
    public final String containerType;
    public final boolean delay2LCP;
    public final String extra;
    public final String schema;
    public final String showLevel;
    public final String tag;
    public final String webviewId;

    public final String getContainerType() {
        return this.containerType;
    }

    public final boolean getDelay2LCP() {
        return this.delay2LCP;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShowLevel() {
        return this.showLevel;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getWebviewId() {
        return this.webviewId;
    }

    public StartUpParam(String str, String str2, String str3, String schema, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.tag = str;
        this.containerType = str2;
        this.showLevel = str3;
        this.schema = schema;
        this.webviewId = str4;
        this.extra = str5;
        this.delay2LCP = z;
    }
}
