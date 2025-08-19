package com.ss.android.ugc.aweme.social.utils;

import X.C0GB5;
import X.C0GB6;
import X.C0JZ8;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.social.experiment.PrivateTabRequestDelaySettings;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.utils.CombineMixListTask$run$2", f = "PrivateRequestManager.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CombineMixListTask$run$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GB6 $process;
    public int label;
    public final /* synthetic */ C0GB5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineMixListTask$run$2(C0GB5 c0gb5, C0GB6 c0gb6, Continuation<? super CombineMixListTask$run$2> continuation) {
        super(2, continuation);
        this.this$0 = c0gb5;
        this.$process = c0gb6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CombineMixListTask$run$2(this.this$0, this.$process, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = PrivateTabRequestDelaySettings.LIZ;
            long jLongValue = ((Number) PrivateTabRequestDelaySettings.LIZ.getValue()).longValue();
            Lazy lazy2 = PrivateAwemeCountManager.LIZ;
            long j = PrivateAwemeCountManager.LJI;
            long j2 = j + jLongValue;
            if (j > 0 && jLongValue > 0 && jCurrentTimeMillis < j2) {
                this.label = 1;
                if (DelayKt.delay(j2 - jCurrentTimeMillis, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!C0JZ8.LIZ().isMemoriesEntranceOpen()) {
                i2 = 0;
            }
            jSONObject.put("past_memory_switch", i2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            this.this$0.LIZ.LIZIZ.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.ut.CombineMixListTask$run$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "PrivateRequestManager_json");
        }
        C0GB5 c0gb5 = this.this$0;
        PandaNetworkKt.LIZ(c0gb5.LIZ, PandaNetApi.PrivateCombineProfile, new ALambdaS482S0200000_9(this.$process, c0gb5, 132));
        return Unit.INSTANCE;
    }
}
