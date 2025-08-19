package com.ss.android.ugc.aweme.life_service.im;

import android.util.Pair;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public interface ILifeServiceImDepend {

    public interface ICheckUpdateListener {
        void onActivateFail(String str, Throwable th);

        void onActivateSuccess(String str);

        void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th);

        void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<String>> map2);

        void onClean(String str);

        void onDownloadFail(String str, Throwable th);

        void onDownloadSuccess(String str);

        void onUpdateFailed(String str, Throwable th);

        void onUpdateStart(String str);

        void onUpdateSuccess(String str, long j);
    }

    boolean checkGeckoIsExists(String str);

    void checkUpdate(String str, ICheckUpdateListener iCheckUpdateListener);
}
