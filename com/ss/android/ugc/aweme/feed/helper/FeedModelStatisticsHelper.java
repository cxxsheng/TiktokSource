package com.ss.android.ugc.aweme.feed.helper;

import X.AnonymousClass1416;
import X.C142T;
import android.os.SystemClock;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedModelStatisticsHelper {
    public static final FeedModelStatisticsHelper LIZ = new FeedModelStatisticsHelper();
    public static final CopyOnWriteArraySet<AnonymousClass1416> LIZIZ = new CopyOnWriteArraySet<>();

    public static void LIZJ(AnonymousClass1416 anonymousClass1416) {
        Long lValueOf;
        if (anonymousClass1416.LJFF <= anonymousClass1416.LJ) {
            LIZIZ.removeAll(SetsKt__SetsJVMKt.setOf(anonymousClass1416));
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("request_type", anonymousClass1416.LIZ);
        eventMapBuilder.appendParam("request_ms", anonymousClass1416.LJFF - anonymousClass1416.LJ);
        eventMapBuilder.appendParam("enter_from", anonymousClass1416.LIZIZ);
        long j = anonymousClass1416.LIZLLL;
        if (j != 0) {
            long j2 = anonymousClass1416.LIZJ;
            if (j2 != 0 && (lValueOf = Long.valueOf(j - j2)) != null) {
                eventMapBuilder.appendParam("handle_data_duration_ms", lValueOf.longValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_api_methods_execution", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper", "com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper", "finishRequest", "(Lcom/ss/android/ugc/aweme/feed/helper/FeedModelStatisticsHelper$FeedModelStatisticsItem;)V", "0");
        CopyOnWriteArraySet<AnonymousClass1416> copyOnWriteArraySet = LIZIZ;
        copyOnWriteArraySet.size();
        copyOnWriteArraySet.removeAll(SetsKt__SetsJVMKt.setOf(anonymousClass1416));
    }

    @JvmStatic
    public static final void LIZ(int i, String str) {
        String str2;
        LIZ.getClass();
        AnonymousClass1416 anonymousClass1416 = null;
        if (i != 1) {
            if (i != 4) {
                return;
            } else {
                str2 = "feed_load_more";
            }
        } else {
            str2 = "feed_refresh";
        }
        C142T.LIZ.getClass();
        if (!C142T.LIZ(str, str2)) {
            return;
        }
        AnonymousClass1416 anonymousClass14162 = new AnonymousClass1416(str2, str);
        Iterator<AnonymousClass1416> it = LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AnonymousClass1416 next = it.next();
            if (Intrinsics.areEqual(next, anonymousClass14162)) {
                anonymousClass1416 = next;
                break;
            }
        }
        AnonymousClass1416 anonymousClass14163 = anonymousClass1416;
        if (anonymousClass14163 == null) {
            return;
        }
        anonymousClass14163.LIZLLL = SystemClock.elapsedRealtime();
        LIZ.getClass();
        LIZJ(anonymousClass14163);
    }

    @JvmStatic
    public static final void LIZLLL(int i, String str) {
        String str2;
        LIZ.getClass();
        if (i != 1) {
            if (i != 4) {
                return;
            } else {
                str2 = "feed_load_more";
            }
        } else {
            str2 = "feed_refresh";
        }
        C142T.LIZ.getClass();
        if (!C142T.LIZ(str, str2)) {
            return;
        }
        AnonymousClass1416 anonymousClass1416 = new AnonymousClass1416(str2, str);
        CopyOnWriteArraySet<AnonymousClass1416> copyOnWriteArraySet = LIZIZ;
        if (copyOnWriteArraySet.size() >= 10) {
            ALog.i("FeedModelStatistic", CollectionsKt___CollectionsKt.joinToString$default(copyOnWriteArraySet, null, null, null, 0, null, AFLambdaS398S0000000_40.get$arr$(52), 31, null));
            copyOnWriteArraySet.clear();
        }
        copyOnWriteArraySet.add(anonymousClass1416);
    }

    @JvmStatic
    public static final void LIZIZ(int i, String str, boolean z) {
        String str2;
        LIZ.getClass();
        AnonymousClass1416 anonymousClass1416 = null;
        if (i != 1) {
            if (i != 4) {
                return;
            } else {
                str2 = "feed_load_more";
            }
        } else {
            str2 = "feed_refresh";
        }
        C142T.LIZ.getClass();
        if (!C142T.LIZ(str, str2)) {
            return;
        }
        AnonymousClass1416 anonymousClass14162 = new AnonymousClass1416(str2, str);
        Iterator<AnonymousClass1416> it = LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AnonymousClass1416 next = it.next();
            if (Intrinsics.areEqual(next, anonymousClass14162)) {
                anonymousClass1416 = next;
                break;
            }
        }
        AnonymousClass1416 anonymousClass14163 = anonymousClass1416;
        if (anonymousClass14163 == null) {
            return;
        }
        anonymousClass14163.LJFF = SystemClock.elapsedRealtime();
        if (z) {
            anonymousClass14163.LIZJ = SystemClock.elapsedRealtime();
        } else {
            LIZ.getClass();
            LIZJ(anonymousClass14163);
        }
    }
}
