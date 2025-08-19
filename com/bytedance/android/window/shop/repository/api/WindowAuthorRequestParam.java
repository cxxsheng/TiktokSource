package com.bytedance.android.window.shop.repository.api;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowAuthorRequestParam implements Serializable {
    public String passThroughApi;
    public String secAuthorId = "";
    public int tabType;

    public final String getPassThroughApi() {
        return this.passThroughApi;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public final void setPassThroughApi(String str) {
        this.passThroughApi = str;
    }

    public final void setTabType(int i) {
        this.tabType = i;
    }

    public final void setSecAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secAuthorId = str;
    }
}
