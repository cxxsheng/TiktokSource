package com.ss.android.ugc.aweme.tools.draft.security.database;

import X.C2268221DjV;
import X.C765500Tth;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBWCDB2OpenHelper$Companion$deleteOldDB$1", f = "XBizDBOpenHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class XBizDBWCDB2OpenHelper$Companion$deleteOldDB$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public XBizDBWCDB2OpenHelper$Companion$deleteOldDB$1(Continuation<? super XBizDBWCDB2OpenHelper$Companion$deleteOldDB$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XBizDBWCDB2OpenHelper$Companion$deleteOldDB$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strValueOf;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
            int iLIZ = XbizExprVersion.LIZ();
            for (int i = 0; i < iLIZ; i++) {
                if (i == 0) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(i);
                }
                Context contextLIZIZ = C765500Tth.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xb_");
                sb.append(currentUserID);
                sb.append(strValueOf);
                contextLIZIZ.deleteDatabase(StringBuilderCache.release(sb));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
