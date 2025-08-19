package com.ss.android.ugc.aweme.openplatform.webjsb.xbridge;

import X.C528110Kgg;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.DyOpenId2UidMethod$handle$1", f = "DyOpenId2UidMethod.kt", i = {}, l = {MotionEventCompat.AXIS_GAS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DyOpenId2UidMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<Object> $callback;
    public final /* synthetic */ String $clientKey;
    public final /* synthetic */ List<String> $openIds;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DyOpenId2UidMethod$handle$1(String str, List<String> list, CompletionBlock<Object> completionBlock, Continuation<? super DyOpenId2UidMethod$handle$1> continuation) {
        super(2, continuation);
        this.$clientKey = str;
        this.$openIds = list;
        this.$callback = completionBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DyOpenId2UidMethod$handle$1(this.$clientKey, this.$openIds, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Lazy<OpenIdToUidManager> lazy = OpenIdToUidManager.LIZ;
            OpenIdToUidManager openIdToUidManagerLIZ = C528110Kgg.LIZ();
            String str = this.$clientKey;
            List<String> list = this.$openIds;
            this.label = 1;
            obj = openIdToUidManagerLIZ.LIZIZ(str, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final HashMap map = (HashMap) obj;
        CompletionBlock.DefaultImpls.onSuccess$default(this.$callback, new XBaseResultModel() { // from class: X.0IQI
            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
            public final Map<String, Object> convert() {
                String str2;
                HashMap map2 = new HashMap();
                HashMap<String, C528120Kgh> map3 = map;
                if (map3 != null) {
                    for (Map.Entry<String, C528120Kgh> entry : map3.entrySet()) {
                        if (entry.getValue().LIZ == 0 && (str2 = entry.getValue().LIZIZ) != null && str2.length() > 0) {
                            String key = entry.getKey();
                            String str3 = entry.getValue().LIZIZ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            map2.put(key, str3);
                        }
                    }
                }
                return map2;
            }

            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
            public final JSONObject toJSON() throws JSONException {
                String str2;
                JSONObject jSONObject = new JSONObject();
                HashMap<String, C528120Kgh> map2 = map;
                if (map2 != null) {
                    for (Map.Entry<String, C528120Kgh> entry : map2.entrySet()) {
                        if (entry.getValue().LIZ == 0 && (str2 = entry.getValue().LIZIZ) != null && str2.length() > 0) {
                            String key = entry.getKey();
                            String str3 = entry.getValue().LIZIZ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            jSONObject.put(key, str3);
                        }
                    }
                }
                return jSONObject;
            }
        }, null, 2, null);
        return Unit.INSTANCE;
    }
}
