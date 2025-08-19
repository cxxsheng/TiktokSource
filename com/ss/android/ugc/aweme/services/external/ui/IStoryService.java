package com.ss.android.ugc.aweme.services.external.ui;

import X.C05WL;
import X.C2226908hE;
import X.C756090TeW;
import X.InterfaceC20723815wP;
import X.InterfaceC497750JXe;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.SurfaceView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditorDSL;
import com.ss.android.ugc.aweme.services.download.DownloadCustomConfig;
import com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import io.reactivex.Observable;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public interface IStoryService {

    public interface OnMuxImgToMp4Callback {
        void onFinish(boolean z, int i, String str);

        void onProgress(float f);
    }

    void addVEFileDownloadListener(String str, VEFileDownloadListener vEFileDownloadListener);

    void avPerformanceLog(int i, String str, String str2);

    Observable<Pair<Integer, Integer>> calculateBackgroundColor(String str, int i, int i2, String str2, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, C2226908hE c2226908hE);

    Pair<Integer, Integer> calculatePortraitModeScreenSize(Context context);

    Pair<Integer, Integer> calculateScreenSize(Context context);

    boolean canUseHighQuality();

    void cancelCloudCompileTask(String str);

    void changeStoryTTL(String str, int i);

    void clearFirstFrameBitmap();

    void convertImgListToMp4(Activity activity, LifecycleOwner lifecycleOwner, List<String> list, String str, boolean z, boolean z2, String str2, boolean z3, Function1<? super File, Unit> function1);

    void convertImgListToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, List<String> list, Music music, boolean z, boolean z2, String str, boolean z3, Function1<? super File, Unit> function1);

    void convertImgToMp4(Context context, LifecycleOwner lifecycleOwner, String str, String str2, long j, String str3, OnMuxImgToMp4Callback onMuxImgToMp4Callback);

    void convertSingleLivePhotoToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, List<String> list, Music music, boolean z, boolean z2, String str, Function1<? super File, Unit> function1);

    void convertSlidesListToMp4(Activity activity, LifecycleOwner lifecycleOwner, List<String> list, String str, boolean z, boolean z2, String str2, boolean z3, Function1<? super File, Unit> function1);

    void convertSlidesListToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, List<String> list, Music music, boolean z, boolean z2, String str, boolean z3, Function1<? super File, Unit> function1);

    InterfaceC20723815wP createDownloadDialog(Context context, List<C756090TeW> list, C756090TeW c756090TeW, C05WL c05wl, Function1<? super C756090TeW, Unit> function1, Function0<Unit> function0, Function0<Unit> function02);

    boolean createFileDownloader(String str, String str2, long j, long j2);

    boolean deleteImageAlbumData(BaseShortVideoContext baseShortVideoContext, int i);

    void destroyFileDownloader(String str);

    Observable<BlackAreaDetectResultWrapper> detectBlackArea(Context context, String str, boolean z);

    Observable<Integer> directPublish(FragmentActivity fragmentActivity, StoryPublishInfo storyPublishInfo, ISocialVideoEditGenerator iSocialVideoEditGenerator);

    Object downloadVideoWithDownloader(String str, String str2, int i, String str3, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super String, Unit> function2, DownloadCustomConfig downloadCustomConfig, Continuation<? super DownloadResultParams> continuation);

    Bitmap generateStaticBgBitmap(Bitmap bitmap);

    Pair<Integer, Integer> getBgColorGradient(String str);

    Pair<Integer, Integer> getCanvasSize();

    int getCurrentStoryLegalTTL(String str);

    void getEditFlowConfig(FlowEditorDSL flowEditorDSL);

    Bitmap getFirstFrameBitmap();

    int getNewMultiTextureId(boolean z);

    Observable<CanvasNewStyleConfig> getNewStyleEffectPath(Context context, CanvasNewStyleInputParam canvasNewStyleInputParam, int i);

    String getStoryTTLDesc(int i);

    List<Pair<Integer, String>> getStoryTTLList();

    void infiniCompile(Serializable serializable, Function1<? super String, Unit> function1);

    boolean isHasLandedToFamiliarAfterPublish();

    boolean isMateEnable();

    boolean isMateObdRunningOrToShow();

    boolean isObdRunningInFamiliarTab();

    void launchStoryRecordActivity(Context context, Intent intent);

    void launchStoryRecordActivityNew(Context context, Intent intent, boolean z);

    boolean mergeImageAlbumData(BaseShortVideoContext baseShortVideoContext, BaseShortVideoContext baseShortVideoContext2);

    boolean needBtnTextToRedWhenSelect(int i);

    boolean needCloseFriendDialogSearch();

    void onEnterSocialTextMode(ObjectContainer objectContainer);

    void onExitSocialTextMode(ObjectContainer objectContainer);

    void openRingToneRecord(Context context, String str, Function1<? super String, Unit> function1);

    void prefetchFont(Context context);

    void prefetchOriginTextBg();

    void preloadEffect(String str);

    void removeVEFileDownloadListener(String str, VEFileDownloadListener vEFileDownloadListener);

    String saveSystemAlbumFile(String str, String str2, boolean z, String str3);

    void sendMsgToEffect(Fragment fragment, FaceFeaturePickMessage faceFeaturePickMessage);

    void setPhotoShareBitmap(Bitmap bitmap);

    boolean shareDailyOptimizeOpen();

    @Deprecated(message = "use startEditPage instead")
    void startEditActivity(Activity activity, int i, Intent intent);

    void startEditPageForAlbum(Activity activity, IMStartEditPageParam iMStartEditPageParam, String str);

    void startInteractWithEffect(Fragment fragment, String str, SurfaceView surfaceView, String str2, InterfaceC497750JXe interfaceC497750JXe);

    void startMusicStare(Activity activity, MusicModel musicModel, String str, String str2, Function1<? super Boolean, Unit> function1);

    void startMusicStareCompose(Activity activity, MusicModel musicModel, String str, Bundle bundle, boolean z, Function1<? super Boolean, Unit> function1);

    void startMusicStareCompose(Activity activity, MusicModel musicModel, String str, Bundle bundle, boolean z, Function1<? super VideoComposer, Unit> function1, Function1<? super Boolean, Unit> function12);

    void startMusicStareComposeNew(Activity activity, MusicModel musicModel, String str, Bundle bundle, boolean z, Function1<? super Creation, Unit> function1, Function1<? super Boolean, Unit> function12);

    void startRecognizeSenseShoot(Activity activity, IMRecognizeSenseEntryData iMRecognizeSenseEntryData);

    void startShootTogether(Activity activity, ShootTogetherEntryData shootTogetherEntryData, Function1<? super STShootResult, Unit> function1);

    Observable<Integer> startSocialStoryPreview(FragmentActivity fragmentActivity, StoryPublishInfo storyPublishInfo, ISocialVideoEditGenerator iSocialVideoEditGenerator);

    void startStoryEditActivity(Activity activity, Intent intent);

    void startVideoShareToDailyPreview(FragmentActivity fragmentActivity, Aweme aweme);

    public static final class DefaultImpls {
        public static /* synthetic */ Observable getNewStyleEffectPath$default(IStoryService iStoryService, Context context, CanvasNewStyleInputParam canvasNewStyleInputParam, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    i = 0;
                }
                return iStoryService.getNewStyleEffectPath(context, canvasNewStyleInputParam, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNewStyleEffectPath");
        }

        public static /* synthetic */ String saveSystemAlbumFile$default(IStoryService iStoryService, String str, String str2, boolean z, String str3, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    str3 = null;
                }
                return iStoryService.saveSystemAlbumFile(str, str2, z, str3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveSystemAlbumFile");
        }

        public static /* synthetic */ Object downloadVideoWithDownloader$default(IStoryService iStoryService, String str, String str2, int i, String str3, Function1 function1, Function2 function2, DownloadCustomConfig downloadCustomConfig, Continuation continuation, int i2, Object obj) {
            Function2 function22 = function2;
            Function1 function12 = function1;
            String str4 = str3;
            if (obj == null) {
                if ((i2 & 8) != 0) {
                    str4 = "";
                }
                DownloadCustomConfig downloadCustomConfig2 = null;
                if ((i2 & 16) != 0) {
                    function12 = null;
                }
                if ((i2 & 32) != 0) {
                    function22 = null;
                }
                if ((i2 & 64) == 0) {
                    downloadCustomConfig2 = downloadCustomConfig;
                }
                return iStoryService.downloadVideoWithDownloader(str, str2, i, str4, function12, function22, downloadCustomConfig2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadVideoWithDownloader");
        }

        public static /* synthetic */ void convertImgListToMp4$default(IStoryService iStoryService, Activity activity, LifecycleOwner lifecycleOwner, List list, String str, boolean z, boolean z2, String str2, boolean z3, Function1 function1, int i, Object obj) {
            boolean z4 = z3;
            String str3 = str2;
            if (obj == null) {
                Function1 function12 = null;
                if ((i & 64) != 0) {
                    str3 = null;
                }
                if ((i & 128) != 0) {
                    z4 = false;
                }
                if ((i & 256) == 0) {
                    function12 = function1;
                }
                iStoryService.convertImgListToMp4(activity, lifecycleOwner, list, str, z, z2, str3, z4, function12);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convertImgListToMp4");
        }
    }
}
