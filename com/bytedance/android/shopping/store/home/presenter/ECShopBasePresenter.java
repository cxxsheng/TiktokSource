package com.bytedance.android.shopping.store.home.presenter;

import X.C0NS2;
import X.C0NV6;
import X.C0NXQ;
import X.C0NYQ;
import X.C1886380z4z;
import X.C337620D5h;
import X.C598100NRd;
import X.C598120NRf;
import X.C599710NXi;
import X.C600620NaL;
import X.C612440NtP;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.store.home.entity.ECShopBrandHeaderStyleDto;
import com.bytedance.android.shopping.store.home.entity.StoreUITheme;
import com.facebook.drawee.view.GenericDraweeView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public abstract class ECShopBasePresenter extends AbsECShopPresenter {
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7226m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    public final boolean C0() {
        Fragment fragment = this.a;
        if (fragment == null || !fragment.isRemoving()) {
            return false;
        }
        return true;
    }

    public final Lifecycle E0() {
        return i0().getLifecycle();
    }

    public final int H0() {
        return ((Number) this.n.getValue()).intValue();
    }

    public final Activity o0() {
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        Intrinsics.checkNotNull(activityFindActivity);
        return activityFindActivity;
    }

    public final int w0() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final int x0() {
        return ((Number) this.q.getValue()).intValue();
    }

    public final int y0() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final float q0() {
        return RangesKt___RangesKt.coerceAtLeast(C337620D5h.LIZLLL(0.0f, d0().C1.getValue()), 0.0f);
    }

    public final float s0() {
        float fQ0 = q0();
        if (fQ0 >= 0.5f) {
            return 1.0f;
        }
        return RangesKt___RangesKt.coerceAtLeast(fQ0 / 0.5f, 0.0f);
    }

    public final boolean B0() {
        List<C598120NRf> list;
        AFLambdaS368S0000000_14 aFLambdaS368S0000000_14 = AFLambdaS368S0000000_14.get$arr$(146);
        C598100NRd value = d0().p.getValue();
        if (value != null && (list = value.LIZIZ) != null) {
            return C0NS2.LIZJ(list, Z(), aFLambdaS368S0000000_14);
        }
        return false;
    }

    public final boolean D0() {
        if (d0().Cl1()) {
            return C0NV6.LIZ;
        }
        if (d0().Dl1()) {
            if (C0NV6.LJ || C0NV6.LJFF) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int I0() {
        int iIntValue;
        int iIntValue2 = ((Number) this.f.getValue()).intValue();
        Integer value = d0().x2.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        return iIntValue2 + iIntValue + ((Number) this.h.getValue()).intValue();
    }

    public final int J0() {
        int iW0;
        int iIntValue;
        Integer value = d0().v2.getValue();
        int iW02 = 0;
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            int iY0 = y0();
            if (W()) {
                iW0 = w0();
            } else {
                iW0 = 0;
            }
            iIntValue = iY0 + iW0;
        }
        if (T()) {
            iW02 = w0();
        }
        return iIntValue + iW02 + I0();
    }

    public View K0() {
        View view = getView();
        while (view.getId() != 16908290 && (view.getParent() instanceof View)) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            view = (View) parent;
        }
        return view;
    }

    public final boolean L0() {
        Integer numLJ;
        C0NYQ c0nyq;
        boolean zB0 = B0();
        C0NXQ value = d0().f7288m.getValue();
        if (value != null && (c0nyq = value.LJII) != null) {
            numLJ = c0nyq.LJ();
        } else {
            numLJ = null;
        }
        if (zB0) {
            if (numLJ == null) {
                return false;
            }
        } else if (numLJ == null) {
            return zB0;
        }
        if (numLJ.intValue() != StoreUITheme.OLD.ordinal()) {
            return true;
        }
        return zB0;
    }

    public final boolean u0() {
        boolean z;
        boolean z2;
        C600620NaL c600620NaL;
        C599710NXi c599710NXi;
        C0NXQ value = d0().f7288m.getValue();
        if (value != null && (c599710NXi = value.LIZJ) != null) {
            z = c599710NXi.LJ;
        } else {
            z = false;
        }
        C0NXQ value2 = d0().f7288m.getValue();
        if (value2 != null && (c600620NaL = value2.LIZIZ) != null) {
            z2 = c600620NaL.LJFF;
        } else {
            z2 = true;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    public final int z0() {
        if (e0()) {
            return Math.abs(((Number) d0().H4.LIZJ.getValue()).intValue() - d0().H4.LIZLLL());
        }
        return 0;
    }

    public final ECUrlModel v0() {
        C0NYQ c0nyq;
        ECShopBrandHeaderStyleDto eCShopBrandHeaderStyleDto;
        if (Intrinsics.areEqual(d0().n.getValue(), Boolean.TRUE)) {
            C0NXQ value = d0().f7288m.getValue();
            if (value != null && (eCShopBrandHeaderStyleDto = value.LJIIJ) != null) {
                return eCShopBrandHeaderStyleDto.getHeaderBackgroundImg();
            }
            return null;
        }
        C0NXQ value2 = d0().f7288m.getValue();
        if (value2 != null && (c0nyq = value2.LJII) != null) {
            return c0nyq.LIZ();
        }
        return null;
    }

    public final void F0(String str) {
        ECRouterService.INSTANCE.openSchema(getQContext().context(), str);
    }

    public final float r0(float f) {
        float fQ0 = q0();
        if (fQ0 <= f) {
            return 0.0f;
        }
        return RangesKt___RangesKt.coerceAtMost((fQ0 - f) / (1.0f - f), 1.0f);
    }

    public ECShopBasePresenter(Fragment fragment) {
        super(fragment);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1018));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1015));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1013));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1014));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1021));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1017));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 384));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1016));
        this.f7226m = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1022));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1012));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1020));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 385));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1019));
        SharedUtils.Companion companion = SharedUtils.Companion;
        companion.getSCREEN_HEIGHT();
        companion.getPREFERRED_DIALOG_HEIGHT();
    }

    public static void p0(ECShopBasePresenter eCShopBasePresenter, GenericDraweeView draweeView, ECUrlModel eCUrlModel) {
        eCShopBasePresenter.getClass();
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        C1886380z4z.LJII.getClass();
        ImageHelper.LIZIZ(draweeView, eCUrlModel, C612440NtP.LIZLLL("ec_shop_home"), null, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void G0(com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter r14, java.lang.String r15, java.lang.String r16, java.lang.Integer r17, int r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter.G0(com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter, java.lang.String, java.lang.String, java.lang.Integer, int):void");
    }
}
