package com.ss.android.ugc.aweme.album.importpipeline;

import X.C0QQ5;
import X.C0QZ8;
import X.C0REM;
import X.C0UAS;
import X.C1879630yu6;
import X.C1880570yvc;
import X.C1880610yvg;
import X.C1880650yvk;
import X.C1G59;
import X.C421990GZu;
import X.C679300Qdx;
import X.InterfaceC1880400yvL;
import X.InterfaceC679290Qdw;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.TarotDataSources;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class TarotV2 {
    public static final C0QZ8 LJIIIZ = new C0QZ8();
    public static final HashMap<String, TarotV2> LJIIJ = new HashMap<>();
    public final String LIZ;
    public final C0REM LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final Lazy LJI;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 187));
    public final LinkedHashMap<Uri, C0QQ5<C1879630yu6>> LJII = new LinkedHashMap<>();
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 188));

    public final C1880610yvg LIZLLL() {
        return (C1880610yvg) this.LJFF.getValue();
    }

    public final void LIZIZ() {
        try {
            ((InterfaceC679290Qdw) this.LJI.getValue()).cancel();
            ((C1880650yvk) this.LJIIIIZZ.getValue()).LIZIZ();
            this.LJII.clear();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.TarotV2", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LJ() {
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJII.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (Object obj : CollectionsKt___CollectionsKt.toList(collectionValues)) {
            if (!((C0QQ5) obj).LIZLLL()) {
                if (obj == null) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final void LJFF() {
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJII.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = CollectionsKt___CollectionsKt.toList(collectionValues).iterator();
        while (it.hasNext()) {
            ((C0QQ5) it.next()).close();
        }
        this.LJII.clear();
        ((C1880650yvk) this.LJIIIIZZ.getValue()).LIZIZ();
    }

    public final List<C1879630yu6> LJIIIZ() {
        ArrayList arrayList = new ArrayList();
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJII.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(collectionValues);
        Iterator<C1880570yvc> it = LIZLLL().LIZ.iterator();
        while (it.hasNext()) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJII.get(it.next().LIZ);
            if (c0qq5 != null) {
                arrayList.add(c0qq5);
                mutableSet.remove(c0qq5);
            }
        }
        if (!mutableSet.isEmpty()) {
            for (Map.Entry<Uri, C0QQ5<C1879630yu6>> entry : this.LJII.entrySet()) {
                if (mutableSet.contains(entry.getValue())) {
                    mutableSet.remove(entry.getValue());
                    arrayList.add(entry.getValue());
                }
            }
        }
        return TarotDataSources.LIZ(arrayList);
    }

    public final Pair<List<C1879630yu6>, List<Throwable>> LJIIJ() {
        ArrayList arrayList = new ArrayList();
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJII.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(collectionValues);
        Iterator<C1880570yvc> it = LIZLLL().LIZ.iterator();
        while (it.hasNext()) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJII.get(it.next().LIZ);
            if (c0qq5 != null) {
                arrayList.add(c0qq5);
                mutableSet.remove(c0qq5);
            }
        }
        if (!mutableSet.isEmpty()) {
            for (Map.Entry<Uri, C0QQ5<C1879630yu6>> entry : this.LJII.entrySet()) {
                if (mutableSet.contains(entry.getValue())) {
                    mutableSet.remove(entry.getValue());
                    arrayList.add(entry.getValue());
                }
            }
        }
        return TarotDataSources.LIZIZ(arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    public final List<C1879630yu6> LJII() throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJII.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(collectionValues);
        Iterator<C1880570yvc> it = LIZLLL().LIZ.iterator();
        while (it.hasNext()) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJII.get(it.next().LIZ);
            if (c0qq5 != null) {
                arrayList.add(c0qq5);
                mutableSet.remove(c0qq5);
            }
        }
        if (!mutableSet.isEmpty()) {
            for (Map.Entry<Uri, C0QQ5<C1879630yu6>> entry : this.LJII.entrySet()) {
                if (mutableSet.contains(entry.getValue())) {
                    mutableSet.remove(entry.getValue());
                    arrayList.add(entry.getValue());
                }
            }
        }
        Lazy lazy = TarotDataSources.LIZ;
        ArrayList arrayList2 = new ArrayList(arrayList);
        final CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CopyOnWriteArrayList();
        Iterator it2 = arrayList2.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ((C0QQ5) it2.next()).LIZJ(new InterfaceC1880400yvL<Object>() { // from class: X.0Qds
                @Override // X.InterfaceC1880400yvL
                public final void LJFF(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZJ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZLLL(AbstractC1880370yvI observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LJ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZ(AbstractC1880370yvI observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    countDownLatch.countDown();
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZIZ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    objectRef.element.add(observable.getFailureCause());
                    countDownLatch.countDown();
                }
            });
        }
        countDownLatch.await();
        if (!(!((Collection) objectRef.element).isEmpty())) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                C0QQ5 c0qq52 = (C0QQ5) it3.next();
                if (c0qq52.hasResult() && c0qq52.getResult() != null) {
                    Object result = c0qq52.getResult();
                    Intrinsics.checkNotNull(result);
                    arrayList3.add(result);
                }
            }
            C0UAS c0uas = C0UAS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitForSyncResult finalResults : ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append("  taskSource : ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C1G59.LJIILIIL(c0uas, StringBuilderCache.release(sb));
            return arrayList3;
        }
        throw new RuntimeException((Throwable) CollectionsKt___CollectionsKt.first((List) objectRef.element));
    }

    public final C0QQ5<C1879630yu6> LIZJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri uriLIZIZ = C421990GZu.LIZIZ(uri);
        if (!this.LJII.containsKey(uriLIZIZ)) {
            Lazy lazy = TarotDataSources.LIZ;
            IllegalStateException illegalStateException = new IllegalStateException("task not added to pipeline yet");
            C679300Qdx c679300Qdx = new C679300Qdx();
            c679300Qdx.LJII(illegalStateException);
            return c679300Qdx;
        }
        C0QQ5<C1879630yu6> c0qq5 = this.LJII.get(uriLIZIZ);
        Intrinsics.checkNotNull(c0qq5);
        return c0qq5;
    }

    public final void LJI(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri uriLIZIZ = C421990GZu.LIZIZ(uri);
        if (this.LJII.containsKey(uriLIZIZ)) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJII.get(uriLIZIZ);
            if (c0qq5 != null) {
                c0qq5.close();
            }
            this.LJII.remove(uriLIZIZ);
        }
        ((C1880650yvk) this.LJIIIIZZ.getValue()).LIZJ(new C1880570yvc(1, uriLIZIZ));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    public final List<C1879630yu6> LJIIIIZZ(TarotProcessorScene... tarotProcessorScene) {
        Intrinsics.checkNotNullParameter(tarotProcessorScene, "tarotProcessorScene");
        final List tarotProcessorSceneList = ArraysKt___ArraysKt.toList(tarotProcessorScene);
        ArrayList arrayList = new ArrayList();
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJII.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(collectionValues);
        Iterator<C1880570yvc> it = LIZLLL().LIZ.iterator();
        while (it.hasNext()) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJII.get(it.next().LIZ);
            if (c0qq5 != null) {
                arrayList.add(c0qq5);
                mutableSet.remove(c0qq5);
            }
        }
        if (!mutableSet.isEmpty()) {
            for (Map.Entry<Uri, C0QQ5<C1879630yu6>> entry : this.LJII.entrySet()) {
                if (mutableSet.contains(entry.getValue())) {
                    mutableSet.remove(entry.getValue());
                    arrayList.add(entry.getValue());
                }
            }
        }
        long jLongValue = ((Number) TarotDataSources.LIZ.getValue()).longValue();
        Intrinsics.checkNotNullParameter(tarotProcessorSceneList, "tarotProcessorSceneList");
        final ArrayList arrayList2 = new ArrayList(arrayList);
        final CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CopyOnWriteArrayList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new CopyOnWriteArrayList();
        Iterator it2 = arrayList2.iterator();
        final int i = 0;
        while (it2.hasNext()) {
            ((C0QQ5) it2.next()).LIZJ(new InterfaceC1880400yvL<Object>() { // from class: X.0Qdr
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
                    C0UAS c0uas = C0UAS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("waitForStageFinished onCancel ");
                    sb.append(i);
                    C1G59.LJI(c0uas, StringBuilderCache.release(sb));
                    countDownLatch.countDown();
                }

                @Override // X.InterfaceC1880400yvL
                public final void LJFF(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    try {
                        Object result = observable.getResult();
                        if (observable.LJ(tarotProcessorSceneList) && result != null) {
                            objectRef.element.add(result);
                            C1G59.LJIILIIL(C0UAS.LIZIZ, "waitForStageFinished  onResult success: " + i + ", count " + arrayList2.size());
                            countDownLatch.countDown();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.co.TarotDataSources$waitForStageFinished$3", "ores", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJI(C0UAS.LIZIZ, "waitForStageFinished onResult error " + i + " : " + e.getMessage());
                        countDownLatch.countDown();
                    }
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZIZ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    try {
                        Object result = observable.getResult();
                        if (observable.LJ(tarotProcessorSceneList) && result != null) {
                            objectRef.element.add(result);
                            C1G59.LJIILIIL(C0UAS.LIZIZ, "waitForStageFinished onFailure getResult success: " + i + ", count " + arrayList2.size());
                            countDownLatch.countDown();
                            return;
                        }
                        Throwable failureCause = observable.getFailureCause();
                        if (failureCause != null) {
                            C1G59.LJI(C0UAS.LIZIZ, observable.getResult() + " onFailure error " + i + " : " + failureCause.getMessage());
                            objectRef2.element.add(failureCause);
                        }
                        countDownLatch.countDown();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.co.TarotDataSources$waitForStageFinished$3", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJI(C0UAS.LIZIZ, "waitForStageFinished onFailure error " + i + ": " + e.getMessage());
                        countDownLatch.countDown();
                    }
                }
            });
            i++;
        }
        try {
            if (!countDownLatch.await(jLongValue, TimeUnit.SECONDS)) {
                C1G59.LJI(C0UAS.LIZIZ, "waitForStageFinished timeout");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.co.tar1", "wafosta6fin2", "java/lang/Exception", ProfileManager.VERSION);
            C0UAS c0uas = C0UAS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitForStageFinished ");
            sb.append(e);
            C1G59.LJI(c0uas, StringBuilderCache.release(sb));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            C0QQ5 c0qq52 = (C0QQ5) it3.next();
            if (c0qq52.hasResult() && c0qq52.getResult() != null) {
                Object result = c0qq52.getResult();
                Intrinsics.checkNotNull(result);
                arrayList3.add(result);
            }
        }
        C0UAS c0uas2 = C0UAS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("waitForStageFinished finalResults : ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb2.append("  taskSource : ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C1G59.LJIILIIL(c0uas2, StringBuilderCache.release(sb2));
        return arrayList3;
    }

    public final void LIZ(int i, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri uriLIZIZ = C421990GZu.LIZIZ(uri);
        if (this.LJII.containsKey(uriLIZIZ)) {
            Intrinsics.checkNotNull(this.LJII.get(uriLIZIZ));
            return;
        }
        C1880570yvc c1880570yvc = new C1880570yvc(i, uriLIZIZ);
        ((C1880650yvk) this.LJIIIIZZ.getValue()).LIZ(c1880570yvc);
        this.LJII.put(c1880570yvc.LIZ, ((InterfaceC679290Qdw) this.LJI.getValue()).LIZJ(c1880570yvc));
        Intrinsics.checkNotNull(this.LJII.get(c1880570yvc.LIZ));
    }

    public TarotV2(String str, Context context, C0REM c0rem, Integer num, String str2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = c0rem;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = bool;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, context, 26));
    }
}
