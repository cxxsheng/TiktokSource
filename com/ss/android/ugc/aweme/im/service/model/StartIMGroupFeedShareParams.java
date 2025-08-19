package com.ss.android.ugc.aweme.im.service.model;

import com.bd.im.model.xr.XrMobParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StartIMGroupFeedShareParams implements Serializable {
    public final String clickFrom;
    public final String enterFrom;
    public final String invokeSource;
    public final String xrFromPage;
    public final XrMobParams xrMobParams;

    public final String getClickFrom() {
        return this.clickFrom;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getInvokeSource() {
        return this.invokeSource;
    }

    public final String getXrFromPage() {
        return this.xrFromPage;
    }

    public final XrMobParams getXrMobParams() {
        return this.xrMobParams;
    }

    public StartIMGroupFeedShareParams(String enterFrom, String clickFrom, String str, String xrFromPage, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrFromPage, "xrFromPage");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.enterFrom = enterFrom;
        this.clickFrom = clickFrom;
        this.invokeSource = str;
        this.xrFromPage = xrFromPage;
        this.xrMobParams = xrMobParams;
    }
}
