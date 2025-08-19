package com.ss.android.ugc.aweme.shortvideo;

import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TrackExtKt$asTrackingContext$4 implements TrackingContext {
    public final /* synthetic */ IEditDataDelegate $this_asTrackingContext;

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public BizData getBizData() {
        return TrackingContext.DefaultImpls.getBizData(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public Map<String, Map<String, String>> getPresetTrackParams() {
        return this.$this_asTrackingContext.LJLJLJ();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public boolean isNewStory() {
        return TrackingContext.DefaultImpls.isNewStory(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public boolean isSocialCamera() {
        return TrackingContext.DefaultImpls.isSocialCamera(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public String shootWay() {
        return TrackingContext.DefaultImpls.shootWay(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public FeatureConfig getFeatureConfig() {
        return this.$this_asTrackingContext.getShortVideoContext().getFeatureConfig();
    }

    public TrackExtKt$asTrackingContext$4(IEditDataDelegate iEditDataDelegate) {
        this.$this_asTrackingContext = iEditDataDelegate;
    }
}
