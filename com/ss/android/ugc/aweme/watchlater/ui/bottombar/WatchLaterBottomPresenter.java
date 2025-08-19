package com.ss.android.ugc.aweme.watchlater.ui.bottombar;

import X.AbstractC564900Lyv;
import X.C2283508qM;
import X.C564870Lys;
import X.InterfaceC1659530tB6;
import Y.ACListenerS26S0200000_13;
import Y.AObjectS151S0100000_13;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchScaleServiceImpl;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterDialogFragment;
import com.ss.android.ugc.aweme.watchlater.model.WatchLaterDetailFeedParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class WatchLaterBottomPresenter extends DetailFeedQPresenter<FeedParam> {
    public RelativeLayout a;
    public WatchLaterDialogFragment b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        IPinchViewModel iPinchViewModel;
        super.onUnBind();
        if (FollowUpPlaybackSequenceExperiment.LIZJ() == 2 && (iPinchViewModel = (IPinchViewModel) this.d.getValue()) != null) {
            iPinchViewModel.TM((Observer) this.g.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterBottomPresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.c = true;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 739));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(detailFeedContext, 740));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 741));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 712));
    }

    public final void T(DuxTextView duxTextView) {
        if (WatchLaterPageOptExperiment.LIZIZ) {
            if (this.c) {
                this.c = false;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new WatchLaterBottomPresenter$setBottomBarText$1(getDetailFeedContext().LJJIL().getPreviousPage(), duxTextView, this, null), 3, null);
                return;
            }
            return;
        }
        ((C564870Lys) this.e.getValue()).b.observe(getDetailFeedContext().getActivity(), new C2283508qM(new ALambdaS477S0200000_4(duxTextView, this, 125)), true);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        IPinchViewModel iPinchViewModel;
        super.onBind(qModel);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._48z_res_0x7f0aca2e);
        Intrinsics.checkNotNull(duxTextView);
        T(duxTextView);
        if (FollowUpPlaybackSequenceExperiment.LIZJ() == 2) {
            IPinchViewModel iPinchViewModel2 = (IPinchViewModel) this.d.getValue();
            if (iPinchViewModel2 != null) {
                iPinchViewModel2.TI0(getQContext().lifecycleOwner(), (Observer) this.g.getValue());
            }
            if (VideoPinchScaleServiceImpl.LIZLLL().LIZJ() && (iPinchViewModel = (IPinchViewModel) this.d.getValue()) != null) {
                iPinchViewModel.IS(getQContext().lifecycleOwner(), new AObjectS151S0100000_13(this, 115));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        WatchLaterDetailFeedParams watchLaterDetailFeedParams;
        WatchLaterDialogFragment watchLaterDialogFragment;
        InterfaceC1659530tB6 feedContextNullable;
        Fragment fragmentP;
        FragmentManager childFragmentManager;
        MutableLiveData mutableLiveData;
        super.onFirstBind(qModel);
        IDetailFeedContext<FeedParam> feedDetailContext = getDetailFeedContext();
        this.a = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._48y_res_0x7f0aca2d);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._48z_res_0x7f0aca2e);
        AbstractC564900Lyv abstractC564900Lyv = (AbstractC564900Lyv) this.f.getValue();
        if (abstractC564900Lyv != null && (mutableLiveData = abstractC564900Lyv.b) != null) {
            mutableLiveData.observe(feedDetailContext.getActivity(), new C2283508qM(new ALambdaS486S0200000_13(this, duxTextView, 126)));
        }
        if (this.b == null) {
            WatchLaterDialogFragment.Companion.getClass();
            Intrinsics.checkNotNullParameter(feedDetailContext, "feedDetailContext");
            this.b = new WatchLaterDialogFragment(feedDetailContext);
        }
        FeedParam feedParamLJJIL = feedDetailContext.LJJIL();
        if ((feedParamLJJIL instanceof WatchLaterDetailFeedParams) && (watchLaterDetailFeedParams = (WatchLaterDetailFeedParams) feedParamLJJIL) != null && watchLaterDetailFeedParams.getAutoShowDialog() && (((watchLaterDialogFragment = this.b) == null || !watchLaterDialogFragment.isAdded()) && (feedContextNullable = feedDetailContext.getFeedContextNullable()) != null && (fragmentP = feedContextNullable.getFragmentP()) != null && (childFragmentManager = fragmentP.getChildFragmentManager()) != null)) {
            feedDetailContext.LIZIZ().LIZJ(false);
            WatchLaterDialogFragment watchLaterDialogFragment2 = this.b;
            if (watchLaterDialogFragment2 != null) {
                watchLaterDialogFragment2.setEnterMethod("auto");
            }
            WatchLaterDialogFragment watchLaterDialogFragment3 = this.b;
            if (watchLaterDialogFragment3 != null) {
                watchLaterDialogFragment3.show(childFragmentManager, "watch_later_dialog");
            }
        }
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS26S0200000_13(feedDetailContext, this, 92));
        }
    }
}
