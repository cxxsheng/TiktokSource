package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.component;

import X.C0G0D;
import X.C105Y;
import X.C1068860doP;
import X.C1072000dtT;
import X.C1072020dtV;
import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.PhotosPage;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EndMultiPhotoConsumePhotosComponentFactory implements IFlowPageComponentFactory {
    public static EndMultiPhotoConsumePhotosComponentFactory LIZLLL() {
        return new EndMultiPhotoConsumePhotosComponentFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final List<PhotosPage> LIZIZ() {
        return C1072000dtT.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final InterfaceC1071980dtR LIZJ(InterfaceC1071960dtP pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return new EndMultiPhotoConsumePhotosComponent(pageContext);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final boolean LIZ(C1068860doP pageData) {
        Boolean boolValueOf;
        Bundle extraBundle;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        C1072020dtV c1072020dtV = new Object() { // from class: X.0dtV
        };
        SlidesDetailParams slidesDetailParams = pageData.LIZ;
        Aweme aweme = pageData.LIZIZ;
        if (aweme != null) {
            if (slidesDetailParams != null && (extraBundle = slidesDetailParams.getExtraBundle()) != null) {
                boolValueOf = Boolean.valueOf(extraBundle.getBoolean("end_multi_photo_consume_ignore_first_report"));
            } else {
                boolValueOf = null;
            }
            if (C0G0D.LIZLLL(boolValueOf)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ignore report ");
                sb.append(aweme.getAid());
                C105Y.LIZ(c1072020dtV, StringBuilderCache.release(sb));
                return false;
            }
            return true;
        }
        return false;
    }
}
