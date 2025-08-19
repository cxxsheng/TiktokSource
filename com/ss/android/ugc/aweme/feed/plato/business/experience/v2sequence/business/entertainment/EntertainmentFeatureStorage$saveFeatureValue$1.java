package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.entertainment;

import X.C0G90;
import X.C414990G8w;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.entertainment.EntertainmentFeatureStorage$saveFeatureValue$1", f = "EntertainmentFeatureStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EntertainmentFeatureStorage$saveFeatureValue$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0G90 $config;
    public final /* synthetic */ String $featureKey;
    public final /* synthetic */ Object $featureValue;
    public final /* synthetic */ String $prefix;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntertainmentFeatureStorage$saveFeatureValue$1(C0G90 c0g90, Object obj, String str, String str2, Continuation<? super EntertainmentFeatureStorage$saveFeatureValue$1> continuation) {
        super(2, continuation);
        this.$config = c0g90;
        this.$featureValue = obj;
        this.$prefix = str;
        this.$featureKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EntertainmentFeatureStorage$saveFeatureValue$1(this.$config, this.$featureValue, this.$prefix, this.$featureKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            JSONObject jSONObject = new JSONObject();
            String strLIZ = this.$config.LIZ(this.$featureValue);
            if (strLIZ.length() > 0) {
                String str = this.$prefix;
                String str2 = this.$featureKey;
                jSONObject.put("feature_value", strLIZ);
                jSONObject.put("feature_update_at", System.currentTimeMillis());
                Keva keva = C414990G8w.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                sb.append(str2);
                keva.storeString(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
