package com.bytedance.bdp.app.miniapp.se.video;

import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoProcessCommonError extends VideoProcessError {
    public final BaseOperateResult result;

    public final BaseOperateResult getResult() {
        return this.result;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoProcessCommonError(BaseOperateResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        String errMsg = result.getErrMsg();
        super(errMsg == null ? "" : errMsg);
        this.result = result;
    }
}
