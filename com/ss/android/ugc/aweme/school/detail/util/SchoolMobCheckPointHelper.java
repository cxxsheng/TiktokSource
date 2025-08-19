package com.ss.android.ugc.aweme.school.detail.util;

import X.C1972707hK;
import X.C2025607pr;
import X.C2025707ps;
import X.C21629519e6;
import X.C8398039t;
import X.InterfaceC1992507kW;
import X.RunnableC2025507pq;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS941S0100000_4;

/* loaded from: classes45.dex */
public final class SchoolMobCheckPointHelper {
    public static FeedParam LIZ;
    public static long LIZIZ;
    public static Aweme LIZJ;
    public static int LIZLLL = 1;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(858));
    public static final RunnableC2025507pq LJFF = RunnableC2025507pq.a;

    public static void LIZIZ() {
        String nickname;
        FeedParam feedParam;
        User author;
        User author2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopLog: aweme(");
        Aweme aweme = LIZJ;
        String nickname2 = null;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(") enterFrom(");
        sb.append("school_detail");
        sb.append(") order(");
        sb.append(LIZLLL);
        sb.append(") playTime(");
        sb.append(LIZIZ);
        sb.append(')');
        StringBuilderCache.release(sb);
        if (LIZIZ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("logPlayTime: aweme(");
            Aweme aweme2 = LIZJ;
            if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                nickname2 = author.getNickname();
            }
            sb2.append(nickname2);
            sb2.append(") tempEnterFrom(");
            sb2.append("school_detail");
            sb2.append(") searchID(");
            sb2.append("");
            sb2.append(") dur(");
            sb2.append(jCurrentTimeMillis);
            sb2.append(')');
            StringBuilderCache.release(sb2);
            Aweme aweme3 = LIZJ;
            if (aweme3 != null && (feedParam = LIZ) != null) {
                VideoPlayTimeEvent videoPlayTimeEvent = new VideoPlayTimeEvent();
                videoPlayTimeEvent.LJJJJL(aweme3);
                videoPlayTimeEvent.LJJJLIIL = jCurrentTimeMillis;
                videoPlayTimeEvent.LIZJ = feedParam.getEventType();
                videoPlayTimeEvent.LJJIL = feedParam.getSearchId();
                videoPlayTimeEvent.LLIIL = feedParam.getmImprId();
                C21629519e6.LJJJJLI(aweme3);
                videoPlayTimeEvent.LJJLIIJ = feedParam.getPreviousPage();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                videoPlayTimeEvent.LJ("is_card", ProfileManager.VERSION, c8398039t);
                videoPlayTimeEvent.LJ("log_pb", C1972707hK.LIZ.LIZIZ(aweme3.getRequestId()), c8398039t);
                videoPlayTimeEvent.appendExtraParams(feedParam.logExtra);
                SchoolService schoolService = SchoolService.INSTANCE;
                C2025607pr c2025607pr = new C2025607pr();
                c2025607pr.LIZ = feedParam.getEventType();
                schoolService.LJ(aweme3, new C2025707ps(c2025607pr), new ALambdaS941S0100000_4(videoPlayTimeEvent, 84));
                videoPlayTimeEvent.post();
            }
            LIZIZ = 0L;
            QmiHandler.removeCallbacks2((Handler) LJ.getValue(), LJFF);
            LIZLLL = 0;
        }
    }

    public static void LIZ(Aweme aweme, FeedParam feedParam) {
        String nickname;
        User author;
        LIZJ = aweme;
        LIZ = feedParam;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLog: aweme(");
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(") enterFrom(");
        sb.append("school_detail");
        sb.append(") order(");
        sb.append(LIZLLL);
        sb.append(") playTime(");
        sb.append(LIZIZ);
        sb.append(')');
        StringBuilderCache.release(sb);
        LIZLLL = 1;
        LIZIZ = System.currentTimeMillis();
    }
}
