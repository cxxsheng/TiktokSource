package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResp;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.task.PushClient;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;

/* loaded from: classes3.dex */
public class f extends TaskApiCall<PushClient, TokenResult> {
    public Context a;
    public TokenReq b;

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        if (this.b.isMultiSender()) {
            return 50004300;
        }
        return 30000000;
    }

    private void a(String str, String str2) {
        if (!i.a(this.a).b(str2).equals(str)) {
            HMSLog.i("HmsInstanceId", "receive a new token, refresh the local token");
            i.a(this.a).b(str2, str);
        }
    }

    private void a(ResponseErrorCode responseErrorCode, TaskCompletionSource<TokenResult> taskCompletionSource) {
        ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(responseErrorCode.getErrorCode());
        if (errorEnumFromCode != ErrorEnum.ERROR_UNKNOWN) {
            taskCompletionSource.setException(errorEnumFromCode.toApiException());
        } else {
            taskCompletionSource.setException(new ApiException(new Status(responseErrorCode.getErrorCode(), responseErrorCode.getErrorReason())));
        }
    }

    public f(String str, TokenReq tokenReq, Context context, String str2) {
        super(str, JsonUtil.createJsonString(tokenReq), str2);
        this.a = context;
        this.b = tokenReq;
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void doExecute(PushClient pushClient, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<TokenResult> taskCompletionSource) {
        if (responseErrorCode.getErrorCode() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TokenTask failed, ErrorCode:");
            sb.append(responseErrorCode.getErrorCode());
            HMSLog.e("HmsInstanceId", StringBuilderCache.release(sb));
            a(responseErrorCode, taskCompletionSource);
        } else {
            TokenResp tokenResp = new TokenResp();
            JsonUtil.jsonToEntity(str, tokenResp);
            TokenResp tokenResp2 = tokenResp;
            ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(tokenResp2.getRetCode());
            if (errorEnumFromCode != ErrorEnum.SUCCESS) {
                taskCompletionSource.setException(errorEnumFromCode.toApiException());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TokenTask failed, StatusCode:");
                sb2.append(errorEnumFromCode.getExternalCode());
                HMSLog.e("HmsInstanceId", StringBuilderCache.release(sb2));
            } else {
                TokenResult tokenResult = new TokenResult();
                tokenResult.setToken(tokenResp2.getToken());
                tokenResult.setBelongId(tokenResp2.getBelongId());
                tokenResult.setRetCode(ErrorEnum.fromCode(tokenResp2.getRetCode()).getExternalCode());
                taskCompletionSource.setResult(tokenResult);
                String token = tokenResp2.getToken();
                if (TextUtils.isEmpty(token)) {
                    HMSLog.i("HmsInstanceId", "GetTokenTask receive an empty token, please check onNewToken callback method.");
                    h.a(pushClient.getContext(), getUri(), responseErrorCode);
                    return;
                } else {
                    a(token, this.b.getSubjectId());
                    if (TextUtils.isEmpty(this.b.getSubjectId())) {
                        m.a(this.a, token);
                    }
                }
            }
        }
        h.a(pushClient.getContext(), getUri(), responseErrorCode);
    }
}
