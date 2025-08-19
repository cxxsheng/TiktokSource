package com.ss.android.ugc.aweme.listen.v2.presenter;

import X.C1355390lGY;
import X.C1400400mR9;
import X.C20140813kZ;
import Y.AObjectS166S0100000_29;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.listen.v2.RefreshParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class ListenAwemeBasePresenter extends QPresenter {
    public final Fragment a;
    public C20140813kZ b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final AObjectS166S0100000_29 h;

    public abstract void Z(C20140813kZ c20140813kZ);

    public void a0(RefreshParam refreshParam) {
    }

    public void b0() {
    }

    public void c0() {
    }

    public final FragmentActivity T() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    public final ListenAwemeFragmentVM U() {
        return (ListenAwemeFragmentVM) this.c.getValue();
    }

    public final C1355390lGY V() {
        return (C1355390lGY) this.f.getValue();
    }

    public final ListenAwemeNewPlayer X() {
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null) {
            return c1400400mR9Y.a;
        }
        return null;
    }

    public final C1400400mR9 Y() {
        return (C1400400mR9) this.g.getValue();
    }

    public final Fragment getFragment() {
        Fragment fragment = this.a;
        if (!fragment.isAdded()) {
            return null;
        }
        return fragment;
    }

    public final Fragment W() {
        Fragment parentFragment;
        Fragment fragment = getFragment();
        if (fragment != null && (parentFragment = fragment.getParentFragment()) != null && parentFragment.isAdded()) {
            return parentFragment;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C1355390lGY c1355390lGYV = V();
        if (c1355390lGYV != null && (mutableLiveData = c1355390lGYV.a) != null) {
            mutableLiveData.removeObserver(this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C20140813kZ c20140813kZ;
        C1355390lGY c1355390lGYV;
        MutableLiveData<Boolean> mutableLiveData;
        RefreshParam refreshParam = null;
        if (qModel instanceof C20140813kZ) {
            c20140813kZ = (C20140813kZ) qModel;
        } else {
            c20140813kZ = null;
        }
        this.b = c20140813kZ;
        Z(c20140813kZ);
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null) {
            refreshParam = listenAwemeFragmentVMU.b;
        }
        a0(refreshParam);
        Fragment fragment = getFragment();
        if (fragment != null && (c1355390lGYV = V()) != null && (mutableLiveData = c1355390lGYV.a) != null) {
            mutableLiveData.observe(fragment, this.h);
        }
    }

    public ListenAwemeBasePresenter(Fragment f) {
        Intrinsics.checkNotNullParameter(f, "f");
        this.a = f;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 439));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 442));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 438));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 440));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 441));
        this.h = new AObjectS166S0100000_29(this, 165);
    }
}
