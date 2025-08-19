package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter;

import X.C1208790hS6;
import X.C1208800hS7;
import X.C1208820hS9;
import X.C1208830hSA;
import X.C1209010hSS;
import X.C873803Mv;
import X.C972450bIu;
import X.InterfaceC1208750hS2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiDoubleFeedLoadMoreStatusPresenter<S> extends BaseAiComponentPresenter<S, C1209010hSS> {
    public View e;
    public View f;
    public final Function1<Pair<C1208790hS6, ? extends DoubleFeedLoadMoreStatus>, Unit> g;

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<Pair<C1208790hS6, DoubleFeedLoadMoreStatus>> nextLiveData;
        super.onUnBind();
        C1208800hS7 c1208800hS7 = (C1208800hS7) getQContext().vmOfManager(C1208800hS7.class);
        if (c1208800hS7 != null && (nextLiveData = c1208800hS7.a) != null) {
            nextLiveData.removeObserver(new C873803Mv(this.g));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiDoubleFeedLoadMoreStatusPresenter(InterfaceC1208750hS2<S, C1209010hSS> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.g = new ALambdaS910S0100000_26((AiDoubleFeedLoadMoreStatusPresenter) this, 334);
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    public final void U(C1209010hSS c1209010hSS) {
        NextLiveData<Pair<C1208790hS6, DoubleFeedLoadMoreStatus>> nextLiveData;
        C1208820hS9 c1208820hS9;
        DoubleFeedLoadMoreStatus doubleFeedLoadMoreStatus;
        C1209010hSS moduleModel = c1209010hSS;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pe3);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ga__res_0x7f0a2d33);
        C1208790hS6 c1208790hS6 = moduleModel.LIZ;
        if (c1208790hS6 != null && (c1208820hS9 = c1208790hS6.k) != null && (doubleFeedLoadMoreStatus = c1208820hS9.LIZLLL) != null) {
            V(true, TuplesKt.to(c1208790hS6, doubleFeedLoadMoreStatus));
        }
        C1208800hS7 c1208800hS7 = (C1208800hS7) getQContext().vmOfManager(C1208800hS7.class);
        if (c1208800hS7 != null && (nextLiveData = c1208800hS7.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C873803Mv(this.g));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(boolean z, Pair<C1208790hS6, ? extends DoubleFeedLoadMoreStatus> pair) {
        String strLIZIZ;
        DoubleFeedLoadMoreStatus second;
        DoubleFeedLoadMoreStatus doubleFeedLoadMoreStatus;
        int iHashCode;
        NextLiveData<Pair<C1208790hS6, DoubleFeedLoadMoreStatus>> nextLiveData;
        C1208790hS6 first;
        C1208820hS9 c1208820hS9;
        C1208790hS6 first2;
        C1208790hS6 c1208790hS6;
        String strLIZIZ2;
        C1208790hS6 c1208790hS62;
        String strLIZIZ3;
        DoubleFeedLoadMoreStatus second2;
        DoubleFeedLoadMoreStatus doubleFeedLoadMoreStatus2;
        int iHashCode2;
        NextLiveData<Pair<C1208790hS6, DoubleFeedLoadMoreStatus>> nextLiveData2;
        C1208790hS6 first3;
        C1208820hS9 c1208820hS92;
        C1208790hS6 first4;
        String strLIZIZ4 = null;
        if (z) {
            C1208800hS7 c1208800hS7 = (C1208800hS7) getQContext().vmOfManager(C1208800hS7.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("从onBind来 columnRootId:");
            if (pair != null && (first4 = pair.getFirst()) != null) {
                strLIZIZ3 = first4.LIZIZ();
            } else {
                strLIZIZ3 = null;
            }
            sb.append(strLIZIZ3);
            sb.append(" observe到的status = ");
            if (pair != null) {
                second2 = pair.getSecond();
            } else {
                second2 = null;
            }
            sb.append(second2);
            sb.append(" 本地存的值：");
            if (pair != null && (first3 = pair.getFirst()) != null && (c1208820hS92 = first3.k) != null) {
                doubleFeedLoadMoreStatus2 = c1208820hS92.LIZLLL;
            } else {
                doubleFeedLoadMoreStatus2 = null;
            }
            sb.append(doubleFeedLoadMoreStatus2);
            sb.append(" aiDoubleFeedLoadMoreVM?.loadMoreStatus哈希");
            if (c1208800hS7 != null && (nextLiveData2 = c1208800hS7.a) != null) {
                iHashCode2 = nextLiveData2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            sb.append(iHashCode2);
            C972450bIu.LIZ("LoadMoreStatus", StringBuilderCache.release(sb));
        } else {
            C1208800hS7 c1208800hS72 = (C1208800hS7) getQContext().vmOfManager(C1208800hS7.class);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("从observe来 columnRootId:");
            if (pair != null && (first2 = pair.getFirst()) != null) {
                strLIZIZ = first2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb2.append(strLIZIZ);
            sb2.append(" observe到的status = ");
            if (pair != null) {
                second = pair.getSecond();
            } else {
                second = null;
            }
            sb2.append(second);
            sb2.append(" 本地存的值：");
            if (pair != null && (first = pair.getFirst()) != null && (c1208820hS9 = first.k) != null) {
                doubleFeedLoadMoreStatus = c1208820hS9.LIZLLL;
            } else {
                doubleFeedLoadMoreStatus = null;
            }
            sb2.append(doubleFeedLoadMoreStatus);
            sb2.append(" aiDoubleFeedLoadMoreVM?.loadMoreStatus哈希");
            if (c1208800hS72 != null && (nextLiveData = c1208800hS72.a) != null) {
                iHashCode = nextLiveData.hashCode();
            } else {
                iHashCode = 0;
            }
            sb2.append(iHashCode);
            C972450bIu.LIZ("LoadMoreStatus", StringBuilderCache.release(sb2));
        }
        C1208790hS6 first5 = pair.getFirst();
        C1209010hSS c1209010hSS = (C1209010hSS) this.b;
        if (c1209010hSS != null) {
            c1208790hS6 = c1209010hSS.LIZ;
        } else {
            c1208790hS6 = null;
        }
        if (!Intrinsics.areEqual(first5, c1208790hS6)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("当前双列父节点id不一致，本次不更新状态。接收到的双列id:");
            C1208790hS6 first6 = pair.getFirst();
            if (first6 != null) {
                strLIZIZ2 = first6.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            sb3.append(strLIZIZ2);
            sb3.append(" 当前card绑定的双列id:");
            C1209010hSS c1209010hSS2 = (C1209010hSS) this.b;
            if (c1209010hSS2 != null && (c1208790hS62 = c1209010hSS2.LIZ) != null) {
                strLIZIZ4 = c1208790hS62.LIZIZ();
            }
            sb3.append(strLIZIZ4);
            C972450bIu.LIZIZ("LoadMoreStatus", StringBuilderCache.release(sb3));
            return;
        }
        int i = C1208830hSA.LIZ[pair.getSecond().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View view = this.e;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    View view2 = this.f;
                    if (view2 != null) {
                        view2.setVisibility(8);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            View view3 = this.e;
            if (view3 != null) {
                view3.setVisibility(4);
            }
            View view4 = this.f;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(0);
            return;
        }
        View view5 = this.e;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        View view6 = this.f;
        if (view6 == null) {
            return;
        }
        view6.setVisibility(4);
    }
}
