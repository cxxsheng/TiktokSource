package com.lynx.tasm;

import com.lynx.react.bridge.JavaOnlyArray;

/* loaded from: classes46.dex */
public class LynxSSRHelper {
    public SSRHydrateStatus mHydrateStatus = SSRHydrateStatus.UNDEFINED;

    public enum SSRHydrateStatus {
        UNDEFINED,
        PENDING,
        BEGINNING,
        FAILED,
        SUCCESSFUL
    }

    public void onHydrateBegan() {
        this.mHydrateStatus = SSRHydrateStatus.PENDING;
    }

    public void onHydrateFinished() {
        this.mHydrateStatus = SSRHydrateStatus.SUCCESSFUL;
    }

    public boolean isHydratePending() {
        if (this.mHydrateStatus == SSRHydrateStatus.PENDING) {
            return true;
        }
        return false;
    }

    public boolean shouldSendEventToSSR() {
        SSRHydrateStatus sSRHydrateStatus = this.mHydrateStatus;
        if (sSRHydrateStatus != SSRHydrateStatus.PENDING && sSRHydrateStatus != SSRHydrateStatus.BEGINNING && sSRHydrateStatus != SSRHydrateStatus.FAILED) {
            return false;
        }
        return true;
    }

    public void onLoadSSRDataBegan(String str) {
        this.mHydrateStatus = SSRHydrateStatus.PENDING;
    }

    public JavaOnlyArray processEventParams(JavaOnlyArray javaOnlyArray) {
        if (javaOnlyArray == null) {
            javaOnlyArray = new JavaOnlyArray();
        }
        javaOnlyArray.pushString("from_ssr_cache");
        return javaOnlyArray;
    }

    public void onErrorOccurred(int i, LynxError lynxError) {
        if (lynxError.getErrorCode() == 102) {
            this.mHydrateStatus = SSRHydrateStatus.FAILED;
        }
    }
}
