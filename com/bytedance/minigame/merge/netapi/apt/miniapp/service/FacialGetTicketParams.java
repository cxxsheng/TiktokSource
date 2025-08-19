package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FacialGetTicketParams {
    public final FacialGetTicketObj postData;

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

    public FacialGetTicketParams(FacialGetTicketObj postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.postData = postData;
    }
}
