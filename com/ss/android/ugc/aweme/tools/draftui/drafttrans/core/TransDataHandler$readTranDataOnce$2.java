package com.ss.android.ugc.aweme.tools.draftui.drafttrans.core;

import X.C1382560lyN;
import X.C1382590lyQ;
import X.C1383070lzC;
import X.C765970TuS;
import X.InterfaceC1382700lyb;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.xiaomi.clientreport.data.Config;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransDataHandler$readTranDataOnce$2", f = "TransDataHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class TransDataHandler$readTranDataOnce$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1382560lyN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransDataHandler$readTranDataOnce$2(C1382560lyN c1382560lyN, Continuation<? super TransDataHandler$readTranDataOnce$2> continuation) {
        super(2, continuation);
        this.this$0 = c1382560lyN;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransDataHandler$readTranDataOnce$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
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
            int iLIZIZ = C1383070lzC.LIZIZ(this.this$0.LIZIZ);
            if (iLIZIZ <= Config.DEFAULT_MAX_FILE_LENGTH) {
                byte[] bArr = new byte[iLIZIZ];
                C1383070lzC.LIZ(this.this$0.LIZIZ, bArr, 0, iLIZIZ);
                this.this$0.getClass();
                Object objFromJson = GsonProtectorUtils.fromJson(C765970TuS.LIZIZ(), new String(bArr, Charsets.UTF_8), (Class<Object>) C1382590lyQ.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                C1382590lyQ c1382590lyQ = (C1382590lyQ) objFromJson;
                InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive data , Header : ");
                sb.append(c1382590lyQ);
                interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
                C1382560lyN c1382560lyN = this.this$0;
                this.label = 1;
                if (c1382560lyN.LIZ(c1382590lyQ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                throw new IllegalStateException("readTranDataOnce read header size > 1m or read error");
            }
        }
        return Unit.INSTANCE;
    }
}
