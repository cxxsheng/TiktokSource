package com.bytedance.live.livelink.kmp.impl.base.rtc;

import X.C0P1F;
import X.C0P1K;
import X.C0P1M;
import X.C0P22;
import X.C0P2L;
import X.C0P39;
import X.C0P3C;
import X.C0P4O;
import X.C0P9S;
import X.C640430OxS;
import X.C642430P1q;
import X.C643010P3w;
import X.C643030P3y;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import X.InterfaceC642740P2v;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.api.base.video.VideoDataType;
import com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion;
import com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig;
import com.bytedance.live.livelink.kmp.api.core.video.VideoPipelineType;
import com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidRtcClientStreamMixer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.TimeUtils;
import com.ss.bytertc.engine.data.VideoBufferType;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.live.ClientMixedStreamConfig;
import com.ss.bytertc.engine.live.IClientMixedStreamObserver;
import com.ss.bytertc.engine.live.MixedStreamClientMixVideoFormat;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamTaskErrorCode;
import com.ss.bytertc.engine.live.MixedStreamTaskEvent;
import com.ss.bytertc.engine.live.MixedStreamTaskInfo;
import com.ss.bytertc.engine.live.MixedStreamType;
import com.ss.bytertc.engine.video.IVideoFrame;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AndroidRtcClientStreamMixer extends C0P39 {
    public final Lazy LIZJ;
    public ClientMixedStreamConfig LIZLLL;
    public final C640430OxS LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRtcClientStreamMixer(InterfaceC642470P1u liveLinkService) {
        Boolean bool;
        super(liveLinkService);
        Intrinsics.checkNotNullParameter(liveLinkService, "liveLinkService");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(liveLinkService, 512));
        this.LIZLLL = new ClientMixedStreamConfig();
        C0P1M c0p1mLIZ = liveLinkService.LIZ();
        boolean z = false;
        if (c0p1mLIZ != null) {
            Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "enableVideoFrameMemOpt");
            if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null && bool.booleanValue()) {
                z = true;
            }
        }
        this.LJ = new C640430OxS(z);
    }

    @Override // X.C0P2R
    public final void LIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopMixStream taskId ");
        sb.append(taskId);
        C0P9S.LIZJ("AndroidRtcClientStreamMixer", StringBuilderCache.release(sb));
        this.LIZIZ = false;
        InterfaceC642410P1o interfaceC642410P1o = (InterfaceC642410P1o) this.LIZJ.getValue();
        if (interfaceC642410P1o != null) {
            interfaceC642410P1o.LJI(taskId);
        }
        this.LJ.LIZIZ = null;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C0P4O.LIZIZ));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0P1k] */
    @Override // X.C0P2R
    public final void LJ(MixedStreamConfig liveTranscoding, String taskId, String streamUrl) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(liveTranscoding, "liveTranscoding");
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        if (this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startMixStream return already start, taskId=");
            sb.append(taskId);
            C0P9S.LIZJ("AndroidRtcClientStreamMixer", StringBuilderCache.release(sb));
            return;
        }
        boolean z = true;
        this.LIZIZ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startMixStream call mRtcEngine != null ");
        if (this.LIZJ.getValue() == null) {
            z = false;
        }
        sb2.append(z);
        C0P9S.LIZJ("AndroidRtcClientStreamMixer", StringBuilderCache.release(sb2));
        ClientMixedStreamConfig clientMixedStreamConfig = new ClientMixedStreamConfig();
        this.LIZLLL = clientMixedStreamConfig;
        clientMixedStreamConfig.useAudioMixer = false;
        clientMixedStreamConfig.videoFormat = MixedStreamClientMixVideoFormat.MIXED_STREAM_CLIENT_MIX_VIDEO_FORMAT_TEXTURE_2D;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C643010P3w.LIZIZ));
        }
        InterfaceC642410P1o interfaceC642410P1o = (InterfaceC642410P1o) this.LIZJ.getValue();
        if (interfaceC642410P1o != 0) {
            interfaceC642410P1o.LJIILLIIL(new IClientMixedStreamObserver() { // from class: X.0P1k
                @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
                public final void onMixedFirstAudioFrame(String str) {
                    HashMap map = new HashMap();
                    map.put("taskId", str);
                    InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LIZ.LJIILL();
                    if (interfaceC642540P2bLJIILL2 != null) {
                        interfaceC642540P2bLJIILL2.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, new C0P26() { // from class: X.0P3t
                        }, map));
                    }
                }

                @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
                public final void onMixedFirstVideoFrame(String str) {
                    HashMap map = new HashMap();
                    map.put("taskId", str);
                    InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LIZ.LJIILL();
                    if (interfaceC642540P2bLJIILL2 != null) {
                        interfaceC642540P2bLJIILL2.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, new C0P26() { // from class: X.0P3u
                        }, map));
                    }
                }

                @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
                public final void onMixedVideoFrame(String str, final IVideoFrame iVideoFrame) {
                    VideoBufferType videoBufferTypeBufferType;
                    C0P1W c0p1wLJ;
                    VideoDataType videoDataType;
                    InterfaceC629630Og2 c629640Og3;
                    boolean z2;
                    AndroidRtcClientStreamMixer androidRtcClientStreamMixer = this.LIZ;
                    VideoBufferType videoBufferTypeBufferType2 = null;
                    if (iVideoFrame != null) {
                        videoBufferTypeBufferType = iVideoFrame.bufferType();
                    } else {
                        videoBufferTypeBufferType = null;
                    }
                    VideoBufferType videoBufferType = VideoBufferType.GL_TEXTURE;
                    if (videoBufferTypeBufferType != videoBufferType) {
                        if (iVideoFrame != null) {
                            videoBufferTypeBufferType2 = iVideoFrame.bufferType();
                        }
                        if (videoBufferTypeBufferType2 != VideoBufferType.RAW_MEMORY || iVideoFrame.pixelFormat() != VideoPixelFormat.I420) {
                            return;
                        }
                    }
                    C0P1Y c0p1yLJIJJ = androidRtcClientStreamMixer.LIZ.LJIJJ();
                    if (c0p1yLJIJJ != null && (c0p1wLJ = c0p1yLJIJJ.LJ(VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE, "VideoSubscribeMixerInputNode")) != null) {
                        if (iVideoFrame.bufferType() != videoBufferType && iVideoFrame.pixelFormat() == VideoPixelFormat.I420) {
                            videoDataType = VideoDataType.I420;
                        } else {
                            videoDataType = VideoDataType.Texture;
                        }
                        if (iVideoFrame.pixelFormat() == VideoPixelFormat.I420) {
                            c629640Og3 = new C0P0H(androidRtcClientStreamMixer.LJ.LIZ(iVideoFrame), iVideoFrame.planeData(0), iVideoFrame.planeStride(0), iVideoFrame.planeData(1), iVideoFrame.planeStride(1), iVideoFrame.planeData(2), iVideoFrame.planeStride(1));
                        } else {
                            iVideoFrame.addRef();
                            int iTextureId = iVideoFrame.textureId();
                            if (iVideoFrame.pixelFormat() == VideoPixelFormat.TEXTURE_OES) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c629640Og3 = new C629640Og3(null, null, iTextureId, z2, iVideoFrame.textureMatrix());
                        }
                        int iWidth = iVideoFrame.width();
                        int iHeight = iVideoFrame.height();
                        long jNanoTime = TimeUtils.nanoTime();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (iVideoFrame.bufferType() == videoBufferType) {
                            linkedHashMap.put("release_task", new Runnable() { // from class: X.0P3S
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    iVideoFrame.releaseRef();
                                }
                            });
                        }
                        c0p1wLJ.LIZJ(new C0P0K(false, videoDataType, c629640Og3, iWidth, iHeight, jNanoTime, linkedHashMap));
                    }
                }

                @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
                public final void onMixedDataFrame(String str, byte[] bArr, long j) {
                    HashMap map = new HashMap();
                    map.put("taskId", str);
                    map.put("dataFrame", bArr);
                    map.put("time", Long.valueOf(j));
                    InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LIZ.LJIILL();
                    if (interfaceC642540P2bLJIILL2 != null) {
                        interfaceC642540P2bLJIILL2.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C0P3V.LIZIZ, map));
                    }
                }

                @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
                public void onClientMixedStreamEvent(MixedStreamTaskInfo mixedStreamTaskInfo, MixedStreamType mixedStreamType, MixedStreamTaskEvent mixedStreamTaskEvent, MixedStreamTaskErrorCode mixedStreamTaskErrorCode) {
                    InterfaceC642540P2b interfaceC642540P2bLJIILL2;
                    HashMap map = new HashMap();
                    map.put("info", mixedStreamTaskInfo);
                    map.put("type", mixedStreamType);
                    map.put("event", mixedStreamTaskEvent);
                    map.put("error", mixedStreamTaskErrorCode);
                    if (mixedStreamTaskEvent != MixedStreamTaskEvent.UPDATE_SUCCESS && (interfaceC642540P2bLJIILL2 = this.LIZ.LIZ.LJIILL()) != null) {
                        interfaceC642540P2bLJIILL2.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642890P3k.LIZIZ, map));
                    }
                }

                @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
                public final void onMixedAudioFrame(String str, byte[] bArr, int i, long j) {
                    InterfaceC642540P2b interfaceC642540P2bLJIILL2;
                    C0P27 c0p27LIZIZ;
                    HashMap map = new HashMap();
                    map.put("taskId", str);
                    map.put("audioFrame", bArr);
                    map.put("frameNum", Integer.valueOf(i));
                    map.put("timeStampMs", Long.valueOf(j));
                    C642590P2g c642590P2g = new C642590P2g(InterceptModule.CLIENT_STREAM_MIX, C0P4I.LIZIZ, map);
                    C0P30 c0p30LIZLLL = this.LIZ.LIZ.LIZLLL();
                    if ((c0p30LIZLLL == null || (c0p27LIZIZ = c0p30LIZLLL.LIZIZ(c642590P2g)) == null || !c0p27LIZIZ.LIZ) && (interfaceC642540P2bLJIILL2 = this.LIZ.LIZ.LJIILL()) != null) {
                        interfaceC642540P2bLJIILL2.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, new C0P26() { // from class: X.0P3s
                        }, map));
                    }
                }

                @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
                public final void onCacheSyncVideoFrames(String str, String[] strArr, IVideoFrame[] iVideoFrameArr, byte[][] bArr, int i) {
                    if (iVideoFrameArr != null) {
                        for (IVideoFrame iVideoFrame : iVideoFrameArr) {
                            iVideoFrame.releaseRef();
                        }
                    }
                }
            });
        }
        InterfaceC642410P1o interfaceC642410P1o2 = (InterfaceC642410P1o) this.LIZJ.getValue();
        if (interfaceC642410P1o2 != null) {
            interfaceC642410P1o2.LJIIIIZZ(taskId, liveTranscoding, this.LIZLLL);
        }
    }

    @Override // X.C0P2R
    public final void LIZIZ(String taskId, TaskMixerConfig taskMixerConfig, List<C642430P1q> regions, String str, boolean z, boolean z2, HashMap<String, RTCWaterMarkRegion> map) throws JSONException {
        String strLIZLLL;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskMixerConfig, "taskMixerConfig");
        Intrinsics.checkNotNullParameter(regions, "regions");
        C0P1K c0p1k = taskMixerConfig.LJFF;
        if (c0p1k == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMixStream mixConfig is null ");
            sb.append(taskId);
            C0P3C.LIZIZ("AndroidRtcClientStreamMixer", StringBuilderCache.release(sb));
            return;
        }
        TaskMixerConfig.TaskType taskType = taskMixerConfig.LIZIZ;
        TaskMixerConfig.TaskType taskType2 = TaskMixerConfig.TaskType.MAIN;
        if (taskType == taskType2) {
            strLIZLLL = c0p1k.LIZLLL();
        } else {
            strLIZLLL = taskMixerConfig.LJI;
        }
        if (strLIZLLL == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateMixStream streamUrl is null taskId=");
            sb2.append(taskId);
            sb2.append(" mixType=");
            sb2.append(taskMixerConfig.LIZIZ);
            C0P3C.LIZIZ("AndroidRtcClientStreamMixer", StringBuilderCache.release(sb2));
            return;
        }
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        Intrinsics.checkNotNull(c0p1mLIZ, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.config.Config");
        Character characterLIZIZ = c0p1mLIZ.LIZIZ();
        Character character = Character.ANCHOR;
        boolean z3 = true;
        if (characterLIZIZ == character && strLIZLLL.length() != 0) {
            C0P22 c0p22LJIJ = this.LIZ.LJIJ();
            Intrinsics.checkNotNull(c0p22LJIJ, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager");
            AndroidStreamMixerManager androidStreamMixerManager = (AndroidStreamMixerManager) c0p22LJIJ;
            MixedStreamConfig mixedStreamConfigLJIJI = androidStreamMixerManager.LJIJI(taskId, false);
            if (mixedStreamConfigLJIJI == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("updateMixStream createMixedStreamConfig return null taskId=");
                sb3.append(taskId);
                C0P3C.LIZIZ("AndroidRtcClientStreamMixer", StringBuilderCache.release(sb3));
                return;
            }
            androidStreamMixerManager.LJIJ(regions, taskId, mixedStreamConfigLJIJI);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("taskId=");
            sb4.append(taskId);
            sb4.append(" regions=");
            sb4.append(regions);
            sb4.append(", sei=");
            sb4.append(str);
            C0P9S.LIZJ("AndroidRtcClientStreamMixer", StringBuilderCache.release(sb4));
            mixedStreamConfigLJIJI.userConfigExtraInfo = str;
            if (taskMixerConfig.LIZIZ == taskType2) {
                jSONObject = androidStreamMixerManager.LIZJ;
            } else {
                jSONObject = taskMixerConfig.LJII;
            }
            if (jSONObject != null && !TextUtils.isEmpty(strLIZLLL)) {
                try {
                    Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("stream-[0-9]+([0-9]{5})").matcher(strLIZLLL);
                    if (matcher.find()) {
                        jSONObject.put("streamName", matcher.group());
                        mixedStreamConfigLJIJI.authInfo = jSONObject;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.rt.AndroidRtcClientStreamMixer", "updateMixStream", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (taskMixerConfig.LIZIZ == TaskMixerConfig.TaskType.MAIN) {
                    androidStreamMixerManager.LIZJ = null;
                } else {
                    taskMixerConfig.LJII = null;
                }
            }
            InterfaceC642740P2v interfaceC642740P2vLJIIJJI = this.LIZ.LJIIJJI();
            if (interfaceC642740P2vLJIIJJI != null) {
                if (str == null) {
                    str = "";
                }
                interfaceC642740P2vLJIIJJI.LIZ(str);
            }
            if (map != null) {
                androidStreamMixerManager.LJIIZILJ(taskId, z2, map, mixedStreamConfigLJIJI);
            }
            if (z) {
                InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
                if (interfaceC642540P2bLJIILL != null) {
                    interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C643030P3y.LIZIZ));
                }
                InterfaceC642410P1o interfaceC642410P1o = (InterfaceC642410P1o) this.LIZJ.getValue();
                if (interfaceC642410P1o != null) {
                    interfaceC642410P1o.LJIILJJIL(taskId, mixedStreamConfigLJIJI, this.LIZLLL);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("updateMixStream taskId=");
        sb5.append(taskId);
        sb5.append(" notAnchor(");
        C0P1M c0p1mLIZ2 = this.LIZ.LIZ();
        Intrinsics.checkNotNull(c0p1mLIZ2, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.config.Config");
        if (c0p1mLIZ2.LIZIZ() == character) {
            z3 = false;
        }
        sb5.append(z3);
        sb5.append(" or streamUrlIsEmpty(");
        sb5.append(strLIZLLL);
        sb5.append(')');
        C0P9S.LIZIZ("AndroidRtcClientStreamMixer", StringBuilderCache.release(sb5));
    }
}
