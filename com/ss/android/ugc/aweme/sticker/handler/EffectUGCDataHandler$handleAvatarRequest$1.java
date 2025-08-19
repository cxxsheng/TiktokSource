package com.ss.android.ugc.aweme.sticker.handler;

import X.C1G59;
import X.C532940KoT;
import X.C970540bFp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.InheritEffectUGCConfig;
import com.ss.android.vesdk.VEUtils;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.handler.EffectUGCDataHandler$handleAvatarRequest$1", f = "EffectUGCDataHandler.kt", i = {0}, l = {176}, m = "invokeSuspend", n = {"uid"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class EffectUGCDataHandler$handleAvatarRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JSONObject $requestJson;
    public final /* synthetic */ int $taskID;
    public Object L$0;
    public int label;
    public final /* synthetic */ EffectUGCDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectUGCDataHandler$handleAvatarRequest$1(JSONObject jSONObject, EffectUGCDataHandler effectUGCDataHandler, int i, Continuation<? super EffectUGCDataHandler$handleAvatarRequest$1> continuation) {
        super(2, continuation);
        this.$requestJson = jSONObject;
        this.this$0 = effectUGCDataHandler;
        this.$taskID = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectUGCDataHandler$handleAvatarRequest$1(this.$requestJson, this.this$0, this.$taskID, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strOptString;
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = "";
        if (i != 0) {
            if (i == 1) {
                strOptString = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            JSONObject jSONObjectOptJSONObject = this.$requestJson.optJSONObject("body");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            strOptString = jSONObjectOptJSONObject.optString("uid", "");
            long jLIZ = ((C532940KoT) InheritEffectUGCConfig.LIZIZ.getValue()).LIZ();
            EffectUGCDataHandler$handleAvatarRequest$1$resultPath$1 effectUGCDataHandler$handleAvatarRequest$1$resultPath$1 = new EffectUGCDataHandler$handleAvatarRequest$1$resultPath$1(this.this$0, strOptString, null);
            this.L$0 = strOptString;
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(jLIZ, effectUGCDataHandler$handleAvatarRequest$1$resultPath$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = (String) obj;
        EffectUGCDataHandler effectUGCDataHandler = this.this$0;
        if (str2 != null) {
            str = str2;
        }
        Intrinsics.checkNotNull(strOptString);
        int i2 = this.$taskID;
        effectUGCDataHandler.getClass();
        try {
            VEUtils.setGlobalAllowedPaths(new String[]{str});
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("interface", "UidForAvatar");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("uid", strOptString);
            linkedHashMap2.put("avatar_path", str);
            linkedHashMap.put("body", linkedHashMap2);
            String json = GsonUtils.LIZIZ.getINSTANCE().toJson(linkedHashMap);
            Intrinsics.checkNotNull(json);
            effectUGCDataHandler.c.l0().getEffectController().LIZJ(41, 0L, i2, json);
            C970540bFp c970540bFp = C970540bFp.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendAvatarPathToEffect: arg1 = ");
            sb.append(0L);
            sb.append(", taskID=");
            sb.append(i2);
            sb.append(", json = ");
            sb.append(json);
            C1G59.LJIILJJIL(c970540bFp, "EffectUGCDataHandler", StringBuilderCache.release(sb));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ha.eff18", "senavpattef", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C970540bFp c970540bFp2 = C970540bFp.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendAvatarPathToEffect: path=");
            sb2.append(str);
            sb2.append(", uid=");
            sb2.append(strOptString);
            sb2.append(", exception: ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            C1G59.LJII(c970540bFp2, "EffectUGCDataHandler", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
