package com.ss.android.ugc.aweme.services.external.generalpost;

import X.C692300Qyv;
import android.app.Activity;
import com.ss.android.ugc.aweme.services.download.DownloadCustomConfig;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IGeneralPostService {
    void cancelPreLoad(String str, String str2);

    void cancelToEdit();

    void deleteCacheExplicitly();

    void dismissProgressLoading();

    DownloadCustomConfig getDownloadConfig();

    C692300Qyv<GeneralPostUIState> getLoadUIState();

    Map<String, String> getLoadingMobParams(String str);

    Map<String, String> getMobParams(String str);

    Long getReadyResourceSize(String str);

    void preloadComposedVideo(String str);

    void preloadResources(Activity activity, String str, String str2);

    void reportCardShow(PastMemoryType pastMemoryType, PastMemoryShowEntrance pastMemoryShowEntrance, String str);

    void runSchema(Activity activity, String str, String str2, boolean z);
}
