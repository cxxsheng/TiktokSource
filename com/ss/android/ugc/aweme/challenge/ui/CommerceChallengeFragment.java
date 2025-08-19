package com.ss.android.ugc.aweme.challenge.ui;

import X.C029F;
import X.C029G;
import X.C1332610kfo;
import X.C895903Vi;
import X.InterfaceC1330760kcp;
import X.InterfaceC1331000kdD;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class CommerceChallengeFragment extends AmeBaseFragment implements InterfaceC1330760kcp, InterfaceC1331000kdD {
    public final Rect c = new Rect();
    public boolean d = true;
    public String e;
    public String f;
    public C1332610kfo g;
    public String h;
    public EnterpriseRecyclerView j;

    @Override // X.InterfaceC1330760kcp
    public final void LLLLZLL() {
    }

    @Override // X.InterfaceC1330760kcp
    public final /* synthetic */ boolean Ul() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/CommerceChallengeFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommerceChallengeFragment";
    }

    @Override // X.InterfaceC1330760kcp
    public final boolean T1() {
        return this.d;
    }

    @Override // X.InterfaceC1331000kdD
    public final String getTitle() {
        String str = this.f;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1330760kcp, X.InterfaceC1324000kRv
    public final View LJJI() {
        EnterpriseRecyclerView enterpriseRecyclerView = this.j;
        if (enterpriseRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            return null;
        }
        return enterpriseRecyclerView;
    }

    @Override // X.InterfaceC1330760kcp
    public final void K8() {
        EnterpriseRecyclerView enterpriseRecyclerView = this.j;
        if (enterpriseRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            enterpriseRecyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = enterpriseRecyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.scrollToPosition(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IRifleContainerViewHandler iRifleContainerViewHandler;
        super.onDestroyView();
        C1332610kfo c1332610kfo = this.g;
        if (c1332610kfo != null && (iRifleContainerViewHandler = c1332610kfo.e) != null) {
            iRifleContainerViewHandler.release();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1330760kcp
    public final void refresh() {
        this.d = false;
        String str = this.h;
        if (str != null) {
            C029F c029fLIZ = C029G.LIZ(str);
            String str2 = this.e;
            if (str2 == null) {
                str2 = "";
            }
            c029fLIZ.LIZ("challenge_id", str2);
            String string = c029fLIZ.LIZIZ().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1332610kfo c1332610kfo = this.g;
            if (c1332610kfo != null) {
                c1332610kfo.b = string;
                c1332610kfo.notifyDataSetChanged();
            }
        }
    }

    public final void vV() {
        String strLLLLIL;
        if (Intrinsics.areEqual(uV(this.c), Boolean.TRUE)) {
            JSONObject jSONObject = new JSONObject();
            String strLLLLIL2 = null;
            try {
                jSONObject.put("eventName", "brand_room_show");
                C1332610kfo c1332610kfo = this.g;
                if (c1332610kfo != null) {
                    strLLLLIL = c1332610kfo.LLLLIL();
                } else {
                    strLLLLIL = null;
                }
                jSONObject.put("reactId", strLLLLIL);
                jSONObject.put("height", UnitUtils.px2dp(this.c.height()));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.com68", "senvisrnhe", "org/json/JSONException", ProfileManager.VERSION);
            }
            sendEventToFe("notification", jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("eventName", "challengeWebViewVisible");
                C1332610kfo c1332610kfo2 = this.g;
                if (c1332610kfo2 != null) {
                    strLLLLIL2 = c1332610kfo2.LLLLIL();
                }
                jSONObject2.put("reactId", strLLLLIL2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cha2.ui.com68", "senvisrnhe", "org/json/JSONException", ProfileManager.VERSION);
            }
            sendEventToFe("notification", jSONObject2);
        }
    }

    @Override // X.InterfaceC1330760kcp
    public final void r6(String str) {
        this.e = str;
    }

    public final Boolean uV(Rect rect) {
        View rifleView;
        C1332610kfo c1332610kfo = this.g;
        if (c1332610kfo == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(rect, "rect");
        IRifleContainerViewHandler iRifleContainerViewHandler = c1332610kfo.e;
        if (iRifleContainerViewHandler == null || (rifleView = iRifleContainerViewHandler.getRifleView()) == null) {
            return null;
        }
        return Boolean.valueOf(rifleView.getGlobalVisibleRect(rect));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadcast(C895903Vi broadCastEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        String string = JSONObjectProtectorUtils.getString(broadCastEvent.LIZIZ, "eventName");
        if (string != null) {
            String strLLLLIL = null;
            if (Intrinsics.areEqual(string, "brand_room_loaded")) {
                C1332610kfo c1332610kfo = this.g;
                if (c1332610kfo != null) {
                    strLLLLIL = c1332610kfo.LLLLIL();
                }
                if (Intrinsics.areEqual(strLLLLIL, JSONObjectProtectorUtils.getString(broadCastEvent.LIZIZ, "reactId")) && Intrinsics.areEqual(uV(this.c), Boolean.TRUE)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("height", UnitUtils.px2dp(this.c.height()));
                    sendEventToFe("brand_room_show", jSONObject);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void top(C895903Vi event) {
        boolean zAreEqual;
        String asString;
        JsonElement jsonElement;
        String strLLLLIL;
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZIZ)).getAsJsonObject();
        JsonElement jsonElement2 = asJsonObject.get("data");
        EnterpriseRecyclerView enterpriseRecyclerView = null;
        if (jsonElement2 != null && !jsonElement2.isJsonNull() && (jsonElement = jsonElement2.getAsJsonObject().get("reactId")) != null && !jsonElement.isJsonNull()) {
            String asString2 = jsonElement.getAsString();
            C1332610kfo c1332610kfo = this.g;
            if (c1332610kfo != null) {
                strLLLLIL = c1332610kfo.LLLLIL();
            } else {
                strLLLLIL = null;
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
                        EnterpriseRecyclerView enterpriseRecyclerView2 = this.j;
                        if (enterpriseRecyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        } else {
                            enterpriseRecyclerView = enterpriseRecyclerView2;
                        }
                        enterpriseRecyclerView.getEnterTabManager().LIZ = true;
                        return;
                    }
                    if (!Intrinsics.areEqual(asString, "mp_tab_top_left")) {
                        return;
                    }
                    EnterpriseRecyclerView enterpriseRecyclerView3 = this.j;
                    if (enterpriseRecyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    } else {
                        enterpriseRecyclerView = enterpriseRecyclerView3;
                    }
                    enterpriseRecyclerView.getEnterTabManager().LIZ = false;
                }
            }
        }
    }

    public final void sendEventToFe(String event, JSONObject value) {
        C1332610kfo c1332610kfo = this.g;
        if (c1332610kfo != null) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(value, "value");
            IRifleContainerViewHandler iRifleContainerViewHandler = c1332610kfo.e;
            if (iRifleContainerViewHandler != null) {
                iRifleContainerViewHandler.onEvent(event, value);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        EnterpriseRecyclerView enterpriseRecyclerView = (EnterpriseRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = enterpriseRecyclerView;
        EnterpriseRecyclerView enterpriseRecyclerView2 = null;
        if (enterpriseRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            enterpriseRecyclerView = null;
        }
        enterpriseRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()) { // from class: com.ss.android.ugc.aweme.challenge.ui.CommerceChallengeFragment.onViewCreated.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        this.g = new C1332610kfo(this);
        EnterpriseRecyclerView enterpriseRecyclerView3 = this.j;
        if (enterpriseRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            enterpriseRecyclerView2 = enterpriseRecyclerView3;
        }
        enterpriseRecyclerView2.setAdapter(this.g);
        if (!this.d) {
            refresh();
        }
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
