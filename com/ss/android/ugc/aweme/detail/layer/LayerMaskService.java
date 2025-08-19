package com.ss.android.ugc.aweme.detail.layer;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.layermask.ILayerMaskService;

/* loaded from: classes12.dex */
public final class LayerMaskService implements ILayerMaskService {
    public static LayerMaskService LIZ() {
        return new LayerMaskService();
    }

    @Override // com.ss.android.ugc.aweme.detail.layermask.ILayerMaskService
    public final Class<? extends FragmentActivity> getLayerMaskDetailActivity() {
        return CommonFeedLayerMaskRecommendRelateActivity.class;
    }
}
