package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C1972707hK;
import X.C830350Wb0;
import X.C848010X8i;
import X.C848310X9m;
import X.C882420Ycn;
import X.InterfaceC830320Wax;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.LimitedSizeMap;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TrackUtils {
    public static boolean LIZ;
    public static int LIZIZ = -1;
    public static long LIZJ = Long.MAX_VALUE;
    public static final LimitedSizeMap<String, Long> LIZLLL = new LimitedSizeMap<>(5);
    public static final LimitedSizeMap<String, Long> LJ = new LimitedSizeMap<>(5);
    public static final LimitedSizeMap<String, Long> LJFF = new LimitedSizeMap<>(5);
    public static final LimitedSizeMap<String, Long> LJI = new LimitedSizeMap<>(5);

    public static String LJIIZILJ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static void LJIIJJI() {
        String str;
        if (LIZ) {
            return;
        }
        String str2 = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS318S0000000_20.get$arr$(364), AFLambdaS318S0000000_20.get$arr$(365));
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZJ = C848010X8i.LIZJ(str2);
        if (danmakuConfigLIZJ == null) {
            return;
        }
        InterfaceC830320Wax.LIZ.getClass();
        InterfaceC830320Wax interfaceC830320WaxLIZ = C830350Wb0.LIZ(danmakuConfigLIZJ);
        ConfigContentBean configContentBeanLJIIZILJ = interfaceC830320WaxLIZ.LJIIZILJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str3 = "on";
        if (configContentBeanLJIIZILJ.getSwitch()) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_switch_status", str);
        eventMapBuilderNewBuilder.appendParam("danmaku_switch_source", configContentBeanLJIIZILJ.getSwitchFrom());
        eventMapBuilderNewBuilder.appendParam("speed_value", Double.valueOf(danmakuConfigLIZJ.LJII.LJ / interfaceC830320WaxLIZ.LJIIL()));
        eventMapBuilderNewBuilder.appendParam("area_value", configContentBeanLJIIZILJ.getLandScapeRegion());
        String str4 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(danmakuConfigLIZJ.LJIIJ.LIZ / interfaceC830320WaxLIZ.LJJ())}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        eventMapBuilderNewBuilder.appendParam("size_value", str4);
        eventMapBuilderNewBuilder.appendParam("opacity_value", configContentBeanLJIIZILJ.getOpacity());
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, true);
        if (!configContentBeanLJIIZILJ.getSmartModeSwitch()) {
            str3 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_aiblock_switch_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_setting_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuLandscapeConfig", "()V", "0");
        LIZ = true;
    }

    public static void LIZJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LIZLLL.put(aid, Long.valueOf(System.currentTimeMillis()));
        LJ.remove(aid);
        LJFF.remove(aid);
        LJI.remove(aid);
    }

    public static int LIZ(Context context, final String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        ALambdaS196S1100000_20 aLambdaS196S1100000_20 = new ALambdaS196S1100000_20(context, text, 8);
        new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils$getEmojiCount$systemEmojiCount$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object objCreateFailure;
                int iIntValue = 0;
                try {
                    int i = 0;
                    while (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?:[\\uD83C\\uDF00-\\uD83D\\uDDFF]|[\\uD83E\\uDD00-\\uD83E\\uDDFF]|[\\uD83D\\uDE00-\\uD83D\\uDE4F]|[\\uD83D\\uDE80-\\uD83D\\uDEFF]|[\\u2600-\\u26FF]\\uFE0F?|[\\u2700-\\u27BF]\\uFE0F?|\\u24C2\\uFE0F?|[\\uD83C\\uDDE6-\\uD83C\\uDDFF]{1,2}|[\\uD83C\\uDD70\\uD83C\\uDD71\\uD83C\\uDD7E\\uD83C\\uDD7F\\uD83C\\uDD8E\\uD83C\\uDD91-\\uD83C\\uDD9A]\\uFE0F?|[\\u0023\\u002A\\u0030-\\u0039]\\uFE0F?\\u20E3|[\\u2194-\\u2199\\u21A9-\\u21AA]\\uFE0F?|[\\u2B05-\\u2B07\\u2B1B\\u2B1C\\u2B50\\u2B55]\\uFE0F?|[\\u2934\\u2935]\\uFE0F?|[\\u3030\\u303D]\\uFE0F?|[\\u3297\\u3299]\\uFE0F?|[\\uD83C\\uDE01\\uD83C\\uDE02\\uD83C\\uDE1A\\uD83C\\uDE2F\\uD83C\\uDE32-\\uD83C\\uDE3A\\uD83C\\uDE50\\uD83C\\uDE51]\\uFE0F?|[\\u203C\\u2049]\\uFE0F?|[\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB-\\u25FE]\\uFE0F?|[\\u00A9\\u00AE]\\uFE0F?|[\\u2122\\u2139]\\uFE0F?|\\uD83C\\uDC04\\uFE0F?|\\uD83C\\uDCCF\\uFE0F?|[\\u231A\\u231B\\u2328\\u23CF\\u23E9-\\u23F3\\u23F8-\\u23FA]\\uFE0F?)").matcher(text).find()) {
                        i++;
                    }
                    objCreateFailure = Integer.valueOf(i);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.dan.ut.TrackUtils$getEmojiCount$systemEmojiCount$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Integer num = (Integer) objCreateFailure;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            }
        };
        return ((Number) aLambdaS196S1100000_20.invoke()).intValue();
    }

    public static void LJIILIIL(Aweme aweme, String str) {
        String aid;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", str);
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        pairArr[2] = TuplesKt.to("author_id", authorUid);
        pairArr[3] = TuplesKt.to("is_landscape_status", LJIIZILJ(false));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_aiblockrule_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuSmartSwitchIntroduction", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
    }

    public static void LJII(Aweme aweme, String str, boolean z) {
        String aid;
        String requestId;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_danmaku_default_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanResetSetting", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
    }

    public static void LJIIIIZZ(Aweme aweme, String str, boolean z) {
        String aid;
        String str2;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", str);
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        pairArr[2] = TuplesKt.to("author_id", authorUid);
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        pairArr[3] = TuplesKt.to("danmaku_aiblock_switch_status", str2);
        pairArr[4] = TuplesKt.to("is_landscape_status", LJIIZILJ(false));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_aiblock_change_setting", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanSmartSwitchSetting", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZZ)V", "0");
    }

    public static void LJ(Aweme aweme, String str, boolean z, String str2) {
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("area_value", str2);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_area_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanAreaSetting", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
    }

    public static void LJFF(Aweme aweme, String str, boolean z, String str2) {
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("size_value", str2);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_size_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanFontSizeSetting", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
    }

    public static void LJI(Aweme aweme, String str, boolean z, String str2) {
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("opacity_value", str2);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_opacity_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanOpacitySetting", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
    }

    public static void LJIIIZ(Aweme aweme, String str, boolean z, String str2) {
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("speed_value", str2);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_speed_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanSpeedSetting", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
    }

    public static void LJIIL(Aweme aweme, String str, String str2, String str3, boolean z) {
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_user_id", str3);
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_report_danmaku", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuReportClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LJIILL(Aweme aweme, String str, String str2, Map map, boolean z) {
        String aid;
        String requestId;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str3 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str3 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str3);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_danmaku_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportEnterDanSetting", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/util/Map;)V", "0");
    }

    public static void LIZIZ(String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6) {
        String str7;
        if (z) {
            str7 = "dislike_danmaku";
        } else {
            str7 = "dislike_danmaku_cancel";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str7, (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("author_id", str), TuplesKt.to("enter_from", str2), TuplesKt.to("group_id", str3), TuplesKt.to("danmaku_id", str4), TuplesKt.to("danmaku_uid", str5), TuplesKt.to("enter_method", str6), TuplesKt.to("is_landscape_status", LJIIZILJ(z2))), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "logDislikeDanmaku", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LJIILJJIL(String str, String str2, Aweme aweme, String str3, String str4, String str5, boolean z, boolean z2, boolean z3) {
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_id", str3);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_user_id", str4);
        eventMapBuilderNewBuilder.appendParam("is_author", LJIIZILJ(z3));
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        eventMapBuilderNewBuilder.appendParam("is_exposed_like", LJIIZILJ(z2));
        eventMapBuilderNewBuilder.appendParam("is_multiple_delete", LJIIZILJ(false));
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        if (str5 != null && str5.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("account_type", str5);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_danmaku", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDeleteDanmaku", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "0");
    }

    public static void LIZLLL(String str, String str2, Aweme aweme, String str3, String str4, boolean z, boolean z2, String str5, Fragment fragment, boolean z3) {
        String str6;
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str6);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_id", str3);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_user_id", str4);
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        eventMapBuilderNewBuilder.appendParam("is_exposed_like", LJIIZILJ(z2));
        eventMapBuilderNewBuilder.appendParam("is_author", LJIIZILJ(z3));
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        if (str5 != null && str5.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("account_type", str5);
        }
        if (FeedVideoPlayerCtrlModeManager.LIZJ(fragment, str)) {
            eventMapBuilderNewBuilder.appendParam("is_pause_model", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_like_danmaku", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportCancelLikeDanmaku", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Landroidx/fragment/app/Fragment;Z)V", "0");
    }

    public static void LJIILLIIL(String str, String str2, Aweme aweme, String str3, String str4, boolean z, boolean z2, String str5, Fragment fragment, boolean z3) {
        String str6;
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str6);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_id", str3);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("danmaku_user_id", str4);
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        eventMapBuilderNewBuilder.appendParam("is_exposed_like", LJIIZILJ(z2));
        eventMapBuilderNewBuilder.appendParam("is_author", LJIIZILJ(z3));
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        C848310X9m.LJ(eventMapBuilderNewBuilder, aweme);
        if (str5 != null && str5.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("account_type", str5);
        }
        if (FeedVideoPlayerCtrlModeManager.LIZJ(fragment, str)) {
            eventMapBuilderNewBuilder.appendParam("is_pause_mode", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_danmaku", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportLikeDanmaku", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Landroidx/fragment/app/Fragment;Z)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public static void LJIIJ(String str, String str2, Aweme aweme, String str3, String str4, boolean z, boolean z2, String str5, String str6, Fragment fragment, boolean z3, int i) {
        String str7;
        String aid;
        String authorUid;
        String str8 = str6;
        Fragment fragment2 = fragment;
        ?? r3 = z3;
        String requestId = null;
        if ((i & 256) != 0) {
            str8 = null;
        }
        if ((i & 512) != 0) {
            fragment2 = null;
        }
        if ((i & 1024) != 0) {
            r3 = 0;
        }
        ?? NewBuilder = EventMapBuilder.newBuilder();
        String str9 = "";
        if (str == null) {
            str7 = "";
        } else {
            str7 = str;
        }
        NewBuilder.appendParam("enter_from", str7);
        if (str2 == null) {
            str2 = "";
        }
        NewBuilder.appendParam("enter_method", str2);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        NewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        NewBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        }
        NewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        if (str3 == null) {
            str3 = "";
        }
        NewBuilder.appendParam("danmaku_id", str3);
        if (str4 != null) {
            str9 = str4;
        }
        NewBuilder.appendParam("danmaku_user_id", str9);
        C848310X9m.LIZIZ(NewBuilder, z);
        NewBuilder.appendParam("is_exposed_like", LJIIZILJ(z2));
        C848310X9m.LIZLLL(NewBuilder, aweme);
        C848310X9m.LJ(NewBuilder, aweme);
        if (str8 != null) {
            NewBuilder.appendParam("intro_type", str8);
        }
        if (str5 != null && str5.length() != 0) {
            NewBuilder.appendParam("account_type", str5);
        }
        if (FeedVideoPlayerCtrlModeManager.LIZJ(fragment2, str)) {
            NewBuilder.appendParam("is_pause_mode", ProfileManager.VERSION);
        }
        NewBuilder.appendParam("is_search_query", r3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_danmaku", NewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuClickDan", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Landroidx/fragment/app/Fragment;Z)V", "0");
    }
}
