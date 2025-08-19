package com.ss.android.ugc.aweme.pay;

import X.C09EH;
import X.C0G0D;
import X.InterfaceC2336808yx;
import Y.AObjectS144S0100000_4;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.payment.util.RecordScreenTestSetting;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class PayViewModel extends QViewModel implements InterfaceC2336808yx {
    public static final /* synthetic */ int j = 0;
    public LifecycleOwner a;
    public final C09EH b = new C09EH(0);
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final NextLiveData<Pair<Boolean, Integer>> d = new NextLiveData<>();
    public final NextLiveData<Pair<Aweme, Integer>> e;
    public final NextLiveData<Boolean> f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    @Override // X.InterfaceC2336808yx
    public final boolean Gv0() {
        return C0G0D.LIZLLL(this.f.getValue());
    }

    public final LifecycleOwner getLifecycleOwner() {
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner != null) {
            return lifecycleOwner;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
        return null;
    }

    public final void Zk1() {
        Window window;
        if (this.g && !RecordScreenTestSetting.LIZ()) {
            return;
        }
        FragmentActivity fragmentActivityYk1 = Yk1();
        if (fragmentActivityYk1 != null && (window = fragmentActivityYk1.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8192);
        }
        this.g = false;
    }

    public final void al1() {
        Window window;
        if (!this.g && !RecordScreenTestSetting.LIZ()) {
            return;
        }
        FragmentActivity fragmentActivityYk1 = Yk1();
        if (fragmentActivityYk1 != null && (window = fragmentActivityYk1.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
        }
        this.g = true;
    }

    public PayViewModel() {
        new NextLiveData();
        this.e = new NextLiveData<>();
        new NextLiveData();
        this.f = new NextLiveData<>();
        this.g = true;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 608));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 609));
    }

    public final FragmentActivity Yk1() {
        if (getLifecycleOwner() instanceof FragmentActivity) {
            LifecycleOwner lifecycleOwner = getLifecycleOwner();
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (FragmentActivity) lifecycleOwner;
        }
        if (getLifecycleOwner() instanceof Fragment) {
            LifecycleOwner lifecycleOwner2 = getLifecycleOwner();
            Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            return ((Fragment) lifecycleOwner2).getActivity();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lifecycleOwner isn't activity or fragment, but is ");
        sb.append(getLifecycleOwner().getClass());
        CrashlyticsWrapper.log(4, "PayViewModel", StringBuilderCache.release(sb));
        return null;
    }

    @Override // X.C09EC
    public final void Ht(AObjectS144S0100000_4 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.observe(getLifecycleOwner(), observer);
    }

    @Override // X.InterfaceC2336808yx
    public final void Lb1(Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f.observe(getLifecycleOwner(), observer);
    }

    @Override // X.InterfaceC2336808yx
    public final void d50(AObjectS144S0100000_4 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f.removeObserver(observer);
    }

    @Override // X.InterfaceC2336808yx
    public final void en0(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    @Override // X.C09EC
    public final void u71(AObjectS144S0100000_4 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.removeObserver(observer);
    }
}
