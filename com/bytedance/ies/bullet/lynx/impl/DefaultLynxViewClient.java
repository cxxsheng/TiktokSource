package com.bytedance.ies.bullet.lynx.impl;

import X.C1526560pid;
import X.C1528800pmF;
import X.C1529640pnb;
import X.C1561160qcR;
import android.net.Uri;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.preloadv2.redirect.RedirectManager;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.lynx.tasm.LynxBackgroundRuntimeClient;
import com.lynx.tasm.LynxConfigInfo;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultLynxViewClient extends LynxViewClient implements ForestInfoHelper {
    public final IServiceToken context;
    public List<LynxViewClient> delegates;
    public Uri uri;

    public final List<LynxViewClient> getDelegates() {
        return this.delegates;
    }

    public final Uri getUri() {
        return this.uri;
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onDataUpdated() {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onDataUpdated();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onDestroy() {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onDestroy();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onFirstScreen() {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onFirstScreen();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLoadSuccess() {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onLoadSuccess();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLynxViewAndJSRuntimeDestroy() {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onLynxViewAndJSRuntimeDestroy();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onPageUpdate() {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onPageUpdate();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onRuntimeReady() {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onRuntimeReady();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onUpdateDataWithoutChange() {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onUpdateDataWithoutChange();
        }
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean delayPreload(BulletContext bulletContext) {
        return C1526560pid.LIZIZ(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String forestDownloadEngine(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIIIZZ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String getResTag(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIIZ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public Scene getSceneType(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIJ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public C1529640pnb<TemplateBundle> getTemplateBundleResponse(Response response) {
        return C1526560pid.LJIIJJI(response);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean hasGeckoModelInfo(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIILJJIL(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String preloadScope(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIZILJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String sessionID(BulletContext bulletContext) {
        return C1526560pid.LJIJI(bulletContext);
    }

    public final void setDelegates(List<LynxViewClient> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.delegates = list;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(BulletContext bulletContext) {
        return C1526560pid.LJIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean delayPreload(Uri uri) {
        return C1526560pid.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String forestDownloadEngine(Uri uri) {
        return C1526560pid.LJFF(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean hasGeckoModelInfo(BulletContext bulletContext) {
        return C1526560pid.LJIIL(bulletContext);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onReportComponentInfo(final Set<String> set) {
        super.onReportComponentInfo(set);
        TransmitHandler transmitHandler = C1561160qcR.LIZIZ;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.0HpV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String string;
                    Set<String> set2 = set;
                    if (set2 != null) {
                        SDKMonitor sDKMonitor = C1561160qcR.LIZ;
                        SDKMonitor sDKMonitor2 = C1561160qcR.LIZ;
                        if (sDKMonitor2 != null) {
                            if (set2.isEmpty()) {
                                string = "";
                            } else {
                                StringBuilder sb = new StringBuilder();
                                Iterator<String> it = set2.iterator();
                                sb.append(it.next());
                                while (it.hasNext()) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    sb.append(it.next());
                                }
                                string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "{\n                      …g()\n                    }");
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("components", string);
                            sDKMonitor2.monitorEvent("lynx_component_info", jSONObject, null, null);
                        }
                    }
                }
            });
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onReportLynxConfigInfo(final LynxConfigInfo lynxConfigInfo) {
        super.onReportLynxConfigInfo(lynxConfigInfo);
        TransmitHandler transmitHandler = C1561160qcR.LIZIZ;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.1EnR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Integer numValueOf;
                    LynxConfigInfo lynxConfigInfo2 = lynxConfigInfo;
                    if (lynxConfigInfo2 != null) {
                        SDKMonitor sDKMonitor = C1561160qcR.LIZ;
                        SDKMonitor sDKMonitor2 = C1561160qcR.LIZ;
                        if (sDKMonitor2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("pageVersion", lynxConfigInfo2.getPageVersion());
                            jSONObject.put("pageType", lynxConfigInfo2.getPageType());
                            jSONObject.put("cliVersion", lynxConfigInfo2.getCliVersion());
                            jSONObject.put("customData", lynxConfigInfo2.getCustomData());
                            jSONObject.put("templateUrl", lynxConfigInfo2.getTemplateUrl());
                            jSONObject.put("targetSdkVersion", lynxConfigInfo2.getTargetSdkVersion());
                            jSONObject.put("lepusVersion", lynxConfigInfo2.getLepusVersion());
                            ThreadStrategyForRendering threadStrategyForRendering = lynxConfigInfo2.getThreadStrategyForRendering();
                            if (threadStrategyForRendering != null) {
                                numValueOf = Integer.valueOf(threadStrategyForRendering.id());
                            } else {
                                numValueOf = null;
                            }
                            jSONObject.put("threadStrategyForRendering", numValueOf);
                            jSONObject.put("isEnableLepusNG", lynxConfigInfo2.isEnableLepusNG());
                            jSONObject.put("radonMode", lynxConfigInfo2.getRadonMode());
                            sDKMonitor2.monitorEvent("lynx_config_info", jSONObject, null, null);
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String preloadScope(BulletContext bulletContext) {
        return C1526560pid.LJIILLIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String sessionID(IServiceToken iServiceToken) {
        return C1526560pid.LJIJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(Uri uri) {
        return C1526560pid.LJIJJLI(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean delayPreload(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LIZJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String forestDownloadEngine(BulletContext bulletContext) {
        return C1526560pid.LJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean hasGeckoModelInfo(IServiceToken iServiceToken) {
        return C1526560pid.LJIILIIL(this, iServiceToken);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onFirstLoadPerfReady(lynxPerfMetric);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLoadFailed(String str) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onLoadFailed(str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public void onReceivedError(LynxError lynxError) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxBackgroundRuntimeClient) it.next()).onReceivedError(lynxError);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onScrollStart(scrollInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onScrollStop(scrollInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onTimingSetup(Map<String, Object> map) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onTimingSetup(map);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onUpdatePerfReady(lynxPerfMetric);
        }
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String preloadScope(Uri uri) {
        return C1526560pid.LJIILL(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJJI(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onPageStart(String str) {
        Uri uri;
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onPageStart(str);
        }
        if (str != null) {
            uri = Uri.parse(str);
        } else {
            uri = null;
        }
        this.uri = uri;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public String shouldRedirectImageUrl(String str) throws Throwable {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            String strShouldRedirectImageUrl = ((LynxViewClient) it.next()).shouldRedirectImageUrl(str);
            if (strShouldRedirectImageUrl != null) {
                return strShouldRedirectImageUrl;
            }
        }
        Uri uri = Uri.parse(str);
        if (!useForest(this.context)) {
            C1528800pmF c1528800pmF = C1528800pmF.LIZ;
            IServiceToken iServiceToken = this.context;
            c1528800pmF.getClass();
            String strLIZ = C1528800pmF.LIZ(uri, iServiceToken);
            if (strLIZ != null && strLIZ.length() != 0) {
                return strLIZ;
            }
        }
        String strRedirectWithPipeline = redirectWithPipeline(str);
        if (strRedirectWithPipeline != null && (!equals(str))) {
            return strRedirectWithPipeline;
        }
        if (str != null && str.length() != 0) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https", "file", MiPushMessage.KEY_CONTENT, "res", "data"});
            String scheme = uri.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            if (listListOf.contains(scheme)) {
                return str;
            }
            if (Intrinsics.areEqual(uri.getScheme(), "bundle") || Intrinsics.areEqual(uri.getScheme(), "relative")) {
                uri.getPath();
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x018c, code lost:
    
        if (r1 != null) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010b A[PHI: r1
      0x010b: PHI (r1v13 java.lang.String) = (r1v16 java.lang.String), (r1v16 java.lang.String), (r1v17 java.lang.String) binds: [B:51:0x0103, B:53:0x0109, B:49:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String redirectWithPipeline(java.lang.String r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.impl.DefaultLynxViewClient.redirectWithPipeline(java.lang.String):java.lang.String");
    }

    public DefaultLynxViewClient(List<LynxViewClient> initDelegates, IServiceToken iServiceToken) {
        Intrinsics.checkNotNullParameter(initDelegates, "initDelegates");
        this.delegates = initDelegates;
        this.context = iServiceToken;
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public void onModuleMethodInvoked(String str, String str2, int i) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxBackgroundRuntimeClient) it.next()).onModuleMethodInvoked(str, str2, i);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((LynxViewClient) it.next()).onTimingUpdate(map, map2, str);
        }
    }

    private final String fetchLynxImageFromForest(String str, String str2, TaskConfig taskConfig) throws Throwable {
        String str3 = str;
        ForestLoader forestLoader = ForestLoader.INSTANCE;
        Response responseFetchImageCache = forestLoader.fetchImageCache(str2, str3);
        if (responseFetchImageCache == null) {
            responseFetchImageCache = ForestLoader.loadSync$default(forestLoader, null, str3, forestDownloadEngine(this.context), Scene.LYNX_IMAGE, str2, taskConfig, AFLambdaS389S0000000_31.get$arr$(30), 1, null);
        }
        String strWrapRedirectPath = null;
        if (responseFetchImageCache != null) {
            String filePath = responseFetchImageCache.getFilePath();
            if (filePath != null && (!StringsKt__StringsKt.isBlank(filePath))) {
                RedirectManager redirectManager = RedirectManager.INSTANCE;
                ResourceFrom from = responseFetchImageCache.getFrom();
                if (from == ResourceFrom.MEMORY || from == null) {
                    from = responseFetchImageCache.getOriginFrom();
                }
                strWrapRedirectPath = redirectManager.wrapRedirectPath(filePath, from);
                if (strWrapRedirectPath != null) {
                    str3 = strWrapRedirectPath;
                }
            }
            forestLoader.putImageToCache(str2, str3, responseFetchImageCache);
        }
        return strWrapRedirectPath;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loadImage(android.content.Context r14, java.lang.String r15, java.lang.String r16, float r17, float r18, javax.xml.transform.Transformer r19, com.lynx.tasm.behavior.ImageInterceptor.CompletionHandler r20) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r0 = "context"
            r6 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "handler"
            r12 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.bytedance.ies.bullet.service.base.api.IServiceToken r0 = r13.context
            boolean r0 = r13.useForest(r0)
            r8 = r16
            if (r0 == 0) goto L25
            r2 = 0
            r5 = 0
            if (r8 == 0) goto L42
            java.lang.String r1 = "base64:"
            r0 = 2
            boolean r1 = kotlin.text.StringsKt.startsWith$default(r8, r1, r2, r0, r5)
            r0 = 1
            if (r1 != r0) goto L42
        L25:
            java.util.List<com.lynx.tasm.LynxViewClient> r0 = r13.delegates
            java.util.Iterator r1 = r0.iterator()
        L2b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r5 = r1.next()
            com.lynx.tasm.LynxViewClient r5 = (com.lynx.tasm.LynxViewClient) r5
            r11 = r19
            r10 = r18
            r9 = r17
            r7 = r15
            r5.loadImage(r6, r7, r8, r9, r10, r11, r12)
            goto L2b
        L42:
            com.bytedance.ies.bullet.service.base.api.IServiceToken r0 = r13.context
            java.lang.String r2 = r13.sessionID(r0)
            if (r8 == 0) goto L9b
            com.bytedance.ies.bullet.forest.ForestLoader r1 = com.bytedance.ies.bullet.forest.ForestLoader.INSTANCE
            com.bytedance.forest.model.Response r0 = r1.fetchImageCache(r2, r8)
            if (r0 == 0) goto L58
            com.facebook.common.references.CloseableReference r4 = r0.LJ()
            if (r4 != 0) goto L65
        L58:
            r13.fetchLynxImageFromForest(r8, r2, r5)
            com.bytedance.forest.model.Response r0 = r1.fetchImageCache(r2, r8)
            if (r0 == 0) goto L9b
            com.facebook.common.references.CloseableReference r4 = r0.LJ()
        L65:
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Forest preload image "
            r1.append(r0)
            if (r4 != 0) goto L98
            java.lang.String r0 = "failed"
        L74:
            r1.append(r0)
            java.lang.String r0 = " for "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " on "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.bullet.service.base.api.LogLevel r1 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            java.lang.String r0 = ""
            r3.printLog(r2, r1, r0)
            if (r4 == 0) goto L25
            r12.imageLoadCompletion(r4, r5)
            return
        L98:
            java.lang.String r0 = "success"
            goto L74
        L9b:
            r4 = r5
            goto L65
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.impl.DefaultLynxViewClient.loadImage(android.content.Context, java.lang.String, java.lang.String, float, float, javax.xml.transform.Transformer, com.lynx.tasm.behavior.ImageInterceptor$CompletionHandler):void");
    }
}
