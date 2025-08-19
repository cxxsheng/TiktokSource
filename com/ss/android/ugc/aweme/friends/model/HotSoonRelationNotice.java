package com.ss.android.ugc.aweme.friends.model;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HotSoonRelationNotice extends IMUser {
    public final String notice;

    public final String getNotice() {
        return this.notice;
    }

    public HotSoonRelationNotice(String notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.notice = notice;
    }
}
