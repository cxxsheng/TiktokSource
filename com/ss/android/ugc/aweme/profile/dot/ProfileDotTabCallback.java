package com.ss.android.ugc.aweme.profile.dot;

import X.C018Q;
import X.C0XTT;
import X.C13EV;
import X.C788130Up6;
import X.C853570XTs;
import X.C853780XUn;
import X.C853800XUp;
import X.InterfaceC854850XYq;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS145S1100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ProfileDotTabCallback implements InterfaceC854850XYq {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS318S0000000_20.get$arr$(532));
    public final Map<ProfileDotBusiness, Function1<Integer, Unit>> LIZIZ = new LinkedHashMap();

    public final IHomepageService LJFF() {
        return (IHomepageService) this.LIZ.getValue();
    }

    @Override // X.InterfaceC854850XYq
    public final boolean LJ() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || bottomTabAbility.getBadgeStyle("homepage_profile") <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC854850XYq
    public final void LIZJ(C0XTT result) {
        String str;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(result, "result");
        int i = C853570XTs.LIZ[result.LIZ.ordinal()];
        Integer numIl0 = null;
        if (i != 1) {
            if (i == 2) {
                LJFF().LJIIIZ("", false, null);
                LJFF().LJIIJJI(0, "", null);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!this.LIZIZ.containsKey(result.LIZJ)) {
            Map<ProfileDotBusiness, Function1<Integer, Unit>> map = this.LIZIZ;
            ProfileDotBusiness profileDotBusiness = result.LIZJ;
            map.put(profileDotBusiness, new ALambdaS145S1100000_20(profileDotBusiness, result.LIZLLL, 11));
        }
        C853780XUn c853780XUn = result.LIZIZ;
        if (c853780XUn != null && (str = c853780XUn.LIZ) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1378241396) {
                if (iHashCode != -1034364087) {
                    if (iHashCode == 106845584 && str.equals("point")) {
                        Activity mainActivity = ActivityStack.getMainActivity();
                        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null && Intrinsics.areEqual(LJFF().LJJII(fragmentActivity), "USER")) {
                            LJFF().LJIIIZ("", false, null);
                            return;
                        } else {
                            LJFF().LJIIIZ(result.LIZLLL, true, (Function1) ((LinkedHashMap) this.LIZIZ).get(result.LIZJ));
                            return;
                        }
                    }
                } else if (str.equals("number")) {
                    ComponentCallbacks2 mainActivity2 = ActivityStack.getMainActivity();
                    if (mainActivity2 instanceof LifecycleOwner) {
                        C788130Up6.LIZ.getClass();
                        C13EV c13ev = (C13EV) C788130Up6.LJFF(C13EV.class, (LifecycleOwner) mainActivity2);
                        if (c13ev != null) {
                            numIl0 = c13ev.il0("USER");
                        }
                    }
                    C853780XUn c853780XUn2 = result.LIZIZ;
                    Intrinsics.checkNotNull(c853780XUn2);
                    int i2 = c853780XUn2.LIZIZ;
                    if (numIl0 != null && numIl0.intValue() == i2) {
                        return;
                    }
                    IHomepageService iHomepageServiceLJFF = LJFF();
                    String str2 = result.LIZLLL;
                    C853780XUn c853780XUn3 = result.LIZIZ;
                    Intrinsics.checkNotNull(c853780XUn3);
                    iHomepageServiceLJFF.LJIIJJI(c853780XUn3.LIZIZ, str2, (Function1) ((LinkedHashMap) this.LIZIZ).get(result.LIZJ));
                    return;
                }
            } else if (str.equals("bubble")) {
                LJFF().LJIIIZ(result.LIZLLL, true, (Function1) ((LinkedHashMap) this.LIZIZ).get(result.LIZJ));
                return;
            }
        }
        String tag = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown dot type result: ");
        sb.append(result);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C018Q.LIZ) {
            return;
        }
        ALog.w(C853800XUp.LIZ(tag), msg);
    }
}
