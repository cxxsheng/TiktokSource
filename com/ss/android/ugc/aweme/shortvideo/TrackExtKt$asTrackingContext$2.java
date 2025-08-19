package com.ss.android.ugc.aweme.shortvideo;

import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TrackExtKt$asTrackingContext$2 implements TrackingContext {
    public final /* synthetic */ CreationData $this_asTrackingContext;

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public FeatureConfig getFeatureConfig() {
        return this.$this_asTrackingContext.getFeatureConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public boolean isSocialCamera() {
        return TrackingContext.DefaultImpls.isSocialCamera(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public BizData getBizData() {
        Creation creation = this.$this_asTrackingContext.getCreation();
        if (creation != null) {
            return creation.getBizData();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public Map<String, Map<String, String>> getPresetTrackParams() {
        EditReportModel editReportModel = this.$this_asTrackingContext.getEditReportModel();
        if (editReportModel != null) {
            return editReportModel.getPresetTrackParamsForEvents();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public String shootWay() {
        EditReportModel editReportModel = this.$this_asTrackingContext.getEditReportModel();
        if (editReportModel != null) {
            return editReportModel.getShootWay();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public boolean isNewStory() {
        return Intrinsics.areEqual(this.$this_asTrackingContext.getQuickStoryModel().is24Story(), Boolean.TRUE);
    }

    public TrackExtKt$asTrackingContext$2(CreationData creationData) {
        this.$this_asTrackingContext = creationData;
    }
}
