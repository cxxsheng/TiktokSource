package com.ss.android.ugc.aweme.services.social.push;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AIGCPushData extends BannerInfo {
    public final String actionText;
    public final String cover;
    public final Function0<Unit> onAction;
    public final String subtitle;
    public final String tag;
    public final String title;

    public final String getActionText() {
        return this.actionText;
    }

    public final String getCover() {
        return this.cover;
    }

    public final Function0<Unit> getOnAction() {
        return this.onAction;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public AIGCPushData(String tag, String str, String str2, String str3, String str4, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.title = str;
        this.subtitle = str2;
        this.cover = str3;
        this.actionText = str4;
        this.onAction = function0;
    }
}
