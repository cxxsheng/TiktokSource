package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ReadFileEntity$Result extends BaseResult {
    public Object LIZIZ;
    public String LIZJ;

    public final Object getData() {
        return this.LIZIZ;
    }

    public final String getErrParam() {
        return this.LIZJ;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(type=");
        sb.append(this.type);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", errParam=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setData(Object obj) {
        this.LIZIZ = obj;
    }

    public final void setErrParam(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadFileEntity$Result(ResultType type) {
        super(type);
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZJ = "";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReadFileEntity$Result(ResultType type, Object data) {
        this(type);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = data;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReadFileEntity$Result(ResultType type, Object obj, String errParam) {
        this(type);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errParam, "errParam");
        this.LIZIZ = obj;
        this.LIZJ = errParam;
    }
}
