package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534700KrJ;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import java.util.Calendar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$l$1", f = "CKTemplateTimeInfoHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateTimeInfoHandler$searchList$2$l$1 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CKTemplateTimeInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateTimeInfoHandler$searchList$2$l$1(CKTemplateTimeInfoHandler cKTemplateTimeInfoHandler, Continuation<? super CKTemplateTimeInfoHandler$searchList$2$l$1> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateTimeInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CKTemplateTimeInfoHandler$searchList$2$l$1 cKTemplateTimeInfoHandler$searchList$2$l$1 = new CKTemplateTimeInfoHandler$searchList$2$l$1(this.this$0, continuation);
        cKTemplateTimeInfoHandler$searchList$2$l$1.L$0 = obj;
        return cKTemplateTimeInfoHandler$searchList$2$l$1;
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
            CKTemplateTimeInfoHandler cKTemplateTimeInfoHandler = this.this$0;
            StringBuilder sb = new StringBuilder();
            Calendar calendarLIZ = cKTemplateTimeInfoHandler.LIZ.LIZ(nPCustomSlotInfo);
            long[] jArr = C534700KrJ.LIZ;
            long[] jArrLIZ = C534700KrJ.LIZ(calendarLIZ.get(1), calendarLIZ.get(2) + 1, calendarLIZ.get(5));
            sb.append(C534700KrJ.LIZJ((int) jArrLIZ[0]));
            if (jArrLIZ[6] == 1) {
                sb.append((char) 38384);
            }
            sb.append(C534700KrJ.LIZIZ[(int) jArrLIZ[1]]);
            sb.append((char) 26376);
            sb.append(C534700KrJ.LIZIZ((int) jArrLIZ[2]));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
