package com.bytedance.bpea.basics;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public final class CheckResult {
    public int code;
    public final Map<String, Object> extraMap;
    public boolean intercept;
    public String msg;
    public boolean needAbnormalHandler;

    public final int getCode() {
        return this.code;
    }

    public final Map<String, Object> getExtraMap$basics_release() {
        return this.extraMap;
    }

    public final boolean getIntercept() {
        return this.intercept;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean getNeedAbnormalHandler() {
        return this.needAbnormalHandler;
    }

    public CheckResult() {
        this(0, "");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckResult(code=");
        sb.append(this.code);
        sb.append(", msg='");
        sb.append(this.msg);
        sb.append("', needAbnormalHandler=");
        sb.append(this.needAbnormalHandler);
        sb.append(", intercept=");
        sb.append(this.intercept);
        sb.append(", extraMap=");
        sb.append(this.extraMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setIntercept(boolean z) {
        this.intercept = z;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setNeedAbnormalHandler(boolean z) {
        this.needAbnormalHandler = z;
    }

    public CheckResult(int i, String str) {
        this.code = i;
        this.msg = str;
        this.extraMap = new LinkedHashMap();
    }
}
