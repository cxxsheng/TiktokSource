package com.ss.android.ugc.aweme.im.sdk.module.subscription;

import X.C1497805mv;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionArticle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SubscriptionArticleUIModel implements Serializable {
    public static final C1497805mv Companion = new Object() { // from class: X.05mv
    };
    public final UrlModel img;
    public final String jumpUrl;
    public final SubscriptionArticle rawServerData;
    public final String readCount;
    public final String title;

    public final UrlModel getImg() {
        return this.img;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final SubscriptionArticle getRawServerData() {
        return this.rawServerData;
    }

    public final String getReadCount() {
        return this.readCount;
    }

    public final String getTitle() {
        return this.title;
    }

    public SubscriptionArticleUIModel(String title, String jumpUrl, UrlModel urlModel, String readCount, SubscriptionArticle rawServerData) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(readCount, "readCount");
        Intrinsics.checkNotNullParameter(rawServerData, "rawServerData");
        this.title = title;
        this.jumpUrl = jumpUrl;
        this.img = urlModel;
        this.readCount = readCount;
        this.rawServerData = rawServerData;
    }
}
