package com.tt.miniapp.jsbridge;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PreLaunchInfo {
    public final String appId;
    public String fileName;
    public String uniqueId;

    public PreLaunchInfo(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        this.fileName = "";
        this.uniqueId = "";
    }
}
