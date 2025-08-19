package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetUserCloudStorageParams {
    public final String queryKeyList;

    public final String paramErrMsg() {
        if (this.queryKeyList.length() == 0) {
            return "queryKeyList is empty!";
        }
        return null;
    }

    public GetUserCloudStorageParams(String queryKeyList) {
        Intrinsics.checkNotNullParameter(queryKeyList, "queryKeyList");
        this.queryKeyList = queryKeyList;
    }
}
