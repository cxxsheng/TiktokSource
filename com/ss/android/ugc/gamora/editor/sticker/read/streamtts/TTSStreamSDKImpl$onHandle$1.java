package com.ss.android.ugc.gamora.editor.sticker.read.streamtts;

import X.C2308251FGq;
import X.C2308271FGs;
import X.InterfaceC2308291FGu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.mammon.audiosdk.structures.SAMICoreTimeStretcherProperty;
import com.mammon.audiosdk.structures.SAMICoreTtsProcessParameter;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSStreamSDKImpl$onHandle$1", f = "TTSStreamSDKImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class TTSStreamSDKImpl$onHandle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2308251FGq $taskInfo;
    public int label;
    public final /* synthetic */ C2308271FGs this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTSStreamSDKImpl$onHandle$1(C2308271FGs c2308271FGs, C2308251FGq c2308251FGq, Continuation<? super TTSStreamSDKImpl$onHandle$1> continuation) {
        super(2, continuation);
        this.this$0 = c2308271FGs;
        this.$taskInfo = c2308251FGq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TTSStreamSDKImpl$onHandle$1(this.this$0, this.$taskInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Long lValueOf;
        SAMICore sAMICore;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2308271FGs c2308271FGs = this.this$0;
            C2308251FGq c2308251FGq = this.$taskInfo;
            c2308271FGs.getClass();
            ToolsLogUtil.d(ToolsLogBusiness.StreamTTS.INSTANCE, "sdk startReading");
            c2308271FGs.LIZIZ();
            if (c2308251FGq.LJFF != 1.0f) {
                SAMICoreTimeStretcherProperty sAMICoreTimeStretcherProperty = new SAMICoreTimeStretcherProperty();
                sAMICoreTimeStretcherProperty.scale = 1 / c2308251FGq.LJFF;
                sAMICoreTimeStretcherProperty.reservingPitch = true;
                SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
                SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICore_PropertyID_Stream_Play_TTS_Online_Set_TimeStrecher;
                sAMICoreProperty.id = sAMICorePropertyId;
                sAMICoreProperty.type = SAMICoreDataType.SAMICore_DataType_TimeStretcher_ScaleInfo;
                sAMICoreProperty.dataObjectArray = new SAMICoreTimeStretcherProperty[]{sAMICoreTimeStretcherProperty};
                sAMICoreProperty.dataArrayLen = 1;
                SAMICore sAMICore2 = c2308271FGs.LIZ;
                if (sAMICore2 != null) {
                    sAMICore2.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty);
                }
            }
            String str = c2308251FGq.LJII;
            String str2 = c2308251FGq.LJI;
            try {
                Charset charset = Charsets.UTF_8;
                byte[] bytes = str2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                str2 = new String(bytes, charset);
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.str26.tts3", "str2enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                ToolsLogUtil.e(ToolsLogBusiness.StreamTTS.INSTANCE, "strEncode throw e=" + e + ", string = " + str2);
            }
            int i = c2308251FGq.LJ;
            boolean z2 = c2308251FGq.LJIIIZ;
            int i2 = c2308251FGq.LJIIIIZZ;
            ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("process start-->speakerId:");
            sb.append(str);
            sb.append(" speakerText:");
            sb.append(str2);
            sb.append(" rate:");
            sb.append(i);
            sb.append(" isConcurrency:");
            sb.append(false);
            sb.append(" enablePlay:");
            sb.append(z2);
            sb.append(" enableSaveToFile:");
            sb.append(true);
            sb.append(" textCount:");
            sb.append(i2);
            sb.append(" enableSentenceSeg:");
            sb.append(false);
            sb.append(' ');
            ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SAMICoreTtsProcessParameter sAMICoreTtsProcessParameter = new SAMICoreTtsProcessParameter();
            sAMICoreTtsProcessParameter.speaker = str;
            sAMICoreTtsProcessParameter.text = str2;
            sAMICoreTtsProcessParameter.enableConcurrency = false;
            sAMICoreTtsProcessParameter.sampleRate = i;
            sAMICoreTtsProcessParameter.enablePlaying = z2;
            sAMICoreTtsProcessParameter.enableSaveAudioToFile = true;
            sAMICoreTtsProcessParameter.timestamp = jCurrentTimeMillis;
            sAMICoreTtsProcessParameter.enableSentenceSeg = false;
            SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
            sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_WebSocket_Tts;
            sAMICoreBlock.audioData = new SAMICoreTtsProcessParameter[]{sAMICoreTtsProcessParameter};
            sAMICoreBlock.numberAudioData = i2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" process samiCore is not null:");
            if (c2308271FGs.LIZ != null) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            sb2.append("  samicore handle:");
            SAMICore sAMICore3 = c2308271FGs.LIZ;
            Integer numValueOf = null;
            if (sAMICore3 != null) {
                lValueOf = Long.valueOf(sAMICore3.getHandle());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb2));
            if (c2308271FGs.LIZ == null || ((sAMICore = c2308271FGs.LIZ) != null && sAMICore.getHandle() == 0)) {
                InterfaceC2308291FGu interfaceC2308291FGu = c2308271FGs.LIZJ;
                if (interfaceC2308291FGu != null) {
                    interfaceC2308291FGu.LJLL(-2, "", "");
                }
            } else {
                SAMICore sAMICore4 = c2308271FGs.LIZ;
                if (sAMICore4 != null) {
                    numValueOf = Integer.valueOf(sAMICore4.SAMICoreProcess(sAMICoreBlock, null));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("process ret:");
                sb3.append(numValueOf);
                ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb3));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
