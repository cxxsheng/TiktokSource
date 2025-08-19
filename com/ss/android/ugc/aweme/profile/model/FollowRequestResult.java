package com.ss.android.ugc.aweme.profile.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowRequestResult {
    public final Exception exception;
    public final FollowStatus followStatus;
    public String followTriggerWay = "";
    public final String uid;

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.followTriggerWay = str;
    }

    public FollowRequestResult(String str, FollowStatus followStatus, Exception exc) {
        this.uid = str;
        this.followStatus = followStatus;
        this.exception = exc;
    }
}
