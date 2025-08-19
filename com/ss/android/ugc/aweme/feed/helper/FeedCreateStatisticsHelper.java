package com.ss.android.ugc.aweme.feed.helper;

import X.C142T;
import X.C19WD;
import X.C1BXO;
import X.C202365140a;
import X.C202366140b;
import X.C202367140c;
import X.InterfaceC1676750tcs;
import X.InterfaceC19405510pG;
import android.os.Looper;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedCreateStatisticsHelper {
    public static final FeedCreateStatisticsHelper LIZ = new FeedCreateStatisticsHelper();
    public static final Set<C202365140a> LIZIZ = new LinkedHashSet();

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ(Fragment fragment) {
        if (fragment instanceof C19WD) {
            return "homepage_follow";
        }
        if (fragment instanceof InterfaceC1676750tcs) {
            return "homepage_hot";
        }
        if (fragment instanceof C1BXO) {
            return ((C1BXO) fragment).g();
        }
        if (fragment instanceof InterfaceC19405510pG) {
            return ((InterfaceC19405510pG) fragment).g();
        }
        return "unknown";
    }

    public static boolean LIZJ(Fragment fragment, String str) {
        C142T c142t = C142T.LIZ;
        String strLIZIZ = LIZIZ(fragment);
        c142t.getClass();
        if (!C142T.LIZ(strLIZIZ, str)) {
            return true;
        }
        Set<C202365140a> set = LIZIZ;
        if (set.size() >= 10) {
            ALog.i("FeedCreateStatistics", CollectionsKt___CollectionsKt.joinToString$default(set, null, null, null, 0, null, new ALambdaS924S0100000_40(fragment, 77), 31, null));
            set.clear();
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) || fragment == null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJ(Fragment fragment, String methodName) {
        C202365140a next;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        LIZ.getClass();
        if (LIZJ(fragment, methodName)) {
            return;
        }
        C202365140a c202365140a = new C202365140a(LIZIZ(fragment), "lifecycle");
        if (Intrinsics.areEqual(methodName, "onAttach")) {
            LIZIZ.add(c202365140a);
        }
        Iterator<C202365140a> it = LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next, c202365140a)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C202365140a c202365140a2 = next;
        if (c202365140a2 == null) {
            return;
        }
        c202365140a2.LIZJ.add(new C202367140c(methodName));
    }

    @JvmStatic
    public static final void LIZ(Fragment fragment, Integer num) {
        C202365140a next;
        C202367140c c202367140c;
        C202366140b c202366140b;
        Long lValueOf;
        Set<C202367140c> set;
        C202367140c next2;
        LIZ.getClass();
        if (LIZJ(fragment, "onFirstFrame")) {
            return;
        }
        C202365140a c202365140a = new C202365140a(LIZIZ(fragment), "first_frame");
        Iterator<C202365140a> it = LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next, c202365140a)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C202365140a c202365140a2 = next;
        if (c202365140a2 != null && (set = c202365140a2.LIZJ) != null) {
            Iterator<C202367140c> it2 = set.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(next2.LIZ, "onFirstFrame")) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            c202367140c = next2;
        } else {
            c202367140c = null;
        }
        if ((c202367140c instanceof C202366140b) && (c202366140b = (C202366140b) c202367140c) != null) {
            c202366140b.LIZIZ = SystemClock.elapsedRealtime();
            c202366140b.LIZLLL = num;
            LIZ.getClass();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            for (C202367140c c202367140c2 : c202365140a2.LIZJ) {
                long j = c202367140c2.LIZIZ;
                if (j != 0 && (lValueOf = Long.valueOf(j - c202367140c2.LIZJ)) != null) {
                    eventMapBuilder.appendParam(c202367140c2.LIZ, lValueOf.longValue());
                }
                if (c202367140c2 instanceof C202366140b) {
                    C202366140b c202366140b2 = (C202366140b) c202367140c2;
                    Integer num2 = c202366140b2.LIZLLL;
                    if (num2 != null) {
                        eventMapBuilder.appendParam("is_from_familiar_cache", num2.intValue());
                    }
                    Boolean bool = c202366140b2.LJ;
                    if (bool != null) {
                        eventMapBuilder.appendParam("is_class_loaded", bool.booleanValue() ? 1 : 0);
                    }
                }
            }
            eventMapBuilder.appendParam("enter_from", c202365140a2.LIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_lifecycle_methods_execution", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper", "com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper", "finishFrameMethodStatistics", "(Lcom/ss/android/ugc/aweme/feed/helper/FeedCreateStatisticsHelper$FeedCreateStatisticsItem;)V", "0");
            CollectionsKt__MutableCollectionsKt.removeAll(LIZIZ, new ALambdaS924S0100000_40(c202365140a2, 75));
        }
    }

    @JvmStatic
    public static final void LIZLLL(Fragment fragment, String methodName) {
        C202365140a next;
        Set<C202367140c> set;
        C202367140c next2;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        LIZ.getClass();
        if (LIZJ(fragment, methodName)) {
            return;
        }
        C202365140a c202365140a = new C202365140a(LIZIZ(fragment), "lifecycle");
        Iterator<C202365140a> it = LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next, c202365140a)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C202365140a c202365140a2 = next;
        if (c202365140a2 != null && (set = c202365140a2.LIZJ) != null) {
            Iterator<C202367140c> it2 = set.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(next2.LIZ, methodName)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C202367140c c202367140c = next2;
            if (c202367140c != null) {
                c202367140c.LIZIZ = SystemClock.elapsedRealtime();
                LIZ.getClass();
                if (Intrinsics.areEqual(methodName, "onViewCreated")) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    for (C202367140c c202367140c2 : c202365140a2.LIZJ) {
                        long j = c202367140c2.LIZIZ;
                        if (j != 0 && (lValueOf = Long.valueOf(j - c202367140c2.LIZJ)) != null) {
                            eventMapBuilder.appendParam(c202367140c2.LIZ, lValueOf.longValue());
                        }
                    }
                    eventMapBuilder.appendParam("enter_from", c202365140a2.LIZ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_lifecycle_methods_execution", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper", "com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper", "finishLifecycleMethodStatistics", "(Lcom/ss/android/ugc/aweme/feed/helper/FeedCreateStatisticsHelper$FeedCreateStatisticsItem;)V", "0");
                    CollectionsKt__MutableCollectionsKt.removeAll(LIZIZ, new ALambdaS924S0100000_40(c202365140a2, 76));
                }
            }
        }
    }
}
