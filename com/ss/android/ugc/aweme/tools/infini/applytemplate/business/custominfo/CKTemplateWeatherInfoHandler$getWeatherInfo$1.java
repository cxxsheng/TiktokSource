package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C1GAI;
import X.C534620KrB;
import X.C534630KrC;
import X.C534660KrF;
import androidx.core.view.MotionEventCompat;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler$getWeatherInfo$1", f = "CKTemplateWeatherInfoHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6, MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateWeatherInfoHandler$getWeatherInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C534660KrF>, Object> {
    public final /* synthetic */ NPCustomSlotInfo $customSlotInfo;
    public int label;
    public final /* synthetic */ CKTemplateWeatherInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateWeatherInfoHandler$getWeatherInfo$1(CKTemplateWeatherInfoHandler cKTemplateWeatherInfoHandler, NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super CKTemplateWeatherInfoHandler$getWeatherInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateWeatherInfoHandler;
        this.$customSlotInfo = nPCustomSlotInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKTemplateWeatherInfoHandler$getWeatherInfo$1(this.this$0, this.$customSlotInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C534660KrF> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZ;
        C534630KrC c534630KrC;
        C534630KrC c534630KrC2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return ((CKTemplateWeatherInfoHandler.WeatherNetworkApi.WeatherResponse) obj).b.getValue();
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Deferred<C534620KrB> deferredLIZIZ = this.this$0.LIZ.LIZIZ(this.$customSlotInfo);
            this.label = 1;
            obj = deferredLIZIZ.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C534620KrB c534620KrB = (C534620KrB) obj;
        if (c534620KrB != null && (((c534630KrC = c534620KrB.LIZLLL) != null && (strLIZ = c534630KrC.LIZLLL) != null && strLIZ.length() > 0) || ((c534630KrC2 = c534620KrB.LIZJ) != null && (strLIZ = c534630KrC2.LIZLLL) != null && strLIZ.length() > 0))) {
            if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "81", false, 2, null)) {
                strLIZ = "810000";
            }
        } else {
            strLIZ = C1GAI.LIZ(6);
            if (strLIZ.length() <= 0) {
                return null;
            }
        }
        CKTemplateWeatherInfoHandler.WeatherNetworkApi.LIZ.getClass();
        CKTemplateWeatherInfoHandler.WeatherNetworkApi value = CKTemplateWeatherInfoHandler.WeatherNetworkApi.Companion.LIZIZ.getValue();
        CKTemplateWeatherInfoHandler.WeatherNetworkApi.WeatherRequest weatherRequest = new CKTemplateWeatherInfoHandler.WeatherNetworkApi.WeatherRequest(strLIZ, null, "now", null);
        this.label = 2;
        obj = value.getWeatherInfo(weatherRequest, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return ((CKTemplateWeatherInfoHandler.WeatherNetworkApi.WeatherResponse) obj).b.getValue();
    }
}
