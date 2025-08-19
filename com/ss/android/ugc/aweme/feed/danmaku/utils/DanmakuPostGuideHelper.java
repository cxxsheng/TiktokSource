package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C0XAI;
import X.C16EO;
import X.C1972707hK;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuInputGuideShowTimesAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class DanmakuPostGuideHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(345));
    public static boolean LIZIZ = LIZ().getBoolean("guide_clicked", false);
    public static long LIZJ = LIZ().getLong("last_show_guide_time", 0);
    public static int LIZLLL = LIZ().getInt("guide_shown_times", 0);
    public static final int LJ = ((Number) DanmakuInputGuideShowTimesAb.LIZ.getValue()).intValue();
    public static boolean LJFF;

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZIZ(int i, C0XAI c0xai) {
        String aid;
        User author;
        String aid2;
        User author2;
        LJFF = true;
        String uid = null;
        if (i == 0 && LJ <= 0) {
            LIZ().storeBoolean("need_guide", false);
            if (c0xai != null) {
                Aweme aweme = c0xai.getAweme();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c0xai.getEventType());
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                    uid = author2.getUid();
                }
                eventMapBuilderNewBuilder.appendParam("author_id", uid);
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(c0xai.getPageType(), aweme)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_pub_guide_cold_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuPostGuideHelper", "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuPostGuideHelper", "reportColdGuideShow", "(Lcom/ss/android/ugc/aweme/feed/danmaku/IDanmakuQModel;)V", "0");
                return;
            }
            return;
        }
        int i2 = LIZLLL + 1;
        LIZLLL = i2;
        LIZ().storeInt("guide_shown_times", i2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZJ = jCurrentTimeMillis;
        LIZ().storeLong("last_show_guide_time", jCurrentTimeMillis);
        if (c0xai == null) {
            return;
        }
        Aweme aweme2 = c0xai.getAweme();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", c0xai.getEventType());
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", aid);
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            uid = author.getUid();
        }
        eventMapBuilderNewBuilder2.appendParam("author_id", uid);
        eventMapBuilderNewBuilder2.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(c0xai.getPageType(), aweme2)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_pub_guide_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuPostGuideHelper", "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuPostGuideHelper", "reportGuideShow", "(Lcom/ss/android/ugc/aweme/feed/danmaku/IDanmakuQModel;)V", "0");
    }
}
