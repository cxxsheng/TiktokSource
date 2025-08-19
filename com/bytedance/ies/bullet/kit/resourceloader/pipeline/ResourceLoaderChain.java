package com.bytedance.ies.bullet.kit.resourceloader.pipeline;

import X.C1529850pnw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.TimeInterval;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ResourceLoaderChain {
    public final List<Class<? extends IXResourceLoader>> LIZ;
    public final ResourceLoaderService LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public IXResourceLoader LJI;

    public final List<String> LIZJ() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            String name = ((Class) it.next()).getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            arrayList.add(name);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResourceLoaderChain(List<? extends Class<? extends IXResourceLoader>> processors, ResourceLoaderService service) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = processors;
        this.LIZIZ = service;
        this.LIZLLL = -1;
    }

    public final void LIZ(C1529850pnw input, Function1<? super C1529850pnw, Unit> resolve, Function1<? super Throwable, Unit> reject) {
        JSONObject metrics;
        ResourceInfo resourceInfoLoadSync;
        JSONObject metrics2;
        JSONObject metrics3;
        JSONObject metrics4;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", input.LIZIZ.getResourceLoaderSession());
        TaskConfig taskConfig = new TaskConfig(input.LIZIZ.getAccessKey());
        taskConfig.from(input.LIZIZ);
        input.LIZIZ = taskConfig;
        if (this.LIZ.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResourceLoaderChain# no processor for ");
            sb.append(input.LIZ.getSrcUri());
            reject.invoke(new Throwable(StringBuilderCache.release(sb)));
            return;
        }
        int i = 0;
        HybridLogger.INSTANCE.i("XResourceLoader", "ResourceLoader chain info", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.LIZ.getSrcUri().toString()), TuplesKt.to("processors", this.LIZ.toString()), TuplesKt.to("processors size", Integer.valueOf(this.LIZ.size()))), loggerContext);
        if (input.LIZJ) {
            LIZIZ(input, this.LIZ.iterator(), resolve, reject, new TimeInterval(), 0);
        } else {
            TimeInterval timeInterval = new TimeInterval();
            Iterator<T> it = this.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int i2 = i + 1;
                Class cls = (Class) it.next();
                try {
                    if (i == this.LIZJ && (metrics4 = input.LIZ.getPerformanceInfo().getMetrics()) != null) {
                        metrics4.put("high_processor_total", timeInterval.LIZ());
                    }
                    if (i == this.LIZLLL) {
                        timeInterval.LIZ();
                        this.LJFF = true;
                    }
                    IXResourceLoader iXResourceLoader = (IXResourceLoader) cls.newInstance();
                    iXResourceLoader.setService(this.LIZIZ);
                    this.LJI = iXResourceLoader;
                    resourceInfoLoadSync = iXResourceLoader.loadSync(input.LIZ, input.LIZIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.pip1.res35", "losyimp", "java/lang/Throwable", ProfileManager.VERSION);
                    if (i == this.LIZ.size() - 1) {
                        if (this.LJFF && (metrics = input.LIZ.getPerformanceInfo().getMetrics()) != null) {
                            metrics.put("low_processor_total", timeInterval.LIZ());
                        }
                        reject.invoke(th);
                    }
                }
                if (resourceInfoLoadSync == null) {
                    Throwable th2 = new Throwable(cls.getCanonicalName() + " return null");
                    if (i == this.LIZ.size() - 1) {
                        if (this.LJFF && (metrics3 = input.LIZ.getPerformanceInfo().getMetrics()) != null) {
                            metrics3.put("low_processor_total", timeInterval.LIZ());
                        }
                        reject.invoke(th2);
                    }
                    RLLogger.INSTANCE.getClass();
                    RLLogger.LIZJ("rl load sync failed", th2);
                    if (this.LJ) {
                        reject.invoke(new Throwable("ResourceLoaderChain# on cancel load"));
                        break;
                    }
                    i = i2;
                } else {
                    input.LIZ = resourceInfoLoadSync;
                    String simpleName = cls.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "clz.simpleName");
                    resourceInfoLoadSync.setSuccessLoader(simpleName);
                    if (this.LJFF && (metrics2 = input.LIZ.getPerformanceInfo().getMetrics()) != null) {
                        metrics2.put("low_processor_total", timeInterval.LIZ());
                    }
                    resolve.invoke(input);
                    break;
                }
            }
        }
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Load url = ");
        sb2.append(input.LIZ.getSrcUri());
        sb2.append(", message = ");
        sb2.append(input.LIZ.getPipelineStatus());
        String strRelease = StringBuilderCache.release(sb2);
        rLLogger.getClass();
        RLLogger.LIZ(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0106  */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.bytedance.ies.bullet.base.utils.logger.HybridLogger] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final X.C1529850pnw r34, final java.util.Iterator<? extends java.lang.Class<? extends com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader>> r35, final kotlin.jvm.functions.Function1<? super X.C1529850pnw, kotlin.Unit> r36, final kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r37, final com.bytedance.ies.bullet.kit.resourceloader.TimeInterval r38, int r39) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.resourceloader.pipeline.ResourceLoaderChain.LIZIZ(X.0pnw, java.util.Iterator, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.bytedance.ies.bullet.kit.resourceloader.TimeInterval, int):void");
    }
}
