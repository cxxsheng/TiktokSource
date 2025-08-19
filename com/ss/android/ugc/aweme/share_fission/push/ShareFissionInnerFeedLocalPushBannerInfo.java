package com.ss.android.ugc.aweme.share_fission.push;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ShareFissionInnerFeedLocalPushBannerInfo extends BannerInfo {
    public final CharSequence pushTitle;

    public final ShareFissionInnerFeedLocalPushBannerInfo copy(CharSequence pushTitle) {
        Intrinsics.checkNotNullParameter(pushTitle, "pushTitle");
        return new ShareFissionInnerFeedLocalPushBannerInfo(pushTitle);
    }

    public final CharSequence getPushTitle() {
        return this.pushTitle;
    }

    public int hashCode() {
        return Objects.hash(this.pushTitle);
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareFissionInnerFeedLocalPushBannerInfo:%s", this.pushTitle);
    }

    public ShareFissionInnerFeedLocalPushBannerInfo(CharSequence pushTitle) {
        Intrinsics.checkNotNullParameter(pushTitle, "pushTitle");
        this.pushTitle = pushTitle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareFissionInnerFeedLocalPushBannerInfo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ShareFissionInnerFeedLocalPushBannerInfo) obj).pushTitle}, new Object[]{this.pushTitle});
    }
}
