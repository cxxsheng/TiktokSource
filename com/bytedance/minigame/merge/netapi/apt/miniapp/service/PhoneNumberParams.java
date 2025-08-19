package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PhoneNumberParams {
    public String hostUrl;
    public String path;
    public final String querySession;
    public final String queryTtcode;

    public final String paramErrMsg() {
        if (this.querySession.length() == 0) {
            return "querySession is empty!";
        }
        if (this.queryTtcode.length() == 0) {
            return "queryTtcode is empty!";
        }
        return null;
    }

    public PhoneNumberParams(String querySession, String queryTtcode) {
        Intrinsics.checkNotNullParameter(querySession, "querySession");
        Intrinsics.checkNotNullParameter(queryTtcode, "queryTtcode");
        this.querySession = querySession;
        this.queryTtcode = queryTtcode;
    }
}
