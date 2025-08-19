package com.ss.android.ugc.aweme.im.service.sub.sharevideotask;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes29.dex */
public final class ImTaskShareFeed2IMConfig {
    public final boolean enable = true;
    public final boolean enableMob = true;
    public final boolean canShowTips = true;
    public final boolean canInsertNotice = true;
    public final boolean canJumpIM = true;
    public final List<String> allowEventType = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");

    public final List<String> getAllowEventType() {
        return this.allowEventType;
    }

    public final boolean getCanInsertNotice() {
        return this.canInsertNotice;
    }

    public final boolean getCanJumpIM() {
        return this.canJumpIM;
    }

    public final boolean getCanShowTips() {
        return this.canShowTips;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableMob() {
        return this.enableMob;
    }
}
