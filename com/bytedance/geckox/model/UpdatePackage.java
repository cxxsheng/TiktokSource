package com.bytedance.geckox.model;

import X.C1019170cWG;
import X.C1551050qM8;
import kotlin.Deprecated;

@Deprecated(message = "")
/* loaded from: classes26.dex */
public final class UpdatePackage {
    public final String accessKey;
    public final String channel;
    public final C1019170cWG fullPackage;
    public C1551050qM8 statisticModel;
    public final long version;

    public final C1019170cWG getFullPackage() {
        return null;
    }

    public final C1551050qM8 getStatisticModel() {
        return null;
    }

    public final boolean isPatchUpdate() {
        return false;
    }

    public final void setStatisticModel(C1551050qM8 c1551050qM8) {
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final long getVersion() {
        return this.version;
    }

    public UpdatePackage(String str, String str2, long j) {
        this.accessKey = str;
        this.channel = str2;
        this.version = j;
    }
}
