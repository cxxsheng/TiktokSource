package com.hihonor.push.sdk;

import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* loaded from: classes3.dex */
public class g1 extends f1<Void> {
    public g1(String str, IMessageEntity iMessageEntity) {
        super(str, iMessageEntity);
    }

    @Override // com.hihonor.push.sdk.f1
    public void a(ApiException apiException, Object obj) {
        if (apiException == null) {
            apiException = HonorPushErrorEnum.ERROR_UNKNOWN.toApiException();
        }
        if (apiException.getErrorCode() == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
            this.a.a((n0<TResult>) null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task execute failed. error:");
        sb.append(apiException.getErrorCode());
        StringBuilderCache.release(sb);
        this.a.a((Exception) apiException);
    }
}
