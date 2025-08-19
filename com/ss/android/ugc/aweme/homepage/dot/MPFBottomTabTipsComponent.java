package com.ss.android.ugc.aweme.homepage.dot;

import X.C039G;
import X.C0O4K;
import X.C13EV;
import X.C1758680vl1;
import X.C2208711BPu;
import X.C788130Up6;
import X.InterfaceC2210021BUv;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.homepage.config.BottomTabsPage;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S1201000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MPFBottomTabTipsComponent extends BaseComponent<ViewModel> implements C13EV {
    public static final /* synthetic */ Collection e;
    public final String a = "last_show_count_value";
    public final String b = "last_real_count_value";
    public final Keva c = Keva.getRepo("main_tab");
    public boolean d;

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFBottomTabTipsComponent";
    }

    @Override // X.C13EV
    public final int km() {
        Keva keva = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append("FAMILIAR");
        sb.append(AccountProxyService.userService().getCurSecUserId());
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    @Override // X.C13EV
    public final void qR0() {
        boolean z;
        if ("".length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                String strLIZIZ = C2208711BPu.LIZIZ("USER");
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                bottomTabAbility.hideRedPointOrBadge(strLIZIZ, 3, false);
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 == null) {
            return;
        }
        String strLIZIZ2 = C2208711BPu.LIZIZ("USER");
        bottomTabAbility2.showBadgeText(strLIZIZ2, "", strLIZIZ2, "", null, null, null, null);
    }

    @Override // X.C13EV
    public final Integer il0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            String strLIZIZ = C2208711BPu.LIZIZ(tag);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            return Integer.valueOf(bottomTabAbility.getBadgeCount(strLIZIZ));
        }
        return null;
    }

    @Override // X.C13EV
    public final void J10(boolean z) {
        if (z) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                String id = BottomTabsPage.HOMEPAGE_PROFILE.getId();
                bottomTabAbility.showRedPoint(id, null, id, "profile_login_dot", new ALambdaS511S0200000_38(this, (MPFBottomTabTipsComponent) null, (Function1<? super Integer, Unit>) 79), null, null, null);
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null) {
            bottomTabAbility2.hideRedPointOrBadge(BottomTabsPage.HOMEPAGE_PROFILE.getId(), 1, false);
        }
        this.d = false;
    }

    @Override // X.C13EV
    public final boolean Mi1(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null) {
            return false;
        }
        String strLIZIZ = C2208711BPu.LIZIZ(tag);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        if (bottomTabAbility.getBadgeStyle(strLIZIZ) <= 0 && !bottomTabAbility.isAvatarShowing(strLIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.C13EV
    public final boolean Tk0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            String strLIZIZ = C2208711BPu.LIZIZ(tag);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            Integer numValueOf = Integer.valueOf(bottomTabAbility.getBadgeStyle(strLIZIZ));
            if (numValueOf != null && numValueOf.intValue() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C13EV
    public final boolean bT(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            String strLIZIZ = C2208711BPu.LIZIZ(tag);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            Integer numValueOf = Integer.valueOf(bottomTabAbility.getBadgeStyle(strLIZIZ));
            if (numValueOf != null && numValueOf.intValue() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C13EV
    public final void l30(int i, Function1 function1) {
        ALambdaS24S1201000_38 aLambdaS24S1201000_38 = new ALambdaS24S1201000_38(this, "NOTIFICATION", i, function1, 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeCountInternal: ");
        sb.append("NOTIFICATION");
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append("message_notice_number");
        ALog.i("MPFBottomTabTips", StringBuilderCache.release(sb));
        String str = "";
        if (i <= 0) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                String strLIZIZ = C2208711BPu.LIZIZ("NOTIFICATION");
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                bottomTabAbility.hideRedPointOrBadge(str, 2, false);
            }
            if (Intrinsics.areEqual("NOTIFICATION", "FAMILIAR") && FamiliarTabService.INSTANCE.dotService().LJIILL()) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = getActivity();
                c788130Up6.getClass();
                InterfaceC2210021BUv interfaceC2210021BUv = (InterfaceC2210021BUv) C788130Up6.LJFF(InterfaceC2210021BUv.class, activity);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeCountInternal: ability = ");
                sb2.append(interfaceC2210021BUv);
                ALog.i("MPFBottomTabTips", StringBuilderCache.release(sb2));
                if (interfaceC2210021BUv != null) {
                    interfaceC2210021BUv.AB0();
                }
            }
            aLambdaS24S1201000_38.invoke(0);
            return;
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 == null) {
            return;
        }
        String strLIZIZ2 = C2208711BPu.LIZIZ("NOTIFICATION");
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        bottomTabAbility2.showRedPointSync(strLIZIZ2, Integer.valueOf(i), strLIZIZ2, "message_notice_number", aLambdaS24S1201000_38, null);
    }

    @Override // X.C13EV
    public final void iv(int i, String tag, String componentId, Function1 function1) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        LLI(i, tag, componentId, new ALambdaS24S1201000_38(this, tag, i, function1, 0), false);
    }

    @Override // X.C13EV
    public final void eb0(String tag, String componentId, boolean z, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (TextUtils.equals("USER", tag) && this.d) {
            if (function1 != null) {
                function1.invoke(2);
                return;
            }
            return;
        }
        String str = "";
        if (z) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                String strLIZIZ = C2208711BPu.LIZIZ(tag);
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                bottomTabAbility.showRedPoint(str, null, str, componentId, function1, null, null, null);
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null) {
            String strLIZIZ2 = C2208711BPu.LIZIZ(tag);
            if (strLIZIZ2 != null) {
                str = strLIZIZ2;
            }
            bottomTabAbility2.hideRedPointOrBadge(str, 1, false);
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(0);
    }

    public final void LLFZ(final int i, final int i2, String componentId, final Function1 function1, boolean z) {
        final String str = "FAMILIAR";
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        LLI(i2, "FAMILIAR", componentId, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.dot.MPFBottomTabTipsComponent$changeCount$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iIntValue = num.intValue();
                if (iIntValue != 2) {
                    Keva keva = this.this$0.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.this$0.a);
                    sb.append(str);
                    sb.append(AccountProxyService.userService().getCurSecUserId());
                    keva.storeInt(StringBuilderCache.release(sb), i2);
                    Keva keva2 = this.this$0.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.this$0.b);
                    sb2.append(str);
                    sb2.append(AccountProxyService.userService().getCurSecUserId());
                    keva2.storeInt(StringBuilderCache.release(sb2), i);
                }
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(iIntValue));
                }
                return Unit.INSTANCE;
            }
        }, z);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C13EV.class, this, activity);
            return;
        }
        if (i == 102) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C13EV.class, this);
        }
    }

    public final void LLI(int i, String str, String str2, Function1 function1, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeCountInternal: ");
        sb.append(str);
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append(str2);
        ALog.i("MPFBottomTabTips", StringBuilderCache.release(sb));
        String str3 = "";
        if (i <= 0) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                String strLIZIZ = C2208711BPu.LIZIZ(str);
                if (strLIZIZ != null) {
                    str3 = strLIZIZ;
                }
                bottomTabAbility.hideRedPointOrBadge(str3, 2, false);
            }
            if (Intrinsics.areEqual(str, "FAMILIAR") && FamiliarTabService.INSTANCE.dotService().LJIILL()) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = getActivity();
                c788130Up6.getClass();
                InterfaceC2210021BUv interfaceC2210021BUv = (InterfaceC2210021BUv) C788130Up6.LJFF(InterfaceC2210021BUv.class, activity);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeCountInternal: ability = ");
                sb2.append(interfaceC2210021BUv);
                ALog.i("MPFBottomTabTips", StringBuilderCache.release(sb2));
                if (interfaceC2210021BUv != null) {
                    interfaceC2210021BUv.AB0();
                }
            }
            function1.invoke(0);
            return;
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 == null) {
            return;
        }
        String strLIZIZ2 = C2208711BPu.LIZIZ(str);
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        bottomTabAbility2.showRedPoint(strLIZIZ2, Integer.valueOf(i), strLIZIZ2, str2, function1, null, new C1758680vl1(z), null);
    }

    @Override // X.C13EV
    public final void nH0(String componentId, int i, int i2, boolean z, boolean z2, Function1 function1) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (z) {
            LLFZ(i, i2, componentId, function1, z2);
        } else {
            LLFZ(0, i2, componentId, function1, z2);
        }
    }
}
