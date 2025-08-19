package com.ss.android.ugc.aweme.challenge.ui;

import X.AbstractC19287710Rc;
import X.C029G;
import X.C10W6;
import X.C1332610kfo;
import X.C895903Vi;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class EnterpriseTabFragment extends AbstractC19287710Rc {
    public Map<Integer, View> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public C1332610kfo f8864m;
    public Aweme n;

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return true;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/EnterpriseTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EnterpriseTabFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return _$_findCachedViewById(R.id.recycler_view);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        if (this.f8864m != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IRifleContainerViewHandler iRifleContainerViewHandler;
        super.onDestroyView();
        C1332610kfo c1332610kfo = this.f8864m;
        if (c1332610kfo != null && (iRifleContainerViewHandler = c1332610kfo.e) != null) {
            iRifleContainerViewHandler.release();
        }
        EventBusWrapper.unregister(this);
        ((LinkedHashMap) this.l).clear();
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (!C10W6.LJIIJJI(null)) {
            String cache = SharePrefCache.inst().getMpTab().getCache();
            Intrinsics.checkNotNullExpressionValue(cache, "getEnterpriseTabUrl(...)");
            String string = C029G.LIZ(cache).LIZIZ().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1332610kfo c1332610kfo = this.f8864m;
            if (c1332610kfo != null) {
                c1332610kfo.b = string;
                c1332610kfo.notifyDataSetChanged();
                return;
            }
            return;
        }
        throw null;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (getUserVisibleHint() && getActivity() != null && CommonAdDataBaseUtils.LJJJJL(this.n) && (aweme = this.n) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(getActivity(), "homepage_ad", "businesstab_show", FeedRawAdLogServiceImpl.LJLLI().LIZ(getActivity(), this.n), awemeRawAdLIZIZ);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void setAweme(Aweme aweme) {
        this.n = aweme;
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
            C1332610kfo c1332610kfo = this.f8864m;
            if (c1332610kfo != null) {
                strLLLLIL = c1332610kfo.LLLLIL();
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

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(getActivity()) { // from class: com.ss.android.ugc.aweme.challenge.ui.EnterpriseTabFragment.onViewCreated.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        this.f8864m = new C1332610kfo(this);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setAdapter(this.f8864m);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        return LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0630, (ViewGroup) null);
    }
}
