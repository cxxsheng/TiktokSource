package com.ss.android.ugc.aweme.album.importpipeline.core;

import X.C0QQ5;
import X.C0UAS;
import X.C1G59;
import X.InterfaceC1880400yvL;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class TarotDataSources {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(88));

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    public static List LIZ(List dataSources) throws InterruptedException {
        Intrinsics.checkNotNullParameter(dataSources, "dataSources");
        ArrayList arrayList = new ArrayList(dataSources);
        final CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CopyOnWriteArrayList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new CopyOnWriteArrayList();
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ((C0QQ5) it.next()).LIZJ(new InterfaceC1880400yvL<Object>() { // from class: X.0Qdu
                @Override // X.InterfaceC1880400yvL
                public final void LIZJ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZ(AbstractC1880370yvI observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZLLL(AbstractC1880370yvI observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LJ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    countDownLatch.countDown();
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZIZ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    try {
                        Throwable failureCause = observable.getFailureCause();
                        if (failureCause != null) {
                            objectRef2.element.add(failureCause);
                        }
                    } finally {
                        countDownLatch.countDown();
                    }
                }

                @Override // X.InterfaceC1880400yvL
                public final void LJFF(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    Object result = observable.getResult();
                    if (observable.LIZLLL() && !objectRef.element.contains(result)) {
                        if (result != null) {
                            try {
                                objectRef.element.add(result);
                            } finally {
                                countDownLatch.countDown();
                            }
                        }
                    }
                }
            });
        }
        countDownLatch.await();
        if (!(!((Collection) objectRef2.element).isEmpty())) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                C0QQ5 c0qq5 = (C0QQ5) it2.next();
                if (c0qq5.hasResult() && c0qq5.getResult() != null) {
                    Object result = c0qq5.getResult();
                    Intrinsics.checkNotNull(result);
                    arrayList2.add(result);
                }
            }
            C0UAS c0uas = C0UAS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitForSyncResult finalResults : ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append("  taskSource : ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(dataSources, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C1G59.LJIILIIL(c0uas, StringBuilderCache.release(sb));
            return arrayList2;
        }
        throw new RuntimeException((Throwable) CollectionsKt___CollectionsKt.first((List) objectRef2.element));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    public static Pair LIZIZ(List dataSources) throws InterruptedException {
        Intrinsics.checkNotNullParameter(dataSources, "dataSources");
        ArrayList arrayList = new ArrayList(dataSources);
        final CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CopyOnWriteArrayList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new CopyOnWriteArrayList();
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ((C0QQ5) it.next()).LIZJ(new InterfaceC1880400yvL<Object>() { // from class: X.0Qdv
                @Override // X.InterfaceC1880400yvL
                public final void LIZJ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZ(AbstractC1880370yvI observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZLLL(AbstractC1880370yvI observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LJ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    countDownLatch.countDown();
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZIZ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    try {
                        Throwable failureCause = observable.getFailureCause();
                        if (failureCause != null) {
                            objectRef2.element.add(failureCause);
                        }
                    } finally {
                        countDownLatch.countDown();
                    }
                }

                @Override // X.InterfaceC1880400yvL
                public final void LJFF(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    Object result = observable.getResult();
                    if (observable.LIZLLL() && !objectRef.element.contains(result)) {
                        if (result != null) {
                            try {
                                objectRef.element.add(result);
                            } finally {
                                countDownLatch.countDown();
                            }
                        }
                    }
                }
            });
        }
        countDownLatch.await();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            C0QQ5 c0qq5 = (C0QQ5) it2.next();
            if (c0qq5.hasResult() && c0qq5.getResult() != null) {
                Object result = c0qq5.getResult();
                Intrinsics.checkNotNull(result);
                arrayList2.add(result);
            }
        }
        C0UAS c0uas = C0UAS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("waitForSyncResult finalResults : ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb.append("  taskSource : ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(dataSources, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C1G59.LJIILIIL(c0uas, StringBuilderCache.release(sb));
        return TuplesKt.to(arrayList2, objectRef2.element);
    }
}
