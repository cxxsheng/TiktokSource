package com.ss.android.ugc.gamora.editor.sticker.read.streamtts;

import X.C2308251FGq;
import X.C2308271FGs;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.structures.SAMICoreTtsContextCreateParameter;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSStreamManager$next$1$1", f = "TTSStreamManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class TTSStreamManager$next$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2308251FGq $it;
    public int label;
    public final /* synthetic */ TTSStreamManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTSStreamManager$next$1$1(TTSStreamManager tTSStreamManager, C2308251FGq c2308251FGq, Continuation<? super TTSStreamManager$next$1$1> continuation) {
        super(2, continuation);
        this.this$0 = tTSStreamManager;
        this.$it = c2308251FGq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TTSStreamManager$next$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2308271FGs c2308271FGs = this.this$0.LIZ;
            C2308251FGq taskInfo = this.$it;
            c2308271FGs.getClass();
            Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
            ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHandle-->type:");
            sb.append(taskInfo.LIZ);
            sb.append(' ');
            sb.append(taskInfo);
            ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
            int i = taskInfo.LIZ;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            c2308271FGs.LIZ();
                        }
                    } else {
                        c2308271FGs.LIZIZ();
                    }
                } else {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TTSStreamSDKImpl$onHandle$1(c2308271FGs, taskInfo, null), 2, null);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initAudioSDK hasInit:");
                sb2.append(c2308271FGs.LIZIZ.get());
                ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb2));
                if (!c2308271FGs.LIZIZ.compareAndSet(false, true)) {
                    ToolsLogUtil.d(streamTTS, "has init pre");
                } else {
                    if (c2308271FGs.LIZ != null) {
                        ToolsLogUtil.e(streamTTS, "createSamiHandler but samiCore not destroy!");
                        c2308271FGs.LIZ();
                        c2308271FGs.LIZ = null;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    SAMICoreTtsContextCreateParameter sAMICoreTtsContextCreateParameter = new SAMICoreTtsContextCreateParameter();
                    sAMICoreTtsContextCreateParameter.url = "wss://sami.bytedance.com/internal/api/v1/ws";
                    sAMICoreTtsContextCreateParameter.appKey = "BrxvYbTLMH";
                    sAMICoreTtsContextCreateParameter.tokenType = taskInfo.LIZLLL;
                    sAMICoreTtsContextCreateParameter.token = taskInfo.LIZIZ;
                    sAMICoreTtsContextCreateParameter.sampleRate = 24000;
                    sAMICoreTtsContextCreateParameter.format = "pcm";
                    sAMICoreTtsContextCreateParameter.enableNetTransportCompress = true;
                    sAMICoreTtsContextCreateParameter.bitRate = 64000;
                    sAMICoreTtsContextCreateParameter.saveFileDir = taskInfo.LIZJ;
                    sAMICoreTtsContextCreateParameter.enableTimestamp = false;
                    SAMICore sAMICore = new SAMICore();
                    sAMICore.setListener(c2308271FGs);
                    int iSAMICoreCreateHandleByIdentify = sAMICore.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_Streaming_Playing_TTS_Online, sAMICoreTtsContextCreateParameter);
                    if (iSAMICoreCreateHandleByIdentify != 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("createSamiHandler err ret = ");
                        sb3.append(iSAMICoreCreateHandleByIdentify);
                        ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb3));
                    }
                    c2308271FGs.LIZ = sAMICore;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("createSamiHandler end use ");
                    sb4.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    sb4.append("ms");
                    ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("initSami end, ret = ");
                    sb5.append(iSAMICoreCreateHandleByIdentify);
                    ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb5));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
