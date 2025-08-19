package com.tt.miniapp.video.prerender;

import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.api.VideoModelWrapBuilder;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.video.prerender.TTVideoPrerenderHistory;
import com.tt.miniapp.video.utils.VideoLogger;
import com.tt.miniapp.view.webcore.ComponentConfig;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class TTVideoPrerender {
    public static volatile boolean currentPlayerStarting;
    public static volatile PrerenderTask prerenderTask;
    public static final TTVideoPrerender INSTANCE = new TTVideoPrerender();
    public static final Lazy enableReusedVideoAcrossPages$delegate = LazyKt__LazyJVMKt.lazy((TTVideoPrerender$enableReusedVideoAcrossPages$2) new Function0<Boolean>() { // from class: com.tt.miniapp.video.prerender.TTVideoPrerender$enableReusedVideoAcrossPages$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_tma_host_experiment_5");
            boolean z = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableReusedVideoAcrossPages, config = ");
            sb.append(settingJson);
            BdpLogger.i("TTVideoPrerender", StringBuilderCache.release(sb));
            if (settingJson == null || !settingJson.optBoolean("first_prerender", false) || !settingJson.optBoolean("enable_reuse_video_across_page", true)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final AtomicLong nextId = new AtomicLong(0);
    public static final ConcurrentHashMap<String, String> videoId2PrerenderIdMap = new ConcurrentHashMap<>();

    public interface PrerenderCallback {
        void apiPermissionDenied();

        void canceledByNewTask();

        void invalidMpId();

        void invalidSourceType();

        void nonNewComponent();

        void performed();

        void poolPerformance();

        void unsupportedRenderType();

        void waitingTimeout();
    }

    public static final class PrerenderTask {
        public volatile Function0<Unit> cancelCallback;
        public final WeakReference<BdpAppContext> context;
        public final long createTaskTimestamp;
        public final AtomicLong missTimes;
        public final JSONObject params;
        public volatile Function0<Unit> performCallback;
        public volatile boolean prepared;
        public final String prerenderId;
        public volatile boolean startCreatePrerenderComponent;
        public volatile boolean startPrerender;
        public final VideoModelWrap videoModelWrap;
        public final int webViewId;

        private Object[] getObjects() {
            return new Object[]{this.context, Integer.valueOf(this.webViewId), this.params, this.videoModelWrap};
        }

        public final PrerenderTask copy(WeakReference<BdpAppContext> context, int i, JSONObject params, VideoModelWrap videoModelWrap) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(videoModelWrap, "videoModelWrap");
            return new PrerenderTask(context, i, params, videoModelWrap);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PrerenderTask) {
                return CheckNpe.checkEqual(((PrerenderTask) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TTVideoPrerender$PrerenderTask:%s,%s,%s,%s", getObjects());
        }

        public final Function0<Unit> getCancelCallback() {
            return this.cancelCallback;
        }

        public final WeakReference<BdpAppContext> getContext() {
            return this.context;
        }

        public final long getCreateTaskTimestamp() {
            return this.createTaskTimestamp;
        }

        public final AtomicLong getMissTimes() {
            return this.missTimes;
        }

        public final JSONObject getParams() {
            return this.params;
        }

        public final Function0<Unit> getPerformCallback() {
            return this.performCallback;
        }

        public final boolean getPrepared() {
            return this.prepared;
        }

        public final String getPrerenderId() {
            return this.prerenderId;
        }

        public final boolean getStartCreatePrerenderComponent() {
            return this.startCreatePrerenderComponent;
        }

        public final boolean getStartPrerender() {
            return this.startPrerender;
        }

        public final VideoModelWrap getVideoModelWrap() {
            return this.videoModelWrap;
        }

        public final int getWebViewId() {
            return this.webViewId;
        }

        public final void setCancelCallback(Function0<Unit> function0) {
            this.cancelCallback = function0;
        }

        public final void setPerformCallback(Function0<Unit> function0) {
            this.performCallback = function0;
        }

        public final void setPrepared(boolean z) {
            this.prepared = z;
        }

        public final void setStartCreatePrerenderComponent(boolean z) {
            this.startCreatePrerenderComponent = z;
        }

        public final void setStartPrerender(boolean z) {
            this.startPrerender = z;
        }

        public PrerenderTask(WeakReference<BdpAppContext> context, int i, JSONObject params, VideoModelWrap videoModelWrap) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(videoModelWrap, "videoModelWrap");
            this.context = context;
            this.webViewId = i;
            this.params = params;
            this.videoModelWrap = videoModelWrap;
            this.missTimes = new AtomicLong(0L);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prerenderId_");
            sb.append(TTVideoPrerender.nextId.getAndIncrement());
            this.prerenderId = StringBuilderCache.release(sb);
            this.createTaskTimestamp = SystemClock.elapsedRealtime();
        }
    }

    public final boolean getCurrentPlayerStarting() {
        return currentPlayerStarting;
    }

    private final boolean getEnableReusedVideoAcrossPages() {
        return ((Boolean) enableReusedVideoAcrossPages$delegate.getValue()).booleanValue();
    }

    public final void destroyPrerenderVideoComponent() {
        BdpPool.runOnMain(AFLambdaS333S0000000_35.get$arr$(284));
    }

    public final boolean isPrerenderTask(VideoModelWrap videoModelWrap) {
        Intrinsics.checkNotNullParameter(videoModelWrap, "videoModelWrap");
        return videoModelWrap.prerender;
    }

    public final void setCurrentPlayerStarting(boolean z) {
        currentPlayerStarting = z;
        if (z) {
            return;
        }
        performPrerenderTask(prerenderTask);
    }

    public final void onTrimMemory(int i) {
        if (i >= 80 && prerenderTask != null) {
            BdpLogger.w("TTVideoPrerender", "onTrimMemory, recycle");
            destroyPrerenderVideoComponent();
        }
    }

    private final void performPrerenderTask(PrerenderTask prerenderTask2) {
        BdpAppContext bdpAppContext;
        if (prerenderTask2 == null || (bdpAppContext = prerenderTask2.getContext().get()) == null || prerenderTask2.getStartCreatePrerenderComponent()) {
            return;
        }
        prerenderTask2.setStartCreatePrerenderComponent(true);
        Function0<Unit> performCallback = prerenderTask2.getPerformCallback();
        if (performCallback != null) {
            performCallback.invoke();
        }
        prerenderTask2.setPerformCallback(null);
        prerenderTask2.setCancelCallback(null);
        BdpPool.runOnMain(new ALambdaS560S0200000_35(prerenderTask2, bdpAppContext, 87));
    }

    public final String getEventName(String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        String[] transferPerformanceEvents = TTVideoPrerenderConfig.INSTANCE.getBean().getTransferPerformanceEvents();
        if (transferPerformanceEvents == null || !ArraysKt___ArraysKt.contains(transferPerformanceEvents, origin)) {
            return origin;
        }
        return StringsKt__StringsJVMKt.replace$default(origin, "mp_video_", "mp_prerender_video_", false, 4, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String getNewVideoId(java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            r3 = 0
            r2 = 1
            if (r5 == 0) goto Ld
            int r0 = r5.length()     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto Ld
            r0 = 0
            goto Le
        Ld:
            r0 = 1
        Le:
            if (r0 == 0) goto L16
            if (r5 != 0) goto L14
            java.lang.String r5 = ""
        L14:
            monitor-exit(r4)
            return r5
        L16:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = com.tt.miniapp.video.prerender.TTVideoPrerender.videoId2PrerenderIdMap     // Catch: java.lang.Throwable -> L33
            java.lang.Object r1 = r0.get(r5)     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L2d
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L33
            if (r0 <= 0) goto L27
            goto L29
        L27:
            r0 = 0
            goto L2a
        L29:
            r0 = 1
        L2a:
            if (r0 != r2) goto L2d
            r3 = 1
        L2d:
            if (r3 == 0) goto L31
            monitor-exit(r4)
            return r1
        L31:
            monitor-exit(r4)
            return r5
        L33:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.prerender.TTVideoPrerender.getNewVideoId(java.lang.String):java.lang.String");
    }

    private final boolean isSupportedVideo(VideoModelWrap videoModelWrap) {
        JSONArray jSONArray;
        DefinitionEntity definitionEntity = videoModelWrap.definition;
        if (definitionEntity == null || (jSONArray = definitionEntity.list) == null || jSONArray.length() <= 0) {
            String str = videoModelWrap.src;
            Intrinsics.checkNotNullExpressionValue(str, "videoModelWrap.src");
            if (str.length() <= 0) {
                return false;
            }
        }
        String str2 = videoModelWrap.xToutiaoVid;
        Intrinsics.checkNotNullExpressionValue(str2, "videoModelWrap.xToutiaoVid");
        if (str2.length() == 0) {
            String str3 = videoModelWrap.xToutiaoVid;
            Intrinsics.checkNotNullExpressionValue(str3, "videoModelWrap.xToutiaoVid");
            if (str3.length() == 0) {
                String str4 = videoModelWrap.xToutiaoEncryptToken;
                Intrinsics.checkNotNullExpressionValue(str4, "videoModelWrap.xToutiaoEncryptToken");
                if (str4.length() == 0) {
                    String str5 = videoModelWrap.xToutiaoToken;
                    Intrinsics.checkNotNullExpressionValue(str5, "videoModelWrap.xToutiaoToken");
                    if (str5.length() == 0) {
                        String str6 = videoModelWrap.xToutiaoAuthToken;
                        Intrinsics.checkNotNullExpressionValue(str6, "videoModelWrap.xToutiaoAuthToken");
                        if (str6.length() == 0) {
                            String str7 = videoModelWrap.xToutiaoFetcher;
                            Intrinsics.checkNotNullExpressionValue(str7, "videoModelWrap.xToutiaoFetcher");
                            if (str7.length() == 0) {
                                String str8 = videoModelWrap.xToutiaoVideoModel;
                                Intrinsics.checkNotNullExpressionValue(str8, "videoModelWrap.xToutiaoVideoModel");
                                if (str8.length() == 0) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void play(MiniAppContext appContext, VideoModelWrap videoModelWrap) {
        VideoModelWrap videoModelWrap2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (videoModelWrap != null && videoModelWrap.prerender) {
            PrerenderTask prerenderTask2 = prerenderTask;
            String prerenderId = null;
            if (prerenderTask2 != null) {
                videoModelWrap2 = prerenderTask2.getVideoModelWrap();
            } else {
                videoModelWrap2 = null;
            }
            if (Intrinsics.areEqual(videoModelWrap, videoModelWrap2)) {
                PrerenderTask prerenderTask3 = prerenderTask;
                if (prerenderTask3 != null) {
                    prerenderTask3.setStartPrerender(true);
                }
                TTVideoPrerenderHistory tTVideoPrerenderHistory = TTVideoPrerenderHistory.INSTANCE;
                String uniqueId = appContext.getUniqueId();
                PrerenderTask prerenderTask4 = prerenderTask;
                if (prerenderTask4 != null) {
                    prerenderId = prerenderTask4.getPrerenderId();
                }
                TTVideoPrerenderHistory.State state = TTVideoPrerenderHistory.State.PLAY;
                String str = videoModelWrap.src;
                Intrinsics.checkNotNullExpressionValue(str, "playerEntity.src");
                tTVideoPrerenderHistory.record(uniqueId, prerenderId, state, str);
            }
        }
    }

    public final void prepared(MiniAppContext appContext, VideoModelWrap videoModelWrap) {
        VideoModelWrap videoModelWrap2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (videoModelWrap != null && videoModelWrap.prerender) {
            PrerenderTask prerenderTask2 = prerenderTask;
            String prerenderId = null;
            if (prerenderTask2 != null) {
                videoModelWrap2 = prerenderTask2.getVideoModelWrap();
            } else {
                videoModelWrap2 = null;
            }
            if (Intrinsics.areEqual(videoModelWrap, videoModelWrap2)) {
                PrerenderTask prerenderTask3 = prerenderTask;
                if (prerenderTask3 != null) {
                    prerenderTask3.setPrepared(true);
                }
                TTVideoPrerenderHistory tTVideoPrerenderHistory = TTVideoPrerenderHistory.INSTANCE;
                String uniqueId = appContext.getUniqueId();
                PrerenderTask prerenderTask4 = prerenderTask;
                if (prerenderTask4 != null) {
                    prerenderId = prerenderTask4.getPrerenderId();
                }
                TTVideoPrerenderHistory.State state = TTVideoPrerenderHistory.State.PREPARED;
                String str = videoModelWrap.src;
                Intrinsics.checkNotNullExpressionValue(str, "playerEntity.src");
                tTVideoPrerenderHistory.record(uniqueId, prerenderId, state, str);
            }
        }
    }

    public final void onError(MiniAppContext appContext, VideoModelWrap videoModelWrap) {
        VideoModelWrap videoModelWrap2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (videoModelWrap != null && videoModelWrap.prerender) {
            PrerenderTask prerenderTask2 = prerenderTask;
            String prerenderId = null;
            if (prerenderTask2 != null) {
                videoModelWrap2 = prerenderTask2.getVideoModelWrap();
            } else {
                videoModelWrap2 = null;
            }
            if (Intrinsics.areEqual(videoModelWrap, videoModelWrap2)) {
                BdpLogger.w("TTVideoPrerender", "onError, recycle");
                destroyPrerenderVideoComponent();
                TTVideoPrerenderHistory tTVideoPrerenderHistory = TTVideoPrerenderHistory.INSTANCE;
                String uniqueId = appContext.getUniqueId();
                PrerenderTask prerenderTask3 = prerenderTask;
                if (prerenderTask3 != null) {
                    prerenderId = prerenderTask3.getPrerenderId();
                }
                TTVideoPrerenderHistory.State state = TTVideoPrerenderHistory.State.ERROR;
                String str = videoModelWrap.src;
                Intrinsics.checkNotNullExpressionValue(str, "playerEntity.src");
                tTVideoPrerenderHistory.record(uniqueId, prerenderId, state, str);
            }
        }
    }

    public final Pair<Boolean, String> isPreRendered(BdpAppContext context, JSONObject jSONObject) throws JSONException {
        long jIncrementAndGet;
        AtomicLong missTimes;
        String prerenderId;
        String prerenderId2;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        VideoModelWrap videoModelWrapData = new VideoModelWrapBuilder(jSONObject).data();
        String videoId = videoModelWrapData.videoId;
        Pair<Boolean, String> pairIsPreRendered$getResult = isPreRendered$getResult(videoModelWrapData, jSONObject, videoId, context);
        String prerenderId3 = null;
        if (pairIsPreRendered$getResult.getFirst().booleanValue()) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoId: ");
            sb.append(videoId);
            sb.append(", prerender id: ");
            PrerenderTask prerenderTask2 = prerenderTask;
            if (prerenderTask2 != null) {
                prerenderId = prerenderTask2.getPrerenderId();
            } else {
                prerenderId = null;
            }
            sb.append(prerenderId);
            sb.append(", hit prerender task");
            objArr[0] = StringBuilderCache.release(sb);
            VideoLogger.i("TTVideoPrerender", objArr);
            if (jSONObject != null) {
                jSONObject.put("usePrerender", true);
                PrerenderTask prerenderTask3 = prerenderTask;
                if (prerenderTask3 != null && prerenderTask3.getPrepared()) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("prerenderStatus", i);
            }
            Intrinsics.checkNotNullExpressionValue(videoId, "videoId");
            if (videoId.length() > 0) {
                synchronized (this) {
                    ConcurrentHashMap<String, String> concurrentHashMap = videoId2PrerenderIdMap;
                    PrerenderTask prerenderTask4 = prerenderTask;
                    if (prerenderTask4 == null || (prerenderId2 = prerenderTask4.getPrerenderId()) == null) {
                        prerenderId2 = "";
                    }
                    concurrentHashMap.put(videoId, prerenderId2);
                }
            } else {
                VideoLogger.e("TTVideoPrerender", "videoId cannot be null!!!");
            }
            prerenderTask = null;
        } else {
            Object[] objArr2 = new Object[1];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("videoId: ");
            sb2.append(videoId);
            sb2.append(", prerender id: ");
            PrerenderTask prerenderTask5 = prerenderTask;
            if (prerenderTask5 != null) {
                prerenderId3 = prerenderTask5.getPrerenderId();
            }
            sb2.append(prerenderId3);
            sb2.append(", not hit prerender task");
            objArr2[0] = StringBuilderCache.release(sb2);
            VideoLogger.i("TTVideoPrerender", objArr2);
            PrerenderTask prerenderTask6 = prerenderTask;
            if (prerenderTask6 != null && (missTimes = prerenderTask6.getMissTimes()) != null) {
                jIncrementAndGet = missTimes.incrementAndGet();
            } else {
                jIncrementAndGet = 0;
            }
            if (jIncrementAndGet >= TTVideoPrerenderConfig.INSTANCE.getBean().getMaxNumberOfPrerenderMisses()) {
                VideoLogger.w("TTVideoPrerender", "recycle prerender component, miss too many times");
                INSTANCE.destroyPrerenderVideoComponent();
                return pairIsPreRendered$getResult;
            }
        }
        return pairIsPreRendered$getResult;
    }

    public static final Pair<Boolean, String> isPreRendered$getResult(VideoModelWrap videoModeWrap, JSONObject jSONObject, String str, BdpAppContext bdpAppContext) {
        String strOptString;
        VideoModelWrap videoModelWrap;
        String prerenderId;
        String prerenderId2;
        long createTaskTimestamp;
        Pair<Boolean, String> pair;
        String prerenderId3;
        Integer numValueOf;
        String prerenderId4;
        Integer numValueOf2;
        String prerenderId5;
        String prerenderId6;
        String prerenderId7;
        String prerenderId8;
        String prerenderId9;
        String strOptString2;
        TTVideoPrerender tTVideoPrerender = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(videoModeWrap, "videoModeWrap");
        String str2 = "";
        if (!tTVideoPrerender.isSupportedVideo(videoModeWrap)) {
            return new Pair<>(Boolean.FALSE, "");
        }
        if (jSONObject != null) {
            strOptString = jSONObject.optString("renderType", "");
        } else {
            strOptString = null;
        }
        if (!Intrinsics.areEqual(strOptString, "new")) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoId: ");
            sb.append(str);
            sb.append(", different render type: ");
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("renderType", "");
            } else {
                strOptString2 = null;
            }
            sb.append(strOptString2);
            objArr[0] = StringBuilderCache.release(sb);
            VideoLogger.w("TTVideoPrerender", objArr);
            return new Pair<>(Boolean.FALSE, "");
        }
        PrerenderTask prerenderTask2 = prerenderTask;
        if (prerenderTask2 != null) {
            videoModelWrap = prerenderTask2.getVideoModelWrap();
        } else {
            videoModelWrap = null;
        }
        if (Intrinsics.areEqual(videoModeWrap, videoModelWrap)) {
            try {
                NativeComponentService nativeComponentService = (NativeComponentService) bdpAppContext.getService(NativeComponentService.class);
                PrerenderTask prerenderTask3 = prerenderTask;
                if (prerenderTask3 == null || (prerenderId2 = prerenderTask3.getPrerenderId()) == null) {
                    prerenderId2 = "";
                }
                if (!nativeComponentService.getComponentViewV1(prerenderId2).isSuccess()) {
                    Object[] objArr2 = new Object[1];
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("videoId: ");
                    sb2.append(str);
                    sb2.append(", prerender id: ");
                    PrerenderTask prerenderTask4 = prerenderTask;
                    if (prerenderTask4 != null) {
                        prerenderId9 = prerenderTask4.getPrerenderId();
                    } else {
                        prerenderId9 = null;
                    }
                    sb2.append(prerenderId9);
                    sb2.append(", component is destroyed");
                    objArr2[0] = StringBuilderCache.release(sb2);
                    VideoLogger.w("TTVideoPrerender", objArr2);
                    return new Pair<>(Boolean.FALSE, "");
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                PrerenderTask prerenderTask5 = prerenderTask;
                if (prerenderTask5 != null) {
                    createTaskTimestamp = prerenderTask5.getCreateTaskTimestamp();
                } else {
                    createTaskTimestamp = 0;
                }
                long j = jElapsedRealtime - createTaskTimestamp;
                TTVideoPrerenderConfig tTVideoPrerenderConfig = TTVideoPrerenderConfig.INSTANCE;
                if (j > tTVideoPrerenderConfig.getBean().getValidityPeriod()) {
                    Object[] objArr3 = new Object[1];
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("videoId: ");
                    sb3.append(str);
                    sb3.append(", prerender id: ");
                    PrerenderTask prerenderTask6 = prerenderTask;
                    if (prerenderTask6 != null) {
                        prerenderId8 = prerenderTask6.getPrerenderId();
                    } else {
                        prerenderId8 = null;
                    }
                    sb3.append(prerenderId8);
                    sb3.append(", is expired");
                    objArr3[0] = StringBuilderCache.release(sb3);
                    VideoLogger.w("TTVideoPrerender", objArr3);
                    return new Pair<>(Boolean.FALSE, "");
                }
                PrerenderTask prerenderTask7 = prerenderTask;
                if (prerenderTask7 != null && prerenderTask7.getWebViewId() == videoModeWrap.webViewId) {
                    if (tTVideoPrerenderConfig.getBean().getUsePreRenderingEngine()) {
                        Boolean bool = Boolean.TRUE;
                        PrerenderTask prerenderTask8 = prerenderTask;
                        if (prerenderTask8 != null && (prerenderId7 = prerenderTask8.getPrerenderId()) != null) {
                            str2 = prerenderId7;
                        }
                        return new Pair<>(bool, str2);
                    }
                    PrerenderTask prerenderTask9 = prerenderTask;
                    if (prerenderTask9 != null && prerenderTask9.getPrepared()) {
                        Boolean bool2 = Boolean.TRUE;
                        PrerenderTask prerenderTask10 = prerenderTask;
                        if (prerenderTask10 != null && (prerenderId6 = prerenderTask10.getPrerenderId()) != null) {
                            str2 = prerenderId6;
                        }
                        return new Pair<>(bool2, str2);
                    }
                } else {
                    if (tTVideoPrerender.getEnableReusedVideoAcrossPages()) {
                        NativeComponentService nativeComponentService2 = (NativeComponentService) bdpAppContext.getService(NativeComponentService.class);
                        PrerenderTask prerenderTask11 = prerenderTask;
                        if (prerenderTask11 == null || (prerenderId4 = prerenderTask11.getPrerenderId()) == null) {
                            prerenderId4 = "";
                        }
                        NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.VIDEO;
                        PrerenderTask prerenderTask12 = prerenderTask;
                        if (prerenderTask12 != null) {
                            numValueOf2 = Integer.valueOf(prerenderTask12.getWebViewId());
                        } else {
                            numValueOf2 = null;
                        }
                        if (nativeComponentService2.changeWebView(prerenderId4, nativeComponent, numValueOf2, videoModeWrap.webViewId).isSuccess()) {
                            Boolean bool3 = Boolean.TRUE;
                            PrerenderTask prerenderTask13 = prerenderTask;
                            if (prerenderTask13 != null && (prerenderId5 = prerenderTask13.getPrerenderId()) != null) {
                                str2 = prerenderId5;
                            }
                            pair = new Pair<>(bool3, str2);
                        } else {
                            pair = new Pair<>(Boolean.FALSE, "");
                        }
                    } else {
                        pair = new Pair<>(Boolean.FALSE, "");
                    }
                    Object[] objArr4 = new Object[1];
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("videoId: ");
                    sb4.append(str);
                    sb4.append(", prerender id: ");
                    PrerenderTask prerenderTask14 = prerenderTask;
                    if (prerenderTask14 != null) {
                        prerenderId3 = prerenderTask14.getPrerenderId();
                    } else {
                        prerenderId3 = null;
                    }
                    sb4.append(prerenderId3);
                    sb4.append(", different webViewId: (");
                    PrerenderTask prerenderTask15 = prerenderTask;
                    if (prerenderTask15 != null) {
                        numValueOf = Integer.valueOf(prerenderTask15.getWebViewId());
                    } else {
                        numValueOf = null;
                    }
                    sb4.append(numValueOf);
                    sb4.append(", ");
                    sb4.append(videoModeWrap.webViewId);
                    sb4.append("), reused result: ");
                    sb4.append(pair.getFirst().booleanValue());
                    objArr4[0] = StringBuilderCache.release(sb4);
                    VideoLogger.w("TTVideoPrerender", objArr4);
                    return pair;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.pre7.ttv16", "ispre1ren4res", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("videoId: ");
                sb5.append(str);
                sb5.append(", prerender id: ");
                PrerenderTask prerenderTask16 = prerenderTask;
                if (prerenderTask16 != null) {
                    prerenderId = prerenderTask16.getPrerenderId();
                } else {
                    prerenderId = null;
                }
                sb5.append(prerenderId);
                sb5.append(", get component error: ");
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                sb5.append(message);
                VideoLogger.logOrThrow("TTVideoPrerender", StringBuilderCache.release(sb5));
                return new Pair<>(Boolean.FALSE, "");
            }
        }
        return new Pair<>(Boolean.FALSE, "");
    }

    public final void prerender(BdpAppContext context, long j, VideoModelWrap wrap, JSONObject json, final PrerenderCallback callback) throws JSONException {
        String prerenderId;
        String prerenderId2;
        Boolean boolValueOf;
        Function0<Unit> cancelCallback;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String str = wrap.videoId;
        TTVideoPrerenderConfig tTVideoPrerenderConfig = TTVideoPrerenderConfig.INSTANCE;
        if (!tTVideoPrerenderConfig.getBean().getEnablePrerender()) {
            VideoLogger.i("TTVideoPrerender", "prerender is disabled");
            callback.apiPermissionDenied();
            return;
        }
        JSONObject jSONObject = SettingsDAO.getJSONObject(context.getApplicationContext(), Settings.BDP_DEVICE_SCORES);
        double dOptDouble = 0.0d;
        if (jSONObject != null) {
            dOptDouble = jSONObject.optDouble("overall", 0.0d);
        }
        if (dOptDouble < tTVideoPrerenderConfig.getBean().getMinDeviceOverallScore()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("device score: ");
            sb.append(dOptDouble);
            sb.append(", is below threshold, threshold: ");
            sb.append(tTVideoPrerenderConfig.getBean().getMinDeviceOverallScore());
            VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb));
            callback.poolPerformance();
            return;
        }
        int currentWebViewId = ((MiniAppStatusService) context.getService(MiniAppStatusService.class)).getCurrentWebViewId();
        WebViewManager.IRender render = ((WebViewManager) context.getService(WebViewManager.class)).getRender(currentWebViewId);
        if (render != null && render.getWebView().isEmbedModeEnabled() && ComponentConfig.Companion.useSurfaceVideo(true)) {
            NativeComponentService nativeComponentService = (NativeComponentService) context.getService(NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.VIDEO;
            nativeComponentService.setComponentExperiment(nativeComponent, json);
            if (!nativeComponentService.isComponentExperiment(nativeComponent)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("videoId: ");
                sb2.append(str);
                sb2.append(", isComponentExperiment is false");
                VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb2));
                callback.nonNewComponent();
                return;
            }
            if (!isSupportedVideo(wrap)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("videoId: ");
                sb3.append(str);
                sb3.append(", not an ordinary video");
                VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb3));
                callback.invalidSourceType();
                return;
            }
            String[] blackListMpId = tTVideoPrerenderConfig.getBean().getBlackListMpId();
            if (blackListMpId != null && ArraysKt___ArraysKt.contains(blackListMpId, context.getAppInfo().getAppId())) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("videoId: ");
                sb4.append(str);
                sb4.append(", app: ");
                sb4.append(context.getAppInfo().getAppId());
                sb4.append(", in black list");
                VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb4));
                callback.invalidMpId();
                return;
            }
            PrerenderTask prerenderTask2 = prerenderTask;
            if (prerenderTask2 != null) {
                Object[] objArr = new Object[1];
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("videoId: ");
                sb5.append(str);
                sb5.append(", prerender id: ");
                PrerenderTask prerenderTask3 = prerenderTask;
                if (prerenderTask3 != null) {
                    prerenderId2 = prerenderTask3.getPrerenderId();
                } else {
                    prerenderId2 = null;
                }
                sb5.append(prerenderId2);
                sb5.append(", need destroy prerender component, start: ");
                PrerenderTask prerenderTask4 = prerenderTask;
                if (prerenderTask4 != null) {
                    boolValueOf = Boolean.valueOf(prerenderTask4.getStartPrerender());
                } else {
                    boolValueOf = null;
                }
                sb5.append(boolValueOf);
                objArr[0] = StringBuilderCache.release(sb5);
                VideoLogger.i("TTVideoPrerender", objArr);
                PrerenderTask prerenderTask5 = prerenderTask;
                if (prerenderTask5 != null && !prerenderTask5.getStartPrerender()) {
                    PrerenderTask prerenderTask6 = prerenderTask;
                    if (prerenderTask6 != null && (cancelCallback = prerenderTask6.getCancelCallback()) != null) {
                        cancelCallback.invoke();
                    }
                    PrerenderTask prerenderTask7 = prerenderTask;
                    if (prerenderTask7 != null) {
                        prerenderTask7.setCancelCallback(null);
                    }
                    PrerenderTask prerenderTask8 = prerenderTask;
                    if (prerenderTask8 != null) {
                        prerenderTask8.setPerformCallback(null);
                    }
                }
                try {
                    ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponentV1 = ((NativeComponentService) context.getService(NativeComponentService.class)).destroyComponentV1(prerenderTask2.getPrerenderId());
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("videoId: ");
                    sb6.append(str);
                    sb6.append(", destroy prerender component, isSuccess: ");
                    sb6.append(extendOperateResultDestroyComponentV1.isSuccess());
                    sb6.append(", error msg: ");
                    sb6.append(extendOperateResultDestroyComponentV1.getErrMsg());
                    VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb6));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.vi.pre7.ttv16", "pre16", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("videoId: ");
                    sb7.append(str);
                    sb7.append(", destroy prerender component error: ");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    sb7.append(message);
                    VideoLogger.logOrThrow("TTVideoPrerender", StringBuilderCache.release(sb7));
                }
            }
            json.put("renderType", "new");
            prerenderTask = new PrerenderTask(new WeakReference(context), currentWebViewId, json, wrap);
            PrerenderTask prerenderTask9 = prerenderTask;
            if (prerenderTask9 != null) {
                prerenderTask9.setPerformCallback(new ALambdaS866S0100000_35(callback, 436));
            }
            if (currentPlayerStarting) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("videoId: ");
                sb8.append(str);
                sb8.append(", the current player is starting");
                VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb8));
                PrerenderTask prerenderTask10 = prerenderTask;
                if (prerenderTask10 != null) {
                    prerenderTask10.setCancelCallback(new ALambdaS866S0100000_35(callback, 437));
                }
                BdpPool.postMain(TTVideoPrerenderConfig.INSTANCE.getBean().getPrerenderMaxDelayTime() * 1000, new Runnable() { // from class: com.tt.miniapp.video.prerender.TTVideoPrerender.prerender.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String prerenderId3;
                        Object[] objArr2 = new Object[1];
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("videoId: ");
                        sb9.append(str);
                        sb9.append(", prerender id: ");
                        PrerenderTask prerenderTask11 = TTVideoPrerender.prerenderTask;
                        if (prerenderTask11 != null) {
                            prerenderId3 = prerenderTask11.getPrerenderId();
                        } else {
                            prerenderId3 = null;
                        }
                        sb9.append(prerenderId3);
                        sb9.append(", prerender timeout");
                        objArr2[0] = StringBuilderCache.release(sb9);
                        VideoLogger.i("TTVideoPrerender", objArr2);
                        PrerenderTask prerenderTask12 = TTVideoPrerender.prerenderTask;
                        if (prerenderTask12 != null && !prerenderTask12.getStartCreatePrerenderComponent()) {
                            callback.waitingTimeout();
                            TTVideoPrerender tTVideoPrerender = TTVideoPrerender.INSTANCE;
                            TTVideoPrerender.prerenderTask = null;
                        }
                    }
                });
            } else {
                performPrerenderTask(prerenderTask);
            }
            Object[] objArr2 = new Object[1];
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("videoId: ");
            sb9.append(str);
            sb9.append(", prerender id: ");
            PrerenderTask prerenderTask11 = prerenderTask;
            if (prerenderTask11 != null) {
                prerenderId = prerenderTask11.getPrerenderId();
            } else {
                prerenderId = null;
            }
            sb9.append(prerenderId);
            sb9.append(", prerender task duration: ");
            sb9.append(SystemClock.uptimeMillis() - j);
            sb9.append(", current player starting: ");
            sb9.append(currentPlayerStarting);
            objArr2[0] = StringBuilderCache.release(sb9);
            VideoLogger.i("TTVideoPrerender", objArr2);
            return;
        }
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("videoId: ");
        sb10.append(str);
        sb10.append(", webview id: ");
        sb10.append(currentWebViewId);
        sb10.append(", not support embed mode");
        VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb10));
        callback.unsupportedRenderType();
    }
}
