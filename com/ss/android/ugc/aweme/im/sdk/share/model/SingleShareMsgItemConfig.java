package com.ss.android.ugc.aweme.im.sdk.share.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SingleShareMsgItemConfig implements Serializable {
    public final boolean canShare;
    public final String uuid;

    public final boolean getCanShare() {
        return this.canShare;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public SingleShareMsgItemConfig(String uuid, boolean z) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.uuid = uuid;
        this.canShare = z;
    }
}
