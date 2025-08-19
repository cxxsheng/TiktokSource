package com.ss.android.ugc.aweme.album.importpipeline;

import X.C0QQ5;
import X.C0UAS;
import X.C1879630yu6;
import X.C1880570yvc;
import X.C1880610yvg;
import X.C1880650yvk;
import X.C1G59;
import X.C421990GZu;
import X.C676230QXq;
import X.C679300Qdx;
import X.InterfaceC1880400yvL;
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
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class Tarot {
    public static final C676230QXq LJIIIIZZ = new C676230QXq();
    public static final HashMap<String, Tarot> LJIIIZ = new HashMap<>();
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final Lazy LJFF;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 185));
    public final LinkedHashMap<Uri, C0QQ5<C1879630yu6>> LJI = new LinkedHashMap<>();
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 186));

    public final C1880610yvg LIZLLL() {
        return (C1880610yvg) this.LJ.getValue();
    }

    public final void LIZIZ() {
        try {
            ((ImportPipelineFactory) this.LJFF.getValue()).LIZ().cancel();
            ((C1880650yvk) this.LJII.getValue()).LIZIZ();
            this.LJI.clear();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.tar3", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LJ() {
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJI.values();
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
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJI.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = CollectionsKt___CollectionsKt.toList(collectionValues).iterator();
        while (it.hasNext()) {
            ((C0QQ5) it.next()).close();
        }
        this.LJI.clear();
        ((C1880650yvk) this.LJII.getValue()).LIZIZ();
    }

    public final List<C1879630yu6> LJII() {
        ArrayList arrayList = new ArrayList();
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJI.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(collectionValues);
        Iterator<C1880570yvc> it = LIZLLL().LIZ.iterator();
        while (it.hasNext()) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJI.get(it.next().LIZ);
            if (c0qq5 != null) {
                arrayList.add(c0qq5);
                mutableSet.remove(c0qq5);
            }
        }
        if (!mutableSet.isEmpty()) {
            for (Map.Entry<Uri, C0QQ5<C1879630yu6>> entry : this.LJI.entrySet()) {
                if (mutableSet.contains(entry.getValue())) {
                    mutableSet.remove(entry.getValue());
                    arrayList.add(entry.getValue());
                }
            }
        }
        return TarotDataSources.LIZ(arrayList);
    }

    public final Pair<List<C1879630yu6>, List<Throwable>> LJIIIIZZ() {
        ArrayList arrayList = new ArrayList();
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJI.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(collectionValues);
        Iterator<C1880570yvc> it = LIZLLL().LIZ.iterator();
        while (it.hasNext()) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJI.get(it.next().LIZ);
            if (c0qq5 != null) {
                arrayList.add(c0qq5);
                mutableSet.remove(c0qq5);
            }
        }
        if (!mutableSet.isEmpty()) {
            for (Map.Entry<Uri, C0QQ5<C1879630yu6>> entry : this.LJI.entrySet()) {
                if (mutableSet.contains(entry.getValue())) {
                    mutableSet.remove(entry.getValue());
                    arrayList.add(entry.getValue());
                }
            }
        }
        return TarotDataSources.LIZIZ(arrayList);
    }

    public final C0QQ5<C1879630yu6> LIZJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri uriLIZIZ = C421990GZu.LIZIZ(uri);
        if (!this.LJI.containsKey(uriLIZIZ)) {
            Lazy lazy = TarotDataSources.LIZ;
            IllegalStateException illegalStateException = new IllegalStateException("task not added to pipeline yet");
            C679300Qdx c679300Qdx = new C679300Qdx();
            c679300Qdx.LJII(illegalStateException);
            return c679300Qdx;
        }
        C0QQ5<C1879630yu6> c0qq5 = this.LJI.get(uriLIZIZ);
        Intrinsics.checkNotNull(c0qq5);
        return c0qq5;
    }

    public final void LJI(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri uriLIZIZ = C421990GZu.LIZIZ(uri);
        if (this.LJI.containsKey(uriLIZIZ)) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJI.get(uriLIZIZ);
            if (c0qq5 != null) {
                c0qq5.close();
            }
            this.LJI.remove(uriLIZIZ);
        }
        ((C1880650yvk) this.LJII.getValue()).LIZJ(new C1880570yvc(1, uriLIZIZ));
    }

    public static List LJIIJ(Tarot tarot, int i) {
        return tarot.LJIIIZ(i, ((Number) TarotDataSources.LIZ.getValue()).longValue());
    }

    public final C0QQ5 LIZ(int i, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri uriLIZIZ = C421990GZu.LIZIZ(uri);
        if (this.LJI.containsKey(uriLIZIZ)) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJI.get(uriLIZIZ);
            Intrinsics.checkNotNull(c0qq5);
            return c0qq5;
        }
        C1880570yvc c1880570yvc = new C1880570yvc(i, uriLIZIZ);
        ((C1880650yvk) this.LJII.getValue()).LIZ(c1880570yvc);
        this.LJI.put(c1880570yvc.LIZ, ((ImportPipelineFactory) this.LJFF.getValue()).LIZ().LIZJ(c1880570yvc));
        C0QQ5<C1879630yu6> c0qq52 = this.LJI.get(c1880570yvc.LIZ);
        Intrinsics.checkNotNull(c0qq52);
        return c0qq52;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    public final List<C1879630yu6> LJIIIZ(final int i, long j) {
        ArrayList arrayList = new ArrayList();
        Collection<C0QQ5<C1879630yu6>> collectionValues = this.LJI.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(collectionValues);
        Iterator<C1880570yvc> it = LIZLLL().LIZ.iterator();
        while (it.hasNext()) {
            C0QQ5<C1879630yu6> c0qq5 = this.LJI.get(it.next().LIZ);
            if (c0qq5 != null) {
                arrayList.add(c0qq5);
                mutableSet.remove(c0qq5);
            }
        }
        if (!mutableSet.isEmpty()) {
            for (Map.Entry<Uri, C0QQ5<C1879630yu6>> entry : this.LJI.entrySet()) {
                if (mutableSet.contains(entry.getValue())) {
                    mutableSet.remove(entry.getValue());
                    arrayList.add(entry.getValue());
                }
            }
        }
        Lazy lazy = TarotDataSources.LIZ;
        final ArrayList arrayList2 = new ArrayList(arrayList);
        final CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CopyOnWriteArrayList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new CopyOnWriteArrayList();
        Iterator it2 = arrayList2.iterator();
        final int i2 = 0;
        while (it2.hasNext()) {
            ((C0QQ5) it2.next()).LIZJ(new InterfaceC1880400yvL<Object>() { // from class: X.0Qdq
                public final /* synthetic */ TarotProcessorScene b = null;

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
                    sb.append("waitForStageFinished ");
                    sb.append(i);
                    sb.append(" onCancel ");
                    sb.append(i2);
                    C1G59.LJI(c0uas, StringBuilderCache.release(sb));
                    countDownLatch.countDown();
                }

                @Override // X.InterfaceC1880400yvL
                public final void LIZIZ(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    try {
                        Object result = observable.getResult();
                        if (observable.LIZIZ(i, this.b) && result != null) {
                            objectRef.element.add(result);
                            C1G59.LJIILIIL(C0UAS.LIZIZ, "waitForStageFinished " + i + " onFailure getResult success: " + i2 + ", count " + arrayList2.size());
                            countDownLatch.countDown();
                            return;
                        }
                        Throwable failureCause = observable.getFailureCause();
                        if (failureCause != null) {
                            C1G59.LJI(C0UAS.LIZIZ, observable.getResult() + " onFailure error " + i2 + " : " + failureCause.getMessage());
                            objectRef2.element.add(failureCause);
                        }
                        countDownLatch.countDown();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.co.TarotDataSources$waitForStageFinished$1", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJI(C0UAS.LIZIZ, "waitForStageFinished " + i + " onFailure error " + i2 + ": " + e.getMessage());
                        countDownLatch.countDown();
                    }
                }

                @Override // X.InterfaceC1880400yvL
                public final void LJFF(C0QQ5<Object> observable) {
                    Intrinsics.checkNotNullParameter(observable, "observable");
                    try {
                        Object result = observable.getResult();
                        if (observable.LIZIZ(i, this.b) && result != null) {
                            objectRef.element.add(result);
                            C1G59.LJIILIIL(C0UAS.LIZIZ, "waitForStageFinished " + i + " onResult success: " + i2 + ", count " + arrayList2.size());
                            countDownLatch.countDown();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.co.TarotDataSources$waitForStageFinished$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJI(C0UAS.LIZIZ, "waitForStageFinished " + i + " onResult error " + i2 + " : " + e.getMessage());
                        countDownLatch.countDown();
                    }
                }
            });
            i2++;
        }
        try {
            if (!countDownLatch.await(j, TimeUnit.SECONDS)) {
                C0UAS c0uas = C0UAS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("waitForStageFinished ");
                sb.append(i);
                sb.append(" timeout");
                C1G59.LJI(c0uas, StringBuilderCache.release(sb));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.co.tar1", "wafosta6fin2", "java/lang/Exception", ProfileManager.VERSION);
            C0UAS c0uas2 = C0UAS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("waitForStageFinished ");
            sb2.append(i);
            sb2.append(' ');
            sb2.append(e);
            C1G59.LJI(c0uas2, StringBuilderCache.release(sb2));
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
        C0UAS c0uas3 = C0UAS.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("waitForStageFinished finalResults : ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb3.append("  taskSource : ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C1G59.LJIILIIL(c0uas3, StringBuilderCache.release(sb3));
        return arrayList3;
    }

    public Tarot(String str, Context context, Integer num, String str2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = bool;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, context, 25));
    }
}
