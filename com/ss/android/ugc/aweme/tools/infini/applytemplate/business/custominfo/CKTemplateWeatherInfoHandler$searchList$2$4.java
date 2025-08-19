package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534690KrI;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import java.util.Calendar;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler$searchList$2$4", f = "CKTemplateWeatherInfoHandler.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class CKTemplateWeatherInfoHandler$searchList$2$4 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplateWeatherInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateWeatherInfoHandler$searchList$2$4(CKTemplateWeatherInfoHandler cKTemplateWeatherInfoHandler, Continuation<? super CKTemplateWeatherInfoHandler$searchList$2$4> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateWeatherInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplateWeatherInfoHandler$searchList$2$4 cKTemplateWeatherInfoHandler$searchList$2$4 = new CKTemplateWeatherInfoHandler$searchList$2$4(this.this$0, continuation);
        cKTemplateWeatherInfoHandler$searchList$2$4.L$0 = obj;
        return cKTemplateWeatherInfoHandler$searchList$2$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NPCustomSlotInfo nPCustomSlotInfo;
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                nPCustomSlotInfo = (NPCustomSlotInfo) this.L$0;
                ResultKt.throwOnFailure(objAwait);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwait);
            nPCustomSlotInfo = (NPCustomSlotInfo) this.L$0;
            Deferred<Pair<double[], Boolean>> deferredLIZJ = this.this$0.LIZ.LIZJ(nPCustomSlotInfo);
            this.L$0 = nPCustomSlotInfo;
            this.label = 1;
            objAwait = deferredLIZJ.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        double[] dArr = (double[]) ((Pair) objAwait).getFirst();
        double d = dArr[0];
        double d2 = dArr[1];
        Calendar calendarLIZ = this.this$0.LIZ.LIZ(nPCustomSlotInfo);
        int i2 = calendarLIZ.get(1);
        int i3 = calendarLIZ.get(2) + 1;
        int i4 = calendarLIZ.get(5);
        return C534690KrI.LJ(C534690KrI.LJIIIIZZ(180.0d - ((C534690KrI.LJI(180.0d, C534690KrI.LJFF(C534690KrI.LJIIJJI(180.0d, C534690KrI.LIZ(i2, i3, i4))), C534690KrI.LIZLLL(C534690KrI.LJII(C534690KrI.LJIIJJI(180.0d, C534690KrI.LIZ(i2, i3, i4))), C534690KrI.LJFF(C534690KrI.LJIIJJI(180.0d, C534690KrI.LIZ(i2, i3, i4))))) + d2) + C534690KrI.LIZIZ(d, C534690KrI.LJIIJ(C534690KrI.LIZJ(C534690KrI.LJIIJJI(180.0d, C534690KrI.LIZ(i2, i3, i4))), C534690KrI.LIZLLL(C534690KrI.LJII(C534690KrI.LJIIJJI(180.0d, C534690KrI.LIZ(i2, i3, i4))), C534690KrI.LJFF(C534690KrI.LJIIJJI(180.0d, C534690KrI.LIZ(i2, i3, i4))))))), 180.0d, d2, d, i2, i3, i4));
    }
}
