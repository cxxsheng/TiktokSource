package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShareMessageParams {
    public long connectTimeOutMs;
    public final ShareMessageObj postData;
    public long readTimeOutMs;
    public long writeTimeOutMs;

    public final String paramErrMsg() {
        String strParamErrMsg = this.postData.paramErrMsg();
        if (strParamErrMsg != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postJson->");
            sb.append(strParamErrMsg);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public ShareMessageParams(ShareMessageObj postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.postData = postData;
        this.writeTimeOutMs = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.readTimeOutMs = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.connectTimeOutMs = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }
}
