package com.bytedance.forest.preload;

import X.C1528640plz;
import X.C1529550pnS;
import X.C1529620pnZ;
import X.C1529630pna;
import X.C1530540pp3;
import X.C1530590pp8;
import X.C1530610ppA;
import X.C1530620ppB;
import X.C1530670ppG;
import X.C1530940pph;
import X.InterfaceC1530650ppE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceConfig;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.MemoryManager;
import com.bytedance.forest.utils.PoolType;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class PreLoader {
    public static final CopyOnWriteArrayList<WeakReference<PreLoader>> LIZJ = new CopyOnWriteArrayList<>();
    public final C1530590pp8 LIZ;
    public final Forest LIZIZ;

    public PreLoader(Forest forest) {
        this.LIZIZ = forest;
        LIZJ.add(new WeakReference<>(this));
        this.LIZ = new C1530590pp8();
    }

    public final boolean LIZJ(C1529630pna c1529630pna) {
        Object objCreateFailure;
        boolean z;
        if (c1529630pna == null) {
            return false;
        }
        try {
            if (!this.LIZ.LIZLLL(c1529630pna) && !this.LIZIZ.getMemoryManager$forest_release().LIZJ(c1529630pna, PoolType.Preload)) {
                z = false;
            } else {
                z = true;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.pre1.PreLoader", "isPreloaded$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void LJ(String str, RequestParams requestParams) {
        C1529620pnZ c1529620pnZ = C1529630pna.LIZLLL;
        Forest forest = this.LIZIZ;
        c1529620pnZ.getClass();
        C1529630pna c1529630pnaLIZ = C1529620pnZ.LIZ(forest, requestParams, str);
        if (c1529630pnaLIZ != null) {
            if (LIZJ(c1529630pnaLIZ)) {
                LogUtils logUtils = LogUtils.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("already has a preload producing or preloaded task for ");
                sb.append(c1529630pnaLIZ);
                String strRelease = StringBuilderCache.release(sb);
                logUtils.getClass();
                LogUtils.LJFF("PreLoader", strRelease, false, null, "", null);
                return;
            }
            C1530620ppB c1530620ppB = new C1530620ppB(str, requestParams.LJJIFFI, new ALambdaS556S0200000_31(this, c1529630pnaLIZ, 18));
            C1530610ppA c1530610ppA = new C1530610ppA(str, requestParams, c1529630pnaLIZ, c1530620ppB);
            C1530590pp8 c1530590pp8 = this.LIZ;
            synchronized (c1530590pp8.LIZIZ) {
                if (c1530590pp8.LIZ.size() >= c1530590pp8.LIZJ) {
                    LogUtils logUtils2 = LogUtils.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("can not producing ");
                    sb2.append(c1529630pnaLIZ);
                    sb2.append(", cause ");
                    sb2.append(c1530590pp8.LIZ.size());
                    sb2.append(" in producing, maxProducingCount=");
                    sb2.append(c1530590pp8.LIZJ);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    logUtils2.getClass();
                    boolean z = false;
                    LogUtils.LJFF("PreLoader", strRelease2, false, null, "", null);
                    synchronized (c1530590pp8.LIZ) {
                        if (c1530590pp8.LIZ.size() >= c1530590pp8.LIZLLL) {
                            C1530610ppA c1530610ppARemoveFirst = c1530590pp8.LIZ.removeFirst();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("eliminate ");
                            sb3.append(c1530610ppARemoveFirst);
                            sb3.append(" for inserting ");
                            sb3.append(c1530610ppA);
                            String strRelease3 = StringBuilderCache.release(sb3);
                            logUtils2.getClass();
                            z = false;
                            LogUtils.LIZ("PreLoader", strRelease3, false, null, "", null);
                        }
                        c1530590pp8.LIZ.add(c1530610ppA);
                    }
                    LogUtils logUtils3 = LogUtils.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("can not perform preload task for ");
                    sb4.append(c1529630pnaLIZ);
                    sb4.append(", maybe producing queue is full, wait for someone finish");
                    String strRelease4 = StringBuilderCache.release(sb4);
                    logUtils3.getClass();
                    LogUtils.LJFF("PreLoader", strRelease4, z, null, "", null);
                    return;
                }
                synchronized (c1530590pp8.LIZ) {
                    c1530590pp8.LIZ.remove(c1530610ppA);
                }
                c1530590pp8.LIZIZ.add(c1530610ppA);
                requestParams.LJIIL = true;
                LogUtils logUtils4 = LogUtils.INSTANCE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("start preload for ");
                sb5.append(c1529630pnaLIZ);
                String strRelease5 = StringBuilderCache.release(sb5);
                logUtils4.getClass();
                LogUtils.LJFF("PreLoader", strRelease5, false, null, "", null);
                this.LIZIZ.fetchResourceAsync(str, requestParams, c1530620ppB);
                return;
            }
        }
        LogUtils logUtils5 = LogUtils.INSTANCE;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("can not generate cache key for preload task of ");
        sb6.append(str);
        String strRelease6 = StringBuilderCache.release(sb6);
        logUtils5.getClass();
        LogUtils.LIZJ("PreLoader", strRelease6, null, true, null, "", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1530540pp3 LIZIZ(C1529630pna c1529630pna, boolean z, C1530670ppG c1530670ppG, MemoryManager memoryManager) {
        if (ThreadUtils.LIZ()) {
            c1530670ppG.LIZIZ(5, "PreLoader", false, null, "", new ALambdaS862S0100000_31(c1529630pna, 131));
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        LIZ(c1529630pna, z, c1530670ppG, memoryManager, new ALambdaS504S0200000_31(objectRef, countDownLatch, 21));
        countDownLatch.await(C1529550pnS.LIZJ, TimeUnit.MILLISECONDS);
        return (C1530540pp3) objectRef.element;
    }

    public final void LIZ(C1529630pna c1529630pna, final boolean z, final C1530670ppG c1530670ppG, MemoryManager memoryManager, final Function1<? super C1530540pp3, Unit> function1) {
        boolean zIsFinished;
        Object objValueOf;
        PoolType type;
        DataSource<CloseableReference<CloseableImage>> dataSource = null;
        if (c1529630pna == null) {
            function1.invoke(null);
            return;
        }
        this.LIZ.LJ(c1529630pna);
        C1530940pph c1530940pphLIZIZ = memoryManager.LIZIZ(c1529630pna, true);
        if (c1530940pphLIZIZ != null) {
            InterfaceC1530650ppE interfaceC1530650ppE = c1530940pphLIZIZ.e;
            if (interfaceC1530650ppE != null) {
                type = interfaceC1530650ppE.getType();
            } else {
                type = null;
            }
            if (type == PoolType.Preload) {
                C1530670ppG.LIZ(c1530670ppG, 4, "PreLoader", "fetchCache:hit in-memory cache immediately", true, null, null, 48);
                function1.invoke(new C1530540pp3(c1530940pphLIZIZ.d, false));
                return;
            }
        }
        C1530610ppA c1530610ppALIZJ = this.LIZ.LIZJ(c1529630pna);
        if (c1530610ppALIZJ == null) {
            c1530670ppG.LIZIZ(3, "PreLoader", true, null, "", new ALambdaS862S0100000_31(c1529630pna, 129));
            function1.invoke(null);
            return;
        }
        final C1530620ppB c1530620ppB = c1530610ppALIZJ.LIZLLL;
        c1530670ppG.LIZIZ(4, "PreLoader", true, null, "", new ALambdaS862S0100000_31(c1529630pna, 130));
        synchronized (c1530620ppB) {
            if (c1530620ppB.a != null) {
                SoftReference<DataSource<CloseableReference<CloseableImage>>> softReference = c1530620ppB.c;
                if (softReference != null) {
                    dataSource = softReference.get();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchCache:hit callbackDelegate response immediately. ");
                sb.append("LynxImage=[finished:");
                if (dataSource == null) {
                    zIsFinished = false;
                } else {
                    zIsFinished = dataSource.isFinished();
                }
                sb.append(zIsFinished);
                sb.append(" progress:");
                if (dataSource != null) {
                    objValueOf = Float.valueOf(dataSource.getProgress());
                } else {
                    objValueOf = -1;
                }
                sb.append(objValueOf);
                sb.append(']');
                C1530670ppG.LIZ(c1530670ppG, 4, "PreLoader", StringBuilderCache.release(sb), true, null, null, 48);
                Response response = c1530620ppB.a;
                if (response == null) {
                    Intrinsics.throwNpe();
                }
                function1.invoke(new C1530540pp3(response, false));
                return;
            }
            if (z) {
                C1530670ppG.LIZ(c1530670ppG, 4, "PreLoader", "fetchCache:request not finished and ignoring waiting it", true, null, null, 48);
                function1.invoke(null);
            } else {
                C1530670ppG.LIZ(c1530670ppG, 4, "PreLoader", "fetchCache:waiting for result", true, null, null, 48);
                ((ArrayList) c1530620ppB.b).add(new Function1<Response, Unit>() { // from class: com.bytedance.forest.preload.PreLoader$fetchCache$$inlined$synchronized$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Response response2) {
                        function1.invoke(new C1530540pp3(response2, true));
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final void LIZLLL(ResourceConfig resourceConfig, Scene scene, String str, String str2, String str3, String str4) {
        RequestParams requestParams;
        ForestPostProcessor<?> forestPostProcessor = resourceConfig.LIZ;
        if (forestPostProcessor != null) {
            requestParams = new C1528640plz(forestPostProcessor, scene);
        } else {
            requestParams = new RequestParams(scene);
        }
        requestParams.LJIIJJI(str3);
        if (str4 == null) {
            str4 = "";
        }
        requestParams.LIZIZ().put("x-forest-injected-ua", str4);
        requestParams.LJIJ = resourceConfig.LIZIZ;
        boolean z = resourceConfig.LIZLLL;
        requestParams.LIZLLL = z;
        requestParams.setEnableMemoryCache(Boolean.valueOf(z));
        requestParams.setDisableCdn(resourceConfig.LJFF);
        if (str != null) {
            requestParams.LJIIIZ = str;
        }
        requestParams.LJIIJ = str2;
        LJ(resourceConfig.LIZJ, requestParams);
    }
}
