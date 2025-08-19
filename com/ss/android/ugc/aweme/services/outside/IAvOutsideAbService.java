package com.ss.android.ugc.aweme.services.outside;

import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetWhereToShowGuide;
import com.ss.android.ugc.aweme.services.bean.EffectPathExitCountLimitSettings;
import java.util.List;

/* loaded from: classes40.dex */
public interface IAvOutsideAbService {
    boolean abAICreationAddEnable();

    boolean abAICreationEnable();

    boolean abAICreationLoraUgcRefImageEnabled();

    boolean abAIGCSupportNoticePublishWithoutDraft();

    boolean abAILoraMultiPortraitWithFriendsEntrance();

    boolean abAsyncAIGCSticker();

    boolean abCameraAppWidgetEffectPathEnabled();

    EffectPathExitCountLimitSettings abCameraAppWidgetEffectPathExitSettings();

    EffectPathCameraWidgetWhereToShowGuide abCameraAppWidgetEffectPathWhereToShowGuide();

    int abCutsameNameText();

    boolean abHitCameraScan();

    boolean abIMBlockBusinessEffect();

    boolean abMvThemeRecordMode();

    boolean abNewScanByAlgorithm();

    int abRecordPreLoadConfig();

    boolean abScanQuestionEnable();

    boolean abSearchVisionQuestionTabEnable();

    boolean enablePreloadEffectBootFinish();

    boolean enablePreloadEffectPreloadManager();

    boolean needLoginBeforeRecord();

    List<String> preloadEffectList();
}
