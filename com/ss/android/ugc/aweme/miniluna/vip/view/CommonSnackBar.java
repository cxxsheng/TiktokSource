package com.ss.android.ugc.aweme.miniluna.vip.view;

import X.C1098904Bk;
import X.C1885650z3o;
import X.C1900440zRf;
import X.C1B01;
import X.C1B06;
import X.C1B09;
import X.C1B0D;
import X.C2193951An0;
import X.InterpolatorC299830BiM;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.vip.view.CommonSnackBar;
import com.ss.android.ugc.aweme.miniluna.vip.view.Popup;
import com.ss.android.ugc.aweme.ui.AsyncImageView;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CommonSnackBar extends C1B0D {
    public final String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public Function0<Unit> LJIILIIL;
    public boolean LJIILJJIL;
    public final Function0<Unit> LJIILL;
    public final long LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;

    @Override // com.ss.android.ugc.aweme.miniluna.vip.view.Popup
    public final long LIZ() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.view.Popup
    public final int LIZJ() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.view.Popup
    public final int LIZLLL() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.view.Popup
    public final int LJFF() {
        return this.LJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.view.Popup
    public final int LJII() {
        return this.LJIIZILJ;
    }

    @Override // X.C1B0D
    public final int LJIIJJI() {
        return this.LJIJJ;
    }

    @Override // X.C1B0D
    public final int LJIIL() {
        return this.LJIJJLI;
    }

    @Override // X.C1B0D
    public final int LJIILIIL() {
        return this.LJIL;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.view.Popup
    public final Animator LJIIIZ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJI(), (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC299830BiM(6));
        objectAnimatorOfFloat.setDuration(200L);
        return objectAnimatorOfFloat;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.view.Popup
    public final C1885650z3o LJIIJ() {
        Context applicationContext;
        Pair pair;
        Object first;
        Object second;
        Drawable drawableLJ;
        AsyncImageView asyncImageView;
        EnsureManager.ensureNotNull(this.LJII, "必须为SnackBar指定容器");
        ViewGroup viewGroup = this.LJII;
        if (viewGroup == null || (applicationContext = viewGroup.getContext()) == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        C1885650z3o c1885650z3o = new C1885650z3o(applicationContext);
        if (!TextUtils.isEmpty(null) && (first = (pair = TuplesKt.to(null, 0)).getFirst()) != null && (second = pair.getSecond()) != null) {
            int iIntValue = ((Number) second).intValue();
            String url = (String) first;
            Intrinsics.checkNotNullParameter(url, "url");
            if (iIntValue != 0 && (drawableLJ = C1900440zRf.LJ(iIntValue)) != null && (asyncImageView = c1885650z3o.b) != null) {
                asyncImageView.setPlaceHolderImage(drawableLJ);
            }
            AsyncImageView asyncImageView2 = c1885650z3o.b;
            if (asyncImageView2 != null) {
                asyncImageView2.setImageURI(url);
            }
            AsyncImageView asyncImageView3 = c1885650z3o.b;
            if (asyncImageView3 != null) {
                C1900440zRf.LJII(asyncImageView3);
            }
            FrameLayout frameLayout = c1885650z3o.a;
            if (frameLayout != null) {
                C1900440zRf.LJII(frameLayout);
            }
        }
        String iconFont = this.LJIIJ;
        boolean z = this.LJIILJJIL;
        Intrinsics.checkNotNullParameter(iconFont, "iconFont");
        DuxTextView duxTextView = c1885650z3o.c;
        if (duxTextView != null) {
            duxTextView.setText(iconFont);
        }
        DuxTextView duxTextView2 = c1885650z3o.c;
        if (duxTextView2 != null) {
            duxTextView2.setSingleLine(z);
        }
        if (!TextUtils.isEmpty(this.LJIIJJI)) {
            String str = this.LJIIJJI;
            if (str != null) {
                c1885650z3o.setActionText(str);
            }
            c1885650z3o.setActionTextColor(this.LJIIL);
            Function0<Unit> function0 = this.LJIILIIL;
            if (function0 == null) {
                function0 = this.LJIILL;
            }
            c1885650z3o.setActionClickListener(function0);
        }
        c1885650z3o.setOnFlingDownListener(new ALambdaS877S0100000_46(this, 859));
        c1885650z3o.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1AmV
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                CommonSnackBar commonSnackBar = this.a;
                C1B01 c1b01 = C1B01.LIZIZ;
                commonSnackBar.LJIILJJIL(C1B01.LJFF);
            }
        });
        C1B06 c1b06 = this.LJI;
        C1B09 c1b09 = new C1B09() { // from class: X.1AmQ
            @Override // X.C1B09
            public final void LIZJ(Popup popup) {
                Intrinsics.checkNotNullParameter(popup, "popup");
            }

            @Override // X.C1B09
            public final void LIZLLL(Popup popup) {
                Intrinsics.checkNotNullParameter(popup, "popup");
            }

            @Override // X.C1B09
            public final void LJII(Popup popup) {
                Intrinsics.checkNotNullParameter(popup, "popup");
                popup.LJI().setAlpha(0.0f);
            }

            @Override // X.C1B09
            public final void LIZIZ(Popup popup, C1B0G c1b0g) {
                Intrinsics.checkNotNullParameter(popup, "popup");
            }

            @Override // X.C1B09
            public final void LJ(Popup popup, boolean z2) {
                Intrinsics.checkNotNullParameter(popup, "popup");
            }

            @Override // X.C1B09
            public final void LIZ(Popup popup, C1B01 dismissReason) {
                Intrinsics.checkNotNullParameter(popup, "popup");
                Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
            }

            @Override // X.C1B09
            public final void LJFF(Popup popup, C1B01 dismissReason) {
                Intrinsics.checkNotNullParameter(popup, "popup");
                Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
            }

            @Override // X.C1B09
            public final void LJI(Popup popup, C1B01 dismissReason) {
                Intrinsics.checkNotNullParameter(popup, "popup");
                Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
            }
        };
        c1b06.getClass();
        c1b06.LIZ.add(c1b09);
        return c1885650z3o;
    }

    public final void LJIILJJIL(C1B01 dismissReason) {
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        C2193951An0 c2193951An0 = C2193951An0.LJ;
        if (c2193951An0 != null) {
            c2193951An0.LIZ(this, dismissReason);
        }
    }

    public CommonSnackBar(String purchaseId) {
        Intrinsics.checkNotNullParameter(purchaseId, "purchaseId");
        this.LJIIIZ = purchaseId;
        this.LJIIJ = "";
        this.LJIIL = C1900440zRf.LIZ(R.color.__res_0x7f0608b1, null);
        this.LJIILL = new ALambdaS877S0100000_46(this, 860);
        this.LJIILLIIL = -1L;
        this.LJIIZILJ = -1;
        this.LJIJ = -2;
        this.LJIJI = 80;
        this.LJIJJ = C1098904Bk.LIZIZ(24);
        this.LJIJJLI = C1098904Bk.LIZIZ(16);
        this.LJIL = C1098904Bk.LIZIZ(16);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.view.Popup
    public final Animator LJIIIIZZ(boolean z) {
        float fLIZIZ;
        float fLIZIZ2;
        AnimatorSet animatorSet = new AnimatorSet();
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            fLIZIZ2 = C1098904Bk.LIZIZ(24);
            fLIZIZ = 0.0f;
            f2 = 1.0f;
            f = 0.0f;
        } else {
            fLIZIZ = C1098904Bk.LIZIZ(24);
            fLIZIZ2 = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJI(), (Property<View, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC299830BiM(6));
        objectAnimatorOfFloat.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(LJI(), (Property<View, Float>) View.TRANSLATION_Y, fLIZIZ2, fLIZIZ);
        objectAnimatorOfFloat2.setInterpolator(new InterpolatorC299830BiM(6));
        objectAnimatorOfFloat2.setDuration(400L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }
}
