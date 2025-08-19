package com.tt.miniapp.distribute;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpDistributeMobParam {
    public String distributeDebug = "";
    public String distributeType = "";
    public String distributeAutoFix = "";
    public String hybridUrlPath = "";
    public String hybridType = "";
    public String callStack = "";
    public long checkSceneResult = -1;

    public final String getCallStack() {
        return this.callStack;
    }

    public final long getCheckSceneResult() {
        return this.checkSceneResult;
    }

    public final String getDistributeAutoFix() {
        return this.distributeAutoFix;
    }

    public final String getDistributeDebug() {
        return this.distributeDebug;
    }

    public final String getDistributeType() {
        return this.distributeType;
    }

    public final String getHybridType() {
        return this.hybridType;
    }

    public final String getHybridUrlPath() {
        return this.hybridUrlPath;
    }

    public final void setCheckSceneResult(long j) {
        this.checkSceneResult = j;
    }

    public final void setCallStack(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callStack = str;
    }

    public final void setDistributeAutoFix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distributeAutoFix = str;
    }

    public final void setDistributeDebug(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distributeDebug = str;
    }

    public final void setDistributeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distributeType = str;
    }

    public final void setHybridType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hybridType = str;
    }

    public final void setHybridUrlPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hybridUrlPath = str;
    }
}
