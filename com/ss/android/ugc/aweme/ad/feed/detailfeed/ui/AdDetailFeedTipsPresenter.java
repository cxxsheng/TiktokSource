package com.ss.android.ugc.aweme.ad.feed.detailfeed.ui;

import X.C566310M2w;
import X.InterfaceC1700880uFn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedTipsPresenter;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AdDetailFeedTipsPresenter extends DetailFeedQPresenter<AdDetailFeedParam> {
    public final Lazy a;
    public final Lazy b;
    public DuxPopupNotice c;
    public final Lazy d;
    public final Lazy e;

    public final Query T() {
        return (Query) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        U();
        DuxPopupNotice duxPopupNotice = this.c;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
    }

    public final void U() {
        if (!((ValueAnimator) this.e.getValue()).isRunning() && T().isVisible()) {
            ((ValueAnimator) this.d.getValue()).cancel();
            ((ValueAnimator) this.e.getValue()).cancel();
            ((ValueAnimator) this.e.getValue()).start();
            IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                currentViewHolderP.openCleanMode(false);
            }
        }
    }

    public final void V() {
        if (!((ValueAnimator) this.d.getValue()).isRunning() && !T().isVisible()) {
            ((ValueAnimator) this.d.getValue()).cancel();
            ((ValueAnimator) this.e.getValue()).cancel();
            ((ValueAnimator) this.d.getValue()).start();
            IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                currentViewHolderP.openCleanMode(true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdDetailFeedTipsPresenter(IDetailFeedContext<AdDetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 101));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 103));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 104));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 102));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) throws Throwable {
        super.onFirstBind(qModel);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getDetailFeedContext().getActivity());
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d01b4, (ViewGroup) view, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(T().view(), new ACListenerS40S0100000_2(this, 1380));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(T().find(R.id.back_btn).view(), new ACListenerS43S0100000_6(this, 410));
        LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) getDetailFeedContext().LIZIZ().LIZIZ(C566310M2w.LIZ);
        if (loadMoreFrameLayout != null) {
            loadMoreFrameLayout.setReleaseListener(new InterfaceC1700880uFn() { // from class: X.0mLe
                @Override // X.InterfaceC1700880uFn
                public final /* synthetic */ boolean LIZIZ(int i, int i2) {
                    return true;
                }

                @Override // X.InterfaceC1700880uFn
                public final void onRelease() {
                }

                @Override // X.InterfaceC1700880uFn
                public final void LIZ() {
                    MutableLiveData<Integer> mutableLiveData;
                    if (this.LIZ.getFeedContext().feedDataContext().hasMore()) {
                        return;
                    }
                    if (this.LIZ.getFeedParam().isFallbackAd()) {
                        this.LIZ.V();
                        return;
                    }
                    C1232850i4u c1232850i4u = (C1232850i4u) this.LIZ.b.getValue();
                    if (c1232850i4u != null && (mutableLiveData = c1232850i4u.a) != null) {
                        mutableLiveData.postValue(-1);
                    }
                    if (this.LIZ.getFeedParam().isTasksCompleted()) {
                        this.LIZ.V();
                        return;
                    }
                    AdDetailFeedTipsPresenter adDetailFeedTipsPresenter = this.LIZ;
                    DuxPopupNotice duxPopupNotice = adDetailFeedTipsPresenter.c;
                    if (duxPopupNotice != null && duxPopupNotice.isShowing()) {
                        return;
                    }
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(adDetailFeedTipsPresenter.getDetailFeedContext().getActivity(), new NoticeBiz() { // from class: X.18Oi
                    });
                    builder.setLeftTitle(adDetailFeedTipsPresenter.getQContext().context().getString(R.string.__res_0x7f11029d));
                    builder.setOutsideTouchable(true);
                    builder.setPopViewClickAction(AFLambdaS383S0000000_25.get$arr$(258));
                    builder.setRightIconAttrs(new ALambdaS886S0100000_2(builder, 169));
                    DuxPopupNotice duxPopupNoticeBuild = builder.build();
                    duxPopupNoticeBuild.show();
                    adDetailFeedTipsPresenter.c = duxPopupNoticeBuild;
                }
            });
        }
    }
}
