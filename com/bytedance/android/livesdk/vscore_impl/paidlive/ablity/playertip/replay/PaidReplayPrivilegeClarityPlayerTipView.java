package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.replay;

import X.C07NN;
import X.C07U0;
import X.C1911507Ty;
import X.C1912407Uh;
import X.C1915807Vp;
import X.C945200aax;
import X.InterfaceC1910507To;
import X.InterfaceC1910707Tq;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public final class PaidReplayPrivilegeClarityPlayerTipView implements C07U0 {
    public final IPaidSceneScope a;
    public final Lazy b;
    public View c;
    public TextView d;
    public View e;
    public TextView f;
    public boolean g;
    public C1912407Uh h;
    public CompositeDisposable i;

    @Override // X.C07VH
    public final void onStart() {
    }

    public final InterfaceC1910707Tq LIZ() {
        return (InterfaceC1910707Tq) C07NN.LIZIZ(this.a).Kg(InterfaceC1910707Tq.class);
    }

    @Override // X.C07VH
    public final void onStop() {
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.i = null;
    }

    @Override // X.C07U0
    public final View getView() {
        if (this.d == null || this.e == null) {
            LIZIZ();
        }
        return (View) this.b.getValue();
    }

    @Override // X.C07U0
    public final void ji0() {
        InterfaceC1910707Tq interfaceC1910707TqLIZ = LIZ();
        if (interfaceC1910707TqLIZ != null) {
            interfaceC1910707TqLIZ.S5(false);
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setText("");
        }
        View view = this.c;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView2);
        }
        View view2 = this.e;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        InterfaceC1910507To interfaceC1910507ToLJI = C1915807Vp.LJI(this.a);
        if (interfaceC1910507ToLJI != null) {
            interfaceC1910507ToLJI.Qn();
        }
        this.g = false;
    }

    public final void LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Observable<Object> observableThrottleFirst;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.i = new CompositeDisposable();
        View view = (View) this.b.getValue();
        TextView textView2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewGroup.LayoutParams(-2, UtilityKotlinExtentionsKt.LJIIJ(29)));
        }
        View view2 = (View) this.b.getValue();
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s0c);
        } else {
            textView = null;
        }
        this.d = textView;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
        View view3 = (View) this.b.getValue();
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.sz__res_0x7f0a7d16);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (observableThrottleFirst = new C945200aax(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).throttleFirst(500L, TimeUnit.MILLISECONDS)) != null && (disposableSubscribe = observableThrottleFirst.subscribe(new AConsumerS91S0100000_3(this, 603))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.i);
        }
        View view4 = (View) this.b.getValue();
        if (view4 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.sz__res_0x7f0a7d17);
        }
        this.f = textView2;
        View view5 = this.e;
        if (view5 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view5);
        }
    }

    @Override // X.C07U0
    public final void JP(C1912407Uh c1912407Uh) {
        this.h = c1912407Uh;
    }

    public PaidReplayPrivilegeClarityPlayerTipView(IPaidSceneScope attachScene) {
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.a = attachScene;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 421));
    }

    @Override // X.C07U0
    public final void fC0(boolean z) {
        InterfaceC1910507To interfaceC1910507ToLJI;
        String str;
        if (this.d == null || this.e == null) {
            LIZIZ();
        }
        View view = this.c;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        TextView textView = this.f;
        if (textView != null) {
            C1912407Uh c1912407Uh = this.h;
            if (c1912407Uh != null) {
                str = c1912407Uh.LIZIZ;
            } else {
                str = null;
            }
            textView.setText(str);
        }
        InterfaceC1910707Tq interfaceC1910707TqLIZ = LIZ();
        if (interfaceC1910707TqLIZ != null) {
            interfaceC1910707TqLIZ.Xb(this);
        }
        InterfaceC1910707Tq interfaceC1910707TqLIZ2 = LIZ();
        if (interfaceC1910707TqLIZ2 != null) {
            interfaceC1910707TqLIZ2.S5(true);
        }
        if (z && (interfaceC1910507ToLJI = C1915807Vp.LJI(this.a)) != null) {
            interfaceC1910507ToLJI.SG();
        }
        this.g = true;
    }

    @Override // X.C07U0
    public final void mf(long j) {
        C07U0 c07u0O2;
        InterfaceC1910707Tq interfaceC1910707TqLIZ;
        C1912407Uh c1912407Uh = this.h;
        if (c1912407Uh != null) {
            if (j > 0) {
                String strLIZJ = C1911507Ty.LIZJ(j * 1000);
                TextView textView = this.d;
                if (textView != null) {
                    textView.setText(String.valueOf(StringsKt__StringsJVMKt.replace$default(c1912407Uh.LIZ, "%time%", strLIZJ, false, 4, (Object) null)));
                }
                TextView textView2 = this.d;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView2);
                }
                View view = this.e;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
                View view2 = this.c;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view2);
                }
            } else {
                TextView textView3 = this.d;
                if (textView3 != null) {
                    textView3.setText("");
                }
                TextView textView4 = this.d;
                if (textView4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView4);
                }
                View view3 = this.e;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view3);
                }
                View view4 = this.c;
                if (view4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view4);
                }
            }
        }
        InterfaceC1910707Tq interfaceC1910707TqLIZ2 = LIZ();
        if (interfaceC1910707TqLIZ2 != null) {
            c07u0O2 = interfaceC1910707TqLIZ2.O2();
        } else {
            c07u0O2 = null;
        }
        if (!Intrinsics.areEqual(c07u0O2, this) && (interfaceC1910707TqLIZ = LIZ()) != null) {
            interfaceC1910707TqLIZ.Xb(this);
        }
        InterfaceC1910707Tq interfaceC1910707TqLIZ3 = LIZ();
        if (interfaceC1910707TqLIZ3 != null) {
            interfaceC1910707TqLIZ3.S5(true);
        }
    }
}
