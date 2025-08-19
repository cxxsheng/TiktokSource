package com.ss.android.ugc.aweme.social;

import X.C05WL;
import X.C0GU1;
import X.C0K57;
import X.C0KOZ;
import X.C0L94;
import X.C0L9D;
import X.C0L9M;
import X.C0L9N;
import X.C0L9S;
import X.C0L9U;
import X.C0L9Y;
import X.C0LAE;
import X.C0LL2;
import X.C0LL3;
import X.C0LLN;
import X.C0LLV;
import X.C0QLQ;
import X.C0T35;
import X.C1114520f03;
import X.C118W;
import X.C1766520vxf;
import X.C1893040zFj;
import X.C19362310iI;
import X.C1BSN;
import X.C1FEY;
import X.C1FEZ;
import X.C2226908hE;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2382801I9j;
import X.C413780G4f;
import X.C432070GqA;
import X.C500380Jd3;
import X.C519730KJs;
import X.C530480KkV;
import X.C534210KqW;
import X.C540650L2e;
import X.C542480L9f;
import X.C542500L9h;
import X.C545510LKw;
import X.C545520LKx;
import X.C634102Sq;
import X.C701690RXo;
import X.C701970RYq;
import X.C704590Rde;
import X.C706770RhA;
import X.C749730TMi;
import X.C756090TeW;
import X.C788130Up6;
import X.InterfaceC20723815wP;
import X.InterfaceC497750JXe;
import Y.ACallableS107S0200000_9;
import Y.ACallableS13S1300000_12;
import Y.ACallableS1S2400000_12;
import Y.ACallableS399S0100000_12;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import Y.AOSubscribeS30S1300000_12;
import Y.AOSubscribeS362S0200000_12;
import Y.AOSubscribeS4S1210000_12;
import Y.AOSubscribeS50S1200000_12;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.SurfaceView;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.experiment.StyleItem;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.photo.PhotoMvEnable1080p;
import com.ss.android.ugc.aweme.property.EnterInfiniSafeSwitch;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditorDSL;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.download.DownloadCustomConfig;
import com.ss.android.ugc.aweme.services.download.DownloadMonitorData;
import com.ss.android.ugc.aweme.services.download.DownloadVideoListener;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.services.external.ui.DownloadResultParams;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener;
import com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.services.social.VideoEditGenerateInfo;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.services.story.IAVStoryProxyService;
import com.ss.android.ugc.aweme.servicimpl.TextEnterExitAction;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.social.StoryServiceImpl$mobResourceDownload$1;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.aweme.social.util.ToolsOpenAbilityFixCopyFile;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.android.ugc.aweme.story.shootvideo.IMRecognizeSenseUtil;
import com.ss.android.ugc.aweme.story.shootvideo.IMShootUtils;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMShootTogetherUtil;
import com.ss.android.ugc.aweme.story.shootvideo.nle.IMRecognizeSenseNLEModel;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.view.DMTBottomListDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper;
import com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper;
import com.ss.android.ugc.gamora.editor.text.toolbar.PrefetchEnterType;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VESDK;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS13S1110000_12;
import kotlin.jvm.internal.ALambdaS17S1400000_12;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS6S1010000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class StoryServiceImpl implements IStoryService {
    public static volatile boolean LJIIJJI;
    public static volatile String LJIIL;
    public Bitmap LIZLLL;
    public volatile C0GU1 LJFF;
    public final Supplier<IAVStoryProxyService> LIZ = Suppliers.memoize(new Supplier() { // from class: X.0L9Q
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return ServiceManager.get().getService(IAVStoryProxyService.class);
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(440));
    public final C0L9U LIZJ = new Object() { // from class: X.0L9U
    };
    public final String LJ = "share-to-story-panel";
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(439));
    public final ConcurrentHashMap<String, C0L9M> LJII = new ConcurrentHashMap<>(3);
    public final ConcurrentHashMap<String, Future<String>> LJIIIIZZ = new ConcurrentHashMap<>(1);
    public final ConcurrentHashMap<String, Future<Pair<Integer, Integer>>> LJIIIZ = new ConcurrentHashMap<>(3);
    public final AtomicBoolean LJIIJ = new AtomicBoolean(false);

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void clearFirstFrameBitmap() {
        this.LIZLLL = null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean needCloseFriendDialogSearch() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startVideoShareToDailyPreview(FragmentActivity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Bitmap getFirstFrameBitmap() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean canUseHighQuality() {
        return PhotoMvEnable1080p.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean isMateEnable() {
        return C19362310iI.LIZIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean isObdRunningInFamiliarTab() {
        return C118W.LIZIZ.isObdRunningInFamiliarTab();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean shareDailyOptimizeOpen() {
        int i = StoryOptimizeSwitch.LIZ;
        return ((Boolean) StoryOptimizeSwitch.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Pair<Integer, Integer> getCanvasSize() {
        int iIntValue = C0LLV.LIZIZ().getSecond().intValue();
        return new Pair<>(Integer.valueOf((iIntValue * 9) / 16), Integer.valueOf(iIntValue));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final List<Pair<Integer, String>> getStoryTTLList() {
        ((C0L9Y) this.LIZIZ.getValue()).LIZ();
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean isMateObdRunningOrToShow() {
        C118W c118w = C118W.LIZIZ;
        if (!c118w.isObdRunningInFamiliarTab() && !c118w.LJIIJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void prefetchOriginTextBg() {
        Lazy lazy = BgImageHelper.LIZ;
        PrefetchEnterType enterType = PrefetchEnterType.RECORD;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Task.callInBackground(new ACallableS399S0100000_12(enterType, 44));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean isHasLandedToFamiliarAfterPublish() {
        LifecycleOwner lifecycleOwner;
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) mainActivity;
        } else {
            lifecycleOwner = null;
        }
        if (lifecycleOwner == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        C1BSN c1bsn = (C1BSN) C788130Up6.LJFF(C1BSN.class, lifecycleOwner);
        if (c1bsn == null) {
            return false;
        }
        return c1bsn.isHasLandedToFamiliarAfterPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void setPhotoShareBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZLLL = bitmap;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void cancelCloudCompileTask(String originResourceId) {
        Intrinsics.checkNotNullParameter(originResourceId, "originResourceId");
        Lazy<NLECloudCompilerHelper> lazy = NLECloudCompilerHelper.LJ;
        C530480KkV.LIZ().LIZ(originResourceId);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void destroyFileDownloader(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C542480L9f.LIZIZ(url);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Bitmap generateStaticBgBitmap(Bitmap origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return C540650L2e.LIZ(origin);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final int getCurrentStoryLegalTTL(String str) {
        ((C0L9Y) this.LIZIZ.getValue()).LIZ();
        return 1440;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void getEditFlowConfig(FlowEditorDSL init) {
        Intrinsics.checkNotNullParameter(init, "init");
        IMEditUtils.LIZ.LIZIZ(init);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final String getStoryTTLDesc(int i) {
        ((C0L9Y) this.LIZIZ.getValue()).LIZ();
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean needBtnTextToRedWhenSelect(int i) {
        ((C0L9Y) this.LIZIZ.getValue()).LIZ();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void onEnterSocialTextMode(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        new TextEnterExitAction(diContainer).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void onExitSocialTextMode(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        new TextEnterExitAction(diContainer).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void prefetchFont(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DMTEditTextStickerMgr.LIZ();
        C0T35.LIZIZ().LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final int getNewMultiTextureId(boolean z) {
        if (z) {
            if (PhotoMvEnable1080p.LIZ()) {
                return 887203;
            }
            return 887021;
        }
        return C0KOZ.LIZ(PhotoMvEnable1080p.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void preloadEffect(final String str) {
        if (this.LJIIJ.compareAndSet(false, true)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl.preloadEffect.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, InterruptedException {
                    String strLIZ;
                    Application application = C2317371Fga.LIZ;
                    if (application == null) {
                        return;
                    }
                    C413780G4f.LIZ = true;
                    C413780G4f.LIZIZ = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (TextUtils.isEmpty(str)) {
                        strLIZ = C634102Sq.LIZ();
                    } else {
                        strLIZ = str;
                        Intrinsics.checkNotNull(strLIZ);
                    }
                    if (this.LJIIIIZZ.get(strLIZ) == null) {
                        Application applicationLIZIZ = C2268221DjV.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                        Future<String> futureLIZ = this.LIZ(application, strLIZ, EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, AFLambdaS387S0000000_29.get$arr$(188)));
                        this.LJIIIIZZ.put(strLIZ, futureLIZ);
                        String str2 = futureLIZ.get();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("newStyle prefetch back use time=");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb.append(", result=");
                        sb.append(str2);
                        C0L9D.LIZIZ(StringBuilderCache.release(sb));
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Pair<Integer, Integer> calculatePortraitModeScreenSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJFF = C706770RhA.LJFF(context);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        if (iLJFF != aVScreenAdaptPresenter.LJIIIIZZ()) {
            aVScreenAdaptPresenter.LJFF(iLJFF);
        }
        C2317371Fga.LJIILJJIL.LIZ();
        int i = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        return C0LLN.LJI(i, C2382801I9j.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Pair<Integer, Integer> calculateScreenSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJFF = C706770RhA.LJFF(context);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        if (iLJFF != aVScreenAdaptPresenter.LJIIIIZZ()) {
            aVScreenAdaptPresenter.LJFF(iLJFF);
        }
        C2317371Fga.LJIILJJIL.LIZ();
        int i = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        return C0LLN.LJ(i, C2382801I9j.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Pair<Integer, Integer> getBgColorGradient(String it) throws ExecutionException, InterruptedException {
        Pair<Integer, Integer> pair;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Future<Pair<Integer, Integer>> future = this.LJIIIZ.get(it);
        if (future != null) {
            pair = future.get();
        } else {
            pair = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBgColorGradient use time=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C0L9D.LIZIZ(StringBuilderCache.release(sb));
        return pair;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void changeStoryTTL(String str, int i) {
        ((C0L9Y) this.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startRecognizeSenseShoot(Activity activity, IMRecognizeSenseEntryData entryData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        IMRecognizeSenseUtil.LIZ(activity, entryData);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void addVEFileDownloadListener(String url, VEFileDownloadListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = C542480L9f.LIZ.get(url);
        if (vEFileDownloadListenerWrapper != null) {
            vEFileDownloadListenerWrapper.LIZ(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void launchStoryRecordActivity(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C0LAE.LIZ.getClass();
        C0LAE.LIZ(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startStoryEditActivity(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        IAVStoryProxyService iAVStoryProxyService = this.LIZ.get();
        if (iAVStoryProxyService != null) {
            iAVStoryProxyService.startStoryEditActivity(activity, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean deleteImageAlbumData(BaseShortVideoContext videoModel, int i) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        if (videoModel instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) videoModel;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) videoPublishEditModel.getImageAlbumData().getImageAlbumItems());
            if (i >= 0 && i < mutableList.size()) {
                mutableList.remove(i);
                videoPublishEditModel.setImageAlbumData(new ImageAlbumData(mutableList, null, null, null));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void infiniCompile(Serializable creationData, Function1<? super String, Unit> compileCallBack) {
        CreationData creationData2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(compileCallBack, "compileCallBack");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("infiniCompile creationData ");
        sb.append(creationData);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        if ((creationData instanceof CreationData) && (creationData2 = (CreationData) creationData) != null) {
            Task.callInBackground(new ACallableS107S0200000_9(creationData2, compileCallBack, 4));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void removeVEFileDownloadListener(String url, VEFileDownloadListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = C542480L9f.LIZ.get(url);
        if (vEFileDownloadListenerWrapper != null) {
            synchronized (vEFileDownloadListenerWrapper.LIZLLL) {
                ((ArrayList) vEFileDownloadListenerWrapper.LIZLLL).remove(listener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean mergeImageAlbumData(BaseShortVideoContext from, BaseShortVideoContext to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (!(from instanceof VideoPublishEditModel) || !(to instanceof VideoPublishEditModel)) {
            return false;
        }
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) to;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) videoPublishEditModel.getImageAlbumData().getImageAlbumItems());
        for (ImageEditBean imageEditBean : ((VideoPublishEditModel) from).getImageAlbumData().getImageAlbumItems()) {
            Iterator it = mutableList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((ImageEditBean) it.next()).getOriginalImageInfo().getFilePath(), imageEditBean.getOriginalImageInfo().getFilePath())) {
                        break;
                    }
                } else {
                    mutableList.add(imageEditBean);
                    break;
                }
            }
        }
        videoPublishEditModel.setImageAlbumData(new ImageAlbumData(mutableList, null, null, null));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void sendMsgToEffect(Fragment fragment, FaceFeaturePickMessage msg) {
        Integer numValueOf;
        INLEMediaRuntime iNLEMediaRuntimeLJI;
        INLEMediaRuntime iNLEMediaRuntimeLJI2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMRecognizeSenseNLEModel iMRecognizeSenseNLEModelLIZ = C0K57.LIZ(fragment);
        if (iMRecognizeSenseNLEModelLIZ != null) {
            String str = iMRecognizeSenseNLEModelLIZ.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMessageToEffect, msg: ");
            sb.append(msg);
            sb.append(", nle:");
            NLEMediaSessionPublic nLEMediaSessionPublic = iMRecognizeSenseNLEModelLIZ.b;
            if (nLEMediaSessionPublic != null) {
                numValueOf = Integer.valueOf(nLEMediaSessionPublic.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog.i(str, StringBuilderCache.release(sb));
            if (IMProxy.get().getMessageService().LJI()) {
                NLEMediaSessionPublic nLEMediaSessionPublic2 = iMRecognizeSenseNLEModelLIZ.b;
                if (nLEMediaSessionPublic2 != null && (iNLEMediaRuntimeLJI2 = nLEMediaSessionPublic2.LJI()) != null) {
                    ((C1114520f03) iNLEMediaRuntimeLJI2).LJJIIZI(41, String.valueOf(Json.INSTANCE.toJson(msg)), 41, 0L, iMRecognizeSenseNLEModelLIZ.c);
                    return;
                }
                return;
            }
            NLEMediaSessionPublic nLEMediaSessionPublic3 = iMRecognizeSenseNLEModelLIZ.b;
            if (nLEMediaSessionPublic3 == null || (iNLEMediaRuntimeLJI = nLEMediaSessionPublic3.LJI()) == null) {
                return;
            }
            ((C1114520f03) iNLEMediaRuntimeLJI).LLFFF(41, String.valueOf(Json.INSTANCE.toJson(msg)));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void launchStoryRecordActivityNew(Context context, Intent intent, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        IMShootUtils.LIZ(context, intent, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startEditPageForAlbum(Activity activity, IMStartEditPageParam param, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        IMEditUtils.LIZ.LJII(activity, param, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startShootTogether(Activity activity, ShootTogetherEntryData entryData, Function1<? super STShootResult, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        IMShootTogetherUtil.LIZ(activity, entryData, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Observable<BlackAreaDetectResultWrapper> detectBlackArea(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Observable<BlackAreaDetectResultWrapper> observableCreate = Observable.create(new AOSubscribeS4S1210000_12(str, context, z, new Ref.BooleanRef(), 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final Future<String> LIZ(Context context, String str, C0GU1 c0gu1) {
        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
        ExecutorService executorService = (ExecutorService) C0L9S.LIZ().LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(executorService, "<get-executorService>(...)");
        Future<String> futureSubmit = executorService.submit(new ACallableS13S1300000_12(this, str, context, c0gu1, 3));
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
        return futureSubmit;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void avPerformanceLog(int i, String type, String info) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(info, "info");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        C0L9D.LIZ("unknown av perform log");
                        return;
                    } else {
                        AVPerformance.a.LJII(type, info, info);
                        return;
                    }
                }
                AVPerformance.a.end(type, info);
                return;
            }
            AVPerformance.a.step(type, info);
            return;
        }
        AVPerformance.a.start(type, info);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Observable<CanvasNewStyleConfig> getNewStyleEffectPath(final Context context, final CanvasNewStyleInputParam input, final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        if (StoryOptimizeSwitch.LJI()) {
            Observable<CanvasNewStyleConfig> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0L8Q
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<CanvasNewStyleConfig> resultEmitter) throws ExecutionException, InterruptedException {
                    String effectId;
                    Object objCreateFailure;
                    String str;
                    boolean z;
                    String str2;
                    Intrinsics.checkNotNullParameter(resultEmitter, "resultEmitter");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (TextUtils.isEmpty(input.getEffectId())) {
                        effectId = C634102Sq.LIZ();
                    } else {
                        effectId = input.getEffectId();
                        Intrinsics.checkNotNull(effectId);
                    }
                    Future<String> futureLIZ = this.LJIIIIZZ.get(effectId);
                    try {
                        Future<String> future = futureLIZ;
                        if (future != null && (str2 = future.get()) != null && str2.length() != 0 && C1898770zOy.LIZ(str2, false).exists()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        objCreateFailure = Boolean.valueOf(z);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.StoryServiceImpl$getNewStyleEffectPath$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Boolean bool = Boolean.FALSE;
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = bool;
                    }
                    boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
                    if (futureLIZ == null || (str = futureLIZ.get()) == null || str.length() == 0 || zBooleanValue) {
                        futureLIZ = this.LIZ(context, effectId, null);
                        this.LJIIIIZZ.put(effectId, futureLIZ);
                    }
                    CanvasNewStyleConfig canvasNewStyleConfig = new CanvasNewStyleConfig("", "", false, null, new CanvasNewStyleInputParam("", ""), 1.0f, 0.0f, 0, 0, UserPublishActiveness.INVALID_VALUE, 0, 0);
                    canvasNewStyleConfig.setCanvasNewStyleInputParam(input);
                    try {
                        StoryServiceImpl storyServiceImpl = this;
                        String str3 = futureLIZ.get();
                        Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                        CanvasNewStyleInputParam canvasNewStyleInputParam = input;
                        int i2 = i;
                        storyServiceImpl.getClass();
                        StoryServiceImpl.LJ(canvasNewStyleConfig, str3, canvasNewStyleInputParam, effectId, i2);
                        C530360KkJ c530360KkJ = C530360KkJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getNewStyleEffectPath use time=");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        C1G59.LIZJ(c530360KkJ, StringBuilderCache.release(sb));
                        resultEmitter.onNext(canvasNewStyleConfig);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.StoryServiceImpl$getNewStyleEffectPath$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    resultEmitter.onComplete();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        final Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Observable<CanvasNewStyleConfig> observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl$getCanvasNewStyleConfig$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<CanvasNewStyleConfig> resultEmitter) {
                final String effectId;
                Intrinsics.checkNotNullParameter(resultEmitter, "resultEmitter");
                final CanvasNewStyleConfig canvasNewStyleConfig = new CanvasNewStyleConfig("", "", false, null, new CanvasNewStyleInputParam("", ""), 1.0f, 0.0f, 0, 0, UserPublishActiveness.INVALID_VALUE, 0, 0);
                canvasNewStyleConfig.setCanvasNewStyleInputParam(input);
                if (TextUtils.isEmpty(input.getEffectId())) {
                    effectId = C634102Sq.LIZ();
                } else {
                    effectId = input.getEffectId();
                    Intrinsics.checkNotNull(effectId);
                }
                Observable observableCreate3 = Observable.create(new AOSubscribeS50S1200000_12(this, applicationContext, effectId, 1));
                final StoryServiceImpl storyServiceImpl = this;
                final CanvasNewStyleInputParam canvasNewStyleInputParam = input;
                final int i2 = i;
                observableCreate3.subscribe(new AConsumerS99S0100000_12((Function1) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl$getCanvasNewStyleConfig$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) throws JSONException {
                        String str2 = str;
                        StoryServiceImpl storyServiceImpl2 = storyServiceImpl;
                        CanvasNewStyleConfig canvasNewStyleConfig2 = canvasNewStyleConfig;
                        Intrinsics.checkNotNull(str2);
                        CanvasNewStyleInputParam canvasNewStyleInputParam2 = canvasNewStyleInputParam;
                        String str3 = effectId;
                        int i3 = i2;
                        storyServiceImpl2.getClass();
                        StoryServiceImpl.LJ(canvasNewStyleConfig2, str2, canvasNewStyleInputParam2, str3, i3);
                        resultEmitter.onNext(canvasNewStyleConfig);
                        resultEmitter.onComplete();
                        return Unit.INSTANCE;
                    }
                }, 92));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        return observableCreate2;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void openRingToneRecord(final Context context, final String outCreationId, final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(outCreationId, "outCreationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Creation creation = CreationDslKt.creation(new ALambdaS137S1100000_12(outCreationId, context, 81));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            IComposerService iComposerServiceComposerService = orNull.composerService();
            if (iComposerServiceComposerService != null) {
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0L9v
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "OpenRingTong.callback";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) throws Throwable {
                        Pair<List<String>, List<String>> result;
                        List<String> second;
                        String strRelease;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        if (Intrinsics.areEqual("crbt", str) && flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "EditorCompileAndClosePageFlowControl") && z && (iFlowResult instanceof EditorCompileFlowResult) && (result = ((EditorCompileFlowResult) iFlowResult).getResult()) != null && (second = result.getSecond()) != null && (strRelease = second.get(0)) != null) {
                            StoryServiceImpl storyServiceImpl = this.a;
                            Context context2 = context;
                            String creationId = outCreationId;
                            Function1<String, Unit> function1 = callback;
                            storyServiceImpl.getClass();
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(creationId, "creationId");
                            if (!C1898770zOy.LIZ(strRelease, true).exists()) {
                                if (StringsKt__StringsJVMKt.startsWith$default(strRelease, "content://", false, 2, null)) {
                                    try {
                                        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context2.getContentResolver(), Uri.parse(strRelease), new String[]{"_data"}, null, null, null);
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                                            try {
                                                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                                    String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data"));
                                                    Intrinsics.checkNotNull(string);
                                                    File fileLIZ = C1898770zOy.LIZ(string, true);
                                                    if (fileLIZ.exists()) {
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append(C427920GjT.LIZ(C2268221DjV.LIZ().LJLL().LJ(creationId).LIZ));
                                                        sb.append(DraftResourceType.INFINI_PREVIEW.getNameSpace());
                                                        String strRelease2 = StringBuilderCache.release(sb);
                                                        FileUtils.ensureDirExists(C1898770zOy.LIZ(strRelease2, false));
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append(strRelease2);
                                                        sb2.append(File.separator);
                                                        sb2.append(fileLIZ.getName());
                                                        strRelease = StringBuilderCache.release(sb2);
                                                        FileUtils.LJFF(string, strRelease);
                                                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                                                        if (strRelease == null) {
                                                            return;
                                                        }
                                                    }
                                                }
                                                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                                                return;
                                            } catch (Throwable th) {
                                                th = th;
                                                try {
                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.sto31", "getAbsolutePath", "java/lang/Throwable", ProfileManager.VERSION);
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    th = null;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.sto31", "getAbsolutePath", "java/lang/Exception", ProfileManager.VERSION);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append(".mp4");
                            String strRelease3 = StringBuilderCache.release(sb3);
                            FileHelper.LJIL(strRelease, strRelease3);
                            function1.invoke(strRelease3);
                        }
                    }
                });
            } else if (iComposerServiceComposerService == null) {
                return;
            }
            CameraComposer camera = creation.getCamera();
            Intrinsics.checkNotNull(camera);
            EditorComposer infiniEditor = creation.getInfiniEditor();
            Intrinsics.checkNotNull(infiniEditor);
            IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, (Activity) context, camera, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, CameraPositionConfigMaxFrameSize.DEFAULT, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Observable<Integer> directPublish(final FragmentActivity activity, final StoryPublishInfo publishInfo, final ISocialVideoEditGenerator generator) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(generator, "generator");
        Pair<Integer, Integer> pairCalculateScreenSize = calculateScreenSize(activity);
        publishInfo.setCanvasSize(pairCalculateScreenSize);
        String strLIZ = C500380Jd3.LIZ();
        getClass();
        final VideoEditGenerateInfo videoEditGenerateInfo = new VideoEditGenerateInfo();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.social.GenerateInfoFillFactory$fillDirectPublishGenerateInfo$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<VideoEditGenerateInfo> resultEmitter) {
                Intrinsics.checkNotNullParameter(resultEmitter, "resultEmitter");
                Observable observableLIZ = C0LL3.LIZ(generator, publishInfo, videoEditGenerateInfo);
                Observable observableLIZIZ = C545510LKw.LIZIZ(activity, generator, publishInfo);
                Observable observableLIZIZ2 = C0LL2.LIZIZ(activity, videoEditGenerateInfo, generator, publishInfo.getScreenSize());
                Observable<Music> music = generator.getMusic();
                final VideoEditGenerateInfo videoEditGenerateInfo2 = videoEditGenerateInfo;
                Observable.zip(observableLIZ, observableLIZIZ, observableLIZIZ2, music, new Function4() { // from class: X.0LL1
                    @Override // io.reactivex.functions.Function4
                    public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                        List<StickerItemModel> listSticker = (List) obj;
                        List<StickerItemModel> textSticker = (List) obj2;
                        List<StickerItemModel> challenge = (List) obj3;
                        Music music2 = (Music) obj4;
                        Intrinsics.checkNotNullParameter(listSticker, "listSticker");
                        Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                        Intrinsics.checkNotNullParameter(challenge, "challenge");
                        Intrinsics.checkNotNullParameter(music2, "music");
                        C0GHI c0ghi = C0GHI.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("generateProfileImageInfo: listSticker: ");
                        sb.append(listSticker);
                        sb.append(" ,\n textSticker: ");
                        sb.append(textSticker);
                        sb.append(" ,\n challenge: ");
                        sb.append(challenge);
                        sb.append(" ,\n music: ");
                        sb.append(music2);
                        C1G59.LIZLLL(c0ghi, "GenerateInfoFillFactory", StringBuilderCache.release(sb));
                        VideoEditGenerateInfo videoEditGenerateInfo3 = videoEditGenerateInfo2;
                        for (StickerItemModel stickerItemModel : listSticker) {
                            String str = stickerItemModel.path;
                            if (str != null && str.length() != 0) {
                                videoEditGenerateInfo3.addSticker(stickerItemModel);
                            }
                        }
                        VideoEditGenerateInfo videoEditGenerateInfo4 = videoEditGenerateInfo2;
                        for (StickerItemModel stickerItemModel2 : textSticker) {
                            String str2 = stickerItemModel2.path;
                            if (str2 != null && str2.length() != 0) {
                                videoEditGenerateInfo4.addSticker(stickerItemModel2);
                            }
                        }
                        VideoEditGenerateInfo videoEditGenerateInfo5 = videoEditGenerateInfo2;
                        for (StickerItemModel stickerItemModel3 : challenge) {
                            String str3 = stickerItemModel3.path;
                            if (str3 != null && str3.length() != 0) {
                                videoEditGenerateInfo5.addSticker(stickerItemModel3);
                            }
                        }
                        videoEditGenerateInfo2.addMusic(music2);
                        return videoEditGenerateInfo2;
                    }
                }).subscribeOn(Schedulers.newThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((ObservableEmitter) resultEmitter, (ObservableEmitter<ShelfCardInfo>) 833), 94), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12((ObservableEmitter) resultEmitter, (ObservableEmitter<VideoEditGenerateInfo>) videoEditGenerateInfo, (VideoEditGenerateInfo) 285), 94));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableCreate2 = Observable.create(new AOSubscribeS362S0200000_12(publishInfo, generator, 12));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        Observable<Integer> map = Observable.zip(observableCreate, observableCreate2, new BiFunction() { // from class: X.0LAd
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                VideoEditGenerateInfo generateInfo = (VideoEditGenerateInfo) obj;
                CanvasVideoData canvasVideoData = (CanvasVideoData) obj2;
                Intrinsics.checkNotNullParameter(generateInfo, "generateInfo");
                Intrinsics.checkNotNullParameter(canvasVideoData, "canvasVideoData");
                generateInfo.setCanvasVideoData(canvasVideoData);
                return generateInfo;
            }
        }).map(new AFunctionS445S0100000_12((Function1) new ALambdaS17S1400000_12(strLIZ, (String) generator, (ISocialVideoEditGenerator) publishInfo, (StoryPublishInfo) pairCalculateScreenSize, (Pair<Integer, Integer>) this, (StoryServiceImpl) 4), 34)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(activity, 838), 92)).doOnError(new AConsumerS99S0100000_12((Function1) AFLambdaS356S0000000_4.get$arr$(575), 92)).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(735), 34));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startEditActivity(final Activity activity, int i, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        CameraComponentModel cameraComponentModel = new CameraComponentModel();
        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
        shortVideoContext.LJJJJZI(C500380Jd3.LIZ());
        String stringExtra = intent.getStringExtra("key_im_entrance");
        if (stringExtra == null) {
            stringExtra = "chat_panel_album";
        }
        shortVideoContext.I = stringExtra;
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        editReportModel.setShootWay("im_album");
        editReportModel.setDraftId(0);
        editReportModel.setEnterFrom("im_album");
        shortVideoContext.b.j = C1FEZ.LIZ();
        shortVideoContext.b.d = C2268221DjV.LIZ().LJJJ().getVideoWidth();
        shortVideoContext.b.e = C2268221DjV.LIZ().LJJJ().getVideoHeight();
        ShortVideoSegments shortVideoSegments = new ShortVideoSegments();
        CameraComponentModel cameraComponentModel2 = shortVideoContext.b;
        cameraComponentModel2.g = shortVideoSegments;
        cameraComponentModel2.i = 0L;
        boolean zLIZIZ = C704590Rde.LIZIZ();
        shortVideoContext.b.f = zLIZIZ ? 1 : 0;
        cameraComponentModel.I = shortVideoContext.F;
        intent.putExtra("key_short_video_context", shortVideoContext);
        intent.putExtra("shoot_way", "im_album");
        if (1 == i) {
            new C0QLQ(activity) { // from class: X.0L9I
                public final Activity a;
                public ShortVideoContext b;
                public int c;
                public String d;
                public String e;

                @Override // X.C0QLQ
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.C0QLQ
                public final void quit() {
                }

                {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.a = activity;
                }

                @Override // X.C0QLQ
                public final void LIZ(Intent data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    List parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
                    if (parcelableArrayListExtra == null) {
                        parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Parcelable parcelableExtra = data.getParcelableExtra("key_short_video_context");
                    Intrinsics.checkNotNull(parcelableExtra);
                    this.b = (ShortVideoContext) parcelableExtra;
                    this.c = data.getIntExtra("key_im_enter_mode", 0);
                    this.d = data.getStringExtra("key_im_conversation_id");
                    this.e = data.getStringExtra("key_edit_starter");
                    String fileLocalUriPath = ((MediaModel) parcelableArrayListExtra.get(0)).getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    ShortVideoContext shortVideoContext2 = this.b;
                    ShortVideoContext shortVideoContext3 = null;
                    if (shortVideoContext2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext2 = null;
                    }
                    shortVideoContext2.getEditReportModel().setContentSource("upload");
                    ShortVideoContext shortVideoContext4 = this.b;
                    if (shortVideoContext4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext4 = null;
                    }
                    shortVideoContext4.getEditReportModel().setContentType(UGCMonitor.TYPE_PHOTO);
                    ShortVideoContext shortVideoContext5 = this.b;
                    if (shortVideoContext5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext5 = null;
                    }
                    String shootWay = shortVideoContext5.getEditReportModel().getShootWay();
                    if (shootWay != null && C701330RWe.LJJIJ(shootWay)) {
                        CreativeMonitorExperiment.LIZIZ(4, null, "onPhotoSelected isIMAlbumType");
                        Activity activity2 = this.a;
                        ShortVideoContext shortVideoContext6 = this.b;
                        if (shortVideoContext6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        } else {
                            shortVideoContext3 = shortVideoContext6;
                        }
                        IMEditUtils.LJI(activity2, fileLocalUriPath, shortVideoContext3, false, this.c, this.d, this.e);
                        return;
                    }
                    CreativeMonitorExperiment.LIZIZ(4, null, "onPhotoSelected is tools AlbumType");
                    Activity activity3 = this.a;
                    ShortVideoContext shortVideoContext7 = this.b;
                    if (shortVideoContext7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                    } else {
                        shortVideoContext3 = shortVideoContext7;
                    }
                    IMEditUtils.LJIIJ(activity3, fileLocalUriPath, shortVideoContext3, false);
                }
            }.LIZ(intent);
            return;
        }
        if (4 == i) {
            C701690RXo.LJ().LJI(null, false);
            new C0QLQ(activity) { // from class: X.0RWk
                public final Activity a;
                public ShortVideoContext b;
                public int c;
                public String d;
                public String e;

                @Override // X.C0QLQ
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.C0QLQ
                public final void quit() {
                }

                {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.a = activity;
                }

                @Override // X.C0QLQ
                public final void LIZ(Intent data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    List parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
                    if (parcelableArrayListExtra == null) {
                        parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Parcelable parcelableExtra = data.getParcelableExtra("key_short_video_context");
                    Intrinsics.checkNotNull(parcelableExtra);
                    this.b = (ShortVideoContext) parcelableExtra;
                    this.c = data.getIntExtra("key_im_enter_mode", 0);
                    this.d = data.getStringExtra("key_im_conversation_id");
                    this.e = data.getStringExtra("key_edit_starter");
                    InterfaceC678670Qcw interfaceC678670QcwLIZJ = C2268221DjV.LIZ().LIZJ();
                    interfaceC678670QcwLIZJ.LIZ();
                    int size = parcelableArrayListExtra.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        interfaceC678670QcwLIZJ.LJ((MediaModel) parcelableArrayListExtra.get(i2));
                    }
                    String fileLocalUriPath = ((MediaModel) parcelableArrayListExtra.get(0)).getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    ShortVideoContext shortVideoContext2 = this.b;
                    ShortVideoContext shortVideoContext3 = null;
                    if (shortVideoContext2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext2 = null;
                    }
                    shortVideoContext2.getEditReportModel().setContentSource("upload");
                    ShortVideoContext shortVideoContext4 = this.b;
                    if (shortVideoContext4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext4 = null;
                    }
                    shortVideoContext4.getEditReportModel().setContentType(UGCMonitor.TYPE_VIDEO);
                    Intent intent2 = new Intent();
                    ShortVideoContext shortVideoContext5 = this.b;
                    if (shortVideoContext5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext5 = null;
                    }
                    intent2.putExtra("from_music_detail", Intrinsics.areEqual("single_song", shortVideoContext5.getEditReportModel().getShootWay()));
                    ShortVideoContext shortVideoContext6 = this.b;
                    if (shortVideoContext6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext6 = null;
                    }
                    intent2.putExtra("creation_id", shortVideoContext6.F);
                    ShortVideoContext shortVideoContext7 = this.b;
                    if (shortVideoContext7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext7 = null;
                    }
                    intent2.putExtra("shoot_mode", shortVideoContext7.x2);
                    ShortVideoContext shortVideoContext8 = this.b;
                    if (shortVideoContext8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext8 = null;
                    }
                    C702680RaZ.LJIIIIZZ(intent2, shortVideoContext8.getEditReportModel());
                    ShortVideoContext shortVideoContext9 = this.b;
                    if (shortVideoContext9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext9 = null;
                    }
                    if (shortVideoContext9.getMusicPath() != null) {
                        ShortVideoContext shortVideoContext10 = this.b;
                        if (shortVideoContext10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                            shortVideoContext10 = null;
                        }
                        intent2.putExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, shortVideoContext10.getMusicPath());
                    }
                    if (C701580RXd.LIZ != null) {
                        EditChallengeModel editChallengeModel = new EditChallengeModel();
                        AVChallenge aVChallenge = C701580RXd.LIZ;
                        Intrinsics.checkNotNull(aVChallenge);
                        editChallengeModel.setChallengeFromChallengePage(aVChallenge);
                        C702560RaN.LJIJJ(intent2, editChallengeModel);
                    }
                    ShortVideoContext shortVideoContext11 = this.b;
                    if (shortVideoContext11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext11 = null;
                    }
                    intent2.putExtra("poi_data_in_tools_line", shortVideoContext11.Q);
                    ShortVideoContext shortVideoContext12 = this.b;
                    if (shortVideoContext12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext12 = null;
                    }
                    intent2.putExtra("micro_app_info", shortVideoContext12.k4);
                    ShortVideoContext shortVideoContext13 = this.b;
                    if (shortVideoContext13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext13 = null;
                    }
                    intent2.putExtra("send_to_user_head", (Serializable) shortVideoContext13.w4);
                    ShortVideoContext shortVideoContext14 = this.b;
                    if (shortVideoContext14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext14 = null;
                    }
                    intent2.putExtra("conversation_id", shortVideoContext14.t5);
                    ShortVideoContext shortVideoContext15 = this.b;
                    if (shortVideoContext15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext15 = null;
                    }
                    intent2.putExtra("to_user_id", shortVideoContext15.u5);
                    ShortVideoContext shortVideoContext16 = this.b;
                    if (shortVideoContext16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext16 = null;
                    }
                    intent2.putExtra("conversation_show_name", shortVideoContext16.v5);
                    ShortVideoContext shortVideoContext17 = this.b;
                    if (shortVideoContext17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext17 = null;
                    }
                    intent2.putExtra("red_packet_open_msg_id", shortVideoContext17.w5);
                    ShortVideoContext shortVideoContext18 = this.b;
                    if (shortVideoContext18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext18 = null;
                    }
                    intent2.putExtra("im_entrance", shortVideoContext18.I);
                    ShortVideoContext shortVideoContext19 = this.b;
                    if (shortVideoContext19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext19 = null;
                    }
                    intent2.putExtra("finish_activity", shortVideoContext19.f12354J);
                    ShortVideoContext shortVideoContext20 = this.b;
                    if (shortVideoContext20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext20 = null;
                    }
                    intent2.putExtra("is_need_share_complete", shortVideoContext20.K);
                    ShortVideoContext shortVideoContext21 = this.b;
                    if (shortVideoContext21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext21 = null;
                    }
                    intent2.putExtra("aid", shortVideoContext21.L);
                    ShortVideoContext shortVideoContext22 = this.b;
                    if (shortVideoContext22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext22 = null;
                    }
                    intent2.putExtra("reply_user_uid", shortVideoContext22.M);
                    ShortVideoContext shortVideoContext23 = this.b;
                    if (shortVideoContext23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext23 = null;
                    }
                    intent2.putExtra("reply_comment_id", shortVideoContext23.N);
                    ShortVideoContext shortVideoContext24 = this.b;
                    if (shortVideoContext24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext24 = null;
                    }
                    intent2.putExtra("no_show_daily", shortVideoContext24.y5);
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(this.a, Uri.parse(fileLocalUriPath));
                    ShortVideoContext shortVideoContext25 = this.b;
                    if (shortVideoContext25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext25 = null;
                    }
                    String shootWay = shortVideoContext25.getEditReportModel().getShootWay();
                    if (shootWay != null && C701330RWe.LJJIJ(shootWay)) {
                        CreativeMonitorExperiment.LIZIZ(4, null, "onLocalVideoSelected isIMAlbumType");
                        Activity activity2 = this.a;
                        ShortVideoContext shortVideoContext26 = this.b;
                        if (shortVideoContext26 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        } else {
                            shortVideoContext3 = shortVideoContext26;
                        }
                        IMEditUtils.LJI(activity2, strConvertUriToPath, shortVideoContext3, true, this.c, this.d, this.e);
                        return;
                    }
                    CreativeMonitorExperiment.LIZIZ(4, null, "onLocalVideoSelected is tools AlbumType");
                    Activity activity3 = this.a;
                    ShortVideoContext shortVideoContext27 = this.b;
                    if (shortVideoContext27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                    } else {
                        shortVideoContext3 = shortVideoContext27;
                    }
                    IMEditUtils.LJIIJ(activity3, strConvertUriToPath, shortVideoContext3, true);
                }
            }.LIZ(intent);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startEditActivity but mediaType=");
        sb.append(i);
        sb.append(" is not support");
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Observable<Integer> startSocialStoryPreview(FragmentActivity activity, final StoryPublishInfo publishInfo, final ISocialVideoEditGenerator generator) {
        String animPath;
        CanvasNewStyleConfig canvasNewStyleConfig;
        float fFloatValue;
        float canvasScale;
        float f;
        Pair<Float, Float> pair;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(generator, "generator");
        Pair<Integer, Integer> pairCalculateScreenSize = calculateScreenSize(activity);
        publishInfo.setScreenSize(pairCalculateScreenSize);
        if (publishInfo.getAutoScale()) {
            Pair<Integer, Integer> canvasSize = publishInfo.getCanvasSize();
            Intrinsics.checkNotNullParameter(canvasSize, "canvasSize");
            if (canvasSize.getFirst().floatValue() / canvasSize.getSecond().intValue() > 1.2f) {
                f = 0.58f;
            } else {
                f = 0.48f;
            }
            publishInfo.setCanvasScale(f);
            Pair<Integer, Integer> canvasSize2 = publishInfo.getCanvasSize();
            Intrinsics.checkNotNullParameter(canvasSize2, "canvasSize");
            if (canvasSize2.getFirst().floatValue() / canvasSize2.getSecond().intValue() > 1.2f) {
                pair = TuplesKt.to(Float.valueOf(0.24f), Float.valueOf(0.8f));
            } else {
                pair = TuplesKt.to(Float.valueOf(0.2f), Float.valueOf(0.65f));
            }
            publishInfo.setCanvasScaleRange(pair);
        }
        CanvasNewStyleConfig canvasNewStyleConfig2 = publishInfo.getCanvasNewStyleConfig();
        if (canvasNewStyleConfig2 != null && (animPath = canvasNewStyleConfig2.getAnimPath()) != null && StringUtilsKt.isNonNullOrEmpty(animPath) && (canvasNewStyleConfig = publishInfo.getCanvasNewStyleConfig()) != null) {
            publishInfo.setCanvasScale(publishInfo.getCanvasScale() * canvasNewStyleConfig.getScaleMagnifyFactor());
            int iIntValue = pairCalculateScreenSize.getSecond().intValue();
            int iIntValue2 = pairCalculateScreenSize.getFirst().intValue();
            if (publishInfo.getCanvasSize().getFirst().intValue() > publishInfo.getCanvasSize().getSecond().intValue()) {
                fFloatValue = (publishInfo.getCanvasSize().getSecond().floatValue() * 1.0f) / ((publishInfo.getCanvasSize().getFirst().floatValue() * 1.0f) / iIntValue2);
                canvasScale = publishInfo.getCanvasScale();
            } else {
                fFloatValue = iIntValue;
                canvasScale = publishInfo.getCanvasScale();
            }
            canvasNewStyleConfig.setVideoRectTopPixel((iIntValue - ((int) (fFloatValue * canvasScale))) / 2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canvasScale=");
            sb.append(publishInfo.getCanvasScale());
            sb.append(",scaleMagnifyFactor=");
            sb.append(canvasNewStyleConfig.getScaleMagnifyFactor());
            sb.append(", videoRectTopPixel=");
            sb.append(canvasNewStyleConfig.getVideoRectTopPixel());
            C0L9D.LIZ(StringBuilderCache.release(sb));
        }
        IllegalAccessException illegalAccessException = new IllegalAccessException("musicShareToStory");
        getClass();
        final VideoEditGenerateInfo videoEditGenerateInfo = new VideoEditGenerateInfo();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.social.GenerateInfoFillFactory$fillGenerateInfo$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<VideoEditGenerateInfo> resultEmitter) {
                Intrinsics.checkNotNullParameter(resultEmitter, "resultEmitter");
                Observable observableLIZ = C0LL3.LIZ(generator, publishInfo, videoEditGenerateInfo);
                Observable observableLIZJ = C545510LKw.LIZJ(generator, publishInfo);
                Observable observableLIZ2 = C545520LKx.LIZ(generator, publishInfo);
                Observable observableLIZ3 = C0LL2.LIZ(generator, publishInfo);
                Observable<Music> music = generator.getMusic();
                final VideoEditGenerateInfo videoEditGenerateInfo2 = videoEditGenerateInfo;
                Observable.zip(observableLIZ, observableLIZJ, observableLIZ2, observableLIZ3, music, new Function5() { // from class: X.0LL0
                    @Override // io.reactivex.functions.Function5
                    public final Object apply(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                        List listSticker = (List) obj;
                        List textSticker = (List) obj2;
                        List customStickers = (List) obj3;
                        List challenge = (List) obj4;
                        Music music2 = (Music) obj5;
                        Intrinsics.checkNotNullParameter(listSticker, "listSticker");
                        Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                        Intrinsics.checkNotNullParameter(customStickers, "customStickers");
                        Intrinsics.checkNotNullParameter(challenge, "challenge");
                        Intrinsics.checkNotNullParameter(music2, "music");
                        C0GHI c0ghi = C0GHI.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("generateProfileImageInfo: listSticker: ");
                        sb2.append(listSticker);
                        sb2.append(" ,\n textSticker: ");
                        sb2.append(textSticker);
                        sb2.append(" ,\n challenge: ");
                        sb2.append(challenge);
                        sb2.append(" ,\n music: ");
                        sb2.append(music2);
                        C1G59.LIZLLL(c0ghi, "GenerateInfoFillFactory", StringBuilderCache.release(sb2));
                        VideoEditGenerateInfo videoEditGenerateInfo3 = videoEditGenerateInfo2;
                        Iterator it = listSticker.iterator();
                        while (it.hasNext()) {
                            videoEditGenerateInfo3.addSticker((StickerItemModel) it.next());
                        }
                        VideoEditGenerateInfo videoEditGenerateInfo4 = videoEditGenerateInfo2;
                        Iterator it2 = textSticker.iterator();
                        while (it2.hasNext()) {
                            videoEditGenerateInfo4.addSticker((StickerItemModel) it2.next());
                        }
                        VideoEditGenerateInfo videoEditGenerateInfo5 = videoEditGenerateInfo2;
                        Iterator it3 = customStickers.iterator();
                        while (it3.hasNext()) {
                            videoEditGenerateInfo5.addSticker((StickerItemModel) it3.next());
                        }
                        VideoEditGenerateInfo videoEditGenerateInfo6 = videoEditGenerateInfo2;
                        Iterator it4 = challenge.iterator();
                        while (it4.hasNext()) {
                            videoEditGenerateInfo6.addChallenge(IChallengeCenter.Type.STICKER, IChallengeCenter.Status.EDIT, (AVChallenge) it4.next());
                        }
                        if (music2.getId() > 0) {
                            videoEditGenerateInfo2.addMusic(music2);
                        }
                        return videoEditGenerateInfo2;
                    }
                }).subscribeOn(Schedulers.newThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((ObservableEmitter) resultEmitter, (ObservableEmitter<ShelfCardInfo>) 834), 94), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12((ObservableEmitter) resultEmitter, (ObservableEmitter<VideoEditGenerateInfo>) videoEditGenerateInfo, (VideoEditGenerateInfo) 286), 94));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableCreate2 = Observable.create(new AOSubscribeS362S0200000_12(publishInfo, generator, 12));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        Observable<Integer> map = Observable.zip(observableCreate, observableCreate2, new BiFunction() { // from class: X.0LAe
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                VideoEditGenerateInfo generateInfo = (VideoEditGenerateInfo) obj;
                CanvasVideoData canvasVideoData = (CanvasVideoData) obj2;
                Intrinsics.checkNotNullParameter(generateInfo, "generateInfo");
                Intrinsics.checkNotNullParameter(canvasVideoData, "canvasVideoData");
                generateInfo.setCanvasVideoData(canvasVideoData);
                return generateInfo;
            }
        }).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(this, 842), 34)).map(new AFunctionS445S0100000_12((Function1) new ALambdaS235S0300000_12(publishInfo, (StoryPublishInfo) generator, (ISocialVideoEditGenerator) pairCalculateScreenSize, (Pair<Integer, Integer>) 78), 34)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(activity, illegalAccessException, 290), 92)).doOnError(new AConsumerS99S0100000_12((Function1) AFLambdaS356S0000000_4.get$arr$(576), 92)).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(742), 34));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final String saveSystemAlbumFile(String str, String str2, boolean z, String str3) {
        return C1893040zFj.LJFF(18, str, str2, z, false, str3);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final boolean createFileDownloader(String url, String str, long j, long j2) {
        String str2;
        Intrinsics.checkNotNullParameter(url, "url");
        C542480L9f.LIZIZ = AFLambdaS365S0000000_12.get$arr$(734);
        LJIIL = C1FEY.LJIJJLI;
        File file = new File(LJIIL);
        if ((!file.exists() && !file.mkdirs()) || (str2 = LJIIL) == null) {
            return false;
        }
        C542480L9f.LIZJ = new C542500L9h();
        return C542480L9f.LIZ(j, j2, url, str2, str);
    }

    public static void LIZIZ(final Effect effect, C0GU1 c0gu1, final ObservableEmitter observableEmitter, final C0L9M c0l9m) {
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        if (!c0gu1.LJIJJ(effect)) {
            c0gu1.LJJJLZIJ(effect, new IFetchEffectListener() { // from class: X.0L9H
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    C0L9D.LIZ("onStart");
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("andy-mao-trace download zip use time=");
                    sb.append(System.currentTimeMillis() - longRef.element);
                    C0L9D.LIZ(StringBuilderCache.release(sb));
                    C0L9M c0l9m2 = c0l9m;
                    C0L9T c0l9t = c0l9m2.LIZLLL;
                    Effect effect3 = effect;
                    synchronized (c0l9t) {
                        c0l9m2.LIZIZ = 2;
                        c0l9m2.LIZJ = effect3.getUnzipPath();
                        c0l9m2.LIZLLL.notifyAll();
                    }
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(2, "stream-edit-new-style", "end");
                    observableEmitter.onNext(effect.getUnzipPath());
                    observableEmitter.onComplete();
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C0L9D.LIZ("download effect zip failed");
                    C0L9M c0l9m2 = c0l9m;
                    synchronized (c0l9m2.LIZLLL) {
                        c0l9m2.LIZIZ = 3;
                        c0l9m2.LIZLLL.notifyAll();
                    }
                    observableEmitter.onNext("");
                    observableEmitter.onComplete();
                }
            });
            return;
        }
        synchronized (c0l9m.LIZLLL) {
            c0l9m.LIZIZ = 2;
            c0l9m.LIZJ = effect.getUnzipPath();
            c0l9m.LIZLLL.notifyAll();
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(2, "stream-edit-new-style", "end");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("andy-mao-trace useExists Zip use time=");
        sb.append(System.currentTimeMillis() - longRef.element);
        C0L9D.LIZ(StringBuilderCache.release(sb));
        observableEmitter.onNext(effect.getUnzipPath());
        observableEmitter.onComplete();
    }

    public final void LIZJ(long j, EffectChannelResponse effectChannelResponse, String str, ObservableEmitter<String> observableEmitter, C0L9M c0l9m) {
        List<Effect> allCategoryEffects;
        Object obj = null;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(2, "net-req", "end");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("andy-mao-trace fetchEffect use time=");
        sb.append(System.currentTimeMillis() - j);
        C0L9D.LIZ(StringBuilderCache.release(sb));
        if (effectChannelResponse != null && (allCategoryEffects = effectChannelResponse.getAllCategoryEffects()) != null) {
            Iterator<T> it = allCategoryEffects.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Effect) next).getEffectId(), str)) {
                    obj = next;
                    break;
                }
            }
            Effect effect = (Effect) obj;
            if (effect != null && this.LJFF != null) {
                C0GU1 c0gu1 = this.LJFF;
                Intrinsics.checkNotNull(c0gu1);
                LIZIZ(effect, c0gu1, observableEmitter, c0l9m);
                return;
            }
        }
        synchronized (c0l9m.LIZLLL) {
            c0l9m.LIZIZ = 3;
            c0l9m.LIZLLL.notifyAll();
        }
        C0L9D.LIZ("getEffectUnzipPath not handled");
        observableEmitter.onNext("");
        observableEmitter.onComplete();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startInteractWithEffect(Fragment fragment, String imagePath, SurfaceView surfaceView, String effectPath, InterfaceC497750JXe interfaceC497750JXe) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        IMRecognizeSenseNLEModel iMRecognizeSenseNLEModelLIZ = C0K57.LIZ(fragment);
        if (iMRecognizeSenseNLEModelLIZ != null) {
            if (iMRecognizeSenseNLEModelLIZ.b != null) {
                iMRecognizeSenseNLEModelLIZ.Yk1();
            }
            try {
                NLE.LIZ.LIZIZ(false);
                C1766520vxf.LIZ.LIZ();
                NLE.LIZLLL(LogLevel.LEVEL_VERBOSE);
                NLE.LJ(new NLELoggerListener() { // from class: X.0L9s
                    @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
                    public final void onLog(LogLevel logLevel, String str) {
                        if (logLevel != null) {
                            int[] iArr = C1097780eZ3.LIZ;
                            logLevel.ordinal();
                        }
                    }
                });
                iMRecognizeSenseNLEModelLIZ.Zk1(imagePath, surfaceView, effectPath, interfaceC497750JXe);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.nl.imr1", "strunl", "java/lang/Exception", ProfileManager.VERSION);
                String str = iMRecognizeSenseNLEModelLIZ.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start nle error : ");
                sb.append(e);
                IMLog.e(str, StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startMusicStare(final Activity activity, final MusicModel musicModel, final String musicFile, final String enterFrom, final Function1<? super Boolean, Unit> whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        if ((EnterInfiniSafeSwitch.LIZ() & 1024) != 0) {
            startMusicStareCompose(activity, musicModel, enterFrom, new Bundle(), false, whenReadyGoNext);
        } else {
            Intrinsics.checkNotNullParameter(this, "storyService");
            AVFrescoHelper.loadBitmapSynchronized(musicModel.convertToMusic().getCoverLarge(), 340, 340, new Consumer() { // from class: X.0KJo
                public final /* synthetic */ String LJI = "";

                /* JADX WARN: Type inference failed for: r7v1, types: [T, android.graphics.Bitmap] */
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    ?? r7 = (T) ((Bitmap) obj);
                    if (r7 == 0) {
                        whenReadyGoNext.invoke(Boolean.FALSE);
                        return;
                    }
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = r7;
                    final String strLIZ = C500380Jd3.LIZ();
                    String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(strLIZ, DraftResourceType.CANVAS);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZIZ);
                    sb.append("origin_");
                    sb.append(jCurrentTimeMillis);
                    sb.append("_share_music_bg.png");
                    final String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZIZ);
                    sb2.append("origin_");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append("_share_music_crop_bg.png");
                    final String strRelease2 = StringBuilderCache.release(sb2);
                    Task taskCallInBackground = Task.callInBackground(new ACallableS1S2400000_12(r7, objectRef2, objectRef, musicModel, strRelease, strRelease2, 0));
                    final MusicModel musicModel2 = musicModel;
                    final IStoryService iStoryService = this;
                    final Context context = activity;
                    final String str = musicFile;
                    final String str2 = enterFrom;
                    final String str3 = this.LJI;
                    final Function1<Boolean, Unit> function1 = whenReadyGoNext;
                    taskCallInBackground.continueWithTask(new Continuation() { // from class: X.0L92
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            String str4 = (String) task.getResult();
                            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(60000, RangesKt___RangesKt.coerceAtLeast(5000, musicModel2.getDuration()));
                            StoryPublishInfo.Companion companion = StoryPublishInfo.Companion;
                            Bitmap bitmap = objectRef.element;
                            Intrinsics.checkNotNull(bitmap);
                            String str5 = "";
                            StoryPublishInfo storyPublishInfoCreate = companion.create(bitmap, "", strRelease2);
                            String str6 = strLIZ;
                            String str7 = strRelease;
                            String str8 = str3;
                            storyPublishInfoCreate.setCreationId(str6);
                            storyPublishInfoCreate.setVideoDuration(iCoerceAtMost);
                            storyPublishInfoCreate.setExtraUploadFrames(CollectionsKt__CollectionsJVMKt.listOf(str7));
                            storyPublishInfoCreate.setCanvasGesture(new CanvasGesture(false, true, true, true, 2));
                            storyPublishInfoCreate.setMusicPublishFrom(str8);
                            if (musicModel2.getMusic() instanceof MDMusic) {
                                storyPublishInfoCreate.setGroupType("music");
                                str5 = "others_share";
                            }
                            IStoryService iStoryService2 = iStoryService;
                            FragmentActivity fragmentActivity = (FragmentActivity) context;
                            Intrinsics.checkNotNull(fragmentActivity);
                            Observable<Integer> observableStartSocialStoryPreview = iStoryService2.startSocialStoryPreview(fragmentActivity, storyPublishInfoCreate, new MusicVideoEditGenerator(context, str, musicModel2, strRelease, str2, iCoerceAtMost, str5, storyPublishInfoCreate, str4));
                            final Function1<Boolean, Unit> function12 = function1;
                            observableStartSocialStoryPreview.subscribe(new AConsumerS99S0100000_12((Function1) new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.social.music.MusicShareStoryHelperKt$startShareMusic$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                    function12.invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }
                            }, 95), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(783), 95));
                            return null;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                }
            });
        }
    }

    public static void LJ(CanvasNewStyleConfig canvasNewStyleConfig, String str, CanvasNewStyleInputParam canvasNewStyleInputParam, String str2, int i) throws JSONException {
        Pair pair;
        StyleItem styleItem;
        int iIntValue;
        canvasNewStyleConfig.setAnimPath(str);
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            String effectStyleIndex = canvasNewStyleInputParam.getEffectStyleIndex();
            StyleItem[] styleItemArr = C0L94.LIZ;
            boolean zContains = false;
            if (TextUtils.isEmpty(effectStyleIndex)) {
                pair = new Pair(0, styleItemArr);
            } else {
                try {
                    styleItem = (StyleItem) GsonUtil.fromJson(effectStyleIndex, StyleItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.sto31", "gstyconar", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (styleItem != null) {
                    int length = styleItemArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        if (!Intrinsics.areEqual(styleItemArr[i2].getIType(), styleItem.getIType())) {
                            i2++;
                        } else if (i2 >= 0) {
                            pair = new Pair(Integer.valueOf(i2), styleItemArr);
                        }
                    }
                    pair = new Pair(0, styleItemArr);
                } else {
                    pair = new Pair(0, styleItemArr);
                }
            }
            StyleItem[] styleItemArr2 = (StyleItem[]) pair.getSecond();
            int iLIZ = C0L9N.LIZ(canvasNewStyleInputParam.getUserName(), canvasNewStyleInputParam.getAwMeTitle(), ((Number) pair.getFirst()).intValue() - 1, (StyleItem[]) pair.getSecond());
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            if (iLIZ > -1 && iLIZ < styleItemArr2.length) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success get style ");
                sb.append(iLIZ);
                sb.append(' ');
                sb.append(styleItemArr2[iLIZ]);
                C0L9D.LIZ(StringBuilderCache.release(sb));
                Integer iType = styleItemArr2[iLIZ].getIType();
                if (iType != null) {
                    iIntValue = iType.intValue();
                } else {
                    iIntValue = 1;
                }
                Integer[] needParams = styleItemArr2[iLIZ].getNeedParams();
                if (needParams != null) {
                    zContains = ArraysKt___ArraysKt.contains((int[]) needParams, 2);
                }
                canvasNewStyleConfig.setStyleHasTitle(zContains);
                canvasNewStyleConfig.setCurrentStyleIndex(iLIZ);
                canvasNewStyleConfig.setEffectId(str2);
                if (!ABManager.getInstance().getBooleanValue(true, "creation_delete_share_story_styles_array", 31744, true)) {
                    String awMeTitle = canvasNewStyleInputParam.getAwMeTitle();
                    String userName = canvasNewStyleInputParam.getUserName();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("authorName", userName);
                    jSONObject.put("iType", iIntValue);
                    jSONObject.put("titleInfo", awMeTitle);
                    jSONObject.put("workShowType", i);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                }
                canvasNewStyleConfig.setAnimationJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                canvasNewStyleConfig.setScaleMagnifyFactor(ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIL());
                return;
            }
            canvasNewStyleConfig.setAnimPath("");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init style error nextStyle is ");
            sb2.append(iLIZ);
            sb2.append(", styleConfigArray=");
            sb2.append(styleItemArr2);
            C0L9D.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        C0L9D.LIZ("effectPath is null");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Observable<Pair<Integer, Integer>> calculateBackgroundColor(String videoPath, int i, int i2, String coverUrl, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, C2226908hE c2226908hE) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Observable<Pair<Integer, Integer>> observableSubscribeOn = Observable.create(new AOSubscribeS30S1300000_12(coverUrl, c2226908hE, this, blackAreaDetectResultWrapper, 1)).subscribeOn(Schedulers.newThread());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startMusicStareCompose(Activity activity, MusicModel musicModel, String enterFrom, Bundle bundle, boolean z, Function1<? super Boolean, Unit> whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        if (C432070GqA.LIZ()) {
            C519730KJs.LIZIZ(null, activity, musicModel, enterFrom, null, z, new ALambdaS232S0300000_9((Function1) whenReadyGoNext, (Function1<? super Boolean, Unit>) activity, (Activity) bundle, (Bundle) 48));
        } else {
            C519730KJs.LIZ(null, activity, musicModel, enterFrom, null, z, new ALambdaS235S0300000_12((Function1) whenReadyGoNext, (Function1<? super Boolean, Unit>) activity, (Activity) bundle, (Bundle) 73));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final InterfaceC20723815wP createDownloadDialog(Context context, List<C756090TeW> data, C756090TeW c756090TeW, C05WL titleInfo, Function1<? super C756090TeW, Unit> onItemClickListener, Function0<Unit> onCancelClickListener, Function0<Unit> onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(titleInfo, "titleInfo");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onCancelClickListener, "onCancelClickListener");
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        return new DMTBottomListDialog(context, data, c756090TeW, titleInfo, onItemClickListener, onCancelClickListener, onDismissListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startMusicStareComposeNew(Activity activity, MusicModel musicModel, String enterFrom, Bundle bundle, boolean z, Function1<? super Creation, Unit> openPlatformAddStickers, Function1<? super Boolean, Unit> whenReadyGoNext) {
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(openPlatformAddStickers, "openPlatformAddStickers");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        if (bundle != null) {
            string = bundle.getString("op_music_share_info_model");
        } else {
            string = null;
        }
        C519730KJs.LIZIZ(openPlatformAddStickers, activity, musicModel, enterFrom, string, z, new ALambdaS232S0300000_9((Function1) whenReadyGoNext, (Function1<? super Boolean, Unit>) activity, (Activity) bundle, (Bundle) 49));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void startMusicStareCompose(Activity activity, MusicModel musicModel, String enterFrom, Bundle bundle, boolean z, Function1<? super VideoComposer, Unit> openPlatformAddStickers, Function1<? super Boolean, Unit> whenReadyGoNext) {
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(openPlatformAddStickers, "openPlatformAddStickers");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        if (bundle != null) {
            string = bundle.getString("op_music_share_info_model");
        } else {
            string = null;
        }
        C519730KJs.LIZ(openPlatformAddStickers, activity, musicModel, enterFrom, string, z, new ALambdaS235S0300000_12((Function1) whenReadyGoNext, (Function1<? super Boolean, Unit>) activity, (Activity) bundle, (Bundle) 74));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void convertImgToMp4(Context context, LifecycleOwner lifecycleOwner, String imgPath, String str, long j, final String mp4Path, final IStoryService.OnMuxImgToMp4Callback onMuxImgToMp4Callback) throws NoSuchMethodException, SecurityException {
        int width;
        int height;
        CanvasExtra extra;
        CanvasExtra extra2;
        CanvasExtra extra3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(mp4Path, "mp4Path");
        VESDK.init(context.getApplicationContext(), new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()), "asve").getAbsolutePath());
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imgPath, options);
        int i = options.outHeight;
        if (i <= 0) {
            i = 1920;
        }
        int i2 = options.outWidth;
        if (i2 <= 0) {
            i2 = 1080;
        }
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        videoPublishEditModel.setMusicPath(str);
        videoPublishEditModel.musicVolume = 1.0f;
        EditMusicModel editMusicModel = new EditMusicModel();
        editMusicModel.setMusicPath(str);
        videoPublishEditModel.setEditMusicModel(editMusicModel);
        videoPublishEditModel.canvasVideoData = new CanvasVideoData(CollectionsKt__CollectionsJVMKt.listOf(new CanvasSegment(imgPath, 0L, j)), null, new CanvasExtra(0, 2, i2, i, (int) j, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null), null, false, null);
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        int duration = 0;
        if (canvasVideoData != null && (extra3 = canvasVideoData.getExtra()) != null) {
            width = extra3.getWidth();
        } else {
            width = 0;
        }
        CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData2 != null && (extra2 = canvasVideoData2.getExtra()) != null) {
            height = extra2.getHeight();
        } else {
            height = 0;
        }
        CanvasVideoData canvasVideoData3 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData3 != null && (extra = canvasVideoData3.getExtra()) != null) {
            duration = extra.getDuration();
        }
        videoPublishEditModel.setPreviewInfo(new C701970RYq(i2, i, 12).LIZ(new EditVideoSegment("", null, new VideoFileInfo(width, height, duration, 30, 0, -1, -1, -1, 30, false, 0, 0))));
        videoPublishEditModel.mOutputFile = C749730TMi.LIZ(videoPublishEditModel).NR().getPath();
        videoPublishEditModel.setVideoEditorType(11);
        videoPublishEditModel.mVideoCanvasWidth = i2;
        videoPublishEditModel.mVideoCanvasHeight = i;
        new SaveVideoToLocalPublishEntrance((FragmentActivity) context, new Bundle(), videoPublishEditModel, null, new SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener() { // from class: X.0Jdu
            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final boolean needCopyFile() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final boolean needSendDownloadMobEvent() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final boolean needWaterMask() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final void onProgress(int i3) {
                IStoryService.OnMuxImgToMp4Callback onMuxImgToMp4Callback2 = onMuxImgToMp4Callback;
                if (onMuxImgToMp4Callback2 != null) {
                    onMuxImgToMp4Callback2.onProgress(i3);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener
            public final void onCompileComplete(File file) {
                String absolutePath;
                if (file != null) {
                    absolutePath = file.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                FileUtils.LJFF(absolutePath, mp4Path);
                IStoryService.OnMuxImgToMp4Callback onMuxImgToMp4Callback2 = onMuxImgToMp4Callback;
                if (onMuxImgToMp4Callback2 != null) {
                    onMuxImgToMp4Callback2.onFinish(true, 0, null);
                }
            }
        }).realPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void convertSingleLivePhotoToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, List<String> resPath, Music music, boolean z, boolean z2, String str, Function1<? super File, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        new SingleLiveToMp4Convertor(activity, lifecycleOwner, resPath, music, z, str, function1).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final Object downloadVideoWithDownloader(String str, final String str2, int i, final String str3, final Function1<? super Integer, Unit> function1, final Function2<? super Integer, ? super String, Unit> function2, DownloadCustomConfig downloadCustomConfig, kotlin.coroutines.Continuation<? super DownloadResultParams> continuation) {
        String localPath;
        Pair<String, String> pairLIZ;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        IDownloadVideoService iDownloadVideoServiceDownloadVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).downloadVideoService();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str) && (localPath = iDownloadVideoServiceDownloadVideoService.getLocalPath(str)) != null && localPath.length() != 0) {
            if (ToolsOpenAbilityFixCopyFile.LIZ()) {
                String strSubstring = localPath.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) localPath, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                pairLIZ = TuplesKt.to(localPath, strSubstring);
            } else {
                pairLIZ = C534210KqW.LIZ(localPath);
            }
            String first = pairLIZ.getFirst();
            LIZLLL(this, 0, 1, System.currentTimeMillis() - jCurrentTimeMillis, "", "", str3, pairLIZ.getSecond(), 64);
            if (function2 != null) {
                function2.invoke(Boxing.boxInt(0), null);
            }
            DownloadResultParams downloadResultParams = new DownloadResultParams(first, "", (int) (System.currentTimeMillis() - jCurrentTimeMillis), 1);
            Result.m1866constructorimpl(downloadResultParams);
            safeContinuation.resumeWith(downloadResultParams);
        } else {
            iDownloadVideoServiceDownloadVideoService.startDownload(str, str2, new DownloadVideoListener() { // from class: X.0KqV
                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onCancel() {
                    StoryServiceImpl.LIZLLL(this, 1, 0, System.currentTimeMillis() - jCurrentTimeMillis, str2, "user cancel", str3, null, 192);
                    Function2<Integer, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(1, "cancel");
                    }
                    kotlin.coroutines.Continuation<DownloadResultParams> continuation2 = safeContinuation;
                    DownloadResultParams downloadResultParams2 = new DownloadResultParams(null, "user canceled", (int) (System.currentTimeMillis() - jCurrentTimeMillis), 0);
                    Result.m1866constructorimpl(downloadResultParams2);
                    continuation2.resumeWith(downloadResultParams2);
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onProgress(int i2) {
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(i2));
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onError(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    StoryServiceImpl.LIZLLL(this, 1, 0, System.currentTimeMillis() - jCurrentTimeMillis, str2, errorMsg, str3, null, 192);
                    Function2<Integer, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(1, errorMsg);
                    }
                    kotlin.coroutines.Continuation<DownloadResultParams> continuation2 = safeContinuation;
                    DownloadResultParams downloadResultParams2 = new DownloadResultParams(null, errorMsg, (int) (System.currentTimeMillis() - jCurrentTimeMillis), 0);
                    Result.m1866constructorimpl(downloadResultParams2);
                    continuation2.resumeWith(downloadResultParams2);
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onSuccess(String localPath2) {
                    Pair<String, String> pairLIZ2;
                    Intrinsics.checkNotNullParameter(localPath2, "localPath");
                    long length = new File(localPath2).length();
                    String str4 = null;
                    if (length == 0) {
                        StoryServiceImpl.LIZLLL(this, 1, 0, System.currentTimeMillis() - jCurrentTimeMillis, str2, "path length = 0", str3, null, 192);
                        Function2<Integer, String, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(1, "file is empty");
                        }
                        kotlin.coroutines.Continuation<DownloadResultParams> continuation2 = safeContinuation;
                        DownloadResultParams downloadResultParams2 = new DownloadResultParams(null, "file length is null", (int) (System.currentTimeMillis() - jCurrentTimeMillis), 0);
                        Result.m1866constructorimpl(downloadResultParams2);
                        continuation2.resumeWith(downloadResultParams2);
                        return;
                    }
                    if (ToolsOpenAbilityFixCopyFile.LIZ()) {
                        str4 = null;
                        String strSubstring2 = localPath2.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) localPath2, ".", 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        pairLIZ2 = TuplesKt.to(localPath2, strSubstring2);
                    } else {
                        pairLIZ2 = C534210KqW.LIZ(localPath2);
                    }
                    String first2 = pairLIZ2.getFirst();
                    String second = pairLIZ2.getSecond();
                    StoryServiceImpl storyServiceImpl = this;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    String str5 = str2;
                    String str6 = str3;
                    Long lValueOf = Long.valueOf(length);
                    storyServiceImpl.getClass();
                    CreativeMonitorExperiment.LJII("tool_performance_resource_download", new StoryServiceImpl$mobResourceDownload$1(jCurrentTimeMillis2, 0, 0, str5, "", str6, lValueOf, second));
                    Function2<Integer, String, Unit> function23 = function2;
                    if (function23 != null) {
                        function23.invoke(0, str4);
                    }
                    kotlin.coroutines.Continuation<DownloadResultParams> continuation3 = safeContinuation;
                    DownloadResultParams downloadResultParams3 = new DownloadResultParams(first2, "", (int) (System.currentTimeMillis() - jCurrentTimeMillis), 0);
                    Result.m1866constructorimpl(downloadResultParams3);
                    continuation3.resumeWith(downloadResultParams3);
                }
            }, new DownloadMonitorData(true, false, i), downloadCustomConfig);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static void LIZLLL(StoryServiceImpl storyServiceImpl, int i, int i2, long j, String str, String str2, String str3, String str4, int i3) {
        String str5 = str4;
        if ((i3 & 128) != 0) {
            str5 = null;
        }
        storyServiceImpl.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new StoryServiceImpl$mobResourceDownload$1(j, i, i2, str, str2, str3, null, str5));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void convertImgListToMp4(Activity activity, LifecycleOwner lifecycleOwner, final List<String> imgPath, final String str, boolean z, final boolean z2, String str2, final boolean z3, Function1<? super File, Unit> function1) {
        boolean z4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        if (PhotoMvEnable1080p.LIZ() && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        final String strValueOf = String.valueOf(C0KOZ.LIZ(z4));
        VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new Function1<VideoComposer, Unit>() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl$convertImgListToMp4$composer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(VideoComposer videoComposer2) {
                VideoComposer videoComposer3 = videoComposer2;
                Intrinsics.checkNotNullParameter(videoComposer3, "$this$videoComposer");
                videoComposer3.mv(new ALambdaS13S1110000_12(strValueOf, (String) imgPath, (List<String>) z3, true));
                videoComposer3.music(new ALambdaS6S1010000_12(str, z2, 7));
                return Unit.INSTANCE;
            }
        });
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            IVideoComposerService.DefaultImpls.downloadVideo$default(iExternalService.videoComposerService(), activity, videoComposer, z, str2, null, function1, 16, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void convertImgListToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, final List<String> resPath, final Music music, boolean z, final boolean z2, String str, final boolean z3, Function1<? super File, Unit> function1) {
        boolean z4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        if (PhotoMvEnable1080p.LIZ() && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        final String strValueOf = String.valueOf(C0KOZ.LIZ(z4));
        VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new Function1<VideoComposer, Unit>() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl$convertImgListToMp4UseMusicUrl$composer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(VideoComposer videoComposer2) {
                VideoComposer videoComposer3 = videoComposer2;
                Intrinsics.checkNotNullParameter(videoComposer3, "$this$videoComposer");
                videoComposer3.mv(new ALambdaS13S1110000_12(strValueOf, (String) resPath, (List<String>) z3, true));
                videoComposer3.music(new ALambdaS82S0110000_12(music, z2, 22));
                return Unit.INSTANCE;
            }
        });
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            IVideoComposerService.DefaultImpls.downloadVideo$default(iExternalService.videoComposerService(), activity, videoComposer, z, str, null, function1, 16, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void convertSlidesListToMp4(Activity activity, LifecycleOwner lifecycleOwner, List<String> resPath, String str, boolean z, boolean z2, String str2, boolean z3, Function1<? super File, Unit> function1) {
        boolean z4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        if (PhotoMvEnable1080p.LIZ() && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        String.valueOf(C0KOZ.LIZ(z4));
        VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS13S1110000_12((List) resPath, (List<String>) str, (String) z2, true));
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            IVideoComposerService.DefaultImpls.downloadVideo$default(iExternalService.videoComposerService(), activity, videoComposer, z, str2, null, function1, 16, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public final void convertSlidesListToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, List<String> resPath, Music music, boolean z, boolean z2, String str, boolean z3, Function1<? super File, Unit> function1) {
        boolean z4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        if (PhotoMvEnable1080p.LIZ() && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        String.valueOf(C0KOZ.LIZ(z4));
        VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS41S0210000_12((List) resPath, (List<String>) music, (Music) z2, true));
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            IVideoComposerService.DefaultImpls.downloadVideo$default(iExternalService.videoComposerService(), activity, videoComposer, z, str, null, function1, 16, null);
        }
    }
}
