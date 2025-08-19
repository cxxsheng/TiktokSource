package com.ss.android.ugc.aweme.legoImp.task;

import X.C02EP;
import X.C0JY0;
import X.C334401Bj;
import X.InterfaceC802990VVe;
import X.InterfaceC812560VnP;
import X.InterfaceC812920Vnz;
import X.InterfaceC812960Vo3;
import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import com.bytedance.android.ug.Log;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.task.AppLogTicketInitParams;
import com.ss.android.ugc.aweme.player.ab.LaunchOpt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AppLogTicketInitParams implements InterfaceC812920Vnz {
    public final AppContextManager LIZ;
    public final ConcurrentHashMap<String, INetworkApi> LIZIZ;

    @Override // X.InterfaceC812920Vnz
    public final InterfaceC812560VnP LIZ() {
        return new InterfaceC812560VnP() { // from class: X.0VVZ
            @Override // X.InterfaceC812560VnP
            public final C805850Vca LIZ(String url, List list, Map map) {
                boolean z;
                INetworkApi iNetworkApiLIZIZ;
                SsResponse<String> ssResponseExecute;
                INetworkApi iNetworkApiPutIfAbsent;
                Intrinsics.checkNotNullParameter(url, "url");
                AppLogTicketInitParams appLogTicketInitParams = this.LIZ;
                appLogTicketInitParams.getClass();
                boolean z2 = false;
                if (url.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return null;
                }
                Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                builderBuildUpon.appendQueryParameter("aid", String.valueOf(appLogTicketInitParams.LIZ.getAppId()));
                builderBuildUpon.appendQueryParameter("did", AppLog.getServerDeviceId());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Pair<String, String> url2 = UrlUtils.parseUrl(builderBuildUpon.build().toString(), linkedHashMap);
                String str = (String) url2.first;
                String str2 = (String) url2.second;
                Intrinsics.checkNotNull(str);
                C334401Bj c334401Bj = C334401Bj.LIZ;
                C02EP c02ep = LaunchOpt.Companion;
                int iIntValue = C334401Bj.LIZ.getValue().intValue();
                c02ep.getClass();
                if ((iIntValue & 1) == 1) {
                    z2 = true;
                }
                if (z2) {
                    Log.i("AppLogInit", "getNetworkApi: useSameNetworkApi");
                    ConcurrentHashMap<String, INetworkApi> concurrentHashMap = appLogTicketInitParams.LIZIZ;
                    INetworkApi iNetworkApiLIZIZ2 = concurrentHashMap.get(str);
                    if (iNetworkApiLIZIZ2 == null && (iNetworkApiPutIfAbsent = concurrentHashMap.putIfAbsent(str, (iNetworkApiLIZIZ2 = AppLogTicketInitParams.LIZIZ(str)))) != null) {
                        iNetworkApiLIZIZ2 = iNetworkApiPutIfAbsent;
                    }
                    Intrinsics.checkNotNullExpressionValue(iNetworkApiLIZIZ2, "getOrPut(...)");
                    iNetworkApiLIZIZ = iNetworkApiLIZIZ2;
                } else {
                    Log.i("AppLogInit", "getNetworkApi");
                    iNetworkApiLIZIZ = AppLogTicketInitParams.LIZIZ(str);
                }
                LinkedList linkedList = new LinkedList();
                if (list != null && (!list.isEmpty())) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C0VVH c0vvh = (C0VVH) it.next();
                        linkedList.add(new Header(c0vvh.LIZ, c0vvh.LIZIZ));
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (!((HashMap) map).isEmpty()) {
                    linkedHashMap2.putAll(map);
                }
                if (iNetworkApiLIZIZ == null || (ssResponseExecute = iNetworkApiLIZIZ.doPost(UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, linkedHashMap2, linkedList, null).execute()) == null) {
                    return null;
                }
                ssResponseExecute.raw().getUrl();
                int status = ssResponseExecute.raw().getStatus();
                ArrayList arrayList = new ArrayList();
                for (Header header : ssResponseExecute.headers()) {
                    if (header != null) {
                        arrayList.add(new C0VVH(header.getName(), header.getValue()));
                    }
                }
                return new C805850Vca(status, ssResponseExecute.body(), arrayList);
            }
        };
    }

    @Override // X.InterfaceC812920Vnz
    public final Context getApplicationContext() {
        return this.LIZ.getApplicationContext();
    }

    @Override // X.InterfaceC812920Vnz
    public final C0JY0 getLogger() {
        return new InterfaceC802990VVe() { // from class: X.0VVb
            @Override // X.InterfaceC802990VVe
            public final void log(int i, String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0JY0
            public final void log(String str, String str2) {
                log(3, str, str2, null);
            }
        };
    }

    @Override // X.InterfaceC812920Vnz
    public final InterfaceC812960Vo3 getMonitor() {
        return new InterfaceC812960Vo3() { // from class: X.0VVa
            @Override // X.InterfaceC812960Vo3
            public void onEvent(String event, JSONObject params) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params, "params");
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(event, params, "com.ss.android.ugc.aweme.legoImp.task.AppLogTicketInitParams", "com.ss.android.ugc.aweme.legoImp.task.AppLogTicketInitParams$getMonitor$1", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        };
    }

    public AppLogTicketInitParams(AppContextManager appcontext) {
        Intrinsics.checkNotNullParameter(appcontext, "appcontext");
        this.LIZ = appcontext;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public static INetworkApi LIZIZ(String str) {
        boolean z;
        C334401Bj c334401Bj = C334401Bj.LIZ;
        C02EP c02ep = LaunchOpt.Companion;
        int iIntValue = C334401Bj.LIZ.getValue().intValue();
        c02ep.getClass();
        if ((iIntValue & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Log.i("AppLogInit", "createNetworkApi: skipCommonBusiness");
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).skipCommonBusiness().build().create(INetworkApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (INetworkApi) objCreate;
        }
        Log.i("AppLogInit", "createNetworkApi");
        Object objCreateSsService = RetrofitUtils.createSsService(str, INetworkApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreateSsService, "createSsService(...)");
        return (INetworkApi) objCreateSsService;
    }
}
