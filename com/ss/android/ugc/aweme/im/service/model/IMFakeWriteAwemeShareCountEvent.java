package com.ss.android.ugc.aweme.im.service.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class IMFakeWriteAwemeShareCountEvent {
    public final Long LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public /* synthetic */ IMFakeWriteAwemeShareCountEvent() {
        throw null;
    }

    public final int getAddCount() {
        return this.LIZJ;
    }

    public final String getAid() {
        return this.LIZIZ;
    }

    public final Long getShareCount() {
        return this.LIZ;
    }

    public IMFakeWriteAwemeShareCountEvent(String enterFrom, String str, int i, Long l) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
