package com.ss.android.ugc.aweme.services.social.closefriends;

import X.InterfaceC1404450mXg;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPublishFinishParam {
    public final String activityH5Url;
    public final InterfaceC1404450mXg aweme;
    public final String msg;
    public final boolean result;

    public final String getActivityH5Url() {
        return this.activityH5Url;
    }

    public final InterfaceC1404450mXg getAweme() {
        return this.aweme;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean getResult() {
        return this.result;
    }

    public MomentPublishFinishParam(boolean z, InterfaceC1404450mXg interfaceC1404450mXg, String msg, String str) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.result = z;
        this.aweme = interfaceC1404450mXg;
        this.msg = msg;
        this.activityH5Url = str;
    }
}
