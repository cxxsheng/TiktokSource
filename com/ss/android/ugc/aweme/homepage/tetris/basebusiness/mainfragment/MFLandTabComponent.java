package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C039G;
import X.C0O4K;
import X.C1147630frS;
import X.C1318760kJT;
import X.C18DZ;
import X.C1BTG;
import X.C2208461BOv;
import X.C2208691BPs;
import X.C788130Up6;
import X.InterfaceC1676770tcu;
import X.InterfaceC2209281BRz;
import Y.AObjectS181S0100000_44;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes42.dex */
public final class MFLandTabComponent extends BaseComponent<ViewModel> implements InterfaceC2209281BRz {
    public static final /* synthetic */ Collection f;
    public boolean a;
    public boolean b;
    public boolean c = true;
    public boolean d;
    public String e;

    static {
        ArrayList arrayList = new ArrayList(3);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFLandTabComponent";
    }

    @Override // X.InterfaceC2209281BRz
    public final boolean Ip() {
        return this.a;
    }

    @Override // X.InterfaceC2209281BRz
    public final String T80() {
        return this.e;
    }

    @Override // X.InterfaceC2209281BRz
    public final boolean ZZ() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0132  */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC2209281BRz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b61() {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFLandTabComponent.b61():void");
    }

    public final int iY(int i) {
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            return iMFPageAbility.gc1(i, false);
        }
        return -1;
    }

    public final void LLFZ(TabRouteConfig tabRouteConfig) {
        tabRouteConfig.c = "MFLandTabComponent_handleInitTab_defaultLandTabIndex";
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC1676770tcu mainFragmentAbility = ezHomePage.getMainFragmentAbility();
        if (mainFragmentAbility != null) {
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            String strLIZLLL = C2208461BOv.LIZLLL("homepage_home");
            C2208691BPs.LIZ.getClass();
            int iLIZIZ = C2208691BPs.LIZIZ(strLIZLLL);
            int size = C2208461BOv.LIZIZ().LIZLLL().size() - 1;
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDefaultLandTabIndex: ");
            sb.append(strLIZLLL);
            sb.append(' ');
            sb.append(iLIZIZ);
            sb.append(' ');
            sb.append(size);
            c1btg.LIZLLL("MFLandTabComponent", StringBuilderCache.release(sb));
            if (iLIZIZ >= 0) {
                if (iMFPageAbility != null) {
                    size = iMFPageAbility.cI0(iLIZIZ, size);
                }
                this.e = strLIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getDefaultLandTabIndex: ");
                sb2.append(size);
                c1btg.LIZLLL("MFLandTabComponent", StringBuilderCache.release(sb2));
            }
            mainFragmentAbility.Mw0(size, tabRouteConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC2209281BRz.class, this, activity);
            return;
        }
        if (i == 102) {
            C1318760kJT c1318760kJTYk1 = C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getFragment());
            C18DZ c18dzLIZ = C1147630frS.LIZ(getActivity());
            c1318760kJTYk1.al1("jump_to_xtab_intent", new AObjectS181S0100000_44(c18dzLIZ, 202), false);
            c1318760kJTYk1.al1("jump_to_activity_tab_intent", new AObjectS181S0100000_44(c18dzLIZ, 203), false);
            c1318760kJTYk1.al1("jump_to_activity2_tab_intent", new AObjectS181S0100000_44(c18dzLIZ, 204), false);
            c1318760kJTYk1.al1("jump_to_activity3_tab_intent", new AObjectS181S0100000_44(c18dzLIZ, 205), false);
            c1318760kJTYk1.al1("jump_to_mall_tab_intent", new AObjectS181S0100000_44(c18dzLIZ, 206), false);
            String str = (String) c1318760kJTYk1.get("jump_to_xtab_channel");
            c18dzLIZ.getClass();
            if (!TextUtils.isEmpty(str)) {
                c18dzLIZ.c = str;
            }
            c18dzLIZ.Zk1((Intent) c1318760kJTYk1.get("jump_to_xtab_intent"));
            c18dzLIZ.Yk1((Intent) c1318760kJTYk1.get("jump_to_mall_tab_intent"));
            return;
        }
        if (i == 103) {
            this.a = false;
            this.b = false;
            this.c = true;
            this.d = false;
            this.e = null;
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC2209281BRz.class, this);
        }
    }
}
