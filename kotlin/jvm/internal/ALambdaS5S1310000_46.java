package kotlin.jvm.internal;

import X.AbstractC21647719h2;
import X.C1B2O;
import X.C2193231Alq;
import X.C2196101AqT;
import X.C2196141AqX;
import X.C2196381Aqv;
import X.C2207411BKu;
import X.C2207911BMs;
import X.C2208711BPu;
import X.C565630M0g;
import X.InterfaceC21628319du;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.common.collect.HashBiMap;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.experiment.BottomTabSwitcherFromSetting;
import com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class ALambdaS5S1310000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1310000_46 aLambdaS5S1310000_46, Object obj) {
        C2196141AqX.LIZ(C2196141AqX.LIZ, aLambdaS5S1310000_46.z4, (GuideUseLunaScene) aLambdaS5S1310000_46.l2, (C2193231Alq) aLambdaS5S1310000_46.l1, (C2196381Aqv) aLambdaS5S1310000_46.l3, aLambdaS5S1310000_46.s0, false, (C2196101AqT) obj, 96);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1310000_46 aLambdaS5S1310000_46, Object obj) {
        C2196141AqX.LIZ(C2196141AqX.LIZ, aLambdaS5S1310000_46.z4, (GuideUseLunaScene) aLambdaS5S1310000_46.l2, (C2193231Alq) aLambdaS5S1310000_46.l1, (C2196381Aqv) aLambdaS5S1310000_46.l3, aLambdaS5S1310000_46.s0, false, (C2196101AqT) obj, 96);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS5S1310000_46 aLambdaS5S1310000_46, Object obj) {
        C2196101AqT c2196101AqT = (C2196101AqT) obj;
        C2196141AqX c2196141AqX = C2196141AqX.LIZ;
        boolean z = aLambdaS5S1310000_46.z4;
        GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS5S1310000_46.l2;
        C2193231Alq c2193231Alq = (C2193231Alq) aLambdaS5S1310000_46.l1;
        C2196381Aqv c2196381Aqv = (C2196381Aqv) aLambdaS5S1310000_46.l3;
        String str = aLambdaS5S1310000_46.s0;
        if (str == null) {
            str = "";
        }
        C2196141AqX.LIZ(c2196141AqX, z, guideUseLunaScene, c2193231Alq, c2196381Aqv, str, false, c2196101AqT, 96);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S1310000_46 aLambdaS5S1310000_46, Object obj) {
        int i;
        C1B2O c1b2o;
        AbstractC21647719h2 abstractC21647719h2LIZ;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2207911BMs c2207911BMsLIZ = ((XRecommendHomeTab) aLambdaS5S1310000_46.l3).c.LIZ();
        String str = null;
        if (c2207911BMsLIZ != null) {
            str = c2207911BMsLIZ.LIZ;
        }
        String str2 = "homepage_hot";
        if (Intrinsics.areEqual(str, "homepage_hot")) {
            if (((Boolean) BottomTabSwitcherFromSetting.LIZ.getValue()).booleanValue()) {
                InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
                if (mainPageAbility != null) {
                    abstractC21647719h2LIZ = mainPageAbility.getScrollStateManager();
                }
            } else {
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS5S1310000_46.l1;
                c565630M0g.getClass();
                abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            }
            if (abstractC21647719h2LIZ != null) {
                HashBiMap<String, String> hashBiMap = C2208711BPu.LIZ;
                String bottomTabName = C2208711BPu.LIZJ(aLambdaS5S1310000_46.s0);
                TabRouteConfig tabRouteConfig = new TabRouteConfig("click_refresh", "click_button", "XRecommendHomeTab_onInterceptBottomTabClick_refresh_c2", 0);
                Intrinsics.checkNotNullParameter(bottomTabName, "bottomTabName");
                abstractC21647719h2LIZ.e.setValue(new Pair<>(bottomTabName, tabRouteConfig));
            }
        } else {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.lm("HOME", true);
            }
            C2207411BKu c2207411BKu = ((XRecommendHomeTab) aLambdaS5S1310000_46.l3).c;
            C2207911BMs c2207911BMsLIZ2 = c2207411BKu.LIZ();
            if (c2207911BMsLIZ2 != null) {
                i = c2207911BMsLIZ2.LJ;
            } else {
                i = 1;
            }
            Fragment fragment = c2207411BKu.LIZ.getFragment(i);
            if ((fragment instanceof C1B2O) && (c1b2o = (C1B2O) fragment) != null) {
                c1b2o.nf(true);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("refresh_method", "click_button_tab");
            XRecommendHomeTab xRecommendHomeTab = (XRecommendHomeTab) aLambdaS5S1310000_46.l3;
            boolean z = aLambdaS5S1310000_46.z4;
            xRecommendHomeTab.getClass();
            if (!z) {
                str2 = "homepage_square";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab$onBottomTabClickListener$1$onInterceptBottomTabClick$popover$1$2", "invoke", "(Landroid/view/View;)V", "0");
        }
        Runnable runnable = (Runnable) ((Ref.ObjectRef) aLambdaS5S1310000_46.l2).element;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S1310000_46(XRecommendHomeTab xRecommendHomeTab, XRecommendHomeTab xRecommendHomeTab2, FragmentActivity fragmentActivity, String str, boolean z, Ref.ObjectRef<Runnable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l3 = xRecommendHomeTab;
        this.l1 = xRecommendHomeTab2;
        this.s0 = fragmentActivity;
        this.z4 = str;
        this.l2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1310000_46(boolean z, GuideUseLunaScene guideUseLunaScene, C2193231Alq c2193231Alq, C2196381Aqv c2196381Aqv, String str, int i) {
        super(1);
        this.$t = i;
        this.z4 = z;
        this.l2 = guideUseLunaScene;
        this.l1 = c2193231Alq;
        this.l3 = c2196381Aqv;
        this.s0 = str;
    }
}
