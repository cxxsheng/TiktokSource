package com.ss.android.ugc.aweme.detail.ultra.wrapper;

import X.AbstractC1023460cdB;
import X.AbstractC546470LOo;
import X.C083W;
import X.C0LO6;
import X.C21012084x;
import X.C546490LOq;
import X.C546530LOu;
import X.C546670LPi;
import X.InterfaceC1351250l9s;
import X.InterfaceC2264641Ddj;
import X.InterfaceC549570LaC;
import X.InterfaceC551290Lcy;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class UltraOperatorWrapper extends AbstractC546470LOo implements InterfaceC551290Lcy {
    public final Function1<InterfaceC549570LaC, InterfaceC1351250l9s> b;
    public final Lazy c;
    public final MutableSharedFlow<List<Aweme>> d;
    public final Lazy e;

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        LJJ().bindView(new InterfaceC2264641Ddj() { // from class: com.ss.android.ugc.aweme.detail.ultra.wrapper.UltraOperatorWrapper$onPageInitCompleted$1
            @Override // X.InterfaceC2264641Ddj
            public final /* synthetic */ boolean E71(C0LO6 c0lo6) {
                return false;
            }

            @Override // X.InterfaceC2264641Ddj
            public final /* synthetic */ boolean R8(int i, Aweme aweme) {
                return false;
            }

            @Override // X.C0Z31
            public final void Sn(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
            public final /* synthetic */ void deleteItem(Object obj) {
                IBatchDetailView.CC.$default$deleteItem(this, obj);
            }

            @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
            public final /* synthetic */ void deleteItemWithSearchPosition(Object obj) {
                IBatchDetailView.CC.$default$deleteItemWithSearchPosition(this, obj);
            }

            @Override // X.InterfaceC2264641Ddj
            public final /* synthetic */ boolean gA(int i, List list) {
                return false;
            }

            @Override // X.InterfaceC2264641Ddj
            public final /* synthetic */ boolean hP(int i, List list) {
                return false;
            }

            @Override // X.InterfaceC2264641Ddj
            public final /* synthetic */ boolean lV0() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
            public final /* synthetic */ void onBatchDetailLoading() {
                IBatchDetailView.CC.$default$onBatchDetailLoading(this);
            }

            @Override // X.InterfaceC1023630cdS
            public final /* synthetic */ void onDelete(C083W c083w) {
            }

            @Override // X.InterfaceC1023630cdS
            public final /* synthetic */ void onItemChanged(int i) {
            }

            @Override // X.InterfaceC1023630cdS
            public final void onItemDeleted(int i) {
            }

            @Override // X.InterfaceC1023630cdS
            public final /* synthetic */ void onItemDeletedNew(int i, String str) {
            }

            @Override // X.InterfaceC1023630cdS
            public final void onItemDeletedWithPosition(int i) {
            }

            @Override // X.InterfaceC1023630cdS
            public final void onItemInserted(List<Aweme> list, int i) {
            }

            @Override // X.InterfaceC1023630cdS
            public final /* synthetic */ boolean onItemInsertedNew(C21012084x<Aweme> c21012084x) {
                return false;
            }

            @Override // X.C0XH9
            public final void showLoadMoreLoading() {
            }

            @Override // X.InterfaceC2264641Ddj
            public final LifecycleOwner getLifecycleOwner() {
                return getFragment();
            }

            @Override // X.C0XH9
            public final void showLoadLatestLoading() {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "showLoadLatestLoading");
            }

            @Override // X.InterfaceC2264641Ddj
            public final Fragment getFragment() {
                return this.a.LJIILL().getFragment();
            }

            @Override // X.InterfaceC2264641Ddj
            public final void back() {
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$back$1(this.a, null), 3, null);
            }

            @Override // X.C0XH9
            public final void showLoadEmpty() {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "showLoadEmpty");
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$showLoadEmpty$1(this.a, null), 3, null);
            }

            @Override // X.C0XH9
            public final void showLoading() {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "showLoading");
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$showLoading$1(this.a, null), 3, null);
            }

            @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
            public final void onBatchDetailFailed(Exception exc) {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "onBatchDetailFailed");
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$onBatchDetailFailed$1(this.a, null), 3, null);
            }

            @Override // X.InterfaceC2264711Ddq
            public final void onDetailFailed(Exception exc) {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "onDetailFailed");
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$onDetailFailed$1(this.a, null), 3, null);
            }

            @Override // X.C0XH9
            public final void showLoadError(Exception exc) {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "showLoadError");
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$showLoadError$1(this.a, null), 3, null);
            }

            @Override // X.C0XH9
            public final void showLoadLatestError(Exception exc) {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "showLoadLatestError");
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$showLoadLatestError$1(this.a, null), 3, null);
            }

            @Override // X.C0XH9
            public final void showLoadMoreError(Exception exc) {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "showLoadMoreError");
                this.a.LJIILL().M70(new C546490LOq(RequestType.LOAD_MORE), IDispatcher.EventType.NONE);
            }

            @Override // X.InterfaceC2264711Ddq
            public final void onDetailSuccess(Aweme aweme) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDetailSuccess aweme ");
                sb.append(aweme);
                C546670LPi.LIZIZ("UltraOperatorWrapper", StringBuilderCache.release(sb));
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1(aweme, this.a, null), 3, null);
            }

            @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
            public final void onBatchDetailSuccess(List<? extends Aweme> list, List<VerificationFilter> list2) {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "onBatchDetailSuccess");
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$onBatchDetailSuccess$1(list, this.a, null), 3, null);
            }

            @Override // X.C0XH9
            public final void onLoadLatestResult(List<Aweme> list, boolean z) {
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$onLoadLatestResult$1(this.a, list, null), 3, null);
            }

            @Override // X.C0XH9
            public final void onRefreshResult(List<? extends Aweme> list, boolean z) {
                C546670LPi.LIZIZ("UltraOperatorWrapper", "onRefreshResult");
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$onRefreshResult$1(this.a, list, null), 3, null);
            }

            @Override // X.C0XH9
            public final void onLoadMoreResult(List<Aweme> list, boolean z) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadMoreResult  size ");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C546670LPi.LIZIZ("UltraOperatorWrapper", StringBuilderCache.release(sb));
                BuildersKt__Builders_commonKt.launch$default(this.a.LJIILL().LLJIJIL(), null, null, new UltraOperatorWrapper$onPageInitCompleted$1$onLoadMoreResult$1(this.a, list, null), 3, null);
            }
        });
    }

    @Override // X.AbstractC546470LOo
    public final boolean LJIJJLI() {
        return !LJJ().cannotLoadLatest();
    }

    public final InterfaceC1351250l9s LJJ() {
        return (InterfaceC1351250l9s) this.c.getValue();
    }

    @Override // X.AbstractC546470LOo
    public final boolean LJIL() {
        AbstractC1023460cdB abstractC1023460cdB;
        Object viewModel = LJJ().getViewModel();
        Boolean boolValueOf = null;
        if ((viewModel instanceof AbstractC1023460cdB) && (abstractC1023460cdB = (AbstractC1023460cdB) viewModel) != null) {
            boolValueOf = Boolean.valueOf(abstractC1023460cdB.isHasMore());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) || !LJJ().isHasMore() || LJJ().cannotLoadMore()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJJ().unInit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UltraOperatorWrapper(Function1<? super InterfaceC549570LaC, ? extends InterfaceC1351250l9s> operatorBuilder) {
        Intrinsics.checkNotNullParameter(operatorBuilder, "operatorBuilder");
        this.b = operatorBuilder;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 229));
        this.d = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.e = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 228));
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIILL().LJJIL().setPageType(LJJ().getPageType(LJIILL().LJJIL().getVideoType()));
    }

    @Override // X.AbstractC546470LOo
    public final Object LJIJJ(RequestType requestType, Continuation continuation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRequest ");
        sb.append(requestType);
        C546670LPi.LIZIZ("UltraOperatorWrapper", StringBuilderCache.release(sb));
        int i = C546530LOu.LIZ[requestType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJJ().request(2, LJIILL().LJJIL(), LJIILL().LJJIL().getVideoType(), ((Boolean) this.e.getValue()).booleanValue());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LJJ().request(4, LJIILL().LJJIL(), LJIILL().LJJIL().getVideoType(), ((Boolean) this.e.getValue()).booleanValue());
            }
        } else {
            LJJ().request(1, LJIILL().LJJIL(), LJIILL().LJJIL().getVideoType(), ((Boolean) this.e.getValue()).booleanValue());
        }
        return FlowKt.first(this.d, continuation);
    }
}
