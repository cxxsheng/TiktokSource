package com.ss.android.ugc.aweme.bigcard;

import X.InterfaceC19352610gj;
import X.InterfaceC19364210ib;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes49.dex */
public final class UIParam implements InterfaceC19364210ib {
    public static final int LJIJ;
    public static final int LJIJI;
    public final Context LIZ;
    public final InterfaceC19352610gj LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final int LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public static final int LJIIZILJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 29, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    @Override // X.InterfaceC19364210ib
    public final int LIZ() {
        return ((Number) this.LJ.getValue()).intValue();
    }

    public final int LIZIZ() {
        return ((Number) this.LJIILJJIL.getValue()).intValue();
    }

    public final int LIZJ() {
        return ((Number) this.LJI.getValue()).intValue();
    }

    public final int LIZLLL() {
        return ((Number) this.LJIILLIIL.getValue()).intValue();
    }

    public final int LJ() {
        return ((Number) this.LJIILIIL.getValue()).intValue();
    }

    public final int LJFF() {
        return ((Number) this.LJIIL.getValue()).intValue();
    }

    public final int LJI() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    @Override // X.InterfaceC19364210ib
    public final int getCardHeight() {
        return ((Number) this.LIZLLL.getValue()).intValue();
    }

    @Override // X.InterfaceC19364210ib
    public final int getCardWidth() {
        return ((Number) this.LIZJ.getValue()).intValue();
    }

    public final boolean LJII() {
        if (((Number) this.LJIIIZ.getValue()).intValue() < LIZJ() * 0.7d) {
            return true;
        }
        return false;
    }

    static {
        float f = 20;
        LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LJIIIIZZ(String str) {
        RelationLog.i("rec_user_big_card_ui_param", str);
    }

    public UIParam(Context context, InterfaceC19352610gj helper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ = context;
        this.LIZIZ = helper;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 89));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 87));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 88));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 94));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 86));
        this.LJII = UIUtils.getScreenWidth(context);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 91));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 104));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 106));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 105));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 93));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 92));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 84));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 85));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 90));
    }
}
