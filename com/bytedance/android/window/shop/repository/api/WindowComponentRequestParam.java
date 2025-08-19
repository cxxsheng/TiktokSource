package com.bytedance.android.window.shop.repository.api;

import X.C504530Jjk;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowComponentRequestParam implements Serializable {
    public String extraSchema;
    public int isPrefetch;
    public String passThroughApi;
    public C504530Jjk<?> sceneParams;
    public String secAuthorId = "";
    public Integer sourceType;

    public final String getExtraSchema() {
        return this.extraSchema;
    }

    public final String getPassThroughApi() {
        return this.passThroughApi;
    }

    public final C504530Jjk<?> getSceneParams() {
        return this.sceneParams;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public final int isPrefetch() {
        return this.isPrefetch;
    }

    public final void setExtraSchema(String str) {
        this.extraSchema = str;
    }

    public final void setPassThroughApi(String str) {
        this.passThroughApi = str;
    }

    public final void setPrefetch(int i) {
        this.isPrefetch = i;
    }

    public final void setSceneParams(C504530Jjk<?> c504530Jjk) {
        this.sceneParams = c504530Jjk;
    }

    public final void setSourceType(Integer num) {
        this.sourceType = num;
    }

    public final void setSecAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secAuthorId = str;
    }
}
