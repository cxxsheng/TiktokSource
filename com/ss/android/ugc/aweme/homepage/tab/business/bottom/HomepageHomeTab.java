package com.ss.android.ugc.aweme.homepage.tab.business.bottom;

import X.AbstractC21647719h2;
import X.C038E;
import X.C0M1D;
import X.C1BJI;
import X.C1BJV;
import X.C1BKP;
import X.C1BKW;
import X.C1BKX;
import X.C1BN0;
import X.C1BNM;
import X.C1BNO;
import X.C1BSB;
import X.C1BUP;
import X.C1BUX;
import X.C21637619fP;
import X.C2178981A9l;
import X.C2206801BIl;
import X.C2206941BIz;
import X.C2207761BMd;
import X.C2208361BOl;
import X.C2208621BPl;
import X.C2208721BPv;
import X.C2209831BUc;
import X.C800100VKb;
import X.C858800Xfn;
import X.InterfaceC1234520i7b;
import X.InterfaceC1340580ksf;
import X.InterfaceC2207861BMn;
import X.InterfaceC2209291BSa;
import X.ViewOnTouchListenerC2209041BRb;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2BottomTabTouchPreloadExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2DirectSwitchClickPreloadExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchPreviewClickOptimizeExp;
import com.ss.android.ugc.aweme.exp.PrecreateFragmentMobFixSettings;
import com.ss.android.ugc.aweme.experiment.BottomTabClickDelayFixExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomepageHomeTab extends C1BUP implements IEnterTabPredict {
    public boolean c;
    public boolean d;
    public final C2207761BMd e;

    @Override // X.C1BUP, X.C1BN7
    public final boolean LJ() {
        return C2208621BPl.LIZ(null);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_KEY_DOWN};
    }

    @Override // X.C1BUP, X.C1BN7
    public final boolean isDarkMode() {
        Fragment fragmentFA0;
        boolean zLIZ;
        ITopTabAbility topTabAbility;
        if (LJJIJLIJ() && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            zLIZ = topTabAbility.isCurrentBottomDarkMode(true);
        } else {
            AhaUtil.Companion.activity().getClass();
            Activity mainActivity = ActivityStack.getMainActivity();
            if ((mainActivity instanceof FragmentActivity) && (C0M1D.LIZ((FragmentActivity) mainActivity).cQ0("HOME") instanceof InterfaceC2209291BSa)) {
                IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                Fragment fragment = null;
                if (iMFPageAbility != null) {
                    fragmentFA0 = iMFPageAbility.fA0();
                } else {
                    fragmentFA0 = null;
                }
                if (fragmentFA0 instanceof Fragment) {
                    fragment = fragmentFA0;
                }
                List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
                zLIZ = C21637619fP.LIZ.LIZ(fragment);
            }
            super.isDarkMode();
            return true;
        }
        if (!zLIZ) {
            return false;
        }
        super.isDarkMode();
        return true;
    }

    @Override // X.C1BUP
    public final void LJJJIL(int i) {
        super.LJJJIL(i);
        this.c = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1BMd] */
    public HomepageHomeTab(final C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.e = new InterfaceC1234520i7b() { // from class: X.1BMd
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                ComponentActivity componentActivity;
                C1BN7 c1bn7;
                C1BQV c1bqv;
                C1BQV c1bqv2;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                Context context = tabContext.LIZIZ;
                C1BN7 c1bn72 = null;
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                    C2208911BQo c2208911BQo = C2208911BQo.LIZIZ;
                    C2207911BMs c2207911BMsLIZ = c2208911BQo.LIZ(componentActivity, tabId);
                    C2207911BMs c2207911BMsLIZ2 = c2208911BQo.LIZ(componentActivity, otherTabChangeInfo.LIZJ);
                    if (c2207911BMsLIZ != null) {
                        c1bn7 = c2207911BMsLIZ.LJI;
                    } else {
                        c1bn7 = null;
                    }
                    if (c1bn7 instanceof C1BQV) {
                        c1bqv = (C1BQV) c1bn7;
                    } else {
                        c1bqv = null;
                    }
                    if (c1bqv == null || !c1bqv.LJJJJIZL()) {
                        if (c2207911BMsLIZ2 != null) {
                            c1bn72 = c2207911BMsLIZ2.LJI;
                        }
                        if (!(c1bn72 instanceof C1BQV) || (c1bqv2 = (C1BQV) c1bn72) == null || !c1bqv2.LJJJJIZL()) {
                            return;
                        }
                    }
                    C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(tabId);
                    sb.append(" or ");
                    sb.append(otherTabChangeInfo.LIZJ);
                    sb.append(" need custom bottom transparent, refresh bottom theme.");
                    c2207811BMi.LIZLLL("HomepageHomeTab", StringBuilderCache.release(sb));
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        bottomTabAbility.e31();
                    }
                }
            }
        };
    }

    @Override // X.C1BUP
    public final void LJJIZ(int i) {
        super.LJJIZ(i);
        Context context = this.a.LIZIZ;
        if (context != null) {
            LJJJLL(context);
        }
    }

    @Override // X.C1BUP
    public final void LJJJJL(Bundle bundle) {
        C1BKP c1bkpLIZ = C858800Xfn.LIZ(tabId());
        if (c1bkpLIZ != null) {
            c1bkpLIZ.LIZLLL();
        }
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LIZ(Bundle bundle) {
        C1BN0 mPFTabChangeAbility;
        super.LIZ(bundle);
        Context context = this.a.LIZIZ;
        if (context != null) {
            LJJJLL(context);
        }
        if (C1BUX.LIZIZ.LIZLLL() && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.yV(this.e, "homepage_home");
        }
    }

    public final void LJJJLL(final Context context) {
        if (this.c) {
            return;
        }
        this.c = true;
        C1BSB c1bsb = new C1BSB() { // from class: com.ss.android.ugc.aweme.homepage.tab.business.bottom.HomepageHomeTab$registerDoubleClickTabRefresh$doubleClickListener$1
            public final C1BKP LIZ;

            @Override // X.C1BSB
            public final boolean LIZIZ() {
                return C2SwitchPreviewClickOptimizeExp.LIZ();
            }

            @Override // X.C1BSB
            public final void LIZLLL() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LIZ(context);
                }
            }

            @Override // X.C1BSB
            public final void onLongPress() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LIZIZ(context);
                }
            }

            @Override // X.C1BSB
            public final void LIZ() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LJ(context);
                }
                EventBusWrapper.post(new Object() { // from class: X.1BKQ
                });
            }

            @Override // X.C1BSB
            public final boolean LIZJ() {
                String strCurrentShowTab;
                Activity activityLIZ;
                View viewFindViewById;
                if (((Boolean) BottomTabClickDelayFixExp.LIZ.getValue()).booleanValue() && !this.LIZIZ.LJJIJLIJ()) {
                    return true;
                }
                Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(329));
                String strCurrentShowTab2 = null;
                if (C2HomePageLongPressExp.LIZJ() && Intrinsics.areEqual(lazy.getValue(), "direct_switch_c2")) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        strCurrentShowTab = topTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container")) {
                        Lazy lazy2 = C2DirectSwitchClickPreloadExp.LIZ;
                        if ((((Number) lazy2.getValue()).intValue() == 1 || ((Number) lazy2.getValue()).intValue() == 2) && !this.LIZIZ.d) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Context context2 = context;
                            if (((Number) lazy2.getValue()).intValue() == 2 && (activityLIZ = C800100VKb.LIZ(context2)) != null && (viewFindViewById = activityLIZ.findViewById(R.id._4t4_res_0x7f0ac7d3)) != null) {
                                linkedHashMap.put("preload_viewpager", viewFindViewById);
                            }
                            linkedHashMap.put("preload_page", "homepage_square");
                            linkedHashMap.put("preload_context", context2);
                            C2206801BIl.LIZ(linkedHashMap);
                            this.LIZIZ.d = true;
                        }
                    }
                }
                if (C2FeedSwitchPreviewEntry.LIZIZ() && C2PreviewSettingImpl.LJ().isOpen() && C2SwitchPreviewClickOptimizeExp.LIZ() && (!C2HomePageLongPressExp.LIZJ() || Intrinsics.areEqual(lazy.getValue(), "preview_mode"))) {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        strCurrentShowTab2 = topTabAbility2.currentShowTab();
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot_container")) {
                        return true;
                    }
                }
                return false;
            }

            {
                this.LIZ = C858800Xfn.LIZ(this.LIZIZ.tabId());
            }
        };
        C1BNO c1bno = new C1BNO() { // from class: X.1BMa
            @Override // X.C1BNO
            public final boolean onIntercept() {
                if (!Intrinsics.areEqual(this.LIZ.a.LJ, "homepage_home")) {
                    return false;
                }
                return true;
            }
        };
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C2209831BUc.LJIILL(tabId(), new ViewOnTouchListenerC2209041BRb(context, c1bsb, c1bno));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        String strCurrentShowTab;
        Activity activity;
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        if (C2178981A9l.LIZ[predictScene.ordinal()] == 1 && LJJIJLIJ()) {
            if (C2FeedSwitchPreviewEntry.LIZIZ() && !Intrinsics.areEqual(C2PreviewSettingImpl.LJ().getSetting(), "direct_switch_c2")) {
                C1BJI.LIZIZ.LIZ = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("previewMob touchTime:");
                sb.append(System.currentTimeMillis());
                sb.append(' ');
                ALog.d("xqdebug", StringBuilderCache.release(sb));
            }
            C1BJV c1bjv = C1BJV.LIZ;
            Context context = this.a.LIZIZ;
            c1bjv.getClass();
            C2206941BIz c2206941BIz = C1BJI.LIZ;
            if (!c2206941BIz.LJIIIZ) {
                c2206941BIz.LIZ = System.currentTimeMillis();
            }
            if (((Boolean) C2BottomTabTouchPreloadExp.LIZ.getValue()).booleanValue() && C2HomePageLongPressExp.LIZ() && Intrinsics.areEqual(C2PreviewSettingImpl.LJ().getSetting(), "direct_switch_c2") && !C1BJV.LIZLLL) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                View viewFindViewById = null;
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab(true);
                } else {
                    strCurrentShowTab = null;
                }
                if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot")) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("preload_page", "homepage_square");
                    if (context != null) {
                        linkedHashMap.put("preload_context", context);
                        if (!(context instanceof FragmentActivity) || (activity = (Activity) context) == null) {
                            activity = null;
                        }
                        if (((Boolean) PrecreateFragmentMobFixSettings.LIZ.getValue()).booleanValue()) {
                            linkedHashMap.put("filter_first_feed_client_show", Boolean.TRUE);
                        }
                        if (activity != null) {
                            viewFindViewById = activity.findViewById(R.id._4t4_res_0x7f0ac7d3);
                        }
                        if ((viewFindViewById instanceof InterfaceC2207861BMn) && viewFindViewById != null) {
                            linkedHashMap.put("preload_viewpager", viewFindViewById);
                        }
                    }
                    C038E c038e = IC2LaunchPreloadTask.LIZ;
                    C2PreloadType c2PreloadType = C2PreloadType.BOTTOM_TAB_TOUCH_DOWN;
                    c038e.getClass();
                    C038E.LIZ(c2PreloadType, linkedHashMap);
                    C1BJV.LIZLLL = true;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, kotlin.Unit] */
    @Override // X.C1BUP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(X.C1BMZ r15) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.business.bottom.HomepageHomeTab.LJJJJJ(X.1BMZ):void");
    }

    public static void LJJJLIIL(AbstractC21647719h2 abstractC21647719h2, Aweme aweme) {
        String strCurrentShowTab;
        String str;
        Fragment fragmentYk1 = null;
        if (abstractC21647719h2 != null) {
            fragmentYk1 = abstractC21647719h2.Yk1();
        }
        if ((fragmentYk1 instanceof InterfaceC2209291BSa) && fragmentYk1 != null) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(false)) == null) {
                strCurrentShowTab = "";
            }
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LIZIZ() == 2) {
                str = "click_button_tab";
            } else {
                str = "click_button_icon";
            }
            C2208721BPv.LJII(aweme, "click_bottom_tab", strCurrentShowTab, str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.Map] */
    @Override // X.C1BUP, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = C1BKX.LIZ(event, publicMobParams);
        }
        return (Map) callScope.getCallResult().value;
    }
}
