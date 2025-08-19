package com.ss.android.ugc.aweme.detail.pocket;

import android.content.Context;
import com.ss.android.ugc.aweme.experiment.PlayletSegmentTabConfig;
import com.ss.android.ugc.aweme.experiment.PlayletSegmentTabConfigExp;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog$initPager$tabs$1", f = "PocketVideoListDialog.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PocketVideoListDialog$initPager$tabs$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<PlayletSegmentTabConfig>>, Object> {
    public int label;
    public final /* synthetic */ PocketVideoListDialog<K, VM> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PocketVideoListDialog$initPager$tabs$1(PocketVideoListDialog<K, VM> pocketVideoListDialog, Continuation<? super PocketVideoListDialog$initPager$tabs$1> continuation) {
        super(2, continuation);
        this.this$0 = pocketVideoListDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PocketVideoListDialog$initPager$tabs$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<PlayletSegmentTabConfig>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Context context = this.this$0.getContext();
            this.label = 1;
            obj = PlayletSegmentTabConfigExp.LIZ(context, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object[] objArr = (Object[]) obj;
        if (objArr != null) {
            return ArraysKt___ArraysKt.toMutableList(objArr);
        }
        return null;
    }
}
