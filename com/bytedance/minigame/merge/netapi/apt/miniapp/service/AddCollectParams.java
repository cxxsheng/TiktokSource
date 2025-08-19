package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AddCollectParams {
    public final String queryAppid;

    public final String paramErrMsg() {
        if (this.queryAppid.length() == 0) {
            return "queryAppid is empty!";
        }
        return null;
    }

    public AddCollectParams(String queryAppid) {
        Intrinsics.checkNotNullParameter(queryAppid, "queryAppid");
        this.queryAppid = queryAppid;
    }
}
