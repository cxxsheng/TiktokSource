package com.bytedance.ies.ugc.aweme.horizon.feed.presenter;

import X.C1214150hak;
import X.C14HE;
import X.C1657820t8L;
import X.C506500Jmv;
import X.C818380Vwn;
import X.InterfaceC1656750t6c;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class FeedPhotosIndexViewPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1656750t6c f7696m;
    public IPinchViewModel n;

    @Override // X.C818380Vwn
    public final void unBind() {
        InterfaceC1656750t6c interfaceC1656750t6c = this.f7696m;
        if (interfaceC1656750t6c != null) {
            interfaceC1656750t6c.LJLLL();
        }
    }

    public final void X() {
        InterfaceC1656750t6c interfaceC1656750t6c;
        if (PhotosService.LIZIZ.LJJJZ(this.j) && (interfaceC1656750t6c = this.f7696m) != null) {
            interfaceC1656750t6c.J0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V() {
        C1657820t8L c1657820t8LWC;
        Integer num;
        InterfaceC1656750t6c interfaceC1656750t6c = this.f7696m;
        if (interfaceC1656750t6c != null) {
            interfaceC1656750t6c.LLZIL(this.j, new FeedPhotosIndexViewPresenter$bindIndexView$1(this));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LWC = iFeedSlidesPhotosVM.wC()) != null && (num = (Integer) c1657820t8LWC.getValue()) != null) {
            int iIntValue = num.intValue();
            InterfaceC1656750t6c interfaceC1656750t6c2 = this.f7696m;
            if (interfaceC1656750t6c2 != null) {
                interfaceC1656750t6c2.updatePosition(iIntValue);
            }
        }
    }

    public final void W() {
        View view;
        ViewGroup viewGroup;
        InterfaceC1656750t6c interfaceC1656750t6cLJJJJZI;
        int statusBarHeight;
        if (this.f7696m != null || (view = this.b) == null || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tbe)) == null || (interfaceC1656750t6cLJJJJZI = PhotosService.LIZIZ.LJJJJZI(viewGroup)) == null) {
            return;
        }
        this.f7696m = interfaceC1656750t6cLJJJJZI;
        View container = interfaceC1656750t6cLJJJJZI.getContainer();
        if (container != null) {
            if (C14HE.LJIIJJI() != 0) {
                statusBarHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                statusBarHeight = UIUtils.getStatusBarHeight(container.getContext()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            C1214150hak.LJIIIIZZ(container, statusBarHeight);
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        if (!PhotoFirstLaunchOptAB2.LIZ().getPhotoIndexView()) {
            V();
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (!PhotoFirstLaunchOptAB2.LIZ().getPhotoIndexView()) {
            W();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Fragment fragment2;
        QLiveData<Boolean> qLiveData;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        Context context = this.a;
        if (context != null && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) != null) {
            this.n = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivityTryAsFragmentActivity, this.h);
        }
        IPinchViewModel iPinchViewModel = this.n;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(fragment, new AObjectS170S0100000_33(this, 7));
        }
        IPinchViewModel iPinchViewModel2 = this.n;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.ta0(fragment, new AObjectS170S0100000_33(this, 8));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null) {
            iFeedSlidesPhotosVM.wC().LIZJ(fragment, new C506500Jmv(new ALambdaS917S0100000_33(this, 34)));
            iFeedSlidesPhotosVM.UE0().LIZJ(fragment, new C506500Jmv(new ALambdaS917S0100000_33(this, 35)));
            Integer num = (Integer) iFeedSlidesPhotosVM.wC().getValue();
            if (num != null) {
                int iIntValue = num.intValue();
                InterfaceC1656750t6c interfaceC1656750t6c = this.f7696m;
                if (interfaceC1656750t6c != null) {
                    interfaceC1656750t6c.updatePosition(iIntValue);
                }
            }
            iFeedSlidesPhotosVM.Nn().LIZJ(fragment, new C506500Jmv(new ALambdaS917S0100000_33(this, 36)));
        }
        if (ViewLeakFixV3.LIZ()) {
            fragment2 = fragment;
        } else {
            fragment2 = this.videoItemParams.fragment;
        }
        CleanModeExecutor.INSTANCE.observeHolderClean(fragment2, this.videoItemParams.getEventType(), new AObjectS170S0100000_33(this, 9));
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.F) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 33));
        }
    }
}
