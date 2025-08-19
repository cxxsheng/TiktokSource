package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import androidx.core.view.MotionEventCompat;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$16", f = "CKTemplatePOIInfoHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplatePOIInfoHandler$searchList$2$16 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplatePOIInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplatePOIInfoHandler$searchList$2$16(CKTemplatePOIInfoHandler cKTemplatePOIInfoHandler, Continuation<? super CKTemplatePOIInfoHandler$searchList$2$16> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplatePOIInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplatePOIInfoHandler$searchList$2$16 cKTemplatePOIInfoHandler$searchList$2$16 = new CKTemplatePOIInfoHandler$searchList$2$16(this.this$0, continuation);
        cKTemplatePOIInfoHandler$searchList$2$16.L$0 = obj;
        return cKTemplatePOIInfoHandler$searchList$2$16;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Object obj3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            NPCustomSlotInfo nPCustomSlotInfo = (NPCustomSlotInfo) this.L$0;
            CKTemplatePOIInfoHandler cKTemplatePOIInfoHandler = this.this$0;
            Deferred<Pair<double[], Boolean>> deferredLIZJ = cKTemplatePOIInfoHandler.LIZ.LIZJ(nPCustomSlotInfo);
            this.L$0 = cKTemplatePOIInfoHandler;
            this.label = 1;
            obj = deferredLIZJ.await(this);
            obj2 = cKTemplatePOIInfoHandler;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        double d = ((double[]) ((Pair) obj).getFirst())[1];
        obj2.getClass();
        return CKTemplatePOIInfoHandler.LJI(false, d, true);
    }
}
