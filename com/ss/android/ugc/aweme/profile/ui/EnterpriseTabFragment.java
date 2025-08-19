package com.ss.android.ugc.aweme.profile.ui;

import X.AbstractC19287710Rc;
import X.AbstractC19292410Sx;
import X.C028L;
import X.C1062803yx;
import X.C10OK;
import X.C10P5;
import X.C10S2;
import X.C10T0;
import X.C10T1;
import X.C10TZ;
import X.C1567160qm7;
import X.C1567170qm8;
import X.C19286210Qn;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290510Se;
import X.C19290810Sh;
import X.C19291410Sn;
import X.C19348710g6;
import X.C788130Up6;
import X.C895903Vi;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.pad_api.experiment.PadEnableEnterpriseRotateExperiment;
import com.ss.android.ugc.aweme.profile.model.EnterpriseTab;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class EnterpriseTabFragment extends AbstractC19287710Rc implements C10S2 {
    public Map<Integer, View> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public AbstractC19292410Sx<? extends RecyclerView.ViewHolder> f11888m;
    public User n;
    public Aweme o;
    public boolean p;
    public String q;
    public Boolean r;
    public Observer<BreakPointUpdate> s;

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return true;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/EnterpriseTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EnterpriseTabFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        HV();
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return _$_findCachedViewById(R.id.recycler_view);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = this.f11888m;
        if (abstractC19292410Sx == null || abstractC19292410Sx.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = this.f11888m;
        if (abstractC19292410Sx != null) {
            abstractC19292410Sx.onPause();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = this.f11888m;
        if (abstractC19292410Sx != null) {
            abstractC19292410Sx.onResume();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void xV() {
        if (this.g) {
            IV();
        } else {
            IV();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.s;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = this.f11888m;
        if (abstractC19292410Sx != null) {
            abstractC19292410Sx.LLLLJI();
        }
        EventBusWrapper.unregister(this);
        ((LinkedHashMap) this.l).clear();
    }

    public final void IV() {
        C1567170qm8 c1567170qm8;
        C1567160qm7 c1567160qm7;
        IKitViewService iKitViewService;
        KitType kitType;
        IKitViewService iKitViewService2;
        AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = this.f11888m;
        if (abstractC19292410Sx instanceof C1567170qm8) {
            c1567170qm8 = (C1567170qm8) abstractC19292410Sx;
        } else {
            c1567170qm8 = null;
        }
        if (c1567170qm8 != null) {
            IKitViewService iKitViewService3 = c1567170qm8.f;
            if (iKitViewService3 != null) {
                kitType = iKitViewService3.getKitType();
            } else {
                kitType = null;
            }
            if (kitType == KitType.LYNX && (iKitViewService2 = c1567170qm8.f) != null) {
                iKitViewService2.sendEvent("viewDisappeared", null);
            }
        }
        AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx2 = this.f11888m;
        if ((abstractC19292410Sx2 instanceof C1567160qm7) && (c1567160qm7 = (C1567160qm7) abstractC19292410Sx2) != null && (iKitViewService = c1567160qm7.f) != null) {
            iKitViewService.sendEvent("viewDisappeared", null);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (getUserVisibleHint() && CommonAdDataBaseUtils.LJJJJL(this.o) && (aweme = this.o) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(getActivity(), "homepage_ad", "businesstab_show", FeedRawAdLogServiceImpl.LJLLI().LIZ(getActivity(), this.o), awemeRawAdLIZIZ);
        }
    }

    public final void HV() {
        String aid;
        SharePrefCacheItem<String> mpTab;
        String cache;
        TabSetting tabSetting;
        EnterpriseTab enterpriseTab;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enterprise_tab_extra", this.q);
        Aweme aweme = this.o;
        AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        linkedHashMap.put("aweme_group_id", aid);
        List<String> list = C028L.LIZ;
        User user = this.n;
        if (!C10T1.LJ(user) ? (mpTab = SharePrefCache.inst().getMpTab()) == null || (cache = mpTab.getCache()) == null : user == null || (tabSetting = user.getTabSetting()) == null || (enterpriseTab = tabSetting.getEnterpriseTab()) == null || (cache = enterpriseTab.getTabLink()) == null) {
            cache = "";
        }
        String strLIZ = C028L.LIZ(cache, linkedHashMap, linkedHashMap, 8);
        if (strLIZ == null) {
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "aweme://lynxview", false, 2, null)) {
            if (!(this.f11888m instanceof C1567170qm8)) {
                this.f11888m = new C1567170qm8(this, this.p);
            }
        } else if (!(this.f11888m instanceof C1567160qm7)) {
            this.f11888m = new C1567160qm7(this, this.p);
        }
        if (_$_findCachedViewById(R.id.recycler_view) == null && this.r == null) {
            this.r = Boolean.TRUE;
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView != null) {
            AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx2 = this.f11888m;
            if (abstractC19292410Sx2 != null) {
                abstractC19292410Sx2.a = strLIZ;
                abstractC19292410Sx2.notifyDataSetChanged();
                abstractC19292410Sx = abstractC19292410Sx2;
            }
            recyclerView.setAdapter(abstractC19292410Sx);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void setAweme(Aweme aweme) {
        this.o = aweme;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void xv(C19286210Qn c19286210Qn) {
        if (this.g) {
            C10T0.LJFF(c19286210Qn.LIZIZ, c19286210Qn.LIZJ, c19286210Qn.LIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.profile.model.User r4) {
        /*
            r3 = this;
            boolean r0 = r3.g
            if (r0 == 0) goto L2b
            boolean r2 = X.C10W6.LJJI(r4)
            X.10Sh r0 = X.C19287610Rb.LIZIZ(r3)
            if (r0 == 0) goto L29
            X.10TZ r1 = r0.a
            r1.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager> r0 = com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager.class
            X.10TV r0 = r1.LIZLLL(r0)
            com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager r0 = (com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager) r0
            if (r0 == 0) goto L29
            boolean r0 = r0.w
        L1f:
            if (r2 != 0) goto L23
            if (r0 == 0) goto L28
        L23:
            r3.n = r4
            r3.HV()
        L28:
            return
        L29:
            r0 = 0
            goto L1f
        L2b:
            if (r4 == 0) goto L33
            r4.getUid()
            r4.getSecUid()
        L33:
            r3.n = r4
            r3.HV()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.EnterpriseTabFragment.W(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.l).get(Integer.valueOf(R.id.recycler_view));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view)) != null) {
                this.l.put(Integer.valueOf(R.id.recycler_view), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void fe(C19290510Se c19290510Se) throws JSONException {
        Aweme aweme;
        User user;
        if (Intrinsics.areEqual(this, c19290510Se.LIZIZ) && c19290510Se.LIZ) {
            if (this.g) {
                Fragment parentFragment = getParentFragment();
                if (parentFragment != null && parentFragment.isResumed()) {
                    C10T0.LJI(c19290510Se.LIZJ, c19290510Se.LIZLLL, c19290510Se.LJ);
                    return;
                }
                return;
            }
            C19348710g6 c19348710g6LIZJ = C19288310Ri.LIZJ(this);
            Bundle bundle = null;
            if (c19348710g6LIZJ != null) {
                aweme = c19348710g6LIZJ.LIZIZ;
                user = c19348710g6LIZJ.LJJLL;
                bundle = c19348710g6LIZJ.LJLILLLLZI;
            } else {
                aweme = null;
                user = null;
            }
            C10T0.LJI(user, bundle, aweme);
        }
    }

    public final boolean JV(C895903Vi c895903Vi) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject;
        if (SettingsManager.getInstance().getBooleanValue("disable_company_tab_auto_scroll", false)) {
            return false;
        }
        String strLLLLIL = null;
        if (c895903Vi != null && (jSONObject = c895903Vi.LIZIZ) != null) {
            strOptString = jSONObject.optString("eventName");
        } else {
            strOptString = null;
        }
        if (!Intrinsics.areEqual(strOptString, "mp_tab_top_scroll_to")) {
            return false;
        }
        JSONObject jSONObject2 = c895903Vi.LIZIZ;
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
            strOptString2 = jSONObjectOptJSONObject.optString("reactId");
        } else {
            strOptString2 = null;
        }
        AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = this.f11888m;
        if (abstractC19292410Sx != null) {
            strLLLLIL = abstractC19292410Sx.LLLLIL();
        }
        if (!Intrinsics.areEqual(strOptString2, strLLLLIL)) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void top(C895903Vi event) {
        boolean zAreEqual;
        String asString;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZIZ)).getAsJsonObject();
        JsonElement jsonElement2 = asJsonObject.get("data");
        String strLLLLIL = null;
        if (jsonElement2 != null && !jsonElement2.isJsonNull() && (jsonElement = jsonElement2.getAsJsonObject().get("reactId")) != null && !jsonElement.isJsonNull()) {
            String asString2 = jsonElement.getAsString();
            AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = this.f11888m;
            if (abstractC19292410Sx != null) {
                strLLLLIL = abstractC19292410Sx.LLLLIL();
            }
            zAreEqual = Intrinsics.areEqual(asString2, strLLLLIL);
        } else {
            zAreEqual = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zAreEqual);
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            JsonElement jsonElement3 = asJsonObject.get("eventName");
            if (jsonElement3 != null && (asString = jsonElement3.getAsString()) != null) {
                if (Intrinsics.areEqual(asString, "mp_tab_top_arrived") || Intrinsics.areEqual(asString, "mp_tab_top_left")) {
                    if (Intrinsics.areEqual(asString, "mp_tab_top_arrived")) {
                        ((EnterpriseRecyclerView) _$_findCachedViewById(R.id.recycler_view)).getEnterTabManager().LIZ = true;
                    } else {
                        if (!Intrinsics.areEqual(asString, "mp_tab_top_left")) {
                            return;
                        }
                        ((EnterpriseRecyclerView) _$_findCachedViewById(R.id.recycler_view)).getEnterTabManager().LIZ = false;
                    }
                }
            }
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        super.updateAweme(aweme, z);
        if (aweme != null) {
            aweme.getAuthorUid();
            aweme.getSecAuthorUid();
        }
        this.o = aweme;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (PadEnableEnterpriseRotateExperiment.LIZ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig(view);
            breakPointConfig.setOrientation(3);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.10Sy
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    this.a.HV();
                }
            };
            duxWindowAdaptManager.getClass();
            this.s = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(getActivity()) { // from class: com.ss.android.ugc.aweme.profile.ui.EnterpriseTabFragment.onViewCreated.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        if (Intrinsics.areEqual(this.r, Boolean.TRUE)) {
            this.r = Boolean.FALSE;
            HV();
        }
    }

    @Override // X.C10S2
    public final void yR0(C895903Vi broadCastEvent, Function0<Unit> function) {
        int currentItem;
        C10OK c10okLJJZZIII;
        boolean zJV;
        JSONObject jSONObjectOptJSONObject;
        int currentItem2;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        Intrinsics.checkNotNullParameter(function, "function");
        Fragment item = null;
        if (this.g) {
            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this);
            if (c19290810ShLIZIZ != null) {
                C10TZ c10tz = c19290810ShLIZIZ.a;
                c10tz.getClass();
                PandaProfileMyPager pandaProfileMyPager = (PandaProfileMyPager) c10tz.LIZLLL(PandaProfileMyPager.class);
                if (pandaProfileMyPager != null) {
                    C1062803yx c1062803yx = pandaProfileMyPager.i;
                    if (c1062803yx != null) {
                        currentItem2 = c1062803yx.getCurrentItem();
                        if (currentItem2 < 0) {
                            return;
                        }
                    } else {
                        currentItem2 = 0;
                    }
                    C10OK c10okLJLIIIL = pandaProfileMyPager.LJLIIIL();
                    if (c10okLJLIIIL != null && currentItem2 < c10okLJLIIIL.getCount()) {
                        C10OK c10okLJLIIIL2 = pandaProfileMyPager.LJLIIIL();
                        if (c10okLJLIIIL2 != null) {
                            item = c10okLJLIIIL2.getItem(currentItem2);
                        }
                        if (Intrinsics.areEqual(this, item)) {
                            zJV = JV(broadCastEvent);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this);
            if (c19291410SnLIZLLL == null) {
                return;
            }
            C10TZ c10tz2 = c19291410SnLIZLLL.a;
            c10tz2.getClass();
            PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) c10tz2.LIZLLL(PandaProfileUserPager.class);
            if (pandaProfileUserPager == null) {
                return;
            }
            C1062803yx c1062803yx2 = pandaProfileUserPager.g;
            if (c1062803yx2 != null) {
                currentItem = c1062803yx2.getCurrentItem();
                if (currentItem < 0) {
                    return;
                }
            } else {
                currentItem = 0;
            }
            C10OK c10okLJJZZIII2 = pandaProfileUserPager.LJJZZIII();
            if (c10okLJJZZIII2 == null || currentItem >= c10okLJJZZIII2.getCount() || (c10okLJJZZIII = pandaProfileUserPager.LJJZZIII()) == null || this != c10okLJJZZIII.getItem(currentItem)) {
                return;
            } else {
                zJV = JV(broadCastEvent);
            }
        }
        if (zJV) {
            function.invoke();
            JSONObject jSONObject = broadCastEvent.LIZIZ;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("scrollTop");
                AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = this.f11888m;
                if (abstractC19292410Sx != null) {
                    UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), iOptInt);
                    abstractC19292410Sx.LLLLL();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZ(C10S2.class, this, this);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        return LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d2aa9, (ViewGroup) null);
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) throws JSONException {
        JSONObject jsonObject;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.p = data.LIZ;
        this.n = data.LIZIZ;
        this.o = data.LIZJ;
        this.q = data.LJFF;
        Bundle bundle = data.LJI;
        if (bundle != null) {
            String string = bundle.getString("ecom_share_track_params");
            String strOptString3 = null;
            if (string != null) {
                jsonObject = JsonUtilKt.toJsonObject(string);
            } else {
                jsonObject = null;
            }
            if (StringUtilKt.isNotNullOrEmpty(this.q)) {
                jSONObject = new JSONObject(this.q);
            } else {
                jSONObject = new JSONObject();
            }
            if (jsonObject != null) {
                strOptString = jsonObject.optString("is_ec_shopping");
            } else {
                strOptString = null;
            }
            jSONObject.put("is_ec_shopping", strOptString);
            if (jsonObject != null) {
                strOptString2 = jsonObject.optString("share_object");
            } else {
                strOptString2 = null;
            }
            jSONObject.put("share_object", strOptString2);
            if (jsonObject != null) {
                strOptString3 = jsonObject.optString("share_content");
            }
            jSONObject.put("share_content", strOptString3);
            this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        if (this.p) {
            this.d = data.LIZLLL;
            User user = data.LIZIZ;
            if (user != null) {
                user.getUid();
            }
            User user2 = data.LIZIZ;
            if (user2 != null) {
                user2.getSecUid();
            }
            this.c = data.LJ;
            return;
        }
        C10T0.LJI(this.n, data.LJI, data.LIZJ);
    }
}
