package com.ss.android.ugc.aweme.feed.detail_page_panel.utils;

import X.C16EO;
import X.C1972707hK;
import X.C8398039t;
import X.C882420Ycn;
import X.InterfaceC1992507kW;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS108S1200000_26;
import kotlin.jvm.internal.ALambdaS20S1100100_26;
import kotlin.jvm.internal.ALambdaS30S0100100_1;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DetailPagePanelTracker {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIIZZ(final Aweme aweme) {
        final String str = "list";
        if (aweme == null) {
            return;
        }
        LIZIZ("return_feed_click", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker$trackReturnFeedClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                track.put("enter_from", "recommend_page");
                String aid = aweme.getAid();
                String str2 = "";
                if (aid == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                String authorUid = aweme.getAuthorUid();
                if (authorUid != null) {
                    str2 = authorUid;
                }
                track.put("author_id", str2);
                track.put("click_method", str);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIZ(final Aweme aweme) {
        final String str = "list";
        if (aweme == null) {
            return;
        }
        LIZIZ("return_feed_show", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker$trackReturnFeedShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                track.put("enter_from", "recommend_page");
                String aid = aweme.getAid();
                String str2 = "";
                if (aid == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                String authorUid = aweme.getAuthorUid();
                if (authorUid != null) {
                    str2 = authorUid;
                }
                track.put("author_id", str2);
                track.put("show_method", str);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(DetailPagePanelParams detailPagePanelParams) {
        Aweme aweme;
        if (detailPagePanelParams == null || (aweme = detailPagePanelParams.getAweme()) == null) {
            return;
        }
        LIZIZ("title_toast_show", new ALambdaS506S0200000_33(detailPagePanelParams, aweme, 24));
    }

    public static void LIZIZ(final String str, final Function1 function1) {
        Task.callInBackground(new Callable() { // from class: X.01aW
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str2 = str;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                function1.invoke(linkedHashMap);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, linkedHashMap, "com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker", "com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker$track$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJII(DetailPagePanelParams detailPagePanelParams, long j) {
        if (detailPagePanelParams == null) {
            return;
        }
        LIZIZ("recommend_split_screen_stay_time", new ALambdaS30S0100100_1(detailPagePanelParams, j, 2));
    }

    public static void LJFF(String str, DetailPagePanelParams detailPagePanelParams) {
        Aweme aweme;
        if (detailPagePanelParams == null || (aweme = detailPagePanelParams.getAweme()) == null) {
            return;
        }
        LIZIZ("title_toast_slide", new ALambdaS108S1200000_26(detailPagePanelParams, aweme, str, 0));
    }

    public static void LIZJ(final String closeMethod, final DetailPagePanelParams detailPagePanelParams) {
        final Aweme aweme;
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        if (detailPagePanelParams == null || (aweme = detailPagePanelParams.getAweme()) == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() - detailPagePanelParams.e;
        LIZIZ("title_toast_close", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker$trackPanelClose$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String eventType = detailPagePanelParams.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                track.put("enter_from", eventType);
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                String authorUid = aweme.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                track.put("author_id", authorUid);
                String str2 = detailPagePanelParams.n;
                if (str2 != null) {
                    str = str2;
                }
                track.put("process_id", str);
                track.put("close_method", closeMethod);
                track.put("toast_play_time", String.valueOf(jCurrentTimeMillis));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(DetailPagePanelParams detailPagePanelParams, long j) {
        Aweme aweme;
        String str;
        if (detailPagePanelParams == null || (aweme = detailPagePanelParams.getAweme()) == null) {
            return;
        }
        String desc = aweme.getDesc();
        if (desc != null && desc.length() != 0) {
            if (Intrinsics.areEqual(detailPagePanelParams.p, Boolean.TRUE)) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
        } else {
            str = "0";
        }
        LIZIZ("video_title_function_duration", new ALambdaS20S1100100_26(detailPagePanelParams, str, j, 0));
    }

    public static void LJI(DetailPagePanelParams detailPagePanelParams, long j) {
        String aid;
        String requestId;
        if (detailPagePanelParams == null) {
            return;
        }
        StayTimeEvent stayTimeEvent = new StayTimeEvent();
        stayTimeEvent.LIZJ = "recommend_page";
        stayTimeEvent.LJJJJZ = String.valueOf(j);
        stayTimeEvent.LIZLLL = detailPagePanelParams.d;
        stayTimeEvent.LJJJJIZL(detailPagePanelParams.getAweme());
        Aweme aweme = detailPagePanelParams.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        stayTimeEvent.LJ("from_item_id", aid, c8398039t);
        stayTimeEvent.LJ("stay_from", "list", c8398039t);
        stayTimeEvent.LJ("process_id", detailPagePanelParams.n, c8398039t);
        stayTimeEvent.LJ("previous_page", detailPagePanelParams.b.getEventType(), c8398039t);
        stayTimeEvent.LJ("author_id", C16EO.LIZJ(detailPagePanelParams.getAweme()), c8398039t);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme2 = detailPagePanelParams.getAweme();
        if (aweme2 != null) {
            requestId = aweme2.getRequestId();
        } else {
            requestId = null;
        }
        stayTimeEvent.LJ("log_pb", c882420Ycn.LIZIZ(requestId), c8398039t);
        stayTimeEvent.post();
    }

    public static void LIZ(final Aweme aweme, final int i, final int i2, final long j, final int i3, final int i4, final int i5) {
        final String str = MiPushMessage.KEY_TITLE;
        if (aweme == null) {
            return;
        }
        final Function0<Map<String, ? extends String>> function0 = new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker$mobNetworkInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                Pair[] pairArr = new Pair[9];
                pairArr[0] = TuplesKt.to("enter_from", str);
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = null;
                }
                pairArr[1] = TuplesKt.to("group_id", aid);
                String authorUid = aweme.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                pairArr[2] = TuplesKt.to("author_id", authorUid);
                pairArr[3] = TuplesKt.to("gid_cnt", String.valueOf(i));
                pairArr[4] = TuplesKt.to("page_num", String.valueOf(i2));
                pairArr[5] = TuplesKt.to("timing_total", String.valueOf(j));
                pairArr[6] = TuplesKt.to("has_more", String.valueOf(i3));
                pairArr[7] = TuplesKt.to("status", String.valueOf(i4));
                pairArr[8] = TuplesKt.to("is_from_preload", String.valueOf(i5));
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        };
        Task.callInBackground(new Callable() { // from class: X.01aX
            public final /* synthetic */ String a = "recommend_page_network_monitor";

            @Override // java.util.concurrent.Callable
            public final Object call() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(this.a, function0.invoke(), "com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker", "com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker$trackM$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }
}
