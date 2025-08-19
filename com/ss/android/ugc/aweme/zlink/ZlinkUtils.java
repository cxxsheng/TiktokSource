package com.ss.android.ugc.aweme.zlink;

import O.O;
import X.C1255700ifl;
import X.C1255720ifn;
import X.C1256700ihN;
import X.InterfaceC1256060igL;
import X.InterfaceC1270360j3P;
import X.InterfaceC21728419u3;
import X.InterfaceC21728819u7;
import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.deeplink.CallBackForAppLink;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.bytedance.ug.sdk.deeplink.ZlinkDependAbility;
import com.bytedance.ug.sdk.deeplink.interfaces.AbstractClipboardObserver;
import com.bytedance.ug.sdk.deeplink.interfaces.IExecutor;
import com.bytedance.ug.sdk.deeplink.interfaces.INetwork;
import com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.experiment.ApplinkCutDeeplinkActivityExp;
import com.ss.android.ugc.aweme.app.experiment.ZlinkEmptyOpt;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.flavorservice.DefaultDeeplinkFlavorService;
import com.ss.android.ugc.aweme.flavorservice.IDeepLinkFlavorService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.zlink.ZlinkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ZlinkUtils {
    public static final ZlinkUtils LIZ;
    public static String LIZIZ;
    public static volatile int LIZJ;
    public static String LIZLLL;

    /* loaded from: classes3.dex */
    public interface IRedirectApi {
        @GET
        Call<String> fetchSchema(@Url String str, @ExtraInfo Object obj);
    }

    static {
        ZlinkUtils zlinkUtils = new ZlinkUtils();
        LIZ = zlinkUtils;
        EventBusWrapper.register(zlinkUtils);
        CrashlyticsWrapper.log(4, "ZlinkUtils", "EventBusWrapper.register");
    }

    public static void LIZIZ() {
        CrashlyticsWrapper.log(3, "ZlinkUtils", "initZlinkSdk");
        ZlinkApi zlinkApi = ZlinkApi.INSTANCE;
        if (!zlinkApi.isInited()) {
            ZlinkDependAbility.Builder builder = new ZlinkDependAbility.Builder();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            builder.withApplication((Application) applicationContext);
            builder.withZlinkDepend(new IZlinkDepend() { // from class: X.0iZO
                public static final /* synthetic */ int LIZ = 0;

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final long delayMillis() {
                    return 500L;
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final void log(int i, String str, String str2, Throwable th) {
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final long getUpdateVersionCode() {
                    return AppContextManager.INSTANCE.getUpdateVersionCode();
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final boolean isConfirmedPrivacy() {
                    return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final String getAppId() {
                    return String.valueOf(AppContextManager.INSTANCE.getAppId());
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final String getDeviceId() {
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    if (serverDeviceId == null) {
                        return "";
                    }
                    return serverDeviceId;
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final List<String> getDeepLinkActivities() {
                    List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("com.ss.android.ugc.aweme.app.AppLinkHandler");
                    List<String> listAllDeeplinkActivityName = DeepLinkServiceImpl.LIZ().allDeeplinkActivityName();
                    Intrinsics.checkNotNullExpressionValue(listAllDeeplinkActivityName, "allDeeplinkActivityName(...)");
                    listMutableListOf.addAll(listAllDeeplinkActivityName);
                    return listMutableListOf;
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final boolean settingsRefactorEnable() {
                    new Object() { // from class: X.0iZP
                    }.getClass();
                    boolean booleanValue = true;
                    try {
                        booleanValue = SettingsManager.getInstance().getBooleanValue("enable_zlink_setting_refactor_switcher", true);
                        return booleanValue;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.zl.zli2", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                        return booleanValue;
                    }
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Unit] */
                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final List<String> getSchemeList() {
                    ArrayList arrayList = new ArrayList();
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    CallResult callResult = callScope.getCallResult();
                    arrayList.add("dypay1128");
                    ?? r1 = Unit.INSTANCE;
                    callResult.value = r1;
                    callScope.setHasMatched(true);
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = r1;
                    }
                    callScope.getCallResult();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("snssdk");
                    sb.append(AppContextManager.INSTANCE.getAppId());
                    arrayList.add(StringBuilderCache.release(sb));
                    return arrayList;
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final boolean dealWithSchema(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dealWithSchema() called with: schema = ");
                    sb.append(str);
                    CrashlyticsWrapper.log(4, "AwemeZlinkDepend", StringBuilderCache.release(sb));
                    if (str != null) {
                        ZlinkUtils.LIZ.getClass();
                        ZlinkUtils.LIZLLL(str);
                        return true;
                    }
                    return true;
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public void onEvent(String str, JSONObject jSONObject) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.zlink.AwemeZlinkDepend", "com.ss.android.ugc.aweme.zlink.AwemeZlinkDepend", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final boolean dealWithClipboard(boolean z, String str, boolean z2) throws JSONException {
                    boolean booleanValue;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dealWithClipboard() called with: schema = ");
                    sb.append(str);
                    CrashlyticsWrapper.log(4, "AwemeZlinkDepend", StringBuilderCache.release(sb));
                    if (str == null || str.length() == 0) {
                        return false;
                    }
                    if (!z2) {
                        UGPermissionsCert.LIZ.getClass();
                        String token = UGPermissionsCert.LIZIZ.getToken();
                        if (token != null) {
                            TimonClipboardSuite.LJIIL.getClass();
                            TimonClipboardSuite.LJIILL(token, true);
                        }
                    }
                    boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
                    try {
                        booleanValue = SettingsManager.getInstance().getBooleanValue("zlink_clip_open", true);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.zli1", "ena", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        booleanValue = true;
                    }
                    if (zIsUserAgreePrivacyPolicy && (z2 || booleanValue)) {
                        ZlinkUtils.LIZ.getClass();
                        ZlinkUtils.LIZLLL(str);
                        return zIsUserAgreePrivacyPolicy;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("dealWithClipboard() didn't jump to deeplinkactivity with: ,agreePrivacyPolicy=");
                    sb2.append(zIsUserAgreePrivacyPolicy);
                    sb2.append(",fromDevicePrint=");
                    sb2.append(z2);
                    sb2.append(",ZlinkClipReadOpenSetting=");
                    sb2.append(booleanValue);
                    sb2.append(",schema = ");
                    sb2.append(str);
                    sb2.append(' ');
                    CrashlyticsWrapper.log(6, "AwemeZlinkDepend", StringBuilderCache.release(sb2));
                    return zIsUserAgreePrivacyPolicy;
                }

                @Override // com.bytedance.ug.sdk.deeplink.IZlinkDepend
                public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                    ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
                }
            });
            builder.withAutoCheck(false);
            builder.withEnableClipboardOutside(true);
            builder.withService(IExecutor.class, new IExecutor() { // from class: X.0H0u
                @Override // com.bytedance.ug.sdk.deeplink.interfaces.IExecutor
                public final void executeWithSingleThread(Runnable runnable) {
                    TTExecutors.getSerialThreadPool().submit(runnable);
                }

                @Override // java.util.concurrent.Executor
                public final void execute(Runnable command) {
                    Intrinsics.checkNotNullParameter(command, "command");
                    ThreadPlus.submitRunnable(command);
                }
            });
            builder.withService(InterfaceC21728419u3.class, new InterfaceC21728419u3() { // from class: X.0iZM
                @Override // X.InterfaceC21728419u3
                public final ClipData LIZ() {
                    UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
                    ClipData clipDataLIZLLL = uGClipboardUtils.LIZLLL(uGClipboardUtils.getClipboardManager(), C1251740iZN.LIZ());
                    if (clipDataLIZLLL == null) {
                        ClipData clipDataNewPlainText = ClipData.newPlainText("", "");
                        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
                        return clipDataNewPlainText;
                    }
                    return clipDataLIZLLL;
                }

                @Override // X.InterfaceC21728419u3
                public final void LIZJ(CharSequence charSequence, CharSequence charSequence2) {
                    UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
                    ClipData clipDataNewPlainText = ClipData.newPlainText(charSequence, charSequence2);
                    Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
                    UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, C1251740iZN.LIZ(), 2);
                }

                @Override // X.InterfaceC21728419u3
                public final void LIZIZ(String str, ClipData clipData) {
                    if (!TextUtils.isEmpty(str) && clipData != null) {
                        try {
                            if (clipData.getItemCount() > 0) {
                                ArrayList arrayList = new ArrayList();
                                int itemCount = clipData.getItemCount();
                                for (int i = 0; i < itemCount; i++) {
                                    ClipData.Item itemAt = clipData.getItemAt(i);
                                    if (itemAt != null && (itemAt.getText() == null || !Intrinsics.areEqual(str, itemAt.getText().toString()))) {
                                        arrayList.add(itemAt);
                                    }
                                }
                                if (arrayList.size() > 0) {
                                    ClipData clipData2 = new ClipData(clipData.getDescription(), (ClipData.Item) arrayList.get(0));
                                    int size = arrayList.size();
                                    for (int i2 = 1; i2 < size; i2++) {
                                        clipData2.addItem((ClipData.Item) arrayList.get(i2));
                                    }
                                    UGClipboardUtils.LIZJ(UGClipboardUtils.INSTANCE, clipData2, C1251740iZN.LIZ(), 2);
                                    return;
                                }
                            }
                            if (clipData.getItemCount() > 0) {
                                UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
                                UGClipboardUtils.LIZ(uGClipboardUtils.getClipboardManager(), C1251740iZN.LIZ());
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.zl.cli28", "clecli1boa", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            });
            builder.withService(INetwork.class, new INetwork() { // from class: X.0Hvf
                @Override // com.bytedance.ug.sdk.deeplink.interfaces.INetwork
                public final String get(String str, Map<String, String> map, boolean z, long j) {
                    NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                    reqContext.addCommonParams = z;
                    String str2 = NetworkClient.getDefault().get(str, map, reqContext);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("INetwork get: url:");
                    sb.append(str);
                    sb.append(" , requestHeaders:");
                    sb.append(map);
                    sb.append(" , response:");
                    sb.append(str2);
                    CrashlyticsWrapper.log(4, "ZlinkUtils", StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(str2);
                    return str2;
                }

                @Override // com.bytedance.ug.sdk.deeplink.interfaces.INetwork
                public final void fetchScheme(final String str, String str2, int i, final C0HN2 c0hn2) {
                    ZlinkUtils zlinkUtils = ZlinkUtils.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str2);
                    ZlinkUtils.LIZLLL = StringBuilderCache.release(sb);
                    Retrofit ssRetrofit = RetrofitUtils.getSsRetrofit(str);
                    if (ssRetrofit != null && str2 != null) {
                        ZlinkUtils.IRedirectApi iRedirectApi = (ZlinkUtils.IRedirectApi) ssRetrofit.create(ZlinkUtils.IRedirectApi.class);
                        RequestContext requestContext = new RequestContext();
                        requestContext.force_handle_response = true;
                        requestContext.followRedirectInternal = false;
                        requestContext.timeout_connect = i;
                        Call<String> callFetchSchema = iRedirectApi.fetchSchema(str2, requestContext);
                        if (callFetchSchema != null) {
                            callFetchSchema.enqueue(new Callback<String>() { // from class: X.19tn
                                @Override // com.bytedance.retrofit2.Callback
                                public final void onFailure(Call<String> call, Throwable t2) {
                                    Intrinsics.checkNotNullParameter(call, "call");
                                    Intrinsics.checkNotNullParameter(t2, "t");
                                    C0HN2 c0hn22 = c0hn2;
                                    if (c0hn22 != null) {
                                        C21724719tS c21724719tS = (C21724719tS) c0hn22;
                                        C21721319su.LJFF(-1, c21724719tS.LIZJ, System.currentTimeMillis() - c21724719tS.LIZ, c21724719tS.LIZIZ, "ttnet");
                                        C21724519tQ.LIZJ(0, c21724719tS.LIZIZ, c21724719tS.LJ);
                                        C21721319su.LJI(0, c21724719tS.LIZIZ, "ttnet");
                                        final String str3 = c21724719tS.LIZLLL;
                                        final String str4 = c21724719tS.LIZIZ;
                                        final int i2 = c21724719tS.LIZJ;
                                        final C21728119u0 c21728119u0 = c21724719tS.LJ;
                                        final CallBackForAppLink callBackForAppLink = c21724719tS.LJFF;
                                        C462750HyY.LIZ(new Runnable() { // from class: X.19tT
                                            public CallbackRunnable _d_p;

                                            /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
                                            /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
                                            /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                            @Override // java.lang.Runnable
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public final void run() {
                                                /*
                                                    r19 = this;
                                                    java.lang.String r9 = "1"
                                                    java.lang.String r8 = "java/lang/Throwable"
                                                    java.lang.String r7 = "ru"
                                                    java.lang.String r6 = "c.b.ug.sd.dee.res42.AppLinkResolver$2"
                                                    java.lang.String r2 = ""
                                                    long r11 = java.lang.System.currentTimeMillis()
                                                    r5 = 0
                                                    r13 = -1
                                                    r4 = r19
                                                    java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L48
                                                    java.lang.String r0 = r4     // Catch: java.lang.Throwable -> L48
                                                    r1.<init>(r0)     // Catch: java.lang.Throwable -> L48
                                                    java.net.URLConnection r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(r1)     // Catch: java.lang.Throwable -> L48
                                                    java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch: java.lang.Throwable -> L48
                                                    java.lang.String r0 = "GET"
                                                    r10.setRequestMethod(r0)     // Catch: java.lang.Throwable -> L48
                                                    java.lang.String r1 = "accept"
                                                */
                                                //  java.lang.String r0 = "*/*"
                                                /*
                                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(r10, r1, r0)     // Catch: java.lang.Throwable -> L48
                                                    java.lang.String r1 = "connection"
                                                    java.lang.String r0 = "Keep-Alive"
                                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(r10, r1, r0)     // Catch: java.lang.Throwable -> L48
                                                    int r0 = r1     // Catch: java.lang.Throwable -> L48
                                                    r10.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> L48
                                                    r10.setInstanceFollowRedirects(r5)     // Catch: java.lang.Throwable -> L48
                                                    java.lang.String r0 = "Location"
                                                    java.lang.String r3 = r10.getHeaderField(r0)     // Catch: java.lang.Throwable -> L48
                                                    int r13 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(r10)     // Catch: java.lang.Throwable -> L4b
                                                    r10.disconnect()     // Catch: java.lang.Throwable -> L4b
                                                    goto L4f
                                                L48:
                                                    r0 = move-exception
                                                    r3 = r2
                                                    goto L4c
                                                L4b:
                                                    r0 = move-exception
                                                L4c:
                                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
                                                L4f:
                                                    long r15 = java.lang.System.currentTimeMillis()
                                                    long r15 = r15 - r11
                                                    java.lang.String r0 = r4
                                                    int r14 = r1
                                                    java.lang.String r18 = "http_url_connection"
                                                    r17 = r0
                                                    X.C21721319su.LJFF(r13, r14, r15, r17, r18)
                                                    boolean r0 = android.text.TextUtils.isEmpty(r3)
                                                    if (r0 != 0) goto L74
                                                    android.net.Uri r1 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L70
                                                    java.lang.String r0 = "scheme"
                                                    java.lang.String r2 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L70
                                                    goto L74
                                                L70:
                                                    r0 = move-exception
                                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
                                                L74:
                                                    java.lang.String r0 = r5
                                                    int r6 = X.C21723519tG.LIZLLL(r13, r2, r3, r0)
                                                    boolean r0 = android.text.TextUtils.isEmpty(r2)
                                                    r1 = 1
                                                    java.lang.String r3 = "http_url_connection"
                                                    if (r0 == 0) goto L9e
                                                    r0 = 200(0xc8, float:2.8E-43)
                                                    if (r13 < r0) goto L8c
                                                    r0 = 400(0x190, float:5.6E-43)
                                                    if (r13 >= r0) goto L8c
                                                    r5 = 1
                                                L8c:
                                                    java.lang.String r1 = r4
                                                    X.19u0 r0 = r3
                                                    X.C21724519tQ.LIZJ(r5, r1, r0)
                                                    java.lang.String r0 = r4
                                                    X.C21721319su.LJI(r6, r0, r3)
                                                    com.bytedance.ug.sdk.deeplink.CallBackForAppLink r0 = r2
                                                    X.C21722019t1.LIZIZ(r0, r2)
                                                    return
                                                L9e:
                                                    java.lang.String r0 = r4
                                                    X.C21721319su.LJI(r6, r0, r3)
                                                    X.19u0 r0 = r3
                                                    X.C21724519tQ.LIZLLL(r1, r2, r0)
                                                    X.19u0 r0 = r3
                                                    X.C21724519tQ.LIZIZ(r5, r2, r0)
                                                    com.bytedance.ug.sdk.deeplink.CallBackForAppLink r0 = r2
                                                    X.C21722019t1.LIZIZ(r0, r2)
                                                    return
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21724819tT.run():void");
                                            }
                                        });
                                    }
                                }

                                @Override // com.bytedance.retrofit2.Callback
                                public final void onResponse(Call<String> call, SsResponse<String> response) {
                                    Intrinsics.checkNotNullParameter(call, "call");
                                    Intrinsics.checkNotNullParameter(response, "response");
                                    try {
                                        String value = "";
                                        Iterator<Header> it = response.headers().iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Header next = it.next();
                                            String name = next.getName();
                                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                            String lowerCase = name.toLowerCase();
                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                            if (lowerCase.equals("location")) {
                                                value = next.getValue();
                                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                break;
                                            }
                                        }
                                        new StringBuilder();
                                        CrashlyticsWrapper.log(4, "ZlinkUtils", O.C("INetwork fetchScheme: baseUrl:", str, " ,  location:", value));
                                        C0HN2 c0hn22 = c0hn2;
                                        if (c0hn22 != null) {
                                            ((C21724719tS) c0hn22).LIZ(response.code(), value);
                                        }
                                    } finally {
                                        try {
                                        } finally {
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    CrashlyticsWrapper.log(6, "ZlinkUtils", "fetchScheme: baseUrl is null or pathAndQuery is null!");
                }

                @Override // com.bytedance.ug.sdk.deeplink.interfaces.INetwork
                public final String post(String str, Map<String, String> map, byte[] bArr, long j, boolean z, String str2, boolean z2) throws Throwable {
                    try {
                        String strPost = NetworkClient.getDefault().post(str, bArr, z, str2, z2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("INetwork fetchScheme: url:");
                        sb.append(str);
                        sb.append(" ,  response:");
                        sb.append(strPost);
                        CrashlyticsWrapper.log(4, "ZlinkUtils", StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(strPost);
                        return strPost;
                    } catch (CommonHttpException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.ZlinkUtils$initZlinkSdk$deepLinkDependAbility$3", "po", "com/bytedance/common/utility/CommonHttpException", ProfileManager.VERSION);
                        return "";
                    }
                }
            });
            builder.withService(InterfaceC21728819u7.class, C1255700ifl.LIZIZ);
            builder.withForbiddenCheckClipBoard(LIZ(null));
            builder.withCallBackForAppLink(new CallBackForAppLink() { // from class: X.0ifh
                @Override // com.bytedance.ug.sdk.deeplink.CallBackForAppLink
                public final List<String> getHostList() {
                    List<String> zlinkHostList = DeepLinkServiceImpl.LIZ().getZlinkHostList();
                    Intrinsics.checkNotNullExpressionValue(zlinkHostList, "getZlinkHostList(...)");
                    return zlinkHostList;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.ug.sdk.deeplink.CallBackForAppLink
                public final void dealWithSchemaIsEmpty() {
                    Uri uri;
                    CrashlyticsWrapper.log(4, "ZlinkUtils", "dealWithSchemaIsEmpty() called");
                    Uri uri2 = null;
                    if (((Boolean) ZlinkEmptyOpt.LIZ.getValue()).booleanValue()) {
                        ZlinkUtils.LIZ.getClass();
                        CrashlyticsWrapper.log(4, "ZlinkUtils", "jumpToMainActivity()");
                        ContextCompat.startActivity(ApplicationHolder.getApplication(), HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(ApplicationHolder.getApplication()), null);
                    }
                    if (ApplinkCutDeeplinkActivityExp.LIZ()) {
                        Activity validTopActivity = ActivityStack.getValidTopActivity();
                        String str = ZlinkUtils.LIZLLL;
                        if (str != null) {
                            try {
                                Uri uri3 = Uri.parse(str);
                                Result.m1866constructorimpl(uri3);
                                uri = uri3;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.zl.ZlinkUtils$initZlinkSdk$deepLinkDependAbility$4", "dealWithSchemaIsEmpty", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                uri = objCreateFailure;
                            }
                            if (!Result.m1872isFailureimpl(uri)) {
                                uri2 = uri;
                            }
                            uri2 = uri2;
                        }
                        if (validTopActivity != null && uri2 != null) {
                            IDeepLinkService iDeepLinkServiceLIZ = DeepLinkServiceImpl.LIZ();
                            Intent intent = new Intent();
                            intent.setData(uri2);
                            iDeepLinkServiceLIZ.deeplink(validTopActivity, intent, DeepLinkEnv$FromScene.Z_LINK);
                        }
                    }
                }

                @Override // com.bytedance.ug.sdk.deeplink.CallBackForAppLink
                public final boolean dealWithSchema(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dealWithSchema() called with: schema = ");
                    sb.append(str);
                    CrashlyticsWrapper.log(4, "ZlinkUtils", StringBuilderCache.release(sb));
                    if (str != null) {
                        ZlinkUtils.LIZ.getClass();
                        ZlinkUtils.LIZLLL(str);
                        return true;
                    }
                    return true;
                }
            });
            ZlinkDependAbility zlinkDependAbilityBuild = builder.build();
            zlinkApi.registerApi(InterfaceC1256060igL.class, new InterfaceC1256060igL() { // from class: X.19tU
                public final C21725319tY LIZ = new InterfaceC21723119tC() { // from class: X.19tY
                    @Override // X.InterfaceC21723119tC
                    public final InterfaceC21728519u4 LJFF() {
                        C21725119tW c21725119tW = C21728319u2.LIZ;
                        if (c21725119tW.LIZIZ != null && !TextUtils.isEmpty("scheme")) {
                            return (InterfaceC21728519u4) ((HashMap) c21725119tW.LIZIZ).get("scheme");
                        }
                        return null;
                    }

                    @Override // X.InterfaceC21723119tC
                    public final void LJIIIIZZ() {
                        PriorityBlockingQueue<AbstractClipboardObserver> priorityBlockingQueue = C21728719u6.LIZ;
                        if (ZlinkApi.INSTANCE.isInited()) {
                            C462750HyY.LIZ(new Runnable() { // from class: X.19tZ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z;
                                    InterfaceC21728519u4 interfaceC21728519u4;
                                    PriorityBlockingQueue<AbstractClipboardObserver> priorityBlockingQueue2 = C21728719u6.LIZ;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    ClipData clipDataLIZIZ = C21725019tV.LIZIZ(C21722719t8.LIZ());
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    Map<String, InterfaceC21728519u4> map = C21728319u2.LIZ.LIZIZ;
                                    if (map != null && ((HashMap) map).size() > 0) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (!z) {
                                        for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                            if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && (interfaceC21728519u4 = (InterfaceC21728519u4) entry.getValue()) != null && interfaceC21728519u4.LIZLLL(System.currentTimeMillis() - jCurrentTimeMillis2, clipDataLIZIZ)) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(interfaceC21728519u4.getClass().getCanonicalName());
                                                sb.append(" processed the clipData");
                                                C462740HyX.LIZLLL(6, "ZlinkClipboardManager", StringBuilderCache.release(sb), null);
                                                return;
                                            }
                                        }
                                    }
                                    PriorityBlockingQueue<AbstractClipboardObserver> priorityBlockingQueue3 = C21728719u6.LIZ;
                                    if (priorityBlockingQueue3.size() <= 0) {
                                        return;
                                    }
                                    Iterator<AbstractClipboardObserver> it = priorityBlockingQueue3.iterator();
                                    while (it.hasNext()) {
                                        AbstractClipboardObserver next = it.next();
                                        if (next != null && next.process(clipDataLIZIZ)) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("The observer which processed the content of clipboard is ");
                                            sb2.append(next.getTag());
                                            C462740HyX.LIZLLL(6, "ZlinkClipboardManager", StringBuilderCache.release(sb2), null);
                                            return;
                                        }
                                    }
                                    C462740HyX.LIZLLL(6, "ZlinkClipboardManager", "There is no suitable observer process the content of clipboard!", null);
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC21723119tC
                    public final void LIZJ() {
                        C21725119tW c21725119tW = C21728319u2.LIZ;
                        ClipData clipDataLIZIZ = C21725019tV.LIZIZ(c21725119tW.LIZ);
                        List<String> listLIZIZ = C21725119tW.LIZIZ(clipDataLIZIZ);
                        if (!C1255740ifp.LIZ(listLIZIZ)) {
                            for (String str : listLIZIZ) {
                                InterfaceC21728519u4 interfaceC21728519u4 = (InterfaceC21728519u4) ((HashMap) c21725119tW.LIZIZ).get("scheme");
                                if (interfaceC21728519u4 != null && interfaceC21728519u4.LIZ(str)) {
                                    C21725019tV.LIZ(c21725119tW.LIZ, str, clipDataLIZIZ);
                                }
                            }
                        }
                    }
                };

                @Override // X.InterfaceC1256060igL
                public final C21725319tY LJII() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC1256060igL
                public final void LJI(ClipData clipData) {
                    C21724519tQ.LIZ = new C21728119u0();
                    C21724519tQ.LIZ();
                    if (!ZlinkApi.INSTANCE.isInited()) {
                        return;
                    }
                    C21728319u2.LIZ.LIZ(clipData);
                }

                @Override // X.InterfaceC1256060igL
                public final void LJIIJ(Context context, CharSequence charSequence, CharSequence charSequence2) {
                    if (!C21720919sq.LIZ(context)) {
                        ZlinkDependAbility zlinkDependAbility = C21721219st.LIZ;
                        if (zlinkDependAbility != null && zlinkDependAbility.getEnableClipboardOutside()) {
                            InterfaceC21728419u3 interfaceC21728419u3 = (InterfaceC21728419u3) C455620Hn3.LIZ(InterfaceC21728419u3.class);
                            if (interfaceC21728419u3 != null) {
                                interfaceC21728419u3.LIZJ(charSequence, charSequence2);
                                return;
                            }
                            return;
                        }
                        try {
                            C21725219tX.LIZLLL(C21725219tX.LIZIZ(context), ClipData.newPlainText(charSequence, charSequence2));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.cli14", "writeClipBoard", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            });
            zlinkApi.registerApi(InterfaceC1270360j3P.class, new InterfaceC1270360j3P() { // from class: X.0HyU
                @Override // X.InterfaceC1270360j3P
                public final void LIZIZ(Context context, String str, OpenMarketCallback openMarketCallback) throws JSONException {
                    C461610Hwi.LIZ(context, "");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Constants.PACKAGE_NAME, str);
                    if (C461610Hwi.LIZ(context, "SAMSUNG") && C0H7C.LIZ(context, "com.sec.android.app.samsungapps")) {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("samsungapps://ProductDetail/" + str));
                        intent.setPackage("com.sec.android.app.samsungapps");
                        intent.addFlags(268435456);
                        jSONObject.put("market", "com.sec.android.app.samsungapps");
                        jSONObject.put("message", "success");
                        try {
                            openMarketCallback.startActivity(context, intent);
                            C21726219th.LIZ(jSONObject);
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.mar10.OpenMarketUtils", "checkIfNeedJumpSamsungAppMarket", "java/lang/Exception", ProfileManager.VERSION);
                            C462740HyX.LIZLLL(6, "OpenMarketUtils", "open samsungapps error", e);
                        }
                    }
                    if (C461610Hwi.LIZ(context, "MIUI") && C0H7C.LIZ(context, "com.xiaomi.market")) {
                        C462750HyY.LIZ(new RunnableC462730HyW(context, openMarketCallback, str, jSONObject));
                        return;
                    }
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("market://details?id=");
                    sb.append(str);
                    Uri uri = Uri.parse(StringBuilderCache.release(sb));
                    Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(\"market://details?id=$packageName\")");
                    intent2.setData(uri);
                    if (C461610Hwi.LIZIZ == null) {
                        C461610Hwi.LIZ(context, "");
                    }
                    String str2 = C461610Hwi.LIZIZ;
                    if (C0H7C.LIZ(context, str2)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tryOpenMarket ");
                        sb2.append(str2);
                        sb2.append(" installed");
                        C462740HyX.LIZJ("OpenMarketUtils", StringBuilderCache.release(sb2));
                        jSONObject.put("market", str2);
                        intent2.setPackage(str2);
                    }
                    jSONObject.put("message", "success");
                    intent2.addFlags(268435456);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryOpenMarket packageName = ");
                    sb3.append(str);
                    sb3.append(", intentData = ");
                    sb3.append(intent2.getData());
                    sb3.append(", intentPackage = ");
                    sb3.append(intent2.getPackage());
                    C462740HyX.LIZJ("OpenMarketUtils", StringBuilderCache.release(sb3));
                    try {
                        openMarketCallback.startActivity(context, intent2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.mar10.OpenMarketUtils", "tropmar3", "java/lang/Exception", ProfileManager.VERSION);
                        C462740HyX.LIZLLL(6, "OpenMarketUtils", "open market error", e2);
                    }
                    C21726219th.LIZ(jSONObject);
                }
            });
            Intrinsics.checkNotNull(zlinkDependAbilityBuild);
            zlinkApi.init(zlinkDependAbilityBuild);
            return;
        }
        zlinkApi.setForbiddenClipboardByHost(LIZ(null));
    }

    public static boolean LIZJ(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return C1256700ihN.LIZIZ.containHost(host);
        }
        return false;
    }

    @Subscribe
    public final void onTeenageModeChangeEvent(TeenageModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ZlinkApi.INSTANCE.setForbiddenClipboardByHost(LIZ(Boolean.valueOf(event.getStatus())));
    }

    public static boolean LIZ(Boolean bool) {
        boolean zIsTeenModeON;
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            if (bool != null) {
                zIsTeenModeON = bool.booleanValue();
            } else {
                zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
            }
            if (!zIsTeenModeON) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void setZlinkPendingStatus(C1255720ifn event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event=");
        sb.append(event.LIZ);
        sb.append("  pendingEventCount=");
        sb.append(LIZJ);
        ALog.d("ZlinkUtils", StringBuilderCache.release(sb));
        if (event.LIZ) {
            LIZJ++;
            return;
        }
        LIZJ--;
        if (LIZJ != 0 || (str = LIZIZ) == null) {
            return;
        }
        LIZ.getClass();
        LIZLLL(str);
    }

    public static void LIZLLL(String schema) {
        IDeepLinkFlavorService iDeepLinkFlavorServiceLIZ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        CrashlyticsWrapper.log(4, "ZlinkUtils", "jumpToDeeplinkActivity() called with: schema = " + schema);
        LIZIZ = null;
        if (LIZJ > 0) {
            LIZIZ = schema;
            CrashlyticsWrapper.log(4, "ZlinkUtils", "zlink pending event count is " + LIZJ);
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDeepLinkFlavorService.class, false);
        if (serviceFromMap != null) {
            iDeepLinkFlavorServiceLIZ = (IDeepLinkFlavorService) serviceFromMap;
        } else {
            iDeepLinkFlavorServiceLIZ = DefaultDeeplinkFlavorService.LIZ();
        }
        if (!iDeepLinkFlavorServiceLIZ.canJumpToDeeplinkActivity(schema)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.putExtra("is_zlink", true);
        intent.setData(Uri.parse(schema));
        try {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null && ApplinkCutDeeplinkActivityExp.LIZ()) {
                DeepLinkServiceImpl.LIZ().deeplink(validTopActivity, intent, DeepLinkEnv$FromScene.Z_LINK);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(AppContextManager.INSTANCE.getApplicationContext(), intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.zli", "jumpToDeeplinkActivity$deeplink_impl_release", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "ZlinkUtils", "jumpToDeeplinkActivity() error: schema = " + schema + ", message = " + e.getMessage());
        }
    }
}
