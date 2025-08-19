package com.ss.android.ugc.aweme.shortvideo.scheduledpublish;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ScheduledPublishHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(boolean z) {
        CreativeMonitorExperiment.LJII("scheduled_release_setting_popup_show", new ALambdaS27S0010000_17(z, 4));
    }

    @JvmStatic
    public static final boolean LIZ(BaseShortVideoContext baseShortVideoContext) {
        boolean zJ;
        boolean z;
        boolean z2;
        boolean zIsFromShortCutPublish;
        Long publicTime;
        if (baseShortVideoContext == null) {
            return false;
        }
        if (baseShortVideoContext instanceof CreationData) {
            zJ = CreationReviewerExtKt.j((CreationData) baseShortVideoContext);
        } else {
            zJ = false;
        }
        int iLJIILIIL = PublishMob.LJIILIIL(baseShortVideoContext);
        PublishModel publishModel = baseShortVideoContext.getPublishModel();
        if (publishModel != null && (publicTime = publishModel.getPublicTime()) != null && publicTime.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (!privacyPermissionService.LJIJJLI(Integer.valueOf(iLJIILIIL)) && !privacyPermissionService.LJJIII(Integer.valueOf(iLJIILIIL)) && !privacyPermissionService.LJIIIZ(Integer.valueOf(iLJIILIIL))) {
            z2 = false;
        } else {
            z2 = true;
        }
        PublishModel publishModel2 = baseShortVideoContext.getPublishModel();
        if (publishModel2 != null) {
            zIsFromShortCutPublish = publishModel2.isFromShortCutPublish();
        } else {
            zIsFromShortCutPublish = false;
        }
        if (!z || !z2 || zIsFromShortCutPublish || zJ) {
            return false;
        }
        return true;
    }

    public static void LIZJ(final String clickArea, final boolean z) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("scheduled_release_setting_popup_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishHelper$mobScheduledReleaseSettingPopupClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("click_area", clickArea);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                creativeMobEvent.appendParam("is_reedit", str);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(PublishData publishData, String enterFrom, String isGrey) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(isGrey, "isGrey");
        CreativeMonitorExperiment.LJII("click_scheduled_release_entrance", new ALambdaS39S2100000_18(publishData, enterFrom, isGrey, 8));
    }
}
