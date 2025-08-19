package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.relatedsearch;

import X.C1071570dsm;
import X.C1IUN;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosExtrasExtension;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RelatedSearchBarInDescFlowPhotosExtras implements IFlowPhotosExtrasExtension {
    public static RelatedSearchBarInDescFlowPhotosExtras LIZIZ() {
        return new RelatedSearchBarInDescFlowPhotosExtras();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosExtrasExtension
    public final List<QUIModule> LIZ(C1071570dsm cardConfig) {
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        return C1IUN.LIZJ.LLJILJIL(cardConfig.LIZ.LIZIZ);
    }
}
