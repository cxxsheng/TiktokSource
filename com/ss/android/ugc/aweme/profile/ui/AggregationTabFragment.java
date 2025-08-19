package com.ss.android.ugc.aweme.profile.ui;

import X.AbstractC19287710Rc;
import X.AbstractC19292410Sx;
import X.C01Z8;
import X.C028L;
import X.C10P5;
import X.C10T0;
import X.C1567140qm5;
import X.C1567220qmD;
import X.C19286210Qn;
import X.C19290510Se;
import X.C19292310Sw;
import X.C895903Vi;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.BulletHostProxy;
import com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class AggregationTabFragment extends AbstractC19287710Rc {
    public Map<Integer, View> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public C1567140qm5 f11883m;
    public String n;
    public String o;
    public boolean p;
    public Boolean q;

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/AggregationTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AggregationTabFragment";
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return _$_findCachedViewById(R.id.recycler_view);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        if (this.f11883m != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C1567140qm5 c1567140qm5 = this.f11883m;
        if (c1567140qm5 != null) {
            c1567140qm5.onPause();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1567140qm5 c1567140qm5 = this.f11883m;
        if (c1567140qm5 != null) {
            c1567140qm5.onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1567140qm5 c1567140qm5 = this.f11883m;
        if (c1567140qm5 != null) {
            c1567140qm5.LLLLJI();
        }
        EventBusWrapper.unregister(this);
        ((LinkedHashMap) this.l).clear();
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        String str;
        String strLIZ;
        Map<String, String> map;
        Map<String, String> map2;
        if (Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), this.n)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C1567140qm5 c1567140qm5 = this.f11883m;
        if (c1567140qm5 == null && this.q == null) {
            this.q = Boolean.TRUE;
        }
        if (c1567140qm5 != null && (map2 = c1567140qm5.b) != null) {
            String str2 = this.n;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            map2.put("user_id", str2);
            String str4 = this.o;
            if (str4 != null) {
                str3 = str4;
            }
            map2.put("sec_user_id", str3);
            map2.put("log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("tab_name", "content_aggregation"), TuplesKt.to("enter_from", str)))));
        }
        try {
            strLIZ = C01Z8.LIZIZ.LIZ.getDouyinFeBusiness().getAggregationTab();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.agg3", "selazd", "java/lang/Exception", ProfileManager.VERSION);
            strLIZ = "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fpage_challenge_brand_tab%2Fmention%3Fmodule_name%3Dpage_challenge_mention%26hide_nav_bar%3D1%26loading_bgcolor%3D161823&module_name=page_challenge_mention&hide_nav_bar=1&loading_bgcolor=161823&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fmodule_name%3Dpage_challenge_mention%26hide_nav_bar%3D1%26loading_bgcolor%3D161823%26bundle%3Dindex.js%26channel%3Dfe_rn_lyon_challenge_brand_tab";
        }
        Intrinsics.checkNotNull(strLIZ);
        if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "aweme://webview", false, 2, null)) {
            List<String> list = C028L.LIZ;
            C1567140qm5 c1567140qm52 = this.f11883m;
            if (c1567140qm52 != null) {
                map = c1567140qm52.b;
            } else {
                map = null;
            }
            strLIZ = C028L.LIZ(strLIZ, null, map, 8);
        }
        C1567140qm5 c1567140qm53 = this.f11883m;
        if (c1567140qm53 != null) {
            c1567140qm53.a = strLIZ;
            c1567140qm53.notifyDataSetChanged();
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void xv(C19286210Qn c19286210Qn) {
        if (this.g) {
            C10T0.LJ(c19286210Qn.LIZIZ, c19286210Qn.LIZJ, c19286210Qn.LIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014 A[PHI: r1
      0x0014: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:9:0x0012, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.profile.model.User r4) {
        /*
            r3 = this;
            super.W(r4)
            boolean r0 = r3.g
            if (r0 != 0) goto L1f
            java.lang.String r2 = ""
            if (r4 == 0) goto L11
            java.lang.String r1 = r4.getUid()
            if (r1 != 0) goto L14
        L11:
            r1 = r2
            if (r4 == 0) goto L1b
        L14:
            java.lang.String r0 = r4.getSecUid()
            if (r0 == 0) goto L1b
            r2 = r0
        L1b:
            r3.o = r2
            r3.n = r1
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.AggregationTabFragment.W(com.ss.android.ugc.aweme.profile.model.User):void");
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
    public final void fe(C19290510Se c19290510Se) {
        if (Intrinsics.areEqual(c19290510Se.LIZIZ, this) && c19290510Se.LIZ) {
            if (this.g) {
                Fragment parentFragment = getParentFragment();
                if (parentFragment != null && parentFragment.isResumed()) {
                    C10T0.LJ(c19290510Se.LIZJ, c19290510Se.LIZLLL, c19290510Se.LJ);
                    return;
                }
                return;
            }
            C10T0.LJ(c19290510Se.LIZJ, c19290510Se.LIZLLL, c19290510Se.LJ);
        }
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
            C1567140qm5 c1567140qm5 = this.f11883m;
            if (c1567140qm5 != null) {
                strLLLLIL = c1567140qm5.LLLLIL();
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

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        this.o = str2;
        this.n = str;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        String authorUid;
        super.updateAweme(aweme, z);
        String secAuthorUid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            authorUid = null;
        }
        this.o = secAuthorUid;
        this.n = authorUid;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0qm5] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(getActivity()) { // from class: com.ss.android.ugc.aweme.profile.ui.AggregationTabFragment.onViewCreated.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        final FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        final boolean z = this.p;
        this.f11883m = new AbstractC19292410Sx<C1567220qmD>(activity, z) { // from class: X.0qm5
            public final Activity c;
            public final boolean d;
            public IRifleContainerViewHandler e;

            @Override // X.AbstractC19292410Sx
            public final void LLLLL() {
            }

            @Override // X.AbstractC19292410Sx
            public final void LLLLLIL(String str, JSONObject jSONObject) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return 1;
            }

            @Override // X.AbstractC19292410Sx
            public final void LLLLJI() {
                IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
                if (iRifleContainerViewHandler != null) {
                    iRifleContainerViewHandler.release();
                }
            }

            @Override // X.AbstractC19292410Sx
            public final String LLLLIL() {
                IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
                if (iRifleContainerViewHandler != null) {
                    return iRifleContainerViewHandler.getContainerId();
                }
                return null;
            }

            @Override // X.AbstractC19292410Sx
            public final void onPause() {
                IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
                if (iRifleContainerViewHandler != null) {
                    iRifleContainerViewHandler.onEvent("viewDisappeared", null);
                }
            }

            @Override // X.AbstractC19292410Sx
            public final void onResume() {
                IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
                if (iRifleContainerViewHandler != null) {
                    iRifleContainerViewHandler.onEvent("viewAppeared", null);
                }
            }

            {
                Intrinsics.checkNotNullParameter(activity, "context");
                this.c = activity;
                this.d = z;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C1567220qmD(new FrameLayout(parent.getContext()));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C1509990pHu c1509990pHu;
                C1542540q8P c1542540q8P;
                final C1567220qmD holder = (C1567220qmD) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                final int fullScreenHeight = ((ScreenUtils.getFullScreenHeight(this.c) - ScreenUtils.getStatusBarHeight()) - ((int) this.c.getResources().getDimension(R.dimen.uikit_default_title_bar_height))) - UnitUtils.dp2px(40.0d);
                if (this.d) {
                    fullScreenHeight -= (int) this.c.getResources().getDimension(R.dimen.__res_0x7f07070d);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, new ViewGroup.LayoutParams(ScreenUtils.getScreenWidth(this.c), fullScreenHeight));
                String str = this.a;
                if (str != null) {
                    RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str, new ContainerViewStrategy() { // from class: X.0qm6
                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final boolean needAutoReleaseWhenDetached() {
                            return false;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final ViewGroup getContainerView() {
                            return holder.a;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                        public final Context getContext() {
                            return holder.a.getContext();
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final ViewGroup.LayoutParams getLayoutParams() {
                            return new FrameLayout.LayoutParams(ScreenUtils.getScreenWidth(holder.a.getContext()), fullScreenHeight);
                        }
                    });
                    rifleLoaderBuilderWith.LIZIZ = true;
                    rifleLoaderBuilderWith.lynxGlobalPropsMap(this.b);
                    IBulletHostProxy iBulletHostProxyLIZ = BulletHostProxy.LIZ();
                    IRifleContainerViewHandler iRifleContainerViewHandler = null;
                    if (iBulletHostProxyLIZ == null) {
                        c1509990pHu = null;
                    } else {
                        c1509990pHu = new C1509990pHu(iBulletHostProxyLIZ);
                    }
                    rifleLoaderBuilderWith.bridgeMethodProvider(c1509990pHu);
                    rifleLoaderBuilderWith.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qR0
                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                        public final int getGravity() {
                            return 1;
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                        public final void onWebProgressUpdate(WebView webView, int i2) {
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                        public final void onLoadStart() {
                            ILoadingViewSetter.DefaultImpls.onLoadStart(this);
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                        public final FrameLayout.LayoutParams getLayoutParams() {
                            return ILoadingViewSetter.DefaultImpls.getLayoutParams(this);
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                        public final int[] getMargin() {
                            return new int[]{DimensUtilKt.getDp(0), DimensUtilKt.getDp(80), DimensUtilKt.getDp(0), DimensUtilKt.getDp(0)};
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                        public final View getLoadingView(Context context) {
                            return ILoadingViewSetter.DefaultImpls.getLoadingView(this, context);
                        }
                    });
                    IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                    if (iAdHybridServiceLIZ != null && iAdHybridServiceLIZ.getDepend() != null) {
                        c1542540q8P = new C1542540q8P();
                    } else {
                        c1542540q8P = null;
                    }
                    rifleLoaderBuilderWith.resourceLoaderDepend(c1542540q8P);
                    rifleLoaderBuilderWith.LJJIJL = Intrinsics.areEqual(Uri.parse(str).getQueryParameter("show_loading"), ProfileManager.VERSION);
                    IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
                    if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                        iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
                    }
                    this.e = iRifleContainerViewHandler;
                }
            }
        };
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setAdapter(this.f11883m);
        if (Intrinsics.areEqual(this.q, Boolean.TRUE)) {
            this.q = Boolean.FALSE;
            LJIILLIIL();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        return LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d2aa9, (ViewGroup) null);
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String uid;
        TabSetting tabSetting;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.p = data.LIZ;
        User user = data.LIZIZ;
        if (user != null && (tabSetting = user.getTabSetting()) != null) {
            tabSetting.getAggregationTab();
        }
        if (this.p) {
            this.d = C19292310Sw.LIZIZ(9);
            User user2 = data.LIZIZ;
            String secUid = null;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            User user3 = data.LIZIZ;
            if (user3 != null) {
                secUid = user3.getSecUid();
            }
            this.o = secUid;
            this.n = uid;
            this.c = data.LJ;
            return;
        }
        C10T0.LJ(data.LIZIZ, data.LJI, data.LIZJ);
    }
}
