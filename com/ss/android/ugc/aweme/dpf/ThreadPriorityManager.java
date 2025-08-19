package com.ss.android.ugc.aweme.dpf;

import X.C1275930jCO;
import X.C1277850jFU;
import Y.AConsumerS114S0100000_27;
import androidx.core.util.Pools;
import com.bytedance.ies.ugc.aweme.network.NetworkService;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager$threadAdjustLog$1;
import com.ss.android.ugc.aweme.dpf.ThreadPrioritySetter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class ThreadPriorityManager {
    public static final ThreadPriorityManager$threadAdjustLog$1 LIZ = new ThreadPriorityManager$threadAdjustLog$1();
    public static final Pools.SynchronizedPool<C1277850jFU> LIZIZ = new Pools.SynchronizedPool<>(20);
    public static final PublishSubject<C1277850jFU> LIZJ;

    static {
        PublishSubject<C1277850jFU> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZJ = publishSubjectCreate;
        Predicate<? super C1277850jFU> predicate = new Predicate() { // from class: X.0jFV
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                C1277850jFU info = (C1277850jFU) obj;
                Intrinsics.checkNotNullParameter(info, "info");
                C1277850jFU c1277850jFU = (C1277850jFU) ThreadPriorityManager.LIZ.get((Object) info.LIZIZ);
                if (c1277850jFU != null) {
                    ThreadPrioritySetter threadPrioritySetter = c1277850jFU.LIZ;
                    if ((threadPrioritySetter == info.LIZ || threadPrioritySetter.getPriority() - info.LIZ.getPriority() >= 0) && c1277850jFU.LJI >= System.currentTimeMillis()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
        };
        final boolean z = false;
        Observable<C1277850jFU> observableFilter = publishSubjectCreate.filter(predicate).filter(new Predicate() { // from class: X.0jCz
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                C1277850jFU info = (C1277850jFU) obj;
                Intrinsics.checkNotNullParameter(info, "info");
                if (z) {
                    return StringsKt__StringsJVMKt.startsWith$default(info.LIZIZ, "RenderThread", false, 2, null);
                }
                if (StringsKt__StringsJVMKt.startsWith$default(info.LIZIZ, "RenderThread", false, 2, null)) {
                    return false;
                }
                return true;
            }
        }).filter(LIZ(false));
        Consumer<? super C1277850jFU> consumer = new Consumer() { // from class: X.0jFT
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C1277850jFU c1277850jFU = (C1277850jFU) obj;
                ThreadPriorityManager$threadAdjustLog$1 threadPriorityManager$threadAdjustLog$1 = ThreadPriorityManager.LIZ;
                c1277850jFU.LJFF = System.currentTimeMillis();
                int i = C1277870jFW.LIZ[c1277850jFU.LIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            c1277850jFU.LJI = System.currentTimeMillis() + 5000;
                        } else {
                            c1277850jFU.LJI = System.currentTimeMillis() + LivePhotoEditExperiments.DEFAULT;
                        }
                    } else {
                        c1277850jFU.LJI = System.currentTimeMillis() + CameraPositionSearchWaitTime.DEFAULT;
                    }
                } else {
                    c1277850jFU.LJI = System.currentTimeMillis() + 1;
                }
                ThreadPriorityManager.LIZ.put(c1277850jFU.LIZIZ, c1277850jFU);
                if (StringsKt__StringsJVMKt.startsWith$default(c1277850jFU.LIZIZ, "\\", false, 2, null)) {
                    String str = c1277850jFU.LIZIZ;
                    if (str.length() >= 2) {
                        Intrinsics.checkNotNullExpressionValue(str.substring(1), "substring(...)");
                    }
                }
            }
        };
        observableFilter.doOnNext(consumer).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(49), 30), new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(50), 30));
        final boolean z2 = true;
        publishSubjectCreate.filter(predicate).filter(new Predicate() { // from class: X.0jCz
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                C1277850jFU info = (C1277850jFU) obj;
                Intrinsics.checkNotNullParameter(info, "info");
                if (z2) {
                    return StringsKt__StringsJVMKt.startsWith$default(info.LIZIZ, "RenderThread", false, 2, null);
                }
                if (StringsKt__StringsJVMKt.startsWith$default(info.LIZIZ, "RenderThread", false, 2, null)) {
                    return false;
                }
                return true;
            }
        }).filter(LIZ(false)).doOnNext(consumer).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(51), 30), new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(52), 30));
        if (((Boolean) ThreadPrioChromiumUseNetworkAB.LIZ.getValue()).booleanValue()) {
            publishSubjectCreate.filter(predicate).filter(LIZ(true)).doOnNext(consumer).buffer(3).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(NetworkService.LJI(), 28), 30), new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(48), 30));
        }
    }

    public static Predicate LIZ(final boolean z) {
        if (((Boolean) ThreadPrioChromiumUseNetworkAB.LIZ.getValue()).booleanValue()) {
            return new Predicate() { // from class: X.0jFX
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    C1277850jFU info = (C1277850jFU) obj;
                    Intrinsics.checkNotNullParameter(info, "info");
                    if (z) {
                        if (Intrinsics.areEqual(info.LIZIZ, "ChromiumNet") || Intrinsics.areEqual(info.LIZIZ, "ChromiumIO") || Intrinsics.areEqual(info.LIZIZ, "CronetInit")) {
                            return true;
                        }
                        return false;
                    }
                    if (!Intrinsics.areEqual(info.LIZIZ, "ChromiumNet") && !Intrinsics.areEqual(info.LIZIZ, "ChromiumIO") && !Intrinsics.areEqual(info.LIZIZ, "CronetInit")) {
                        return true;
                    }
                    return false;
                }
            };
        }
        return new Predicate() { // from class: X.0j0c
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                Intrinsics.checkNotNullParameter(obj, "<unused var>");
                return true;
            }
        };
    }

    public static void LIZIZ(int i, List basicTaskList) {
        ThreadPrioritySetter threadPrioritySetter;
        ThreadPrioritySetter threadPrioritySetter2;
        Intrinsics.checkNotNullParameter(basicTaskList, "basicTaskList");
        Iterator it = basicTaskList.iterator();
        while (it.hasNext()) {
            C1275930jCO c1275930jCO = (C1275930jCO) it.next();
            C1277850jFU c1277850jFUAcquire = LIZIZ.acquire();
            if (c1277850jFUAcquire != null) {
                ThreadPrioritySetter.Companion.getClass();
                if (i < 5) {
                    threadPrioritySetter2 = ThreadPrioritySetter.LEGACY;
                } else if (i < 10) {
                    threadPrioritySetter2 = ThreadPrioritySetter.ON_PLAYER;
                } else {
                    threadPrioritySetter2 = ThreadPrioritySetter.ON_UI;
                }
                Intrinsics.checkNotNullParameter(threadPrioritySetter2, "<set-?>");
                c1277850jFUAcquire.LIZ = threadPrioritySetter2;
                String taskName = c1275930jCO.LIZ;
                Intrinsics.checkNotNullExpressionValue(taskName, "taskName");
                c1277850jFUAcquire.LIZIZ = taskName;
                c1277850jFUAcquire.LIZJ = c1275930jCO.LIZIZ;
                c1277850jFUAcquire.LIZLLL = c1275930jCO.LIZJ;
                c1277850jFUAcquire.LJ = System.currentTimeMillis();
            } else {
                ThreadPrioritySetter.Companion.getClass();
                if (i < 5) {
                    threadPrioritySetter = ThreadPrioritySetter.LEGACY;
                } else if (i < 10) {
                    threadPrioritySetter = ThreadPrioritySetter.ON_PLAYER;
                } else {
                    threadPrioritySetter = ThreadPrioritySetter.ON_UI;
                }
                String taskName2 = c1275930jCO.LIZ;
                Intrinsics.checkNotNullExpressionValue(taskName2, "taskName");
                c1277850jFUAcquire = new C1277850jFU(threadPrioritySetter, taskName2, c1275930jCO.LIZIZ, c1275930jCO.LIZJ, System.currentTimeMillis());
            }
            LIZJ.onNext(c1277850jFUAcquire);
        }
    }
}
