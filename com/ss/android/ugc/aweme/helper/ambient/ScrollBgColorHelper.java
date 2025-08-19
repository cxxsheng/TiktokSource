package com.ss.android.ugc.aweme.helper.ambient;

import X.AbstractC1177540gdh;
import X.C0Z8X;
import X.C0ZDS;
import X.C1163660gHJ;
import X.C1170870gSw;
import X.C1176600gcB;
import X.C1176900gcf;
import X.C1177310gdK;
import X.C1177350gdO;
import X.C1177360gdP;
import X.C1177600gdn;
import X.C1185720gqt;
import X.InterfaceC1177380gdR;
import X.InterfaceC1177850geC;
import X.InterfaceC1177890geG;
import android.animation.TypeEvaluator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FloatingBgColor;
import com.ss.android.ugc.aweme.discover.ui.SearchTabTextView;
import com.ss.android.ugc.aweme.helper.ambient.appbar.GuideSearchAmbientHelper;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.widget.SearchTabWithTagView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class ScrollBgColorHelper extends AbstractC1177540gdh<C1177350gdO> {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10354t = 0;
    public WeakReference<InterfaceC1177850geC> j;
    public WeakReference<InterfaceC1177850geC> k;
    public WeakReference<InterfaceC1177850geC> l;

    /* renamed from: m, reason: collision with root package name */
    public FloatingBgColor f10355m;
    public WeakReference<LinearLayout> n;
    public int o = -1;
    public boolean p = true;
    public final Set<InterfaceC1177380gdR> q = new LinkedHashSet();
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(381));
    public final C1177360gdP s = new InterfaceC1177890geG() { // from class: X.0gdP
        @Override // X.InterfaceC1177890geG
        public final C1177870geE LIZ(float f) {
            int height;
            int height2;
            float height3;
            this.LIZ.ol1();
            ImageView imageViewNl1 = this.LIZ.nl1();
            if (imageViewNl1 != null) {
                height = imageViewNl1.getHeight();
            } else {
                height = 0;
            }
            ImageView imageViewMl1 = this.LIZ.ml1();
            if (imageViewMl1 != null) {
                height2 = imageViewMl1.getHeight();
            } else {
                height2 = 0;
            }
            int i = height + height2;
            ImageView imageViewLl1 = this.LIZ.ll1();
            float f2 = 0.0f;
            if (imageViewLl1 != null) {
                height3 = imageViewLl1.getHeight();
            } else {
                height3 = 0.0f;
            }
            float f3 = (f - i) / height3;
            if (f3 >= 0.0f) {
                if (f3 > 1.0f) {
                    return new C1177870geE(false, 0.0f, 6);
                }
                f2 = f3;
            }
            return new C1177870geE(true, 1 - f2, 4);
        }
    };

    @Override // X.C0ZDP
    public final boolean Gt() {
        return false;
    }

    @Override // X.AbstractC1177540gdh
    public final InterfaceC1177890geG Yk1() {
        return this.s;
    }

    public final C1177310gdK kl1() {
        return (C1177310gdK) this.r.getValue();
    }

    @Override // X.C0ZDP
    public final boolean G10() {
        Context context;
        LinearLayout linearLayout;
        WeakReference<LinearLayout> weakReference = this.n;
        if (weakReference != null && (linearLayout = weakReference.get()) != null) {
            context = linearLayout.getContext();
        } else {
            context = null;
        }
        return !C0Z8X.LIZ(context);
    }

    public final ImageView ll1() {
        View targetView;
        InterfaceC1177850geC interfaceC1177850geC;
        WeakReference<InterfaceC1177850geC> weakReference = this.l;
        if (weakReference != null && (interfaceC1177850geC = weakReference.get()) != null) {
            targetView = interfaceC1177850geC.getTargetView();
        } else {
            targetView = null;
        }
        if (!(targetView instanceof ImageView)) {
            return null;
        }
        return (ImageView) targetView;
    }

    public final ImageView ml1() {
        View targetView;
        InterfaceC1177850geC interfaceC1177850geC;
        WeakReference<InterfaceC1177850geC> weakReference = this.k;
        if (weakReference != null && (interfaceC1177850geC = weakReference.get()) != null) {
            targetView = interfaceC1177850geC.getTargetView();
        } else {
            targetView = null;
        }
        if (!(targetView instanceof ImageView)) {
            return null;
        }
        return (ImageView) targetView;
    }

    public final ImageView nl1() {
        View targetView;
        InterfaceC1177850geC interfaceC1177850geC;
        WeakReference<InterfaceC1177850geC> weakReference = this.j;
        if (weakReference != null && (interfaceC1177850geC = weakReference.get()) != null) {
            targetView = interfaceC1177850geC.getTargetView();
        } else {
            targetView = null;
        }
        if (!(targetView instanceof ImageView)) {
            return null;
        }
        return (ImageView) targetView;
    }

    @Override // X.AbstractC1177540gdh
    public final void il1() {
        FloatingBgColor floatingBgColor = this.f10355m;
        if (floatingBgColor != null) {
            int i = floatingBgColor.screenWidth;
            if (i == 0) {
                i = 375;
            }
            float f = this.e / i;
            ImageView imageViewLl1 = ll1();
            if (imageViewLl1 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLl1, new LinearLayout.LayoutParams(-1, (int) (floatingBgColor.gradientHeight * f)));
            }
            ol1();
        }
    }

    @Override // X.AbstractC1177540gdh
    public final void el1() {
        LinearLayout linearLayout;
        PropertyManager propertyManager;
        super.el1();
        this.o = -1;
        this.p = false;
        C1177310gdK c1177310gdKKl1 = kl1();
        ScrollBgColorHelper scrollBgColorHelper = c1177310gdKKl1.LJJJ;
        if (scrollBgColorHelper != null && (propertyManager = scrollBgColorHelper.h) != null) {
            propertyManager.fl1(c1177310gdKKl1.LJJJI);
            propertyManager.fl1(c1177310gdKKl1.LJJJIL);
            propertyManager.fl1(c1177310gdKKl1.LJJJJ);
            propertyManager.fl1(c1177310gdKKl1.LJJJJI);
            propertyManager.fl1(c1177310gdKKl1.LJJJJIZL);
            propertyManager.fl1(c1177310gdKKl1.LJJJJJ);
            propertyManager.fl1(c1177310gdKKl1.LJJJJJL);
            propertyManager.fl1(c1177310gdKKl1.LJJJJL);
            propertyManager.fl1(c1177310gdKKl1.LJJJJLI);
        }
        WeakReference<LinearLayout> weakReference = this.n;
        if (weakReference != null && (linearLayout = weakReference.get()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        Iterator<InterfaceC1177380gdR> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().onReset();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ol1() {
        /*
            r7 = this;
            X.0gdb r1 = r7.i
            r6 = 0
            if (r1 == 0) goto L3c
            int r0 = r7.o
            int r3 = r1.oh(r6, r0)
        Lb:
            X.0gdb r0 = r7.i
            if (r0 == 0) goto L3a
            int r2 = r0.Zf()
            if (r2 != 0) goto L2d
        L15:
            boolean r0 = r7.p
            if (r0 == 0) goto L2d
            r7.p = r6
            X.0gdb r0 = r7.i
            if (r0 == 0) goto L2d
            com.google.android.material.appbar.AppBarLayout r1 = r0.Pa()
            if (r1 == 0) goto L2d
            X.0gdQ r0 = new X.0gdQ
            r0.<init>()
            r1.addOnLayoutChangeListener(r0)
        L2d:
            android.widget.ImageView r1 = r7.nl1()
            if (r1 == 0) goto L48
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 != 0) goto L3e
            return
        L3a:
            r2 = 0
            goto L15
        L3c:
            r3 = 0
            goto Lb
        L3e:
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            int r3 = r3 + r2
            r0.height = r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
        L48:
            X.0gdb r2 = r7.i
            if (r2 == 0) goto L89
            int r1 = r7.o
            int r0 = r1 + 1
            int r3 = r2.oh(r1, r0)
        L54:
            android.widget.ImageView r5 = r7.ml1()
            if (r5 == 0) goto L82
            com.ss.android.ugc.aweme.discover.model.globaldoodle.FloatingBgColor r4 = r7.f10355m
            r2 = 375(0x177, float:5.25E-43)
            if (r4 == 0) goto L85
            int r0 = r4.screenWidth
            if (r0 != 0) goto L87
        L64:
            int r0 = r7.e
            float r1 = (float) r0
            float r0 = (float) r2
            float r1 = r1 / r0
            float r3 = (float) r3
            if (r4 == 0) goto L83
            int r0 = r4.gradientHeight
        L6e:
            float r0 = (float) r0
            float r0 = r0 * r1
            float r3 = r3 - r0
            if (r4 == 0) goto L75
            int r6 = r4.offset
        L75:
            float r0 = (float) r6
            float r0 = r0 * r1
            float r3 = r3 + r0
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r1 = -1
            int r0 = (int) r3
            r2.<init>(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r2)
        L82:
            return
        L83:
            r0 = 0
            goto L6e
        L85:
            r0 = 375(0x177, float:5.25E-43)
        L87:
            r2 = r0
            goto L64
        L89:
            r3 = 0
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.ScrollBgColorHelper.ol1():void");
    }

    public final WeakReference<InterfaceC1177850geC> jl1(Context context) {
        C1177600gdn c1177600gdn = new C1177600gdn(new ImageView(context));
        gl1(c1177600gdn, false);
        return new WeakReference<>(c1177600gdn);
    }

    @Override // X.C0ZDP
    public final boolean JR(C0ZDS c0zds) {
        Context context;
        String str;
        LinearLayout linearLayout;
        if (!(c0zds instanceof C1177350gdO)) {
            return false;
        }
        WeakReference<LinearLayout> weakReference = this.n;
        if (weakReference != null && (linearLayout = weakReference.get()) != null) {
            context = linearLayout.getContext();
        } else {
            context = null;
        }
        if (C0Z8X.LIZ(context)) {
            str = ((C1177350gdO) c0zds).LIZIZ.darkColor;
        } else {
            str = ((C1177350gdO) c0zds).LIZIZ.lightColor;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v106, types: [X.0gdG] */
    /* JADX WARN: Type inference failed for: r0v107, types: [X.0gdN] */
    /* JADX WARN: Type inference failed for: r0v108, types: [X.0gdL] */
    /* JADX WARN: Type inference failed for: r0v109, types: [X.0gdM] */
    /* JADX WARN: Type inference failed for: r0v118, types: [X.0gdJ] */
    /* JADX WARN: Type inference failed for: r0v95, types: [X.0gcA] */
    /* JADX WARN: Type inference failed for: r0v96, types: [X.0gcD] */
    /* JADX WARN: Type inference failed for: r0v97, types: [X.0gbv] */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.0gcX] */
    /* JADX WARN: Type inference failed for: r1v20, types: [X.0gdH] */
    /* JADX WARN: Type inference failed for: r1v23, types: [X.0gdI] */
    @Override // X.AbstractC1177540gdh
    public final void fl1(C0ZDS c0zds) {
        Context context;
        String str;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Drawable drawable;
        int i;
        Drawable drawable2;
        int i2;
        Activity activity;
        LinearLayout linearLayout3;
        FragmentActivity fragmentActivity;
        C1177350gdO c1177350gdO = (C1177350gdO) c0zds;
        if (c1177350gdO != null) {
            this.f10355m = c1177350gdO.LIZIZ;
            LinearLayout linearLayout4 = c1177350gdO.LIZ;
            if (linearLayout4 != null) {
                this.n = new WeakReference<>(linearLayout4);
                Context context2 = linearLayout4.getContext();
                if (context2 != null) {
                    this.j = jl1(context2);
                    this.k = jl1(context2);
                    this.l = jl1(context2);
                    final C1177310gdK c1177310gdKKl1 = kl1();
                    c1177310gdKKl1.getClass();
                    c1177310gdKKl1.LJIJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGPrimary);
                    c1177310gdKKl1.LJIJJLI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary);
                    c1177310gdKKl1.LJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060156);
                    Integer numLIZJ = C1170870gSw.LIZJ(context2, R.color.TextPrimary);
                    if (numLIZJ != null) {
                        c1177310gdKKl1.LJIL = numLIZJ.intValue();
                    }
                    ContextCompat.getColorStateList(context2, R.color.__res_0x7f060992);
                    c1177310gdKKl1.LJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0616ee);
                    Integer numLIZJ2 = C1170870gSw.LIZJ(context2, R.color.TextPrimary);
                    if (numLIZJ2 != null) {
                        c1177310gdKKl1.LJJIFFI = numLIZJ2.intValue();
                    }
                    c1177310gdKKl1.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0616f2);
                    Integer numLIZJ3 = C1170870gSw.LIZJ(context2, R.color.__res_0x7f060198);
                    if (numLIZJ3 != null) {
                        c1177310gdKKl1.LJJIII = numLIZJ3.intValue();
                    }
                    c1177310gdKKl1.LJJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.Primary2);
                    Integer numLIZJ4 = C1170870gSw.LIZJ(context2, R.color.Primary2);
                    if (numLIZJ4 != null) {
                        c1177310gdKKl1.LJJIIJZLJL = numLIZJ4.intValue();
                    }
                    c1177310gdKKl1.LJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0600f2);
                    Integer numLIZJ5 = C1170870gSw.LIZJ(context2, R.color.__res_0x7f0600f2);
                    if (numLIZJ5 != null) {
                        c1177310gdKKl1.LJJIZ = numLIZJ5.intValue();
                    }
                    if (PrivacySearchManager.LIZIZ()) {
                        drawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0855cf);
                    } else {
                        drawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f085653);
                    }
                    c1177310gdKKl1.LJJIIZ = drawable;
                    if (PrivacySearchManager.LIZIZ()) {
                        drawable2 = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0855cf);
                    } else {
                        if (C0Z8X.LIZ(context2)) {
                            i = R.drawable.__res_0x7f085655;
                        } else {
                            i = R.drawable.__res_0x7f085654;
                        }
                        drawable2 = ContextCompat.getDrawable(context2, i);
                    }
                    c1177310gdKKl1.LJJIJ = drawable2;
                    c1177310gdKKl1.LJJIIZI = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f085637);
                    if (C0Z8X.LIZ(context2)) {
                        i2 = R.drawable.__res_0x7f085639;
                    } else {
                        i2 = R.drawable.__res_0x7f085638;
                    }
                    c1177310gdKKl1.LJJIJIIJI = ContextCompat.getDrawable(context2, i2);
                    c1177310gdKKl1.LJJIJIIJIL = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f08562b);
                    c1177310gdKKl1.LJJIJIL = C1170870gSw.LIZLLL(context2, R.drawable.__res_0x7f08562b);
                    c1177310gdKKl1.LJJIJL = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f085615);
                    c1177310gdKKl1.LJJIJLIJ = C1170870gSw.LIZLLL(context2, R.drawable.__res_0x7f085615);
                    if (context2 instanceof Activity) {
                        activity = (Activity) context2;
                    } else {
                        activity = null;
                    }
                    c1177310gdKKl1.LJIJ = activity;
                    if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                        c1177310gdKKl1.LJJJ = (ScrollBgColorHelper) ViewModelProviders.of(fragmentActivity).get(ScrollBgColorHelper.class);
                    }
                    Iterator it = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{null, c1177310gdKKl1.LIZ, c1177310gdKKl1.LJIIZILJ, c1177310gdKKl1.LJIILJJIL, c1177310gdKKl1.LIZIZ, c1177310gdKKl1.LIZJ, c1177310gdKKl1.LIZLLL, c1177310gdKKl1.LJII, c1177310gdKKl1.LJIIIIZZ, null}).iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setBackground(null);
                    }
                    final C1176600gcB c1176600gcB = new C1176600gcB(c1177310gdKKl1.LJJIIZ, c1177310gdKKl1.LJJIIZI, c1177310gdKKl1.LJJIJIIJIL, c1177310gdKKl1.LJJIJL);
                    final C1176600gcB c1176600gcB2 = new C1176600gcB(c1177310gdKKl1.LJJIJ, c1177310gdKKl1.LJJIJIIJI, c1177310gdKKl1.LJJIJIL, c1177310gdKKl1.LJJIJLIJ);
                    c1177310gdKKl1.LJJJIL = new PropertyHolder<C1176600gcB>(c1176600gcB, c1176600gcB2) { // from class: X.0gcA
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(C1176600gcB c1176600gcB3) {
                            View view;
                            C1176600gcB property = c1176600gcB3;
                            Intrinsics.checkNotNullParameter(property, "property");
                            ImageView imageView = c1177310gdKKl1.LJIIJ;
                            if (imageView != null) {
                                imageView.setImageDrawable(property.LIZ);
                            }
                            ImageView imageView2 = c1177310gdKKl1.LJIIJJI;
                            if (imageView2 != null) {
                                imageView2.setImageDrawable(property.LIZLLL);
                            }
                            ImageButton imageButton = c1177310gdKKl1.LJIIL;
                            if (imageButton != null) {
                                imageButton.setBackground(property.LIZIZ);
                            }
                            Lazy lazy = SearchInputStyleAB.LIZ;
                            if (SearchInputStyleAB.LIZLLL(c1177310gdKKl1.LJJJJLL) && (view = c1177310gdKKl1.LJFF) != null) {
                                view.setBackground(property.LIZJ);
                            }
                        }
                    };
                    final int i3 = c1177310gdKKl1.LJIJJLI;
                    final int i4 = c1177310gdKKl1.LJIL;
                    final C1185720gqt c1185720gqt = c1177310gdKKl1.LJIJI;
                    c1177310gdKKl1.LJJJJ = new PropertyHolder<Integer>(i3, i4, c1185720gqt) { // from class: X.0gcD
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Integer num) {
                            int iIntValue = num.intValue();
                            EditText editText = this.LJII.LJ;
                            if (editText != null) {
                                editText.setTextColor(iIntValue);
                            }
                        }

                        {
                            super(Integer.valueOf(i3), Integer.valueOf(i4), c1185720gqt);
                        }
                    };
                    final int i5 = c1177310gdKKl1.LJJ;
                    final int i6 = c1177310gdKKl1.LJIL;
                    final C1185720gqt c1185720gqt2 = c1177310gdKKl1.LJIJI;
                    c1177310gdKKl1.LJJJJI = new PropertyHolder<Integer>(i5, i6, c1185720gqt2) { // from class: X.0gbv
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Integer num) {
                            TextView textView;
                            int iIntValue = num.intValue();
                            Lazy lazy = SearchInputStyleAB.LIZ;
                            if (!SearchInputStyleAB.LJ(this.LJII.LJJJJLL) && (textView = this.LJII.LJI) != null) {
                                textView.setTextColor(iIntValue);
                            }
                        }

                        {
                            super(Integer.valueOf(i5), Integer.valueOf(i6), c1185720gqt2);
                        }
                    };
                    final ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{c1177310gdKKl1.LJJI, c1177310gdKKl1.LJJII});
                    final ColorStateList colorStateList2 = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{c1177310gdKKl1.LJJIFFI, c1177310gdKKl1.LJJIII});
                    final ?? r1 = new TypeEvaluator<ColorStateList>() { // from class: X.0gdH
                        public final int[][] LIZ = {new int[]{android.R.attr.state_selected}, new int[0]};

                        @Override // android.animation.TypeEvaluator
                        public final ColorStateList evaluate(float f, ColorStateList colorStateList3, ColorStateList colorStateList4) {
                            ColorStateList colorStateList5 = colorStateList3;
                            ColorStateList colorStateList6 = colorStateList4;
                            if (colorStateList5 != null && colorStateList6 != null) {
                                return new ColorStateList(this.LIZ, new int[]{c1177310gdKKl1.LJIJI.evaluate(f, Integer.valueOf(colorStateList5.getColorForState(this.LIZ[0], colorStateList5.getDefaultColor())), Integer.valueOf(colorStateList6.getColorForState(this.LIZ[0], colorStateList6.getDefaultColor()))).intValue(), c1177310gdKKl1.LJIJI.evaluate(f, Integer.valueOf(colorStateList5.getColorForState(this.LIZ[1], colorStateList5.getDefaultColor())), Integer.valueOf(colorStateList6.getColorForState(this.LIZ[1], colorStateList6.getDefaultColor()))).intValue()});
                            }
                            return colorStateList5;
                        }
                    };
                    c1177310gdKKl1.LJJJJIZL = new PropertyHolder<ColorStateList>(colorStateList, colorStateList2, r1) { // from class: X.0gdG
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(ColorStateList colorStateList3) {
                            SearchTabWithTagView searchTabWithTagView;
                            ColorStateList property = colorStateList3;
                            Intrinsics.checkNotNullParameter(property, "property");
                            DmtTabLayout dmtTabLayout = c1177310gdKKl1.LJIIIZ;
                            if (dmtTabLayout != null) {
                                int tabCount = dmtTabLayout.getTabCount();
                                for (int i7 = 0; i7 < tabCount; i7++) {
                                    DmtTabLayout.Tab tabAt = dmtTabLayout.getTabAt(i7);
                                    if (tabAt != null) {
                                        View customView = tabAt.getCustomView();
                                        View viewLIZIZ = null;
                                        if ((customView instanceof SearchTabWithTagView) && (searchTabWithTagView = (SearchTabWithTagView) customView) != null) {
                                            viewLIZIZ = searchTabWithTagView.LIZIZ();
                                        }
                                        if (viewLIZIZ instanceof SearchTabTextView) {
                                            ((TextView) viewLIZIZ).setTextColor(property);
                                        }
                                    }
                                }
                            }
                        }
                    };
                    final int i7 = c1177310gdKKl1.LJJIIJ;
                    final int i8 = c1177310gdKKl1.LJJIIJZLJL;
                    final C1185720gqt c1185720gqt3 = c1177310gdKKl1.LJIJI;
                    c1177310gdKKl1.LJJJJJ = new PropertyHolder<Integer>(i7, i8, c1185720gqt3) { // from class: X.0gdN
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Integer num) {
                            int iIntValue = num.intValue();
                            DmtTabLayout dmtTabLayout = this.LJII.LJIIIZ;
                            if (dmtTabLayout != null) {
                                dmtTabLayout.setSelectedTabIndicatorColor(iIntValue);
                            }
                        }

                        {
                            super(Integer.valueOf(i7), Integer.valueOf(i8), c1185720gqt3);
                        }
                    };
                    c1177310gdKKl1.LJJJJJL = new PropertyHolder<Boolean>() { // from class: X.0gdL
                        {
                            super(Boolean.TRUE, Boolean.FALSE, null);
                        }

                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Boolean bool) {
                            boolean zBooleanValue = bool.booleanValue();
                            Activity activity2 = c1177310gdKKl1.LJIJ;
                            if (activity2 != null && !activity2.isFinishing()) {
                                boolean zLIZ = C0Z8X.LIZ(activity2);
                                ImmersionBar immersionBarWith = ImmersionBar.with(activity2);
                                if (zBooleanValue) {
                                    if (!zLIZ) {
                                        zLIZ = true;
                                    } else {
                                        zLIZ = false;
                                    }
                                }
                                immersionBarWith.statusBarDarkFont(zLIZ);
                                immersionBarWith.init();
                            }
                        }
                    };
                    c1177310gdKKl1.LJJJJL = new PropertyHolder<Float>() { // from class: X.0gdM
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Float f) {
                            float fFloatValue = f.floatValue();
                            View view = c1177310gdKKl1.LJIILIIL;
                            if (view != null) {
                                view.setAlpha(fFloatValue);
                            }
                        }

                        {
                            super(Float.valueOf(0.0f), Float.valueOf(1.0f), new TypeEvaluator() { // from class: X.0WCA
                                @Override // android.animation.TypeEvaluator
                                public final Object evaluate(float f, Object obj, Object obj2) {
                                    return Float.valueOf(1 - f);
                                }
                            });
                            LJII().add(3);
                        }
                    };
                    final int i9 = c1177310gdKKl1.LJIJJ;
                    final C1185720gqt c1185720gqt4 = c1177310gdKKl1.LJIJI;
                    final ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c1177310gdKKl1.LIZIZ, c1177310gdKKl1.LIZJ, c1177310gdKKl1.LIZLLL, c1177310gdKKl1.LJII, c1177310gdKKl1.LJIIIIZZ, null);
                    c1177310gdKKl1.LJJJI = new C1176900gcf(i9, i9, c1185720gqt4, arrayListArrayListOf) { // from class: X.0gcX
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.C1176900gcf
                        public final void LJIIJ() {
                            super.LJIIJ();
                            ViewGroup viewGroup = c1177310gdKKl1.LIZ;
                            if (viewGroup != null) {
                                viewGroup.setBackgroundColor(((Number) this.LIZIZ).intValue());
                            }
                            View view = c1177310gdKKl1.LJIILJJIL;
                            if (view != null) {
                                view.setBackgroundColor(((Number) this.LIZIZ).intValue());
                            }
                            ViewGroup viewGroup2 = c1177310gdKKl1.LJIIZILJ;
                            if (viewGroup2 != null) {
                                viewGroup2.setBackgroundColor(((Number) this.LIZIZ).intValue());
                            }
                            c1177310gdKKl1.getClass();
                            C1179550ggw c1179550ggw = c1177310gdKKl1.LJIILLIIL;
                            if (c1179550ggw != null) {
                                c1179550ggw.setBackground(null);
                            }
                        }

                        @Override // X.C1176900gcf
                        public final void LJIIJJI(int i10) {
                            super.LJIIJJI(i10);
                            ViewGroup viewGroup = c1177310gdKKl1.LIZ;
                            if (viewGroup != null) {
                                viewGroup.setBackground(null);
                            }
                            View view = c1177310gdKKl1.LJIILJJIL;
                            if (view != null) {
                                view.setBackground(null);
                            }
                            ViewGroup viewGroup2 = c1177310gdKKl1.LJIIZILJ;
                            if (viewGroup2 != null) {
                                viewGroup2.setBackground(null);
                            }
                            c1177310gdKKl1.getClass();
                            C1177310gdK c1177310gdK = c1177310gdKKl1;
                            C1179550ggw c1179550ggw = c1177310gdK.LJIILLIIL;
                            if (c1179550ggw != null) {
                                c1179550ggw.setBackgroundColor(c1177310gdK.LJIJJ);
                            }
                        }
                    };
                    final C1163660gHJ c1163660gHJ = new C1163660gHJ(0);
                    c1163660gHJ.LIZ = c1177310gdKKl1.LJJIL;
                    final C1163660gHJ c1163660gHJ2 = new C1163660gHJ(0);
                    c1163660gHJ2.LIZ = c1177310gdKKl1.LJJIZ;
                    final ?? r12 = new TypeEvaluator<C1163660gHJ>() { // from class: X.0gdI
                        public final C1163660gHJ LIZ = new C1163660gHJ(0);

                        @Override // android.animation.TypeEvaluator
                        public final C1163660gHJ evaluate(float f, C1163660gHJ c1163660gHJ3, C1163660gHJ c1163660gHJ4) {
                            C1163660gHJ c1163660gHJ5 = c1163660gHJ3;
                            C1163660gHJ c1163660gHJ6 = c1163660gHJ4;
                            if (c1163660gHJ5 != null && c1163660gHJ6 != null) {
                                C1163660gHJ c1163660gHJ7 = this.LIZ;
                                c1163660gHJ7.LIZ = c1177310gdKKl1.LJIJI.evaluate(f, Integer.valueOf(c1163660gHJ5.LIZ), Integer.valueOf(c1163660gHJ6.LIZ)).intValue();
                                return c1163660gHJ7;
                            }
                            return c1163660gHJ5;
                        }
                    };
                    c1177310gdKKl1.LJJJJLI = new PropertyHolder<C1163660gHJ>(c1163660gHJ, c1163660gHJ2, r12) { // from class: X.0gdJ
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(C1163660gHJ c1163660gHJ3) {
                            C1163660gHJ property = c1163660gHJ3;
                            Intrinsics.checkNotNullParameter(property, "property");
                            View view = c1177310gdKKl1.LJIILL;
                            if (view != null) {
                                view.setBackgroundColor(property.LIZ);
                            }
                        }
                    };
                    C1177310gdK c1177310gdKKl12 = kl1();
                    WeakReference<LinearLayout> weakReference = this.n;
                    if (weakReference != null) {
                        linearLayout3 = weakReference.get();
                    } else {
                        linearLayout3 = null;
                    }
                    c1177310gdKKl12.LJIILIIL = linearLayout3;
                }
            }
            WeakReference<LinearLayout> weakReference2 = this.n;
            if (weakReference2 != null && (linearLayout2 = weakReference2.get()) != null) {
                context = linearLayout2.getContext();
            } else {
                context = null;
            }
            if (C0Z8X.LIZ(context)) {
                str = c1177350gdO.LIZIZ.darkColor;
            } else {
                str = c1177350gdO.LIZIZ.lightColor;
            }
            if (str != null && str.length() != 0) {
                try {
                    this.p = true;
                    this.f = true;
                    GuideSearchAmbientHelper.LJIIL.LIZ = 1.0f;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringsKt__StringsKt.trim((CharSequence) str).toString());
                    ImageView imageViewNl1 = nl1();
                    if (imageViewNl1 != null) {
                        imageViewNl1.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                    ImageView imageViewMl1 = ml1();
                    if (imageViewMl1 != null) {
                        imageViewMl1.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                    ImageView imageViewLl1 = ll1();
                    if (imageViewLl1 != null) {
                        imageViewLl1.setImageDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0}));
                    }
                    WeakReference<LinearLayout> weakReference3 = this.n;
                    if (weakReference3 != null && (linearLayout = weakReference3.get()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                        linearLayout.addView(nl1());
                        linearLayout.addView(ml1());
                        linearLayout.addView(ll1());
                    }
                    kl1().LIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    Iterator<InterfaceC1177850geC> it2 = this.b.iterator();
                    while (it2.hasNext()) {
                        View targetView = it2.next().getTargetView();
                        targetView.setVisibility(0);
                        targetView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        if (targetView instanceof SmartImageView) {
                            ((SmartImageView) targetView).setImageDrawable(null);
                        }
                        targetView.getLayoutParams().height = -1;
                    }
                    Iterator<InterfaceC1177380gdR> it3 = this.q.iterator();
                    while (it3.hasNext()) {
                        it3.next().onBind();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.amb.scr37", "rea1bi", "java/lang/Exception", ProfileManager.VERSION);
                    dl1();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // X.C0ZDP
    public final C0ZDS o01(BackgroundInfo backgroundInfo, View... components) {
        boolean z;
        LinearLayout linearLayout;
        FloatingBgColor floatingBgColorLIZIZ;
        Intrinsics.checkNotNullParameter(components, "components");
        if (components.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            View view = components[0];
            if ((view instanceof LinearLayout) && (linearLayout = (LinearLayout) view) != null && backgroundInfo != null && (floatingBgColorLIZIZ = backgroundInfo.LIZIZ()) != null) {
                return new C1177350gdO(linearLayout, floatingBgColorLIZIZ);
            }
        }
        return null;
    }
}
