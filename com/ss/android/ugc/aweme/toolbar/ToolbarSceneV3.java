package com.ss.android.ugc.aweme.toolbar;

import X.AbstractC1394950mIM;
import X.C02X4;
import X.C02X6;
import X.C02X8;
import X.C02XA;
import X.C02XC;
import X.C02XE;
import X.C0QLV;
import X.C0RDW;
import X.C0RE3;
import X.C0SOF;
import X.C0UCM;
import X.C1180380giH;
import X.C1353740lDt;
import X.C1395010mIS;
import X.C1395050mIW;
import X.C1395100mIb;
import X.C1395150mIg;
import X.C183000gL;
import X.C2268221DjV;
import X.C681920QiB;
import X.C694510R5y;
import X.C696460RDl;
import X.C706770RhA;
import X.InterfaceC1017790cU2;
import X.InterfaceC1394870mIE;
import X.InterfaceC1394960mIN;
import X.InterfaceC1395170mIi;
import X.InterfaceC1395200mIl;
import X.InterfaceC1395250mIq;
import X.InterfaceC680210QfQ;
import X.InterfaceC686280QpD;
import X.InterfaceC691220QxB;
import Y.AObjectS289S0100000_29;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordSideBar;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3;
import com.ss.android.ugc.aweme.toolbar.ToolbarScrollView;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS59S0500000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class ToolbarSceneV3 extends AbstractC1394950mIM implements InterfaceC680210QfQ, C0QLV, InterfaceC686280QpD {
    public static final /* synthetic */ int F = 0;
    public final Map<View, Float> A;
    public final boolean B;
    public final List<View> C;
    public Function1<? super List<View>, Unit> D;
    public Pair<Boolean, ? extends AbsToolbarItemConfiguration> E;
    public final ObjectContainer e;
    public final C0UCM f;
    public final C0RE3 g;
    public ViewGroup h;
    public ViewGroup i;
    public ViewGroup j;
    public ToolbarScrollView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f13030m;
    public final Map<C0RDW, View> n;
    public final Map<C0RDW, View.OnClickListener> o;
    public final Map<C0RDW, Observer<Float>> p;
    public final Map<C0RDW, Observer<Float>> q;
    public final Map<C0RDW, Boolean> r;
    public final List<C1395050mIW> s;

    /* renamed from: t, reason: collision with root package name */
    public final List<View> f13031t;
    public final List<View> u;
    public final Set<C0RDW> v;
    public final List<Animator> w;
    public final List<Animator> x;
    public AnimatorSet y;
    public Animator z;

    public static boolean LLLLLIL(int i) {
        return i != 5;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.e;
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        return this.g.LJIILLIIL;
    }

    @Override // X.AbstractC1394950mIM, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.D = null;
    }

    public static int LLLII() {
        return (int) (15 * C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale());
    }

    public final Iterable<View> LLLL() {
        ViewGroup viewGroup = this.h;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
            viewGroup = null;
        }
        C02X4 c02x4 = new C02X4(viewGroup);
        ViewGroup viewGroup3 = this.i;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
            viewGroup3 = null;
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Iterable) c02x4, (Iterable) new C02X6(viewGroup3));
        ViewGroup viewGroup4 = this.j;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
        } else {
            viewGroup2 = viewGroup4;
        }
        return CollectionsKt___CollectionsKt.plus((Collection) listPlus, (Iterable) new C02X8(viewGroup2));
    }

    public final int LLLLIILL() {
        ViewGroup viewGroup = this.h;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
            viewGroup = null;
        }
        int childCount = viewGroup.getChildCount();
        ViewGroup viewGroup3 = this.i;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
            viewGroup3 = null;
        }
        int childCount2 = childCount + viewGroup3.getChildCount();
        ViewGroup viewGroup4 = this.j;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
        } else {
            viewGroup2 = viewGroup4;
        }
        return childCount2 + viewGroup2.getChildCount();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void LLLLIL() {
        int itemCount;
        C1395010mIS c1395010mISLIZ;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZJ;
        ToolbarSection toolbarSection;
        InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN == null || (itemCount = interfaceC1394960mIN.getItemCount()) <= 0) {
            return;
        }
        int i = 0;
        do {
            InterfaceC1394960mIN interfaceC1394960mIN2 = this.g.LJFF.LIZ;
            ViewGroup viewGroup = null;
            if (interfaceC1394960mIN2 != null) {
                c1395010mISLIZ = interfaceC1394960mIN2.LIZ(i);
            } else {
                c1395010mISLIZ = null;
            }
            InterfaceC1394960mIN interfaceC1394960mIN3 = this.g.LJFF.LIZ;
            if (interfaceC1394960mIN3 != null) {
                absToolbarItemConfigurationLIZJ = interfaceC1394960mIN3.LIZJ(i);
            } else {
                absToolbarItemConfigurationLIZJ = null;
            }
            View viewLLLFF = LLLFF(i, c1395010mISLIZ, absToolbarItemConfigurationLIZJ, false);
            if (viewLLLFF != null) {
                if (c1395010mISLIZ != null && (toolbarSection = c1395010mISLIZ.n) != null) {
                    switch (C696460RDl.LIZ[toolbarSection.ordinal()]) {
                        case -1:
                        case 4:
                        case 5:
                        case 6:
                            break;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            ViewGroup viewGroup2 = this.h;
                            if (viewGroup2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                            } else {
                                viewGroup = viewGroup2;
                            }
                            viewGroup.addView(viewLLLFF);
                            break;
                        case 2:
                            ViewGroup viewGroup3 = this.i;
                            if (viewGroup3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                            } else {
                                viewGroup = viewGroup3;
                            }
                            viewGroup.addView(viewLLLFF);
                            break;
                        case 3:
                            ViewGroup viewGroup4 = this.j;
                            if (viewGroup4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                            } else {
                                viewGroup = viewGroup4;
                            }
                            viewGroup.addView(viewLLLFF);
                            break;
                    }
                }
                LLLILZLLLI(c1395010mISLIZ, absToolbarItemConfigurationLIZJ, viewLLLFF, i);
            }
            i++;
        } while (i < itemCount);
        if (C183000gL.LIZ()) {
            LLLLLILLIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Type inference failed for: r0v68, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLILLIL() {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3.LLLLLILLIL():void");
    }

    public final void LLLLLJLJLL() {
        Object next;
        int i;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        List<C1395010mIS> listLJIIIIZZ;
        float f;
        List<C1395010mIS> listLJIIIIZZ2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        List<C1395010mIS> listLJIIIIZZ3;
        float f2 = 14 + 32.0f;
        float fLLLII = LLLII() + f2;
        InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
        ToolbarScrollView toolbarScrollView = null;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ3 = interfaceC1394960mIN.LJIIIIZZ()) != null) {
            Iterator<T> it = listLJIIIIZZ3.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1395010mIS) next).a, C1353740lDt.q)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
        } else {
            next = null;
        }
        if (next != null) {
            i = 15;
        } else {
            i = 0;
        }
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (ToolbarOptimShowMoreWithShadow.LIZ() && this.f.getPageType() == 2) {
            ViewGroup viewGroup = this.h;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                viewGroup = null;
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        } else {
            i2 = 0;
        }
        int i8 = i7 + i2;
        View view2 = this.l;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i9 = ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin;
        Activity activityRequireActivity = requireActivity();
        if (this.f.getPageType() == 1) {
            z = true;
        } else {
            z = false;
        }
        int iLJII = C706770RhA.LJII(activityRequireActivity, z);
        Activity activityRequireActivity2 = requireActivity();
        if (this.f.getPageType() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int iLJIIJ = C706770RhA.LJIIJ(activityRequireActivity2, z2);
        if (this.f.getPageType() == 1 && iLJIIJ >= iLJII) {
            i3 = -20;
        } else {
            i3 = 0;
        }
        if (Intrinsics.areEqual(this.g.LIZ.getValue(), Boolean.TRUE)) {
            i4 = ((int) 32.0f) + 14;
        } else {
            i4 = 0;
        }
        int iLIZ = ((iLJII - i8) - i9) - C0SOF.LIZ((i3 + i) + i4);
        int iLIZ2 = C0SOF.LIZ((int) fLLLII);
        double d = iLIZ % iLIZ2;
        double d2 = iLIZ2 * 0.5d;
        if (d > d2) {
            i5 = iLIZ - ((int) (d - d2));
        } else {
            i5 = iLIZ + ((int) (d2 - d));
        }
        int iLIZ3 = i5 + C0SOF.LIZ(i + i4) + C0SOF.LIZ(LLLII());
        View view3 = this.l;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            view3 = null;
        }
        ViewGroup.LayoutParams layoutParams4 = view3.getLayoutParams();
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            marginLayoutParams2.height = iLIZ3;
            View view4 = this.l;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                view4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams2);
        }
        float fLLLII2 = f2 + LLLII();
        InterfaceC1394960mIN interfaceC1394960mIN2 = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN2 != null && (listLJIIIIZZ2 = interfaceC1394960mIN2.LJIIIIZZ()) != null) {
            Iterator<T> it2 = listLJIIIIZZ2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((C1395010mIS) next2).a, C1353740lDt.q)) {
                    if (next2 != null) {
                        i6 = 15;
                    }
                }
            }
            i6 = 0;
        } else {
            i6 = 0;
        }
        float f3 = i6;
        InterfaceC1394960mIN interfaceC1394960mIN3 = this.g.LJFF.LIZ;
        double dFloatValue = 0.0d;
        if (interfaceC1394960mIN3 != null && (listLJIIIIZZ = interfaceC1394960mIN3.LJIIIIZZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIIIZZ) {
                if (((C1395010mIS) obj).n == ToolbarSection.SECTION_PERMANENT) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                if (Intrinsics.areEqual(((C1395010mIS) it3.next()).a, C1353740lDt.q)) {
                    f = f3;
                } else {
                    f = fLLLII2;
                }
                arrayList2.add(Float.valueOf(f));
            }
            while (arrayList2.iterator().hasNext()) {
                dFloatValue += ((Number) r2.next()).floatValue();
            }
        }
        ToolbarScrollView toolbarScrollView2 = this.k;
        if (toolbarScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
            toolbarScrollView2 = null;
        }
        toolbarScrollView2.setMaxHeight(iLIZ3 - C0SOF.LIZ((int) (dFloatValue + fLLLII2)));
        ToolbarScrollView toolbarScrollView3 = this.k;
        if (toolbarScrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
            toolbarScrollView3 = null;
        }
        ViewGroup.LayoutParams layoutParams5 = toolbarScrollView3.getLayoutParams();
        if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
            ToolbarScrollView toolbarScrollView4 = this.k;
            if (toolbarScrollView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
                toolbarScrollView4 = null;
            }
            marginLayoutParams.height = toolbarScrollView4.getMaxHeight();
            ToolbarScrollView toolbarScrollView5 = this.k;
            if (toolbarScrollView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
            } else {
                toolbarScrollView = toolbarScrollView5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(toolbarScrollView, marginLayoutParams);
        }
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.D = provider;
        provider.invoke(this.C);
    }

    @Override // X.AbstractC1394950mIM
    public final void LLJLIL(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.l;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = i;
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            } else {
                view2 = view3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        LLLLLJLJLL();
    }

    @Override // X.AbstractC1394950mIM
    public final void LLJLLIL(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.l;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = i;
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            } else {
                view2 = view3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        LLLLLJLJLL();
    }

    public final boolean LLLIIIIL(List<C1395050mIW> list) {
        if (this.f.getPageType() != 1) {
            return false;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C1395050mIW) next).LIZ == 1) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((C1395050mIW) next2).LIZ == 3) {
                arrayList3.add(next2);
            }
        }
        if (arrayList2.size() == arrayList3.size() && arrayList2.size() == 1) {
            C1395050mIW c1395050mIW = (C1395050mIW) CollectionsKt___CollectionsKt.first((List) arrayList2);
            C1395050mIW c1395050mIW2 = (C1395050mIW) CollectionsKt___CollectionsKt.first((List) arrayList3);
            if (c1395050mIW.LIZIZ == c1395050mIW2.LIZIZ && c1395050mIW.LIZJ == c1395050mIW2.LIZJ) {
                return true;
            }
        }
        return false;
    }

    public final Map<C1395050mIW, List<C0RDW>> LLLJL(C1395050mIW c1395050mIW) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1395050mIW.LJ);
        for (int size = this.s.size() - 1; -1 < size; size--) {
            C1395050mIW c1395050mIW2 = (C1395050mIW) ((ArrayList) this.s).get(size);
            int i = c1395050mIW2.LIZ;
            if (i != 1) {
                if (i != 3) {
                    if (i == 4) {
                        mutableList.add(c1395050mIW2.LIZIZ, mutableList.remove(c1395050mIW2.LIZJ));
                    }
                } else {
                    int i2 = c1395050mIW2.LIZIZ;
                    int i3 = c1395050mIW2.LIZJ + i2;
                    while (i2 < i3) {
                        mutableList.add(i2, new C0RDW() { // from class: X.0mIh
                            @Override // X.C0RDW
                            public final String getConfName() {
                                return "fake_item";
                            }

                            @Override // X.C0RDW
                            public final int getOrdinal() {
                                return 0;
                            }

                            @Override // X.C0RDW
                            public final ToolbarSection getSection() {
                                return ToolbarSection.SECTION_NORMAL;
                            }

                            @Override // X.C0RDW
                            public final InterfaceC696350RDa getExperiment() {
                                return new InterfaceC696350RDa() { // from class: X.0mIj
                                    @Override // X.InterfaceC696350RDa
                                    public final boolean LIZ() {
                                        return true;
                                    }
                                };
                            }
                        });
                        i2++;
                    }
                }
            } else {
                ArrayList arrayList = new ArrayList();
                int i4 = c1395050mIW2.LIZIZ;
                int i5 = c1395050mIW2.LIZJ + i4;
                while (i4 < i5) {
                    arrayList.add(mutableList.remove(c1395050mIW2.LIZIZ));
                    i4++;
                }
                linkedHashMap.put(c1395050mIW2, arrayList);
            }
        }
        return linkedHashMap;
    }

    public final View LLLLIILLL(int i) {
        ViewGroup viewGroup = this.h;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
            viewGroup = null;
        }
        List list = CollectionsKt___CollectionsKt.toList(new C02XA(viewGroup));
        ViewGroup viewGroup3 = this.i;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
            viewGroup3 = null;
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt___CollectionsKt.toList(new C02XC(viewGroup3)));
        ViewGroup viewGroup4 = this.j;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
        } else {
            viewGroup2 = viewGroup4;
        }
        return (View) CollectionsKt___CollectionsKt.plus((Collection) listPlus, (Iterable) CollectionsKt___CollectionsKt.toList(new C02XE(viewGroup2))).get(i);
    }

    public final boolean LLLLJ(View view) {
        ViewGroup viewGroup = this.i;
        ToolbarScrollView toolbarScrollView = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
            viewGroup = null;
        }
        if (viewGroup.indexOfChild(view) == -1) {
            return true;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect2);
        ToolbarScrollView toolbarScrollView2 = this.k;
        if (toolbarScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
        } else {
            toolbarScrollView = toolbarScrollView2;
        }
        toolbarScrollView.getGlobalVisibleRect(rect);
        if (rect2.top < rect.top || rect2.bottom > rect.bottom || !globalVisibleRect) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1394950mIM
    public final void LLJJJIL(boolean z) {
        LLJJIJIIJIL(2);
        InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN != null) {
            interfaceC1394960mIN.LJIIJ(true);
        }
        View view = null;
        if (z) {
            if (ToolbarOptimShowMoreWithShadow.LIZ() && this.f13030m != null) {
                Animator animator = this.z;
                if (animator != null) {
                    animator.cancel();
                }
                View view2 = this.f13030m;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarShadow");
                    view2 = null;
                }
                float[] fArr = new float[2];
                View view3 = this.f13030m;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarShadow");
                } else {
                    view = view3;
                }
                fArr[0] = view.getAlpha();
                fArr[1] = 1.0f;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", fArr);
                this.z = objectAnimatorOfFloat;
                if (objectAnimatorOfFloat != null) {
                    objectAnimatorOfFloat.start();
                }
            }
        } else {
            ViewGroup viewGroup = this.i;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                viewGroup = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewGroup.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0mIY
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    this.a.getClass();
                    ViewGroup viewGroup2 = null;
                    if (ToolbarSceneV3.LLLLLIL(5)) {
                        ToolbarScrollView toolbarScrollView = this.a.k;
                        if (toolbarScrollView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
                            toolbarScrollView = null;
                        }
                        toolbarScrollView.smoothScrollTo(0, 0);
                    } else {
                        ToolbarScrollView toolbarScrollView2 = this.a.k;
                        if (toolbarScrollView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
                            toolbarScrollView2 = null;
                        }
                        toolbarScrollView2.scrollTo(0, 0);
                    }
                    ViewGroup viewGroup3 = this.a.i;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                    } else {
                        viewGroup2 = viewGroup3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewGroup2.getViewTreeObserver(), this);
                }
            });
            if (ToolbarOptimShowMoreWithShadow.LIZ() && this.f13030m != null) {
                Animator animator2 = this.z;
                if (animator2 != null) {
                    animator2.cancel();
                }
                View view4 = this.f13030m;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarShadow");
                    view4 = null;
                }
                float[] fArr2 = new float[2];
                View view5 = this.f13030m;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarShadow");
                } else {
                    view = view5;
                }
                fArr2[0] = view.getAlpha();
                fArr2[1] = 0.0f;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, "alpha", fArr2);
                this.z = objectAnimatorOfFloat2;
                if (objectAnimatorOfFloat2 != null) {
                    objectAnimatorOfFloat2.start();
                }
            }
        }
        LLLLLILLIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0135  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZ(final X.C1395050mIW r23) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3.LLLILZ(X.0mIW):void");
    }

    public final void LLLIIL(final C1395050mIW c1395050mIW) {
        for (View view : LLLL()) {
            Float f = (Float) ((LinkedHashMap) this.A).get(view);
            if (f != null) {
                float fFloatValue = f.floatValue();
                if (fFloatValue != 0.0f) {
                    List<Animator> list = this.w;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), view.getTranslationY() + fFloatValue);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                    ((ArrayList) list).add(objectAnimatorOfFloat);
                }
            }
        }
        List<View> list2 = this.u;
        Map<C0RDW, View> map = this.n;
        ToolbarMoreConfig.v.getClass();
        C1395100mIb c1395100mIb = ToolbarMoreConfig.x;
        if (!CollectionsKt___CollectionsKt.contains(list2, ((LinkedHashMap) map).get(c1395100mIb)) && !CollectionsKt___CollectionsKt.contains(this.f13031t, ((LinkedHashMap) this.n).get(c1395100mIb))) {
            int size = ((ArrayList) this.f13031t).size();
            int size2 = ((ArrayList) this.u).size();
            float fLLLII = (14 + 32.0f + LLLII()) * C0SOF.LIZJ();
            ToolbarScrollView toolbarScrollView = this.k;
            ViewGroup viewGroup = null;
            if (toolbarScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
                toolbarScrollView = null;
            }
            float maxHeight = toolbarScrollView.getMaxHeight();
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                viewGroup2 = null;
            }
            float fMin = Math.min(maxHeight, (viewGroup2.getChildCount() - size) * fLLLII);
            ToolbarScrollView toolbarScrollView2 = this.k;
            if (toolbarScrollView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
                toolbarScrollView2 = null;
            }
            float maxHeight2 = toolbarScrollView2.getMaxHeight();
            ViewGroup viewGroup3 = this.i;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                viewGroup3 = null;
            }
            float fMin2 = Math.min(maxHeight2, viewGroup3.getChildCount() * fLLLII) - fMin;
            ViewGroup viewGroup4 = this.j;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                viewGroup4 = null;
            }
            viewGroup4.setTranslationY(-fMin2);
            ToolbarScrollView toolbarScrollView3 = this.k;
            if (toolbarScrollView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
                toolbarScrollView3 = null;
            }
            float maxHeight3 = toolbarScrollView3.getMaxHeight();
            ViewGroup viewGroup5 = this.i;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                viewGroup5 = null;
            }
            float fMin3 = fMin - Math.min(maxHeight3, (viewGroup5.getChildCount() - size2) * fLLLII);
            if (fMin3 != 0.0f) {
                List<Animator> list3 = this.w;
                ViewGroup viewGroup6 = this.j;
                if (viewGroup6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                    viewGroup6 = null;
                }
                float[] fArr = new float[2];
                ViewGroup viewGroup7 = this.j;
                if (viewGroup7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                    viewGroup7 = null;
                }
                fArr[0] = viewGroup7.getTranslationY();
                ViewGroup viewGroup8 = this.j;
                if (viewGroup8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                } else {
                    viewGroup = viewGroup8;
                }
                fArr[1] = viewGroup.getTranslationY() + (-fMin3);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup6, "translationY", fArr);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                ((ArrayList) list3).add(objectAnimatorOfFloat2);
            }
        }
        final List<? extends View> list4 = CollectionsKt___CollectionsKt.toList(this.u);
        final Set<? extends C0RDW> set = CollectionsKt___CollectionsKt.toSet(this.v);
        if (((ArrayList) this.w).isEmpty() && (((ArrayList) this.x).isEmpty() || !this.B)) {
            LLLIILIL(list4, c1395050mIW, set, false);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (this.B && (!((ArrayList) this.x).isEmpty())) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(400L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(200L);
            animatorSet2.playTogether(this.w);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new C1395150mIg() { // from class: X.0mIT
                public DelegateAnimatorListener _d_p;

                @Override // X.C1395150mIg, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    ViewGroup viewGroup9;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    booleanRef.element = true;
                    List<View> list5 = list4;
                    ToolbarSceneV3 toolbarSceneV3 = this;
                    Iterator<T> it = list5.iterator();
                    while (true) {
                        viewGroup9 = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        View view2 = (View) it.next();
                        ViewGroup viewGroup10 = toolbarSceneV3.h;
                        if (viewGroup10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                            viewGroup10 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup10, view2);
                        ViewGroup viewGroup11 = toolbarSceneV3.i;
                        if (viewGroup11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                            viewGroup11 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup11, view2);
                        ViewGroup viewGroup12 = toolbarSceneV3.j;
                        if (viewGroup12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                        } else {
                            viewGroup9 = viewGroup12;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup9, view2);
                    }
                    for (View view3 : ((LinkedHashMap) this.n).values()) {
                        view3.setTranslationY(0.0f);
                        view3.setAlpha(1.0f);
                    }
                    ViewGroup viewGroup13 = this.j;
                    if (viewGroup13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                    } else {
                        viewGroup9 = viewGroup13;
                    }
                    viewGroup9.setTranslationY(0.0f);
                }

                @Override // X.C1395150mIg, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    ViewGroup viewGroup9;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    booleanRef.element = true;
                    List<View> list5 = list4;
                    ToolbarSceneV3 toolbarSceneV3 = this;
                    Iterator<T> it = list5.iterator();
                    while (true) {
                        viewGroup9 = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        View view2 = (View) it.next();
                        ViewGroup viewGroup10 = toolbarSceneV3.h;
                        if (viewGroup10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                            viewGroup10 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup10, view2);
                        ViewGroup viewGroup11 = toolbarSceneV3.i;
                        if (viewGroup11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                            viewGroup11 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup11, view2);
                        ViewGroup viewGroup12 = toolbarSceneV3.j;
                        if (viewGroup12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                        } else {
                            viewGroup9 = viewGroup12;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup9, view2);
                    }
                    for (View view3 : ((LinkedHashMap) this.n).values()) {
                        view3.setTranslationY(0.0f);
                        view3.setAlpha(1.0f);
                    }
                    ViewGroup viewGroup13 = this.j;
                    if (viewGroup13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                    } else {
                        viewGroup9 = viewGroup13;
                    }
                    viewGroup9.setTranslationY(0.0f);
                }
            });
            List<Animator> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(animatorSet2);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.setDuration(200L);
            animatorSet3.playTogether(this.x);
            listMutableListOf.add(animatorSet3);
            animatorSet.playSequentially(listMutableListOf);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1395150mIg() { // from class: X.0mIV
                public DelegateAnimatorListener _d_p;

                @Override // X.C1395150mIg, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLLIILIL(list4, c1395050mIW, set, booleanRef.element);
                }

                @Override // X.C1395150mIg, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLLIILIL(list4, c1395050mIW, set, booleanRef.element);
                }
            });
            animatorSet.start();
            this.y = animatorSet;
            return;
        }
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setDuration(200L);
        animatorSet4.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet4.playTogether(this.w);
        animatorSet4.playSequentially(new Animator[0]);
        TimonTransmit.android_animation_Animator_addListener(animatorSet4, new C1395150mIg() { // from class: X.0mIX
            public DelegateAnimatorListener _d_p;

            @Override // X.C1395150mIg, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LLLIILIL(list4, c1395050mIW, set, false);
            }

            @Override // X.C1395150mIg, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LLLIILIL(list4, c1395050mIW, set, false);
            }
        });
        animatorSet4.start();
        this.y = animatorSet4;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C694510R5y c694510R5yLJFF;
        List<AbsToolbarItemConfiguration> allConfigs;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        super.onActivityCreated(bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0uh_res_0x7f0aaeb0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (ToolbarScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0uf_res_0x7f0aaeae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ToolbarScrollView toolbarScrollView = null;
        if (ToolbarOptimShowMoreWithShadow.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0ue_res_0x7f0aaead);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.f13030m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(new Drawable() { // from class: X.049r
                public final RectF LIZ = new RectF();
                public final Paint LIZIZ;
                public final Paint LIZJ;
                public final int[] LIZLLL;
                public final int[] LJ;
                public final float[] LJFF;

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -3;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i) {
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                }

                {
                    Paint paint = new Paint(1);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                    this.LIZIZ = paint;
                    this.LIZJ = new Paint(1);
                    this.LIZLLL = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000")};
                    this.LJ = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000")};
                    this.LJFF = new float[]{0.0f, 0.8f, 1.0f};
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    int iSaveLayer = canvas.saveLayer(this.LIZ, null);
                    canvas.drawRect(this.LIZ, this.LIZJ);
                    canvas.drawRect(this.LIZ, this.LIZIZ);
                    canvas.restoreToCount(iSaveLayer);
                }

                @Override // android.graphics.drawable.Drawable
                public final void onBoundsChange(Rect inBounds) {
                    Intrinsics.checkNotNullParameter(inBounds, "inBounds");
                    super.onBoundsChange(inBounds);
                    this.LIZ.set(inBounds);
                    Paint paint = this.LIZJ;
                    RectF rectF = this.LIZ;
                    paint.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, this.LIZLLL, (float[]) null, Shader.TileMode.CLAMP));
                    Paint paint2 = this.LIZIZ;
                    RectF rectF2 = this.LIZ;
                    paint2.setShader(new LinearGradient(0.0f, rectF2.top, 0.0f, rectF2.bottom, this.LJ, this.LJFF, Shader.TileMode.CLAMP));
                }
            });
        }
        ToolbarScrollView toolbarScrollView2 = this.k;
        if (toolbarScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
            toolbarScrollView2 = null;
        }
        toolbarScrollView2.setVerticalScrollBarEnabled(false);
        ToolbarScrollView toolbarScrollView3 = this.k;
        if (toolbarScrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
            toolbarScrollView3 = null;
        }
        toolbarScrollView3.setHorizontalScrollBarEnabled(false);
        ToolbarScrollView toolbarScrollView4 = this.k;
        if (toolbarScrollView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
            toolbarScrollView4 = null;
        }
        toolbarScrollView4.setFadingEdgeLength(C0SOF.LIZ(((Number) ToolbarOptimToolbarFadingEdgeLength.LIZ.getValue()).intValue()));
        ToolbarScrollView toolbarScrollView5 = this.k;
        if (toolbarScrollView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
            toolbarScrollView5 = null;
        }
        toolbarScrollView5.setForceToolbarContentDescUnder(this.g.LJIJI);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0ug_res_0x7f0aaeaf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0t__res_0x7f0aaea6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0t__res_0x7f0aaea5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            view = null;
        }
        if (view instanceof ConstraintLayout) {
            ConstraintSet constraintSet = new ConstraintSet();
            View view2 = this.l;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                view2 = null;
            }
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintSet.clone((ConstraintLayout) view2);
            constraintSet.clear(R.id._0t__res_0x7f0aaea6, 7);
            constraintSet.clear(R.id._0t__res_0x7f0aaea6, 6);
            constraintSet.connect(R.id._0t__res_0x7f0aaea6, 7, 0, 7);
            constraintSet.clear(R.id._0uh_res_0x7f0aaeb0, 7);
            constraintSet.clear(R.id._0uh_res_0x7f0aaeb0, 6);
            constraintSet.connect(R.id._0uh_res_0x7f0aaeb0, 7, 0, 7);
            constraintSet.clear(R.id._0t__res_0x7f0aaea5, 7);
            constraintSet.clear(R.id._0t__res_0x7f0aaea5, 6);
            constraintSet.connect(R.id._0t__res_0x7f0aaea5, 7, 0, 7);
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                view3 = null;
            }
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintSet.applyTo((ConstraintLayout) view3);
            ViewGroup viewGroup = this.i;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                viewGroup = null;
            }
            ((LinearLayout) viewGroup).setGravity(1);
        }
        int iDip2Px = (int) UIUtils.dip2Px(requireActivity(), C681920QiB.LIZ(300));
        if (ToolbarOptimShowMoreWithShadow.LIZ()) {
            View view4 = this.l;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                view4 = null;
            }
            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams5.rightMargin = 0;
                View view5 = this.l;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                    view5 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams5);
            }
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                viewGroup2 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams4.rightMargin = iDip2Px;
                ViewGroup viewGroup3 = this.h;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                    viewGroup3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams4);
            }
            ViewGroup viewGroup4 = this.j;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                viewGroup4 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = viewGroup4.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams3.rightMargin = iDip2Px;
                ViewGroup viewGroup5 = this.j;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                    viewGroup5 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, marginLayoutParams3);
            }
            ViewGroup viewGroup6 = this.i;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                viewGroup6 = null;
            }
            ViewGroup.LayoutParams layoutParams4 = viewGroup6.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams2.rightMargin = iDip2Px;
                ViewGroup viewGroup7 = this.i;
                if (viewGroup7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                    viewGroup7 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup7, marginLayoutParams2);
            }
        } else {
            View view6 = this.l;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                view6 = null;
            }
            ViewGroup.LayoutParams layoutParams5 = view6.getLayoutParams();
            if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                marginLayoutParams.rightMargin = iDip2Px;
                View view7 = this.l;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                    view7 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, marginLayoutParams);
            }
        }
        LLLLIL();
        InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN != null && (allConfigs = interfaceC1394960mIN.getAllConfigs()) != null) {
            for (AbsToolbarItemConfiguration absToolbarItemConfiguration : allConfigs) {
                if (!absToolbarItemConfiguration.e) {
                    absToolbarItemConfiguration.LJIIL();
                    absToolbarItemConfiguration.e = true;
                }
                absToolbarItemConfiguration.LIZIZ(this.g.LJFF.LIZ);
            }
        }
        C0RE3 c0re3 = this.g;
        c0re3.LJI.LIZIZ(c0re3.LJFF.LIZ);
        ToolbarMoreConfig toolbarMoreConfig = this.g.LJI;
        if (!toolbarMoreConfig.e) {
            toolbarMoreConfig.LJIIL();
            toolbarMoreConfig.e = true;
        }
        InterfaceC1394960mIN interfaceC1394960mIN2 = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN2 != null && (c694510R5yLJFF = interfaceC1394960mIN2.LJFF()) != null) {
            c694510R5yLJFF.LJ(new AObjectS289S0100000_29(this, 26));
        }
        ToolbarScrollView toolbarScrollView6 = this.k;
        if (toolbarScrollView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
            toolbarScrollView6 = null;
        }
        toolbarScrollView6.setOnScrollStopListener(new InterfaceC1395200mIl() { // from class: com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3$initToolbarUIObservers$2
            @Override // X.InterfaceC1395200mIl
            public final void onScrollStop() {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29(this.LIZ, 765));
            }
        });
        ToolbarScrollView toolbarScrollView7 = this.k;
        if (toolbarScrollView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
        } else {
            toolbarScrollView = toolbarScrollView7;
        }
        toolbarScrollView.setOnScrollChanged(new InterfaceC1395250mIq() { // from class: X.0mIa
            @Override // X.InterfaceC1395250mIq
            public final void LIZ() {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29(this.LIZ, 766));
            }

            @Override // X.InterfaceC1395250mIq
            public final void LIZIZ(Integer num) {
                this.LIZ.f.Cd0(num, true);
            }
        });
    }

    @Override // X.AbstractC1394950mIM
    public final void LLJZIJLIL(int i, boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int iLJIILIIL;
        View view = this.l;
        ViewGroup viewGroup = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (z) {
                iLJIILIIL = C706770RhA.LJIILIIL(requireSceneContext());
            } else {
                iLJIILIIL = 0;
            }
            marginLayoutParams3.topMargin = iLJIILIIL + i;
            View view2 = this.l;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams3);
        }
        if (this.f.getPageType() == 2 && !z && ToolbarOptimShowMoreWithShadow.LIZ()) {
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                view3 = null;
            }
            int iDip2Px = (int) UIUtils.dip2Px(view3.getContext(), 3.0f);
            View view4 = this.l;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                view4 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.topMargin = i - iDip2Px;
                View view5 = this.l;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
                    view5 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams2);
            }
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                viewGroup2 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.topMargin = iDip2Px;
                ViewGroup viewGroup3 = this.h;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                } else {
                    viewGroup = viewGroup3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            }
        }
        LLLLLJLJLL();
    }

    public final void LLLIZZ(C1395050mIW c1395050mIW, boolean z) {
        float fFloatValue;
        IntProgression intProgressionDownTo;
        int i;
        float fFloatValue2;
        int iLLLLIILL = LLLLIILL();
        boolean z2 = false;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < iLLLLIILL) {
                if (i3 == c1395050mIW.LIZIZ) {
                    break;
                }
                if (!((ArrayList) this.u).contains(LLLLIILLL(i2))) {
                    i3++;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        View viewLLLLIILLL = LLLLIILLL(i2);
        ViewGroup viewGroup = this.h;
        Object obj = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLLLLIILLL);
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewLLLLIILLL);
        ViewGroup viewGroup3 = this.j;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
            viewGroup3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, viewLLLLIILLL);
        int iLLLLIILL2 = LLLLIILL();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 < iLLLLIILL2) {
                if (i5 == c1395050mIW.LIZJ) {
                    break;
                }
                if (!((ArrayList) this.u).contains(LLLLIILLL(i4))) {
                    i5++;
                }
                i4++;
            } else {
                i4 = 0;
                break;
            }
        }
        Iterator it = ((LinkedHashMap) this.n).keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((LinkedHashMap) this.n).get(next), viewLLLLIILLL)) {
                obj = next;
                break;
            }
        }
        Intrinsics.checkNotNull(obj);
        C0RDW c0rdw = (C0RDW) obj;
        LLL(this.g.LJIIIZ, c0rdw, i4);
        this.v.add(c0rdw);
        if (LLLLLIL(2) && !z) {
            float fDip2Px = UIUtils.dip2Px(requireActivity(), 14 + 32.0f + LLLII());
            float f = (i4 - i2) * fDip2Px;
            viewLLLLIILLL.setTranslationY(viewLLLLIILLL.getTranslationY() - f);
            Map<View, Float> map = this.A;
            Float f2 = (Float) ((LinkedHashMap) map).get(viewLLLLIILLL);
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            map.put(viewLLLLIILLL, Float.valueOf(fFloatValue + f));
            if (i4 > i2) {
                z2 = true;
                intProgressionDownTo = RangesKt___RangesKt.until(i2, i4);
            } else {
                intProgressionDownTo = RangesKt___RangesKt.downTo(i2, i4 + 1);
            }
            int first = intProgressionDownTo.getFirst();
            int last = intProgressionDownTo.getLast();
            int step = intProgressionDownTo.getStep();
            if (step > 0) {
                if (first > last) {
                    return;
                }
            } else if (step >= 0 || last > first) {
                return;
            }
            while (true) {
                View viewLLLLIILLL2 = LLLLIILLL(first);
                float translationY = viewLLLLIILLL2.getTranslationY();
                int i6 = -1;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                viewLLLLIILLL2.setTranslationY(translationY + (i * fDip2Px));
                Map<View, Float> map2 = this.A;
                Float f3 = (Float) ((LinkedHashMap) map2).get(viewLLLLIILLL2);
                if (f3 != null) {
                    fFloatValue2 = f3.floatValue();
                } else {
                    fFloatValue2 = 0.0f;
                }
                if (!z2) {
                    i6 = 1;
                }
                map2.put(viewLLLLIILLL2, Float.valueOf(fFloatValue2 + (i6 * fDip2Px)));
                if (first == last) {
                    return;
                } else {
                    first += step;
                }
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C0RE3 c0re3 = this.g;
        InterfaceC1395170mIi interfaceC1395170mIi = c0re3.LJIJ;
        if (interfaceC1395170mIi != null) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZ = interfaceC1395170mIi.LIZ(activityRequireActivity);
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return viewLIZ;
        }
        View viewLIZ2 = ((C1180380giH) c0re3.LJIILLIIL).LIZ(R.layout.__res_0x7f0d034d);
        Intrinsics.checkNotNull(viewLIZ2, "null cannot be cast to non-null type android.view.ViewGroup");
        return viewLIZ2;
    }

    public final void LLL(InterfaceC1394870mIE interfaceC1394870mIE, C0RDW c0rdw, int i) {
        View view = (View) ((LinkedHashMap) this.n).get(c0rdw);
        int i2 = C696460RDl.LIZ[interfaceC1394870mIE.LIZ(c0rdw).ordinal()];
        ViewGroup viewGroup = null;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    ViewGroup viewGroup2 = this.j;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                        viewGroup2 = null;
                    }
                    ViewGroup viewGroup3 = this.h;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                        viewGroup3 = null;
                    }
                    int childCount = i - viewGroup3.getChildCount();
                    ViewGroup viewGroup4 = this.i;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                    } else {
                        viewGroup = viewGroup4;
                    }
                    viewGroup2.addView(view, childCount - viewGroup.getChildCount());
                    return;
                }
                return;
            }
            ViewGroup viewGroup5 = this.i;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                viewGroup5 = null;
            }
            ViewGroup viewGroup6 = this.h;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
            } else {
                viewGroup = viewGroup6;
            }
            viewGroup5.addView(view, i - viewGroup.getChildCount());
            return;
        }
        ViewGroup viewGroup7 = this.h;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
        } else {
            viewGroup = viewGroup7;
        }
        viewGroup.addView(view, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarSceneV3(ObjectContainer diContainer, C0UCM toolbarApi, C0RE3 componentConfig) {
        super(toolbarApi, componentConfig);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(toolbarApi, "toolbarApi");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        this.e = diContainer;
        this.f = toolbarApi;
        this.g = componentConfig;
        this.n = new LinkedHashMap();
        this.o = new LinkedHashMap();
        this.p = new LinkedHashMap();
        this.q = new LinkedHashMap();
        this.r = new LinkedHashMap();
        this.s = new ArrayList();
        this.f13031t = new ArrayList();
        this.u = new ArrayList();
        this.v = new LinkedHashSet();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.A = new LinkedHashMap();
        this.B = ((Boolean) StudioCreateCameraSpecificationsRecordSideBar.LIZ.getValue()).booleanValue();
        this.C = new ArrayList();
    }

    public final void LLLJIL(C1395050mIW c1395050mIW, boolean z, boolean z2) {
        float fFloatValue;
        float alpha;
        int iLLLLIILL = LLLLIILL();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < iLLLLIILL) {
                if (i2 == c1395050mIW.LIZIZ) {
                    break;
                }
                if (!((ArrayList) this.u).contains(LLLLIILLL(i))) {
                    i2++;
                }
                i++;
            } else {
                i = 0;
                break;
            }
        }
        int i3 = c1395050mIW.LIZJ;
        int iLLLLIILL2 = LLLLIILL();
        if (i <= iLLLLIILL2) {
            int i4 = i;
            while (true) {
                if (i3 == 0) {
                    i = i4 - 1;
                    break;
                }
                View viewLLLLIILLL = LLLLIILLL(i4);
                if (!((ArrayList) this.u).contains(viewLLLLIILLL)) {
                    ((ArrayList) this.u).add(viewLLLLIILLL);
                    i3--;
                    SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLLIILLL, R.id.iv_icon);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLLIILLL, R.id._2f7_res_0x7f0ab900);
                    if (this.B && z && z2) {
                        List<Animator> list = this.w;
                        float[] fArr = new float[2];
                        if (smartImageView != null) {
                            alpha = smartImageView.getAlpha();
                        } else {
                            alpha = 1.0f;
                        }
                        fArr[0] = alpha;
                        fArr[1] = 0.0f;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(smartImageView, textView, 44));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lHR
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ViewGroup viewGroup = this.a.j;
                                if (viewGroup == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                                    viewGroup = null;
                                }
                                viewGroup.setTranslationY(0.0f);
                            }
                        });
                        ((ArrayList) list).add(valueAnimatorOfFloat);
                    } else if (LLLLLIL(3) && !z) {
                        List<Animator> list2 = this.w;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLLLLIILLL, "alpha", viewLLLLIILLL.getAlpha(), 0.0f);
                        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                        ((ArrayList) list2).add(objectAnimatorOfFloat);
                    }
                }
                if (i4 == iLLLLIILL2) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (LLLLLIL(3) && !z) {
            float fDip2Px = UIUtils.dip2Px(requireActivity(), 14 + 32.0f + LLLII());
            int iLLLLIILL3 = LLLLIILL();
            for (int i5 = i + 1; i5 < iLLLLIILL3; i5++) {
                View viewLLLLIILLL2 = LLLLIILLL(i5);
                Map<C0RDW, View> map = this.n;
                ToolbarMoreConfig.v.getClass();
                if (!Intrinsics.areEqual(viewLLLLIILLL2, ((LinkedHashMap) map).get(ToolbarMoreConfig.x))) {
                    Map<View, Float> map2 = this.A;
                    Float f = (Float) ((LinkedHashMap) map2).get(viewLLLLIILLL2);
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    map2.put(viewLLLLIILLL2, Float.valueOf(fFloatValue + ((-fDip2Px) * c1395050mIW.LIZJ)));
                }
            }
        }
    }

    public final void LLLIILIL(List<? extends View> list, C1395050mIW c1395050mIW, Set<? extends C0RDW> set, boolean z) {
        C1395010mIS c1395010mISLIZIZ;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLJIIJJI;
        View view = null;
        if (!z) {
            for (View view2 : list) {
                ViewGroup viewGroup = this.h;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarPermanentItemContainer");
                    viewGroup = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
                ViewGroup viewGroup2 = this.i;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollItemContainer");
                    viewGroup2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view2);
                ViewGroup viewGroup3 = this.j;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                    viewGroup3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view2);
            }
        }
        for (View view3 : ((LinkedHashMap) this.n).values()) {
            view3.setTranslationY(0.0f);
            view3.setAlpha(1.0f);
        }
        ViewGroup viewGroup4 = this.j;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
            viewGroup4 = null;
        }
        viewGroup4.setTranslationY(0.0f);
        int i = 0;
        for (Object obj : c1395050mIW.LJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0RDW c0rdw = (C0RDW) obj;
            InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
            if (interfaceC1394960mIN != null) {
                c1395010mISLIZIZ = interfaceC1394960mIN.LIZIZ(c0rdw);
            } else {
                c1395010mISLIZIZ = null;
            }
            InterfaceC1394960mIN interfaceC1394960mIN2 = this.g.LJFF.LIZ;
            if (interfaceC1394960mIN2 != null) {
                absToolbarItemConfigurationLJIIJJI = interfaceC1394960mIN2.LJIIJJI(c0rdw);
            } else {
                absToolbarItemConfigurationLJIIJJI = null;
            }
            if (set.contains(c0rdw)) {
                LLLILZLLLI(c1395010mISLIZIZ, absToolbarItemConfigurationLJIIJJI, (View) ((LinkedHashMap) this.n).get(c0rdw), i);
            } else if (c1395050mIW.LIZLLL.indexOf(c0rdw) != i) {
                LLLILZLLLI(c1395010mISLIZIZ, absToolbarItemConfigurationLJIIJJI, (View) ((LinkedHashMap) this.n).get(c0rdw), i);
            }
            i = i2;
        }
        if (C183000gL.LIZ()) {
            View view4 = this.l;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRoot");
            } else {
                view = view4;
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0mIf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLLILLIL();
                }
            });
        }
    }

    public final void LLLILZLLLI(C1395010mIS c1395010mIS, AbsToolbarItemConfiguration absToolbarItemConfiguration, final View view, int i) {
        final AbsToolbarItemConfiguration absToolbarItemConfiguration2;
        if (c1395010mIS == null || (absToolbarItemConfiguration2 = absToolbarItemConfiguration) == null || view == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        final SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2f7_res_0x7f0ab900);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        final TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (c1395010mIS.q) {
            ThreadExtensionKt.LIZLLL(6L, new ALambdaS303S0300000_29(absToolbarItemConfiguration2, lottieAnimationView, smartImageView, 22));
        }
        if (c1395010mIS.r) {
            ThreadExtensionKt.LIZLLL(6L, new ALambdaS554S0200000_29(absToolbarItemConfiguration2, textView, 70));
        }
        InterfaceC691220QxB interfaceC691220QxB = this.g.LJFF.LIZIZ;
        if (interfaceC691220QxB != null && interfaceC691220QxB.LJI(absToolbarItemConfiguration2) && !C183000gL.LIZ()) {
            absToolbarItemConfiguration2 = absToolbarItemConfiguration2;
            smartImageView = smartImageView;
            textView = textView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0mIU
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ToolbarScrollView toolbarScrollView = this.a.k;
                    if (toolbarScrollView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarScrollView");
                        toolbarScrollView = null;
                    }
                    if (toolbarScrollView.a != 2 && this.a.LLLLJ(view)) {
                        AbsToolbarItemConfiguration absToolbarItemConfiguration3 = absToolbarItemConfiguration2;
                        SmartImageView smartImageView2 = smartImageView;
                        TextView textView2 = textView;
                        Intrinsics.checkNotNull(this.a.g.LJFF.LIZIZ);
                        absToolbarItemConfiguration3.LJJ(smartImageView2, textView2);
                        InterfaceC691220QxB interfaceC691220QxB2 = this.a.g.LJFF.LIZIZ;
                        if (interfaceC691220QxB2 != null) {
                            interfaceC691220QxB2.LJFF(smartImageView, absToolbarItemConfiguration2);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                }
            });
            view.requestLayout();
        }
        if (c1395010mIS.i) {
            ThreadExtensionKt.LIZLLL(6L, new ALambdaS59S0500000_29(absToolbarItemConfiguration2, smartImageView, textView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, 2));
        } else {
            ThreadExtensionKt.LIZLLL(6L, new ALambdaS554S0200000_29(absToolbarItemConfiguration2, smartImageView, 71));
        }
        absToolbarItemConfiguration2.LJJJIL(smartImageView, textView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view);
        absToolbarItemConfiguration2.LJIJJ();
    }

    public final void LLLILZJ(C1395050mIW c1395050mIW, Map<C1395050mIW, ? extends List<? extends C0RDW>> map, boolean z, boolean z2) {
        int i;
        float fFloatValue;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLJIIJJI;
        Object obj = ((LinkedHashMap) map).get(c1395050mIW);
        Intrinsics.checkNotNull(obj);
        List list = (List) obj;
        int iLLLLIILL = LLLLIILL();
        if (iLLLLIILL >= 0) {
            int i2 = 0;
            i = 0;
            while (i2 != c1395050mIW.LIZIZ) {
                if (!((ArrayList) this.u).contains(LLLLIILLL(i))) {
                    i2++;
                }
                if (i != iLLLLIILL) {
                    i++;
                } else {
                    i = 0;
                    break;
                }
            }
        } else {
            i = 0;
            break;
        }
        int i3 = 0;
        for (Object obj2 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0RDW c0rdw = (C0RDW) obj2;
            this.v.add(c0rdw);
            InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
            C1395010mIS c1395010mISLIZIZ = null;
            if (interfaceC1394960mIN != null) {
                absToolbarItemConfigurationLJIIJJI = interfaceC1394960mIN.LJIIJJI(c0rdw);
            } else {
                absToolbarItemConfigurationLJIIJJI = null;
            }
            Intrinsics.checkNotNull(absToolbarItemConfigurationLJIIJJI);
            InterfaceC1394960mIN interfaceC1394960mIN2 = this.g.LJFF.LIZ;
            if (interfaceC1394960mIN2 != null) {
                c1395010mISLIZIZ = interfaceC1394960mIN2.LIZIZ(c0rdw);
            }
            Intrinsics.checkNotNull(c1395010mISLIZIZ);
            final View viewLLLFF = LLLFF(c1395050mIW.LJ.indexOf(c0rdw), c1395010mISLIZIZ, absToolbarItemConfigurationLJIIJJI, false);
            Intrinsics.checkNotNull(viewLLLFF);
            LLL(this.g.LJIIIZ, c0rdw, i3 + i);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLFF, R.id.iv_icon);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLLFF, R.id._2f7_res_0x7f0ab900);
            ((ArrayList) this.f13031t).add(viewLLLFF);
            float f = 1.0f;
            if (this.B && z && z2) {
                if (LLLLLIL(1)) {
                    if (c1395010mISLIZIZ.o != 1) {
                        f = 0.5f;
                    }
                    viewLLLFF.setVisibility(8);
                    List<Animator> list2 = this.x;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(smartImageView, textView, 43));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lHQ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            viewLLLFF.setVisibility(0);
                            ViewGroup viewGroup = this.j;
                            if (viewGroup == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("toolbarMoreItemContainer");
                                viewGroup = null;
                            }
                            viewGroup.setTranslationY(0.0f);
                        }
                    });
                    ((ArrayList) list2).add(valueAnimatorOfFloat);
                } else {
                    viewLLLFF.setAlpha(1.0f);
                }
            } else if (LLLLLIL(1) && !z) {
                viewLLLFF.setAlpha(0.0f);
                List<Animator> list3 = this.w;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLLLFF, "alpha", viewLLLFF.getAlpha(), 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                ((ArrayList) list3).add(objectAnimatorOfFloat);
            } else {
                viewLLLFF.setAlpha(1.0f);
            }
            i3 = i4;
        }
        if (LLLLLIL(1) && !z) {
            float fDip2Px = UIUtils.dip2Px(requireActivity(), 14 + 32.0f + LLLII());
            int iLLLLIILL2 = LLLLIILL();
            for (int i5 = i + c1395050mIW.LIZJ; i5 < iLLLLIILL2; i5++) {
                View viewLLLLIILLL = LLLLIILLL(i5);
                Intrinsics.checkNotNull(viewLLLLIILLL);
                Map<C0RDW, View> map2 = this.n;
                ToolbarMoreConfig.v.getClass();
                if (!Intrinsics.areEqual(viewLLLLIILLL, ((LinkedHashMap) map2).get(ToolbarMoreConfig.x))) {
                    viewLLLLIILLL.setTranslationY(viewLLLLIILLL.getTranslationY() - (c1395050mIW.LIZJ * fDip2Px));
                    Map<View, Float> map3 = this.A;
                    Float f2 = (Float) ((LinkedHashMap) map3).get(viewLLLLIILLL);
                    if (f2 != null) {
                        fFloatValue = f2.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    map3.put(viewLLLLIILLL, Float.valueOf(fFloatValue + (c1395050mIW.LIZJ * fDip2Px)));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LLLFF(int r23, X.C1395010mIS r24, final com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3.LLLFF(int, X.0mIS, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration, boolean):android.view.View");
    }
}
