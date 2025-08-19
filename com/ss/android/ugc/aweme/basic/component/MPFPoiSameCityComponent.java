package com.ss.android.ugc.aweme.basic.component;

import X.C039G;
import X.C0O4K;
import X.C1001400c3b;
import X.C1006140cBF;
import X.C1007600cDb;
import X.C1021840caZ;
import X.C2209831BUc;
import X.C2244551CmQ;
import X.C2250271Cve;
import X.C2401111IsM;
import X.C787770UoW;
import X.InterfaceC1003850c7Y;
import X.InterfaceC1007590cDa;
import X.InterfaceC1021830caY;
import X.InterfaceC1294900jgz;
import X.InterfaceC1340580ksf;
import Y.ACallableS410S0100000_23;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner;
import com.ss.android.ugc.aweme.requestcombine.model.SameCityCombineModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MPFPoiSameCityComponent extends BaseComponent<ViewModel> implements InterfaceC1294900jgz, InterfaceC1003850c7Y {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 179));

    static {
        ArrayList arrayList = new ArrayList(3);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPoiSameCityComponent";
    }

    @Override // X.InterfaceC1003850c7Y
    public final void eQ() {
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        c2401111IsM.LLJ(0, "", "", c2401111IsM.LJJIIJ(NearbyPageType.TAB_NEARBY));
    }

    public final void LLFZ() {
        C2244551CmQ<?, ?> c2244551CmQ = (C2244551CmQ) this.a.getValue();
        if (c2244551CmQ != null) {
            Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
            requestTransaction.addRequest(NearbyServiceImpl.LIZIZ().LJJJJZ(c2244551CmQ));
            requestTransaction.commit();
        }
    }

    @Override // X.InterfaceC1294900jgz
    public final void onSettingCombileFetchSuccess() {
        SameCityCombineModel sameCityCombineModel = (SameCityCombineModel) ColdLaunchRequestCombiner.LIZ.getResponse("/aweme/v1/poi/samecity/active/");
        if (sameCityCombineModel != null) {
            if (sameCityCombineModel.getHttpCode() == 200) {
                jy0(sameCityCombineModel.getSameCityModel());
                return;
            } else if (sameCityCombineModel.getHttpCode() == 509) {
                return;
            }
        }
        new Throwable();
        LLFZ();
    }

    @Override // X.InterfaceC1294900jgz
    public final void onSettingCombileFetchError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LLFZ();
    }

    @Override // X.InterfaceC1003850c7Y
    public final void jy0(PoiSameCityActiveResponse poiSameCityActiveResponse) {
        String title;
        InterfaceC1007590cDa interfaceC1007590cDa;
        IComponent iComponent;
        if (poiSameCityActiveResponse == null) {
            if (C1021840caZ.LJI()) {
                C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                c2401111IsM.LLJ(2, "", "", c2401111IsM.LJJIIJ(NearbyPageType.TAB_NEARBY));
                return;
            }
            return;
        }
        if (poiSameCityActiveResponse.LJJLIIIJLJLI() != null) {
            C2401111IsM c2401111IsM2 = C2401111IsM.LIZIZ;
            NearbyCities.CityBean cityBeanLJJLIIIJLJLI = poiSameCityActiveResponse.LJJLIIIJLJLI();
            Intrinsics.checkNotNull(cityBeanLJJLIIIJLJLI);
            c2401111IsM2.LLJJL(cityBeanLJJLIIIJLJLI.l2ReCode);
            NearbyCities.CityBean cityBeanLJJLIIIJLJLI2 = poiSameCityActiveResponse.LJJLIIIJLJLI();
            Intrinsics.checkNotNull(cityBeanLJJLIIIJLJLI2);
            c2401111IsM2.LJLJLJ(cityBeanLJJLIIIJLJLI2.l2ReCodeList);
        }
        C2401111IsM c2401111IsM3 = C2401111IsM.LIZIZ;
        if (c2401111IsM3.LJJIIJ(NearbyPageType.TAB_NEARBY)) {
            NearbyCities.CityBean cityBeanLJJLIIIJLJLI3 = poiSameCityActiveResponse.LJJLIIIJLJLI();
            String str = C1001400c3b.LIZ;
            if (cityBeanLJJLIIIJLJLI3 != null) {
                c2401111IsM3.LLJ(1, cityBeanLJJLIIIJLJLI3.nearbyLabelName, str, true);
            } else {
                c2401111IsM3.LLJ(2, "", str, true);
            }
            CrashlyticsWrapper.log("NearbyTabTitle", "onPoiSameCityActiveRequestSuccess return for create");
            return;
        }
        NearbyCities.CityBean cityBeanLJJLIIIJLJLI4 = poiSameCityActiveResponse.LJJLIIIJLJLI();
        if (cityBeanLJJLIIIJLJLI4 != null) {
            Task.call(new ACallableS410S0100000_23(cityBeanLJJLIIIJLJLI4, 2), MobClickHelper.getExecutorService());
            String str2 = cityBeanLJJLIIIJLJLI4.nearbyTabName;
            if (!TextUtils.isEmpty(str2) && C1006140cBF.LJIIIZ() == null) {
                ActivityResultCaller fragment = getFragment();
                String string = null;
                if ((!(fragment instanceof IComponent) || (iComponent = (IComponent) fragment) == null || iComponent.isViewValid()) && !TextUtils.isEmpty(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("changeNearByTabName: ");
                    sb.append(str2);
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
                        if (!TextUtils.equals(str2, title)) {
                            if (c2401111IsM3.LLLLLLLLLL()) {
                                Fragment fragment2 = getFragment();
                                if (fragment2 != null) {
                                    string = fragment2.getString(R.string.__res_0x7f11300c);
                                }
                                C2209831BUc.LIZIZ(string);
                            } else if (!SimpleLocationHelper.Companion.isLocationEnabled() && C1006140cBF.LJIIIZ() == null) {
                                Fragment fragment3 = getFragment();
                                if (fragment3 != null) {
                                    string = fragment3.getString(R.string.__res_0x7f11300c);
                                }
                                C2209831BUc.LIZIZ(string);
                            } else {
                                C2209831BUc.LIZJ(str2, false);
                                if (c2401111IsM3.LJJIL() && c2401111IsM3.LJ() && (interfaceC1007590cDa = (InterfaceC1007590cDa) C787770UoW.LIZ(getActivity(), InterfaceC1007590cDa.class)) != null) {
                                    interfaceC1007590cDa.yD0(str2);
                                }
                            }
                        }
                    }
                }
            }
            c2401111IsM3.LLLLLL(poiSameCityActiveResponse);
        }
        if (!C1021840caZ.LJI()) {
            return;
        }
        if (cityBeanLJJLIIIJLJLI4 != null) {
            if (C1006140cBF.LJIIIZ() == null) {
                String str3 = C1001400c3b.LIZ;
                String str4 = cityBeanLJJLIIIJLJLI4.nearbyLabelName;
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && topTabAbility.getTabPosition("homepage_nearby") >= 0 && str4 != null && str4.length() != 0) {
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    C1021840caZ.LIZ.qj(str4);
                }
                c2401111IsM3.LLJ(1, cityBeanLJJLIIIJLJLI4.nearbyLabelName, str3, false);
                return;
            }
            return;
        }
        c2401111IsM3.LLJ(2, "", "", false);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (!ColdLaunchRequestCombiner.LIZ.LIZ()) {
                LLFZ();
            }
        } else if (i == 102) {
            ColdLaunchRequestCombiner.LIZ.LIZIZ(this);
        } else if (i == 103) {
            ((CopyOnWriteArrayList) ColdLaunchRequestCombiner.LIZIZ).remove(this);
        }
    }
}
