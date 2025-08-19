package com.ss.android.ugc.aweme.hotspot.hotsearch.widget;

import X.C0YZM;
import X.C1121860fBt;
import X.C775830UOs;
import X.C775840UOt;
import android.text.format.DateUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotPushGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetChannelGuideFrequencyConfigExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetCombineGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetCombineGuideFrequencyConfigExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetSnackbarGuideExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class HotspotGuideHelperV2 implements C0YZM {
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static final Integer LJII;
    public static final Integer LJIIIIZZ;
    public static final Integer LJIIIZ;
    public static final int LJIIJ;
    public static Boolean LJIIJJI;
    public static Boolean LJIIL;
    public static final HotspotGuideHelperV2 LIZ = new HotspotGuideHelperV2();
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hot_spot_keva_repo", 1);
    public static final HashSet<String> LJFF = new HashSet<>();
    public static final StringBuilder LJI = new StringBuilder();

    @Override // X.C0YZM
    public final void LIZ() {
        LJIIJJI = null;
        LJIIL = null;
    }

    @Override // X.C0YZM
    public final void LIZIZ() {
        int iLJIIIIZZ = LJIIIIZZ();
        Integer num = LJIIIIZZ;
        if (num == null || iLJIIIIZZ >= Math.max(num.intValue(), LJIIJ)) {
            return;
        }
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iLJIIIIZZ + 1);
        sb.append(',');
        sb.append(System.currentTimeMillis());
        keva.storeString("hotspot_combine_enter_count", StringBuilderCache.release(sb));
    }

    static {
        Integer numValueOf;
        Integer numValueOf2;
        int iLIZ;
        Lazy lazy = HotspotWidgetChannelGuideFrequencyConfigExperiment.LIZIZ;
        C1121860fBt c1121860fBt = (C1121860fBt) lazy.getValue();
        Integer numValueOf3 = null;
        if (c1121860fBt != null) {
            numValueOf = Integer.valueOf(c1121860fBt.LIZJ());
        } else {
            numValueOf = null;
        }
        LJII = numValueOf;
        C775830UOs c775830UOs = (C775830UOs) HotspotWidgetCombineGuideFrequencyConfigExperiment.LIZIZ.getValue();
        if (c775830UOs != null) {
            numValueOf2 = Integer.valueOf(c775830UOs.LIZ());
        } else {
            numValueOf2 = null;
        }
        LJIIIIZZ = numValueOf2;
        C1121860fBt c1121860fBt2 = (C1121860fBt) lazy.getValue();
        if (c1121860fBt2 != null) {
            numValueOf3 = Integer.valueOf(c1121860fBt2.LIZ() * 60 * 1000);
        }
        LJIIIZ = numValueOf3;
        C775840UOt c775840UOt = (C775840UOt) HotspotPushGuideExperiment.LIZIZ.getValue();
        if (c775840UOt != null) {
            iLIZ = c775840UOt.LIZ();
        } else {
            iLIZ = 2;
        }
        LJIIJ = iLIZ;
    }

    public static long LJII() {
        Keva keva = LIZIZ;
        String string = keva.getString("hotspot_channel_stay_time", "0,0");
        try {
            Intrinsics.checkNotNull(string);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (DateUtils.isToday(Long.parseLong((String) listSplit$default.get(1)))) {
                return Long.parseLong((String) listSplit$default.get(0));
            }
            keva.erase("hotspot_channel_stay_time");
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.w.HotspotGuideHelperV2", "getValidHotChannelStayTime", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ.erase("hotspot_channel_stay_time");
            return 0L;
        }
    }

    public static int LJIIIIZZ() {
        Keva keva = LIZIZ;
        String string = keva.getString("hotspot_combine_enter_count", "0,0");
        try {
            Intrinsics.checkNotNull(string);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (DateUtils.isToday(Long.parseLong((String) listSplit$default.get(1)))) {
                return Integer.parseInt((String) listSplit$default.get(0));
            }
            keva.erase("hotspot_combine_enter_count");
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.w.HotspotGuideHelperV2", "getValidHotspotCombineEnterCounts", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ.erase("hotspot_combine_enter_count");
            return 0;
        }
    }

    public static void LJIIIZ() {
        Keva keva = LIZIZ;
        String string = keva.getString("hotspot_channel_video_view", "");
        try {
            Intrinsics.checkNotNull(string);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
            if (DateUtils.isToday(Long.parseLong((String) listSplit$default.get(1)))) {
                LJFF.addAll(StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                return;
            }
            keva.erase("hotspot_channel_video_view");
            StringsKt.clear(LJI);
            LJFF.clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.w.HotspotGuideHelperV2", "makeSureHotChannelVideoViewsValid", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ.erase("hotspot_channel_video_view");
            StringsKt.clear(LJI);
            LJFF.clear();
        }
    }

    @Override // X.C0YZM
    public final void LIZJ(boolean z) {
        LJIIJJI = Boolean.valueOf(z);
    }

    @Override // X.C0YZM
    public final void LIZLLL(boolean z) {
        LJIIL = Boolean.valueOf(z);
    }

    public static void LJFF(String enterFrom) {
        String str;
        Integer num;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (HotspotWidgetSnackbarGuideExperiment.LIZ()) {
            str = "image_snackbar";
        } else {
            str = "media_half_screen";
        }
        Integer num2 = LJII;
        if (num2 != null && (num = LJIIIZ) != null) {
            LJIIIZ();
            long jLJII = LJII();
            LIZJ = jLJII;
            if (LIZLLL != 0) {
                if ((System.currentTimeMillis() - LIZLLL) + LIZJ < num.intValue() && LJFF.size() < num2.intValue()) {
                    return;
                }
            } else if (jLJII < num.intValue() && LJFF.size() < num2.intValue()) {
                return;
            }
            LJI(enterFrom, str);
        }
    }

    @Override // X.C0YZM
    public final void LJ(boolean z) throws JSONException {
        Integer num;
        C775840UOt c775840UOt;
        Lazy lazy = HotspotPushGuideExperiment.LIZIZ;
        C775840UOt c775840UOt2 = (C775840UOt) lazy.getValue();
        if (c775840UOt2 != null && c775840UOt2.LIZIZ() && !z && (((c775840UOt = (C775840UOt) lazy.getValue()) != null && c775840UOt.LIZLLL()) || (Intrinsics.areEqual(LJIIJJI, Boolean.TRUE) && LJIIIIZZ() >= LJIIJ))) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("event_author_name", AccountProxyService.userService().getCurUser().getContactName());
                jSONObject.put("event_author_id", AccountProxyService.userService().getCurUserId());
                jSONObject.put("enter_from_merge", "others_homepage");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.w.HotspotGuideHelperV2", "checkCanShowHotspotPushGuide", "org/json/JSONException", ProfileManager.VERSION);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_search_push_guide", jSONObject, "com.ss.android.ugc.aweme.hotspot.hotsearch.widget.HotspotGuideHelperV2", "com.ss.android.ugc.aweme.hotspot.hotsearch.widget.HotspotGuideHelperV2", "checkCanShowHotspotPushGuide", "()V", "0");
            return;
        }
        if (HotspotWidgetCombineGuideExperiment.LIZ() && (num = LJIIIIZZ) != null && Intrinsics.areEqual(LJIIL, Boolean.TRUE) && LJIIIIZZ() >= num.intValue()) {
            LJI("hot_search_combine_snackbar", "snackbar");
        }
    }

    public static void LJI(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("hotspot_board", str, str2, LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb), null);
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(desktopRequestData, 10);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS962S0100000_25);
    }
}
