package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0O4K;
import X.C1147690frY;
import X.C21634419et;
import X.C21636019f9;
import X.C2208701BPt;
import X.C2208711BPu;
import X.C788130Up6;
import X.C790970Utg;
import X.C852290XOu;
import X.InterfaceC21636119fA;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HpRelaunchOptimizeExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpRelaunchSceneAdaptExp;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MARelaunchComponent extends BaseComponent<ViewModel> implements InterfaceC21636119fA {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 299));

    static {
        ArrayList arrayList = new ArrayList(4);
        b = arrayList;
        arrayList.add(new C0O4K(101, 20, State.BEFORE_SUPER_ON_CREATE, false, "beforeOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RETAIN_CUSTOM_NON_CONFIGURATION_INSTANCE, false, "onRetainCustomNonConfigurationInstance"));
        arrayList.add(new C0O4K(103, 0, State.ON_SAVE_INSTANCE_STATE, false, "onSaveInstanceState"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MARelaunchComponent";
    }

    @Override // X.InterfaceC21636119fA
    public final boolean LG() {
        return C21636019f9.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC21636119fA.class, this, activity);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        boolean z2;
        C21634419et c21634419et;
        IHomeBottomTabAbility bottomTabAbility;
        String strRQ;
        C21634419et c21634419et2;
        Integer numValueOf;
        String strLIZIZ;
        super.run(i, state, bundle, c039g, z);
        boolean z3 = false;
        String string = null;
        if (i == 101) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSaveInstanceState: ");
            if (bundle != null) {
                numValueOf = Integer.valueOf(bundle.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", ");
            if (bundle != null) {
                string = bundle.getString("recovery_tab_id");
            }
            sb.append(string);
            StringBuilderCache.release(sb);
            if (((Number) HpRelaunchSceneAdaptExp.LIZ.getValue()).intValue() != 0 && C21636019f9.LIZIZ) {
                UnitUtils.resetScale();
                HomeSideBarServiceProxy.INSTANCE.resetWidth();
                C852290XOu.LIZIZ.resetWidth();
                if (C21636019f9.LIZ) {
                    Intent intent = getActivity().getIntent();
                    intent.removeExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
                    if (bundle == null || (strLIZIZ = bundle.getString("recovery_tab_id")) == null) {
                        String str = ((AbstractC21633419ej) this.a.getValue()).j;
                        if (Intrinsics.areEqual(str, "HOME")) {
                            strLIZIZ = C2208701BPt.LIZJ(C1147690frY.LIZ(((AbstractC21633419ej) this.a.getValue()).bl1()));
                        } else {
                            strLIZIZ = C2208711BPu.LIZIZ(str);
                        }
                        if (strLIZIZ == null) {
                            return;
                        }
                    }
                    Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("aweme").authority("land_tab").appendQueryParameter("tabid", strLIZIZ).appendQueryParameter("enter_from", "main_activity_relaunch").appendQueryParameter("enter_method", "relaunch").appendQueryParameter("route_cid", "MARelaunchComponent_tryLandingPreviousPage");
                    if (((Boolean) HpRelaunchOptimizeExp.LIZ.getValue()).booleanValue()) {
                        builderAppendQueryParameter.appendQueryParameter("forceNotifyObserver", "true");
                    }
                    intent.putExtra("uri_string", builderAppendQueryParameter.build().toString());
                    return;
                }
                return;
            }
            return;
        }
        if (i == 102) {
            if ((c039g instanceof C21634419et) && (c21634419et2 = (C21634419et) c039g) != null) {
                C790970Utg.LIZIZ.LIZLLL("MARelaunchComponent", "onRetainCustomNonConfigurationInstance configChangeFlags = " + c21634419et2.LIZ);
                C21636019f9.LIZJ = c21634419et2;
                HashMap map = new HashMap();
                map.put("config_flag", String.valueOf(c21634419et2.LIZ));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_activity_relaunch", map, "com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MARelaunchComponent", "com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MARelaunchComponent", "onRetainCustomNonConfigurationInstance", "(Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/tetris/interf/IModel;)V", "0");
                return;
            }
            return;
        }
        if (i == 103) {
            if (bundle != null && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (strRQ = bottomTabAbility.rQ()) != null) {
                bundle.putString("recovery_tab_id", strRQ);
                return;
            }
            return;
        }
        if (i == 104) {
            if (C21636019f9.LIZJ != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            C21636019f9.LIZIZ = z2;
            if (z2 && ((c21634419et = C21636019f9.LIZJ) == null || c21634419et.LIZ != 0)) {
                z3 = true;
            }
            C21636019f9.LIZ = z3;
            C21636019f9.LIZJ = null;
        }
    }
}
