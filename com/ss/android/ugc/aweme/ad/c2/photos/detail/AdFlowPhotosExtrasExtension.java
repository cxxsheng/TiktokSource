package com.ss.android.ugc.aweme.ad.c2.photos.detail;

import X.C1071570dsm;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosExtrasExtension;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFlowPhotosExtrasExtension implements IFlowPhotosExtrasExtension {
    public static AdFlowPhotosExtrasExtension LIZIZ() {
        return new AdFlowPhotosExtrasExtension();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosExtrasExtension
    public final List<QUIModule> LIZ(C1071570dsm cardConfig) {
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        if (!cardConfig.LIZJ) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AdFlowPhotosExtrasUIModule(PhotosExtrasItem.AD_CTA_BAR, R.id.yw));
        arrayList.add(new AdFlowPhotosExtrasUIModule(PhotosExtrasItem.AD_CTA_CARD_ABOVE, R.id.yx));
        arrayList.add(new AdFlowPhotosExtrasUIModule(PhotosExtrasItem.AD_CTA_CARD_BELOW, R.id.yy));
        return arrayList;
    }
}
