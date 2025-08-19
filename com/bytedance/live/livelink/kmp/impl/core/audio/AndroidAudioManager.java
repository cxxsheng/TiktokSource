package com.bytedance.live.livelink.kmp.impl.core.audio;

import X.C0P0R;
import X.C0P1E;
import X.C0P1F;
import X.C0P1M;
import X.C0P3F;
import X.C0P4J;
import X.C0P9S;
import X.C1G0V;
import X.C642240P0x;
import X.C642760P2x;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import android.content.Context;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.structures.SAMICoreAudioBuffer;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.bytertc.engine.IAudioFrameObserver;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioFormat;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.utils.IAudioFrame;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS160S0101000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class AndroidAudioManager extends CommonAudioManager {
    public final C642240P0x LJIIL;
    public C0P0R LJIILIIL;
    public AudioSampleRate LJIILJJIL;
    public AudioChannel LJIILL;
    public C642760P2x LJIILLIIL;
    public CustomWorkThread LJIIZILJ;
    public volatile C1G0V LJIJ;
    public C0P4J LJIJI;

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final String LIZ() {
        String strValueOf;
        C0P4J c0p4j = this.LJIJI;
        if (c0p4j != null) {
            final C1G0V c1g0v = c0p4j.LIZ.LJIJ;
            if (c1g0v != null && c1g0v.LJIIL != null) {
                strValueOf = String.valueOf(c1g0v.LJIIL);
                TransmitHandler transmitHandler = c1g0v.LJJIIJZLJL;
                if (transmitHandler != null) {
                    transmitHandler.post(new Runnable() { // from class: X.0P3M
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb = c1g0v.LJIIL;
                            if (sb != null) {
                                sb.setLength(0);
                            }
                        }
                    });
                }
            } else {
                strValueOf = "";
            }
        } else {
            strValueOf = null;
        }
        return String.valueOf(strValueOf);
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final void LJLIIIL() {
        Object objLIZ;
        Context context;
        CustomWorkThread customWorkThread;
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ == null || (objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "context")) == null) {
            objLIZ = null;
        }
        if ((objLIZ instanceof Context) && (context = (Context) objLIZ) != null && ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0 && (customWorkThread = this.LJIIZILJ) != null) {
            customWorkThread.LIZ(new ALambdaS540S0200000_15(context, this, 68));
        }
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final void LJJLIIJ() {
        Object objLIZ;
        Context context;
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        CustomWorkThread customWorkThread = null;
        if (c0p1mLIZ == null || (objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "context")) == null) {
            objLIZ = null;
        }
        if ((objLIZ instanceof Context) && (context = (Context) objLIZ) != null && ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
            CustomWorkThread customWorkThreadLIZLLL = this.LJIIZILJ;
            if (customWorkThreadLIZLLL == null) {
                C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
                if (c0p3fLJIJI != null && (customWorkThreadLIZLLL = c0p3fLJIJI.LIZLLL("audioHandlerThread")) != null) {
                    ThreadMethodProxy.start(customWorkThreadLIZLLL.LIZ);
                    customWorkThread = customWorkThreadLIZLLL;
                }
            } else {
                customWorkThread = customWorkThreadLIZLLL;
            }
            this.LJIIZILJ = customWorkThread;
            if (customWorkThread != null) {
                customWorkThread.LIZ(new ALambdaS540S0200000_15(context, this, 69));
            }
        }
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final void stop() throws JSONException {
        boolean z;
        TransmitHandler transmitHandler;
        C0P9S.LIZJ("AndroidAudioManager", "stop call");
        super.stop();
        LJLIIIL();
        final C1G0V c1g0v = this.LJIJ;
        if (c1g0v != null && c1g0v.LJIJI && (transmitHandler = c1g0v.LJJIIJZLJL) != null) {
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new Runnable() { // from class: X.0P2X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SAMICore sAMICore;
                    c1g0v.LJJIII = false;
                    C1G0V c1g0v2 = c1g0v;
                    if (c1g0v2.LJII && (sAMICore = c1g0v2.LJIIIIZZ) != null) {
                        sAMICore.SAMICoreDestroyHandle();
                    }
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c1g0v.LJJIIJ;
                    if (pthreadHandlerThreadV2 != null) {
                        pthreadHandlerThreadV2.quit();
                    }
                    c1g0v.LJJIIJZLJL = null;
                }
            });
        }
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIILIIL = null;
        LJJIII(AudioFrameCallbackMethod.AUDIO_FRAME_CALLBACK_RECORD, new AudioFormat(this.LJIILJJIL, this.LJIILL));
        C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop call - livecore switch audio mode to MODE_MIC & update adm ");
            if (c0p1eLJIJJLI.LIZ() != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C0P9S.LIZJ("AndroidAudioManager", StringBuilderCache.release(sb));
            c0p1eLJIJJLI.switchAudioMode(1);
            AudioDeviceModule audioDeviceModuleLIZ = c0p1eLJIJJLI.LIZ();
            if (audioDeviceModuleLIZ != null) {
                audioDeviceModuleLIZ.EnableServerCfg();
                audioDeviceModuleLIZ.enableBuiltInNS(true);
            }
        }
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final void setAudioScenario(int i) {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidAudioManager setAudioScenario", new ALambdaS160S0101000_15(i, this, 5));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0P0x] */
    public AndroidAudioManager(LiveLinkService linkService) {
        super(linkService);
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        final ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15((InterfaceC642470P1u) linkService, 519);
        final ALambdaS846S0100000_15 aLambdaS846S0100000_152 = new ALambdaS846S0100000_15(this, 520);
        final ALambdaS846S0100000_15 aLambdaS846S0100000_153 = new ALambdaS846S0100000_15(this, 521);
        this.LJIIL = new IAudioFrameObserver(aLambdaS846S0100000_15, aLambdaS846S0100000_152, aLambdaS846S0100000_153) { // from class: X.0P0x
            public final Function0<C0P1M> LIZ;
            public final Function0<C1G0V> LIZIZ;
            public final Function0<C0P0R> LIZJ;
            public long LIZLLL;

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onCaptureMixedAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onPlaybackAudioFrame(IAudioFrame iAudioFrame) {
                C0P0R c0p0rInvoke;
                if (iAudioFrame != null && (c0p0rInvoke = this.LIZJ.invoke()) != null) {
                    c0p0rInvoke.LIZIZ();
                }
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onMixedAudioFrame(IAudioFrame iAudioFrame) {
                C0P0R c0p0rInvoke;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.LIZLLL > 20000) {
                    C0P9S.LIZLLL("InternalAudioFrameObserver", "onMixedAudioFrame");
                    this.LIZLLL = jCurrentTimeMillis;
                }
                if (iAudioFrame != null && (c0p0rInvoke = this.LIZJ.invoke()) != null && c0p0rInvoke.LIZLLL()) {
                    ByteBuffer dataBuffer = iAudioFrame.getDataBuffer();
                    iAudioFrame.data_size();
                    iAudioFrame.sample_rate().value();
                    iAudioFrame.channel().value();
                    iAudioFrame.timestamp_us();
                    c0p0rInvoke.LIZ(dataBuffer);
                }
            }

            /* JADX WARN: Type inference failed for: r0v18, types: [X.1G0X] */
            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRecordAudioFrame(final IAudioFrame iAudioFrame) {
                final C1G0V c1g0vInvoke;
                List<Integer> list;
                TransmitHandler transmitHandler;
                C1G0X c1g0x;
                if (iAudioFrame != null) {
                    C0P1M c0p1mInvoke = this.LIZ.invoke();
                    if (c0p1mInvoke != null && (c1g0vInvoke = this.LIZIZ.invoke()) != null && c1g0vInvoke.LJIJI && c1g0vInvoke.LJJIII) {
                        Object objLIZ = C0P1F.LIZ(c0p1mInvoke, c0p1mInvoke.LIZ, "audioMetricDisableSceneList");
                        if (!(objLIZ instanceof List) || (list = (List) objLIZ) == null) {
                            list = c0p1mInvoke.LJJIIZI;
                        }
                        if (!list.contains(Integer.valueOf(c0p1mInvoke.LJ().getValue()))) {
                            if (c1g0vInvoke.LJJIIZ == null) {
                                c1g0vInvoke.LJJIIZ = new Runnable() { // from class: X.1G0X
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int iSAMICoreProcess;
                                        int iSAMICoreSetProperty;
                                        Object[] objArr;
                                        String str;
                                        C1G0V c1g0v = c1g0vInvoke;
                                        IAudioFrame iAudioFrame2 = iAudioFrame;
                                        SAMICoreAudioBuffer sAMICoreAudioBuffer = c1g0v.LJIIJ;
                                        if (sAMICoreAudioBuffer != null) {
                                            int i = c1g0v.LJJ;
                                            if (i > 0 && c1g0v.LJJI >= i) {
                                                return;
                                            }
                                            long j = c1g0v.LJIILIIL;
                                            long j2 = j - (c1g0v.LJJIFFI * 100);
                                            c1g0v.LJIILIIL = j + 1;
                                            if (j2 < 0) {
                                                return;
                                            }
                                            long j3 = j2 % ((c1g0v.LJIL + r2) * 100);
                                            if (j3 >= c1g0v.LJIJJLI * 100) {
                                                return;
                                            }
                                            ShortBuffer shortBufferAsShortBuffer = iAudioFrame2.getDataBuffer().asShortBuffer();
                                            float[][] fArr = sAMICoreAudioBuffer.data;
                                            if (fArr == null || (!c1g0v.LJIJJ && fArr[0].length != shortBufferAsShortBuffer.limit())) {
                                                sAMICoreAudioBuffer.data = new float[][]{new float[iAudioFrame2.sample_rate().value() * iAudioFrame2.channel().value()]};
                                            }
                                            sAMICoreAudioBuffer.numberSamples = iAudioFrame2.sample_rate().value() / 100;
                                            for (int i2 = 0; i2 < shortBufferAsShortBuffer.limit(); i2++) {
                                                float[] fArr2 = sAMICoreAudioBuffer.data[0];
                                                if (i2 >= fArr2.length) {
                                                    break;
                                                }
                                                fArr2[i2] = shortBufferAsShortBuffer.get(i2) / ((float) Math.pow(2.0d, 15.0d));
                                            }
                                            sAMICoreAudioBuffer.isInterleave = 1;
                                            SAMICore sAMICore = c1g0v.LJIIIIZZ;
                                            int iSAMICoreSetProperty2 = 100000;
                                            if (sAMICore != null) {
                                                iSAMICoreProcess = sAMICore.SAMICoreProcess(c1g0v.LJIIIZ, null);
                                            } else {
                                                iSAMICoreProcess = 100000;
                                            }
                                            if (iSAMICoreProcess != 0) {
                                                C0P9S.LIZIZ("SAMICoreCEAudioMetrics", "AudioMetrics process audio data failed, ret " + iSAMICoreProcess);
                                                return;
                                            }
                                            if ((j3 + 1) % (c1g0v.LJIILJJIL * 100) == 0) {
                                                c1g0v.LJJI++;
                                                return;
                                            }
                                            SAMICoreProperty sAMICoreProperty = c1g0v.LJJII;
                                            SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyID_Common_SetInputEnd;
                                            sAMICoreProperty.id = sAMICorePropertyId;
                                            SAMICoreDataType sAMICoreDataType = SAMICoreDataType.SAMICoreDataType_Null;
                                            sAMICoreProperty.type = sAMICoreDataType;
                                            sAMICoreProperty.dataObjectArray = null;
                                            sAMICoreProperty.dataArrayLen = 0;
                                            SAMICore sAMICore2 = c1g0v.LJIIIIZZ;
                                            if (sAMICore2 != null) {
                                                iSAMICoreSetProperty = sAMICore2.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty);
                                                if (iSAMICoreSetProperty == 0) {
                                                    SAMICoreProperty sAMICoreProperty2 = new SAMICoreProperty();
                                                    SAMICore sAMICore3 = c1g0v.LJIIIIZZ;
                                                    if (sAMICore3 != null && sAMICore3.SAMICoreGetPropertyById(SAMICorePropertyId.SAMICorePropertyID_Common_GetResult, sAMICoreProperty2) == 0 && (objArr = sAMICoreProperty2.dataObjectArray) != null) {
                                                        Object obj = objArr[0];
                                                        if (obj instanceof String) {
                                                            str = (String) obj;
                                                        } else {
                                                            str = null;
                                                        }
                                                        c1g0v.LJIIJJI = str;
                                                        StringBuilder sb = c1g0v.LJIIL;
                                                        if (sb != null) {
                                                            sb.setLength(0);
                                                        }
                                                        if (c1g0v.LJIILL) {
                                                            c1g0v.LIZ("\"score\"");
                                                        }
                                                        if (c1g0v.LJIILLIIL) {
                                                            c1g0v.LIZ("\"cutoff_frequency\":{");
                                                        }
                                                        if (c1g0v.LJIIZILJ) {
                                                            c1g0v.LIZ("\"loudness\"");
                                                        }
                                                        if (c1g0v.LJIJ) {
                                                            c1g0v.LIZ("\"rms_stats\"");
                                                        }
                                                        StringBuilder sb2 = c1g0v.LJIIL;
                                                        if (sb2 != null && sb2.length() > 0) {
                                                            StringBuilder sb3 = c1g0v.LJIIL;
                                                            if (sb3 != null) {
                                                                sb3.deleteCharAt(sb2.length() - 1);
                                                            }
                                                            StringBuilder sb4 = c1g0v.LJIIL;
                                                            if (sb4 != null) {
                                                                sb4.insert(0, "{");
                                                                sb4.append("}");
                                                            }
                                                        }
                                                    }
                                                    SAMICoreProperty sAMICoreProperty3 = c1g0v.LJJII;
                                                    SAMICorePropertyId sAMICorePropertyId2 = SAMICorePropertyId.SAMICorePropertyID_Common_Reset;
                                                    sAMICoreProperty3.id = sAMICorePropertyId2;
                                                    sAMICoreProperty3.type = sAMICoreDataType;
                                                    sAMICoreProperty3.dataObjectArray = null;
                                                    sAMICoreProperty3.dataArrayLen = 0;
                                                    SAMICore sAMICore4 = c1g0v.LJIIIIZZ;
                                                    if (sAMICore4 != null) {
                                                        iSAMICoreSetProperty2 = sAMICore4.SAMICoreSetProperty(sAMICorePropertyId2, sAMICoreProperty3);
                                                    }
                                                    C0P9S.LIZ("SAMICoreCEAudioMetrics", "SAMICoreSetProperty audio frame process res " + iSAMICoreSetProperty2);
                                                    int iLIZIZ = c1g0v.LIZIZ();
                                                    if (iLIZIZ == 0) {
                                                        return;
                                                    }
                                                    C0P9S.LIZIZ("SAMICoreCEAudioMetrics", "setSamiProperty failed, ret " + iLIZIZ);
                                                    return;
                                                }
                                            } else {
                                                iSAMICoreSetProperty = 100000;
                                            }
                                            C0P9S.LIZIZ("SAMICoreCEAudioMetrics", "SAMICoreSetProperty input end failed, ret " + iSAMICoreSetProperty);
                                        }
                                    }
                                };
                            }
                            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c1g0vInvoke.LJJIIJ;
                            if (pthreadHandlerThreadV2 != null && ThreadMethodProxy.isAlive(pthreadHandlerThreadV2) && (transmitHandler = c1g0vInvoke.LJJIIJZLJL) != null && (c1g0x = c1g0vInvoke.LJJIIZ) != null) {
                                transmitHandler.post(c1g0x);
                            }
                        }
                    }
                    C0P0R c0p0rInvoke = this.LIZJ.invoke();
                    if (c0p0rInvoke != null && c0p0rInvoke.LJFF()) {
                        c0p0rInvoke.LJ(iAudioFrame.data_size(), iAudioFrame.sample_rate().value(), iAudioFrame.channel().value(), iAudioFrame.timestamp_us(), iAudioFrame.getDataBuffer());
                    }
                }
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRemoteUserAudioFrame(RemoteStreamKey remoteStreamKey, IAudioFrame iAudioFrame) {
                C0P0R c0p0rInvoke;
                if (iAudioFrame != null && (c0p0rInvoke = this.LIZJ.invoke()) != null && c0p0rInvoke.LJI() && remoteStreamKey != null) {
                    String str = remoteStreamKey.userId;
                    ByteBuffer dataBuffer = iAudioFrame.getDataBuffer();
                    iAudioFrame.data_size();
                    iAudioFrame.sample_rate().value();
                    iAudioFrame.channel().value();
                    iAudioFrame.timestamp_us();
                    c0p0rInvoke.LIZJ(str, dataBuffer);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS846S0100000_15, "getConfig");
                Intrinsics.checkNotNullParameter(aLambdaS846S0100000_152, "getAudioDiagnosis");
                Intrinsics.checkNotNullParameter(aLambdaS846S0100000_153, "getExternalAudioFrameObserver");
                this.LIZ = aLambdaS846S0100000_15;
                this.LIZIZ = aLambdaS846S0100000_152;
                this.LIZJ = aLambdaS846S0100000_153;
            }
        };
        this.LJIILJJIL = AudioSampleRate.AUDIO_SAMPLE_RATE_48000;
        this.LJIILL = AudioChannel.AUDIO_CHANNEL_STEREO;
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final void start(boolean z) throws JSONException {
        AudioDeviceModule audioDeviceModuleLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start call isNeedPublishFrame=");
        sb.append(z);
        C0P9S.LIZJ("AndroidAudioManager", StringBuilderCache.release(sb));
        super.start(z);
        LJJIII(AudioFrameCallbackMethod.AUDIO_FRAME_CALLBACK_RECORD, new AudioFormat(this.LJIILJJIL, this.LJIILL));
        C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI != null && (audioDeviceModuleLIZ = c0p1eLJIJJLI.LIZ()) != null) {
            C0P9S.LIZJ("AndroidAudioManager", "start call-enableBuiltInNS false");
            audioDeviceModuleLIZ.enableBuiltInNS(false);
        }
    }

    public final void LJJIII(AudioFrameCallbackMethod method, AudioFormat audioFormat) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642410P1o interfaceC642410P1oLIZ2;
        InterfaceC642410P1o interfaceC642410P1oLIZ3;
        InterfaceC642410P1o interfaceC642410P1oLIZ4;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(audioFormat, "audioFormat");
        if (this.LJIILIIL == null && !this.LJIIIIZZ) {
            InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
            if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ4 = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                interfaceC642410P1oLIZ4.LJIILL(method);
            }
            InterfaceC642090P0i interfaceC642090P0iLJIIZILJ2 = this.LIZ.LJIIZILJ();
            if (interfaceC642090P0iLJIIZILJ2 != null && (interfaceC642410P1oLIZ3 = interfaceC642090P0iLJIIZILJ2.LIZ()) != null) {
                interfaceC642410P1oLIZ3.LJJI(null);
                return;
            }
            return;
        }
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ3 = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ3 != null && (interfaceC642410P1oLIZ2 = interfaceC642090P0iLJIIZILJ3.LIZ()) != null) {
            interfaceC642410P1oLIZ2.LJII(method, audioFormat);
        }
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ4 = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ4 == null || (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ4.LIZ()) == null) {
            return;
        }
        interfaceC642410P1oLIZ.LJJI(this.LJIIL);
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final void LLIIZ(String str, boolean z) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642410P1o interfaceC642410P1oLIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableLocalAudio ");
        sb.append(z);
        sb.append(' ');
        sb.append(str);
        C0P9S.LIZJ("AndroidAudioManager", StringBuilderCache.release(sb));
        if (z) {
            InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
            if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ2 = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                interfaceC642410P1oLIZ2.startAudioCapture();
                return;
            }
            return;
        }
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ2 = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ2 == null || (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ2.LIZ()) == null) {
            return;
        }
        interfaceC642410P1oLIZ.stopAudioCapture();
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final void LLIILII(String filePath, String samiConfig) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Looper looper;
        Boolean bool;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(samiConfig, "samiConfig");
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "enableRtcAudioDiagnosis");
            if ((objLIZ instanceof Boolean) && (bool2 = (Boolean) objLIZ) != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = c0p1mLIZ.LJJIIZ;
            }
            if (zBooleanValue && this.LJIJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setDiagnosisModePath filePath=");
                sb.append(filePath);
                C0P9S.LIZJ("AndroidAudioManager", StringBuilderCache.release(sb));
                int iValue = this.LJIILJJIL.value();
                int iValue2 = this.LJIILL.value();
                Object objLIZ2 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "samiArrayObjectOpt");
                if ((objLIZ2 instanceof Boolean) && (bool = (Boolean) objLIZ2) != null) {
                    zBooleanValue2 = bool.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                final C1G0V c1g0v = new C1G0V(filePath, iValue, iValue2, samiConfig, zBooleanValue2);
                if (c1g0v.LJIJI) {
                    c1g0v.LJIIL = new StringBuilder();
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SAMICoreCEAudioMetrics");
                    c1g0v.LJJIIJ = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    PthreadHandlerThreadV2 pthreadHandlerThreadV22 = c1g0v.LJJIIJ;
                    if (pthreadHandlerThreadV22 != null && (looper = pthreadHandlerThreadV22.getLooper()) != null) {
                        TransmitHandler transmitHandler = new TransmitHandler(looper);
                        QmiHandler.setName2(transmitHandler, "SAMICoreCEAudioMetrics_prepare_handler");
                        c1g0v.LJJIIJZLJL = transmitHandler;
                    }
                    TransmitHandler transmitHandler2 = c1g0v.LJJIIJZLJL;
                    if (transmitHandler2 != null) {
                        transmitHandler2.post(new Runnable() { // from class: X.1G0T
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:15:0x0053 A[RETURN] */
                            /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() throws java.io.IOException {
                                /*
                                    Method dump skipped, instructions count: 241
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1G0T.run():void");
                            }
                        });
                    }
                }
                this.LJIJ = c1g0v;
                if (this.LJIJI == null) {
                    this.LJIJI = new C0P4J(this);
                }
            }
        }
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager, X.InterfaceC642480P1v
    public final void LJIILL(final AudioFrameCallbackMethod method, final AudioSampleRate audioSampleRate, final AudioChannel audioChannel, final Object obj) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(audioSampleRate, "audioSampleRate");
        Intrinsics.checkNotNullParameter(audioChannel, "audioChannel");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager setAudioFrameObserver", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.core.audio.AndroidAudioManager$setAudioFrameObserver$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C0P0R c0p0r;
                    AndroidAudioManager androidAudioManager = this.this$0;
                    Object obj2 = obj;
                    if (obj2 instanceof C0P0R) {
                        c0p0r = (C0P0R) obj2;
                    } else {
                        c0p0r = null;
                    }
                    androidAudioManager.LJIILIIL = c0p0r;
                    AudioSampleRate audioSampleRate2 = audioSampleRate;
                    androidAudioManager.LJIILJJIL = audioSampleRate2;
                    AudioChannel audioChannel2 = audioChannel;
                    androidAudioManager.LJIILL = audioChannel2;
                    androidAudioManager.LJJIII(method, new AudioFormat(audioSampleRate2, audioChannel2));
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
