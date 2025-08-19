package com.bytedance.bdp.app.miniapp.se.contextservice.verify;

import X.C0JIY;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class FacialVerifyService extends ContextService<BdpAppContext> {
    public abstract void startFacialRecognitionVerify(String str, String str2, String str3, C0JIY c0jiy);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacialVerifyService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
