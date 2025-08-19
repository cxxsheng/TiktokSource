package com.ss.android.ugc.aweme.publishcheck.publicationexamine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublicationExamineConfigStoreModel {
    public final PublicationExamineConfig config;
    public long storeTime;

    public final PublicationExamineConfig getConfig() {
        return this.config;
    }

    public final long getStoreTime() {
        return this.storeTime;
    }

    public final void setStoreTime(long j) {
        this.storeTime = j;
    }

    public PublicationExamineConfigStoreModel(PublicationExamineConfig config, long j) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.storeTime = j;
    }
}
