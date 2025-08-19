package com.ss.android.ugc.aweme.im.sdk.module.subscription;

import X.C1497905mw;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionCard;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SubscriptionCardUIModel implements Serializable {
    public static final C1497905mw Companion = new C1497905mw();
    public final List<SubscriptionArticleUIModel> articleList;
    public final UrlModel avatar;
    public final String name;
    public final SubscriptionCard rawServerData;
    public final String secUid;
    public final String ts;

    public final List<SubscriptionArticleUIModel> getArticleList() {
        return this.articleList;
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getName() {
        return this.name;
    }

    public final SubscriptionCard getRawServerData() {
        return this.rawServerData;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getTs() {
        return this.ts;
    }

    public SubscriptionCardUIModel(String name, UrlModel urlModel, String ts, String secUid, List<SubscriptionArticleUIModel> list, SubscriptionCard rawServerData) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ts, "ts");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(rawServerData, "rawServerData");
        this.name = name;
        this.avatar = urlModel;
        this.ts = ts;
        this.secUid = secUid;
        this.articleList = list;
        this.rawServerData = rawServerData;
    }
}
