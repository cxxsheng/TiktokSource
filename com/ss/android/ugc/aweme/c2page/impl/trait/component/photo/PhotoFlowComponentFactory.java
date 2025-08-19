package com.ss.android.ugc.aweme.c2page.impl.trait.component.photo;

import X.C1068860doP;
import X.C1072000dtT;
import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.PhotosPage;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2TraitExp;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotoFlowComponentFactory implements IFlowPageComponentFactory {
    public static PhotoFlowComponentFactory LIZLLL() {
        return new PhotoFlowComponentFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final List<PhotosPage> LIZIZ() {
        return C1072000dtT.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final InterfaceC1071980dtR LIZJ(final InterfaceC1071960dtP pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return new AbsFlowPageComponent(pageContext) { // from class: X.0dtb
            public final C03R9 d;

            @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071970dtQ
            public final void onDestroy() {
                if (this.a.getPageData().LIZ.getEventType() != null) {
                    C03R9 c03r9 = this.d;
                    c03r9.getClass();
                    PacKTiming.LIZJ(c03r9.LIZ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(pageContext);
                Intrinsics.checkNotNullParameter(pageContext, "pageContext");
                this.d = new C03R9();
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final boolean LIZ(C1068860doP pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (ArraysKt___ArraysKt.contains(new String[]{"homepage_square", "homepage_hangout", "homepage_video_hotsoon"}, pageData.LIZ.getEventType()) && C2TraitExp.LIZ()) {
            return true;
        }
        return false;
    }
}
