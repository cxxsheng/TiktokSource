package com.ss.android.ugc.aweme.storytab.ui;

import X.C19379410l3;
import X.C1D0I;
import X.C1D19;
import X.C2253121D0p;
import X.C512530Jwe;
import X.InterfaceC2253001D0d;
import X.InterfaceC2253021D0f;
import X.InterfaceC2253101D0n;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabFooterAddMateClientLogicEnableSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class DefaultFooter implements C1D19 {
    public final C2253121D0p LIZ;
    public final boolean LIZIZ;
    public final Lazy LIZJ;
    public final MutableLiveData<String> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // X.C1D19
    public final Integer LIZJ() {
        return null;
    }

    @Override // X.C1D19
    public final MutableLiveData LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.C1D19
    public final InterfaceC2253021D0f LIZ() {
        if (this.LIZIZ) {
            return new InterfaceC2253021D0f() { // from class: X.1D0e
                @Override // X.InterfaceC2253021D0f
                public final C19379310l2 LIZ(ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return (C19379310l2) ((C19379410l3) this.LIZ.LJ.getValue()).LIZ(parent);
                }

                @Override // X.InterfaceC2253021D0f
                public final void LIZIZ(View emptyView) {
                    Intrinsics.checkNotNullParameter(emptyView, "emptyView");
                    this.LIZ.LJ.getValue().getClass();
                }
            };
        }
        return null;
    }

    @Override // X.C1D19
    public final Integer LIZLLL() {
        if (this.LIZ.LIZIZ) {
            return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return null;
    }

    public DefaultFooter(C2253121D0p socialTabContext) {
        boolean z;
        String strLJJZZI;
        LiveData<C1D0I> data;
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.LIZ = socialTabContext;
        if (((Boolean) StoryTabFooterAddMateClientLogicEnableSettings.LIZ.getValue()).booleanValue() && !socialTabContext.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 570));
        this.LIZJ = lazy;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        InterfaceC2253101D0n interfaceC2253101D0n = (InterfaceC2253101D0n) lazy.getValue();
        if (interfaceC2253101D0n != null) {
            strLJJZZI = interfaceC2253101D0n.LJJZZI(false, false, false);
        } else {
            strLJJZZI = null;
        }
        mutableLiveData.setValue(strLJJZZI);
        this.LIZLLL = mutableLiveData;
        Object objInvoke = socialTabContext.LJI.invoke(InterfaceC2253001D0d.class);
        InterfaceC2253001D0d interfaceC2253001D0d = (InterfaceC2253001D0d) (objInvoke instanceof InterfaceC2253001D0d ? objInvoke : null);
        if (interfaceC2253001D0d != null && (data = interfaceC2253001D0d.getData()) != null) {
            data.observe(socialTabContext.LIZLLL, new C512530Jwe(new ALambdaS932S0100000_48(this, 465)));
        }
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 569));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 572));
    }

    public static void LJ(DefaultFooter defaultFooter, String str) {
        if (defaultFooter.LIZIZ) {
            C19379410l3 c19379410l3 = (C19379410l3) defaultFooter.LJ.getValue();
            c19379410l3.LIZIZ.LIZ = str;
            c19379410l3.LIZLLL();
            C19379410l3 c19379410l32 = (C19379410l3) defaultFooter.LJ.getValue();
            c19379410l32.LIZJ = false;
            c19379410l32.LIZLLL();
            return;
        }
        defaultFooter.LIZLLL.setValue(str);
    }
}
