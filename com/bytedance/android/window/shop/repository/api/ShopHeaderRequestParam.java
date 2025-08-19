package com.bytedance.android.window.shop.repository.api;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopHeaderRequestParam implements Serializable {
    public String ecExtra;
    public int isPrefetch;
    public String passThroughApi;
    public Integer sceneType;
    public String secAuthorId = "";
    public Integer sourceType;
    public Integer upgradeVersion;

    public final String getEcExtra() {
        return this.ecExtra;
    }

    public final String getPassThroughApi() {
        return this.passThroughApi;
    }

    public final Integer getSceneType() {
        return this.sceneType;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public final Integer getUpgradeVersion() {
        return this.upgradeVersion;
    }

    public final int isPrefetch() {
        return this.isPrefetch;
    }

    public final void setEcExtra(String str) {
        this.ecExtra = str;
    }

    public final void setPassThroughApi(String str) {
        this.passThroughApi = str;
    }

    public final void setPrefetch(int i) {
        this.isPrefetch = i;
    }

    public final void setSceneType(Integer num) {
        this.sceneType = num;
    }

    public final void setSourceType(Integer num) {
        this.sourceType = num;
    }

    public final void setUpgradeVersion(Integer num) {
        this.upgradeVersion = num;
    }

    public final void setSecAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secAuthorId = str;
    }
}
