package com.ss.android.bytedcert.adapter.network;

import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.cert.manager.constants.UrlConstant;
import com.ss.android.cert.manager.utils.net.ParserUrl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class NetWorkUtils {
    public static List<Header> LIZ(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    public static NetService LIZIZ(String str) {
        if (!str.startsWith("http")) {
            return (NetService) RetrofitUtils.createSsService(UrlConstant.getBaseUrl(), NetService.class);
        }
        ParserUrl parserUrl = new ParserUrl(str);
        parserUrl.invoke();
        return (NetService) RetrofitUtils.createSsService(parserUrl.getBaseUrl(), NetService.class);
    }
}
