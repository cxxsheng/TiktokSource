package com.ss.android.ugc.aweme.services.video;

import X.C0TAY;
import X.C1BSO;
import X.C2255641DAh;
import X.C701360RWh;
import X.C747690TEm;
import X.InterfaceC748680TIh;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.services.download.DuetResourceDownloadListener;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.publish.GroupPublishModel;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IPublishService;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishAweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public interface IAVPublishService {

    /* loaded from: classes11.dex */
    public interface EncodeSynthetiseCallback {
        void onCallback(String str, String str2);
    }

    public interface LiveThumCallback {
        void onCallback(String str, String str2);

        void publishSuccess(String str);
    }

    public interface PermissionCallback {
        void onResult(Boolean bool, List<String> list, List<String> list2);
    }

    /* loaded from: classes11.dex */
    public enum QuickPublishFrom {
        EDIT_PAGE,
        PUBLISH_PAGE
    }

    /* loaded from: classes2.dex */
    public interface ReeditChapterCallback {
        void onReedit(List<ChapterInfo> list, String str, Integer num, List<ChapterBarColorInfo> list2, int i);
    }

    public interface onLivePublishCallback {
        void onLivePublishCallback(JSONObject jSONObject);
    }

    void addAVNationalTaskTips(C701360RWh c701360RWh);

    void addChallenge(Challenge challenge);

    void addMusic(MusicModel musicModel);

    void addNationalTask(AVNationalTask aVNationalTask);

    void addPublishCallback(PublishCallback publishCallback, String str);

    void addVideoBindMaterial(VideoBindMaterial videoBindMaterial);

    void anchorMonitoringMob(String str, String str2, String str3, CommerceModel commerceModel, MicroAppModel microAppModel, POIModel pOIModel, Anchor anchor, String str4);

    void anchorMonitoringMobForMicroApp(String str, String str2, String str3, MicroAppModel microAppModel, String str4);

    void anchorMonitoringTerminalMonitor(BaseShortVideoContext baseShortVideoContext);

    void cancelAndRemovePublish(String str, boolean z);

    boolean checkIsAlreadyPublished(Context context);

    boolean checkIsAlreadyPublishedWithoutToast();

    boolean checkMusicPanelAudioPermission(FragmentActivity fragmentActivity);

    void clearRecommendCameraPositioCache(String str);

    int concatVideo(String[] strArr, String str);

    IGroupPublishExtension createGroupExtension(GroupPublishModel groupPublishModel);

    CanShowPopupWindow createQuickSavePopWithDraft(Activity activity, AwemeDraft awemeDraft, int i, View.OnClickListener onClickListener);

    ISyncToBeautyMeService creationSyncService();

    void deleteLivePublishItem(String str);

    boolean disableHeicInLowDevice();

    boolean draftEdit(String str, Activity activity, String str2, String str3);

    boolean duetWithOriginImageProfile();

    boolean duetWithOriginVideoProfile();

    boolean enablePreUpload();

    void enterPublishPage(Context context, VideoPublishConfig videoPublishConfig);

    AVNationalTask getAVNationalTask();

    C701360RWh getAVNationalTaskTips();

    Set<C1BSO> getAllLandingInfo();

    List<PublishModel> getAllPublishModel();

    List<PublishAweme> getAllPublishPreviewAweme();

    Bitmap getCover(PublishModel publishModel);

    Bitmap getCover(PublishModel publishModel, int i, int i2);

    String getCoverFilePath(PublishModel publishModel);

    AVChallenge getCurChallenge();

    AVMusic getCurMusic();

    MusicModel getCurMusicModel();

    Function1<Activity, Unit> getEditAction(AwemeDraft awemeDraft, boolean z, boolean z2);

    Function1<Activity, Unit> getEditAction(String str, boolean z, boolean z2);

    String getHideDraftCreationIdOnAutoRetry();

    Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> getInitAdvancedSettingsAction(FragmentActivity fragmentActivity, BaseShortVideoContext baseShortVideoContext);

    boolean getKitManageRegister();

    String getLastTaskId();

    int getLiveNoticeSetting();

    onLivePublishCallback getLivePublishCallback();

    LiveThumCallback getLiveThumCallback();

    String getLocalImagePath(String str, String str2, ImageUrlStruct imageUrlStruct);

    int getNoClickPublishProgress(String str);

    List<PublishCallback> getOtherPublishCallback(PublishModel publishModel);

    String getProductFromSourceInfo(BaseShortVideoContext baseShortVideoContext);

    int getPublishDialogProgressBg();

    IPublishMaterialsCacheMockTool getPublishMaterialsCacheMockTool();

    PublishModel getPublishModel(String str);

    boolean getPublishParallelAB();

    int getPublishTaskSize();

    List<InputFilter> getPublishTitleInputFilterList();

    String getPublishedDraftIdBy(String str);

    List<String> getPublishingDraftKey();

    void getRecoverDraftIfHave(Context context, IPublishService.OnGetRecoverDraftCallback onGetRecoverDraftCallback);

    String getSDKShareClientKey(BaseShortVideoContext baseShortVideoContext);

    Dialog getShareCommentPublishDialog(Activity activity, Aweme aweme, Object obj);

    String getShootWay();

    Integer getShowAnchorInSourceInfo(BaseShortVideoContext baseShortVideoContext);

    String getSourceInfo(BaseShortVideoContext baseShortVideoContext);

    String getSyncXiguaIncomeSetting();

    String getUploadRecoverPath();

    VideoBindMaterial getVideoBindMaterial();

    HashMap<String, String> getVideoPublishExtraParams(Object obj);

    void hideUploadRecoverWindow(String str);

    BaseShortVideoContext importMediaToCreationData(Activity activity, ObjectContainer objectContainer, String str, List<Pair<String, Integer>> list, boolean z);

    void infiniQuickPublish(FragmentActivity fragmentActivity, Intent intent, QuickPublishFrom quickPublishFrom, String str);

    void initCheckPointService(Context context);

    boolean isHideDraftOnAutoRetry(String str);

    boolean isLocationPermissionGranted();

    boolean isPlanBAllowAutoRetry(String str, boolean z);

    boolean isPoiOrderRate(PublishModel publishModel);

    boolean isPublishActivity(Activity activity);

    boolean isPublishImageEditMode(BaseShortVideoContext baseShortVideoContext);

    boolean isPublishPreview(String str);

    boolean isPublishable();

    boolean isPublishing();

    boolean isPublishing(String str, Boolean bool);

    boolean isPublishingShowToast(Context context);

    Triple<Integer, Integer, Pair<List<User>, List<User>>> loadPrivacySettingFromKeva();

    void loadPrivacySettingFromKeva(BaseShortVideoContext baseShortVideoContext);

    void markFromClick();

    String mixCaption(String str, String str2);

    void mobActivityPrivateDialog(HashMap<String, String> map, String str);

    String musicPanelNoMicPermissionTips();

    void needRestoreCheckPoint(Function2<Boolean, Boolean, Void> function2);

    boolean needRestoreCheckPoint();

    boolean nextPublishTaskExist();

    int nextPublishTaskSize();

    boolean optPassAnchorId();

    boolean processChangeBanMusic(FragmentActivity fragmentActivity, Intent intent);

    boolean processPublish(FragmentActivity fragmentActivity, Intent intent);

    int publishedAwemeMaxReeditMinute();

    void quickImageAlbumPublish(FragmentActivity fragmentActivity, VideoPublishConfig videoPublishConfig);

    void quickPublish(FragmentActivity fragmentActivity, Intent intent, String str);

    void quickPublish(FragmentActivity fragmentActivity, VideoPublishConfig videoPublishConfig);

    void removeAVNationalTaskTips();

    void removeAutoRetryInfo(String str);

    void removePublishCallback(PublishCallback publishCallback, String str);

    void removeVideoBindMaterial();

    void requestMusicPanelAudioPermission(FragmentActivity fragmentActivity, PermissionCallback permissionCallback);

    void saveEditImageToLocal(FragmentActivity fragmentActivity, Intent intent, View view);

    void saveEditVideoToLocal(FragmentActivity fragmentActivity, Intent intent, View view);

    void saveImageAndConvertToVideo(FragmentActivity fragmentActivity, Intent intent, View view, String str, Function1<Boolean, Unit> function1);

    void saveRecommendCameraPositioCache(String str, Object obj);

    void saveSingleImageToLocal(FragmentActivity fragmentActivity, Intent intent, View view);

    void saveToLocalAndUploadToCloud(FragmentActivity fragmentActivity, int i, Intent intent, View view, Function1<Pair<Boolean, Boolean>, Unit> function1);

    void setCurMusic(MusicModel musicModel);

    void setCurMusic(MusicModel musicModel, Boolean bool, Boolean bool2);

    void setKitManageRegister(boolean z);

    void setLiveThumCallback(LiveThumCallback liveThumCallback);

    void setMusicChooseType(int i);

    void setShowAnchorInSourceInfo(BaseShortVideoContext baseShortVideoContext, boolean z);

    void setTasksStatusByPublishParallelType();

    void setUploadRecoverPath(String str);

    boolean shouldRemoveStarAtlasPublishData(BaseShortVideoContext baseShortVideoContext);

    boolean shouldShowCustomPublishSuccessAlter(CreateBaseAwemeResponse createBaseAwemeResponse);

    boolean showActivityPrivateDialogIfNeeded(Context context, int i, int i2, String str);

    void showChangeBanMusiPublishSuccessPopwindow(FragmentActivity fragmentActivity, String str, String str2, String str3);

    void showChangeBanMusicPublishFailedPopwindow(FragmentActivity fragmentActivity, String str, String str2, String str3, EditMusicStruct editMusicStruct, EditOriginalAudioStruct editOriginalAudioStruct, int i);

    View showCustomPublishSuccessAlter(Activity activity, CreateBaseAwemeResponse createBaseAwemeResponse);

    void showLivePublishFailedPopwindow(FragmentActivity fragmentActivity, String str);

    void showLivePublishSuccessPopwindow(FragmentActivity fragmentActivity, String str, String str2);

    boolean showPermissionConfirmToast(int i, C0TAY c0tay);

    InterfaceC748680TIh showPublishPermissionDialog(FragmentManager fragmentManager, C2255641DAh c2255641DAh, Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3, Function1<C747690TEm, Unit> function1);

    boolean showPublishSuccessToast(Context context, Aweme aweme);

    Dialog showRestoreCheckPointDialog(Activity activity, boolean z, DialogInterface.OnCancelListener onCancelListener);

    void showUploadRecoverIfNeed(AwemeDraft awemeDraft, boolean z, FragmentActivity fragmentActivity);

    void showUploadRecoverIfNeed(AwemeDraft awemeDraft, boolean z, FragmentActivity fragmentActivity, boolean z2);

    void showUploadRecoverIfNeed(boolean z, FragmentActivity fragmentActivity);

    void showUploadingDialog();

    long slimLocalImageCache(long j);

    void startCacheTask();

    void startDuetResourceDownload(String str, String str2, String str3, DuetResourceDownloadListener duetResourceDownloadListener);

    void startECPublishDirectly(FragmentActivity fragmentActivity, Bundle bundle, HashMap<String, String> map, Object obj, Function2<Boolean, String, Unit> function2);

    void startEditAwemeChapterPage(Activity activity, ChapterLaunchConfig chapterLaunchConfig, Aweme aweme, ReeditChapterCallback reeditChapterCallback);

    void startEditAwemePublishPage(Activity activity, VideoPublishConfig videoPublishConfig, Aweme aweme);

    void startEncodeSynthetise(String str, int i, EncodeSynthetiseCallback encodeSynthetiseCallback);

    void startLivePublishActivity(Context context, Intent intent, onLivePublishCallback onlivepublishcallback);

    void trackVegaAnchor(boolean z, String str, EditReportModel editReportModel, VegaAnchorDeleteReason vegaAnchorDeleteReason);

    void userClosePublishRetry(String str);

    boolean vegaUseNewImplement();
}
