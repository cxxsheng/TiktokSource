package com.ss.android.ugc.aweme.guide.collect;

import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.CollectDiversionReportData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public interface ICollectMusicDiversionBanner {
    void bindData(boolean z, String str, CollectDiversionReportData collectDiversionReportData, CollectDiversion collectDiversion);

    void logCollectMusicDiversionBannerShow(String str, CollectDiversionReportData collectDiversionReportData, CollectDiversion collectDiversion);

    void notifyVisible(int i, Function1<? super Integer, Unit> function1);
}
