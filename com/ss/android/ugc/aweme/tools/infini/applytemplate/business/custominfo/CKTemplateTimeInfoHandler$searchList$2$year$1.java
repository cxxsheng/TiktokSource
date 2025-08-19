package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import com.bytedance.creationkit.jni.NPCustomSlotInfo;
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
import kotlin.text.StringsKt___StringsKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$year$1", f = "CKTemplateTimeInfoHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateTimeInfoHandler$searchList$2$year$1 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplateTimeInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateTimeInfoHandler$searchList$2$year$1(CKTemplateTimeInfoHandler cKTemplateTimeInfoHandler, Continuation<? super CKTemplateTimeInfoHandler$searchList$2$year$1> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateTimeInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplateTimeInfoHandler$searchList$2$year$1 cKTemplateTimeInfoHandler$searchList$2$year$1 = new CKTemplateTimeInfoHandler$searchList$2$year$1(this.this$0, continuation);
        cKTemplateTimeInfoHandler$searchList$2$year$1.L$0 = obj;
        return cKTemplateTimeInfoHandler$searchList$2$year$1;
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
            NPCustomSlotInfo nPCustomSlotInfo = (NPCustomSlotInfo) this.L$0;
            Character[] chArr = {Boxing.boxChar((char) 12295), Boxing.boxChar((char) 19968), Boxing.boxChar((char) 20108), Boxing.boxChar((char) 19977), Boxing.boxChar((char) 22235), Boxing.boxChar((char) 20116), Boxing.boxChar((char) 20845), Boxing.boxChar((char) 19971), Boxing.boxChar((char) 20843), Boxing.boxChar((char) 20061)};
            StringBuilder sb = new StringBuilder();
            for (int i = this.this$0.LIZ.LIZ(nPCustomSlotInfo).get(1); i > 0; i /= 10) {
                sb.append(chArr[i % 10].charValue());
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt___StringsKt.reversed((CharSequence) string).toString();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
