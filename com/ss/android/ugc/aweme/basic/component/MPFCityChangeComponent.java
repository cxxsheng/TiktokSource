package com.ss.android.ugc.aweme.basic.component;

import X.AbstractC2209641BTj;
import X.C039G;
import X.C0O4K;
import X.C1000800c2d;
import X.C1006070cB8;
import X.C1006140cBF;
import X.C1007600cDb;
import X.C1021840caZ;
import X.C1318760kJT;
import X.C2209831BUc;
import X.C2250271Cve;
import X.C2401111IsM;
import X.C787770UoW;
import X.C851303Ee;
import X.InterfaceC1007590cDa;
import X.InterfaceC1021830caY;
import X.InterfaceC1340580ksf;
import Y.AObjectS161S0100000_23;
import Y.AObserverS253S0100000_23;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class MPFCityChangeComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 178));
    public boolean b;

    static {
        ArrayList arrayList = new ArrayList(4);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFCityChangeComponent";
    }

    public final boolean Qd() {
        Fragment curFragment;
        AbstractC2209641BTj abstractC2209641BTj = (AbstractC2209641BTj) this.a.getValue();
        if (abstractC2209641BTj != null) {
            curFragment = abstractC2209641BTj.getCurFragment();
        } else {
            curFragment = null;
        }
        if (BaseMainPageExperimentHelper.LIZJ()) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility == null) {
                return false;
            }
            return iMFPageAbility.z70();
        }
        if (!BaseMainPageExperimentHelper.LIZLLL()) {
            return false;
        }
        return C2401111IsM.LIZIZ.LLJJ(curFragment);
    }

    @Subscribe
    public final void onSetCityNameEvent(C1006070cB8 c1006070cB8) {
        String str;
        NearbyCities.CityBean cityBean;
        IComponent iComponent;
        ActivityResultCaller fragment = getFragment();
        String str2 = null;
        if (((fragment instanceof IComponent) && (iComponent = (IComponent) fragment) != null && !iComponent.isViewValid()) || !Qd()) {
            return;
        }
        if (c1006070cB8 != null && (cityBean = c1006070cB8.LIZ) != null) {
            str = cityBean.nearbyLabelName;
        } else {
            str = null;
            if (c1006070cB8 != null) {
            }
            LLI(str, str2, false);
        }
        NearbyCities.CityBean cityBean2 = c1006070cB8.LIZ;
        if (cityBean2 != null) {
            str2 = cityBean2.nearbyTabName;
        }
        LLI(str, str2, false);
    }

    public final void LLFZ(String str, boolean z) {
        IComponent iComponent;
        String title;
        InterfaceC1007590cDa interfaceC1007590cDa;
        ActivityResultCaller fragment = getFragment();
        String string = null;
        if (fragment instanceof IComponent) {
            iComponent = (IComponent) fragment;
        } else {
            iComponent = null;
        }
        if ((iComponent == null || iComponent.isViewValid()) && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeNearByTabName: ");
            sb.append(str);
            CrashlyticsWrapper.log("NearbyCityRefreshManage", StringBuilderCache.release(sb));
            if (C1007600cDb.LJFF() == 1) {
                InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    String strLJIJI = C2250271Cve.LIZIZ.LJIJI("NEARBY");
                    if (strLJIJI == null) {
                        strLJIJI = "";
                    }
                    title = bottomTabAbility.getTitle(strLJIJI);
                } else {
                    title = null;
                }
                if (TextUtils.equals(str, title)) {
                    return;
                }
                C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                if (c2401111IsM.LLLLLLLLLL()) {
                    Fragment fragment2 = getFragment();
                    if (fragment2 != null) {
                        string = fragment2.getString(R.string.__res_0x7f11300c);
                    }
                    C2209831BUc.LIZIZ(string);
                    return;
                }
                if (!SimpleLocationHelper.Companion.isLocationEnabled() && C1006140cBF.LJIIIZ() == null) {
                    Fragment fragment3 = getFragment();
                    if (fragment3 != null) {
                        string = fragment3.getString(R.string.__res_0x7f11300c);
                    }
                    C2209831BUc.LIZIZ(string);
                    return;
                }
                this.b = true;
                C2209831BUc.LIZJ(str, z);
                if (c2401111IsM.LJJIL() && c2401111IsM.LJ() && (interfaceC1007590cDa = (InterfaceC1007590cDa) C787770UoW.LIZ(getActivity(), InterfaceC1007590cDa.class)) != null) {
                    interfaceC1007590cDa.yD0(str);
                }
            }
        }
    }

    public final void LLI(String str, String str2, boolean z) {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getTabPosition("homepage_nearby") >= 0) {
            if (str != null && str.length() != 0) {
                if (!z) {
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    C1021840caZ.LIZ.qj(str);
                } else {
                    InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
                    C1021840caZ.LIZ.kj(str);
                }
            } else {
                return;
            }
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && bottomTabAbility.getTabPosition("homepage_nearby") >= 0) {
            LLFZ(str2, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            return;
        }
        if (i == 102) {
            MutableLiveData<NearbyCities.CityBean> mutableLiveData = ((C1000800c2d) ViewModelProviders.of(getActivity()).get(C1000800c2d.class)).a;
            Fragment fragment = getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe(fragment, new AObjectS161S0100000_23(this, 15));
            MutableLiveData<NearbyCities.CityBean> mutableLiveData2 = ((C1000800c2d) ViewModelProviders.of(getActivity()).get(C1000800c2d.class)).b;
            Fragment fragment2 = getFragment();
            Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData2.observe(fragment2, new AObjectS161S0100000_23(this, 16));
            MutableLiveData<Boolean> mutableLiveData3 = ((C1000800c2d) ViewModelProviders.of(getActivity()).get(C1000800c2d.class)).c;
            Fragment fragment3 = getFragment();
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData3.observe(fragment3, new C851303Ee(new ALambdaS907S0100000_23(this, 185)));
            C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getFragment()).al1("changeNearByTabName", new AObserverS253S0100000_23(this, 5), false);
            return;
        }
        if (i == 103) {
            NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
            if ((cityBeanLJIIIZ != null || (cityBeanLJIIIZ = C1006140cBF.LIZ()) != null) && !this.b) {
                LLFZ(cityBeanLJIIIZ.nearbyTabName, false);
                return;
            }
            return;
        }
        if (i == 104) {
            EventBusWrapper.unregister(this);
        }
    }
}
