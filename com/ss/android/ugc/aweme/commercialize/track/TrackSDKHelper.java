package com.ss.android.ugc.aweme.commercialize.track;

import X.AbstractC2335701GOf;
import X.AbstractC2335801GOp;
import X.AbstractC2335891GOy;
import X.C1295400jhn;
import X.C1GOO;
import X.C20317814Vh;
import X.C20317914Vi;
import X.C21719919sg;
import X.C21720219sj;
import X.C21720319sk;
import X.C2335661GOb;
import X.C2335671GOc;
import X.C2335791GOo;
import X.ExecutorC2015207oB;
import X.InterfaceC21297318Ga;
import android.content.Context;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.android.ad.adtracker.AdTrackerSDK;
import com.bytedance.android.ad.adtracker.daemon.C2SRule;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SettingsEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.bpea.entry.api.device.info.WifiManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.track.RawURLGetter;
import com.ss.android.ugc.aweme.commercialize.track.TrackSDKHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class TrackSDKHelper {
    public static String LIZ;
    public static final TokenCert LIZIZ;
    public static final TokenCert LIZJ;

    static {
        TokenCert.Companion companion = TokenCert.Companion;
        LIZIZ = companion.with("bpea-track_sdk_get_device_info");
        LIZJ = companion.with("bpea-track_sdk_get_wifi_info");
    }

    public static AdTrackerSDK LIZ() {
        AdTrackerSDK adTrackerSDK = AdTrackerSDK.getInstance();
        if (!adTrackerSDK.LIZJ()) {
            synchronized (TrackSDKHelper.class) {
                if (!adTrackerSDK.LIZJ()) {
                    LIZJ(AppContextManager.INSTANCE.getApplicationContext());
                }
            }
        }
        Intrinsics.checkNotNull(adTrackerSDK);
        return adTrackerSDK;
    }

    public static C20317814Vh LIZIZ() {
        JSONObject jSONObject;
        LIZ = C1295400jhn.LIZIZ.LIZJ();
        try {
            jSONObject = new JSONObject(LIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.tr.tra13", "gtraset", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = null;
        }
        C20317914Vi c20317914Vi = new C20317914Vi();
        c20317914Vi.LIZ = false;
        c20317914Vi.LIZIZ = jSONObject;
        if (jSONObject == null) {
            c20317914Vi.LIZIZ = new JSONObject();
        }
        return new C20317814Vh(c20317914Vi);
    }

    public static void LIZJ(final Context context) {
        C2335791GOo c2335791GOo = new C2335791GOo(context);
        c2335791GOo.LIZIZ = LIZIZ();
        c2335791GOo.LIZJ = new InterfaceC21297318Ga() { // from class: X.18GZ
            @Override // X.InterfaceC21297318Ga
            public final void onEventV3(String str, JSONObject jSONObject) {
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    Intrinsics.checkNotNull(str);
                    iAppLogDepend.onEventV3Json(str, jSONObject);
                }
            }
        };
        c2335791GOo.LJ = new AbstractC2335701GOf() { // from class: X.1GOg
            @Override // X.AbstractC2335701GOf
            public final String LIZ() {
                return RawURLGetter.LIZ();
            }
        };
        C2335671GOc c2335671GOc = new C2335671GOc();
        c2335671GOc.LIZ = true;
        c2335671GOc.LIZIZ = new AbstractC2335891GOy() { // from class: com.ss.android.ugc.aweme.commercialize.track.TrackSDKHelper$initTracker$3
            @Override // X.AbstractC2335891GOy
            public final String LJFF() {
                return Build.MODEL;
            }

            @Override // X.AbstractC2335891GOy
            public final String LIZ() {
                try {
                    SettingsEntry.Companion companion = SettingsEntry.Companion;
                    Context context2 = context;
                    String str = TrackSDKHelper.LIZ;
                    return companion.getAndroidId(context2, TrackSDKHelper.LIZIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.tr.TrackSDKHelper$initTracker$3", "ganid", "java/lang/Throwable", ProfileManager.VERSION);
                    return "";
                }
            }

            @Override // X.AbstractC2335891GOy
            public final String LIZIZ() {
                List<String> publicIPv6List = TTNetInit.getPublicIPv6List();
                if (publicIPv6List != null && (!publicIPv6List.isEmpty())) {
                    return CollectionsKt___CollectionsKt.joinToString$default(publicIPv6List, null, null, null, 0, null, AFLambdaS363S0000000_10.get$arr$(32), 31, null);
                }
                return "";
            }

            @Override // X.AbstractC2335891GOy
            public final String LIZJ() {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Object systemService = context.getSystemService("phone");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                        TelephonyManagerEntry.Companion companion = TelephonyManagerEntry.Companion;
                        String str = TrackSDKHelper.LIZ;
                        return companion.getImei((TelephonyManager) systemService, TrackSDKHelper.LIZIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.tr.TrackSDKHelper$initTracker$3", "gime", "java/lang/Throwable", ProfileManager.VERSION);
                        return "";
                    }
                }
                return "";
            }

            @Override // X.AbstractC2335891GOy
            public final String LIZLLL() {
                List<String> publicIPv4List = TTNetInit.getPublicIPv4List();
                if (publicIPv4List != null && (!publicIPv4List.isEmpty())) {
                    return CollectionsKt___CollectionsKt.joinToString$default(publicIPv4List, null, null, null, 0, null, AFLambdaS363S0000000_10.get$arr$(33), 31, null);
                }
                return "";
            }

            @Override // X.AbstractC2335891GOy
            public final String LJ() {
                try {
                    Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("wifi");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                    WifiManagerEntry.Companion companion = WifiManagerEntry.Companion;
                    String str = TrackSDKHelper.LIZ;
                    WifiInfo connectionInfo = companion.getConnectionInfo((WifiManager) systemService, TrackSDKHelper.LIZJ);
                    if (connectionInfo != null) {
                        return WifiInfoEntry.Companion.getMacAddress(connectionInfo, TrackSDKHelper.LIZIZ);
                    }
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.tr.TrackSDKHelper$initTracker$3", "getMac", "java/lang/Throwable", ProfileManager.VERSION);
                    return "";
                }
            }

            @Override // X.AbstractC2335891GOy
            public final String LJI() {
                if (Build.VERSION.SDK_INT >= 29) {
                    try {
                        return Oaid.instance(AppContextManager.INSTANCE.getApplicationContext()).getOaidId();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.tr.TrackSDKHelper$initTracker$3", "getOAID", "java/lang/Throwable", ProfileManager.VERSION);
                        return "";
                    }
                }
                return "";
            }
        };
        C1GOO[] c1gooArr = {new C1GOO() { // from class: X.1GOa
            @Override // X.C1GOO
            public final C1GNM LIZ(C1GOQ chain) throws JSONException {
                long j;
                C2STrackEvent c2STrackEvent;
                String str;
                C2STrackEvent c2STrackEvent2;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C1GNM c1gnmLIZ = chain.LIZ(chain.getRequest());
                String str2 = null;
                if (c1gnmLIZ == null) {
                    return null;
                }
                String str3 = TrackSDKHelper.LIZ;
                C1GOU c1gou = c1gnmLIZ.LJ;
                if (c1gou != null) {
                    str2 = c1gou.LIZIZ;
                }
                if (!TextUtils.isEmpty(str2)) {
                    Uri uri = Uri.parse(c1gnmLIZ.LJ.LIZIZ);
                    JSONObject jSONObject = new JSONObject();
                    int i = 1;
                    try {
                        jSONObject.put("track_url", uri.toString());
                        jSONObject.put("scheme", uri.getScheme());
                        jSONObject.put("host", uri.getHost());
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                        jSONObject.put("ref", "track_sdk");
                        C1GOU c1gou2 = c1gnmLIZ.LJ;
                        if (c1gou2 != null && (c2STrackEvent2 = c1gou2.LJ) != null) {
                            j = c2STrackEvent2.LIZJ;
                        } else {
                            j = 0;
                        }
                        jSONObject.put("creative_id", j);
                        C1GOU c1gou3 = c1gnmLIZ.LJ;
                        if (c1gou3 != null && (c2STrackEvent = c1gou3.LJ) != null && (str = c2STrackEvent.LJI) != null) {
                            jSONObject.put("log_extra", str);
                        }
                        Aweme awemeLJIIJJI = AwemeService.LJIJI().LJIIJJI(String.valueOf(j));
                        if (awemeLJIIJJI != null && awemeLJIIJJI.isLive()) {
                            jSONObject.put(Scene.SCENE_SERVICE, "feed_live");
                        }
                        jSONObject.put("use_ttnet", "0");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.tr.tra13", "senawmo", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    Throwable th = c1gnmLIZ.LJFF;
                    if (th != null) {
                        try {
                            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, th.getMessage());
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.tr.tra13", "senawmo", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    try {
                        jSONObject.put("status_code", c1gnmLIZ.LIZ);
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.tr.tra13", "senawmo", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
                    if (iMonitorDepend != null) {
                        int i2 = c1gnmLIZ.LIZ;
                        if (i2 < 200 || i2 >= 300) {
                            i = 0;
                        }
                        iMonitorDepend.monitorStatusRate("aweme_third_party_track_url_succeed_rate", i, jSONObject);
                        return c1gnmLIZ;
                    }
                }
                return c1gnmLIZ;
            }
        }};
        if (c2335671GOc.LIZJ == null) {
            c2335671GOc.LIZJ = new ArrayList();
        }
        C1GOO c1goo = c1gooArr[0];
        if (c1goo != null) {
            ((ArrayList) c2335671GOc.LIZJ).add(c1goo);
        }
        C2335661GOb c2335661GOb = new C2335661GOb(c2335671GOc);
        if (c2335791GOo.LIZLLL == null) {
            c2335791GOo.LIZLLL = new HashMap();
        }
        ((HashMap) c2335791GOo.LIZLLL).put("c2s", c2335661GOb);
        if (!AdTrackerSDK.getInstance().LIZJ()) {
            AdTrackerSDK.getInstance().LIZ(context, c2335791GOo.LIZIZ);
            AdTrackerSDK.getInstance().LJI(c2335791GOo.LIZJ);
            AdTrackerSDK.getInstance().LJII(null);
            AdTrackerSDK.getInstance().LJFF(c2335791GOo.LJ);
            ExecutorC2015207oB executorC2015207oB = C21720219sj.LIZ;
            synchronized (C21720219sj.class) {
                C21720219sj.LIZIZ = null;
            }
            AdTrackerSDK.getInstance().getClass();
            AdTrackerSDK.getInstance().LJIIIIZZ();
            Iterator it = ((HashMap) c2335791GOo.LIZLLL).entrySet().iterator();
            while (it.hasNext()) {
                AdTrackerSDK.getInstance().LJ((AbstractC2335801GOp) ((Map.Entry) it.next()).getValue());
            }
            C21719919sg.LIZLLL.LIZIZ(c2335791GOo.LIZ.getApplicationContext());
            if (c2335791GOo.LIZIZ.LIZIZ) {
                C21720319sk.LIZ.add(new C2SRule());
            }
            AdTrackerSDK.getInstance().LIZLLL();
        }
        C1295400jhn.LIZIZ.LIZLLL(new ALambdaS882S0100000_51(AdTrackerSDK.getInstance(), 222));
    }
}
