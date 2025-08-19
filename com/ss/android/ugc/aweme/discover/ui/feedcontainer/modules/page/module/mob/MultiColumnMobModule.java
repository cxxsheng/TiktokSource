package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import X.C03EW;
import X.C0Z4H;
import X.C0Z7F;
import X.C0ZHL;
import X.C1178580gfN;
import X.C1194160h4V;
import X.C1194170h4W;
import X.InterfaceC1176020gbF;
import X.InterfaceC883590Yeg;
import X.InterfaceC891850Ys0;
import Y.AObjectS164S0100000_26;
import Y.ASListenerS16S0100000_26;
import android.app.Activity;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.MultiColumnMobModule;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class MultiColumnMobModule extends BaseModule implements InterfaceC1176020gbF {
    public boolean f;
    public boolean g;
    public int i;
    public String d = "";
    public final Set<CachalotCard<?>> e = new LinkedHashSet();
    public long h = -1;

    @Override // X.InterfaceC1176020gbF
    public final void LJJJJI() {
        onTabUnSelected();
    }

    @Override // X.InterfaceC1176020gbF
    public final void LLJZIJLIL() {
        onTabSelected();
    }

    @Override // X.InterfaceC1176020gbF
    public final void onTabSelected() {
        if ((!this.e.isEmpty()) && !this.f) {
            K0();
            this.f = true;
            this.g = false;
        }
    }

    @Override // X.InterfaceC1176020gbF
    public final void onTabUnSelected() {
        if ((!this.e.isEmpty()) && !this.g) {
            L0();
            this.f = false;
            this.g = true;
        }
    }

    @Override // X.InterfaceC1176020gbF
    public final void resetState() {
        onTabUnSelected();
        this.e.clear();
        this.f = false;
        this.g = false;
        this.h = -1L;
    }

    public final String I0() {
        if (TextUtils.equals(this.d, "general")) {
            return "general_search";
        }
        if (TextUtils.equals(this.d, UGCMonitor.TYPE_VIDEO)) {
            return "search_result";
        }
        if (TextUtils.equals(this.d, "experience")) {
            return "search_experience";
        }
        return "unknown";
    }

    public final String J0() {
        SearchCommonMobParam searchCommonMobParamLJI;
        String str;
        String str2;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null) {
            searchCommonMobParamLJI = iSearchCommonMobParamProviderLIZ.LJI(this.d);
        } else {
            searchCommonMobParamLJI = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = "";
        if (searchCommonMobParamLJI == null || (str = searchCommonMobParamLJI.LIZIZ) == null) {
            str = "";
        }
        linkedHashMap.put("search_keyword", str);
        if (searchCommonMobParamLJI != null && (str2 = searchCommonMobParamLJI.LIZ) != null) {
            str3 = str2;
        }
        linkedHashMap.put("search_id", str3);
        String json = GsonUtil.toJson(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStart() {
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onStart", "business");
        super.onStart();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && fragment.isMenuVisible()) {
            onTabSelected();
        }
    }

    public final void K0() {
        this.h = System.currentTimeMillis();
        C1194160h4V c1194160h4V = new C1194160h4V();
        String enterFrom = I0();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        c1194160h4V.LIZ.appendParam("enter_from", enterFrom);
        String sceneName = I0();
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        c1194160h4V.LIZ.appendParam("scene_name", sceneName);
        String searchParams = J0();
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        c1194160h4V.LIZ.appendParam("search_params", searchParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_dual_scene", c1194160h4V.LIZ.builder(), "com.ss.android.ugc.aweme.search.mob.EnterDualSceneMobEvent", "com.ss.android.ugc.aweme.search.mob.EnterDualSceneMobEvent", "post", "()V", "0");
    }

    public final void L0() {
        C1194170h4W c1194170h4W = new C1194170h4W();
        String enterFrom = I0();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        c1194170h4W.LIZ.appendParam("enter_from", enterFrom);
        String searchParams = J0();
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        c1194170h4W.LIZ.appendParam("search_params", searchParams);
        String duration = String.valueOf(System.currentTimeMillis() - this.h);
        Intrinsics.checkNotNullParameter(duration, "duration");
        c1194170h4W.LIZ.appendParam("duration", duration);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_dual_scene", c1194170h4W.LIZ.builder(), "com.ss.android.ugc.aweme.search.mob.ExitDualSceneMobEvent", "com.ss.android.ugc.aweme.search.mob.ExitDualSceneMobEvent", "post", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        Fragment fragment;
        String localClassName;
        FragmentActivity fragmentActivity;
        boolean zPush = SceneContextTracker.push(this, "onStop", "business");
        super.onStop();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && fragment.isMenuVisible()) {
            Activity topActivity = ActivityStack.getTopActivity();
            String localClassName2 = null;
            if (topActivity != null) {
                localClassName = topActivity.getLocalClassName();
            } else {
                localClassName = null;
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null) {
                localClassName2 = fragmentActivity.getLocalClassName();
            }
            if (Intrinsics.areEqual(localClassName, localClassName2)) {
                onTabUnSelected();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        KeyEvent.Callback callbackLJJIJL;
        InterfaceC883590Yeg interfaceC883590Yeg;
        TabSearchModuleFeedFragment tabSearchModuleFeedFragment;
        TabFeedModel tabFeedModel;
        String tabType;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        SearchIntermediateViewModel.Companion.getClass();
        SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).yl1().observe(fragmentActivity, new C03EW(new ALambdaS910S0100000_26(this, 84)));
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 != null) {
            callbackLJJIJL = interfaceC891850Ys0.LJJIJL();
        } else {
            callbackLJJIJL = null;
        }
        if ((callbackLJJIJL instanceof InterfaceC883590Yeg) && (interfaceC883590Yeg = (InterfaceC883590Yeg) callbackLJJIJL) != null) {
            Fragment fragment = moduleContext.LIZIZ;
            if ((fragment instanceof TabSearchModuleFeedFragment) && (tabSearchModuleFeedFragment = (TabSearchModuleFeedFragment) fragment) != null && (tabFeedModel = tabSearchModuleFeedFragment.x) != null && (tabType = tabFeedModel.getTabType()) != null) {
                this.d = tabType;
                interfaceC883590Yeg.addOnScrollListener(new ASListenerS16S0100000_26(this, 2));
                interfaceC883590Yeg.LIZIZ(new C0Z7F() { // from class: X.0h4T
                    @Override // X.C0Z7F
                    public final void LIZ(RecyclerView.ViewHolder holder) {
                        C896500YzV c896500YzV;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if ((holder instanceof C896500YzV) && (c896500YzV = (C896500YzV) holder) != null) {
                            MultiColumnMobModule multiColumnMobModule = this.LIZ;
                            CachalotCard<?> cachalotCard = c896500YzV.b;
                            multiColumnMobModule.getClass();
                            Integer layoutType = cachalotCard.getModel().getLayoutType();
                            if ((layoutType == null || layoutType.intValue() != 1) && this.LIZ.e.remove(c896500YzV.b) && this.LIZ.e.isEmpty()) {
                                MultiColumnMobModule multiColumnMobModule2 = this.LIZ;
                                if (!multiColumnMobModule2.g) {
                                    multiColumnMobModule2.L0();
                                    MultiColumnMobModule multiColumnMobModule3 = this.LIZ;
                                    multiColumnMobModule3.f = false;
                                    multiColumnMobModule3.g = true;
                                }
                            }
                        }
                    }

                    @Override // X.C0Z7F
                    public final void LIZIZ(RecyclerView.ViewHolder holder) {
                        C896500YzV c896500YzV;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if ((holder instanceof C896500YzV) && (c896500YzV = (C896500YzV) holder) != null) {
                            MultiColumnMobModule multiColumnMobModule = this.LIZ;
                            CachalotCard<?> cachalotCard = c896500YzV.b;
                            multiColumnMobModule.getClass();
                            Integer layoutType = cachalotCard.getModel().getLayoutType();
                            if (layoutType == null || layoutType.intValue() != 1) {
                                MultiColumnMobModule multiColumnMobModule2 = this.LIZ;
                                if (multiColumnMobModule2.i != 2) {
                                    if (multiColumnMobModule2.e.size() == 0) {
                                        MultiColumnMobModule multiColumnMobModule3 = this.LIZ;
                                        if (!multiColumnMobModule3.f) {
                                            multiColumnMobModule3.K0();
                                            MultiColumnMobModule multiColumnMobModule4 = this.LIZ;
                                            multiColumnMobModule4.f = true;
                                            multiColumnMobModule4.g = false;
                                        }
                                    }
                                    this.LIZ.e.add(c896500YzV.b);
                                }
                            }
                        }
                    }
                });
                Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 == null || (next2 instanceof C0Z4H)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (next2 instanceof C0Z4H) {
                    obj = next2;
                }
                C0Z4H c0z4h = (C0Z4H) obj;
                if (c0z4h != null) {
                    c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 36));
                }
            }
        }
    }
}
