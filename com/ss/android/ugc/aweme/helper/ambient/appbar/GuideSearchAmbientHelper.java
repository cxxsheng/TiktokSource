package com.ss.android.ugc.aweme.helper.ambient.appbar;

import X.C0ZIJ;
import X.C1170870gSw;
import X.C1177660gdt;
import X.C1179730ghE;
import X.C1179740ghF;
import X.C1179750ghG;
import X.C1185720gqt;
import X.InterfaceC1177720gdz;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.absettings.SearchGSOptimize;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.ResourceHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GuideSearchAmbientHelper implements IGuideSearchAmbientHelper {
    public static final C1177660gdt LJIIL = new C1177660gdt(8, 12);
    public final TextView LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public Drawable LJFF;
    public Drawable LJI;
    public Drawable LJII;
    public Drawable LJIIIIZZ;
    public final C1179730ghE LJIIIZ;
    public final C1179740ghF LJIIJ;
    public final Lazy LJIIJJI;

    @Override // com.ss.android.ugc.aweme.helper.ambient.appbar.IGuideSearchAmbientHelper
    public final void reset() {
        PropertyManager propertyManager;
        FragmentActivity fragmentActivity = (FragmentActivity) this.LJIIJJI.getValue();
        if (fragmentActivity != null && (propertyManager = C0ZIJ.LIZIZ(fragmentActivity).a) != null) {
            propertyManager.fl1(this.LJIIIZ);
            propertyManager.fl1(this.LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.helper.ambient.appbar.IGuideSearchAmbientHelper
    public final void LIZJ() {
        FragmentActivity fragmentActivity = (FragmentActivity) this.LJIIJJI.getValue();
        if (fragmentActivity != null && C0ZIJ.LIZIZ(fragmentActivity).a != null) {
            PropertyManager.hl1(true, this.LJIIIZ, this.LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.helper.ambient.appbar.IGuideSearchAmbientHelper
    public final void updateResourcesLite(ResourceHolder resourceHolder) {
        if (resourceHolder == null) {
            return;
        }
        this.LIZIZ = resourceHolder.getMSelectedTextColorOrigin();
        this.LIZJ = resourceHolder.getMUnselectedTextColorOrigin();
        this.LJFF = resourceHolder.getMSelectTextBgOrigin();
        this.LJII = resourceHolder.getMUnSelectTextBgOrigin();
        this.LIZLLL = resourceHolder.getMSelectedTextColorInAmbient();
        this.LJ = resourceHolder.getMUnSelectedColorInAmbient();
        this.LJI = resourceHolder.getMSelectTextBgInAmbient();
        this.LJIIIIZZ = resourceHolder.getMUnSelectTextBgInAmbient();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    @Override // com.ss.android.ugc.aweme.helper.ambient.appbar.IGuideSearchAmbientHelper
    public final void LIZ(boolean z) {
        PropertyManager propertyManager;
        int i;
        int i2;
        Drawable drawable;
        Drawable drawable2;
        FragmentActivity fragmentActivity = (FragmentActivity) this.LJIIJJI.getValue();
        if (fragmentActivity == null || (propertyManager = C0ZIJ.LIZIZ(fragmentActivity).a) == null) {
            return;
        }
        if (z) {
            i = this.LIZIZ;
            i2 = this.LIZLLL;
            drawable = this.LJFF;
            drawable2 = this.LJI;
        } else {
            i = this.LIZJ;
            i2 = this.LJ;
            drawable = this.LJII;
            drawable2 = this.LJIIIIZZ;
        }
        this.LJIIIZ.LIZ = Integer.valueOf(i);
        this.LJIIIZ.LIZIZ = Integer.valueOf(i2);
        C1179740ghF c1179740ghF = this.LJIIJ;
        ((C1179750ghG) c1179740ghF.LIZ).LIZ = drawable;
        ((C1179750ghG) c1179740ghF.LIZIZ).LIZ = drawable2;
        propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJIIIZ, c1179740ghF});
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ghE] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ghF] */
    public GuideSearchAmbientHelper(TextView textView, int i, int i2, int i3, int i4, ResourceHolder resourceHolder) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = textView;
        final C1185720gqt c1185720gqt = new C1185720gqt();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 335));
        if (SearchGSOptimize.LIZ()) {
            if (resourceHolder != null) {
                updateResourcesLite(resourceHolder);
            }
        } else {
            LIZIZ(i, i2, i3, i4, i, i2, i3, i4, true);
        }
        this.LJIIIZ = new PropertyHolder<Integer>(c1185720gqt) { // from class: X.0ghE
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(Integer num) {
                this.LJII.LIZ.setTextColor(num.intValue());
            }
        };
        final C1179750ghG c1179750ghG = new C1179750ghG();
        final C1179750ghG c1179750ghG2 = new C1179750ghG();
        this.LJIIJ = new PropertyHolder<C1179750ghG>(c1179750ghG, c1179750ghG2) { // from class: X.0ghF
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(C1179750ghG c1179750ghG3) {
                Drawable drawableNewDrawable;
                Drawable.ConstantState constantState;
                C1179750ghG property = c1179750ghG3;
                Intrinsics.checkNotNullParameter(property, "property");
                if (SearchGSOptimize.LIZ()) {
                    TextView textView2 = this.LJII.LIZ;
                    Drawable drawable = property.LIZ;
                    if (drawable != null && (constantState = drawable.getConstantState()) != null) {
                        drawableNewDrawable = constantState.newDrawable();
                    } else {
                        drawableNewDrawable = null;
                    }
                    textView2.setBackground(drawableNewDrawable);
                    return;
                }
                this.LJII.LIZ.setBackground(property.LIZ);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.helper.ambient.appbar.IGuideSearchAmbientHelper
    public final void LIZIZ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), i);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), i2);
        this.LJFF = ContextCompat.getDrawable(this.LIZ.getContext(), i3);
        this.LJII = ContextCompat.getDrawable(this.LIZ.getContext(), i4);
        if (z) {
            Integer numLIZJ = C1170870gSw.LIZJ(this.LIZ.getContext(), i5);
            if (numLIZJ != null) {
                this.LIZLLL = numLIZJ.intValue();
            }
            Integer numLIZJ2 = C1170870gSw.LIZJ(this.LIZ.getContext(), i6);
            if (numLIZJ2 != null) {
                this.LJ = numLIZJ2.intValue();
            }
            Drawable drawableLIZLLL = C1170870gSw.LIZLLL(this.LIZ.getContext(), i7);
            if (drawableLIZLLL != null) {
                this.LJI = drawableLIZLLL;
            }
            Drawable drawableLIZLLL2 = C1170870gSw.LIZLLL(this.LIZ.getContext(), i8);
            if (drawableLIZLLL2 != null) {
                this.LJIIIIZZ = drawableLIZLLL2;
                return;
            }
            return;
        }
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), i5);
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), i6);
        this.LJI = ContextCompat.getDrawable(this.LIZ.getContext(), i7);
        this.LJIIIIZZ = ContextCompat.getDrawable(this.LIZ.getContext(), i8);
    }
}
