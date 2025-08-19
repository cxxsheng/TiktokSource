package com.bytedance.bdp.app.miniapp.pkg.app;

import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MetaInvalidEvent extends ErrorCodeEvent {
    public final MiniAppMetaInfo metaInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaInvalidEvent(MiniAppMetaInfo metaInfo, ErrorCode errorCode, String eventMsg, Throwable th) {
        super(errorCode, eventMsg, th, null);
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
        this.metaInfo = metaInfo;
    }
}
