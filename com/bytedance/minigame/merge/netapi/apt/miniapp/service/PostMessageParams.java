package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PostMessageParams {
    public final HashMap<String, String> postData;

    public final String paramErrMsg() {
        return null;
    }

    public PostMessageParams(HashMap<String, String> postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.postData = postData;
    }
}
