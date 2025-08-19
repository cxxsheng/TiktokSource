package com.bytedance.bdp.app.miniapp.business.security;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ImageDetectionService extends ContextService<BdpAppContext> {
    public abstract void uploadImageInfo(String str, String str2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDetectionService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
