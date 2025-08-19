package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConversationDisplayInfoForFE {
    public final String avatar;
    public final String name;

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getName() {
        return this.name;
    }

    public ConversationDisplayInfoForFE(String avatar, String name) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        this.avatar = avatar;
        this.name = name;
    }
}
