package com.bytedance.bdp.app.miniapp.se.video;

import com.bytedance.bdp.appbase.chain.NotThrowException;

/* loaded from: classes30.dex */
public abstract class VideoProcessError extends NotThrowException {
    public final String errorMsg;

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public VideoProcessError(String str) {
        super(str);
        this.errorMsg = str;
    }
}
