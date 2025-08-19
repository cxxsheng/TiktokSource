package com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension;

import X.C0M2M;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailFeedParam;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui.NearbyUgcDetailBottomModule;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui.NearbyUgcDetailHeaderModule;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui.NearbyUgcDetailLayerModule;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes6.dex */
public final class NearbyUgcDetailUIExtension extends DetailFeedUIExtension<DetailFeedParam> implements C0M2M {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        Boolean boolValueOf;
        NearbyUgcDetailFeedParam nearbyUgcDetailFeedParam;
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        PARAM feedParam = getFeedParam();
        if ((feedParam instanceof NearbyUgcDetailFeedParam) && (nearbyUgcDetailFeedParam = (NearbyUgcDetailFeedParam) feedParam) != null) {
            boolValueOf = Boolean.valueOf(nearbyUgcDetailFeedParam.showBottomCommentView());
        } else {
            boolValueOf = Boolean.FALSE;
        }
        detailUIConfig.LIZ = boolValueOf;
        Boolean bool = Boolean.FALSE;
        detailUIConfig.LIZIZ = bool;
        detailUIConfig.LIZJ = bool;
        detailUIConfig.setShowCameraIcon(false);
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new NearbyUgcDetailBottomModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule frontLayerUIModule(int i) {
        return new NearbyUgcDetailLayerModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new NearbyUgcDetailHeaderModule(i, getDetailFeedContext());
    }
}
