package com.ss.android.ugc.aweme.services.outside;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.StubServiceDelegate;
import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetGuideFrequencySettings;
import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetWhereToShowGuide;
import com.ss.android.ugc.aweme.services.bean.EffectPathExitCountLimitSettings;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class StubServices implements IAvOutsideAbService, IAvOutsideSettingService, IAvOutsideIMService, IAvOutsideNpthService, IAvOutsideAppMonitorService, IAvOutsidePublishService {
    public final /* synthetic */ IAvOutsideAbService $$delegate_0;
    public final /* synthetic */ IAvOutsideSettingService $$delegate_1;
    public final /* synthetic */ IAvOutsideIMService $$delegate_2;
    public final /* synthetic */ IAvOutsideNpthService $$delegate_3;
    public final /* synthetic */ IAvOutsideAppMonitorService $$delegate_4;
    public final /* synthetic */ IAvOutsidePublishService $$delegate_5;

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abAICreationAddEnable() {
        return this.$$delegate_0.abAICreationAddEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abAICreationEnable() {
        return this.$$delegate_0.abAICreationEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abAICreationLoraUgcRefImageEnabled() {
        return this.$$delegate_0.abAICreationLoraUgcRefImageEnabled();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abAIGCSupportNoticePublishWithoutDraft() {
        return this.$$delegate_0.abAIGCSupportNoticePublishWithoutDraft();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abAILoraMultiPortraitWithFriendsEntrance() {
        return this.$$delegate_0.abAILoraMultiPortraitWithFriendsEntrance();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abAsyncAIGCSticker() {
        return this.$$delegate_0.abAsyncAIGCSticker();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abCameraAppWidgetEffectPathEnabled() {
        return this.$$delegate_0.abCameraAppWidgetEffectPathEnabled();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public EffectPathExitCountLimitSettings abCameraAppWidgetEffectPathExitSettings() {
        return this.$$delegate_0.abCameraAppWidgetEffectPathExitSettings();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public EffectPathCameraWidgetWhereToShowGuide abCameraAppWidgetEffectPathWhereToShowGuide() {
        return this.$$delegate_0.abCameraAppWidgetEffectPathWhereToShowGuide();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public int abCutsameNameText() {
        return this.$$delegate_0.abCutsameNameText();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abHitCameraScan() {
        return this.$$delegate_0.abHitCameraScan();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abIMBlockBusinessEffect() {
        return this.$$delegate_0.abIMBlockBusinessEffect();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abMvThemeRecordMode() {
        return this.$$delegate_0.abMvThemeRecordMode();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abNewScanByAlgorithm() {
        return this.$$delegate_0.abNewScanByAlgorithm();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public int abRecordPreLoadConfig() {
        return this.$$delegate_0.abRecordPreLoadConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abScanQuestionEnable() {
        return this.$$delegate_0.abScanQuestionEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean abSearchVisionQuestionTabEnable() {
        return this.$$delegate_0.abSearchVisionQuestionTabEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsidePublishService
    public boolean appSupportPublish() {
        return this.$$delegate_5.appSupportPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
    public EffectPathCameraWidgetGuideFrequencySettings cameraAppWidgetEffectPathGuideFrequency() {
        return this.$$delegate_1.cameraAppWidgetEffectPathGuideFrequency();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean enablePreloadEffectBootFinish() {
        return this.$$delegate_0.enablePreloadEffectBootFinish();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean enablePreloadEffectPreloadManager() {
        return this.$$delegate_0.enablePreloadEffectPreloadManager();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAppMonitorService
    public Activity getCurrentActivity() {
        return this.$$delegate_4.getCurrentActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
    public String getStickerArtistIconTitle() {
        return this.$$delegate_1.getStickerArtistIconTitle();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
    public String getStickerArtistIconUrl() {
        return this.$$delegate_1.getStickerArtistIconUrl();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
    public String getStickerArtistSmallIconUrl() {
        return this.$$delegate_1.getStickerArtistSmallIconUrl();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideIMService
    public String innerPushEnterFrom() {
        return this.$$delegate_2.innerPushEnterFrom();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
    public long maxDuetVideoTime() {
        return this.$$delegate_1.maxDuetVideoTime();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
    public long musicAutoPlayFadeOutDuration() {
        return this.$$delegate_1.musicAutoPlayFadeOutDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public boolean needLoginBeforeRecord() {
        return this.$$delegate_0.needLoginBeforeRecord();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
    public List<String> preloadEffectList() {
        return this.$$delegate_0.preloadEffectList();
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideNpthService
    public void registerCrashCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_3.registerCrashCallback(callback);
    }

    public StubServices() {
        StubServiceDelegate.Companion companion = StubServiceDelegate.Companion;
        this.$$delegate_0 = (IAvOutsideAbService) companion.create(IAvOutsideAbService.class);
        this.$$delegate_1 = (IAvOutsideSettingService) companion.create(IAvOutsideSettingService.class);
        this.$$delegate_2 = (IAvOutsideIMService) companion.create(IAvOutsideIMService.class);
        this.$$delegate_3 = (IAvOutsideNpthService) companion.create(IAvOutsideNpthService.class);
        this.$$delegate_4 = (IAvOutsideAppMonitorService) companion.create(IAvOutsideAppMonitorService.class);
        this.$$delegate_5 = (IAvOutsidePublishService) companion.create(IAvOutsidePublishService.class);
    }
}
