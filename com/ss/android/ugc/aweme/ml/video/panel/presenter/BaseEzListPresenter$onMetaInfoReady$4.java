package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C0XEW;
import X.C0XEX;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter$onMetaInfoReady$4", f = "BaseEzListPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class BaseEzListPresenter$onMetaInfoReady$4 extends SuspendLambda implements Function2<EzPagingEvent.Success<? extends Object>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SmartRefreshLayout $smartRefreshLayout;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BaseEzListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEzListPresenter$onMetaInfoReady$4(SmartRefreshLayout smartRefreshLayout, BaseEzListPresenter baseEzListPresenter, Continuation<? super BaseEzListPresenter$onMetaInfoReady$4> continuation) {
        super(2, continuation);
        this.$smartRefreshLayout = smartRefreshLayout;
        this.this$0 = baseEzListPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseEzListPresenter$onMetaInfoReady$4 baseEzListPresenter$onMetaInfoReady$4 = new BaseEzListPresenter$onMetaInfoReady$4(this.$smartRefreshLayout, this.this$0, continuation);
        baseEzListPresenter$onMetaInfoReady$4.L$0 = obj;
        return baseEzListPresenter$onMetaInfoReady$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<? extends Object> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EzPagingEvent.Success success = (EzPagingEvent.Success) this.L$0;
            if (success instanceof EzPagingEvent.Success.Refresh) {
                EzPagingEvent.Success.Refresh refresh = (EzPagingEvent.Success.Refresh) success;
                if (refresh.LJ) {
                    this.$smartRefreshLayout.finishRefresh();
                } else {
                    this.$smartRefreshLayout.finishLoadMoreWithNoMoreData();
                }
                this.$smartRefreshLayout.setEnableRefresh(refresh.LIZLLL);
                BaseEzListPresenter baseEzListPresenter = this.this$0;
                RecyclerView recyclerView = baseEzListPresenter.b;
                if (recyclerView != null) {
                    int i = baseEzListPresenter.e;
                    if (i >= 0) {
                        baseEzListPresenter.LLL(recyclerView, i);
                        baseEzListPresenter.e = -1;
                    } else {
                        baseEzListPresenter.LLJZIJLIL(recyclerView);
                    }
                }
            } else if (success instanceof C0XEW) {
                if (!((C0XEW) success).LIZLLL) {
                    SmartRefreshLayout smartRefreshLayout = this.$smartRefreshLayout;
                    smartRefreshLayout.finishRefreshWithNoMoreData();
                    smartRefreshLayout.setEnableRefresh(false);
                } else {
                    this.$smartRefreshLayout.finishRefresh();
                }
            } else if (!(success instanceof C0XEX)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.LLJLILLLLZIIL();
            this.this$0.LLJL().c.postValue(Boxing.boxInt(CameraPositionSearchWaitTime.DEFAULT));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
