package com.bytedance.minigame.merge.netapi.apt.miniGame.service;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SetUserGroupParams {
    public final SetUserGroupObj postData;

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

    public SetUserGroupParams(SetUserGroupObj postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.postData = postData;
    }
}
