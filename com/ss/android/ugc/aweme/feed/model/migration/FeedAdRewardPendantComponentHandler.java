package com.ss.android.ugc.aweme.feed.model.migration;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.reward.DualWidgetInfo;
import com.ss.android.ugc.aweme.feed.model.reward.FeedAdRewardComponentData;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfoFactory;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedAdRewardPendantComponentHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        FeedAdRewardComponentData componentData;
        FeedAdRewardComponentData componentData2;
        DualWidgetInfo dualWidgetInfo;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        InspireInfoFactory.INSTANCE.getClass();
        ComponentData componentData3 = componentDataMap.get("6116");
        if (componentData3 != null) {
            try {
                InspireInfo inspireInfo = new InspireInfo(0, 0, null, 1, true, null, null, null, null, null, null, 3, null, null, null, null, null);
                inspireInfo.setRawDataStr(componentData3.getData());
                inspireInfo.setTemplateUrl(componentData3.getUri());
                inspireInfo.setComponentData((FeedAdRewardComponentData) new Gson().fromJson(componentData3.getData(), FeedAdRewardComponentData.class));
                FeedAdRewardComponentData componentData4 = inspireInfo.getComponentData();
                if (componentData4 != null) {
                    componentData4.setRawDataStr(componentData3.getData());
                }
                String templateUrl = inspireInfo.getTemplateUrl();
                if (templateUrl != null && templateUrl.length() > 0 && (componentData = inspireInfo.getComponentData()) != null && componentData.isValid() && (componentData2 = inspireInfo.getComponentData()) != null && (dualWidgetInfo = componentData2.getDualWidgetInfo()) != null) {
                    inspireInfo.setStyleType(dualWidgetInfo.getStyleType());
                    inspireInfo.setLogId(dualWidgetInfo.getLogId());
                    inspireInfo.setInspireNum(dualWidgetInfo.getBenefitValue());
                    inspireInfo.setInspireTime(dualWidgetInfo.getBenefitTime());
                    inspireInfo.setEnableMaskGuide(dualWidgetInfo.getEnableMaskGuide());
                    inspireInfo.setMaskGuideText(dualWidgetInfo.getMaskGuideMainText());
                    inspireInfo.setMaskGuideSubText(dualWidgetInfo.getMaskGuideSubText());
                }
                awemeRawAd.setInspireInfo(inspireInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.reward.InspireInfoFactory", "buildFromComponentData", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
