package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AboutParams {
    public final String queryAppid;
    public final String queryTtcode;

    public final String paramErrMsg() {
        if (this.queryAppid.length() == 0) {
            return "queryAppid is empty!";
        }
        if (this.queryTtcode.length() == 0) {
            return "queryTtcode is empty!";
        }
        return null;
    }

    public AboutParams(String queryAppid, String queryTtcode) {
        Intrinsics.checkNotNullParameter(queryAppid, "queryAppid");
        Intrinsics.checkNotNullParameter(queryTtcode, "queryTtcode");
        this.queryAppid = queryAppid;
        this.queryTtcode = queryTtcode;
    }
}
