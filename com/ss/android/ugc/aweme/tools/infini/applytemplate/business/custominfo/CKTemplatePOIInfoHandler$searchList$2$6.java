package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534620KrB;
import X.C534630KrC;
import androidx.core.view.MotionEventCompat;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$6", f = "CKTemplatePOIInfoHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GAS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplatePOIInfoHandler$searchList$2$6 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplatePOIInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplatePOIInfoHandler$searchList$2$6(CKTemplatePOIInfoHandler cKTemplatePOIInfoHandler, Continuation<? super CKTemplatePOIInfoHandler$searchList$2$6> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplatePOIInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplatePOIInfoHandler$searchList$2$6 cKTemplatePOIInfoHandler$searchList$2$6 = new CKTemplatePOIInfoHandler$searchList$2$6(this.this$0, continuation);
        cKTemplatePOIInfoHandler$searchList$2$6.L$0 = obj;
        return cKTemplatePOIInfoHandler$searchList$2$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C534630KrC c534630KrC;
        String str;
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
            Deferred<C534620KrB> deferredLIZIZ = this.this$0.LIZ.LIZIZ((NPCustomSlotInfo) this.L$0);
            this.label = 1;
            obj = deferredLIZIZ.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C534620KrB c534620KrB = (C534620KrB) obj;
        if (c534620KrB != null && (c534630KrC = c534620KrB.LIZJ) != null && (str = c534630KrC.LIZJ) != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        return "";
    }
}
