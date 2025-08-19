package com.bytedance.bdp.appbase.cpapi.contextservice.base;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;

/* loaded from: classes4.dex */
public interface IApiRuntimeBase {

    public static final class DefaultImpls {
        public static int getRuntimeId(IApiRuntimeBase iApiRuntimeBase) {
            return -1;
        }
    }

    int getRuntimeId();

    String getType();

    ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo);
}
