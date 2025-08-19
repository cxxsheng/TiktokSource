package com.bytedance.im.core.internal.utils;

/* loaded from: classes37.dex */
public class ApiLoggerImpl extends ILogger {
    public final IMLogInternal LIZJ;

    public ApiLoggerImpl(IMLogInternal iMLogInternal) {
        this.LIZJ = iMLogInternal;
    }

    @Override // com.bytedance.im.core.internal.utils.ILogger
    public final void LIZ(Throwable th) {
        this.LIZJ.LIZLLL("imsdk", "EnumTypeAdapterFactory", th, Boolean.TRUE);
    }
}
