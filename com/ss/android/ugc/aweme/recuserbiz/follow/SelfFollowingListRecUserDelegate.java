package com.ss.android.ugc.aweme.recuserbiz.follow;

import X.C104Q;
import X.C10DW;
import X.C192304105b;
import X.C192307105e;
import X.C19471010zp;
import X.C2014907o8;
import X.C2121408Cr;
import X.C783620Uhp;
import X.InterfaceC192314105l;
import X.InterfaceC19329010cv;
import X.InterfaceC194750111d;
import android.util.Size;
import android.util.TypedValue;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.recuserbiz.follow.SelfFollowingListRecUserDelegate;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class SelfFollowingListRecUserDelegate implements InterfaceC194750111d {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL;
    public final Size LJ;
    public final InterfaceC192314105l LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC194750111d
    public final void refresh() {
        this.LIZ = false;
        this.LIZIZ = false;
        C2014907o8.LIZ(false, this.LJFF, false, this.LIZLLL);
        ((InterfaceC19329010cv) this.LJII.getValue()).LJIIIIZZ(new C104Q() { // from class: X.105i
            @Override // X.C104Q
            public final void LIZIZ() {
            }

            @Override // X.C104Q
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C104Q
            public final void LIZJ(boolean z) {
                if (z) {
                    SelfFollowingListRecUserDelegate selfFollowingListRecUserDelegate = this.LIZ;
                    if (selfFollowingListRecUserDelegate.LIZ) {
                        selfFollowingListRecUserDelegate.LIZ = false;
                        C2014907o8.LIZ(false, selfFollowingListRecUserDelegate.LJFF, true, selfFollowingListRecUserDelegate.LIZLLL);
                        return;
                    }
                    return;
                }
                SelfFollowingListRecUserDelegate selfFollowingListRecUserDelegate2 = this.LIZ;
                selfFollowingListRecUserDelegate2.LJFF.LIZJ(((InterfaceC19329010cv) selfFollowingListRecUserDelegate2.LJII.getValue()).adapter(), null);
                SelfFollowingListRecUserDelegate selfFollowingListRecUserDelegate3 = this.LIZ;
                if (!selfFollowingListRecUserDelegate3.LIZIZ) {
                    return;
                }
                selfFollowingListRecUserDelegate3.LIZIZ();
            }
        }, false, false);
    }

    public final void LIZIZ() {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        if (!this.LIZJ) {
            this.LIZJ = true;
            C19471010zp.LIZIZ.LJIJ();
        }
        TimonTransmit.android_view_View_post(this.LJFF.getView(), new Runnable() { // from class: X.105j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF.getView().setVisibility(0);
                SelfFollowingListRecUserDelegate selfFollowingListRecUserDelegate = this.a;
                C2014907o8.LIZ(true, selfFollowingListRecUserDelegate.LJFF, true, selfFollowingListRecUserDelegate.LIZLLL);
            }
        });
    }

    @Override // X.InterfaceC194750111d
    public final void setVisibility(int i) {
        if (this.LIZ) {
            this.LJFF.getView().setVisibility(i);
        }
    }

    @Override // X.InterfaceC194750111d
    public final void LIZ(boolean z) {
        this.LIZIZ = z;
        if (z && !((InterfaceC19329010cv) this.LJII.getValue()).isDataEmpty()) {
            LIZIZ();
        }
    }

    public SelfFollowingListRecUserDelegate(C2121408Cr param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 236, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Size size = new Size(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 145, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 195, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.LJ = size;
        C10DW c10dwLIZLLL = RelationService.INSTANCE.recUserService().LIZLLL(param.LIZ, new C192304105b(size.getWidth(), "following", false, 0, null, new C783620Uhp(true, new Pair(1, Float.valueOf(13.0f)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(param.LIZ, R.color.__res_0x7f060198), false, null, 24), new C192307105e(true, new ALambdaS869S0100000_38(this, 696), 2), 28));
        c10dwLIZLLL.getView();
        param.LIZIZ.addView(c10dwLIZLLL);
        ViewGroup.LayoutParams layoutParams = c10dwLIZLLL.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10dwLIZLLL, marginLayoutParams);
        this.LJFF = c10dwLIZLLL;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, param, 108));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(param, this, 109));
    }
}
