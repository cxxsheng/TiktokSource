package com.bytedance.bdlocation.network;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public interface ICustomNetworkApi {
    SsResponse<String> doPost(String str, String str2, Map<String, String> map, Map<String, String> map2, List<Header> list, boolean z);

    String doPostJson(String str, String str2, Map<String, String> map, TypedOutput typedOutput, List<Header> list, boolean z);
}
