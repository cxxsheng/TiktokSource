package com.ss.android.ugc.aweme.social.track;

import X.C0RE4;
import X.C2317371Fga;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TrackingContextExtKt$asTrackingContext$1 implements TrackingContext {
    public final /* synthetic */ Creation $this_asTrackingContext;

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
        String strLJII;
        BizData bizData = this.$this_asTrackingContext.getBizData();
        if (bizData != null) {
            strLJII = C0RE4.LJII(bizData);
        } else {
            strLJII = null;
        }
        if (!TextUtils.isEmpty(strLJII)) {
            try {
                return (Map) C2317371Fga.LIZIZ.fromJson(strLJII, new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.087z
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.tr.TrackingContextExtKt$asTrackingContext$1", "getPresetTrackParams", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public TrackingContextExtKt$asTrackingContext$1(Creation creation) {
        this.$this_asTrackingContext = creation;
    }
}
