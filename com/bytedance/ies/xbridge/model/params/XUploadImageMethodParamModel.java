package com.bytedance.ies.xbridge.model.params;

import X.C18Q0;
import com.bytedance.ies.xbridge.XReadableMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class XUploadImageMethodParamModel extends XBaseParamModel {
    public static final C18Q0 Companion = new C18Q0();
    public final String filePath;
    public XReadableMap header;
    public XReadableMap params;
    public final String url;

    @JvmStatic
    public static final XUploadImageMethodParamModel convert(XReadableMap xReadableMap) {
        Companion.getClass();
        return C18Q0.LIZ(xReadableMap);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final XReadableMap getHeader() {
        return this.header;
    }

    public final XReadableMap getParams() {
        return this.params;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setHeader(XReadableMap xReadableMap) {
        this.header = xReadableMap;
    }

    public final void setParams(XReadableMap xReadableMap) {
        this.params = xReadableMap;
    }

    public XUploadImageMethodParamModel(String url, String filePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.url = url;
        this.filePath = filePath;
    }
}
