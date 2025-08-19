package com.huawei.hms.opendevice;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.DeleteTokenResp;
import com.huawei.hms.aaid.task.PushClient;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;

/* loaded from: classes3.dex */
public class e extends TaskApiCall<PushClient, Void> {
    public DeleteTokenReq a;

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        if (this.a.isMultiSender()) {
            return 50004300;
        }
        return 30000000;
    }

    public e(String str, DeleteTokenReq deleteTokenReq, String str2) {
        super(str, JsonUtil.createJsonString(deleteTokenReq), str2);
        this.a = deleteTokenReq;
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void doExecute(PushClient pushClient, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<Void> taskCompletionSource) {
        if (responseErrorCode.getErrorCode() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DeleteTokenTask failed, ErrorCode: ");
            sb.append(responseErrorCode.getErrorCode());
            HMSLog.e("HmsInstanceId", StringBuilderCache.release(sb));
            ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(responseErrorCode.getErrorCode());
            if (errorEnumFromCode != ErrorEnum.ERROR_UNKNOWN) {
                taskCompletionSource.setException(errorEnumFromCode.toApiException());
                return;
            } else {
                taskCompletionSource.setException(new ApiException(new Status(responseErrorCode.getErrorCode(), responseErrorCode.getErrorReason())));
                return;
            }
        }
        DeleteTokenResp deleteTokenResp = new DeleteTokenResp();
        JsonUtil.jsonToEntity(str, deleteTokenResp);
        ErrorEnum errorEnumFromCode2 = ErrorEnum.fromCode(deleteTokenResp.getRetCode());
        if (errorEnumFromCode2 != ErrorEnum.SUCCESS) {
            taskCompletionSource.setException(errorEnumFromCode2.toApiException());
        } else {
            taskCompletionSource.setResult(null);
            h.a(pushClient.getContext(), getUri(), responseErrorCode);
        }
    }
}
