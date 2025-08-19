package com.ss.android.ugc.aweme.services.external;

import X.AbstractC1023460cdB;

/* loaded from: classes5.dex */
public interface IDuetAndDuetSingService {
    boolean canRecreate();

    int currentItemOfDuetSingPage();

    boolean enablePartialDownload();

    void markRecreate(boolean z);

    void mobEvent(DuetMobEventConfig duetMobEventConfig);

    boolean partialDownloadVideo(String str, String str2, String str3, long j, long j2, IDownloadCallback iDownloadCallback);

    void quitRecordPage();

    String recreateUrl();

    void setListModelForMemoryStation(AbstractC1023460cdB<?, ?> abstractC1023460cdB);

    void stashDuetSingPage(int i);
}
