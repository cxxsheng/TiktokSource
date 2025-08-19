package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C1393510mG2;
import X.C1393880mGd;
import X.C690830QwY;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$initComposerNodes$2", f = "PrimaryPanelBeautySource.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class PrimaryPanelBeautySource$initComposerNodes$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<BeautyCategory> $result;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PrimaryPanelBeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryPanelBeautySource$initComposerNodes$2(PrimaryPanelBeautySource primaryPanelBeautySource, ArrayList<BeautyCategory> arrayList, Continuation<? super PrimaryPanelBeautySource$initComposerNodes$2> continuation) {
        super(2, continuation);
        this.this$0 = primaryPanelBeautySource;
        this.$result = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PrimaryPanelBeautySource$initComposerNodes$2 primaryPanelBeautySource$initComposerNodes$2 = new PrimaryPanelBeautySource$initComposerNodes$2(this.this$0, this.$result, continuation);
        primaryPanelBeautySource$initComposerNodes$2.L$0 = obj;
        return primaryPanelBeautySource$initComposerNodes$2;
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
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PrimaryPanelBeautySource$initComposerNodes$2$list$1(this.this$0, this.$result, null), 2, null);
            this.label = 1;
            obj = deferredAsync$default.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        PrimaryPanelBeautySource primaryPanelBeautySource = this.this$0;
        LikeSetArrayList likeSetArrayList = (LikeSetArrayList) obj;
        if (primaryPanelBeautySource.LJJ.isEmpty()) {
            primaryPanelBeautySource.LJJ.addAll(likeSetArrayList);
        }
        C1393510mG2.LIZ(primaryPanelBeautySource, new C1393880mGd(likeSetArrayList));
        C690830QwY.LIZ.getClass();
        if (C690830QwY.LIZ() || !primaryPanelBeautySource.LIZIZ.getBeautyMainSwitchConfig()) {
            primaryPanelBeautySource.LJIILJJIL();
            primaryPanelBeautySource.LJIILLIIL(true, false, false, null);
        }
        return Unit.INSTANCE;
    }
}
