package com.ss.android.ugc.aweme.freeflowcard.freeflowmember;

import O.O;
import X.C029F;
import X.C029G;
import X.C0I63;
import X.C0I65;
import X.C0I67;
import X.C19WC;
import X.C1G1M;
import X.C1G1R;
import X.C1G1S;
import X.C1G1T;
import X.C1G1U;
import X.C1G1V;
import X.C1G1X;
import X.C1G1Y;
import X.C1G24;
import X.C1G27;
import X.C1G28;
import X.C1G9O;
import X.C2329781G1l;
import X.C453640Hjr;
import X.C453690Hjw;
import X.C8259034k;
import X.C8260034l;
import X.InterfaceC2329681G1b;
import X.InterfaceC444860HPt;
import X.InterfaceC445720HTb;
import android.content.Context;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.Pair;
import androidx.lifecycle.ViewModel;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.NetworkInterfaceEntry;
import com.bytedance.bpea.entry.api.device.info.SubscriptionManagerEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.INetworkApi;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IFreeFlowMemberService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.component.MAFreeFlowComponent;
import com.ss.android.ugc.aweme.component.MFFreeFlowComponent;
import com.ss.android.ugc.aweme.detail.FreeFlowToast.FreeFlowToastShowTask;
import com.ss.android.ugc.aweme.experiment.EnableMobileFlowBootFinishExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.experiment.FreeMobilWiFiOptABExperiment;
import com.ss.android.ugc.aweme.freeflowcard.experiment.FreeMobileEnableAgainRequestFreeService;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager;
import com.ss.android.ugc.aweme.freeflowcard.strategy.MobileStrategyV2;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class FreeFlowMemberServiceImpl implements IFreeFlowMemberService {
    public static volatile FreeFlowMemberServiceImpl LIZ;

    public static FreeFlowMemberServiceImpl LJIJJ() {
        if (LIZ == null) {
            synchronized (FreeFlowMemberServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FreeFlowMemberServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final JSONObject LIZ() {
        FreeMemberManager freeMemberManager = FreeMemberManager.a;
        return FreeMemberManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final boolean LIZLLL() {
        return C1G1M.LIZ().LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final void LJFF() {
        C1G1M.LIZ().LIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final void LJII() {
        FreeMemberManager.a.LIZ("click_free_flow");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034l] */
    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final C8260034l LJIIIIZZ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034l
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MFFreeFlowComponentGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MFFreeFlowComponent());
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034k] */
    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final C8259034k LJIIZILJ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034k
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MAFreeFlowComponentGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MAFreeFlowComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final String LJIIL() {
        C19WC c19wcLIZ = C19WC.LIZ();
        if (c19wcLIZ.LIZJ) {
            return c19wcLIZ.LIZ;
        }
        return "https://aweme.snssdk.com/falcon/douyin_falcon/douyinCard/enter/?media_source=2&ct=0&cmpid=jt-dycard-2&shopid=lmk.cps.jtdycard2";
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final boolean LJIILJJIL() {
        boolean z;
        synchronized (FreeMemberManager.a) {
            z = FreeMemberManager.b;
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final void LJIJ() {
        C19WC.LIZ().getClass();
        C19WC.LIZIZ();
    }

    public static IFreeFlowMemberService LJIJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFreeFlowMemberService.class, false);
        if (serviceFromMap != null) {
            return (IFreeFlowMemberService) serviceFromMap;
        }
        return LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final boolean LJI() {
        FreeMemberManager freeMemberManager = FreeMemberManager.a;
        if (freeMemberManager.LIZLLL().contains("is_flow_card") && freeMemberManager.LIZLLL().contains("experiment_data") && freeMemberManager.LIZLLL().contains("order_flow_button_tips") && freeMemberManager.LIZLLL().contains("order_page_url_from_server")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final int LJIILLIIL() {
        boolean z;
        FreeMemberManager freeMemberManager = FreeMemberManager.a;
        if (NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext())) {
            return 0;
        }
        synchronized (freeMemberManager) {
            z = FreeMemberManager.h;
        }
        if (z && !LJIILJJIL()) {
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final String LJIIJ() {
        C19WC.LIZ().getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C453690Hjw.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()));
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        C1G9O c1g9oLIZ = C1G9O.LIZ();
        if (c1g9oLIZ.LIZIZ == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("douyin_card_scheme", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fdouyin_card%3Fhide_nav_bar%3D1%26media_source%3Ddouyin&hide_nav_bar=1&media_source=douyin&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_douyin_card%26hide_nav_bar%3D1%26media_source%3Ddouyin");
            c1g9oLIZ.LIZIZ = sharePrefCacheItem;
            c1g9oLIZ.LIZ.add(sharePrefCacheItem);
        }
        C029F c029fLIZ = C029G.LIZ(c1g9oLIZ.LIZIZ.getCache());
        c029fLIZ.LIZ("oid", strRelease);
        return c029fLIZ.LIZIZ().toString();
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final void LJIILL() throws JSONException {
        boolean booleanValue;
        C453640Hjr c453640Hjr;
        boolean z;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return;
        }
        FreeMemberManager freeMemberManager = FreeMemberManager.a;
        if (FreeMemberManager.j == null) {
            if (FreeMemberManager.l == null) {
                FreeMemberManager.l = (INetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://i.snssdk.com/activity/carrier_flow/query_flow").create(INetworkApi.class);
            }
            boolean z2 = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("add_compliance_for_free_mobile", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fre1.ex.fre26", "gacom17", "java/lang/Throwable", ProfileManager.VERSION);
                booleanValue = true;
            }
            if (booleanValue) {
                c453640Hjr = new InterfaceC444860HPt() { // from class: X.0Hjr
                    public static final TokenCert LIZIZ = TokenCert.Companion.with("bpea-flow_mobile_deviceinfo");

                    @Override // X.InterfaceC444860HPt
                    public final Enumeration<NetworkInterface> getNetworkInterfaces() {
                        Enumeration<NetworkInterface> networkInterfaces = NetworkInterfaceEntry.Companion.getNetworkInterfaces(LIZIZ);
                        if (networkInterfaces == null) {
                            return null;
                        }
                        return networkInterfaces;
                    }

                    @Override // X.InterfaceC444860HPt
                    public final String LIZ(SubscriptionInfo subscriptionInfo) {
                        return C455710HnC.LIZ(subscriptionInfo, LIZIZ);
                    }

                    @Override // X.InterfaceC444860HPt
                    public final String LIZJ(TelephonyManager telephonyManager) {
                        String simOperator = TelephonyManagerEntry.Companion.getSimOperator(telephonyManager, LIZIZ);
                        if (simOperator == null) {
                            return "";
                        }
                        return simOperator;
                    }

                    @Override // X.InterfaceC444860HPt
                    public final String LIZLLL(TelephonyManager telephonyManager) {
                        String simSerialNumber;
                        TokenCert tokenCert = LIZIZ;
                        if (telephonyManager == null || (simSerialNumber = TelephonyManagerEntry.Companion.getSimSerialNumber(telephonyManager, tokenCert)) == null) {
                            return "";
                        }
                        return simSerialNumber;
                    }

                    @Override // X.InterfaceC444860HPt
                    public final List<SubscriptionInfo> LIZIZ(SubscriptionManager subscriptionManager) {
                        List<SubscriptionInfo> activeSubscriptionInfoList = SubscriptionManagerEntry.Companion.getActiveSubscriptionInfoList(subscriptionManager, LIZIZ);
                        if (activeSubscriptionInfoList == null) {
                            return null;
                        }
                        return TypeIntrinsics.asMutableList(activeSubscriptionInfoList);
                    }

                    @Override // X.InterfaceC444860HPt
                    public final int getNetworkType(TelephonyManager telephonyManager) {
                        if (telephonyManager == null) {
                            return -1;
                        }
                        Integer networkType = TelephonyManagerEntry.Companion.getNetworkType(telephonyManager, LIZIZ);
                        if (networkType == null) {
                            return -1;
                        }
                        return networkType.intValue();
                    }
                };
            } else {
                c453640Hjr = null;
            }
            C1G1T c1g1t = new C1G1T();
            c1g1t.LJIIJJI = new C1G24() { // from class: X.1G1W
                @Override // X.C1G24
                public final Pair getRequestTagHeader() {
                    Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager$initFreeMobileData$sdkConfig$1$getRequestTagHeader$1
                        public final /* synthetic */ boolean LIZ = true;

                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return !this.LIZ ? 1 : 0;
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(pairBuildBDNetworkTag, "buildBDNetworkTag(...)");
                    return pairBuildBDNetworkTag;
                }
            };
            c1g1t.LIZ = new C0I63() { // from class: X.0I74
                @Override // X.C0I63
                public final String LIZIZ(String url, List<? extends Pair<String, String>> list) {
                    String strBody;
                    Call<String> callDoGet;
                    SsResponse<String> ssResponseExecute;
                    Intrinsics.checkNotNullParameter(url, "url");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("executeGet() called with: url = ");
                    sb.append(url);
                    sb.append(", headers = ");
                    sb.append(list);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            arrayList.add(new Header((String) pair.first, (String) pair.second));
                        }
                    }
                    INetworkApi iNetworkApi = FreeMemberManager.l;
                    if (iNetworkApi == null || (callDoGet = iNetworkApi.doGet(true, 102400, url, null, arrayList, null)) == null || (ssResponseExecute = callDoGet.execute()) == null || (strBody = ssResponseExecute.body()) == null) {
                        strBody = "";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("executeGet() called returned responseStr = ");
                    sb2.append(strBody);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb2));
                    return strBody;
                }

                @Override // X.C0I63
                public final String LIZ(String url, List list, Map params) {
                    String strBody;
                    Call<String> callDoPost;
                    SsResponse<String> ssResponseExecute;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(params, "params");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("executePost() called with: url = ");
                    sb.append(url);
                    sb.append(", params = ");
                    sb.append(params);
                    sb.append(", headers = ");
                    sb.append(list);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            arrayList.add(new Header((String) pair.first, (String) pair.second));
                        }
                    }
                    INetworkApi iNetworkApi = FreeMemberManager.l;
                    if (iNetworkApi == null || (callDoPost = iNetworkApi.doPost(102400, url, null, params, arrayList, null)) == null || (ssResponseExecute = callDoPost.execute()) == null || (strBody = ssResponseExecute.body()) == null) {
                        strBody = "";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("executePost() called returned responseStr = ");
                    sb2.append(strBody);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb2));
                    return strBody;
                }
            };
            C1G1Y c1g1y = new C1G1Y();
            c1g1y.LIZ = "C10000001072";
            c1g1y.LIZIZ = "8023847002";
            c1g1t.LIZIZ = new C1G1X(c1g1y);
            c1g1t.LIZJ = new InterfaceC2329681G1b() { // from class: X.18Fl
                @Override // X.InterfaceC2329681G1b
                public final void LIZ() {
                }

                @Override // X.InterfaceC2329681G1b
                public final void getAppId() {
                }

                @Override // X.InterfaceC2329681G1b
                public final void getCity() {
                }

                @Override // X.InterfaceC2329681G1b
                public final String getDeviceId() {
                    String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                    if (strTryGetDeviceId == null) {
                        return "";
                    }
                    return strTryGetDeviceId;
                }

                @Override // X.InterfaceC2329681G1b
                public final boolean isLogin() {
                    return AccountProxyService.userService().isLogin();
                }
            };
            c1g1t.LIZLLL = AppContextManager.INSTANCE.getApplicationContext().getApplicationContext();
            C1G1U c1g1u = new C1G1U();
            c1g1u.LIZJ = freeMemberManager.LIZLLL().getBoolean("is_enable", true);
            c1g1u.LIZLLL = freeMemberManager.LIZLLL().getBoolean("is_show_order_tips", true);
            c1g1u.LJIIJJI = freeMemberManager.LIZLLL().getBoolean("is_enable_upload_flow", false);
            int freeFlowCardStatusExpiredTIme = PlayerSettingCenter.getFreeFlowCardStatusExpiredTIme();
            if (freeFlowCardStatusExpiredTIme < 0) {
                freeFlowCardStatusExpiredTIme = 0;
            }
            c1g1u.LJIIJ = freeFlowCardStatusExpiredTIme;
            c1g1u.LJ = freeMemberManager.LIZLLL().getInt("server_request_interval", 900);
            c1g1u.LJFF = freeMemberManager.LIZLLL().getInt("remain_flow_thold", 307200);
            c1g1u.LJI = freeMemberManager.LIZLLL().getInt("local_query_interval", 180);
            c1g1u.LJII = freeMemberManager.LIZLLL().getInt("server_update_interval", 120);
            c1g1u.LJIILJJIL = freeMemberManager.LIZLLL().getBoolean("enable_get_host_address_opt", false);
            if (!freeMemberManager.LIZLLL().getBoolean("enable_mobile_wifi_optimize", false) && !((Boolean) FreeMobilWiFiOptABExperiment.LIZ.getValue()).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            c1g1u.LJIILL = z;
            if (!freeMemberManager.LIZLLL().getBoolean("enable_again_request_freemobile_service", false) && !((Boolean) FreeMobileEnableAgainRequestFreeService.LIZ.getValue()).booleanValue()) {
                z2 = false;
            }
            c1g1u.LJIILLIIL = z2;
            c1g1t.LJ = new C1G1V(c1g1u);
            c1g1t.LJFF = false;
            c1g1t.LJIIIIZZ = false;
            c1g1t.LJI = new C1G28() { // from class: X.0lBr
                @Override // X.C1G28
                public final void LIZ(Object obj) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EventBusWrapper.post called with: object = ");
                    sb.append(obj);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
                    EventBusWrapper.post(obj);
                }
            };
            c1g1t.LJII = new InterfaceC445720HTb() { // from class: X.19Ow
                @Override // X.InterfaceC445720HTb
                public void onEvent(String event, Bundle param) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(param, "param");
                    TrackerAttributionWrapper.LIZ(event, param, "com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager", "com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager$initFreeMobileData$sdkConfig$4", "onEvent", "(Ljava/lang/String;Landroid/os/Bundle;)V");
                    CrashlyticsWrapper.log(4, "FreeMemberManager", "mobile sdk event report, event = [" + event + ']');
                }

                @Override // X.InterfaceC445720HTb
                public void onEvent(String event, JSONObject param) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(param, "param");
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(event, param, "com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager", "com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager$initFreeMobileData$sdkConfig$4", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                    CrashlyticsWrapper.log(4, "FreeMemberManager", "mobile sdk event report, event = [" + event + ']');
                }
            };
            c1g1t.LJIIJ = new C0I65() { // from class: X.0I7x
                @Override // X.C0I65
                public final String LIZIZ(String str) {
                    String strBody;
                    SsResponse<String> ssResponseExecute = FreeMemberManager.k.doGet(str).execute();
                    if (ssResponseExecute.isSuccessful()) {
                        strBody = ssResponseExecute.body();
                    } else {
                        strBody = "";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FreeMobile executeGetWithoutAppCommonParams get url ");
                    sb.append(str);
                    sb.append(" response ");
                    sb.append(strBody);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(strBody);
                    return strBody;
                }

                @Override // X.C0I65
                public final String LIZ(String str, Map<String, String> map) {
                    String strBody;
                    Integer numValueOf;
                    SsResponse<String> ssResponseExecute = FreeMemberManager.k.doPost(str, map).execute();
                    if (ssResponseExecute.isSuccessful()) {
                        strBody = ssResponseExecute.body();
                    } else {
                        strBody = "";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FreeMobile executePostWithoutAppCommonParams post url ");
                    sb.append(str);
                    sb.append(" with ");
                    if (map != null) {
                        numValueOf = Integer.valueOf(map.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" params and response is ");
                    sb.append(strBody);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(strBody);
                    return strBody;
                }
            };
            c1g1t.LJIIIZ = 1024;
            c1g1t.LJIIL = c453640Hjr;
            c1g1t.LJIILIIL = new C0I67() { // from class: X.0I73
                @Override // X.C0I67
                public final String post(String str, Map map, byte[] bArr) {
                    String strBody;
                    Call<String> callPostBody;
                    SsResponse<String> ssResponseExecute;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("executePost() called with: url = ");
                    sb.append(str);
                    sb.append(", headers = ");
                    sb.append(map);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : ((HashMap) map).entrySet()) {
                        arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
                    }
                    TypedByteArray typedByteArray = new TypedByteArray("application/json", bArr, new String[0]);
                    INetworkApi iNetworkApi = FreeMemberManager.l;
                    if (iNetworkApi == null || (callPostBody = iNetworkApi.postBody(102400, str, null, typedByteArray, arrayList)) == null || (ssResponseExecute = callPostBody.execute()) == null || (strBody = ssResponseExecute.body()) == null) {
                        strBody = "";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("executePost() called returned responseStr = ");
                    sb2.append(strBody);
                    CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb2));
                    return strBody;
                }
            };
            c1g1t.LJIILJJIL = new C1G27() { // from class: X.13Qz
                /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
                @Override // X.C1G27
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(int r4, boolean r5) {
                    /*
                        r3 = this;
                        java.lang.Boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getFreeFlowCardStatusOpt()
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L1d
                        if (r5 == 0) goto L1e
                        r2 = 1
                        if (r4 == r2) goto L12
                        r0 = 2
                        if (r4 != r0) goto L1e
                    L12:
                        com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager r1 = X.C13J7.LIZ()
                        r0 = 1018(0x3fa, float:1.427E-42)
                        r1.LIZJ(r0, r2)
                        com.ss.android.ugc.playerkit.PlayerKitUtils.LIZJ = r2
                    L1d:
                        return
                    L1e:
                        r2 = 0
                        goto L12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20051813Qz.LIZ(int, boolean):void");
                }
            };
            C1G1R c1g1r = new C1G1R(c1g1t);
            if (((Boolean) EnableMobileFlowBootFinishExperiment.LIZ.getValue()).booleanValue()) {
                C1G1S.LJIIIIZZ(c1g1r, LegoExecutor.INSTANCE.getLegoHandler().getLooper());
            } else {
                C1G1S.LJIIIIZZ(c1g1r, null);
            }
            try {
                C1G1S.LIZ();
                if (C1G1S.LIZIZ == null) {
                    synchronized (C1G1S.class) {
                        if (C1G1S.LIZIZ == null) {
                            C1G1S.LIZIZ = new C2329781G1l(C1G1S.LIZJ);
                        }
                    }
                }
                FreeMemberManager.j = C1G1S.LIZIZ;
                CrashlyticsWrapper.log(4, "FreeMemberManager", "init data");
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.fre13.fre14", "infre3mobd", "java/lang/IllegalStateException", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "FreeMemberManager", O.C("init data error ", e.getMessage()));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final void LIZJ(boolean z) {
        MobileStrategyV2.LIZ.getClass();
        MobileStrategyV2.LIZLLL = z;
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final JsonObject LIZIZ(JsonElement jsonElement) {
        if (jsonElement == null) {
            return null;
        }
        FreeMemberManager freeMemberManager = FreeMemberManager.a;
        return FreeMemberManager.LIZJ(jsonElement);
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final int LJIIIZ(Context context) {
        C1G1M.LIZ().getClass();
        if (NetworkUtils.isNetworkAvailable(context) && NetworkUtils.isMobile(context)) {
            return 1;
        }
        if (NetworkUtils.isNetworkAvailable(context)) {
            return 2;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final void LJIIJJI(final Context context, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showFreeFlowToastForOneTime() called with: context = [");
        sb.append(context);
        sb.append("]");
        CrashlyticsWrapper.log(4, "FreeFlowMemberServiceImpl", StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(new Throwable());
        MainThreadExecutor.INSTANCE.LIZ(5000L, new Runnable() { // from class: X.1G1L
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                boolean z2 = z;
                FreeFlowToastShowTask.a.getClass();
                FreeFlowToastShowTask.LIZ(context2, z2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final void LJIILIIL(JsonElement jsonElement, boolean z) {
        JsonObject asJsonObject;
        FreeMemberManager freeMemberManager = FreeMemberManager.a;
        CrashlyticsWrapper.log(4, "FreeMemberManager", "tryUpdatingConfigs() called");
        if (jsonElement != null) {
            try {
                if (!z) {
                    asJsonObject = FreeMemberManager.LIZJ(jsonElement);
                } else {
                    asJsonObject = jsonElement.getAsJsonObject();
                }
                JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ(asJsonObject);
                freeMemberManager.LJFF(jSONObjectLIZIZ);
                CrashlyticsWrapper.log(4, "FreeMemberManager", "tryUpdatingConfigs() called with mobile settings json = " + jSONObjectLIZIZ);
                if (FreeMemberManager.j != null) {
                    C1G1U c1g1u = new C1G1U();
                    c1g1u.LIZ(jSONObjectLIZIZ);
                    C1G1S.LJIIJ(c1g1u);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fre1.fre13.fre14", "trupd5con21", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.IFreeFlowMemberService
    public final boolean LJ(int i, int i2, boolean z) {
        C1G1M c1g1mLIZ = C1G1M.LIZ();
        c1g1mLIZ.getClass();
        boolean z2 = false;
        if (i2 != 2 ? !(i2 != 0 || i != 1 || !z || c1g1mLIZ.LIZ) : !(i != 1 || !z || c1g1mLIZ.LIZ)) {
            z2 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkChange() called with: newNetworkType = [");
        sb.append(i);
        sb.append("], currNetworkType = [");
        sb.append(i2);
        sb.append("], isFreeFlowCard = [");
        sb.append(z);
        sb.append("], result = [");
        sb.append(z2);
        sb.append("]");
        CrashlyticsWrapper.log(4, "FreeFlowMemberServiceImpl", StringBuilderCache.release(sb));
        return z2;
    }
}
