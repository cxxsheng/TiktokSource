package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.base.network.BdpMultipart;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UploadImageForShareParams {
    public final BdpMultipart postData;

    public final String paramErrMsg() {
        return null;
    }

    public UploadImageForShareParams(BdpMultipart postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.postData = postData;
    }
}
