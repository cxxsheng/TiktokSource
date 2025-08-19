package com.bytedance.sdk.account.api;

import X.C0VPR;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import java.util.Map;

/* loaded from: classes13.dex */
public interface ICommonRequestApi {
    void LIZ(String str, Map<String, String> map, Map<String, String> map2, AbsApiCall<CommonRequestResponse> absApiCall);

    void LIZIZ(String str, Map<String, String> map, AbsApiCall<CommonRequestResponse> absApiCall);

    void LIZJ(String str, Map<String, String> map, Map<String, String> map2, AbsApiCall<CommonRequestResponse> absApiCall);

    void LIZLLL(String str, Map<String, String> map, Map<String, String> map2, AbsApiCall<CommonRequestResponse> absApiCall);

    void LJ(String str, Map<String, String> map, Map<String, String> map2, AbsApiCall<CommonRequestResponse> absApiCall);

    void LJFF(String str, Map map, C0VPR c0vpr);

    void LJI(String str, Map<String, String> map, AbsApiCall<CommonRequestResponse> absApiCall);

    void LJII(String str, Map<String, String> map, AbsApiCall<CommonRequestResponse> absApiCall);

    void doCommonGetRequestWithUrlWithCache(String str, Map<String, String> map, long j, AbsApiCall<CommonRequestResponse> absApiCall);

    void doCommonPostRequestUrlWithCache(String str, Map<String, String> map, long j, AbsApiCall<CommonRequestResponse> absApiCall);
}
