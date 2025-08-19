package com.ss.android.ugc.aweme.commercialize.depend;

import X.C1568980qp3;
import X.C1606010rmm;
import X.InterfaceC1449520niN;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.depend.ILiveAdDepend;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LiveAdDependImpl implements ILiveAdDepend {
    public static volatile LiveAdDependImpl LIZ;

    public static LiveAdDependImpl LJ() {
        if (LIZ == null) {
            synchronized (LiveAdDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveAdDependImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live_ad.depend.ILiveAdDepend
    public final void LIZJ() {
    }

    public static ILiveAdDepend LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveAdDepend.class, false);
        if (serviceFromMap != null) {
            return (ILiveAdDepend) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.live_ad.depend.ILiveAdDepend
    public final Map<String, BaseStatefulMethod<?, ?>> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("subscribe_app_ad", new C1568980qp3());
        linkedHashMap.put("download_app_ad", new C1568980qp3());
        linkedHashMap.put("unsubscribe_app_ad", new C1568980qp3());
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.live_ad.depend.ILiveAdDepend
    public final List<IBridgeMethod> getInjectBridgeForRifle(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return AdCardServiceImpl.LIZ().getInjectBridgeForRifle(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.live_ad.depend.ILiveAdDepend
    public final List<IBridgeMethod> getNeedInjectJsBridge(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return AdCardServiceImpl.LIZ().getNeedInjectJsBridge(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.live_ad.depend.ILiveAdDepend
    public final <T> T fromJson(String json, Class<T> classOfT) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        try {
            return (T) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), json, (Class) classOfT);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.dep.liv506", "fj", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            e.getMessage();
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.live_ad.depend.ILiveAdDepend
    public final void LIZ(JSONObject params, JSONObject jSONObject) throws JSONException {
        String strOptString;
        boolean zOptBoolean;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        long id;
        Intrinsics.checkNotNullParameter(params, "params");
        if (jSONObject != null) {
            jSONObject.put("web_status", 0);
        }
        String strOptString2 = params.optString("lynx_url");
        String strOptString3 = params.optString("web_url");
        String strOptString4 = params.optString("web_title");
        String str = LiveAdSupportService.LJIJ().LJII().get("8");
        boolean zOptBoolean2 = params.optBoolean("is_portrait", true);
        String strOptString5 = params.optString("enter_from_merge");
        String strOptString6 = params.optString("enter_method");
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject2 = new JSONObject(str);
            zOptBoolean2 = jSONObject2.optBoolean("is_portrait", true);
            zOptBoolean = jSONObject2.optBoolean("card_shown");
            strOptString5 = jSONObject2.optString("enter_from_merge");
            strOptString6 = jSONObject2.optString("enter_method");
            strOptString = jSONObject2.optString("card_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        } else {
            strOptString = "";
            zOptBoolean = false;
        }
        Activity activityLIZIZ = ForegroundActivityMonitor.LIZIZ();
        if (activityLIZIZ == null) {
            return;
        }
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() <= 0) {
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() <= 0) {
                return;
            }
        }
        String ownerUserIdString = null;
        if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
            if (iHostLiveAdLJIILIIL != null) {
                Bundle bundle = new Bundle();
                Room roomLJII = LiveAdOuterService.LJIIL().LJII();
                if (roomLJII != null) {
                    id = roomLJII.getId();
                } else {
                    id = 0;
                }
                bundle.putLong("room_id", id);
                UserIdCompat.Companion companion = UserIdCompat.Companion;
                Room roomLJII2 = LiveAdOuterService.LJIIL().LJII();
                if (roomLJII2 != null) {
                    ownerUserIdString = roomLJII2.getOwnerUserIdString();
                }
                bundle.putLong("anchor_id", companion.toAwemeUserId(ownerUserIdString));
                bundle.putString("lynx_url", strOptString2);
                bundle.putString("url", strOptString3);
                bundle.putString(MiPushMessage.KEY_TITLE, strOptString4);
                bundle.putBoolean("is_portrait", zOptBoolean2);
                bundle.putBoolean("card_shown", zOptBoolean);
                bundle.putString("enter_from_merge", strOptString5);
                bundle.putString("enter_method", strOptString6);
                bundle.putString("card_id", strOptString);
                InterfaceC1449520niN liveAdLandingPageDialogFragment = iHostLiveAdLJIILIIL.getLiveAdLandingPageDialogFragment(activityLIZIZ, bundle, supportFragmentManager);
                if (liveAdLandingPageDialogFragment != null) {
                    liveAdLandingPageDialogFragment.show();
                }
            }
            if (jSONObject != null) {
                jSONObject.put("web_status", 1);
            }
        }
    }
}
