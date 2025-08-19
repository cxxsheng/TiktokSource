package com.ss.android.ugc.aweme.lvideo.theater.homepage.component;

import X.C039G;
import X.C0O2Z;
import X.C0O4K;
import X.C1BQP;
import X.C1BSL;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MPFTheaterComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(3);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTheaterComponent";
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String string;
        C0O2Z c0o2z;
        ActivityResultCaller activityResultCallerTe1;
        TabRouteConfig tabRouteConfigLIZ;
        C0O2Z c0o2z2;
        C0O2Z c0o2z3;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (bundle == null || (string = bundle.getString("bottomTabName")) == null) {
                string = "";
            }
            Object currentFragment = null;
            if (Intrinsics.areEqual("THEATER", string)) {
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    activityResultCallerTe1 = bottomTabAbility.te1("homepage_theater");
                } else {
                    activityResultCallerTe1 = null;
                }
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    currentFragment = bottomTabAbility2.currentShowTab();
                }
                if (Intrinsics.areEqual(currentFragment, "homepage_theater")) {
                    if ((activityResultCallerTe1 instanceof C0O2Z) && (c0o2z3 = (C0O2Z) activityResultCallerTe1) != null) {
                        c0o2z3.yO(1);
                        return;
                    }
                    return;
                }
                if (bundle == null || (tabRouteConfigLIZ = (TabRouteConfig) bundle.getParcelable("hp_route_config")) == null) {
                    tabRouteConfigLIZ = C1BQP.LIZ();
                }
                tabRouteConfigLIZ.c.length();
                C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                if (iMPFPageAbility != null) {
                    iMPFPageAbility.qC("THEATER", tabRouteConfigLIZ);
                }
                if (!(activityResultCallerTe1 instanceof C0O2Z) || (c0o2z2 = (C0O2Z) activityResultCallerTe1) == null) {
                    return;
                }
                c0o2z2.T7(4);
                return;
            }
            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility3 != null) {
                currentFragment = bottomTabAbility3.getCurrentFragment();
            }
            if (!(currentFragment instanceof C0O2Z) || (c0o2z = (C0O2Z) currentFragment) == null) {
                return;
            }
            c0o2z.W0(4);
            return;
        }
        if (i == 102) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        if (i == 103) {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
        }
    }
}
