package com.tt.miniapp.component.nativeview.video;

import X.AbstractC1793820wfh;
import X.C1793810wfg;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoTTAPIInsertVideo;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.video.utils.VideoLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS100S1300000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class InsertVideoPlayerApiHandler extends AbstractC1793820wfh {
    public static final Companion Companion = new Companion();
    public static final ConcurrentHashMap<Integer, String> firstVideoIdMap = new ConcurrentHashMap<>();

    public static final class Companion {
        public final ConcurrentHashMap<Integer, String> getFirstVideoIdMap() {
            return InsertVideoPlayerApiHandler.firstVideoIdMap;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsertVideoPlayerApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1793820wfh
    public void handleApi(final C1793810wfg paramParser, final ApiInvokeInfo apiInvokeInfo) {
        int length;
        String curRouteId;
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        VideoModelWrap videoModelWrap = paramParser.LIZ;
        Intrinsics.checkNotNullExpressionValue(videoModelWrap, "paramParser.params");
        String str = videoModelWrap.videoId;
        VideoLogger.i("InsertVideoPlayerApiHandler", apiInvokeInfo.getJsonParams().toJson());
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoId: ");
        sb.append(str);
        sb.append(", webview id: ");
        sb.append(videoModelWrap.webViewId);
        sb.append(", prerender: ");
        sb.append(videoModelWrap.prerender);
        sb.append(", prerender mode: ");
        sb.append(videoModelWrap.preRenderMode);
        sb.append(", src: ");
        sb.append(videoModelWrap.src);
        sb.append(", definition size: ");
        DefinitionEntity definitionEntity = videoModelWrap.definition;
        if (definitionEntity != null && (jSONArray = definitionEntity.list) != null) {
            length = jSONArray.length();
        } else {
            length = 0;
        }
        sb.append(length);
        sb.append(", auto play: ");
        sb.append(videoModelWrap.autoplay);
        objArr[0] = StringBuilderCache.release(sb);
        VideoLogger.i("InsertVideoPlayerApiHandler", objArr);
        PageTimeline pageTimeline = (PageTimeline) getContext().getService(PageTimeline.class);
        String str2 = videoModelWrap.routeId;
        if (str2 != null && str2.length() != 0) {
            curRouteId = videoModelWrap.routeId;
        } else {
            curRouteId = ((PageTimeline) getContext().getService(PageTimeline.class)).getCurRouteId();
        }
        Intrinsics.checkNotNullExpressionValue(curRouteId, "if (videoModelWrap.route… videoModelWrap.routeId }");
        pageTimeline.collectCompInfo(new TEVideoTTAPIInsertVideo(curRouteId, videoModelWrap), false);
        if (TTVideoPrerender.INSTANCE.isPrerenderTask(videoModelWrap)) {
            final long jUptimeMillis = SystemClock.uptimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("videoId: ");
            sb2.append(str);
            sb2.append(", start prerender task");
            VideoLogger.i("InsertVideoPlayerApiHandler", StringBuilderCache.release(sb2));
            BdpPool.runOnMain(new Function0<Unit>() { // from class: com.tt.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler.handleApi.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    TTVideoPrerender tTVideoPrerender = TTVideoPrerender.INSTANCE;
                    BdpAppContext context = InsertVideoPlayerApiHandler.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    long j = jUptimeMillis;
                    VideoModelWrap videoModelWrap2 = paramParser.LIZ;
                    Intrinsics.checkNotNullExpressionValue(videoModelWrap2, "paramParser.params");
                    JSONObject json = apiInvokeInfo.getJsonParams().toJson();
                    final InsertVideoPlayerApiHandler insertVideoPlayerApiHandler = InsertVideoPlayerApiHandler.this;
                    tTVideoPrerender.prerender(context, j, videoModelWrap2, json, new TTVideoPrerender.PrerenderCallback() { // from class: com.tt.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler.handleApi.1.1
                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void apiPermissionDenied() {
                            insertVideoPlayerApiHandler.callbackApiPermissionDenied();
                        }

                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void canceledByNewTask() {
                            insertVideoPlayerApiHandler.callbackCanceledByNewTask();
                        }

                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void invalidMpId() {
                            insertVideoPlayerApiHandler.callbackInvalidMpId();
                        }

                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void invalidSourceType() {
                            insertVideoPlayerApiHandler.callbackInvalidSourceType();
                        }

                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void nonNewComponent() {
                            insertVideoPlayerApiHandler.callbackNonNewComponent();
                        }

                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void poolPerformance() {
                            insertVideoPlayerApiHandler.callbackPoolPerformance();
                        }

                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void unsupportedRenderType() {
                            insertVideoPlayerApiHandler.callbackUnsupportedRenderType();
                        }

                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void waitingTimeout() {
                            insertVideoPlayerApiHandler.callbackWaitingTimeout();
                        }

                        @Override // com.tt.miniapp.video.prerender.TTVideoPrerender.PrerenderCallback
                        public void performed() {
                            BdpLogger.i("InsertVideoPlayerApiHandler", "handleApi, prerender task, performed");
                            insertVideoPlayerApiHandler.callbackOk();
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        BdpPool.runOnMain(new ALambdaS100S1300000_35(paramParser, this, apiInvokeInfo, str, 2));
    }
}
