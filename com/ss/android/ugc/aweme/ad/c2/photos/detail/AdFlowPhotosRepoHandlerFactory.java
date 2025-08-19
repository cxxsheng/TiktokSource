package com.ss.android.ugc.aweme.ad.c2.photos.detail;

import X.C1068860doP;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowDataRepoHandlerFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFlowPhotosRepoHandlerFactory implements IFlowDataRepoHandlerFactory {
    public static AdFlowPhotosRepoHandlerFactory LIZJ() {
        return new AdFlowPhotosRepoHandlerFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowDataRepoHandlerFactory
    public final void LIZ(C1068860doP pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowDataRepoHandlerFactory
    public final AdFlowPhotosRepoHandler LIZIZ(C1068860doP pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        return new AdFlowPhotosRepoHandler(pageData);
    }
}
