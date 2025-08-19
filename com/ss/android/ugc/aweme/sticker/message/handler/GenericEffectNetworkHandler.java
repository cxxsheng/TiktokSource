package com.ss.android.ugc.aweme.sticker.message.handler;

import X.AbstractC533250Koy;
import X.C1G59;
import X.C418520GMl;
import X.C533270Kp0;
import X.C533450KpI;
import X.InterfaceC533260Koz;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class GenericEffectNetworkHandler extends AbstractC533250Koy {
    public final Function0<Effect> LIZIZ;
    public final Lazy LIZJ;
    public final String LIZLLL;

    @Override // X.InterfaceC714720Rtz
    public final String LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC714720Rtz
    public final boolean LIZJ(C533270Kp0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Intrinsics.areEqual(AbstractC533250Koy.LIZLLL(message), "requestServerMessage");
    }

    @Override // X.InterfaceC714720Rtz
    public final void LIZIZ(C533270Kp0 message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        final JSONObject jSONObjectLJ = AbstractC533250Koy.LJ(message);
        final String strOptString = jSONObjectLJ.optString("request_url");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEffectMessage::requestUrl=");
        sb.append(strOptString);
        C1G59.LIZLLL(c418520GMl, "GenericEffectNetworkHandler", StringBuilderCache.release(sb));
        int iCheckUrlValid = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().effectService().checkUrlValid(strOptString);
        if (iCheckUrlValid == 1) {
            final int i = message.LIZJ;
            final boolean z = message.LJ;
            Task.callInBackground(new Callable() { // from class: X.0KzR
                /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x008a A[Catch: Exception -> 0x00c3, TryCatch #4 {Exception -> 0x00c3, blocks: (B:15:0x0056, B:16:0x005a, B:19:0x0067, B:21:0x008a), top: B:46:0x0056 }] */
                /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
                /* JADX WARN: Type inference failed for: r3v3, types: [T, kotlin.Unit] */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 253
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC539740KzR.call():java.lang.Object");
                }
            });
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("interface", "onMessage");
            jSONObject.put("request_url", strOptString);
            jSONObject.put("status", 4);
            C1G59.LIZLLL(c418520GMl, "GenericEffectNetworkHandler", "handleEffectMessage::check url is invalid");
            long j = message.LIZJ;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            AbstractC533250Koy.LJFF(this, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, message.LJ, 1);
        }
        C533450KpI.LIZ(this.LIZIZ.invoke(), strOptString, "2", iCheckUrlValid);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GenericEffectNetworkHandler(InterfaceC533260Koz genericEffectMessageSender, Function0<? extends Effect> currentEffect) {
        super(genericEffectMessageSender);
        Intrinsics.checkNotNullParameter(genericEffectMessageSender, "genericEffectMessageSender");
        Intrinsics.checkNotNullParameter(currentEffect, "currentEffect");
        this.LIZIZ = currentEffect;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(466));
        this.LIZLLL = "request_relay";
    }
}
