package com.ss.android.ugc.aweme.album.performance;

import O.O;
import X.AbstractC702920Rax;
import X.C0QXG;
import X.C1G59;
import X.C418110GKw;
import X.C702810Ram;
import X.C702850Raq;
import X.C702900Rav;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MaterialProcessPipeline {
    public final String LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(96));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(67));
    public final Map<String, C702900Rav> LIZLLL = Collections.synchronizedMap(new HashMap());
    public volatile C0QXG LJ;
    public volatile CutOptimizedCompressVideoHelper LJFF;
    public volatile String LJI;

    public final void LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroyCompressor ");
        sb.append(this.LJFF);
        LJIIIZ(StringBuilderCache.release(sb));
        CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = this.LJFF;
        this.LJFF = null;
        if (cutOptimizedCompressVideoHelper != null) {
            cutOptimizedCompressVideoHelper.LIZJ();
        }
    }

    public final synchronized void LJIIJ() {
        C0QXG c0qxg = this.LJ;
        if (c0qxg != null && LJIIIIZZ()) {
            this.LJ = null;
            c0qxg.LIZ();
        }
    }

    public final void LJ() {
        LJIIIZ("cancelAll");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LIZLLL.values());
        this.LIZLLL.clear();
        this.LJ = null;
        LJFF();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C702810Ram c702810Ram = ((C702900Rav) it.next()).LIZ;
            CountDownLatch countDownLatch = c702810Ram.LJFF;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            c702810Ram.LJFF = null;
        }
    }

    public final C702900Rav LJI() {
        Object next;
        AFLambdaS371S0000000_16 predicate = AFLambdaS371S0000000_16.get$arr$(61);
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<T> it = this.LIZLLL.values().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Intrinsics.checkNotNull(next);
                if (((Boolean) predicate.invoke(next)).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C702900Rav) next;
    }

    public final boolean LJIIIIZZ() {
        Map<String, C702900Rav> resultMap = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(resultMap, "resultMap");
        boolean z = true;
        if (!resultMap.isEmpty()) {
            Iterator<Map.Entry<String, C702900Rav>> it = resultMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!it.next().getValue().LIZIZ) {
                    z = false;
                    break;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAllComplete:");
        sb.append(z);
        LJIIIZ(StringBuilderCache.release(sb));
        return z;
    }

    public MaterialProcessPipeline(String str) {
        this.LIZ = str;
    }

    public final void LJIIIZ(String str) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialProcessPipeline hash:");
        sb.append(hashCode());
        sb.append(" size:");
        sb.append(this.LIZLLL.size());
        sb.append(' ');
        sb.append(str);
        C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
    }

    public final void LIZ(final C702810Ram task) {
        Intrinsics.checkNotNullParameter(task, "task");
        final String str = task.LJ;
        Map<String, C702900Rav> resultMap = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(resultMap, "resultMap");
        if (!resultMap.containsKey(str)) {
            Map<String, C702900Rav> resultMap2 = this.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(resultMap2, "resultMap");
            resultMap2.put(str, new C702900Rav(task, false, (AbstractC702920Rax) null, 14));
            final long jUptimeMillis = SystemClock.uptimeMillis();
            LIZIZ(this, str, jUptimeMillis, "start");
            Object value = this.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Executor) value).execute(new Runnable() { // from class: X.0Rau
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final AbstractC702920Rax c702910Raw;
                    Map<String, C702900Rav> map = this.a.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(map, "access$getResultMap$p(...)");
                    if (!map.containsKey(str)) {
                        MaterialProcessPipeline.LIZIZ(this.a, str, jUptimeMillis, "cancel light");
                        return;
                    }
                    MaterialProcessPipeline.LIZIZ(this.a, str, jUptimeMillis, "real start");
                    try {
                        c702910Raw = task.LIZLLL(this.a.LIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.pe.MaterialProcessPipeline$add$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        c702910Raw = new C702910Raw(th);
                    }
                    if (c702910Raw instanceof C702910Raw) {
                        MaterialProcessPipeline.LIZJ(this.a, str, new C702900Rav(task, true, c702910Raw, 8));
                        MaterialProcessPipeline.LIZIZ(this.a, str, jUptimeMillis, O.C("end light failed ", ((C702910Raw) c702910Raw).LIZ.getMessage()));
                        this.a.LJIIJ();
                        return;
                    }
                    if (c702910Raw instanceof C702850Raq) {
                        C702850Raq c702850Raq = (C702850Raq) c702910Raw;
                        if (!c702850Raq.LJ && !c702850Raq.LIZJ) {
                            MaterialProcessPipeline.LIZJ(this.a, str, new C702900Rav(task, false, c702910Raw, 8));
                            MaterialProcessPipeline.LIZIZ(this.a, str, jUptimeMillis, "end light mid");
                            this.a.LJIIJ();
                            Object value2 = this.a.LIZJ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                            final MaterialProcessPipeline materialProcessPipeline = this.a;
                            final String str2 = str;
                            final C702810Ram c702810Ram = task;
                            final long j = jUptimeMillis;
                            ((Executor) value2).execute(new Runnable() { // from class: X.0Rat
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    AbstractC702860Rar c702870Ras;
                                    String strRelease;
                                    Map<String, C702900Rav> map2 = materialProcessPipeline.LIZLLL;
                                    Intrinsics.checkNotNullExpressionValue(map2, "access$getResultMap$p(...)");
                                    if (!map2.containsKey(str2)) {
                                        MaterialProcessPipeline.LIZIZ(materialProcessPipeline, str2, j, "cancel heavy");
                                        return;
                                    }
                                    MaterialProcessPipeline.LIZIZ(materialProcessPipeline, str2, j, "real start heavy");
                                    materialProcessPipeline.LJI = str2;
                                    try {
                                        if (materialProcessPipeline.LJFF == null) {
                                            materialProcessPipeline.LJFF = new CutOptimizedCompressVideoHelper();
                                        }
                                        C702810Ram c702810Ram2 = c702810Ram;
                                        CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = materialProcessPipeline.LJFF;
                                        Intrinsics.checkNotNull(cutOptimizedCompressVideoHelper);
                                        c702870Ras = c702810Ram2.LIZJ(cutOptimizedCompressVideoHelper, (C702850Raq) c702910Raw);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.al.pe.MaterialProcessPipeline$add$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        c702870Ras = new C702870Ras(th2);
                                    }
                                    materialProcessPipeline.LJI = null;
                                    MaterialProcessPipeline.LIZJ(materialProcessPipeline, str2, new C702900Rav(c702810Ram, true, c702910Raw, c702870Ras));
                                    if (c702870Ras instanceof C702870Ras) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("failed ");
                                        sb.append(((C702870Ras) c702870Ras).LIZ.getMessage());
                                        strRelease = StringBuilderCache.release(sb);
                                    } else if (Intrinsics.areEqual(c702870Ras, C702930Ray.LIZ)) {
                                        strRelease = "success";
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    MaterialProcessPipeline materialProcessPipeline2 = materialProcessPipeline;
                                    String str3 = str2;
                                    long j2 = j;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("end heavy ");
                                    sb2.append(strRelease);
                                    MaterialProcessPipeline.LIZIZ(materialProcessPipeline2, str3, j2, StringBuilderCache.release(sb2));
                                    materialProcessPipeline.LJIIJ();
                                    if (materialProcessPipeline.LJIIIIZZ()) {
                                        materialProcessPipeline.LJFF();
                                    }
                                }
                            });
                            return;
                        }
                        MaterialProcessPipeline.LIZJ(this.a, str, new C702900Rav(task, true, c702910Raw, 8));
                        MaterialProcessPipeline.LIZIZ(this.a, str, jUptimeMillis, "end light success");
                        this.a.LJIIJ();
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            });
        }
    }

    public final void LIZLLL(String key) {
        C702810Ram c702810Ram;
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel path:");
        sb.append(key);
        LJIIIZ(StringBuilderCache.release(sb));
        C702900Rav c702900Rav = this.LIZLLL.get(key);
        if (c702900Rav != null) {
            c702810Ram = c702900Rav.LIZ;
        } else {
            c702810Ram = null;
        }
        this.LIZLLL.remove(key);
        LJIIJ();
        if (this.LJI != null && Intrinsics.areEqual(this.LJI, key)) {
            this.LJI = null;
            LJFF();
        }
        if (c702810Ram != null) {
            CountDownLatch countDownLatch = c702810Ram.LJFF;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            c702810Ram.LJFF = null;
        }
    }

    public final C702850Raq LJII(MediaModel sourceMediaModel) {
        Object obj;
        Intrinsics.checkNotNullParameter(sourceMediaModel, "sourceMediaModel");
        C702900Rav c702900Rav = this.LIZLLL.get(sourceMediaModel.getFileLocalUriPath());
        C702850Raq c702850Raq = null;
        if (c702900Rav != null) {
            obj = c702900Rav.LIZJ;
        } else {
            obj = null;
        }
        if (!(obj instanceof C702850Raq) || (c702850Raq = (C702850Raq) obj) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("null success result: key:");
            sb.append(sourceMediaModel.getFileLocalUriPath());
            sb.append(" result:");
            sb.append(this.LIZLLL.get(sourceMediaModel.getFileLocalUriPath()));
            LJIIIZ(StringBuilderCache.release(sb));
        }
        return c702850Raq;
    }

    public static final void LIZJ(MaterialProcessPipeline materialProcessPipeline, String str, C702900Rav c702900Rav) {
        Map<String, C702900Rav> resultMap = materialProcessPipeline.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(resultMap, "resultMap");
        if (resultMap.containsKey(str)) {
            Map<String, C702900Rav> resultMap2 = materialProcessPipeline.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(resultMap2, "resultMap");
            resultMap2.put(str, c702900Rav);
        }
    }

    public static final void LIZIZ(MaterialProcessPipeline materialProcessPipeline, String str, long j, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(" path:");
        sb.append(str);
        sb.append(" dur:");
        sb.append(SystemClock.uptimeMillis() - j);
        materialProcessPipeline.LJIIIZ(StringBuilderCache.release(sb));
    }
}
