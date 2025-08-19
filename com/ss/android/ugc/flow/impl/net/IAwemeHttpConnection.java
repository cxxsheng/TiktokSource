package com.ss.android.ugc.flow.impl.net;

import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.api.auth.FlowAuthData;
import com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes45.dex */
public final class IAwemeHttpConnection {
    public static final IAwemeHttpConnection LIZ = new IAwemeHttpConnection();
    public static final Interceptor LIZIZ = new Interceptor() { // from class: com.ss.android.ugc.flow.impl.net.IAwemeHttpConnection$interceptor$1
        @Override // com.bytedance.retrofit2.intercept.Interceptor
        public final SsResponse intercept(Interceptor.Chain chain) {
            FlowAuthData flowAuthDataLIZIZ;
            String openId;
            FlowAuthData flowAuthDataLIZIZ2;
            IAwemeHttpConnection.LIZ.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            NetUtil.putCommonParamsWithLevel(linkedHashMap, false, Level.L0);
            linkedHashMap.put("real_aid", "482431");
            linkedHashMap.put("use-olympus-account", ProfileManager.VERSION);
            Request request = chain.request();
            Request.Builder builderNewBuilder = request.newBuilder();
            UrlBuilder urlBuilder = new UrlBuilder(request.getUrl());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                urlBuilder.addParam((String) entry.getKey(), (String) entry.getValue());
            }
            IAwemeHttpConnection.LIZ.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            try {
                linkedHashMap2.put("region", Locale.CHINA.getCountry());
                try {
                    int installedVersion = OldPluginService.createIPluginServicebyMonsterPlugin(false).getInstalledVersion(IFlowPluginService.Companion.getPLUGIN_NAME());
                    if (installedVersion > 0) {
                        linkedHashMap2.put("flow_plugins_version", String.valueOf(installedVersion));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.flo.im.ne.IAwemeHttpConnection", "getPluginVersion", "java/lang/Exception", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.flo.im.ne.IAwemeHttpConnection", "getExtraQueryParams", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("getExtraQueryParams()", e2.getLocalizedMessage());
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                urlBuilder.addParam((String) entry2.getKey(), (String) entry2.getValue());
            }
            IAwemeHttpConnection.LIZ.getClass();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            FlowAwemeAuthHelper.LIZ.getClass();
            String accessToken = null;
            if (AccountProxyService.userService().isLogin() && FlowAwemeAuthHelper.LIZLLL() && (flowAuthDataLIZIZ2 = FlowAwemeAuthHelper.LIZIZ()) != null) {
                accessToken = flowAuthDataLIZIZ2.getAccessToken();
            }
            String str = "";
            if (accessToken == null) {
                accessToken = "";
            }
            linkedHashMap3.put("X-Flow-Access-Token", accessToken);
            if (AccountProxyService.userService().isLogin() && FlowAwemeAuthHelper.LIZLLL() && (flowAuthDataLIZIZ = FlowAwemeAuthHelper.LIZIZ()) != null && (openId = flowAuthDataLIZIZ.getOpenId()) != null) {
                str = openId;
            }
            linkedHashMap3.put("X-Flow-Aweme-Open-ID", str);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(request.getHeaders());
            for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                arrayList.add(new Header((String) entry3.getKey(), (String) entry3.getValue()));
            }
            builderNewBuilder.url(urlBuilder.build());
            builderNewBuilder.headers(arrayList);
            return chain.proceed(builderNewBuilder.build());
        }
    };
}
