package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1006140cBF;
import X.C1009660cGv;
import X.C1166704ac;
import X.C788130Up6;
import X.C973460bKX;
import X.C973590bKk;
import X.C975700bO9;
import X.C980760bWJ;
import X.C982030bYM;
import X.C985940bef;
import X.C987380bgz;
import X.C990090blM;
import X.C990460blx;
import X.C996820bwD;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC975600bNz;
import X.InterfaceC980940bWb;
import X.InterfaceC987320bgt;
import X.InterfaceC987370bgy;
import X.InterfaceC987420bh3;
import X.InterfaceC987450bh6;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.basic.experiment.TopToolConfig;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes17.dex */
public final class NearbyC2CitySelectorComponent extends AbstractC981210bX2 implements InterfaceC973700bKv, InterfaceC987420bh3 {
    public final Lazy i;
    public final Lazy j;
    public Boolean k;

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC987420bh3
    public final View N2() {
        InterfaceC987370bgy interfaceC987370bgy = ((C987380bgz) this.j.getValue()).a;
        if (interfaceC987370bgy != null) {
            return interfaceC987370bgy.N2();
        }
        return null;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroyView() {
        super.onDestroyView();
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC987420bh3.class, this);
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LIZIZ(this);
        }
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJII(C973460bKX data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        NearbyCities.CityBean cityBean = data.e;
        if (cityBean != null) {
            if (C1006140cBF.LJIIJ(this.a.getPageType()) != null) {
                z = true;
            } else {
                z = false;
            }
            boolean zLIZ = C985940bef.LIZ(this.k, z);
            this.k = Boolean.valueOf(z);
            C1009660cGv.LIZ(new C990090blM(cityBean, 0, this.a.getPageType(), zLIZ));
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        View view2;
        String str;
        FrameLayout topLeftContainer;
        InterfaceC987450bh6 interfaceC987450bh6LJ;
        MutableLiveData<String> mutableLiveDataLJII;
        ViewGroup viewGroup = (ViewGroup) this.i.getValue();
        if (viewGroup != null) {
            ((C987380bgz) this.j.getValue()).Yk1(viewGroup);
        }
        TopToolConfig topToolConfig = GrouponTopToolEntranceExp.LIZ;
        if (!GrouponTopToolEntranceExp.LIZ(this.a.getPageType()) && (interfaceC987450bh6LJ = this.a.LJ()) != null && (mutableLiveDataLJII = interfaceC987450bh6LJ.LJII()) != null) {
            mutableLiveDataLJII.observe(this.a.getLifecycleOwner(), new C1166704ac(new ALambdaS907S0100000_23(this, 114)));
        }
        ((C980760bWJ) new ViewModelLazy(Reflection.getOrCreateKotlinClass(C980760bWJ.class), new ALambdaS854S0100000_23((Function0) new ALambdaS854S0100000_23((Fragment) this.a.getFragment(), 114), 115), AFLambdaS321S0000000_23.get$arr$(93)).getValue()).j.observe(this.a.getLifecycleOwner(), new C1166704ac(new ALambdaS907S0100000_23(this, 115)));
        if (GrouponTopToolEntranceExp.LIZ(this.a.getPageType())) {
            View view3 = (View) this.i.getValue();
            if (view3 != null) {
                ViewExtensionsKt.LJIIIZ(view3);
                InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.a.getLifecycleOwner());
                if (interfaceC987320bgtLIZ != null && (topLeftContainer = interfaceC987320bgtLIZ.getTopLeftContainer()) != null) {
                    C996820bwD.LIZIZ(topLeftContainer, -1);
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    topLeftContainer.addView(view3, layoutParams);
                }
            }
        } else if (GrouponTopToolEntranceExp.LIZIZ(this.e) && (view2 = (View) this.i.getValue()) != null) {
            int iLIZIZ = DimensUtilKt.LIZIZ(5);
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iLIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
            }
        }
        if (C1006140cBF.LJIIJ(this.a.getPageType()) != null) {
            NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(this.a.getPageType());
            if (cityBeanLJIIJ != null) {
                str = cityBeanLJIIJ.grouponCityName;
            } else {
                return;
            }
        } else {
            NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(this.a.getPageType());
            if (cityBeanLIZIZ == null) {
                return;
            } else {
                str = cityBeanLIZIZ.grouponCityName;
            }
        }
        if (str != null && str.length() != 0) {
            ((C987380bgz) this.j.getValue()).al1(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2CitySelectorComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS548S0200000_23(nearbyC2Context, this, 12));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(nearbyC2Context, 118));
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = this.a.getLifecycleOwner();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC987420bh3.class, this, lifecycleOwner);
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LJIIIIZZ(this);
        }
    }
}
