package com.ss.android.ugc.aweme.profile.ui;

import X.AbstractC19287710Rc;
import X.C01Z8;
import X.C029F;
import X.C029G;
import X.C10P5;
import X.C10T0;
import X.C1333090kga;
import X.C19288310Ri;
import X.C19290510Se;
import X.C19348710g6;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.BrandTab;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class BrandTabFragment extends AbstractC19287710Rc {
    public Map<Integer, View> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public C1333090kga f11884m;
    public String n;
    public String o;
    public BrandTab p;
    public boolean q;

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/BrandTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BrandTabFragment";
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return _$_findCachedViewById(R.id.recycler_view);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        if (this.f11884m != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IRifleContainerViewHandler iRifleContainerViewHandler;
        super.onDestroyView();
        C1333090kga c1333090kga = this.f11884m;
        if (c1333090kga != null && (iRifleContainerViewHandler = c1333090kga.d) != null) {
            iRifleContainerViewHandler.release();
        }
        EventBusWrapper.unregister(this);
        ((LinkedHashMap) this.l).clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        IRifleContainerViewHandler iRifleContainerViewHandler;
        super.onPause();
        C1333090kga c1333090kga = this.f11884m;
        if (c1333090kga != null && (iRifleContainerViewHandler = c1333090kga.d) != null) {
            iRifleContainerViewHandler.onEvent("viewDisappeared", null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        IRifleContainerViewHandler iRifleContainerViewHandler;
        super.onResume();
        C1333090kga c1333090kga = this.f11884m;
        if (c1333090kga != null && (iRifleContainerViewHandler = c1333090kga.d) != null) {
            iRifleContainerViewHandler.onEvent("viewAppeared", null);
        }
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        String brandTab;
        String string;
        try {
            brandTab = C01Z8.LIZIZ.LIZ.getDouyinFeBusiness().getBrandTab();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.bra1", "selazd", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            brandTab = "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Fdouyin_falcon%2Fad%2Fchallenge_brand_tab%2Fpage_challenge_car%2FcarList%3Fhide_nav_bar%3D1%26module_name%3Dpage_challenge_car_list%26hide_source%3D1&hide_nav_bar=1&module_name=page_challenge_car_list&hide_source=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel%3Dfe_rn_lyon_challenge_brand_tab%26bundle%3Dindex.js%26module_name%3Dpage_challenge_car_list%26hide_nav_bar%3D1";
        }
        Intrinsics.checkNotNull(brandTab);
        C029F c029fLIZ = C029G.LIZ(brandTab);
        String str = this.o;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c029fLIZ.LIZ("user_id", str);
        String str3 = this.n;
        if (str3 != null) {
            str2 = str3;
        }
        c029fLIZ.LIZ("sec_user_id", str2);
        BrandTab brandTab2 = this.p;
        if (brandTab2 == null || (string = Integer.valueOf(brandTab2.getIndustryType()).toString()) == null) {
            string = "0";
        }
        c029fLIZ.LIZ("industry_type", string);
        String string2 = c029fLIZ.LIZIZ().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        C1333090kga c1333090kga = this.f11884m;
        if (c1333090kga != null) {
            c1333090kga.b = string2;
            c1333090kga.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
      0x000d: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.profile.model.User r4) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r4 == 0) goto La
            java.lang.String r1 = r4.getUid()
            if (r1 != 0) goto Ld
        La:
            r1 = r2
            if (r4 == 0) goto L14
        Ld:
            java.lang.String r0 = r4.getSecUid()
            if (r0 == 0) goto L14
            r2 = r0
        L14:
            r3.n = r2
            r3.o = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.BrandTabFragment.W(com.ss.android.ugc.aweme.profile.model.User):void");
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
        Aweme aweme;
        User user;
        if (Intrinsics.areEqual(c19290510Se.LIZIZ, this) && c19290510Se.LIZ) {
            if (this.g) {
                Fragment parentFragment = getParentFragment();
                if (parentFragment != null && parentFragment.isResumed()) {
                    C10T0.LJFF(c19290510Se.LIZJ, c19290510Se.LIZLLL, c19290510Se.LJ);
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
            C10T0.LJFF(user, bundle, aweme);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void top(C895903Vi event) {
        boolean zAreEqual;
        String asString;
        JsonElement jsonElement;
        IRifleContainerViewHandler iRifleContainerViewHandler;
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZIZ)).getAsJsonObject();
        JsonElement jsonElement2 = asJsonObject.get("data");
        String containerId = null;
        if (jsonElement2 != null && !jsonElement2.isJsonNull() && (jsonElement = jsonElement2.getAsJsonObject().get("reactId")) != null && !jsonElement.isJsonNull()) {
            String asString2 = jsonElement.getAsString();
            C1333090kga c1333090kga = this.f11884m;
            if (c1333090kga != null && (iRifleContainerViewHandler = c1333090kga.d) != null) {
                containerId = iRifleContainerViewHandler.getContainerId();
            }
            zAreEqual = Intrinsics.areEqual(asString2, containerId);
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
        this.n = str2;
        this.o = str;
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
        this.n = secAuthorUid;
        this.o = authorUid;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(getActivity()) { // from class: com.ss.android.ugc.aweme.profile.ui.BrandTabFragment.onViewCreated.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        this.f11884m = new C1333090kga(activity, this.q);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setAdapter(this.f11884m);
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
        BrandTab brandTab;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        User user = data.LIZIZ;
        if (user != null && (tabSetting = user.getTabSetting()) != null && (brandTab = tabSetting.getBrandTab()) != null) {
            this.p = brandTab;
        }
        boolean z2 = data.LIZ;
        this.q = z2;
        if (z2) {
            this.d = data.LIZLLL;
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
            this.n = secUid;
            this.o = uid;
            this.c = data.LJ;
            return;
        }
        C10T0.LJFF(data.LIZIZ, data.LJI, data.LIZJ);
    }
}
