package com.ss.android.ugc.aweme.familiar.tab.framework.compat.profile;

import X.C10P5;
import X.C10QY;
import X.C19281110Oo;
import X.C1D0T;
import X.C1D0X;
import X.C1D0Z;
import X.C1D1Z;
import X.C2253121D0p;
import X.C2253221D0z;
import X.InterfaceC2252991D0c;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.familiar.tab.framework.api.SocialTabVisibleState;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class SocialTabProfileComponentCompat extends C1D0Z implements C1D1Z, C1D0X {
    public final C2253121D0p a;
    public C10P5 b;
    public Function0<String> c;
    public final MutableLiveData<SocialTabVisibleState> d;
    public final Lazy e;
    public final Lazy f;

    @Override // X.C1D1Z
    public final void LLLLZLL() {
    }

    @Override // X.C1D1Z
    public final C10P5 k7() {
        return this.b;
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.C1D0X
    public final SocialTabVisibleState LIZJ() {
        return this.d.getValue();
    }

    @Override // X.C1D1Z
    public final String getPreviousPage() {
        return this.c.invoke();
    }

    @Override // X.C1D1Z
    public final void LJIILLIIL() {
        C1D0T c1d0t;
        if (((C2253221D0z) this.f.getValue()).LIZ && (c1d0t = (C1D0T) this.e.getValue()) != null) {
            c1d0t.LLILZLL();
        }
    }

    @Override // X.C1D1Z
    public final View LJJI() {
        C1D0T c1d0t = (C1D0T) this.e.getValue();
        if (c1d0t != null) {
            return c1d0t.LLJJIII();
        }
        return null;
    }

    @Override // X.C1D1Z
    public final boolean LJJJZ() {
        InterfaceC2252991D0c interfaceC2252991D0cLLJI;
        C1D0T c1d0t = (C1D0T) this.e.getValue();
        if (c1d0t != null && (interfaceC2252991D0cLLJI = c1d0t.LLJI()) != null && !interfaceC2252991D0cLLJI.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // X.C1D1Z
    public final int j7() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.C1D1Z
    public final boolean isEmpty() {
        Object value;
        InterfaceC2252991D0c interfaceC2252991D0cLLJI;
        MutableLiveData mutableLiveDataLJJJI;
        C1D0T c1d0t = (C1D0T) this.e.getValue();
        if (c1d0t != null && (interfaceC2252991D0cLLJI = c1d0t.LLJI()) != null && (mutableLiveDataLJJJI = interfaceC2252991D0cLLJI.LJJJI()) != null) {
            value = mutableLiveDataLJJJI.getValue();
        } else {
            value = null;
        }
        if (value != SocialTabStatus.NORMAL) {
            return true;
        }
        return false;
    }

    @Override // X.C1D1Z
    public final void l7(User user) {
        C2253121D0p c2253121D0p = this.a;
        if (user == null) {
            c2253121D0p.getClass();
        } else {
            c2253121D0p.LJIIIIZZ = user;
        }
    }

    @Override // X.C1D1Z
    public final void p7(boolean z) {
        EventBusWrapper.post(new C10QY(z));
    }

    public SocialTabProfileComponentCompat(C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = socialTabContext;
        this.c = AFLambdaS345S0000000_47.get$arr$(96);
        this.d = new MutableLiveData<>();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 120));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 119));
    }

    @Override // X.C1D0X
    public final void LJJIJLIJ(LifecycleOwner owner, Observer<SocialTabVisibleState> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.observe(owner, observer);
    }

    @Override // X.C1D1Z
    public final void n7(C10P5 c10p5, Function0 previewGetter) {
        Intrinsics.checkNotNullParameter(previewGetter, "previewGetter");
        this.b = c10p5;
        this.c = previewGetter;
    }

    @Override // X.C1D1Z
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        SocialTabVisibleState.VisibleChangeType visibleChangeType;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        MutableLiveData<SocialTabVisibleState> mutableLiveData = this.d;
        int i = C19281110Oo.LIZ[changeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    visibleChangeType = SocialTabVisibleState.VisibleChangeType.PARENT_PAGE_CHANGE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                visibleChangeType = SocialTabVisibleState.VisibleChangeType.PARENT_SWITCH_CHANGE;
            }
        } else {
            visibleChangeType = SocialTabVisibleState.VisibleChangeType.TAB_SWITCH_CHANGE;
        }
        mutableLiveData.setValue(new SocialTabVisibleState(z, visibleChangeType));
    }
}
