package com.ss.android.ugc.aweme.horizon.presenter;

import O.O;
import X.C0BRW;
import X.C1655760t51;
import X.C1658270t94;
import X.C1658310t98;
import X.C1658820t9x;
import X.C1659120tAR;
import X.C1662030tF8;
import X.C791502wI;
import X.InterfaceC1072160dtj;
import X.InterfaceC1657760t8F;
import X.InterfaceC1657780t8H;
import X.InterfaceC1659110tAQ;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPinchPresenter extends BaseCommonHorizonPresenter implements InterfaceC1659110tAQ, InterfaceC1657780t8H {
    public InterfaceC1072160dtj l;

    /* renamed from: m, reason: collision with root package name */
    public VideoPinchUtil f10407m;
    public final C1662030tF8 n;
    public InterfaceC1659110tAQ o;
    public boolean p;

    @Override // X.InterfaceC1657780t8H
    public final <T extends C1658310t98> InterfaceC1657760t8F<T> getPinchController() {
        VideoPinchUtil videoPinchUtil = this.f10407m;
        if (!(videoPinchUtil instanceof InterfaceC1657760t8F)) {
            return null;
        }
        return videoPinchUtil;
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        IPinchViewModel iPinchViewModel;
        VideoPinchUtil videoPinchUtil = this.f10407m;
        if (videoPinchUtil != null && C1655760t51.LIZIZ.LIZJ() && (iPinchViewModel = videoPinchUtil.f) != null) {
            iPinchViewModel.oN0(videoPinchUtil.u);
        }
    }

    @Override // X.InterfaceC1659110tAQ
    public final void LIZIZ() {
        HorizonItemViewModel horizonItemViewModel;
        Function0<Boolean> function0;
        Function0<Boolean> function02;
        boolean z = true;
        getCommonHorizonItemViewModel().c = true;
        C1658820t9x.LIZ = System.nanoTime();
        C1658820t9x.LIZJ = System.currentTimeMillis();
        InterfaceC1659110tAQ interfaceC1659110tAQ = this.o;
        if (interfaceC1659110tAQ != null) {
            interfaceC1659110tAQ.LIZIZ();
        }
        if (!getCommonHorizonItemViewModel().Yk1()) {
            HorizonItemViewModel horizonItemViewModel2 = getCommonHorizonItemViewModel().h;
            if ((horizonItemViewModel2 == null || (function02 = horizonItemViewModel2.l) == null || !function02.invoke().booleanValue()) && ((horizonItemViewModel = getCommonHorizonItemViewModel().h) == null || (function0 = horizonItemViewModel.f5554m) == null || !function0.invoke().booleanValue())) {
                z = false;
            }
            this.p = z;
            ICommonHorizonView commonHorizonView = getParams().getCommonHorizonView();
            if (commonHorizonView != null) {
                commonHorizonView.pauseLoop();
            }
        }
    }

    @Override // X.InterfaceC1659110tAQ
    public final void LIZJ() {
        IPlayerContext playerContext;
        ICommonHorizonView commonHorizonView;
        if (getCommonHorizonItemViewModel().c && (playerContext = getParams().getPlayerContext()) != null && playerContext.isPlaying() && this.p && !getCommonHorizonItemViewModel().Yk1() && (commonHorizonView = getParams().getCommonHorizonView()) != null) {
            commonHorizonView.resumeLoop();
        }
        getCommonHorizonItemViewModel().c = false;
        InterfaceC1659110tAQ interfaceC1659110tAQ = this.o;
        if (interfaceC1659110tAQ != null) {
            interfaceC1659110tAQ.LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    @Override // X.InterfaceC1657780t8H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isFixScaleAndLooping() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r3.getParams()
            com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView r0 = r0.getCommonHorizonView()
            if (r0 == 0) goto L3f
            com.bytedance.android.horizon.adapter.HorizonPagerAdapter$Holder r0 = r0.getCurrentViewHolder()
            if (r0 == 0) goto L3f
            androidx.lifecycle.ViewModelProvider r1 = new androidx.lifecycle.ViewModelProvider
            com.bytedance.android.horizon.vm.HorizonVHOwner r0 = r0.getInnerOwner()
            r1.<init>(r0)
            java.lang.Class<com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM> r0 = com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM.class
            androidx.lifecycle.ViewModel r1 = r1.get(r0)
            java.lang.String r0 = "ViewModelProvider(innerOwner).get(VM::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM r1 = (com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM) r1
            if (r1 == 0) goto L3f
            android.view.View r2 = r1.Yk1()
        L2c:
            boolean r0 = r2 instanceof com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView
            r1 = 0
            if (r0 == 0) goto L3e
            com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView r2 = (com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView) r2
            boolean r0 = r2.LJIILIIL()
            if (r0 == 0) goto L3e
            boolean r0 = r3.p
            if (r0 == 0) goto L3e
            r1 = 1
        L3e:
            return r1
        L3f:
            r2 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.horizon.presenter.HorizonPinchPresenter.isFixScaleAndLooping():boolean");
    }

    public final void LJJIJIIJI() {
        FragmentActivity activity;
        Integer num;
        String str;
        int iLIZJ;
        View view;
        ViewGroup viewGroup;
        if (!getParams().LIZIZ().LJJJLL) {
            return;
        }
        C1658270t94 c1658270t94 = new C1658270t94();
        Fragment fragment = getParams().getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        c1658270t94.LIZ = activity;
        Fragment feedItemFragment = getParams().getFeedItemFragment();
        if (feedItemFragment == null) {
            feedItemFragment = getParams().getFragment();
        }
        c1658270t94.LIZIZ = feedItemFragment;
        c1658270t94.LJ = getParams().getEventType();
        CommonHorizonModel commonHorizonModel = getCommonHorizonModel();
        if (commonHorizonModel != null) {
            num = commonHorizonModel.LJII;
        } else {
            num = null;
        }
        c1658270t94.LJFF = num;
        CommonHorizonModel commonHorizonModel2 = getCommonHorizonModel();
        if (commonHorizonModel2 != null) {
            str = commonHorizonModel2.LJIIIIZZ;
        } else {
            str = null;
        }
        c1658270t94.LJI = str;
        c1658270t94.LJII = getParams().getAweme();
        c1658270t94.LJIIIIZZ = new ALambdaS864S0100000_33(this, 468);
        c1658270t94.LJJII = new ALambdaS864S0100000_33(this, 469);
        c1658270t94.LJJIFFI = this.l;
        boolean z = true;
        if (C1659120tAR.LIZ[getParams().LIZIZ().LJJJ.ordinal()] == 1) {
            c1658270t94.LJIIL = "graphic_minidetail";
        }
        boolean zLIZLLL = false;
        if (!getParams().LIZIZ().LJJJI || !C791502wI.LIZ()) {
            z = false;
        }
        c1658270t94.LJIL = Boolean.valueOf(z);
        c1658270t94.LJIJJ = Boolean.valueOf(getParams().LIZIZ().LJJJLIIL);
        c1658270t94.LJJIIJZLJL = new ALambdaS857S0100000_26(this, 339);
        InterfaceC1072160dtj interfaceC1072160dtj = this.l;
        if (interfaceC1072160dtj != null) {
            iLIZJ = interfaceC1072160dtj.LIZJ();
        } else {
            iLIZJ = -1;
        }
        c1658270t94.LJIJ = Integer.valueOf(iLIZJ);
        InterfaceC1072160dtj interfaceC1072160dtj2 = this.l;
        if (interfaceC1072160dtj2 != null) {
            zLIZLLL = interfaceC1072160dtj2.LIZLLL();
        }
        c1658270t94.LJJIIJ = zLIZLLL;
        Fragment fragment2 = getParams().getFragment();
        if (fragment2 != null) {
            view = fragment2.getView();
        } else {
            view = null;
        }
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        c1658270t94.LJIIIZ = viewGroup;
        c1658270t94.LJJIJIIJIL = new IImageContext() { // from class: X.0hpp
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext
            public final Bitmap getBitmap() {
                HorizonPagerAdapter.Holder currentViewHolder;
                IImageContext iImageContext;
                ICommonHorizonView commonHorizonView = this.LIZ.getParams().getCommonHorizonView();
                if (commonHorizonView == null || (currentViewHolder = commonHorizonView.getCurrentViewHolder()) == null) {
                    return null;
                }
                ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
                if (holderAbilityVM == null || (iImageContext = holderAbilityVM.imageContext) == null) {
                    return null;
                }
                return iImageContext.getBitmap();
            }
        };
        c1658270t94.LJJIIZI = new ALambdaS864S0100000_33(this, 470);
        new ALambdaS864S0100000_33(this, 471);
        c1658270t94.LJJIJIIJI = new ALambdaS864S0100000_33(this, 472);
        getParams().LIZIZ().getClass();
        c1658270t94.LJJIJLIJ = null;
        if (this.f10407m == null) {
            this.f10407m = new VideoPinchUtil();
        }
        VideoPinchUtil videoPinchUtil = this.f10407m;
        if (videoPinchUtil != null) {
            videoPinchUtil.LJIIZILJ(c1658270t94);
        }
    }

    @Override // X.InterfaceC1657780t8H
    public final void setGestureListener(InterfaceC1659110tAQ interfaceC1659110tAQ) {
        this.o = interfaceC1659110tAQ;
    }

    @Override // X.InterfaceC1657780t8H
    public final void setPinchCallback(InterfaceC1072160dtj interfaceC1072160dtj) {
        this.l = interfaceC1072160dtj;
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LJJIJIIJI();
    }

    @Override // X.InterfaceC1657780t8H
    public final <T extends C1658310t98> void setPinchController(InterfaceC1657760t8F<T> interfaceC1657760t8F) {
        VideoPinchUtil videoPinchUtil;
        if (interfaceC1657760t8F instanceof VideoPinchUtil) {
            videoPinchUtil = (VideoPinchUtil) interfaceC1657760t8F;
        } else {
            videoPinchUtil = null;
        }
        this.f10407m = videoPinchUtil;
        LJJIJIIJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonPinchPresenter(CommonHorizonParams params) {
        Object objCreateFailure;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        params.LJJII = this;
        getCommonHorizonItemViewModel().b = new ALambdaS864S0100000_33(this, 467);
        try {
            new StringBuilder();
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hor.pre.hor8", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C1662030tF8 c1662030tF8 = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.n = c1662030tF8 == null ? new C1662030tF8() : c1662030tF8;
    }
}
