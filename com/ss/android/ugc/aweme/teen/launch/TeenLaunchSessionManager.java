package com.ss.android.ugc.aweme.teen.launch;

import X.C1305680jyN;
import X.C997103oM;
import com.GlobalProxyLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes22.dex */
public final class TeenLaunchSessionManager {
    public static final TeenLaunchSessionManager LIZ = new TeenLaunchSessionManager();
    public static final ConcurrentHashMap<Long, TeenLaunchSession> LIZIZ = new ConcurrentHashMap<>();
    public static boolean LIZJ;

    public final boolean isChangeEnterTeenMode() {
        return LIZJ;
    }

    public static TeenLaunchSession LIZLLL(long j) {
        return LIZIZ.get(Long.valueOf(j));
    }

    public static void LIZJ(long j) {
        TeenLaunchSession teenLaunchSession = LIZIZ.get(Long.valueOf(j));
        if (teenLaunchSession != null) {
            if (teenLaunchSession.LJ <= 0) {
                teenLaunchSession.LJ = System.currentTimeMillis();
                teenLaunchSession.LJI.put("app_start_timestamp", Long.valueOf(C997103oM.LIZ.LJIIIIZZ));
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new TeenLaunchSessionManager$endSessionAndReport$1(j, teenLaunchSession, null), 3, null);
        }
    }

    public static TeenLaunchSession LJI(boolean z) {
        LIZJ = z;
        TeenLaunchSession teenLaunchSession = new TeenLaunchSession(z);
        if (teenLaunchSession.LIZLLL <= 0) {
            teenLaunchSession.LIZLLL = System.currentTimeMillis();
        }
        LIZIZ.put(Long.valueOf(teenLaunchSession.LIZIZ), teenLaunchSession);
        return teenLaunchSession;
    }

    public static void LJ(TeenLaunchSession teenLaunchSession) {
        long j;
        long j2;
        long j3;
        long j4;
        if (teenLaunchSession.LIZJ == TeenLaunchType.UNKNOWN) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", teenLaunchSession.LIZJ.getDesc());
        eventMapBuilderNewBuilder.appendParam("is_change", teenLaunchSession.isChange() ? 1 : 0);
        if (!teenLaunchSession.isChange() && teenLaunchSession.LIZJ == TeenLaunchType.COLD) {
            j = teenLaunchSession.LJ;
            j2 = C997103oM.LIZ.LJIIIIZZ;
        } else {
            j = teenLaunchSession.LJ;
            j2 = teenLaunchSession.LIZLLL;
        }
        eventMapBuilderNewBuilder.appendParam("duration", j - j2);
        ArrayList arrayList = new ArrayList();
        Collection<C1305680jyN> collectionValues = teenLaunchSession.LJFF.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1305680jyN c1305680jyN = (C1305680jyN) it2.next();
            long j5 = c1305680jyN.LIZIZ;
            if (j5 > 0) {
                long j6 = c1305680jyN.LIZJ;
                if (j6 > 0) {
                    eventMapBuilderNewBuilder.appendParam(c1305680jyN.LIZ, j6 - j5);
                }
            }
        }
        for (Map.Entry<String, Object> entry : teenLaunchSession.LJII.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Long) {
                eventMapBuilderNewBuilder.appendParam(key, ((Number) value).longValue());
            } else if (value instanceof Integer) {
                eventMapBuilderNewBuilder.appendParam(key, ((Number) value).intValue());
            } else if (value instanceof String) {
                eventMapBuilderNewBuilder.appendParam(key, (String) value);
            } else if (value instanceof Boolean) {
                eventMapBuilderNewBuilder.appendParam(key, ((Boolean) value).booleanValue() ? 1 : 0);
            } else {
                EnsureManager.ensureNotReachHere("teen_launch_reportSession,unknown_extra=[" + value.getClass().getSimpleName() + ']');
            }
        }
        TeenLaunchType teenLaunchType = teenLaunchSession.LIZJ;
        if (teenLaunchType == TeenLaunchType.COLD) {
            long jLIZJ = teenLaunchSession.LIZJ("app_start_timestamp");
            C1305680jyN c1305680jyNLIZLLL = teenLaunchSession.LIZLLL("section_activity_create");
            if (c1305680jyNLIZLLL != null) {
                long j7 = c1305680jyNLIZLLL.LIZIZ;
                if (j7 > 0) {
                    eventMapBuilderNewBuilder.appendParam("app_start_to_activity_create", j7 - jLIZJ);
                }
            }
            C1305680jyN c1305680jyNLIZLLL2 = teenLaunchSession.LIZLLL("section_first_frame");
            if (c1305680jyNLIZLLL2 != null) {
                long j8 = c1305680jyNLIZLLL2.LIZIZ;
                if (j8 > 0) {
                    eventMapBuilderNewBuilder.appendParam("app_start_to_first_frame", j8 - jLIZJ);
                }
            }
            C1305680jyN c1305680jyNLIZLLL3 = teenLaunchSession.LIZLLL("section_activity_window_focused");
            if (c1305680jyNLIZLLL3 != null) {
                long j9 = c1305680jyNLIZLLL3.LIZIZ;
                if (j9 > 0) {
                    eventMapBuilderNewBuilder.appendParam("app_start_to_window_focused", j9 - jLIZJ);
                }
            }
            long jLIZJ2 = teenLaunchSession.LIZJ("key_video_first_frame_point");
            if (jLIZJ2 > 0) {
                eventMapBuilderNewBuilder.appendParam("app_start_to_video_first_frame", jLIZJ2 - jLIZJ);
            }
        } else if (teenLaunchType == TeenLaunchType.WARM) {
            C1305680jyN c1305680jyNLIZLLL4 = teenLaunchSession.LIZLLL("section_activity_create");
            if (c1305680jyNLIZLLL4 != null) {
                j4 = c1305680jyNLIZLLL4.LIZIZ;
            } else {
                j4 = -1;
            }
            C1305680jyN c1305680jyNLIZLLL5 = teenLaunchSession.LIZLLL("section_first_frame");
            if (c1305680jyNLIZLLL5 != null) {
                long j10 = c1305680jyNLIZLLL5.LIZIZ;
                if (j10 > 0) {
                    eventMapBuilderNewBuilder.appendParam("activity_create_to_first_frame", j10 - j4);
                }
            }
            C1305680jyN c1305680jyNLIZLLL6 = teenLaunchSession.LIZLLL("section_activity_window_focused");
            if (c1305680jyNLIZLLL6 != null) {
                long j11 = c1305680jyNLIZLLL6.LIZIZ;
                if (j11 > 0) {
                    eventMapBuilderNewBuilder.appendParam("activity_create_to_window_focused", j11 - j4);
                }
            }
            long jLIZJ3 = teenLaunchSession.LIZJ("key_video_first_frame_point");
            if (jLIZJ3 > 0) {
                eventMapBuilderNewBuilder.appendParam("activity_create_to_video_first_frame", jLIZJ3 - j4);
            }
        } else if (teenLaunchType == TeenLaunchType.HOT) {
            C1305680jyN c1305680jyNLIZLLL7 = teenLaunchSession.LIZLLL("section_activity_start");
            if (c1305680jyNLIZLLL7 != null) {
                j3 = c1305680jyNLIZLLL7.LIZIZ;
            } else {
                j3 = -1;
            }
            C1305680jyN c1305680jyNLIZLLL8 = teenLaunchSession.LIZLLL("section_activity_window_focused");
            if (c1305680jyNLIZLLL8 != null) {
                long j12 = c1305680jyNLIZLLL8.LIZIZ;
                if (j12 > 0) {
                    eventMapBuilderNewBuilder.appendParam("activity_start_to_window_focused", j12 - j3);
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_teen_launch_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager", "com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager", "reportSession", "(Lcom/ss/android/ugc/aweme/teen/launch/TeenLaunchSession;)V", "0");
    }

    public static void LIZIZ(long j, String sectionName) {
        TeenLaunchSession teenLaunchSessionLIZLLL;
        C1305680jyN c1305680jyNLIZLLL;
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (j > 0 && (teenLaunchSessionLIZLLL = LIZLLL(j)) != null && (c1305680jyNLIZLLL = teenLaunchSessionLIZLLL.LIZLLL(sectionName)) != null) {
            c1305680jyNLIZLLL.LIZJ = System.currentTimeMillis();
        }
    }

    public static void LJFF(long j, String sectionName) {
        TeenLaunchSession teenLaunchSessionLIZLLL;
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (j <= 0 || (teenLaunchSessionLIZLLL = LIZLLL(j)) == null) {
            return;
        }
        C1305680jyN c1305680jyN = new C1305680jyN(sectionName);
        c1305680jyN.LIZIZ = System.currentTimeMillis();
        teenLaunchSessionLIZLLL.LJFF.put(c1305680jyN.LIZ, c1305680jyN);
    }

    public static void LIZ(long j, long j2, long j3, String sectionName) {
        TeenLaunchSession teenLaunchSessionLIZLLL;
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (j <= 0 || (teenLaunchSessionLIZLLL = LIZLLL(j)) == null) {
            return;
        }
        C1305680jyN c1305680jyN = new C1305680jyN(sectionName);
        c1305680jyN.LIZIZ = j2;
        c1305680jyN.LIZJ = j3;
        teenLaunchSessionLIZLLL.LJFF.put(c1305680jyN.LIZ, c1305680jyN);
    }
}
