package com.bytedance.locallife.aweme.groupon.container.impl;

import X.C1007020cCf;
import X.C1B2O;
import X.C788130Up6;
import X.C980760bWJ;
import X.C981140bWv;
import X.C982030bYM;
import X.C988440bih;
import X.C989180bjt;
import X.C989320bk7;
import X.C989480bkN;
import X.C989600bkZ;
import X.C990460blx;
import X.C994460bsP;
import X.C995390btu;
import X.InterfaceC1002600c5X;
import X.InterfaceC202449143g;
import X.InterfaceC978810bTA;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC987320bgt;
import X.InterfaceC988490bim;
import X.InterfaceC989190bju;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.basic.experiment.TopToolConfig;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class NearbyC2BaseFragment extends C1B2O implements InterfaceC989190bju, InterfaceC980940bWb, IVideoFloatManager.AutoFloatEnable {
    public static final /* synthetic */ int x = 0;
    public NearbyContainerViewModel n;
    public InterfaceC1002600c5X o;
    public final /* synthetic */ C989480bkN l = new IVideoFloatManager.AutoFloatEnable() { // from class: X.0bkN
        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
        public final void finish() {
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
        public final String getRequestPage() {
            return "NearbyC2BaseFragment";
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
        public final boolean isAutoFloatEnable() {
            return true;
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public NearbyPageType f7938m = NearbyPageType.TAB_GROUP_BUY;
    public final NearbyDualThemeManager p = new NearbyDualThemeManager();
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 92));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 97));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(90));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7939t = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 96));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 94));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 95));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 93));

    public abstract C981140bWv IV();

    public void JV() {
    }

    @Override // X.InterfaceC202384140t
    public void Pf(InterfaceC202449143g interfaceC202449143g) {
    }

    @Override // X.InterfaceC980940bWb
    public InterfaceC980900bWX Qy() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final void finish() {
        getClass();
    }

    @Override // X.InterfaceC994470bsQ
    public final String getChannelName() {
        return "nearby";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        getClass();
        return "NearbyC2BaseFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/aweme/groupon/container/impl/NearbyC2BaseFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NearbyC2BaseFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        getClass();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC994470bsQ
    public final boolean l3() {
        return false;
    }

    @Override // X.C1B2O
    public boolean nf(boolean z) {
        return true;
    }

    @Override // X.InterfaceC980940bWb
    public InterfaceC988490bim rt() {
        return null;
    }

    @Override // X.InterfaceC994470bsQ
    public /* synthetic */ void s(String str, String str2) {
    }

    @Override // X.InterfaceC980940bWb
    public InterfaceC978810bTA uj() {
        return null;
    }

    @Override // X.InterfaceC989490bkO
    public void wU() {
    }

    @Override // X.InterfaceC994470bsQ
    public final boolean isDarkMode() {
        return this.p.LIZLLL();
    }

    public final C988440bih CV() {
        return (C988440bih) this.s.getValue();
    }

    public final C980760bWJ EV() {
        return (C980760bWJ) this.q.getValue();
    }

    public final InterfaceC1002600c5X FV() {
        InterfaceC1002600c5X interfaceC1002600c5X = this.o;
        if (interfaceC1002600c5X != null) {
            return interfaceC1002600c5X;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerAbility");
        return null;
    }

    public final C990460blx GV() {
        return (C990460blx) this.f7939t.getValue();
    }

    public final NearbyContainerViewModel HV() {
        NearbyContainerViewModel nearbyContainerViewModel = this.n;
        if (nearbyContainerViewModel != null) {
            return nearbyContainerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nearbyContainerVM");
        return null;
    }

    @Override // X.InterfaceC994480bsR
    public String f1() {
        if (this.f7938m == NearbyPageType.TAB_GROUP_BUY) {
            return "NearByFragmentGroupBuy";
        }
        return "NearByFragment";
    }

    @Override // X.InterfaceC989190bju
    public NearbyHalfDialogManager fj() {
        return (NearbyHalfDialogManager) this.v.getValue();
    }

    @Override // X.InterfaceC989190bju
    public CityChangeHandler gp() {
        return (CityChangeHandler) this.w.getValue();
    }

    @Override // X.InterfaceC980940bWb
    public C989600bkZ iA() {
        return (C989600bkZ) this.r.getValue();
    }

    @Override // X.InterfaceC980940bWb
    public C1007020cCf mO() {
        return (C1007020cCf) this.u.getValue();
    }

    @Override // X.InterfaceC989190bju, com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    public void onNearbyTabRefreshEvent(C994460bsP c994460bsP) {
        C989180bjt.onNearbyTabRefreshEvent(this, c994460bsP);
    }

    public final void KV(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
        this.f7938m = nearbyPageType;
    }

    public static final C1007020cCf BV(NearbyC2BaseFragment nearbyC2BaseFragment) {
        return (C1007020cCf) nearbyC2BaseFragment.u.getValue();
    }

    @Override // X.InterfaceC980940bWb
    public final <T extends IAbility> T nM(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx c990460blxGV = GV();
        c788130Up6.getClass();
        return (T) C788130Up6.LJFF(clazz, c990460blxGV);
    }

    public void onSetGroupChangeCityEvent(C989320bk7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ != this.f7938m) {
            return;
        }
        EV().j.postValue(event.LIZ.grouponCityName);
    }

    @Override // X.InterfaceC989190bju, com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    public void onChangeCityEvent(C995390btu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJFF != this.f7938m) {
            return;
        }
        if (event.LIZJ) {
            NearbyInnerCacheManager.a.LIZJ("city_change");
        }
        C980760bWJ c980760bWJEV = EV();
        c980760bWJEV.c = c980760bWJEV.al1();
        C980760bWJ c980760bWJEV2 = EV();
        c980760bWJEV2.getClass();
        c980760bWJEV2.d.setValue(event);
    }

    @Override // X.InterfaceC980940bWb
    public final <T extends IAbility> void Ok(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx c990460blxGV = GV();
        c788130Up6.getClass();
        C788130Up6.LIZ(clazz, ability, c990460blxGV);
    }

    public final void MV(int i, C990460blx c2LifecycleOwner) {
        Intrinsics.checkNotNullParameter(c2LifecycleOwner, "c2LifecycleOwner");
        TopToolConfig topToolConfig = GrouponTopToolEntranceExp.LIZ;
        if (GrouponTopToolEntranceExp.LIZIZ(this.f7938m)) {
            InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(c2LifecycleOwner);
            if (interfaceC987320bgtLIZ != null) {
                interfaceC987320bgtLIZ.Us0(i);
                return;
            }
            return;
        }
        InterfaceC987320bgt interfaceC987320bgtLIZ2 = C982030bYM.LIZIZ.LIZ(c2LifecycleOwner);
        if (interfaceC987320bgtLIZ2 == null) {
            return;
        }
        interfaceC987320bgtLIZ2.zn0(null, Integer.valueOf(i), null, null);
    }
}
