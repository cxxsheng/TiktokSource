package com.bytedance.ott.sourceui.api.common.interfaces;

import com.bytedance.ott.sourceui.api.common.bean.Response;
import java.util.Map;

/* loaded from: classes26.dex */
public interface INetworkDepend {

    public static final class DefaultImpls {
        public static void TTNetRedirectUrl(INetworkDepend iNetworkDepend, String str, long j, IGetRedirectUrlCallback iGetRedirectUrlCallback) {
        }
    }

    void TTNetRedirectUrl(String str, long j, IGetRedirectUrlCallback iGetRedirectUrlCallback);

    Response doGet(String str, Map<String, String> map);

    Response doHead(String str, Map<String, String> map);

    Response doPost(String str, String str2, Map<String, String> map, String str3);

    Response doPost(String str, Map<String, String> map, Map<String, String> map2);
}
