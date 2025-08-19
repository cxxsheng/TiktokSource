package com.ss.android.ugc.aweme.homepage.tab.ui.bottom;

import X.C1383480lzr;
import X.C1BNM;
import X.C1FJ4;
import X.C2307911FFi;
import X.C2308821FIv;
import X.InterfaceC2308791FIs;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.DefaultTextContentView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DefaultTextContentView implements InterfaceC2308791FIs {
    public final BottomTabDelegate LIZ;
    public final View LIZIZ;
    public final DuxTextView LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC2308791FIs
    public final void LJII(int i) {
    }

    @Override // X.InterfaceC2308791FIs
    public final TextView getTabTitle() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJIIIZ(float f) {
        this.LIZJ.setAlpha(f);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJI(float f) {
        DuxTextView duxTextView = this.LIZJ;
        Intrinsics.checkNotNull(duxTextView, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
        duxTextView.setAlphaMax(f);
    }

    @Override // X.InterfaceC2308791FIs
    public final void updateStyle(int i) {
        if (i == 0) {
            DuxTextView duxTextView = this.LIZJ;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = this.LIZJ;
        if (duxTextView2 == null) {
            return;
        }
        duxTextView2.setVisibility(8);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJFF(boolean z, boolean z2) {
        this.LIZJ.setAlpha(C2308821FIv.LIZ(z, z2));
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJIIJ(float f, C2307911FFi avatarType) {
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        this.LIZIZ.setAlpha(f);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJIIIIZZ(boolean z, C2307911FFi avatarType) {
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        if (z) {
            this.LIZIZ.setVisibility(0);
        } else {
            this.LIZIZ.setVisibility(4);
        }
    }

    public DefaultTextContentView(BottomTabDelegate bottomTabDelegate, View defaultContentRootView) {
        Intrinsics.checkNotNullParameter(bottomTabDelegate, "bottomTabDelegate");
        Intrinsics.checkNotNullParameter(defaultContentRootView, "defaultContentRootView");
        this.LIZ = bottomTabDelegate;
        this.LIZIZ = defaultContentRootView;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(346));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(defaultContentRootView, R.id._0we_res_0x7f0aaefe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxTextView view = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZJ = view;
        C1FJ4.LIZ.v3(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJ(int i, boolean z, boolean z2) {
        this.LIZJ.setTextColor(i);
        ((IHomePageTabConfigApi) this.LIZLLL.getValue()).LJFF();
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJIIJJI(final String str, boolean z, boolean z2) {
        Integer num;
        if (!TextUtils.isEmpty(this.LIZJ.getText()) && TextUtils.equals(this.LIZJ.getText(), str) && this.LIZ.I == 0) {
            return;
        }
        if (!z2) {
            this.LIZ.LJJJJJL(0);
        }
        C1BNM c1bnm = this.LIZ.M;
        if (c1bnm != null && (num = c1bnm.LJIIIZ) != null && num.intValue() == 1) {
            if (!Intrinsics.areEqual(this.LIZJ.getText(), c1bnm.LJFF)) {
                this.LIZJ.setText(c1bnm.LJFF);
                this.LIZJ.setContentDescription(this.LIZ.a.getResources().getString(R.string.__res_0x7f111ee9, c1bnm.LJFF));
                return;
            }
            return;
        }
        if (!z) {
            this.LIZJ.setText(str);
            this.LIZJ.setContentDescription(this.LIZ.a.getResources().getString(R.string.__res_0x7f111ee9, str));
        } else {
            final float alpha = this.LIZJ.getAlpha();
            this.LIZJ.animate().alpha(0.1f).setDuration(400L).setInterpolator(new C1383480lzr()).withEndAction(new Runnable() { // from class: X.0hsH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.setText(str);
                    DefaultTextContentView defaultTextContentView = this.a;
                    defaultTextContentView.LIZJ.setContentDescription(defaultTextContentView.LIZ.a.getResources().getString(R.string.__res_0x7f111ee9, str));
                    this.a.LIZJ.animate().alpha(alpha).setDuration(400L).setInterpolator(new C1383480lzr()).start();
                }
            }).start();
        }
    }
}
