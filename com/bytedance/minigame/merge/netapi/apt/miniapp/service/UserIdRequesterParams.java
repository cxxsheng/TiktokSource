package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UserIdRequesterParams {
    public final String queryOpenid;

    public final String paramErrMsg() {
        if (this.queryOpenid.length() == 0) {
            return "queryOpenid is empty!";
        }
        return null;
    }

    public UserIdRequesterParams(String queryOpenid) {
        Intrinsics.checkNotNullParameter(queryOpenid, "queryOpenid");
        this.queryOpenid = queryOpenid;
    }
}
