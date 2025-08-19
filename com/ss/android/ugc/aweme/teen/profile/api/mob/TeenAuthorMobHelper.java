package com.ss.android.ugc.aweme.teen.profile.api.mob;

import X.C1298460jmj;
import X.C1972707hK;
import X.C882420Ycn;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenAuthorMobHelper {
    public static final TeenAuthorMobHelper LIZ = new TeenAuthorMobHelper();
    public static long LIZIZ;

    public final void mobAuthorStayTime(boolean z, String str) {
        if (!TextUtils.equals(str, "others_homepage")) {
            return;
        }
        if (z) {
            LIZIZ = SystemClock.elapsedRealtime();
            return;
        }
        if (LIZIZ == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - LIZIZ;
        LIZIZ = 0L;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("stay_time", mapBuilder);
    }

    public static void LIZ(HashMap map, Aweme aweme, String str, String str2) {
        String aid;
        String authorUid;
        String authorUid2;
        String requestId;
        String requestId2;
        int minorSubscribeStatus;
        Integer numValueOf;
        HashMap<String, String> mobParams;
        User author;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String str3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            authorUid2 = aweme.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid2);
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId2 = aweme.getRequestId();
        } else {
            requestId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(requestId2));
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            minorSubscribeStatus = author.getMinorSubscribeStatus();
        } else {
            minorSubscribeStatus = 0;
        }
        eventMapBuilderNewBuilder.appendParam("if_follow", String.valueOf(minorSubscribeStatus));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (aweme != null && (mobParams = aweme.getMobParams()) != null) {
            str3 = mobParams.get("inner_rank");
        }
        eventMapBuilderNewBuilder.appendParam("inner_rank", str3);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("enter_personal_detail", mapBuilder);
    }
}
