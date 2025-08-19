package com.ss.android.ugc.aweme.listen.v2.presenter.action;

import X.C1341130ktY;
import X.C1344160kyR;
import X.C1348610l5c;
import X.C20140813kZ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ListenAwemeFavouritePresenter extends ListenAwemeBasePresenter {
    public LottieAnimationView i;
    public DuxTextView j;
    public final Function1<Boolean, Unit> k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null && (mutableLiveData = listenAwemeFragmentVMU.f10996t) != null) {
            mutableLiveData.removeObserver(new C1344160kyR(this.k));
        }
        ((CollectClient) this.l.getValue()).LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeFavouritePresenter(Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        this.k = new ALambdaS912S0100000_28(this, 182);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 364));
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public void Z(C20140813kZ c20140813kZ) {
        Aweme aweme;
        MutableLiveData<Boolean> mutableLiveData;
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n4l);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n4q);
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        d0(aweme);
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null && (mutableLiveData = listenAwemeFragmentVMU.f10996t) != null) {
            mutableLiveData.observe(fragment, new C1344160kyR(this.k));
        }
    }

    public void d0(Aweme aweme) {
        LottieAnimationView lottieAnimationView;
        DuxTextView duxTextView;
        Fragment fragment;
        ListenAwemeFragmentVM listenAwemeFragmentVMU;
        if (aweme == null || (lottieAnimationView = this.i) == null || (duxTextView = this.j) == null || (fragment = getFragment()) == null || (listenAwemeFragmentVMU = U()) == null) {
            return;
        }
        ((CollectClient) this.l.getValue()).LJIIIZ();
        CollectClient collectClient = (CollectClient) this.l.getValue();
        C1348610l5c c1348610l5c = new C1348610l5c(lottieAnimationView, duxTextView, lottieAnimationView);
        C1341130ktY c1341130ktY = new C1341130ktY(aweme);
        String str = listenAwemeFragmentVMU.e;
        String str2 = listenAwemeFragmentVMU.a.b;
        if (str2 == null) {
            str2 = "";
        }
        collectClient.LIZ(c1348610l5c, c1341130ktY, str, str2, fragment);
    }
}
