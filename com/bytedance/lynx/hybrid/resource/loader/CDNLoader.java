package com.bytedance.lynx.hybrid.resource.loader;

import X.C1562850qfA;
import X.C1563220qfl;
import X.C1563250qfo;
import X.C1563330qfw;
import X.C595820NIj;
import android.net.Uri;
import com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceFrom;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.resource.model.ResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CDNLoader extends IHybridResourceLoader {
    public final String LIZ = "CDN";

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final void cancelLoad() {
    }

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final String getTAG() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final ResourceInfo loadSync(final ResourceInfo resourceInfo, TaskConfig taskConfig) throws InterruptedException {
        C595820NIj.LIZIZ("start to sync load from cdn", null, null, 6);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        LIZ(resourceInfo.getSrcUri(), true, taskConfig, new Function1<C1563220qfl, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.loader.CDNLoader.loadSync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r6v0, types: [T, com.bytedance.lynx.hybrid.resource.model.ResourceInfo] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1563220qfl c1563220qfl) throws JSONException {
                File file;
                C1563250qfo c1563250qfoLIZ = c1563220qfl.LIZ();
                if (c1563250qfoLIZ != null) {
                    file = c1563250qfoLIZ.LIZJ;
                } else {
                    file = null;
                }
                if (file != null && file.exists()) {
                    Ref.ObjectRef objectRef2 = objectRef;
                    ?? r6 = resourceInfo;
                    r6.LJFF = file.getAbsolutePath();
                    r6.LJI = ResourceType.DISK;
                    r6.LJII = ResourceFrom.CDN;
                    r6.LJIIIIZZ = c1563250qfoLIZ.LIZ;
                    JSONArray pipelineStatus = r6.getPipelineStatus();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "CDN");
                    jSONObject.put("status", "success");
                    pipelineStatus.put(jSONObject);
                    objectRef2.element = r6;
                }
                JSONArray pipelineStatus2 = resourceInfo.getPipelineStatus();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", CDNLoader.this.LIZ);
                jSONObject2.put("status", "success");
                pipelineStatus2.put(jSONObject2);
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.loader.CDNLoader.loadSync.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable th2 = th;
                JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", CDNLoader.this.LIZ);
                jSONObject.put("status", "fail");
                jSONObject.put("message", String.valueOf(th2.getMessage()));
                pipelineStatus.put(jSONObject);
                ResourceInfo resourceInfo2 = resourceInfo;
                if (resourceInfo2 instanceof C1562850qfA) {
                    th2.getMessage();
                    resourceInfo2.getClass();
                }
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        });
        countDownLatch.await(taskConfig.LIZJ, TimeUnit.MILLISECONDS);
        return (ResourceInfo) objectRef.element;
    }

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final void loadAsync(final ResourceInfo resourceInfo, TaskConfig taskConfig, final Function1<? super ResourceInfo, Unit> function1, final Function1<? super Throwable, Unit> function12) {
        Uri uri;
        final C1563330qfw c1563330qfw = new C1563330qfw();
        C595820NIj.LIZIZ("start to async load from cdn", null, null, 6);
        if (taskConfig.LJIIIIZZ.length() == 0) {
            uri = resourceInfo.getSrcUri();
        } else {
            uri = Uri.parse(taskConfig.LJIIIIZZ);
        }
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        LIZ(uri, false, taskConfig, new Function1<C1563220qfl, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.loader.CDNLoader.loadAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1563220qfl c1563220qfl) throws JSONException {
                File file;
                C1563250qfo c1563250qfoLIZ = c1563220qfl.LIZ();
                if (c1563250qfoLIZ != null) {
                    file = c1563250qfoLIZ.LIZJ;
                } else {
                    file = null;
                }
                if (file != null && file.exists()) {
                    Function1 function13 = function1;
                    ResourceInfo resourceInfo2 = resourceInfo;
                    resourceInfo2.LJFF = file.getAbsolutePath();
                    resourceInfo2.LJI = ResourceType.DISK;
                    resourceInfo2.LJII = ResourceFrom.CDN;
                    resourceInfo2.LJIIIIZZ = c1563250qfoLIZ.LIZ;
                    JSONArray pipelineStatus = resourceInfo2.getPipelineStatus();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "CDN");
                    jSONObject.put("status", "success");
                    pipelineStatus.put(jSONObject);
                    function13.invoke(resourceInfo2);
                    JSONObject performanceInfo = resourceInfo.getPerformanceInfo();
                    if (performanceInfo != null) {
                        performanceInfo.put("c_total", c1563330qfw.LIZIZ());
                    }
                } else {
                    JSONObject performanceInfo2 = resourceInfo.getPerformanceInfo();
                    if (performanceInfo2 != null) {
                        performanceInfo2.put("c_total", c1563330qfw.LIZIZ());
                    }
                    Function1 function14 = function12;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[cdn] resource not found on url:");
                    sb.append(resourceInfo.getSrcUri());
                    function14.invoke(new FileNotFoundException(StringBuilderCache.release(sb)));
                }
                return Unit.INSTANCE;
            }
        }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.loader.CDNLoader.loadAsync.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable th2 = th;
                ResourceInfo resourceInfo2 = resourceInfo;
                JSONObject performanceInfo = resourceInfo2.getPerformanceInfo();
                if (performanceInfo != null) {
                    performanceInfo.put("c_total", c1563330qfw.LIZIZ());
                }
                JSONArray pipelineStatus = resourceInfo2.getPipelineStatus();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "CDN");
                jSONObject.put("status", "failed");
                jSONObject.put("message", th2.getMessage());
                pipelineStatus.put(jSONObject);
                ResourceInfo resourceInfo3 = resourceInfo;
                if (resourceInfo3 instanceof C1562850qfA) {
                    th2.getMessage();
                    resourceInfo3.getClass();
                }
                function12.invoke(th2);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        r2 = r4.toString();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, "uri.toString()");
        X.C1562300qeH.LIZ.LIZ(getService()).LJI.LIZ(r2, r5, r6, new X.C1562760qf1(r3, r7, r2, r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.net.Uri r4, boolean r5, com.bytedance.lynx.hybrid.resource.config.TaskConfig r6, kotlin.jvm.functions.Function1<? super X.C1563220qfl, kotlin.Unit> r7, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r8) {
        /*
            r3 = this;
            java.lang.String r2 = r4.getScheme()
            if (r2 == 0) goto L6f
            int r1 = r2.hashCode()
            r0 = -1772600516(0xffffffff9658433c, float:-1.7469556E-25)
            if (r1 == r0) goto L48
            r0 = 3213448(0x310888, float:4.503E-39)
            if (r1 == r0) goto L3f
            r0 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r1 != r0) goto L6f
            java.lang.String r0 = "https"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6f
        L21:
            java.lang.String r2 = r4.toString()
            java.lang.String r0 = "uri.toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            X.0qeF r1 = X.C1562300qeH.LIZ
            com.bytedance.lynx.hybrid.service.IResourceService r0 = r3.getService()
            X.0qe3 r0 = r1.LIZ(r0)
            X.0qeI r1 = r0.LJI
            X.0qf1 r0 = new X.0qf1
            r0.<init>(r3, r7, r2, r8)
            r1.LIZ(r2, r5, r6, r0)
            return
        L3f:
            java.lang.String r0 = "http"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6f
            goto L21
        L48:
            java.lang.String r0 = "lynxview"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6f
            java.lang.String r0 = "surl"
            java.lang.String r2 = r4.getQueryParameter(r0)
            if (r2 != 0) goto L5a
            java.lang.String r2 = ""
        L5a:
            X.0qeF r1 = X.C1562300qeH.LIZ
            com.bytedance.lynx.hybrid.service.IResourceService r0 = r3.getService()
            X.0qe3 r0 = r1.LIZ(r0)
            X.0qeI r1 = r0.LJI
            X.0qf1 r0 = new X.0qf1
            r0.<init>(r3, r7, r2, r8)
            r1.LIZ(r2, r5, r6, r0)
            return
        L6f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "cdn Invalid URL"
            r1.<init>(r0)
            r8.invoke(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.hybrid.resource.loader.CDNLoader.LIZ(android.net.Uri, boolean, com.bytedance.lynx.hybrid.resource.config.TaskConfig, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }
}
