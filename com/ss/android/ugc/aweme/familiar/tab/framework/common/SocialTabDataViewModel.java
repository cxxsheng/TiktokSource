package com.ss.android.ugc.aweme.familiar.tab.framework.common;

import X.C1D11;
import X.C2253121D0p;
import X.C509240JrL;
import X.InterfaceC2252991D0c;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialTabDataViewModel extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public final C2253121D0p a;
    public final C1D11 b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final MutableLiveData<List<Object>> f;
    public final MutableLiveData<SocialTabStatus> g;
    public final LiveData<SocialTabLoadMoreStatus> h;

    public final InterfaceC2252991D0c Yk1() {
        return (InterfaceC2252991D0c) this.c.getValue();
    }

    public SocialTabDataViewModel(C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = socialTabContext;
        this.b = socialTabContext.LJFF;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 118));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 116));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 117));
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = Yk1().Zh();
        Yk1().getDataList().observe(socialTabContext.LIZLLL, new C509240JrL(new ALambdaS907S0100000_23(this, 370)));
        Yk1().LJJJI().observe(socialTabContext.LIZLLL, new C509240JrL(new ALambdaS932S0100000_48(this, 105)));
    }
}
