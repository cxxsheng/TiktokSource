package com.ss.android.ugc.aweme.familiar.widget;

import X.C0M4G;
import X.C0WV9;
import X.C20611015eD;
import X.C20611215eF;
import X.C21626919dg;
import X.InterpolatorC699100RNp;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CornerExtensionsOperationsPopupWindow extends PopupWindow {
    public final Context LIZ;
    public View LIZIZ;
    public final LayoutInflater LIZJ;
    public final int[] LIZLLL;
    public SimpleDoubleBallDialog LJ;
    public final Lazy LJFF;
    public final InterpolatorC699100RNp LJI;
    public final InterpolatorC699100RNp LJII;
    public List<C20611215eF> LJIIIIZZ;
    public Function1<? super C20611215eF, Unit> LJIIIZ;
    public Function1<? super List<C20611215eF>, Unit> LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final int LJIILIIL;
    public int LJIILJJIL;
    public C20611015eD LJIILL;
    public final C21626919dg LJIILLIIL;
    public boolean LJIIZILJ;

    static {
        new Object() { // from class: X.15eG
        };
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        ViewGroup viewGroup;
        LIZIZ(false);
        Activity activityLIZ = C0WV9.LIZ(this.LIZ);
        if (activityLIZ != null && (viewGroup = (ViewGroup) activityLIZ.findViewById(R.id.content)) != null) {
            View view = this.LIZIZ;
            if (view != null && viewGroup.indexOfChild(view) != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            this.LIZIZ = null;
        }
    }

    public static void LIZ(CornerExtensionsOperationsPopupWindow cornerExtensionsOperationsPopupWindow) {
        super.dismiss();
    }

    public final void LIZIZ(final boolean z) {
        float f;
        float f2;
        long j;
        InterpolatorC699100RNp interpolatorC699100RNp;
        if (this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            j = 250;
        } else {
            f = 1.0f;
            f2 = 0.0f;
            j = 300;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, this.LIZLLL[0] + FunctoolsKt.LIZJ(this.LJIILL.LJ), f2 + FunctoolsKt.LIZJ(this.LJIILL.LJFF));
        if (z) {
            interpolatorC699100RNp = this.LJI;
        } else {
            interpolatorC699100RNp = this.LJII;
        }
        TimonTransmit.android_view_View_postDelayed(getContentView(), new Runnable() { // from class: X.0xco
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CornerExtensionsOperationsPopupWindow cornerExtensionsOperationsPopupWindow = this.a;
                cornerExtensionsOperationsPopupWindow.LJIIJJI = false;
                cornerExtensionsOperationsPopupWindow.getContentView().clearAnimation();
                if (!z) {
                    CornerExtensionsOperationsPopupWindow cornerExtensionsOperationsPopupWindow2 = this.a;
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        CornerExtensionsOperationsPopupWindow.LIZ(cornerExtensionsOperationsPopupWindow2);
                        return;
                    }
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZ(cornerExtensionsOperationsPopupWindow2);
                    }
                    CornerExtensionsOperationsPopupWindow.LIZ(cornerExtensionsOperationsPopupWindow2);
                }
            }
        }, j);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(j);
        animationSet.setInterpolator(interpolatorC699100RNp);
        getContentView().startAnimation(animationSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.util.List<X.C20611215eF> r7) {
        /*
            r6 = this;
            r4 = 0
            if (r7 == 0) goto L6a
            java.util.List r3 = kotlin.collections.CollectionsKt.toMutableList(r7)
        L7:
            r5 = 1
            if (r3 == 0) goto L2f
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L29
            android.content.Context r0 = r6.LIZ
            boolean r0 = X.C0HHR.LIZIZ(r0)
            if (r0 == 0) goto L67
            X.15eF r2 = new X.15eF
            android.content.Context r1 = r6.LIZ
            r0 = 2131846256(0x7f116470, float:1.9325956E38)
            java.lang.String r0 = r1.getString(r0)
            r2.<init>(r0)
            r3.add(r2)
        L29:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L3e
        L2f:
            java.util.List<X.15eF> r0 = r6.LJIIIIZZ
            if (r0 == 0) goto L39
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3e
        L39:
            r6.LJIIZILJ = r5
            r6.LJIIIIZZ = r3
            return
        L3e:
            java.util.List<X.15eF> r0 = r6.LJIIIIZZ
            if (r0 == 0) goto L63
            int r0 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L4a:
            if (r3 == 0) goto L54
            int r0 = r3.size()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L54:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r0 == 0) goto L65
            java.util.List<X.15eF> r0 = r6.LJIIIIZZ
            if (r0 == 0) goto L65
            boolean r5 = r0.equals(r3)
            goto L39
        L63:
            r1 = r4
            goto L4a
        L65:
            r5 = 0
            goto L39
        L67:
            if (r3 == 0) goto L2f
            goto L29
        L6a:
            r3 = r4
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow.LIZLLL(java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.Integer] */
    public CornerExtensionsOperationsPopupWindow(Context context) {
        super(LayoutInflater.from(context).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d355c, (ViewGroup) null), -2, -2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = LayoutInflater.from(context);
        this.LIZLLL = new int[2];
        this.LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<View>() { // from class: com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow$arrowView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), com.ss.android.ugc.aweme.R.id.h4x);
            }
        });
        this.LJI = new InterpolatorC699100RNp(0.3f, 1.0f, 0.7f, 1.0f);
        this.LJII = new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f);
        this.LJIIL = true;
        this.LJIILIIL = UnitUtils.dp2px(11);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(UnitUtils.dp2px(12));
        }
        this.LJIILJJIL = ((Number) callScope.getCallResult().value).intValue();
        this.LJIILL = new C20611015eD(0);
        setOutsideTouchable(true);
        setFocusable(true);
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.LJIILLIIL = C0M4G.LIZ((FragmentActivity) context);
        }
        this.LJIIZILJ = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0052 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final android.view.View r15) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow.LIZJ(android.view.View):void");
    }
}
