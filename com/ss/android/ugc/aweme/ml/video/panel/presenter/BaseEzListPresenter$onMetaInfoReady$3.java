package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C383960Eul;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter$onMetaInfoReady$3", f = "BaseEzListPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseEzListPresenter$onMetaInfoReady$3 extends SuspendLambda implements Function2<C383960Eul<? extends Object>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SmartRefreshLayout $smartRefreshLayout;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BaseEzListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEzListPresenter$onMetaInfoReady$3(BaseEzListPresenter baseEzListPresenter, SmartRefreshLayout smartRefreshLayout, Continuation<? super BaseEzListPresenter$onMetaInfoReady$3> continuation) {
        super(2, continuation);
        this.this$0 = baseEzListPresenter;
        this.$smartRefreshLayout = smartRefreshLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseEzListPresenter$onMetaInfoReady$3 baseEzListPresenter$onMetaInfoReady$3 = new BaseEzListPresenter$onMetaInfoReady$3(this.this$0, this.$smartRefreshLayout, continuation);
        baseEzListPresenter$onMetaInfoReady$3.L$0 = obj;
        return baseEzListPresenter$onMetaInfoReady$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C383960Eul<? extends Object> c383960Eul, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c383960Eul, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EzPagingLoadType ezPagingLoadType = ((C383960Eul) this.L$0).LIZJ;
            if (ezPagingLoadType == EzPagingLoadType.REFRESH) {
                this.this$0.LLJL().c.postValue(Boxing.boxInt(300));
            } else if (ezPagingLoadType == EzPagingLoadType.LOAD_LATEST) {
                this.$smartRefreshLayout.finishRefresh();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
