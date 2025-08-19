package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live;

import X.C01Z8;
import X.C0G0D;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.global.config.settings.pojo.LiveInnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class LiveInnerPushHelper {
    public static final LiveInnerPushHelper LIZ = new LiveInnerPushHelper();
    public static final List<Long> LIZIZ = new ArrayList();
    public static final Keva LIZJ = Keva.getRepo("live_push_data_new_keva");
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(327));
    public static boolean LJ;

    public static void LIZ() {
        Keva keva = LIZJ;
        int iLJI = keva.getInt("live_push_display_unclicked_times", 0) + 1;
        if (iLJI >= C0G0D.LJI(LIZJ().getLivePushDisplayUnclickedMostTimes())) {
            keva.storeInt("live_push_unclicked_records", 1);
            iLJI = C0G0D.LJI(LIZJ().getLivePushDisplayUnclickedMostTimes());
        }
        keva.storeInt("live_push_display_unclicked_times", iLJI);
    }

    public static boolean LJ() {
        int iLJI = LIZJ.getInt("live_push_unclicked_records", 0);
        if (iLJI <= 0) {
            iLJI = C0G0D.LJI(LIZJ().getLivePushMostDisplayTimes());
        }
        if (((ArrayList) LIZIZ).size() < iLJI) {
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        List<Long> list = LIZIZ;
        if (((ArrayList) list).size() > 0 && System.currentTimeMillis() - ((Number) CollectionsKt___CollectionsKt.last((List) list)).longValue() <= C0G0D.LJI(LIZJ().getLivePushDisplayIntervals()) * 1000) {
            return true;
        }
        return false;
    }

    public static LiveInnerPushConfig LIZJ() {
        try {
            C01Z8 c01z8 = C01Z8.LIZIZ;
            if (c01z8.LIZ.getLiveInnerPushConfig() != null) {
                LiveInnerPushConfig liveInnerPushConfig = c01z8.LIZ.getLiveInnerPushConfig();
                Intrinsics.checkNotNullExpressionValue(liveInnerPushConfig, "getLiveInnerPushConfig(...)");
                return liveInnerPushConfig;
            }
            return new LiveInnerPushConfig(3, 3, 180);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.liv348", "glivpuscon", "java/lang/Exception", ProfileManager.VERSION);
            return new LiveInnerPushConfig(3, 3, 180);
        }
    }

    public static void LJI(InnerPushMessage innerPushMessage) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_inner_push_avoid", (Map<String, String>) LIZLLL(innerPushMessage), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper", "logHitAvoidRules", "(Lcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;)V", "0");
    }

    public static Map LIZLLL(InnerPushMessage innerPushMessage) {
        PushBody pushBody;
        JSONObject jSONObject;
        HashMap map = new HashMap();
        Long lValueOf = null;
        if (innerPushMessage != null) {
            lValueOf = Long.valueOf(innerPushMessage.getGroupId());
        }
        map.put("group_id", String.valueOf(lValueOf));
        if (innerPushMessage != null && (pushBody = innerPushMessage.getPushBody()) != null && (jSONObject = pushBody.f8107t) != null) {
            map.put("push_type", jSONObject.optString("push_type"));
            map.put("push_event", jSONObject.optString("event_type"));
            return map;
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage r14, boolean r15) {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.ss.android.ugc.aweme.im.service.INotificationManager r0 = com.ss.android.ugc.aweme.im.NotificationManager.LIZ()
            boolean r0 = r0.LJFF()
            r6 = 1
            r2 = 0
            java.lang.String r1 = ""
            if (r0 != 0) goto L2a
            java.lang.String r5 = "!isAppNotificationOn"
        L15:
            r4 = 1
            r3 = 0
        L17:
            LJI(r14)
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 != 0) goto L25
            java.lang.String r0 = "LiveInnerPushHelper"
            X.C1484260ocP.LIZLLL(r0, r5, r2)
        L25:
            if (r4 != 0) goto L8b
            if (r3 != 0) goto L8b
            return r6
        L2a:
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            boolean r0 = r0.isLiveAvailable()
            if (r0 != 0) goto L37
            java.lang.String r5 = "!isLiveSDKAvailable"
            goto L15
        L37:
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZLLL
            java.lang.Object r0 = r3.getValue()
            com.ss.android.ugc.aweme.innerpush.api.IInnerPushService r0 = (com.ss.android.ugc.aweme.innerpush.api.IInnerPushService) r0
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r0 = r0.shouldAddToAssembleList()
            boolean r0 = r0.getPass()
            if (r0 != 0) goto L4c
            java.lang.String r5 = "!innerPushService.shouldAddToAssembleList"
            goto L15
        L4c:
            java.lang.Object r0 = r3.getValue()
            com.ss.android.ugc.aweme.innerpush.api.IInnerPushService r0 = (com.ss.android.ugc.aweme.innerpush.api.IInnerPushService) r0
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r0 = r0.checkShowNotification()
            boolean r0 = r0.getPass()
            if (r0 != 0) goto L5f
            java.lang.String r5 = "!innerPushService.checkShowNotification"
            goto L15
        L5f:
            if (r15 == 0) goto L87
            boolean r0 = LJ()
            if (r0 != 0) goto L6d
            boolean r0 = LJFF()
            if (r0 == 0) goto L87
        L6d:
            java.lang.String r5 = "hit freqControl"
            r3 = 1
            r4 = 0
            java.lang.String r7 = "livesdk_inner_push_frequence_control"
            java.util.Map r8 = LIZLLL(r14)
            java.lang.String r9 = "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper"
            java.lang.String r10 = "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper"
            java.lang.String r11 = "checkShowNotification"
            java.lang.String r12 = "(ZLcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;)Z"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
            if (r4 == 0) goto L1a
            goto L17
        L87:
            r3 = 0
            r4 = 0
            r5 = r1
            goto L1a
        L8b:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZIZ(com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0015, code lost:
    
        if (LJ() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r0.onFeedPage() != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b2, code lost:
    
        if (r0.z70() != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e2, code lost:
    
        if (com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl.LJI().LJFF(r4.getCurrentActivity()) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010f, code lost:
    
        if (((com.ss.android.ugc.aweme.main.MainTabPreferences) com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager.getSP(com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE.getApplicationContext(), com.ss.android.ugc.aweme.main.MainTabPreferences.class)).shouldCloseLiveSquareGuide(true) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper r13, boolean r14, boolean r15, com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage r16, int r17) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LJII(com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper, boolean, boolean, com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage, int):boolean");
    }
}
