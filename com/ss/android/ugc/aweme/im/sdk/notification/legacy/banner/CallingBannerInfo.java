package com.ss.android.ugc.aweme.im.sdk.notification.legacy.banner;

import X.AbstractC2246591Cpi;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CallingBannerInfo extends BannerInfo {
    public final AbstractC2246591Cpi widget;

    public final AbstractC2246591Cpi getWidget() {
        return this.widget;
    }

    public CallingBannerInfo(AbstractC2246591Cpi widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.widget = widget;
    }
}
