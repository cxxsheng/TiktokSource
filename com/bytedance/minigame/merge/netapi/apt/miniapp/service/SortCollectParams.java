package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SortCollectParams {
    public final String queryAppid;
    public final String queryIsbefore;
    public final String queryPivotappid;

    public final String paramErrMsg() {
        if (this.queryAppid.length() == 0) {
            return "queryAppid is empty!";
        }
        if (this.queryPivotappid.length() == 0) {
            return "queryPivotappid is empty!";
        }
        if (this.queryIsbefore.length() == 0) {
            return "queryIsbefore is empty!";
        }
        return null;
    }

    public SortCollectParams(String queryAppid, String queryPivotappid, String queryIsbefore) {
        Intrinsics.checkNotNullParameter(queryAppid, "queryAppid");
        Intrinsics.checkNotNullParameter(queryPivotappid, "queryPivotappid");
        Intrinsics.checkNotNullParameter(queryIsbefore, "queryIsbefore");
        this.queryAppid = queryAppid;
        this.queryPivotappid = queryPivotappid;
        this.queryIsbefore = queryIsbefore;
    }
}
