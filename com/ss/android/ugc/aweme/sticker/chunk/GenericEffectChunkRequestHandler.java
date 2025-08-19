package com.ss.android.ugc.aweme.sticker.chunk;

import X.AbstractC533250Koy;
import X.C01ZR;
import X.C1DWT;
import X.C1G59;
import X.C533270Kp0;
import X.C699550RPi;
import Y.AConsumerS110S0100000_23;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.chunk.EffectNetxChunkApi;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S1210000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class GenericEffectChunkRequestHandler extends AbstractC533250Koy {
    public static final /* synthetic */ int LJI = 0;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public final String LJFF;

    @Override // X.InterfaceC714720Rtz
    public final String LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericEffectChunkRequestHandler(C699550RPi genericEffectMessageSender) {
        super(genericEffectMessageSender);
        Intrinsics.checkNotNullParameter(genericEffectMessageSender, "genericEffectMessageSender");
        this.LJ = true;
        this.LJFF = "chunk_request";
    }

    @Override // X.InterfaceC714720Rtz
    public final boolean LIZJ(C533270Kp0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Intrinsics.areEqual(AbstractC533250Koy.LIZLLL(message), "chunkRequest");
    }

    public final void LJI(boolean z) {
        String str;
        try {
            this.LIZIZ++;
            JSONObject jSONObject = new JSONObject();
            if (z) {
                str = "eof";
            } else {
                str = "failed";
            }
            JSONObject jSONObjectPut = new JSONObject().put("interface", "chunkRequest").put("data", jSONObject.put("state", str));
            long j = this.LIZIZ;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            AbstractC533250Koy.LJFF(this, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.chu.GenericEffectChunkRequestHandler", "sendStateEffectMsg", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC714720Rtz
    public final void LIZIZ(C533270Kp0 message) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObjectLJ = AbstractC533250Koy.LJ(message);
        this.LIZIZ = message.LIZJ;
        JSONObject jSONObjectOptJSONObject2 = jSONObjectLJ.optJSONObject("data");
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("body");
        } else {
            jSONObjectOptJSONObject = null;
        }
        this.LIZJ = System.currentTimeMillis();
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEffectMessage， body=");
        sb.append(jSONObjectOptJSONObject);
        C1G59.LIZLLL(c1dwt, "GenericEffectNetworkHandler", StringBuilderCache.release(sb));
        if (jSONObjectOptJSONObject != null) {
            EffectNetxChunkApi.Companion companion = EffectNetxChunkApi.LIZ;
            Map<String, Object> mapLJ = C01ZR.LJ(jSONObjectOptJSONObject);
            companion.getClass();
            if (EffectNetxChunkApi.Companion.LIZIZ.getValue().fetchAIStreamChatChunk("enable", true, mapLJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 465), 76), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 466), 76)) != null) {
                return;
            }
        }
        C1G59.LIZLLL(c1dwt, "GenericEffectNetworkHandler", "handleEffectMessage::onError=body empty");
        CreativeMonitorExperiment.LJII("aigc_effect_llm_chunk_request", new ALambdaS13S1210000_23(false, this, (Integer) 10003, "body empty", 3));
        LJI(false);
    }
}
