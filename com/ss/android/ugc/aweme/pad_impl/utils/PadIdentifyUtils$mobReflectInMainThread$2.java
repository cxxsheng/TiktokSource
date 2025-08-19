package com.ss.android.ugc.aweme.pad_impl.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils$mobReflectInMainThread$2", f = "PadIdentifyUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadIdentifyUtils$mobReflectInMainThread$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isPad;
    public final /* synthetic */ long $reflectTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadIdentifyUtils$mobReflectInMainThread$2(boolean z, long j, Continuation<? super PadIdentifyUtils$mobReflectInMainThread$2> continuation) {
        super(2, continuation);
        this.$isPad = z;
        this.$reflectTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadIdentifyUtils$mobReflectInMainThread$2(this.$isPad, this.$reflectTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                JSONObject jSONObject = new JSONObject();
                boolean z2 = this.$isPad;
                long j = this.$reflectTime;
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
                jSONObject.put("is_pad", z);
                jSONObject.put("reflect_time", j);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("reflect_is_pad_main_thread", jSONObject, "com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils", "com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils$mobReflectInMainThread$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ut.PadIdentifyUtils$mobReflectInMainThread$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
