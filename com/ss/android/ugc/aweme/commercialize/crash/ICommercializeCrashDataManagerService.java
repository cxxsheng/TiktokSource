package com.ss.android.ugc.aweme.commercialize.crash;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes40.dex */
public interface ICommercializeCrashDataManagerService {
    void LIZ(Aweme aweme);

    void onBind(Object obj);

    void onPagePause(String str);

    void onPageResume(String str);

    void onSelected(Object obj);

    void registerPage(String str, ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder);

    void unRegisterPage(String str);
}
