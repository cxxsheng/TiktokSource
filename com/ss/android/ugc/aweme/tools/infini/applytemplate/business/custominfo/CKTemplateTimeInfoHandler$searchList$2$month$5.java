package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$month$5", f = "CKTemplateTimeInfoHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateTimeInfoHandler$searchList$2$month$5 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplateTimeInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateTimeInfoHandler$searchList$2$month$5(CKTemplateTimeInfoHandler cKTemplateTimeInfoHandler, Continuation<? super CKTemplateTimeInfoHandler$searchList$2$month$5> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateTimeInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplateTimeInfoHandler$searchList$2$month$5 cKTemplateTimeInfoHandler$searchList$2$month$5 = new CKTemplateTimeInfoHandler$searchList$2$month$5(this.this$0, continuation);
        cKTemplateTimeInfoHandler$searchList$2$month$5.L$0 = obj;
        return cKTemplateTimeInfoHandler$searchList$2$month$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = String.format("%02d", Arrays.copyOf(new Object[]{Boxing.boxInt(this.this$0.LIZ.LIZ((NPCustomSlotInfo) this.L$0).get(2) + 1)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
