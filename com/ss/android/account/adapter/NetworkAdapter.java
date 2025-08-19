package com.ss.android.account.adapter;

import X.C0VRU;
import X.C0VRZ;
import X.C0VTE;
import X.C801940VRd;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public class NetworkAdapter implements C0VRZ {
    @Override // X.C0VRZ
    public final int LIZJ(Context context, Throwable th) {
        return 0;
    }

    public static List LJFF(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                if (header != null) {
                    arrayList.add(new C0VTE(header.getName(), header.getValue()));
                }
            }
        }
        return arrayList;
    }

    public static C0VRU LIZ(Call call) {
        SsResponse ssResponseExecute;
        String url;
        int status;
        if (call == null || (ssResponseExecute = call.execute()) == null) {
            return null;
        }
        if (ssResponseExecute.raw() != null) {
            url = ssResponseExecute.raw().getUrl();
            status = ssResponseExecute.raw().getStatus();
        } else {
            url = "";
            status = -1;
        }
        C0VRU c0vru = new C0VRU(status, url, (String) ssResponseExecute.body(), LJFF(ssResponseExecute.headers()));
        if (call.request() != null) {
            call.request().getMaxLength();
            call.request().getUrl();
            c0vru.LIZLLL = new C801940VRd(LJFF(call.request().getHeaders()));
        }
        return c0vru;
    }

    @Override // X.C0VRZ
    public final C0VRU LIZIZ(int i, String str, List list) {
        Call<String> callDoGet = null;
        RequestContext requestContext = null;
        callDoGet = null;
        if (!StringUtils.isEmpty(str)) {
            Map<String, String> linkedHashMap = new LinkedHashMap<>();
            Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
            String str2 = (String) url.first;
            String str3 = (String) url.second;
            INetworkApi iNetworkApi = (INetworkApi) RetrofitUtils.createSsService(str2, INetworkApi.class);
            LinkedList linkedList = new LinkedList();
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C0VTE c0vte = (C0VTE) it.next();
                    if (c0vte != null) {
                        linkedList.add(new Header(c0vte.LIZ, c0vte.LIZIZ));
                    }
                }
            }
            if (iNetworkApi != null) {
                if (i != 0) {
                    requestContext = new RequestContext();
                    requestContext.request_flag = i;
                }
                callDoGet = iNetworkApi.doGet(true, UserPublishActiveness.INVALID_VALUE, str3, linkedHashMap, linkedList, requestContext);
            }
        }
        return LIZ(callDoGet);
    }

    @Override // X.C0VRZ
    public final C0VRU LJ(String str, int i, List list, Map map) {
        Call<String> callDoPost = null;
        RequestContext requestContext = null;
        callDoPost = null;
        if (!StringUtils.isEmpty(str)) {
            Map<String, String> linkedHashMap = new LinkedHashMap<>();
            Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
            String str2 = (String) url.first;
            String str3 = (String) url.second;
            INetworkApi iNetworkApi = (INetworkApi) RetrofitUtils.createSsService(str2, INetworkApi.class);
            LinkedList linkedList = new LinkedList();
            if (list.size() != 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C0VTE c0vte = (C0VTE) it.next();
                    if (c0vte != null) {
                        linkedList.add(new Header(c0vte.LIZ, c0vte.LIZIZ));
                    }
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (map != null && !map.isEmpty()) {
                linkedHashMap2.putAll(map);
            }
            if (!TextUtils.equals((CharSequence) linkedHashMap2.get("account_sdk_ignore_common_param"), ProfileManager.VERSION)) {
                NetworkParams.putCommonParams(linkedHashMap2, true);
            }
            if (iNetworkApi != null) {
                if (i != 0) {
                    requestContext = new RequestContext();
                    requestContext.request_flag = i;
                }
                callDoPost = iNetworkApi.doPost(UserPublishActiveness.INVALID_VALUE, str3, linkedHashMap, linkedHashMap2, linkedList, requestContext);
            }
        }
        return LIZ(callDoPost);
    }

    @Override // X.C0VRZ
    public final C0VRU LIZLLL(String str, String str2, String str3, Map map, List list) {
        Call<String> callPostMultiPart = null;
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map2 = (HashMap) map;
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                linkedHashMap.put(entry.getKey(), new TypedString((String) entry.getValue()));
            }
        }
        linkedHashMap.put(str2, new TypedFile(null, new File(str3)));
        if (!StringUtils.isEmpty(str)) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap2);
            String str4 = (String) url.first;
            String str5 = (String) url.second;
            INetworkApi iNetworkApi = (INetworkApi) RetrofitUtils.createSsService(str4, INetworkApi.class);
            LinkedList linkedList = new LinkedList();
            if (list.size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C0VTE c0vte = (C0VTE) it.next();
                    linkedList.add(new Header(c0vte.LIZ, c0vte.LIZIZ));
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            NetworkParams.putCommonParams(linkedHashMap3, true);
            if (!linkedHashMap3.isEmpty()) {
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    if (entry2 != null) {
                        linkedHashMap.put(entry2.getKey(), new TypedString((String) entry2.getValue()));
                    }
                }
            }
            if (iNetworkApi != null) {
                callPostMultiPart = iNetworkApi.postMultiPart(UserPublishActiveness.INVALID_VALUE, str5, linkedHashMap2, linkedHashMap, linkedList);
            }
        }
        return LIZ(callPostMultiPart);
    }
}
