package com.ss.android.ugc.aweme.playlet.pocket;

import com.ss.android.ugc.aweme.playlet.model.RelatedItemTagInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog$initView$1$1", f = "SeriesPocketDialog.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class SeriesPocketDialog$initView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<RelatedItemTagInfo> $it;
    public final /* synthetic */ boolean $needHideMoreSeries;
    public int label;
    public final /* synthetic */ SeriesPocketDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesPocketDialog$initView$1$1(SeriesPocketDialog seriesPocketDialog, List<RelatedItemTagInfo> list, boolean z, Continuation<? super SeriesPocketDialog$initView$1$1> continuation) {
        super(2, continuation);
        this.this$0 = seriesPocketDialog;
        this.$it = list;
        this.$needHideMoreSeries = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesPocketDialog$initView$1$1(this.this$0, this.$it, this.$needHideMoreSeries, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            SeriesPocketDialog seriesPocketDialog = this.this$0;
            List<RelatedItemTagInfo> list = this.$it;
            boolean z = this.$needHideMoreSeries;
            this.label = 1;
            if (seriesPocketDialog.initPager(list, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.pagerLanding();
        return Unit.INSTANCE;
    }
}
