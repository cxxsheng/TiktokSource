package com.ss.android.ugc.aweme.familiar.landing.component;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0G0D;
import X.C0O4K;
import X.C1023600cdP;
import X.C1024940cfZ;
import X.C1025110cfq;
import X.C112J;
import X.C112K;
import X.C1318760kJT;
import X.C19362310iI;
import X.C1BQP;
import X.C1BS0;
import X.C1BXO;
import X.C1D4G;
import X.C1D5B;
import X.C1D5H;
import X.C2207811BMi;
import X.C2209831BUc;
import X.C2248911CtS;
import X.C2253801D3f;
import X.C2254131D4m;
import X.C2254141D4n;
import X.C788130Up6;
import X.C986103ma;
import X.InterfaceC1339640kr9;
import X.InterfaceC1340580ksf;
import X.InterfaceC2209271BRy;
import X.InterfaceC2248271CsQ;
import X.InterfaceC2253771D3c;
import X.InterfaceC2253781D3d;
import X.InterfaceC2253951D3u;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.dot.FollowFlowerYellowDotDowngrade;
import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.landing.exp.FamiliarBottomTabClickHomeRouteChangeDownGrade;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarPopViewTrigger;
import com.ss.android.ugc.aweme.feed.exp.ClickFamiliarPreRequestAheadOptExp;
import com.ss.android.ugc.aweme.feed.exp.ClickFamiliarPreRequestExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MPFFamiliarTabClickComponent extends BaseComponent<ViewModel> implements InterfaceC2209271BRy {
    public static final /* synthetic */ Collection c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 175));
    public C1318760kJT b;

    static {
        ArrayList arrayList = new ArrayList(3);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFamiliarTabClickComponent";
    }

    @Override // X.InterfaceC2209271BRy
    public final void Vb0(String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        boolean zLJIIJJI = C2209831BUc.LJIIJJI("FAMILIAR");
        boolean z = true;
        int[] iArr = {53};
        Lazy lazy = NoticeManager.LIZ;
        if (NoticeManager.LJI(iArr) <= 0) {
            z = false;
        }
        LLFZ(enterFrom, str, Boolean.valueOf(zLJIIJJI), z);
    }

    @Override // X.InterfaceC2209271BRy
    public final void Nt0(String enterMethod, TabRouteConfig routeConfig) {
        String enterFrom;
        InterfaceC1339640kr9 interfaceC1339640kr9;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        if (!FamiliarTabService.INSTANCE.baseService().LLIIL(getActivity())) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C1BS0 c1bs0 = (C1BS0) C788130Up6.LJFF(C1BS0.class, activity);
            if (c1bs0 != null) {
                c1bs0.KS(enterMethod);
            }
            C2248911CtS c2248911CtS = C2248911CtS.LIZ;
            ActivityResultCaller fragment = getFragment();
            if (!(fragment instanceof InterfaceC1339640kr9) || (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment) == null || (enterFrom = interfaceC1339640kr9.getEnterFrom()) == null) {
                enterFrom = "";
            }
            c2248911CtS.landToFamiliar(enterFrom, enterMethod, routeConfig, getActivity());
        }
    }

    @Override // X.InterfaceC2209271BRy
    public final void bo(String enterMethod, String enterFrom) {
        Boolean boolValueOf;
        boolean z;
        String str;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
        C1D4G c1d4g = null;
        if (interfaceC2248271CsQLJFF != null) {
            boolValueOf = Boolean.valueOf(((FTDHelper) interfaceC2248271CsQLJFF).LJIIIIZZ());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
        boolean z2 = true;
        int i3 = 0;
        if (!Intrinsics.areEqual(enterMethod, "click_mate_bubble") && !zLIZLLL) {
            z = false;
        } else {
            z = true;
        }
        InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = FamiliarTabService.INSTANCE.dotService().LJIJJLI();
        if ((interfaceC2253951D3uLJIJJLI == null || !interfaceC2253951D3uLJIJJLI.ZU()) && !z) {
            z2 = false;
        } else if (getFragment() != null) {
            C2254131D4m.LIZ.getClass();
            if (z) {
                str = "new_mate_bubble";
            } else {
                C1D4G c1d4g2 = C2254131D4m.LJII;
                if (c1d4g2 != null) {
                    str = c1d4g2.LJIIIIZZ;
                } else {
                    str = null;
                }
            }
            C1D4G c1d4g3 = new C1D4G();
            c1d4g3.LIZ = "click";
            c1d4g3.LIZIZ = enterFrom;
            C1D5B c1d5b = C2254131D4m.LJFF;
            if (c1d5b != null) {
                i = c1d5b.LIZ;
            } else {
                i = 0;
            }
            c1d4g3.LIZJ = i;
            if (c1d5b != null) {
                i2 = c1d5b.LIZ;
            } else {
                i2 = 0;
            }
            c1d4g3.LJ = i2;
            C1D4G c1d4g4 = C2254131D4m.LJII;
            if (c1d4g4 != null) {
                i3 = c1d4g4.LJFF;
            }
            c1d4g3.LJFF = i3;
            c1d4g3.LJI = "";
            c1d4g3.LJIIIIZZ = str;
            C2254131D4m.LJI(c1d4g3);
            C1D4G c1d4g5 = C2254131D4m.LJII;
            if (c1d4g5 != null) {
                c1d4g5.LIZ = "enter";
                c1d4g = c1d4g5;
            }
            C2254131D4m.LJII(c1d4g);
        }
        C2253801D3f c2253801D3f = new C2253801D3f();
        c2253801D3f.LIZ = enterMethod;
        c2253801D3f.LIZIZ = Boolean.valueOf(z2);
        c2253801D3f.LIZLLL = enterFrom;
        c2253801D3f.LJFF = z;
        C2254141D4n.LIZ.LJIIIZ(c2253801D3f);
    }

    @Override // X.InterfaceC2209271BRy
    public final void kR0(String enterMethod, TabRouteConfig routeConfig) {
        boolean z;
        boolean z2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z3;
        String enterFrom;
        InterfaceC2253771D3c interfaceC2253771D3c;
        InterfaceC1339640kr9 interfaceC1339640kr9;
        InterfaceC2253771D3c interfaceC2253771D3c2;
        InterfaceC2253771D3c interfaceC2253771D3c3;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        InterfaceC2253771D3c interfaceC2253771D3c4 = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, activity);
        if (interfaceC2253771D3c4 != null && !interfaceC2253771D3c4.V61(null, "FAMILIAR")) {
            return;
        }
        String str = ((AbstractC21633419ej) this.a.getValue()).j;
        if (!TextUtils.equals(enterMethod, "click_familiar_tag") && !TextUtils.equals(enterMethod, "click_publish_push")) {
            z = false;
        } else {
            z = true;
        }
        Lazy lazy = StoryExpManager.LIZ;
        if (C19362310iI.LIZIZ.LJIIIIZZ() && StoryExpManager.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (TextUtils.equals("FAMILIAR", str)) {
            ActivityResultCaller activityResultCallerYk1 = ((AbstractC21633419ej) this.a.getValue()).Yk1();
            if (activityResultCallerYk1 instanceof C1BXO) {
                C1BXO c1bxo = (C1BXO) activityResultCallerYk1;
                if (c1bxo.jD()) {
                    InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        bottomTabAbility.lm("FAMILIAR", true);
                    }
                } else if (TextUtils.equals(c1bxo.Gv(), "friend_list")) {
                    InterfaceC1340580ksf interfaceC1340580ksf2 = C2209831BUc.LIZ;
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null) {
                        bottomTabAbility2.lm("FAMILIAR", true);
                    }
                    InterfaceC2253771D3c interfaceC2253771D3c5 = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, getActivity());
                    if (interfaceC2253771D3c5 != null) {
                        interfaceC2253771D3c5.Ge0("friend_moment");
                    }
                } else if (TextUtils.equals(c1bxo.Gv(), "friend_recommend")) {
                    InterfaceC1340580ksf interfaceC1340580ksf3 = C2209831BUc.LIZ;
                    IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility3 != null) {
                        bottomTabAbility3.lm("FAMILIAR", true);
                    }
                    InterfaceC2253771D3c interfaceC2253771D3c6 = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, getActivity());
                    if (interfaceC2253771D3c6 != null) {
                        interfaceC2253771D3c6.Ge0("friend_moment");
                    }
                }
                c1bxo.Qt(1);
                C1D5H.LIZIZ.LJIIIIZZ();
            }
        } else {
            FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
            familiarTabService.getFamiliarTabStatics().LJIILJJIL(0);
            if (ClickFamiliarPreRequestExp.LIZ() && !z2 && ClickFamiliarPreRequestAheadOptExp.LIZ()) {
                C1023600cdP.LIZIZ();
            }
            FollowFlowerYellowDotDowngrade.LIZIZ();
            InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = familiarTabService.dotService().LJIJJLI();
            if (interfaceC2253951D3uLJIJJLI != null) {
                boolValueOf = Boolean.valueOf(interfaceC2253951D3uLJIJJLI.ZU());
            } else {
                boolValueOf = null;
            }
            InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
            if (interfaceC2248271CsQLJFF != null) {
                boolValueOf2 = Boolean.valueOf(((FTDHelper) interfaceC2248271CsQLJFF).LJI());
            } else {
                boolValueOf2 = null;
            }
            boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf2);
            int[] iArr = {53};
            Lazy lazy2 = NoticeManager.LIZ;
            if (NoticeManager.LJI(iArr) <= 0 && !zLIZLLL) {
                z3 = false;
            } else {
                z3 = true;
            }
            ActivityResultCaller fragment = getFragment();
            if (!(fragment instanceof InterfaceC1339640kr9) || (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment) == null || (enterFrom = interfaceC1339640kr9.getEnterFrom()) == null) {
                enterFrom = "";
            }
            bo(enterMethod, enterFrom);
            ((ArrayList) C1024940cfZ.LJIIJ).clear();
            C1024940cfZ.LIZIZ = -1;
            C1024940cfZ.LJIIIZ = false;
            C1024940cfZ.LJ = null;
            LLFZ(enterFrom, enterMethod, boolValueOf, z3);
            if (z && (interfaceC2253771D3c = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, getActivity())) != null) {
                interfaceC2253771D3c.XK0("friend_moment", null);
            }
            if (ClickFamiliarPreRequestExp.LIZ() && !z2 && !ClickFamiliarPreRequestAheadOptExp.LIZ()) {
                C1023600cdP.LIZIZ();
            }
            if (((Boolean) FamiliarBottomTabClickHomeRouteChangeDownGrade.LIZ.getValue()).booleanValue()) {
                C986103ma.LIZ("MPFFamiliarTabClickComponentNew", "通过 land 切换");
                C2248911CtS c2248911CtS = C2248911CtS.LIZ;
                if (enterFrom.length() == 0) {
                    enterFrom = "homepage_hot";
                }
                c2248911CtS.landToFamiliar(enterFrom, enterMethod, routeConfig, getActivity());
            } else {
                C986103ma.LIZ("MPFFamiliarTabClickComponentNew", "通过 change 切换");
                C2248911CtS.LIZ.changeToFamiliar(getActivity(), routeConfig);
            }
            LifecycleOwner lifecycleOwnerYk1 = ((AbstractC21633419ej) this.a.getValue()).Yk1();
            if (lifecycleOwnerYk1 != null) {
                PopViewManager.LJIILL(C112K.LIZ(C112J.LIZJ, getActivity(), lifecycleOwnerYk1), FamiliarPopViewTrigger.LIZ);
            }
            if (lifecycleOwnerYk1 instanceof C1BXO) {
                if (getActivity().getIntent().getIntExtra("need_refresh", 0) == 1) {
                    ((InterfaceC2253781D3d) lifecycleOwnerYk1).nf(false);
                    Intrinsics.checkNotNull(getActivity().getIntent().putExtra("need_refresh", 0));
                } else {
                    C1BXO c1bxo2 = (C1BXO) lifecycleOwnerYk1;
                    c1bxo2.handlePageResume(!TextUtils.equals(str, "HOME"));
                    familiarTabService.baseService().LLILLIZIL(c1bxo2);
                    if (z3) {
                        ((InterfaceC2253781D3d) lifecycleOwnerYk1).Qt(10);
                    }
                }
            }
        }
        if (z2 && (interfaceC2253771D3c3 = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, getActivity())) != null) {
            interfaceC2253771D3c3.Ge0("friends_story");
        }
        if (z && (interfaceC2253771D3c2 = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, getActivity())) != null) {
            interfaceC2253771D3c2.Ge0("friend_moment");
        }
    }

    public final void LLFZ(String str, String str2, Boolean bool, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter familiar page from: ");
        sb.append(str);
        sb.append(", method: ");
        sb.append(str2);
        sb.append(", isDotShowing: ");
        sb.append(bool);
        CrashlyticsWrapper.log(4, "MPFFamiliarTabClickComponentNew", StringBuilderCache.release(sb));
        FamiliarTabService.INSTANCE.baseService().LLIZLLLIL(str, str2, bool, z);
        C1318760kJT c1318760kJT = this.b;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(str2, "action_enter_method");
        }
        C1318760kJT c1318760kJT2 = this.b;
        if (c1318760kJT2 != null) {
            c1318760kJT2.bl1(str, "action_enter_from");
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        boolean z2;
        C1BXO c1bxo;
        TabRouteConfig tabRouteConfigLIZ;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC2209271BRy.class, this, activity);
            return;
        }
        if (i == 102) {
            this.b = C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getActivity());
            return;
        }
        if (i == 103) {
            String string = null;
            if (bundle != null) {
                string = bundle.getString("bottomTabName");
            }
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBottomTabClick bottomTabName:");
            sb.append(string);
            sb.append(", fragment is null:");
            if (getFragment() == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            c2207811BMi.LIZLLL("MPFFamiliarTabClickComponentNew", StringBuilderCache.release(sb));
            ActivityResultCaller activityResultCallerYk1 = ((AbstractC21633419ej) this.a.getValue()).Yk1();
            if (getFragment() != null && Intrinsics.areEqual("FAMILIAR", string)) {
                if (bundle == null || (tabRouteConfigLIZ = (TabRouteConfig) bundle.getParcelable("hp_route_config")) == null) {
                    tabRouteConfigLIZ = C1BQP.LIZ();
                }
                tabRouteConfigLIZ.c.length();
                kR0("click", tabRouteConfigLIZ);
                return;
            }
            if (!(activityResultCallerYk1 instanceof C1BXO) || (c1bxo = (C1BXO) activityResultCallerYk1) == null) {
                return;
            }
            c1bxo.Gs();
        }
    }
}
