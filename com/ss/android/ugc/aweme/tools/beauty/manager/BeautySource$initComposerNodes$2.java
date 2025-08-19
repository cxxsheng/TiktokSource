package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C1393510mG2;
import X.C1393880mGd;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$initComposerNodes$2", f = "BeautySource.kt", i = {}, l = {263}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class BeautySource$initComposerNodes$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<BeautyCategory> $result;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautySource$initComposerNodes$2(BeautySource beautySource, ArrayList<BeautyCategory> arrayList, Continuation<? super BeautySource$initComposerNodes$2> continuation) {
        super(2, continuation);
        this.this$0 = beautySource;
        this.$result = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BeautySource$initComposerNodes$2 beautySource$initComposerNodes$2 = new BeautySource$initComposerNodes$2(this.this$0, this.$result, continuation);
        beautySource$initComposerNodes$2.L$0 = obj;
        return beautySource$initComposerNodes$2;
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
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BeautySource$initComposerNodes$2$list$1(this.this$0, this.$result, null), 2, null);
            this.label = 1;
            obj = deferredAsync$default.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BeautySource beautySource = this.this$0;
        C1393510mG2.LIZ(beautySource, new C1393880mGd((LikeSetArrayList) obj));
        beautySource.LJIILJJIL();
        return Unit.INSTANCE;
    }
}
