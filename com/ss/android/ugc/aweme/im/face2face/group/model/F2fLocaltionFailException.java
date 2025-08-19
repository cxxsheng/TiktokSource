package com.ss.android.ugc.aweme.im.face2face.group.model;

import com.ss.android.ugc.aweme.location.LocationException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fLocaltionFailException extends RuntimeException {
    public final LocationException locationException;

    public final LocationException getLocationException() {
        return this.locationException;
    }

    public F2fLocaltionFailException() {
        this("locate failed", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fLocaltionFailException(String msg, LocationException locationException) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.locationException = locationException;
    }
}
