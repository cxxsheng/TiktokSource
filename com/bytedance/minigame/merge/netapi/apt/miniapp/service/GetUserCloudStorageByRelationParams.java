package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetUserCloudStorageByRelationParams {
    public String queryExtra;
    public final String queryKeyList;
    public final String queryType;

    public final String paramErrMsg() {
        if (this.queryType.length() == 0) {
            return "queryType is empty!";
        }
        if (this.queryKeyList.length() == 0) {
            return "queryKeyList is empty!";
        }
        return null;
    }

    public GetUserCloudStorageByRelationParams(String queryType, String queryKeyList) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        Intrinsics.checkNotNullParameter(queryKeyList, "queryKeyList");
        this.queryType = queryType;
        this.queryKeyList = queryKeyList;
    }
}
