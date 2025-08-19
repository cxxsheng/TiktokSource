package com.ss.android.ugc.aweme.ad.c2.photos.detail;

import X.C1068860doP;
import X.C1072000dtT;
import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.PhotosPage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFlowPhotosPageComponentFactory implements IFlowPageComponentFactory {
    public static AdFlowPhotosPageComponentFactory LIZLLL() {
        return new AdFlowPhotosPageComponentFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final boolean LIZ(C1068860doP pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final List<PhotosPage> LIZIZ() {
        return C1072000dtT.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final InterfaceC1071980dtR LIZJ(InterfaceC1071960dtP pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return new AdFlowPhotosPageComponent(pageContext);
    }
}
