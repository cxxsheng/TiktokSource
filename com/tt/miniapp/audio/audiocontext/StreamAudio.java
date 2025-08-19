package com.tt.miniapp.audio.audiocontext;

import X.C1795310wi6;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.audio.audiocontext.AudioManager;
import com.tt.miniapp.audio.audiocontext.TTVideoAudio;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.audio.module.AudioStateModule;
import com.tt.miniapp.audio.module.StreamAudioStateModule;
import com.tt.miniapp.audio.module.StreamMediaDataSource;
import com.tt.miniapp.audio.report.StreamAudioReport;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.page.MiniAppViewService;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class StreamAudio extends TTVideoAudio {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Lazy mediaDataSourceMap$delegate;
    public final Lazy report$delegate;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.audio.audiocontext.TTVideoAudio, com.tt.miniapp.audio.audiocontext.AudioManager
    public String getTAG() {
        return "StreamAudio";
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final ConcurrentHashMap<Integer, StreamMediaDataSource> getMediaDataSourceMap() {
        return (ConcurrentHashMap) this.mediaDataSourceMap$delegate.getValue();
    }

    public final StreamAudioReport getReport() {
        return (StreamAudioReport) this.report$delegate.getValue();
    }

    @Override // com.tt.miniapp.audio.audiocontext.TTVideoAudio, com.tt.miniapp.audio.audiocontext.AudioManager
    public void releaseAllPlayers() {
        super.releaseAllPlayers();
        Collection<StreamMediaDataSource> collectionValues = getMediaDataSourceMap().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "mediaDataSourceMap.values");
        for (StreamMediaDataSource streamMediaDataSource : collectionValues) {
            streamMediaDataSource.close(streamMediaDataSource.getAudioId());
        }
        getMediaDataSourceMap().clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamAudio(BdpAppContext appContext) {
        super(appContext, "streamAudio");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.mediaDataSourceMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1442));
        this.report$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 400));
    }

    @Override // com.tt.miniapp.audio.audiocontext.TTVideoAudio, com.tt.miniapp.audio.audiocontext.AudioManager
    public void setAudioState(final AudioStateModule audioStateModule, final AudioManager.TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(audioStateModule, "audioStateModule");
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.StreamAudio.setAudioState.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:56:0x012e A[PHI: r3
              0x012e: PHI (r3v7 float) = (r3v6 float), (r3v9 float) binds: [B:53:0x0127, B:55:0x012c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 355
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.audio.audiocontext.StreamAudio.RunnableC2434181.run():void");
            }
        });
    }

    @Override // com.tt.miniapp.audio.audiocontext.TTVideoAudio, com.tt.miniapp.audio.audiocontext.AudioManager
    public AudioManager.AudioState getAudioState(int i, AudioManager.TaskListener taskListener) {
        AudioManager.AudioState audioState = super.getAudioState(i, taskListener);
        StreamMediaDataSource streamMediaDataSource = getMediaDataSourceMap().get(Integer.valueOf(i));
        if (streamMediaDataSource != null) {
            audioState.numOfChannels = streamMediaDataSource.getChannels();
            audioState.sampleBit = streamMediaDataSource.getBitDepth();
            audioState.sampleRate = streamMediaDataSource.getSampleRate();
        }
        return audioState;
    }

    @Override // com.tt.miniapp.audio.audiocontext.TTVideoAudio
    public TTVideoEngine buildTTVideoEngine(AudioStateModule audioStateModule, TTVideoAudio.TTMedia tTMedia) {
        Integer numValueOf;
        if (tTMedia != null && (numValueOf = Integer.valueOf(tTMedia.audioId)) != null) {
            Intrinsics.checkNotNull(audioStateModule, "null cannot be cast to non-null type com.tt.miniapp.audio.module.StreamAudioStateModule");
            StreamAudioStateModule streamAudioStateModule = (StreamAudioStateModule) audioStateModule;
            TTVideoEngine tTVideoEngineBuildTTVideoEngine = super.buildTTVideoEngine(streamAudioStateModule, tTMedia);
            if (tTVideoEngineBuildTTVideoEngine != null) {
                tTVideoEngineBuildTTVideoEngine.setIntOption(42084, 1);
                StreamMediaDataSource streamMediaDataSource = new StreamMediaDataSource(numValueOf.intValue(), streamAudioStateModule.getSampleRate(), streamAudioStateModule.getChannels(), streamAudioStateModule.getBitDepth(), new ALambdaS560S0200000_35(this, numValueOf, 66), new StreamAudio$buildTTVideoEngine$1$2(getReport()));
                tTVideoEngineBuildTTVideoEngine.setDataSource(streamMediaDataSource);
                getMediaDataSourceMap().put(numValueOf, streamMediaDataSource);
                return tTVideoEngineBuildTTVideoEngine;
            }
        }
        return null;
    }

    public final void addAudioData(final int i, byte[] bArr, AudioManager.TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        if (this.mSparseArray.get(i) == null) {
            taskListener.onFail(1001, "media not exist", null);
            sendErrorMsg(i, 10401, 91, "F", "internal error: media not exist");
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add audio data fail: ");
                sb.append(i);
                sb.append(" not exist");
                BdpLogger.d("StreamAudio", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        StreamMediaDataSource streamMediaDataSource = getMediaDataSourceMap().get(Integer.valueOf(i));
        if (streamMediaDataSource == null) {
            taskListener.onFail(1002, "media source is null", null);
            sendErrorMsg(i, 10401, 91, "F", "media source is null");
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("play fail: ");
                sb2.append(i);
                sb2.append(" not exist");
                BdpLogger.d("StreamAudio", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (bArr == null) {
            taskListener.onFail(1006, "data is null", null);
            sendErrorMsg(i, 20000, 99, "D", "audioData is invalid");
        } else {
            streamMediaDataSource.addAudioData(bArr, taskListener, new Function4<Integer, String, Integer, String, Unit>() { // from class: com.tt.miniapp.audio.audiocontext.StreamAudio.addAudioData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Integer num2, String str2) {
                    int iIntValue = num.intValue();
                    String errMsg = str;
                    int iIntValue2 = num2.intValue();
                    String errorType = str2;
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    Intrinsics.checkNotNullParameter(errorType, "errorType");
                    StreamAudio.this.sendErrorMsg(i, iIntValue, iIntValue2, errorType, errMsg);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.tt.miniapp.audio.audiocontext.TTVideoAudio, com.tt.miniapp.audio.audiocontext.AudioManager
    public void sendMsgState(int i, String state, Map<String, Object> map) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(state, "state");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMsgState, audioId:");
            sb.append(i);
            sb.append(", state:");
            sb.append(state);
            sb.append(", extraData:");
            sb.append(map);
            BdpLogger.d("StreamAudio", StringBuilderCache.release(sb));
        }
        getReport().reportStateChange(Integer.valueOf(i), state, map);
        C1795310wi6 c1795310wi6 = new C1795310wi6();
        c1795310wi6.LIZ.put("audioId", Integer.valueOf(i));
        c1795310wi6.LIZ.put("state", state);
        RenderType renderType = null;
        if (map != null) {
            obj = map.get("errNo");
        } else {
            obj = null;
        }
        if (!(obj instanceof Integer)) {
            obj = null;
        }
        c1795310wi6.LIZ.put("errCode", obj);
        if (map != null) {
            obj2 = map.get("errorCode");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Integer)) {
            obj2 = null;
        }
        c1795310wi6.LIZ.put("errorCode", obj2);
        if (map != null) {
            obj3 = map.get(BgAudioManagerClient.API_CALLBACK_ERRMSG);
        } else {
            obj3 = null;
        }
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        c1795310wi6.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, obj3);
        if (map != null) {
            obj4 = map.get("errorType");
        } else {
            obj4 = null;
        }
        if (!(obj4 instanceof String)) {
            obj4 = null;
        }
        c1795310wi6.LIZ.put("errorType", obj4);
        BaseRenderView currentPageRenderer = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getCurrentPageRenderer();
        if (!((JscCoreService) this.appContext.getService(JscCoreService.class)).isLynxMergeRuntime()) {
            if (currentPageRenderer != null) {
                renderType = currentPageRenderer.getRenderType();
            }
            if (renderType == RenderType.ANNIE) {
                BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
                if (bdpAnnieContainerService != null) {
                    bdpAnnieContainerService.sendMsgToLynxTmaCore(this.appContext, "onStreamAudioStateChange", new BdpCpApiInvokeParam(c1795310wi6.LIZ).toJson().toJson());
                    return;
                }
                return;
            }
        }
        ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) this.appContext.getService(CpApiService.class)).getApiRuntime(), "onStreamAudioStateChange", new BdpCpApiInvokeParam(c1795310wi6.LIZ)).build());
    }
}
