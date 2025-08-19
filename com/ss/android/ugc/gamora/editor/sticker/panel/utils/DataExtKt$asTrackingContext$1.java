package com.ss.android.ugc.gamora.editor.sticker.panel.utils;

import X.InterfaceC1379550ltW;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;

/* loaded from: classes11.dex */
public final class DataExtKt$asTrackingContext$1 implements TrackingContext {
    public final /* synthetic */ InterfaceC1379550ltW $this_asTrackingContext;

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public BizData getBizData() {
        return TrackingContext.DefaultImpls.getBizData(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
    public FeatureConfig getFeatureConfig() {
        return this.$this_asTrackingContext.getFeatureConfig();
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
    public Map<String, Map<String, String>> getPresetTrackParams() {
        EditReportModel editReportModel = this.$this_asTrackingContext.getEditReportModel();
        if (editReportModel != null) {
            return editReportModel.getPresetTrackParamsForEvents();
        }
        return null;
    }

    public DataExtKt$asTrackingContext$1(InterfaceC1379550ltW interfaceC1379550ltW) {
        this.$this_asTrackingContext = interfaceC1379550ltW;
    }
}
