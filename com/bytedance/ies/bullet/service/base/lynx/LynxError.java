package com.bytedance.ies.bullet.service.base.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxError {
    public final int code;
    public final String msg;
    public String templateFilePath;
    public String templateLoadFrom = "unknown";

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getTemplateFilePath() {
        return this.templateFilePath;
    }

    public final String getTemplateLoadFrom() {
        return this.templateLoadFrom;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"code\": ");
        sb.append(this.code);
        sb.append(",\"msg\": ");
        String str = this.msg;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", \"templateLoadFrom\": ");
        sb.append(this.templateLoadFrom);
        sb.append(", \"templateFilePath\":");
        String str3 = this.templateFilePath;
        if (str3 != null) {
            str2 = str3;
        }
        sb.append(str2);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public final void setTemplateFilePath(String str) {
        this.templateFilePath = str;
    }

    public final void setTemplateLoadFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.templateLoadFrom = str;
    }

    public LynxError(String str, int i) {
        this.msg = str;
        this.code = i;
    }
}
