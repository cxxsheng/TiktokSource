package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import androidx.core.view.MotionEventCompat;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$15", f = "CKTemplatePOIInfoHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplatePOIInfoHandler$searchList$2$15 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplatePOIInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplatePOIInfoHandler$searchList$2$15(CKTemplatePOIInfoHandler cKTemplatePOIInfoHandler, Continuation<? super CKTemplatePOIInfoHandler$searchList$2$15> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplatePOIInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplatePOIInfoHandler$searchList$2$15 cKTemplatePOIInfoHandler$searchList$2$15 = new CKTemplatePOIInfoHandler$searchList$2$15(this.this$0, continuation);
        cKTemplatePOIInfoHandler$searchList$2$15.L$0 = obj;
        return cKTemplatePOIInfoHandler$searchList$2$15;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Deferred<Pair<double[], Boolean>> deferredLIZJ = this.this$0.LIZ.LIZJ((NPCustomSlotInfo) this.L$0);
            this.label = 1;
            obj = deferredLIZJ.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        double[] dArr = (double[]) ((Pair) obj).getFirst();
        double d = dArr[0];
        double d2 = dArr[1];
        StringBuilder sb = StringBuilderCache.get();
        this.this$0.getClass();
        sb.append(CKTemplatePOIInfoHandler.LJI(true, d, true));
        sb.append((char) 65292);
        this.this$0.getClass();
        sb.append(CKTemplatePOIInfoHandler.LJI(false, d2, true));
        return StringBuilderCache.release(sb);
    }
}
