package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534650KrE;
import X.C534660KrF;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler$searchList$2$2", f = "CKTemplateWeatherInfoHandler.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateWeatherInfoHandler$searchList$2$2 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplateWeatherInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateWeatherInfoHandler$searchList$2$2(CKTemplateWeatherInfoHandler cKTemplateWeatherInfoHandler, Continuation<? super CKTemplateWeatherInfoHandler$searchList$2$2> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateWeatherInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplateWeatherInfoHandler$searchList$2$2 cKTemplateWeatherInfoHandler$searchList$2$2 = new CKTemplateWeatherInfoHandler$searchList$2$2(this.this$0, continuation);
        cKTemplateWeatherInfoHandler$searchList$2$2.L$0 = obj;
        return cKTemplateWeatherInfoHandler$searchList$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C534650KrE c534650KrELIZ;
        Integer numLIZ;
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
            Deferred<C534660KrF> deferredLJI = this.this$0.LJI((NPCustomSlotInfo) this.L$0);
            this.label = 1;
            obj = deferredLJI.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C534660KrF c534660KrF = (C534660KrF) obj;
        if (c534660KrF != null && (c534650KrELIZ = c534660KrF.LIZ()) != null && (numLIZ = c534650KrELIZ.LIZ()) != null) {
            int iIntValue = numLIZ.intValue();
            this.this$0.getClass();
            return String.valueOf(MathKt__MathJVMKt.roundToInt(((iIntValue * 9) / 5) + 32));
        }
        return "";
    }
}
