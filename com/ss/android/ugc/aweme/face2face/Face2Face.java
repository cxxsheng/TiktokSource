package com.ss.android.ugc.aweme.face2face;

import X.C1224550hrW;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;

/* loaded from: classes24.dex */
public final class Face2Face {
    public static void LIZ(Context context, String str, String str2, int i, String str3, int i2, int i3, String str4, SocialCampaignExpressParam socialCampaignExpressParam) {
        int i4;
        Intent intent;
        if (context != null && !TextUtils.isEmpty(str)) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            int intExtra = 65280;
            if (currentActivity != null && (intent = currentActivity.getIntent()) != null) {
                intExtra = intent.getIntExtra("FACE_TO_FACE_ENTRANCE_INTENT_KEY", 65280);
            }
            if ("f2f".equals(str4)) {
                str4 = F2fMob.LIZIZ.get(Integer.valueOf(intExtra));
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", str3);
            smartRouteBuildRoute.withParam("extra_from_event_enter_from", "others_homepage");
            smartRouteBuildRoute.withParam("uid", str);
            smartRouteBuildRoute.withParam("sec_user_id", str2);
            smartRouteBuildRoute.withParam("extra_from_event_type", "spring_festival");
            smartRouteBuildRoute.withParam("extra_previous_page_position", str4);
            smartRouteBuildRoute.withParam("familiar_shake_toggle", 2);
            smartRouteBuildRoute.withParam("extra_from_pre_relation_from", "in_app");
            if (i2 != -1) {
                smartRouteBuildRoute.withParam("follow_from_type_pre", i2);
            }
            if (socialCampaignExpressParam != null) {
                C1224550hrW.LIZ(smartRouteBuildRoute, socialCampaignExpressParam);
            }
            smartRouteBuildRoute.open();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("event_type", "spring_festival");
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            eventMapBuilderNewBuilder.appendParam("enter_method", F2fMob.LIZ.get(Integer.valueOf(intExtra)));
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            if (i3 == 2) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("dou_history", i4);
            eventMapBuilderNewBuilder.appendParam("relation_tag", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.Face2Face", "com.ss.android.ugc.aweme.face2face.Face2Face", "goUserHomePage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;Lcom/ss/android/ugc/aweme/promotion/api/campaign/util/SocialCampaignExpressParam;)V", ProfileManager.VERSION);
        }
    }
}
