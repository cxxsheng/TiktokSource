package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C12H4;
import X.C1B2O;
import X.C1BQH;
import X.C1BQP;
import X.C1BS2;
import X.C1BTA;
import X.C2208461BOv;
import X.InterfaceC21634519eu;
import X.InterfaceC2209201BRr;
import X.InterfaceC2209291BSa;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.ExitMethod;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* loaded from: classes42.dex */
public final class MABackPressComponent extends BaseComponent<ViewModel> implements InterfaceC21634519eu {
    public static final /* synthetic */ Collection k;
    public C12H4 h;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 279));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 281));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 452));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 282));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 451));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 280));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 275));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(354));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 283));

    static {
        ArrayList arrayList = new ArrayList(1);
        k = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return k;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MABackPressComponent";
    }

    public final C1BQH LLIIII() {
        return (C1BQH) this.j.getValue();
    }

    public static String LLII() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        String strLJ = C2208461BOv.LJ("homepage_home", true);
        if (strLJ == null) {
            if (C1BTA.LIZIZ.LJIJJ("homepage_hot_container")) {
                return "homepage_hot_container";
            }
            return "homepage_hot";
        }
        return strLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c0  */
    /* JADX WARN: Type inference failed for: r1v47, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r5v15, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFZ() {
        /*
            Method dump skipped, instructions count: 1383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MABackPressComponent.LLFZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05fc  */
    @Override // X.InterfaceC21634519eu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onBackPressed() {
        /*
            Method dump skipped, instructions count: 1535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MABackPressComponent.onBackPressed():boolean");
    }

    public static void LLIIIL(TabRouteConfig tabRouteConfig) {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            bundle.putString("enterType", ExitMethod.CLICK_BACK_KEY.getMethod());
            C1BQP.LJI(tabRouteConfig, bundle);
            topTabAbility.switchToTab("homepage_hot", bundle);
        }
    }

    public final void LLI(InterfaceC2209291BSa interfaceC2209291BSa) {
        int iSJ;
        InterfaceC2209201BRr interfaceC2209201BRrUE;
        interfaceC2209291BSa.handlePageResume(true);
        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
        FragmentActivity activity = getActivity();
        companion.getClass();
        Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ(activity);
        if (fragmentLIZ instanceof C1B2O) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility != null) {
                iSJ = iMFPageAbility.SJ();
            } else {
                iSJ = -1;
            }
            C1BS2 iMFViewPagerAbility = ezHomePage.getIMFViewPagerAbility();
            if (iMFViewPagerAbility != null && (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) != null) {
                interfaceC2209201BRrUE.Kd(iSJ, new ALambdaS845S0100000_14(fragmentLIZ, 917));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C12H4 c12h4 = new C12H4(getActivity());
            this.h = c12h4;
            c12h4.LIZLLL();
        }
    }
}
