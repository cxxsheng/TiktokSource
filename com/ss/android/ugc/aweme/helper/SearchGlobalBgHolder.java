package com.ss.android.ugc.aweme.helper;

import X.AbstractC1177540gdh;
import X.C0Z8X;
import X.C0ZDS;
import X.C1163670gHK;
import X.C1170870gSw;
import X.C1176580gc9;
import X.C1177600gdn;
import X.C1177650gds;
import X.C1177670gdu;
import X.C1177680gdv;
import X.C1177730ge0;
import X.C1177870geE;
import X.C1185720gqt;
import X.C938603ev;
import X.InterfaceC1177480gdb;
import X.InterfaceC1177720gdz;
import X.InterfaceC1177850geC;
import X.InterfaceC1177890geG;
import android.animation.TypeEvaluator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImage;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundInfo;
import com.ss.android.ugc.aweme.discover.ui.SearchTabTextView;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.appbar.GuideSearchAmbientHelper;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchGlobalBgHolder extends AbstractC1177540gdh<C1177730ge0> {
    public static final /* synthetic */ int q = 0;
    public BackgroundImage j;
    public UrlModel l;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<C1177670gdu> f10350m;
    public C1177730ge0 o;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(378));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS317S0000000_19.get$arr$(648));
    public final BackgroundColorCalculator p = new BackgroundColorCalculator();

    @Override // X.C0ZDP
    public final boolean Gt() {
        return false;
    }

    @Override // X.AbstractC1177540gdh
    public final InterfaceC1177890geG Yk1() {
        return this.p;
    }

    public final C1177650gds jl1() {
        return (C1177650gds) this.k.getValue();
    }

    @Override // X.C0ZDP
    public final boolean G10() {
        Context context;
        C1177670gdu c1177670gdu;
        SmartImageView smartImageView;
        C1177730ge0 c1177730ge0 = this.o;
        if (c1177730ge0 != null) {
            WeakReference<C1177670gdu> weakReference = this.f10350m;
            if (weakReference != null && (c1177670gdu = weakReference.get()) != null && (smartImageView = c1177670gdu.LJI) != null) {
                context = smartImageView.getContext();
            } else {
                context = null;
            }
            if (!C0Z8X.LIZ(context) && c1177730ge0.LIZIZ.lightTitleThemeStyle == 1 && this.f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1177540gdh
    public final void il1() {
        int i;
        int iIntValue;
        int iIntValue2;
        Integer height;
        Integer width;
        BackgroundImage backgroundImage = this.j;
        if (backgroundImage != null && (i = backgroundImage.screenWidth) != 0) {
            float fLIZ = this.e / C938603ev.LIZ(i);
            for (InterfaceC1177850geC interfaceC1177850geC : this.c) {
                View targetView = interfaceC1177850geC.getTargetView();
                ViewGroup.LayoutParams layoutParams = targetView.getLayoutParams();
                float f = this.e;
                UrlModel urlModel = this.l;
                if (urlModel != null && (width = urlModel.getWidth()) != null) {
                    iIntValue = width.intValue();
                } else {
                    iIntValue = this.e;
                }
                float f2 = f / iIntValue;
                if (layoutParams != null) {
                    UrlModel urlModel2 = this.l;
                    if (urlModel2 != null && (height = urlModel2.getHeight()) != null) {
                        iIntValue2 = height.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    layoutParams.height = (int) (iIntValue2 * f2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(targetView, layoutParams);
                interfaceC1177850geC.setOffset(C938603ev.LIZ(backgroundImage.offset));
                interfaceC1177850geC.setScale(fLIZ);
            }
        }
    }

    @Override // X.AbstractC1177540gdh
    public final void el1() {
        PropertyManager propertyManager;
        super.el1();
        for (InterfaceC1177850geC interfaceC1177850geC : this.c) {
            if (interfaceC1177850geC instanceof C1177670gdu) {
                C1177670gdu c1177670gdu = (C1177670gdu) interfaceC1177850geC;
                c1177670gdu.LJI.setImageResource(0);
                c1177670gdu.LJI.setBackgroundColor(0);
            }
        }
        PropertyManager propertyManager2 = this.h;
        if (propertyManager2 != null) {
            Iterator it = ((List) this.n.getValue()).iterator();
            while (it.hasNext()) {
                propertyManager2.fl1((PropertyHolder) it.next());
            }
        }
        C1177650gds c1177650gdsJl1 = jl1();
        SearchGlobalBgHolder searchGlobalBgHolder = c1177650gdsJl1.LJJIL;
        if (searchGlobalBgHolder != null && (propertyManager = searchGlobalBgHolder.h) != null) {
            propertyManager.fl1(c1177650gdsJl1.LJJIZ);
            propertyManager.fl1(c1177650gdsJl1.LJJJ);
            propertyManager.fl1(c1177650gdsJl1.LJJJI);
            propertyManager.fl1(c1177650gdsJl1.LJJJIL);
            propertyManager.fl1(c1177650gdsJl1.LJJJJ);
            propertyManager.fl1(c1177650gdsJl1.LJJJJI);
            propertyManager.fl1(c1177650gdsJl1.LJJJJL);
            propertyManager.fl1(c1177650gdsJl1.LJJJJIZL);
            propertyManager.fl1(c1177650gdsJl1.LJJJJJ);
            propertyManager.fl1(c1177650gdsJl1.LJJJJJL);
        }
    }

    public final class BackgroundColorCalculator implements InterfaceC1177890geG {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(373));

        public BackgroundColorCalculator() {
        }

        @Override // X.InterfaceC1177890geG
        public final C1177870geE LIZ(float f) {
            float fZf;
            float height;
            C1177670gdu c1177670gdu;
            InterfaceC1177480gdb interfaceC1177480gdb = SearchGlobalBgHolder.this.i;
            float f2 = 0.0f;
            if (interfaceC1177480gdb != null) {
                fZf = interfaceC1177480gdb.Zf();
            } else {
                fZf = 0.0f;
            }
            DmtTabLayout dmtTabLayout = SearchGlobalBgHolder.this.jl1().LJIIIZ;
            if (dmtTabLayout != null) {
                height = dmtTabLayout.getHeight();
            } else {
                height = 0.0f;
            }
            float f3 = height + fZf;
            WeakReference<C1177670gdu> weakReference = SearchGlobalBgHolder.this.f10350m;
            if (weakReference != null) {
                c1177670gdu = weakReference.get();
            } else {
                c1177670gdu = null;
            }
            if (c1177670gdu == null) {
                return new C1177870geE(false, 0.0f, 6);
            }
            float height2 = (f3 - (((c1177670gdu.LJI.getHeight() - ((Number) this.LIZ.getValue()).floatValue()) - f) + (c1177670gdu.LJFF * c1177670gdu.LIZIZ()))) / f3;
            if (height2 >= 0.0f) {
                if (height2 > 1.0f) {
                    return new C1177870geE(false, 0.0f, 6);
                }
                f2 = height2;
            }
            return new C1177870geE(true, 1 - f2, 4);
        }
    }

    @Override // X.C0ZDP
    public final boolean JR(C0ZDS c0zds) {
        Context context;
        UrlModel urlModel;
        C1177670gdu c1177670gdu;
        SmartImageView smartImageView;
        if (!(c0zds instanceof C1177730ge0)) {
            return false;
        }
        WeakReference<C1177670gdu> weakReference = this.f10350m;
        if (weakReference != null && (c1177670gdu = weakReference.get()) != null && (smartImageView = c1177670gdu.LJI) != null) {
            context = smartImageView.getContext();
        } else {
            context = null;
        }
        if (C0Z8X.LIZ(context)) {
            urlModel = ((C1177730ge0) c0zds).LIZIZ.darkImage;
        } else {
            urlModel = ((C1177730ge0) c0zds).LIZIZ.lightImage;
        }
        if (urlModel == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v106, types: [X.0gdx] */
    /* JADX WARN: Type inference failed for: r0v107, types: [X.0ge1] */
    /* JADX WARN: Type inference failed for: r0v108, types: [X.0gdy] */
    /* JADX WARN: Type inference failed for: r0v109, types: [X.0ge4] */
    /* JADX WARN: Type inference failed for: r0v112, types: [X.0ge3] */
    /* JADX WARN: Type inference failed for: r0v121, types: [X.0gbt] */
    /* JADX WARN: Type inference failed for: r0v95, types: [X.0gc8] */
    /* JADX WARN: Type inference failed for: r0v96, types: [X.0gcC] */
    /* JADX WARN: Type inference failed for: r0v97, types: [X.0gbu] */
    /* JADX WARN: Type inference failed for: r1v28, types: [X.0gdw] */
    /* JADX WARN: Type inference failed for: r1v30, types: [X.0ge2] */
    /* JADX WARN: Type inference failed for: r3v13, types: [X.0gcg] */
    @Override // X.AbstractC1177540gdh
    public final void fl1(C0ZDS c0zds) {
        Context context;
        UrlModel urlModel;
        PropertyManager propertyManager;
        List list;
        Drawable drawable;
        int i;
        Drawable drawable2;
        int i2;
        Activity activity;
        FragmentActivity fragmentActivity;
        C1177670gdu c1177670gdu;
        SmartImageView smartImageView;
        C1177730ge0 c1177730ge0 = (C1177730ge0) c0zds;
        this.o = c1177730ge0;
        if (c1177730ge0 != null) {
            this.j = c1177730ge0.LIZIZ;
            WeakReference<C1177670gdu> weakReference = this.f10350m;
            if (weakReference != null && (c1177670gdu = weakReference.get()) != null && (smartImageView = c1177670gdu.LJI) != null) {
                context = smartImageView.getContext();
            } else {
                context = null;
            }
            if (C0Z8X.LIZ(context)) {
                urlModel = c1177730ge0.LIZIZ.darkImage;
            } else {
                urlModel = c1177730ge0.LIZIZ.lightImage;
            }
            this.l = urlModel;
            SmartImageView smartImageView2 = c1177730ge0.LIZ;
            if (smartImageView2 != null) {
                C1177670gdu c1177670gdu2 = new C1177670gdu(smartImageView2);
                this.f10350m = new WeakReference<>(c1177670gdu2);
                gl1(c1177670gdu2, false);
                Context context2 = smartImageView2.getContext();
                if (context2 != null) {
                    final C1177650gds c1177650gdsJl1 = jl1();
                    c1177650gdsJl1.getClass();
                    boolean z = !C0Z8X.LIZ(context2);
                    c1177650gdsJl1.LJJIJLIJ = z;
                    if (z) {
                        c1177650gdsJl1.LJIJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGPrimary);
                        c1177650gdsJl1.LJIJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary);
                        c1177650gdsJl1.LJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f06103a);
                        Integer numLIZJ = C1170870gSw.LIZJ(context2, R.color.TextPrimary);
                        if (numLIZJ != null) {
                            c1177650gdsJl1.LJIJJLI = numLIZJ.intValue();
                        }
                        c1177650gdsJl1.LJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0616ee);
                        Integer numLIZJ2 = C1170870gSw.LIZJ(context2, R.color.TextPrimary);
                        if (numLIZJ2 != null) {
                            c1177650gdsJl1.LJJI = numLIZJ2.intValue();
                        }
                        c1177650gdsJl1.LJJIFFI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0616f2);
                        Integer numLIZJ3 = C1170870gSw.LIZJ(context2, R.color.__res_0x7f060198);
                        if (numLIZJ3 != null) {
                            c1177650gdsJl1.LJJII = numLIZJ3.intValue();
                        }
                        c1177650gdsJl1.LJJIII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.Primary2);
                        Integer numLIZJ4 = C1170870gSw.LIZJ(context2, R.color.Primary2);
                        if (numLIZJ4 != null) {
                            c1177650gdsJl1.LJJIIJ = numLIZJ4.intValue();
                        }
                        c1177650gdsJl1.LJJIJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0600f2);
                        Integer numLIZJ5 = C1170870gSw.LIZJ(context2, R.color.__res_0x7f0600f2);
                        if (numLIZJ5 != null) {
                            c1177650gdsJl1.LJJIJL = numLIZJ5.intValue();
                        }
                        if (PrivacySearchManager.LIZIZ()) {
                            drawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0855cf);
                        } else {
                            drawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f085653);
                        }
                        c1177650gdsJl1.LJJIIJZLJL = drawable;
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
                        c1177650gdsJl1.LJJIIZI = drawable2;
                        c1177650gdsJl1.LJJIIZ = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f085637);
                        if (C0Z8X.LIZ(context2)) {
                            i2 = R.drawable.__res_0x7f085639;
                        } else {
                            i2 = R.drawable.__res_0x7f085638;
                        }
                        c1177650gdsJl1.LJJIJ = ContextCompat.getDrawable(context2, i2);
                        c1177650gdsJl1.LJJIJIIJI = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f08562b);
                        c1177650gdsJl1.LJJIJIIJIL = C1170870gSw.LIZLLL(context2, R.drawable.__res_0x7f08562b);
                        c1177650gdsJl1.LJJJJLI = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f085615);
                        c1177650gdsJl1.LJJJJLL = C1170870gSw.LIZLLL(context2, R.drawable.__res_0x7f085615);
                        if (context2 instanceof Activity) {
                            activity = (Activity) context2;
                        } else {
                            activity = null;
                        }
                        c1177650gdsJl1.LJIIZILJ = activity;
                        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                            c1177650gdsJl1.LJJIL = (SearchGlobalBgHolder) ViewModelProviders.of(fragmentActivity).get(SearchGlobalBgHolder.class);
                        }
                        Iterator it = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{null, c1177650gdsJl1.LIZ, c1177650gdsJl1.LJIILLIIL, c1177650gdsJl1.LJIILIIL, c1177650gdsJl1.LIZIZ, c1177650gdsJl1.LIZJ, c1177650gdsJl1.LIZLLL, c1177650gdsJl1.LJII, c1177650gdsJl1.LJIIIIZZ, null}).iterator();
                        while (it.hasNext()) {
                            ((View) it.next()).setBackground(null);
                        }
                        final C1176580gc9 c1176580gc9 = new C1176580gc9(c1177650gdsJl1.LJJIIJZLJL, c1177650gdsJl1.LJJIIZ, c1177650gdsJl1.LJJIJIIJI, c1177650gdsJl1.LJJJJLI);
                        final C1176580gc9 c1176580gc92 = new C1176580gc9(c1177650gdsJl1.LJJIIZI, c1177650gdsJl1.LJJIJ, c1177650gdsJl1.LJJIJIIJIL, c1177650gdsJl1.LJJJJLL);
                        c1177650gdsJl1.LJJIZ = new PropertyHolder<C1176580gc9>(c1176580gc9, c1176580gc92) { // from class: X.0gc8
                            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                            public final void LJIIIIZZ(C1176580gc9 c1176580gc93) {
                                View view;
                                C1176580gc9 property = c1176580gc93;
                                Intrinsics.checkNotNullParameter(property, "property");
                                ImageView imageView = c1177650gdsJl1.LJIIJ;
                                if (imageView != null) {
                                    imageView.setImageDrawable(property.LIZ);
                                }
                                ImageView imageView2 = c1177650gdsJl1.LJIIJJI;
                                if (imageView2 != null) {
                                    imageView2.setImageDrawable(property.LIZLLL);
                                }
                                ImageButton imageButton = c1177650gdsJl1.LJIIL;
                                if (imageButton != null) {
                                    imageButton.setBackground(property.LIZIZ);
                                }
                                Lazy lazy = SearchInputStyleAB.LIZ;
                                if (SearchInputStyleAB.LIZLLL(c1177650gdsJl1.LJJJJZ) && (view = c1177650gdsJl1.LJFF) != null) {
                                    view.setBackground(property.LIZJ);
                                }
                            }
                        };
                        final int i3 = c1177650gdsJl1.LJIJJ;
                        final int i4 = c1177650gdsJl1.LJIJJLI;
                        final C1185720gqt c1185720gqt = c1177650gdsJl1.LJIJ;
                        c1177650gdsJl1.LJJJ = new PropertyHolder<Integer>(i3, i4, c1185720gqt) { // from class: X.0gcC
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
                        final int i5 = c1177650gdsJl1.LJIL;
                        final int i6 = c1177650gdsJl1.LJIJJ;
                        final C1185720gqt c1185720gqt2 = c1177650gdsJl1.LJIJ;
                        c1177650gdsJl1.LJJJI = new PropertyHolder<Integer>(i5, i6, c1185720gqt2) { // from class: X.0gbu
                            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                            public final void LJIIIIZZ(Integer num) {
                                TextView textView;
                                int iIntValue = num.intValue();
                                Lazy lazy = SearchInputStyleAB.LIZ;
                                if (!SearchInputStyleAB.LJ(this.LJII.LJJJJZ) && (textView = this.LJII.LJI) != null) {
                                    textView.setTextColor(iIntValue);
                                }
                            }

                            {
                                super(Integer.valueOf(i5), Integer.valueOf(i6), c1185720gqt2);
                            }
                        };
                        final ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{c1177650gdsJl1.LJJ, c1177650gdsJl1.LJJIFFI});
                        final ColorStateList colorStateList2 = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{c1177650gdsJl1.LJJI, c1177650gdsJl1.LJJII});
                        final ?? r1 = new TypeEvaluator<ColorStateList>() { // from class: X.0gdw
                            public final int[][] LIZ = {new int[]{android.R.attr.state_selected}, new int[0]};

                            @Override // android.animation.TypeEvaluator
                            public final ColorStateList evaluate(float f, ColorStateList colorStateList3, ColorStateList colorStateList4) {
                                ColorStateList colorStateList5 = colorStateList3;
                                ColorStateList colorStateList6 = colorStateList4;
                                if (colorStateList5 != null && colorStateList6 != null) {
                                    return new ColorStateList(this.LIZ, new int[]{c1177650gdsJl1.LJIJ.evaluate(f, Integer.valueOf(colorStateList5.getColorForState(this.LIZ[0], colorStateList5.getDefaultColor())), Integer.valueOf(colorStateList6.getColorForState(this.LIZ[0], colorStateList6.getDefaultColor()))).intValue(), c1177650gdsJl1.LJIJ.evaluate(f, Integer.valueOf(colorStateList5.getColorForState(this.LIZ[1], colorStateList5.getDefaultColor())), Integer.valueOf(colorStateList6.getColorForState(this.LIZ[1], colorStateList6.getDefaultColor()))).intValue()});
                                }
                                return colorStateList5;
                            }
                        };
                        c1177650gdsJl1.LJJJIL = new PropertyHolder<ColorStateList>(colorStateList, colorStateList2, r1) { // from class: X.0gdx
                            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                            public final void LJIIIIZZ(ColorStateList colorStateList3) {
                                ColorStateList property = colorStateList3;
                                Intrinsics.checkNotNullParameter(property, "property");
                                DmtTabLayout dmtTabLayout = c1177650gdsJl1.LJIIIZ;
                                if (dmtTabLayout != null) {
                                    int tabCount = dmtTabLayout.getTabCount();
                                    for (int i7 = 0; i7 < tabCount; i7++) {
                                        DmtTabLayout.Tab tabAt = dmtTabLayout.getTabAt(i7);
                                        if (tabAt != null) {
                                            View customView = tabAt.getCustomView();
                                            if (customView instanceof SearchTabTextView) {
                                                ((TextView) customView).setTextColor(property);
                                            }
                                        }
                                    }
                                }
                            }
                        };
                        final int i7 = c1177650gdsJl1.LJJIII;
                        final int i8 = c1177650gdsJl1.LJJIIJ;
                        final C1185720gqt c1185720gqt3 = c1177650gdsJl1.LJIJ;
                        c1177650gdsJl1.LJJJJ = new PropertyHolder<Integer>(i7, i8, c1185720gqt3) { // from class: X.0ge1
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
                        c1177650gdsJl1.LJJJJI = new PropertyHolder<Boolean>() { // from class: X.0gdy
                            {
                                super(Boolean.FALSE, Boolean.TRUE, null);
                            }

                            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                            public final void LJIIIIZZ(Boolean bool) {
                                boolean z2;
                                boolean zBooleanValue = bool.booleanValue();
                                C1177650gds c1177650gds = c1177650gdsJl1;
                                Activity activity2 = c1177650gds.LJIIZILJ;
                                if (activity2 != null && !activity2.isFinishing()) {
                                    ImmersionBar immersionBarWith = ImmersionBar.with(activity2);
                                    if (zBooleanValue) {
                                        if (!c1177650gds.LJJIJLIJ) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                    } else {
                                        z2 = c1177650gds.LJJIJLIJ;
                                    }
                                    immersionBarWith.statusBarDarkFont(z2);
                                    immersionBarWith.init();
                                }
                            }
                        };
                        c1177650gdsJl1.LJJJJIZL = new PropertyHolder<Float>() { // from class: X.0ge4
                            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                            public final void LJIIIIZZ(Float f) {
                                f.floatValue();
                                c1177650gdsJl1.getClass();
                            }

                            {
                                super(Float.valueOf(0.0f), Float.valueOf(1.0f), new TypeEvaluator() { // from class: X.0WC9
                                    @Override // android.animation.TypeEvaluator
                                    public final Object evaluate(float f, Object obj, Object obj2) {
                                        return Float.valueOf(1 - f);
                                    }
                                });
                            }
                        };
                        final C1163670gHK c1163670gHK = new C1163670gHK(0);
                        c1163670gHK.LIZ = c1177650gdsJl1.LJJIJIL;
                        final C1163670gHK c1163670gHK2 = new C1163670gHK(0);
                        c1163670gHK2.LIZ = c1177650gdsJl1.LJJIJL;
                        final ?? r12 = new TypeEvaluator<C1163670gHK>() { // from class: X.0ge2
                            public final C1163670gHK LIZ = new C1163670gHK(0);

                            @Override // android.animation.TypeEvaluator
                            public final C1163670gHK evaluate(float f, C1163670gHK c1163670gHK3, C1163670gHK c1163670gHK4) {
                                C1163670gHK c1163670gHK5 = c1163670gHK3;
                                C1163670gHK c1163670gHK6 = c1163670gHK4;
                                if (c1163670gHK5 != null && c1163670gHK6 != null) {
                                    C1163670gHK c1163670gHK7 = this.LIZ;
                                    c1163670gHK7.LIZ = c1177650gdsJl1.LJIJ.evaluate(f, Integer.valueOf(c1163670gHK5.LIZ), Integer.valueOf(c1163670gHK6.LIZ)).intValue();
                                    return c1163670gHK7;
                                }
                                return c1163670gHK5;
                            }
                        };
                        c1177650gdsJl1.LJJJJJ = new PropertyHolder<C1163670gHK>(c1163670gHK, c1163670gHK2, r12) { // from class: X.0ge3
                            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                            public final void LJIIIIZZ(C1163670gHK c1163670gHK3) {
                                C1163670gHK property = c1163670gHK3;
                                Intrinsics.checkNotNullParameter(property, "property");
                                View view = c1177650gdsJl1.LJIILJJIL;
                                if (view != null) {
                                    view.setBackgroundColor(property.LIZ);
                                }
                            }
                        };
                        final int i9 = c1177650gdsJl1.LJIJI;
                        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{c1177650gdsJl1.LIZIZ, c1177650gdsJl1.LIZJ, c1177650gdsJl1.LIZLLL, c1177650gdsJl1.LJII, c1177650gdsJl1.LJIIIIZZ, c1177650gdsJl1.LJIILL, null});
                        c1177650gdsJl1.LJJJJL = new PropertyHolder<Integer>(i9, listListOf) { // from class: X.0gcg
                            public final List<View> LJII;
                            public final HashSet<Integer> LJIIIIZZ;

                            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                            public final void LJIIIIZZ(Integer num) {
                                Integer numValueOf;
                                Integer num2 = num;
                                if (Intrinsics.areEqual(this.LJ, this.LIZ) && num2 != null) {
                                    int iIntValue = num2.intValue();
                                    for (View view : this.LJII) {
                                        HashSet<Integer> hashSet = this.LJIIIIZZ;
                                        if (view != null) {
                                            numValueOf = Integer.valueOf(view.getId());
                                        } else {
                                            numValueOf = null;
                                        }
                                        if (CollectionsKt___CollectionsKt.contains(hashSet, numValueOf)) {
                                            if (view != null) {
                                                view.setBackground(null);
                                            }
                                        } else if (view != null) {
                                            view.setBackgroundColor(iIntValue);
                                        }
                                    }
                                }
                                if (LJIIIZ()) {
                                    for (View view2 : this.LJII) {
                                        if (view2 != null) {
                                            view2.setBackground(null);
                                        }
                                    }
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(Integer.valueOf(i9), null, null);
                                Intrinsics.checkNotNullParameter(listListOf, "targetViews");
                                this.LJII = listListOf;
                                this.LJIIIIZZ = new HashSet<>();
                                for (View view : CollectionsKt___CollectionsKt.filterNotNull(listListOf)) {
                                    if (view.getBackground() == null) {
                                        this.LJIIIIZZ.add(Integer.valueOf(view.getId()));
                                    }
                                }
                            }
                        };
                        final int i10 = c1177650gdsJl1.LJIJI;
                        c1177650gdsJl1.LJJJJJL = new PropertyHolder<Integer>(i10) { // from class: X.0gbt
                            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                            public final void LJIIIIZZ(Integer num) {
                                int iIntValue = num.intValue();
                                if (Intrinsics.areEqual(this.LJ, this.LIZ)) {
                                    this.LJII.getClass();
                                    ViewGroup viewGroup = this.LJII.LIZ;
                                    if (viewGroup != null) {
                                        viewGroup.setBackground(null);
                                    }
                                    ViewGroup viewGroup2 = this.LJII.LJIILLIIL;
                                    if (viewGroup2 != null) {
                                        viewGroup2.setBackground(null);
                                    }
                                    View view = this.LJII.LJIILIIL;
                                    if (view != null) {
                                        view.setBackground(null);
                                        return;
                                    }
                                    return;
                                }
                                this.LJII.getClass();
                                ViewGroup viewGroup3 = this.LJII.LIZ;
                                if (viewGroup3 != null) {
                                    viewGroup3.setBackgroundColor(iIntValue);
                                }
                                ViewGroup viewGroup4 = this.LJII.LJIILLIIL;
                                if (viewGroup4 != null) {
                                    viewGroup4.setBackgroundColor(iIntValue);
                                }
                                View view2 = this.LJII.LJIILIIL;
                                if (view2 == null) {
                                    return;
                                }
                                view2.setBackgroundColor(iIntValue);
                            }

                            {
                                super(Integer.valueOf(i10), 0, null);
                            }
                        };
                    }
                }
            }
            UrlModel urlModel2 = this.l;
            if (urlModel2 != null) {
                for (InterfaceC1177850geC interfaceC1177850geC : this.c) {
                    if (interfaceC1177850geC instanceof C1177670gdu) {
                        C1177670gdu c1177670gdu3 = (C1177670gdu) interfaceC1177850geC;
                        C1177670gdu.LIZLLL(c1177670gdu3, urlModel2, 2);
                        c1177670gdu3.LJI.setBackgroundColor(0);
                    }
                }
                PropertyManager propertyManager2 = this.h;
                if (propertyManager2 != null && (list = (List) this.n.getValue()) != null) {
                    propertyManager2.gl1(new C1177680gdv(null, list, false));
                }
                this.f = true;
                GuideSearchAmbientHelper.LJIIL.LIZ = 0.0f;
                C1177650gds c1177650gdsJl12 = jl1();
                SearchGlobalBgHolder searchGlobalBgHolder = c1177650gdsJl12.LJJIL;
                if (searchGlobalBgHolder != null && (propertyManager = searchGlobalBgHolder.h) != null) {
                    propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJJIZL});
                    if (c1177650gdsJl12.LJJIJLIJ) {
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJIZ});
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJ});
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJI});
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJIL});
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJJ});
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJJI});
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJJL});
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJJJ});
                        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1177650gdsJl12.LJJJJJL});
                    }
                }
                C1177650gds c1177650gdsJl13 = jl1();
                boolean zG10 = G10();
                SearchGlobalBgHolder searchGlobalBgHolder2 = c1177650gdsJl13.LJJIL;
                if (searchGlobalBgHolder2 != null && searchGlobalBgHolder2.h != null) {
                    PropertyManager.hl1(zG10, c1177650gdsJl13.LJJJJIZL, c1177650gdsJl13.LJJIZ, c1177650gdsJl13.LJJJ, c1177650gdsJl13.LJJJIL, c1177650gdsJl13.LJJJJ, c1177650gdsJl13.LJJJJI, c1177650gdsJl13.LJJJJJ);
                }
            }
        }
    }

    @Override // X.AbstractC1177540gdh
    public final void cl1(C1177600gdn scrollViewHolder, boolean z) {
        PropertyManager propertyManager;
        Intrinsics.checkNotNullParameter(scrollViewHolder, "scrollViewHolder");
        if (!z && (propertyManager = this.h) != null) {
            final View targetView = scrollViewHolder.getTargetView();
            PropertyHolder<Integer> propertyHolder = new PropertyHolder<Integer>(targetView) { // from class: X.0ge5
                public final View LJII;

                @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                public final void LJIIIIZZ(Integer num) {
                    this.LJII.setVisibility(num.intValue());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4, 0, null);
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    this.LJII = targetView;
                }
            };
            ((List) this.n.getValue()).add(propertyHolder);
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{propertyHolder});
        }
    }

    @Override // X.C0ZDP
    public final C0ZDS o01(BackgroundInfo backgroundInfo, View... components) {
        boolean z;
        SmartImageView smartImageView;
        BackgroundImage backgroundImageLIZJ;
        Intrinsics.checkNotNullParameter(components, "components");
        if (components.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            View view = components[0];
            if ((view instanceof SmartImageView) && (smartImageView = (SmartImageView) view) != null && backgroundInfo != null && (backgroundImageLIZJ = backgroundInfo.LIZJ()) != null) {
                return new C1177730ge0(smartImageView, backgroundImageLIZJ);
            }
        }
        return null;
    }
}
