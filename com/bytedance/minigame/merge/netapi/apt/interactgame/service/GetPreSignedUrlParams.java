package com.bytedance.minigame.merge.netapi.apt.interactgame.service;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetPreSignedUrlParams {
    public Map<String, String> headers;
    public final GetPreSignedUrlObj postData;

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

    public GetPreSignedUrlParams(GetPreSignedUrlObj postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.postData = postData;
    }
}
