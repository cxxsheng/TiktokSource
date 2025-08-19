package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C426890Gho;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransScanerKt$getFirstAwemeDraft$2", f = "DraftTransScaner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DraftTransScanerKt$getFirstAwemeDraft$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AwemeDraft>, Object> {
    public int label;

    public DraftTransScanerKt$getFirstAwemeDraft$2(Continuation<? super DraftTransScanerKt$getFirstAwemeDraft$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransScanerKt$getFirstAwemeDraft$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AwemeDraft> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<AwemeDraft> arrayListLIZJ = C426890Gho.LIZJ(false);
            Intrinsics.checkNotNull(arrayListLIZJ);
            AwemeDraft next = null;
            if (!arrayListLIZJ.isEmpty()) {
                Iterator<AwemeDraft> it = arrayListLIZJ.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.LLIIIZ() == 0) {
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            return next;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
