package kotlin.jvm.internal;

import X.C0JED;
import X.C0JRY;
import X.C0JTV;
import X.C0XNL;
import X.C0Z8X;
import X.C1771210w5E;
import X.C1771650w5w;
import X.C1771850w6G;
import X.C1771910w6M;
import X.C1772220w6r;
import X.C1772500w7J;
import X.C1773040w8B;
import X.C1773870w9W;
import X.C1773920w9b;
import X.C1777150wEo;
import X.C1777350wF8;
import X.C1777400wFD;
import X.C1791580wc5;
import X.C1791600wc7;
import X.C1793730wfY;
import X.C1793780wfd;
import X.C1796400wjr;
import X.C1796680wkJ;
import X.C1796690wkK;
import X.C1797010wkq;
import X.C1808460x3J;
import X.C1808990x4A;
import X.C1809200x4V;
import X.C1AOH;
import X.C2254751D6w;
import X.C2317371Fga;
import X.C492770JEa;
import X.C730180Sdp;
import X.C968660bCn;
import X.InterfaceC1766930vyK;
import X.InterfaceC1767150vyg;
import X.InterfaceC1790950wb4;
import X.InterfaceC1797940wmL;
import X.InterfaceC1805020wxl;
import X.InterfaceC688790QtG;
import Y.ADListenerS717S0100000_35;
import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.im.BdpImGroupService;
import com.byted.mgl.merge.service.api.location.BdpMapService;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent$timer$1;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView;
import com.bytedance.alligator.tools.now.camera.shoot.NowFramePlaceholderController;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.flash.NowCameraFlashComponent;
import com.bytedance.alligator.tools.now.camera.shoot.p000switch.NowCameraSwitchComponent;
import com.bytedance.alligator.tools.now.camera.shoot.topright.NewMomentTopRightComponent;
import com.bytedance.alligator.tools.now.camera.shoot.zoom.NowCameraZoomComponent;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.bdp.app.interactgame.biz.api.CreateLiveInteractButtonApiHandler;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.app.miniapp.se.permission.OfficialPrivacyAuthorizeDialog;
import com.bytedance.bdp.app.miniapp.se.permission.UserPrivacyAgreementServiceImpl;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.bdp.bdpplatform.service.permission.BdpPermissionServiceImpl;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.result.BpeaExtendDataResult;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpPicScanner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.creativex.litecam.preview.view.PreviewViewHelper;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ilasdk.internal.ModelManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.feedback.OpenFeedbackApiHandler;
import com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsRemoveVideoPlayerApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperatePreloadVideoTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.OperatePreloadVideoTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.InnerJoinUnionGroupApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.btn.CreateInteractiveButtonApiHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.proto.Serializer;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd$mLifecycleObserver$1;
import com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy;
import com.minigame.merge.miniapp.business.rank.RankListDialogV2;
import com.minigame.merge.miniapp.business.rank.RankServiceImpl;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import com.minigame.merge.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler;
import com.minigame.merge.miniapp.game.health.ui.delegate.AntiRealNameAuthDelegate;
import com.minigame.merge.miniapp.map.LocationServiceImpl;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.miniapp.bdp.api.GetPresetCardResponse;
import com.ss.android.ugc.aweme.miniapp.bdp.api.LiveShelfApi;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView;
import com.ss.android.ugc.aweme.miniapp_impl.settings.ProductShelfConfigSettings;
import com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.voice.view.VosMaskView;
import com.ss.android.ugc.aweme.services.external.ability.IAVTransformService;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.ui.AlbumAutoFileBottomDialog;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.ui.AlbumAutoFilmLoadingUi;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootEventCenter;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView$recordCallback$1;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.audio.audiocontext.StreamAudio;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.tt.miniapp.business.extra.launchapp.util.LaunchAppEventUtil;
import com.tt.miniapp.business.media.BackgroundAudioServiceImpl;
import com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiServiceImpl;
import com.tt.miniapp.component.awemeuser.AwemeUIUtil;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.camera.QRCodeDecoder;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.RemoveLivePlayerApiHandler;
import com.tt.miniapp.component.nativeview.livepreview.apihandler.DestroyLivePreviewApiHandler;
import com.tt.miniapp.component.nativeview.livepreview.event.LivePreviewEvents;
import com.tt.miniapp.component.nativeview.rtc.apihandler.RemoveRtcRoomApiHandler;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.map.AppbrandChooseLocationActivity;
import com.tt.miniapp.offlinezip.OfflineZipUpdateManager;
import com.tt.miniapp.permission.ui.UserTotalInfoAuthView;
import com.tt.miniapp.rtc.MiniAppRtcService;
import com.tt.miniapp.rtc.RtcOperateListener;
import com.tt.miniapp.settings.data.SettingsDiffUploader;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.video.plugin.feature.darkwatermark.DarkWaterMarkLayout;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.video.utils.VideoLogger;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.ad.video.JumpAdImageHelper;
import com.tt.miniapphost.ad.video.VideoServiceImpl;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS560S0200000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(C1777400wFD c1777400wFD, C1777350wF8 c1777350wF8, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1777400wFD;
        this.l0 = c1777350wF8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(C1791580wc5 c1791580wc5, C1791600wc7 c1791600wc7, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1791580wc5;
        this.l0 = c1791600wc7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(C1796690wkK c1796690wkK, DestroyLivePreviewApiHandler destroyLivePreviewApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1796690wkK;
        this.l1 = destroyLivePreviewApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(InterfaceC1805020wxl interfaceC1805020wxl, LaunchAppStrategy launchAppStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1805020wxl;
        this.l1 = launchAppStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(Activity activity, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(Activity activity, OpenFeedbackApiHandler openFeedbackApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = openFeedbackApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(Context context, C1773870w9W c1773870w9W, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1773870w9W;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(Context context, NowCameraShootView nowCameraShootView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = nowCameraShootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(Context context, VosMaskView vosMaskView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = vosMaskView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(Bitmap bitmap, BdpPicScanner.BdpPicScannerListener bdpPicScannerListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = bitmap;
        this.l0 = bdpPicScannerListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(NotesMomentAudioComponent$timer$1 notesMomentAudioComponent$timer$1, NotesMomentAudioComponent notesMomentAudioComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = notesMomentAudioComponent$timer$1;
        this.l1 = notesMomentAudioComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(NowCameraPublishView nowCameraPublishView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = nowCameraPublishView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(NowCameraPublishView nowCameraPublishView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = nowCameraPublishView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(NowCameraPublishView nowCameraPublishView, NLEEditor nLEEditor, int i) {
        super(0);
        this.$t = i;
        this.l1 = nowCameraPublishView;
        this.l0 = nLEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(NowFramePlaceholderController nowFramePlaceholderController, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = nowFramePlaceholderController;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(AbsExposureHelper absExposureHelper, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l1 = absExposureHelper;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(CreateLiveInteractButtonApiHandler createLiveInteractButtonApiHandler, C1796400wjr c1796400wjr, int i) {
        super(0);
        this.$t = i;
        this.l1 = createLiveInteractButtonApiHandler;
        this.l0 = c1796400wjr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, SimpleDataFetchListener<String> simpleDataFetchListener) {
        super(0);
        this.$t = simpleDataFetchListener;
        this.l1 = bdpAppContext;
        this.l0 = bdpAppContext2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(BdpAppContext bdpAppContext, LocationServiceImpl locationServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = locationServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(BdpAppContext bdpAppContext, BackgroundAudioServiceImpl backgroundAudioServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = backgroundAudioServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(BdpPermissionServiceImpl bdpPermissionServiceImpl, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpPermissionServiceImpl;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(BizApiCameraController bizApiCameraController, InterfaceC1767150vyg interfaceC1767150vyg, int i) {
        super(0);
        this.$t = i;
        this.l1 = bizApiCameraController;
        this.l0 = interfaceC1767150vyg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(BizApiMediaController bizApiMediaController, VEListener.VECallListener vECallListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = bizApiMediaController;
        this.l0 = vECallListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(LiteCamVECameraController liteCamVECameraController, InterfaceC1766930vyK interfaceC1766930vyK, int i) {
        super(0);
        this.$t = i;
        this.l1 = liteCamVECameraController;
        this.l0 = interfaceC1766930vyK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(ModelManager modelManager, ModelManager modelManager2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = modelManager;
        this.l0 = modelManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(OperatePreloadVideoTaskApiHandler operatePreloadVideoTaskApiHandler, AbsOperatePreloadVideoTaskApiHandler.ParamParser paramParser, int i) {
        super(0);
        this.$t = i;
        this.l1 = operatePreloadVideoTaskApiHandler;
        this.l0 = paramParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(InnerJoinUnionGroupApiHandler innerJoinUnionGroupApiHandler, C1808460x3J c1808460x3J, int i) {
        super(0);
        this.$t = i;
        this.l1 = innerJoinUnionGroupApiHandler;
        this.l0 = c1808460x3J;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(CreateInteractiveButtonApiHandler createInteractiveButtonApiHandler, CreateInteractiveButtonApiHandler createInteractiveButtonApiHandler2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = createInteractiveButtonApiHandler;
        this.l0 = createInteractiveButtonApiHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(Serializer serializer, Map.Entry entry, int i) {
        super(0);
        this.$t = i;
        this.l1 = serializer;
        this.l0 = entry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(ProtectNewUserForAd protectNewUserForAd, ProtectNewUserForAd$mLifecycleObserver$1 protectNewUserForAd$mLifecycleObserver$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = protectNewUserForAd;
        this.l1 = protectNewUserForAd$mLifecycleObserver$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(LaunchAppStrategy launchAppStrategy, InterfaceC1805020wxl interfaceC1805020wxl, int i) {
        super(0);
        this.$t = i;
        this.l1 = launchAppStrategy;
        this.l0 = interfaceC1805020wxl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(RankServiceImpl rankServiceImpl, C1808990x4A c1808990x4A, int i) {
        super(0);
        this.$t = i;
        this.l1 = rankServiceImpl;
        this.l0 = c1808990x4A;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(RemoveVideoPlayerApiHandler removeVideoPlayerApiHandler, AbsRemoveVideoPlayerApiHandler.ParamParser paramParser, int i) {
        super(0);
        this.$t = i;
        this.l1 = removeVideoPlayerApiHandler;
        this.l0 = paramParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(AntiRealNameAuthDelegate antiRealNameAuthDelegate, InterfaceC1797940wmL interfaceC1797940wmL, int i) {
        super(0);
        this.$t = i;
        this.l1 = antiRealNameAuthDelegate;
        this.l0 = interfaceC1797940wmL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(VECameraController vECameraController, InterfaceC1767150vyg interfaceC1767150vyg, int i) {
        super(0);
        this.$t = i;
        this.l1 = vECameraController;
        this.l0 = interfaceC1767150vyg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(PzEngine pzEngine, PzEngine pzEngine2, List<? extends InterfaceC1790950wb4> list) {
        super(0);
        this.$t = list;
        this.l1 = pzEngine;
        this.l0 = pzEngine2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(CloseFriendsCameraController closeFriendsCameraController, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = closeFriendsCameraController;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(ImPublishView imPublishView, NLEEditor nLEEditor, int i) {
        super(0);
        this.$t = i;
        this.l1 = imPublishView;
        this.l0 = nLEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(ImShootView imShootView, ImShootView$recordCallback$1 imShootView$recordCallback$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = imShootView;
        this.l1 = imShootView$recordCallback$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(VEListener.VEEditorCompileListener vEEditorCompileListener, VEException vEException, int i) {
        super(0);
        this.$t = i;
        this.l1 = vEEditorCompileListener;
        this.l0 = vEException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(TTVideoEngine tTVideoEngine, C1797010wkq c1797010wkq, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTVideoEngine;
        this.l1 = c1797010wkq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(StreamAudio streamAudio, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l1 = streamAudio;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(InnerConfigNaviToolStatusUiServiceImpl innerConfigNaviToolStatusUiServiceImpl, WebViewManager.IRender iRender, int i) {
        super(0);
        this.$t = i;
        this.l1 = innerConfigNaviToolStatusUiServiceImpl;
        this.l0 = iRender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(AwemeUserCardView awemeUserCardView, AwemeUserInfoModel awemeUserInfoModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeUserCardView;
        this.l0 = awemeUserInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(RemoveLivePlayerApiHandler removeLivePlayerApiHandler, C1796680wkJ c1796680wkJ, int i) {
        super(0);
        this.$t = i;
        this.l1 = removeLivePlayerApiHandler;
        this.l0 = c1796680wkJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(RemoveRtcRoomApiHandler removeRtcRoomApiHandler, C1793730wfY c1793730wfY, int i) {
        super(0);
        this.$t = i;
        this.l1 = removeRtcRoomApiHandler;
        this.l0 = c1793730wfY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler removeVideoPlayerApiHandler, C1793780wfd c1793780wfd, int i) {
        super(0);
        this.$t = i;
        this.l1 = removeVideoPlayerApiHandler;
        this.l0 = c1793780wfd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(AppbrandChooseLocationActivity appbrandChooseLocationActivity, BdpLatLng bdpLatLng, int i) {
        super(0);
        this.$t = i;
        this.l1 = appbrandChooseLocationActivity;
        this.l0 = bdpLatLng;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(OfflineZipUpdateManager.OfflineZipUpdateTask offlineZipUpdateTask, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = offlineZipUpdateTask;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(MiniAppRtcService miniAppRtcService, RtcOperateListener rtcOperateListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppRtcService;
        this.l0 = rtcOperateListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(TTVideoPrerender.PrerenderTask prerenderTask, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = prerenderTask;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(VideoServiceImpl.GetImageCallback getImageCallback, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = getImageCallback;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(Object obj, Object obj2, IAVTransformService.ITransformCallback<MusicWaveBean> iTransformCallback) {
        super(0);
        this.$t = iTransformCallback;
        this.l1 = obj;
        this.l0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(Function0 function0, Function0<Unit> function02, ModelManager modelManager) {
        super(0);
        this.$t = modelManager;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(Function1 function1, Function1<? super Function0<Unit>, Unit> function12, NowCameraFragment nowCameraFragment) {
        super(0);
        this.$t = nowCameraFragment;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(JSONObject jSONObject, LiveShelfAnchorView liveShelfAnchorView, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = liveShelfAnchorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(JSONObject jSONObject, JSONObject jSONObject2, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = jSONObject2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy) aLambdaS560S0200000_35.l1).showDialog((LaunchAppStrategyManager.ResultCallback) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        return new BgAudioManagerClient((BdpAppContext) aLambdaS560S0200000_35.l0, ((BackgroundAudioServiceImpl) aLambdaS560S0200000_35.l1).shareMode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS560S0200000_35.l1).exitFullScreen((WebViewManager.IRender) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS560S0200000_35.l1).enterFullScreen((WebViewManager.IRender) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((UserTotalInfoAuthView) aLambdaS560S0200000_35.l1).onAgreementClick(AuthEvent.EVENT_PRIVACY_AGREEMENT_CLICK, (JSONObject) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((NotesMomentAudioComponent$timer$1) aLambdaS560S0200000_35.l0).cancel();
        ((NotesMomentAudioComponent) aLambdaS560S0200000_35.l1).LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Bitmap bitmap = ((NowFramePlaceholderController) aLambdaS560S0200000_35.l1).c;
        if (bitmap != null) {
            bitmap.recycle();
        }
        ((NowFramePlaceholderController) aLambdaS560S0200000_35.l1).c = (Bitmap) aLambdaS560S0200000_35.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((BdpPermissionServiceImpl) aLambdaS560S0200000_35.l1).LIZLLL((Activity) aLambdaS560S0200000_35.l0, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new int[]{-1});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((ArrayList) ((BizApiCameraController) aLambdaS560S0200000_35.l1).N).remove((InterfaceC1767150vyg) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        final BizApiMediaController bizApiMediaController = (BizApiMediaController) aLambdaS560S0200000_35.l1;
        IRecorderCallbackRegistry iRecorderCallbackRegistry = bizApiMediaController.LJFF;
        final VEListener.VECallListener vECallListener = (VEListener.VECallListener) aLambdaS560S0200000_35.l0;
        iRecorderCallbackRegistry.LJIIIIZZ(new InterfaceC688790QtG() { // from class: com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController$pauseRenderAsync$1$1
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, final int i2, float f, String str) {
                if (i == VEInfo.TE_RECORD_INFO_ENGINE_STOP) {
                    final VEListener.VECallListener vECallListener2 = vECallListener;
                    final BizApiMediaController bizApiMediaController2 = bizApiMediaController;
                    ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController$pauseRenderAsync$1$1$onCallback$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            vECallListener2.onDone(i2);
                            bizApiMediaController2.LJFF.LJII(this);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((ArrayList) ((LiteCamVECameraController) aLambdaS560S0200000_35.l1).F).remove((InterfaceC1766930vyK) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Context context = (Context) aLambdaS560S0200000_35.l0;
        C1773870w9W c1773870w9W = (C1773870w9W) aLambdaS560S0200000_35.l1;
        PreviewViewHelper previewViewHelper = new PreviewViewHelper(context, c1773870w9W, c1773870w9W.a);
        previewViewHelper.LIZLLL = new ALambdaS866S0100000_35((C1773870w9W) aLambdaS560S0200000_35.l1, 177);
        return previewViewHelper;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Context context = (Context) aLambdaS560S0200000_35.l0;
        C1773870w9W c1773870w9W = (C1773870w9W) aLambdaS560S0200000_35.l1;
        C1773920w9b c1773920w9b = new C1773920w9b(context, c1773870w9W.a, c1773870w9W);
        c1773920w9b.LIZLLL = new ALambdaS972S0100000_35((C1773870w9W) aLambdaS560S0200000_35.l1, 24);
        return c1773920w9b;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((Function0) aLambdaS560S0200000_35.l0).invoke();
        ((ModelManager) aLambdaS560S0200000_35.l1).LJI(false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ModelManager modelManager = (ModelManager) aLambdaS560S0200000_35.l1;
        modelManager.LJ = false;
        modelManager.LJFF();
        Function0 function0 = (Function0) aLambdaS560S0200000_35.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((ModelManager) aLambdaS560S0200000_35.l1).LJI(true, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ModelManager modelManager = (ModelManager) aLambdaS560S0200000_35.l1;
        modelManager.LJ = false;
        modelManager.LIZ();
        Function0 function0 = (Function0) aLambdaS560S0200000_35.l0;
        if (function0 == null) {
            return null;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Intent intentLIZ = C0JED.LIZ((Activity) aLambdaS560S0200000_35.l0, ((OpenFeedbackApiHandler) aLambdaS560S0200000_35.l1).getContext());
        Activity activity = (Activity) aLambdaS560S0200000_35.l0;
        Intrinsics.checkNotNull(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        C1809200x4V.LIZJ(((LaunchAppStrategy) aLambdaS560S0200000_35.l1).LIZJ, "yes");
        ((LaunchAppStrategy) aLambdaS560S0200000_35.l1).LIZIZ((InterfaceC1805020wxl) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((AntiRealNameAuthDelegate) aLambdaS560S0200000_35.l1).LIZ.LJIIJJI.queryVerifyInfo((InterfaceC1797940wmL) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Application applicationContext = ((BdpAppContext) aLambdaS560S0200000_35.l0).getApplicationContext();
        BdpMapService mapService = ((LocationServiceImpl) aLambdaS560S0200000_35.l1).getMapService();
        if (mapService != null) {
            return mapService.createLocateInstance(applicationContext);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((ArrayList) ((VECameraController) aLambdaS560S0200000_35.l1).U).remove((InterfaceC1767150vyg) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Context context = (Context) aLambdaS560S0200000_35.l0;
        NowShootViewModel nowShootViewModel = ((NowCameraShootView) aLambdaS560S0200000_35.l1).d;
        if (nowShootViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel = null;
        }
        return new NowCameraFlashComponent(context, nowShootViewModel, ((NowCameraShootView) aLambdaS560S0200000_35.l1).j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS560S0200000_35.l0, (Intent) aLambdaS560S0200000_35.l1);
        ActivityUtil.changeToSilentHideActivityAnimation((Activity) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        BdpPool.execute(new ALambdaS309S0300000_35((Activity) aLambdaS560S0200000_35.l0, SnapshotManager.getSnapshot((Activity) aLambdaS560S0200000_35.l0, true), (Intent) aLambdaS560S0200000_35.l1, 18));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS560S0200000_35.l0, (Intent) aLambdaS560S0200000_35.l1);
        ActivityUtil.changeToSilentHideActivityAnimation((Activity) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        BdpPool.execute(new ALambdaS309S0300000_35((Activity) aLambdaS560S0200000_35.l0, SnapshotManager.getSnapshot((Activity) aLambdaS560S0200000_35.l0, true), (Intent) aLambdaS560S0200000_35.l1, 19));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS560S0200000_35.l0, (Intent) aLambdaS560S0200000_35.l1);
        ActivityUtil.changeToSilentHideActivityAnimation((Activity) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        BdpPool.execute(new ALambdaS309S0300000_35((Activity) aLambdaS560S0200000_35.l0, SnapshotManager.getSnapshot((Activity) aLambdaS560S0200000_35.l0, true), (Intent) aLambdaS560S0200000_35.l1, 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((VEListener.VEEditorCompileListener) aLambdaS560S0200000_35.l1).onCompileError(4118, 0, 0.0f, ((VEException) aLambdaS560S0200000_35.l0).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Context context = (Context) aLambdaS560S0200000_35.l0;
        NowShootViewModel nowShootViewModel = ((NowCameraShootView) aLambdaS560S0200000_35.l1).d;
        if (nowShootViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel = null;
        }
        return new NowCameraSwitchComponent(context, nowShootViewModel, ((NowCameraShootView) aLambdaS560S0200000_35.l1).j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((StreamAudio) aLambdaS560S0200000_35.l1).sendMsgState(((Integer) aLambdaS560S0200000_35.l0).intValue(), "waiting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        BdpMap mapImpl = ((AppbrandChooseLocationActivity) aLambdaS560S0200000_35.l1).getMapImpl();
        Intrinsics.checkNotNull(mapImpl);
        mapImpl.moveCameraToLatLng((BdpLatLng) aLambdaS560S0200000_35.l0);
        ((AppbrandChooseLocationActivity) aLambdaS560S0200000_35.l1).isLocationUpdated = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        OfflineZipUpdateManager.mUpdateTasks.offer((OfflineZipUpdateManager.OfflineZipUpdateTask) aLambdaS560S0200000_35.l1);
        OfflineZipUpdateManager.INSTANCE.startUpdateOfflineZip((Context) aLambdaS560S0200000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Context context = (Context) aLambdaS560S0200000_35.l0;
        NowShootViewModel nowShootViewModel = ((NowCameraShootView) aLambdaS560S0200000_35.l1).d;
        if (nowShootViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel = null;
        }
        return new NowCameraZoomComponent(context, nowShootViewModel, (NowCameraShootView) aLambdaS560S0200000_35.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        FrameLayout frameLayout;
        ((Function1) aLambdaS560S0200000_35.l0).invoke(AFLambdaS333S0000000_35.get$arr$(12));
        C1772220w6r c1772220w6r = ((NowCameraFragment) aLambdaS560S0200000_35.l1).v;
        if (c1772220w6r != null && (frameLayout = c1772220w6r.LJFF) != null) {
            frameLayout.setAccessibilityTraversalAfter(R.id._1x1_res_0x7f0ab588);
        }
        ((NowCameraFragment) aLambdaS560S0200000_35.l1).f5233t = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbsExposureHelper) aLambdaS560S0200000_35.l1).LJIIIIZZ);
        sb.append(' ');
        sb.append((String) ((Function0) aLambdaS560S0200000_35.l0).invoke());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS560S0200000_35 aLambdaS560S0200000_35) throws JSONException {
        final CreateLiveInteractButtonApiHandler createLiveInteractButtonApiHandler = (CreateLiveInteractButtonApiHandler) aLambdaS560S0200000_35.l1;
        C1796400wjr c1796400wjr = (C1796400wjr) aLambdaS560S0200000_35.l0;
        createLiveInteractButtonApiHandler.getClass();
        JSONObject jSONObject = c1796400wjr.LJ;
        jSONObject.put("type", c1796400wjr.LIZIZ);
        jSONObject.put("text", c1796400wjr.LIZJ);
        jSONObject.put("image", c1796400wjr.LIZLLL);
        ((NativeViewManager) createLiveInteractButtonApiHandler.LIZ.getService(NativeViewManager.class)).createNativeView(jSONObject, "LIVE_INTERACT_BUTTON", new ExtendDataFetchListener<SandboxJsonObject, NativeViewManager.NativeViewError>() { // from class: X.0wO1
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onSuccess(SandboxJsonObject sandboxJsonObject) {
                SandboxJsonObject data = sandboxJsonObject;
                Intrinsics.checkNotNullParameter(data, "data");
                createLiveInteractButtonApiHandler.callbackOk(data);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, NativeViewManager.NativeViewError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                CreateLiveInteractButtonApiHandler createLiveInteractButtonApiHandler2 = createLiveInteractButtonApiHandler;
                String errMsg = operateResult.getErrMsg();
                if (errMsg == null) {
                    errMsg = "create button fail";
                }
                createLiveInteractButtonApiHandler2.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                createLiveInteractButtonApiHandler.callbackInternalError("create button fail");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((ArrayList) ((LiteCamVECameraController) aLambdaS560S0200000_35.l1).F).add((InterfaceC1766930vyK) aLambdaS560S0200000_35.l0);
        LiteCamVECameraController liteCamVECameraController = (LiteCamVECameraController) aLambdaS560S0200000_35.l1;
        if (liteCamVECameraController.x > 0.0f && liteCamVECameraController.p > 0) {
            LiteCamVECameraController liteCamVECameraController2 = (LiteCamVECameraController) aLambdaS560S0200000_35.l1;
            if (liteCamVECameraController2.o) {
                InterfaceC1766930vyK interfaceC1766930vyK = (InterfaceC1766930vyK) aLambdaS560S0200000_35.l0;
                int i = liteCamVECameraController2.p;
                LiteCamVECameraController liteCamVECameraController3 = (LiteCamVECameraController) aLambdaS560S0200000_35.l1;
                interfaceC1766930vyK.onZoomSupport(i, true, liteCamVECameraController3.y, liteCamVECameraController3.x, liteCamVECameraController3.B);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((PreviewViewHelper) aLambdaS560S0200000_35.l1).LIZIZ, (View) aLambdaS560S0200000_35.l0);
        if (((View) aLambdaS560S0200000_35.l0) instanceof ImageView) {
            ((PreviewViewHelper) aLambdaS560S0200000_35.l1).getClass();
        } else {
            ((PreviewViewHelper) aLambdaS560S0200000_35.l1).LJ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        VideoService videoService = (VideoService) ((OperatePreloadVideoTaskApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(VideoService.class);
        Integer num = ((AbsOperatePreloadVideoTaskApiHandler.ParamParser) aLambdaS560S0200000_35.l0).preloadId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.preloadId");
        BaseOperateResult baseOperateResultCancelPreloadVideoTask = videoService.cancelPreloadVideoTask(num.intValue());
        if (baseOperateResultCancelPreloadVideoTask.isSuccess()) {
            ((OperatePreloadVideoTaskApiHandler) aLambdaS560S0200000_35.l1).callbackOk();
        } else {
            OperatePreloadVideoTaskApiHandler operatePreloadVideoTaskApiHandler = (OperatePreloadVideoTaskApiHandler) aLambdaS560S0200000_35.l1;
            operatePreloadVideoTaskApiHandler.callbackData(operatePreloadVideoTaskApiHandler.buildCommonError(baseOperateResultCancelPreloadVideoTask));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        try {
            C730180Sdp c730180Sdp = ((NowCameraPublishView) aLambdaS560S0200000_35.l1).j;
            if (c730180Sdp != null) {
                NLEModel nLEModelLJIIIZ = ((NLEEditor) aLambdaS560S0200000_35.l0).LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                c730180Sdp.LJFF(nLEModelLJIIIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.pu.NowCameraPublishView$initPreview$1$onChanged$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1771850w6G.LJ("MomentPublishView", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((Serializer) aLambdaS560S0200000_35.l1).invoke(1, (String) ((Map.Entry) aLambdaS560S0200000_35.l0).getKey());
        ((Serializer) aLambdaS560S0200000_35.l1).invoke(2, ((Map.Entry) aLambdaS560S0200000_35.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((Serializer) aLambdaS560S0200000_35.l1).invoke(1, (String) ((Map.Entry) aLambdaS560S0200000_35.l0).getKey());
        ((Serializer) aLambdaS560S0200000_35.l1).invoke(2, (String) ((Map.Entry) aLambdaS560S0200000_35.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((Serializer) aLambdaS560S0200000_35.l1).invoke(1, (String) ((Map.Entry) aLambdaS560S0200000_35.l0).getKey());
        ((Serializer) aLambdaS560S0200000_35.l1).invoke(2, (String) ((Map.Entry) aLambdaS560S0200000_35.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((Serializer) aLambdaS560S0200000_35.l1).invoke(1, (String) ((Map.Entry) aLambdaS560S0200000_35.l0).getKey());
        ((Serializer) aLambdaS560S0200000_35.l1).invoke(2, (String) ((Map.Entry) aLambdaS560S0200000_35.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        SharedPreferences sharedPreferencesLIZ = C0JRY.LIZ();
        ProtectNewUserForAd protectNewUserForAd = (ProtectNewUserForAd) aLambdaS560S0200000_35.l0;
        String str = ((ProtectNewUserForAd$mLifecycleObserver$1) aLambdaS560S0200000_35.l1).a;
        protectNewUserForAd.getClass();
        int i = sharedPreferencesLIZ.getInt(ProtectNewUserForAd.LIZIZ(str), 0);
        if (i > 0) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.lifecycleOnlyDestroy(((ProtectNewUserForAd) aLambdaS560S0200000_35.l0).LIZ);
            builder.delayedMillis(i * 1000);
            builder.runnable(((ProtectNewUserForAd$mLifecycleObserver$1) aLambdaS560S0200000_35.l1).d);
            builder.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        InterfaceC1805020wxl interfaceC1805020wxl = (InterfaceC1805020wxl) aLambdaS560S0200000_35.l0;
        if (interfaceC1805020wxl != null) {
            interfaceC1805020wxl.LIZ(LaunchAppStrategyManager.ResultType.USER_CANCEL, "user canceled");
        }
        C1809200x4V.LIZJ(((LaunchAppStrategy) aLambdaS560S0200000_35.l1).LIZJ, "no");
        C1809200x4V.LIZLLL(((LaunchAppStrategy) aLambdaS560S0200000_35.l1).LIZJ, "fail", "user canceled");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = ((NowCameraPublishView) aLambdaS560S0200000_35.l1).getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.f) == null) {
            return null;
        }
        Context context = (Context) aLambdaS560S0200000_35.l0;
        int iIntValue = num.intValue();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (ImageView) activity.findViewById(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        AVMusicWaveBean aVMusicWaveBean;
        C1AOH c1aohLJLJLLL = C2317371Fga.LJJIII.LJLJLLL();
        Object obj = aLambdaS560S0200000_35.l1;
        MusicWaveBean musicWaveBean = null;
        if (obj instanceof AVMusicWaveBean) {
            aVMusicWaveBean = (AVMusicWaveBean) obj;
        } else {
            aVMusicWaveBean = null;
        }
        MusicWaveBean musicWaveBeanLJJIJIIJIL = c1aohLJLJLLL.LJJIJIIJIL(aVMusicWaveBean);
        if (musicWaveBeanLJJIJIIJIL instanceof MusicWaveBean) {
            musicWaveBean = musicWaveBeanLJJIJIIJIL;
        }
        ((IAVTransformService.ITransformCallback) aLambdaS560S0200000_35.l0).finish(musicWaveBean);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        AVMusicWaveBean aVMusicWaveBean;
        C1AOH c1aohLJLJLLL = C2317371Fga.LJJIII.LJLJLLL();
        Object obj = aLambdaS560S0200000_35.l1;
        MusicWaveBean musicWaveBean = null;
        if (obj instanceof AVMusicWaveBean) {
            aVMusicWaveBean = (AVMusicWaveBean) obj;
        } else {
            aVMusicWaveBean = null;
        }
        MusicWaveBean musicWaveBeanLJJIJIIJIL = c1aohLJLJLLL.LJJIJIIJIL(aVMusicWaveBean);
        if (musicWaveBeanLJJIJIIJIL instanceof MusicWaveBean) {
            musicWaveBean = musicWaveBeanLJJIJIIJIL;
        }
        ((IAVTransformService.ITransformCallback) aLambdaS560S0200000_35.l0).finish(musicWaveBean);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        C1791580wc5 c1791580wc5 = (C1791580wc5) aLambdaS560S0200000_35.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("component verify failed, platform result:");
        sb.append((C1791600wc7) aLambdaS560S0200000_35.l0);
        String strRelease = StringBuilderCache.release(sb);
        c1791580wc5.getClass();
        ToolsExtKt.runInUIThread(new ALambdaS103S1000000_4(strRelease, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ImageView imageView = ((CloseFriendsCameraController) aLambdaS560S0200000_35.l1).b;
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
        }
        Bitmap bitmap = ((CloseFriendsCameraController) aLambdaS560S0200000_35.l1).c;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        ((CloseFriendsCameraController) aLambdaS560S0200000_35.l1).c = (Bitmap) aLambdaS560S0200000_35.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        try {
            C730180Sdp c730180Sdp = ((ImPublishView) aLambdaS560S0200000_35.l1).j;
            if (c730180Sdp != null) {
                NLEModel nLEModelLJIIIZ = ((NLEEditor) aLambdaS560S0200000_35.l0).LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                c730180Sdp.LJFF(nLEModelLJIIIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$initPreview$1$onChanged$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1771850w6G.LJ("MomentPublishView", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getVideoEngine], engine = ");
        sb.append(System.identityHashCode((TTVideoEngine) aLambdaS560S0200000_35.l0));
        sb.append("videoItem = ");
        sb.append((C1797010wkq) aLambdaS560S0200000_35.l1);
        sb.append('\n');
        ToolsLogUtil.d(recordInspire, "InspireVideoCoverPlayer", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Context context = (Context) aLambdaS560S0200000_35.l0;
        NowCameraShootView nowCameraShootView = (NowCameraShootView) aLambdaS560S0200000_35.l1;
        NowCameraStageViewModel nowCameraStageViewModel = nowCameraShootView.e;
        C1771650w5w topNavigationBarViewModel = nowCameraShootView.getTopNavigationBarViewModel();
        NowShootViewModel nowShootViewModel = ((NowCameraShootView) aLambdaS560S0200000_35.l1).d;
        if (nowShootViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel = null;
        }
        return new NewMomentTopRightComponent(context, nowCameraShootView, nowCameraStageViewModel, topNavigationBarViewModel, nowShootViewModel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        String strSyncDecodeQRCode = QRCodeDecoder.syncDecodeQRCode((Bitmap) aLambdaS560S0200000_35.l1);
        if (strSyncDecodeQRCode == null) {
            strSyncDecodeQRCode = "";
        }
        Bitmap bitmap = (Bitmap) aLambdaS560S0200000_35.l1;
        if (bitmap != null) {
            bitmap.recycle();
        }
        BdpPicScanner.BdpPicScannerListener bdpPicScannerListener = (BdpPicScanner.BdpPicScannerListener) aLambdaS560S0200000_35.l0;
        if (bdpPicScannerListener != null) {
            bdpPicScannerListener.onResult(strSyncDecodeQRCode);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((MiniAppRtcService) aLambdaS560S0200000_35.l1).localAudioOpen = true;
        String str = ((MiniAppRtcService) aLambdaS560S0200000_35.l1).curUser;
        if (str != null) {
            MiniAppRtcService miniAppRtcService = (MiniAppRtcService) aLambdaS560S0200000_35.l1;
            if (!miniAppRtcService.startAudioCaptureMembers.contains(str)) {
                miniAppRtcService.startAudioCaptureMembers.add(str);
                miniAppRtcService.tryCheckAndDoAudioMembersAdd(str);
            }
        }
        RtcOperateListener rtcOperateListener = (RtcOperateListener) aLambdaS560S0200000_35.l0;
        if (rtcOperateListener != null) {
            rtcOperateListener.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((MiniAppRtcService) aLambdaS560S0200000_35.l1).localVideoOpen = true;
        String str = ((MiniAppRtcService) aLambdaS560S0200000_35.l1).curUser;
        if (str != null) {
            MiniAppRtcService miniAppRtcService = (MiniAppRtcService) aLambdaS560S0200000_35.l1;
            if (!miniAppRtcService.startVideoCaptureMembers.contains(str)) {
                miniAppRtcService.startVideoCaptureMembers.add(str);
                miniAppRtcService.tryCheckAndDoVideoMembersAdd(str);
            }
        }
        RtcOperateListener rtcOperateListener = (RtcOperateListener) aLambdaS560S0200000_35.l0;
        if (rtcOperateListener != null) {
            rtcOperateListener.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((MiniAppRtcService) aLambdaS560S0200000_35.l1).localAudioOpen = false;
        String str = ((MiniAppRtcService) aLambdaS560S0200000_35.l1).curUser;
        if (str != null) {
            MiniAppRtcService miniAppRtcService = (MiniAppRtcService) aLambdaS560S0200000_35.l1;
            if (miniAppRtcService.startAudioCaptureMembers.contains(str)) {
                miniAppRtcService.startAudioCaptureMembers.remove(str);
                miniAppRtcService.tryCheckAndDoAudioMembersRemove(str);
            }
        }
        RtcOperateListener rtcOperateListener = (RtcOperateListener) aLambdaS560S0200000_35.l0;
        if (rtcOperateListener != null) {
            rtcOperateListener.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((MiniAppRtcService) aLambdaS560S0200000_35.l1).localVideoOpen = false;
        String str = ((MiniAppRtcService) aLambdaS560S0200000_35.l1).curUser;
        if (str != null) {
            MiniAppRtcService miniAppRtcService = (MiniAppRtcService) aLambdaS560S0200000_35.l1;
            if (miniAppRtcService.startVideoCaptureMembers.contains(str)) {
                miniAppRtcService.startVideoCaptureMembers.remove(str);
                miniAppRtcService.tryCheckAndDoVideoMembersRemove(str);
            }
        }
        if (((MiniAppRtcService) aLambdaS560S0200000_35.l1).localVideoBackgroundPause) {
            ((MiniAppRtcService) aLambdaS560S0200000_35.l1).localVideoBackgroundPause = false;
        }
        RtcOperateListener rtcOperateListener = (RtcOperateListener) aLambdaS560S0200000_35.l0;
        if (rtcOperateListener != null) {
            rtcOperateListener.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        SettingsDiffUploader settingsDiffUploader = SettingsDiffUploader.INSTANCE;
        List<String> diffKeys = settingsDiffUploader.getDiffKeys((JSONObject) aLambdaS560S0200000_35.l0, (JSONObject) aLambdaS560S0200000_35.l1);
        String updateVersionCode = BdpAppInfoUtil.getInstance().getUpdateVersionCode();
        Intrinsics.checkNotNullExpressionValue(updateVersionCode, "updateVersionCode");
        settingsDiffUploader.uploadDiffKeys(diffKeys, updateVersionCode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ImageView imageView = ((NowFramePlaceholderController) aLambdaS560S0200000_35.l1).a;
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) aLambdaS560S0200000_35.l0);
        }
        Bitmap bitmap = ((NowFramePlaceholderController) aLambdaS560S0200000_35.l1).b;
        if (bitmap != null) {
            bitmap.recycle();
        }
        ((NowFramePlaceholderController) aLambdaS560S0200000_35.l1).b = (Bitmap) aLambdaS560S0200000_35.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        C1772220w6r c1772220w6r = (C1772220w6r) aLambdaS560S0200000_35.l1;
        int iMax = Math.max((int) (UIUtils.dip2Px(c1772220w6r.LIZ, 20.0f) + (UIUtils.sp2px(13.0f) * ((TextView) aLambdaS560S0200000_35.l0).length())), (int) UIUtils.dip2Px(c1772220w6r.LIZ, 46.0f));
        View view = c1772220w6r.LJII;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iMax;
        View view3 = c1772220w6r.LJII;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
        } else {
            view2 = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        UserPrivacyAgreementServiceImpl userPrivacyAgreementServiceImpl = (UserPrivacyAgreementServiceImpl) aLambdaS560S0200000_35.l1;
        if (userPrivacyAgreementServiceImpl.isOfficialPrivacyAuthorizeDialogShow) {
            userPrivacyAgreementServiceImpl.privacyAuthorizeCallbacks.add((PrivacyAgreementAuthorizeCallback) aLambdaS560S0200000_35.l0);
        } else {
            Activity currentActivity = userPrivacyAgreementServiceImpl.getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                UserPrivacyAgreementServiceImpl userPrivacyAgreementServiceImpl2 = (UserPrivacyAgreementServiceImpl) aLambdaS560S0200000_35.l1;
                userPrivacyAgreementServiceImpl2.privacyAuthorizeCallbacks.add((PrivacyAgreementAuthorizeCallback) aLambdaS560S0200000_35.l0);
                OfficialPrivacyAuthorizeDialog officialPrivacyAuthorizeDialog = new OfficialPrivacyAuthorizeDialog(userPrivacyAgreementServiceImpl2.getAppContext(), currentActivity, userPrivacyAgreementServiceImpl2.privacyAuthorizeCallbacks);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(officialPrivacyAuthorizeDialog, new ADListenerS717S0100000_35(userPrivacyAgreementServiceImpl2, 1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(officialPrivacyAuthorizeDialog);
                userPrivacyAgreementServiceImpl2.isOfficialPrivacyAuthorizeDialogShow = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        int i;
        if (!((ArrayList) ((BizApiCameraController) aLambdaS560S0200000_35.l1).N).contains((InterfaceC1767150vyg) aLambdaS560S0200000_35.l0)) {
            ((ArrayList) ((BizApiCameraController) aLambdaS560S0200000_35.l1).N).add((InterfaceC1767150vyg) aLambdaS560S0200000_35.l0);
        }
        BizApiCameraController bizApiCameraController = (BizApiCameraController) aLambdaS560S0200000_35.l1;
        if (bizApiCameraController.z > 0.0f && (i = bizApiCameraController.r) > 0 && bizApiCameraController.p) {
            InterfaceC1767150vyg interfaceC1767150vyg = (InterfaceC1767150vyg) aLambdaS560S0200000_35.l0;
            bizApiCameraController.getClass();
            BizApiCameraController bizApiCameraController2 = (BizApiCameraController) aLambdaS560S0200000_35.l1;
            interfaceC1767150vyg.onZoomSupport(i, true, false, bizApiCameraController2.z, bizApiCameraController2.D);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Activity currentActivity = ((InnerJoinUnionGroupApiHandler) aLambdaS560S0200000_35.l1).getContext().getCurrentActivity();
        if (currentActivity != null) {
            final InnerJoinUnionGroupApiHandler innerJoinUnionGroupApiHandler = (InnerJoinUnionGroupApiHandler) aLambdaS560S0200000_35.l1;
            C1808460x3J c1808460x3J = (C1808460x3J) aLambdaS560S0200000_35.l0;
            final C492770JEa c492770JEaTurnToPortrait = innerJoinUnionGroupApiHandler.turnToPortrait();
            BdpImGroupService bdpImGroupService = (BdpImGroupService) BdpManager.getInst().getService(BdpImGroupService.class);
            String str = c1808460x3J.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.cid");
            String str2 = c1808460x3J.LIZJ;
            Integer num = c1808460x3J.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(num, "paramParser.secret_type");
            int iIntValue = num.intValue();
            String str3 = c1808460x3J.LJ;
            Intrinsics.checkNotNullExpressionValue(str3, "paramParser.enter_method");
            String str4 = c1808460x3J.LJFF;
            Intrinsics.checkNotNullExpressionValue(str4, "paramParser.enter_from");
            Integer num2 = c1808460x3J.LJI;
            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.source_type");
            bdpImGroupService.joinUnionGroup(currentActivity, str, str2, iIntValue, str3, str4, num2.intValue(), new BdpImGroupService.JoinUnionGroupListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.InnerJoinUnionGroupApiHandler$handleApi$1$1$1
                @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener
                public void onDismiss() {
                }

                @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener
                public void onCancel() {
                    innerJoinUnionGroupApiHandler.tryReverseOrientation(c492770JEaTurnToPortrait);
                    innerJoinUnionGroupApiHandler.callbackFailCancel();
                }

                @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener
                public void onSuccess() {
                    innerJoinUnionGroupApiHandler.tryReverseOrientation(c492770JEaTurnToPortrait);
                    innerJoinUnionGroupApiHandler.callbackOk();
                }

                @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener
                public void onFailed(int i, int i2, String errorType, String str5) {
                    String str6 = str5;
                    Intrinsics.checkNotNullParameter(errorType, "errorType");
                    innerJoinUnionGroupApiHandler.tryReverseOrientation(c492770JEaTurnToPortrait);
                    InnerJoinUnionGroupApiHandler innerJoinUnionGroupApiHandler2 = innerJoinUnionGroupApiHandler;
                    ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                    String apiName = innerJoinUnionGroupApiHandler2.getApiName();
                    if (str6 == null) {
                        str6 = "";
                    }
                    innerJoinUnionGroupApiHandler2.callbackData(companion.createFail(apiName, str6, i, i2, errorType).build());
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Application applicationContext = ((CreateInteractiveButtonApiHandler) aLambdaS560S0200000_35.l1).getContext().getApplicationContext();
        List<String> list = (List) aLambdaS560S0200000_35.l0;
        if (list != null && !list.isEmpty()) {
            for (final String str : list) {
                final ImageView imageView = new ImageView(applicationContext);
                try {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(str);
                    bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0wk4
                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                        public final void onSuccess() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(imageView.hashCode());
                            sb.append("preload succeed.");
                            sb.append(str);
                            AppBrandLogger.d("tmg_GameButtonHelper", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                        public final void onFail(Exception exc) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(imageView.hashCode());
                            sb.append("preload failed.");
                            sb.append(str);
                            AppBrandLogger.e("tmg_GameButtonHelper", StringBuilderCache.release(sb));
                        }
                    });
                    bdpLoadImageOptions.into(imageView);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(applicationContext, bdpLoadImageOptions);
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.gam.gam63", "preima", "java/lang/RuntimeException", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("tmg_GameButtonHelper", "preload error", e);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS560S0200000_35 aLambdaS560S0200000_35) throws JSONException {
        String str;
        FpsTracer fpsTracer = ((C1777400wFD) aLambdaS560S0200000_35.l1).LJFF;
        if (fpsTracer != null) {
            fpsTracer.stop();
        }
        C1777150wEo.LIZIZ = System.nanoTime();
        if (((C1777400wFD) aLambdaS560S0200000_35.l1).LJI && C1777150wEo.LIZ > 0) {
            long j = C1777150wEo.LIZIZ;
            if (j > 0) {
                long j2 = (j - C1777150wEo.LIZ) / 1000000;
                JSONObject jSONObject = new JSONObject();
                if (((C1777350wF8) aLambdaS560S0200000_35.l0).LIZ == 0) {
                    str = "default";
                } else {
                    str = "change";
                }
                jSONObject.put("edit_type", str);
                jSONObject.put("elapse", j2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Resources resources;
        Configuration configuration;
        RankListDialogV2 rankListDialogV2 = new RankListDialogV2(((RankServiceImpl) aLambdaS560S0200000_35.l1).getAppContext(), (C1808990x4A) aLambdaS560S0200000_35.l0);
        rankListDialogV2.setCustomDismissListener(new ADListenerS717S0100000_35((RankServiceImpl) aLambdaS560S0200000_35.l1, 2));
        Activity currentActivity = ((RankServiceImpl) aLambdaS560S0200000_35.l1).getAppContext().getCurrentActivity();
        if (currentActivity != null && (resources = currentActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 1) {
            rankListDialogV2.setStyle(0, R.style.__res_0x7f1204cb);
            Activity currentActivity2 = ((RankServiceImpl) aLambdaS560S0200000_35.l1).getAppContext().getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            rankListDialogV2.showDialog((FragmentActivity) currentActivity2);
        } else {
            rankListDialogV2.setStyle(0, R.style.__res_0x7f1204cc);
            Activity currentActivity3 = ((RankServiceImpl) aLambdaS560S0200000_35.l1).getAppContext().getCurrentActivity();
            if (currentActivity3 != null) {
                rankListDialogV2.showDialog((FragmentActivity) currentActivity3);
            }
        }
        ((RankServiceImpl) aLambdaS560S0200000_35.l1).tryShowTipDialog();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        try {
            NativeComponentService nativeComponentService = (NativeComponentService) ((RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(NativeComponentService.class);
            Integer num = ((AbsRemoveVideoPlayerApiHandler.ParamParser) aLambdaS560S0200000_35.l0).videoPlayerId;
            Intrinsics.checkNotNullExpressionValue(num, "paramParser.videoPlayerId");
            nativeComponentService.destroyComponent(num.intValue(), null);
            ((RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).callbackOk();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.vi.RemoveVideoPlayerApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String str = ((RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).LIZ;
            Object[] objArr = new Object[1];
            String message = e.getMessage();
            String str2 = "";
            if (message == null) {
                message = "";
            }
            objArr[0] = message;
            C0JTV.LIZJ(str, objArr);
            RemoveVideoPlayerApiHandler removeVideoPlayerApiHandler = (RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1;
            String message2 = e.getMessage();
            if (message2 != null) {
                str2 = message2;
            }
            removeVideoPlayerApiHandler.callbackUnknownError(str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        int i;
        if (!((ArrayList) ((VECameraController) aLambdaS560S0200000_35.l1).U).contains((InterfaceC1767150vyg) aLambdaS560S0200000_35.l0)) {
            ((ArrayList) ((VECameraController) aLambdaS560S0200000_35.l1).U).add((InterfaceC1767150vyg) aLambdaS560S0200000_35.l0);
        }
        VECameraController vECameraController = (VECameraController) aLambdaS560S0200000_35.l1;
        if (vECameraController.D > 0.0f && (i = vECameraController.u) > 0 && vECameraController.f8357t) {
            InterfaceC1767150vyg interfaceC1767150vyg = (InterfaceC1767150vyg) aLambdaS560S0200000_35.l0;
            vECameraController.getClass();
            VECameraController vECameraController2 = (VECameraController) aLambdaS560S0200000_35.l1;
            interfaceC1767150vyg.onZoomSupport(i, true, false, vECameraController2.D, vECameraController2.K);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        String str = ((PzEngine) aLambdaS560S0200000_35.l1).LIZIZ;
        List list = (List) aLambdaS560S0200000_35.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1790950wb4) it.next()).id());
        }
        c2254751D6w.LIZLLL(str, new C968660bCn(str, arrayList, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        if (C0Z8X.LIZ((Context) aLambdaS560S0200000_35.l0)) {
            return new LinearGradient(((VosMaskView) aLambdaS560S0200000_35.l1).getWidth(), 0.0f, 0.0f, ((VosMaskView) aLambdaS560S0200000_35.l1).getHeight(), ((VosMaskView) aLambdaS560S0200000_35.l1).getDarkColors(), ((VosMaskView) aLambdaS560S0200000_35.l1).getDarkPositions(), Shader.TileMode.CLAMP);
        }
        return new LinearGradient(((VosMaskView) aLambdaS560S0200000_35.l1).getWidth(), 0.0f, 0.0f, ((VosMaskView) aLambdaS560S0200000_35.l1).getHeight(), ((VosMaskView) aLambdaS560S0200000_35.l1).getLightColors(), ((VosMaskView) aLambdaS560S0200000_35.l1).getLightPositions(), Shader.TileMode.CLAMP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Boolean boolValueOf;
        MomentShootEventCenter momentShootEventCenter;
        MomentShootViewModel momentShootViewModel = ((ImShootView) aLambdaS560S0200000_35.l0).k;
        if (momentShootViewModel != null) {
            boolValueOf = Boolean.valueOf(momentShootViewModel.gl1());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            ((ImShootView$recordCallback$1) aLambdaS560S0200000_35.l1).onRecordFail(-2);
        } else {
            C1773040w8B.LIZIZ();
        }
        C1771210w5E c1771210w5E = ((ImShootView) aLambdaS560S0200000_35.l0).r;
        if (c1771210w5E != null && (momentShootEventCenter = c1771210w5E.b) != null) {
            momentShootEventCenter.LIZ.onNext(1);
        }
        Keva keva = C1771910w6M.LIZ;
        keva.storeInt("camera_record_guide_show_times", keva.getInt("camera_record_guide_show_times", 0) + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getVideoEngine], videoEngineMap[");
        sb.append(((C1797010wkq) aLambdaS560S0200000_35.l1).LIZ);
        sb.append("], engine = ");
        sb.append(System.identityHashCode((TTVideoEngine) aLambdaS560S0200000_35.l0));
        sb.append(", videoItem = ");
        sb.append((C1797010wkq) aLambdaS560S0200000_35.l1);
        sb.append('\n');
        ToolsLogUtil.d(recordInspire, "InspireVideoCoverPlayer", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getVideoEngine], videoEngineMap[");
        sb.append(((C1797010wkq) aLambdaS560S0200000_35.l1).LIZ);
        sb.append("], engine = ");
        sb.append(System.identityHashCode((TTVideoEngine) aLambdaS560S0200000_35.l0));
        sb.append(", videoItem = ");
        sb.append((C1797010wkq) aLambdaS560S0200000_35.l1);
        sb.append('\n');
        ToolsLogUtil.d(recordInspire, "InspireVideoCoverPlayer", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("launchApp check");
            sb.append(((com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy) aLambdaS560S0200000_35.l1).mLaunchSuccess);
            BdpLogger.d("LaunchAppStrategy", StringBuilderCache.release(sb));
        }
        if (((com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy) aLambdaS560S0200000_35.l1).mLaunchSuccess) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LaunchAppStrategy", "launchApp success");
            }
            LaunchAppStrategyManager.ResultCallback resultCallback = (LaunchAppStrategyManager.ResultCallback) aLambdaS560S0200000_35.l0;
            if (resultCallback != null) {
                resultCallback.onResult(LaunchAppStrategyManager.ResultType.LAUNCH_OK, "launchApp success");
            }
            LaunchAppEventUtil.INSTANCE.reportLaunchResult(((com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy) aLambdaS560S0200000_35.l1).getAppContext(), "success", "");
        } else {
            LaunchAppStrategyManager.ResultCallback resultCallback2 = (LaunchAppStrategyManager.ResultCallback) aLambdaS560S0200000_35.l0;
            if (resultCallback2 != null) {
                resultCallback2.onResult(LaunchAppStrategyManager.ResultType.LAUNCH_FAIL, "launch error");
            }
            LaunchAppEventUtil.INSTANCE.reportLaunchResult(((com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy) aLambdaS560S0200000_35.l1).getAppContext(), "fail", "launch error");
        }
        ((com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy) aLambdaS560S0200000_35.l1).unregisterActivityLifecycleCallbacks();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        int iIntValue;
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponent;
        com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((RemoveLivePlayerApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.LIVE_PLAYER)) {
            com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService2 = (com.tt.miniapp.component.nativeview.NativeComponentService) ((RemoveLivePlayerApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
            String str = ((C1796680wkJ) aLambdaS560S0200000_35.l0).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.livePlayerId");
            extendOperateResultDestroyComponent = nativeComponentService2.destroyComponentV1(str);
        } else {
            String str2 = ((C1796680wkJ) aLambdaS560S0200000_35.l0).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.livePlayerId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(str2);
            if (numMapToViewId != null) {
                iIntValue = numMapToViewId.intValue();
            } else {
                iIntValue = -1;
            }
            extendOperateResultDestroyComponent = ((com.tt.miniapp.component.nativeview.NativeComponentService) ((RemoveLivePlayerApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class)).destroyComponent(iIntValue, null);
        }
        if (extendOperateResultDestroyComponent.getFailType() == NativeComponentService.ComponentServiceError.COMPONENT_NOT_FOUND) {
            ((RemoveLivePlayerApiHandler) aLambdaS560S0200000_35.l1).callbackLivePlayerIdInvalid();
        } else {
            ((RemoveLivePlayerApiHandler) aLambdaS560S0200000_35.l1).callbackOk();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService;
        try {
            nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((RemoveRtcRoomApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.rt.apihandler.RemoveRtcRoomApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppRtc", e);
            ((RemoveRtcRoomApiHandler) aLambdaS560S0200000_35.l1).callbackInternalError("internal error");
        }
        if (!nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.RTC_ROOM)) {
            String str = ((C1793730wfY) aLambdaS560S0200000_35.l0).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.rtcId");
            Integer numRemoveEmbedIdToViewIdMap = nativeComponentService.removeEmbedIdToViewIdMap(str);
            if (numRemoveEmbedIdToViewIdMap != null) {
                nativeComponentService.destroyComponent(numRemoveEmbedIdToViewIdMap.intValue(), null);
            }
            return Unit.INSTANCE;
        }
        String str2 = ((C1793730wfY) aLambdaS560S0200000_35.l0).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.rtcId");
        nativeComponentService.destroyComponentV1(str2);
        ((RemoveRtcRoomApiHandler) aLambdaS560S0200000_35.l1).callbackOk();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        DarkWaterMarkLayout darkWaterMarkLayout = (DarkWaterMarkLayout) aLambdaS560S0200000_35.l1;
        darkWaterMarkLayout.imageUrlList = (List) aLambdaS560S0200000_35.l0;
        darkWaterMarkLayout.showingImageIndex = -1;
        String nextUrl = darkWaterMarkLayout.getNextUrl();
        if (nextUrl != null) {
            DarkWaterMarkLayout darkWaterMarkLayout2 = (DarkWaterMarkLayout) aLambdaS560S0200000_35.l1;
            ImageView imageView = darkWaterMarkLayout2.imageView;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                imageView = null;
            }
            com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(imageView, 0);
            darkWaterMarkLayout2.performLoadImage(nextUrl);
            if (darkWaterMarkLayout2.multiImage()) {
                QmiHandler.removeMessages2(darkWaterMarkLayout2.getHandler(), 1001);
                darkWaterMarkLayout2.getHandler().sendEmptyMessageDelayed(1001, 5000L);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        CharSequence text;
        try {
            Object systemService = ((BdpAppContext) aLambdaS560S0200000_35.l1).getApplicationContext().getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            BpeaExtendDataResult<ClipData> primaryClip = ((BdpBpeaClipboardService) BdpManager.getInst().getService(BdpBpeaClipboardService.class)).getPrimaryClip((ClipboardManager) systemService, "bpea-miniapp_clipboard_data_getPrimaryClip");
            if (!primaryClip.isSccuess()) {
                ((SimpleDataFetchListener) aLambdaS560S0200000_35.l0).onCompleted(DataFetchResult.Companion.createInternalError(primaryClip.getErrMsg()));
            } else {
                ClipData data = primaryClip.getData();
                if (data != null && data.getItemCount() > 0 && (text = data.getItemAt(0).getText()) != null) {
                    ((SimpleDataFetchListener) aLambdaS560S0200000_35.l0).onCompleted(DataFetchResult.Companion.createOK(text.toString()));
                } else {
                    ((SimpleDataFetchListener) aLambdaS560S0200000_35.l0).onCompleted(DataFetchResult.Companion.createOK(""));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.se.pro12.dev.DeviceServiceCn$mClipboardManager$1$getClipboardData$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((SimpleDataFetchListener) aLambdaS560S0200000_35.l0).onCompleted(DataFetchResult.Companion.createNativeException(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        Fragment fragment = ((NowCameraPublishView) aLambdaS560S0200000_35.l1).B;
        Fragment fragment2 = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostFragment");
            fragment = null;
        }
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Fragment fragment3 = ((NowCameraPublishView) aLambdaS560S0200000_35.l1).B;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostFragment");
            fragment3 = null;
        }
        FragmentActivity fragmentActivityRequireActivity = fragment3.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Fragment fragment4 = ((NowCameraPublishView) aLambdaS560S0200000_35.l1).B;
        if (fragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostFragment");
        } else {
            fragment2 = fragment4;
        }
        View view = (View) aLambdaS560S0200000_35.l0;
        NowCameraPublishView nowCameraPublishView = (NowCameraPublishView) aLambdaS560S0200000_35.l1;
        ImageView imageViewLIZIZ = nowCameraPublishView.r.LIZIZ();
        NowCameraPublishView nowCameraPublishView2 = (NowCameraPublishView) aLambdaS560S0200000_35.l1;
        FrameLayout frameLayout = nowCameraPublishView2.I;
        NowShootViewModel nowShootViewModel = nowCameraPublishView2.u;
        NowCameraStageViewModel nowCameraStageViewModel = nowCameraPublishView2.s;
        NowPublishViewModel nowPublishViewModel = nowCameraPublishView2.f5243t;
        C1771650w5w topNavigationBarViewModel = nowCameraPublishView2.getTopNavigationBarViewModel();
        NowCameraPublishView nowCameraPublishView3 = (NowCameraPublishView) aLambdaS560S0200000_35.l1;
        C1772500w7J c1772500w7J = new C1772500w7J(contextRequireContext, fragmentActivityRequireActivity, fragment2, view, nowCameraPublishView, imageViewLIZIZ, frameLayout, nowShootViewModel, nowCameraStageViewModel, nowPublishViewModel, topNavigationBarViewModel, nowCameraPublishView3.a, new ALambdaS866S0100000_35(nowCameraPublishView3, 26), new ALambdaS866S0100000_35((NowCameraPublishView) aLambdaS560S0200000_35.l1, 27));
        ((NowCameraPublishView) aLambdaS560S0200000_35.l1).f5241J = c1772500w7J;
        return c1772500w7J;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((AlbumAutoFileBottomDialog) aLambdaS560S0200000_35.l1);
        for (MediaModel mediaModel : (List) aLambdaS560S0200000_35.l0) {
            if (mediaModel.getFileLocalUriPath() != null) {
                AlbumAutoFileBottomDialog albumAutoFileBottomDialog = (AlbumAutoFileBottomDialog) aLambdaS560S0200000_35.l1;
                Uri uri = FileAdapterUtils.LJII(mediaModel.getFileLocalUriPath());
                AlbumAutoFilmLoadingUi loadingUI = albumAutoFileBottomDialog.getLoadingUI();
                loadingUI.getClass();
                Intrinsics.checkNotNullParameter(uri, "uri");
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                SmartImageView smartImageView = loadingUI.LJ;
                Intrinsics.checkNotNull(smartImageView);
                lightenImageRequestBuilderLIZJ.into(smartImageView);
                lightenImageRequestBuilderLIZJ.resize(((Number) loadingUI.LJIILJJIL.getValue()).intValue(), ((Number) loadingUI.LJIILJJIL.getValue()).intValue());
                lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.RGB_565);
                lightenImageRequestBuilderLIZJ.display();
                ((AlbumAutoFileBottomDialog) aLambdaS560S0200000_35.l1).getMainHandler().post(((AlbumAutoFileBottomDialog) aLambdaS560S0200000_35.l1).getRunnable());
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponentV1;
        Integer num = ((C1796690wkK) aLambdaS560S0200000_35.l0).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.webviewId");
        int iIntValue = num.intValue();
        if (ComponentConfig.Companion.getDisableComponentApiOptimize()) {
            com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((DestroyLivePreviewApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
            Integer num2 = ((C1796690wkK) aLambdaS560S0200000_35.l0).LIZJ;
            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.livePreviewId");
            extendOperateResultDestroyComponentV1 = nativeComponentService.destroyComponent(num2.intValue(), null);
        } else {
            extendOperateResultDestroyComponentV1 = ((com.tt.miniapp.component.nativeview.NativeComponentService) ((DestroyLivePreviewApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class)).destroyComponentV1(String.valueOf(((C1796690wkK) aLambdaS560S0200000_35.l0).LIZJ.intValue()));
        }
        if (extendOperateResultDestroyComponentV1.getFailType() == NativeComponentService.ComponentServiceError.COMPONENT_NOT_FOUND) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleApi: webviewId invalid, webviewId = ");
            sb.append(((C1796690wkK) aLambdaS560S0200000_35.l0).LIZIZ.intValue());
            BdpLogger.e("api_DestroyLivePreviewApiHa", StringBuilderCache.release(sb));
            ((DestroyLivePreviewApiHandler) aLambdaS560S0200000_35.l1).publishEventToJscAndWebView(iIntValue, new LivePreviewEvents.OnPreviewErrorEvent(19, "webviewId not found"));
        }
        BdpLogger.i("api_DestroyLivePreviewApiHa", "destroy live preview success");
        ((DestroyLivePreviewApiHandler) aLambdaS560S0200000_35.l1).callbackOk();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService;
        try {
            nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.RemoveVideoPlayerApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String tag = ((com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).getTag();
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).getTag());
            sb.append(", ");
            String message = e.getMessage();
            String str = "";
            if (message == null) {
                message = "";
            }
            sb.append(message);
            objArr[0] = StringBuilderCache.release(sb);
            DebugUtil.logOrThrow(tag, objArr);
            com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler removeVideoPlayerApiHandler = (com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1;
            String message2 = e.getMessage();
            if (message2 != null) {
                str = message2;
            }
            removeVideoPlayerApiHandler.callbackUnknownError(str);
        }
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.VIDEO)) {
            ((com.tt.miniapp.component.nativeview.NativeComponentService) ((com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class)).destroyComponentV1(TTVideoPrerender.INSTANCE.getNewVideoId(((C1793780wfd) aLambdaS560S0200000_35.l0).LIZIZ));
        } else {
            String str2 = ((C1793780wfd) aLambdaS560S0200000_35.l0).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.videoId");
            Integer numRemoveEmbedIdToViewIdMap = nativeComponentService.removeEmbedIdToViewIdMap(str2);
            if (numRemoveEmbedIdToViewIdMap != null) {
                ((com.tt.miniapp.component.nativeview.NativeComponentService) ((com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class)).destroyComponent(numRemoveEmbedIdToViewIdMap.intValue(), null);
            }
            return Unit.INSTANCE;
        }
        ((com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler) aLambdaS560S0200000_35.l1).callbackOk();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        String str = ((TTVideoPrerender.PrerenderTask) aLambdaS560S0200000_35.l1).getVideoModelWrap().videoId;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoId: ");
            sb.append(str);
            sb.append(", prerender id: ");
            sb.append(((TTVideoPrerender.PrerenderTask) aLambdaS560S0200000_35.l1).getPrerenderId());
            sb.append(", start create prerender component");
            VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb));
            com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((BdpAppContext) aLambdaS560S0200000_35.l0).getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.VIDEO;
            nativeComponentService.setComponentExperiment(nativeComponent, ((TTVideoPrerender.PrerenderTask) aLambdaS560S0200000_35.l1).getParams());
            ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponentV1 = nativeComponentService.createComponentV1(((TTVideoPrerender.PrerenderTask) aLambdaS560S0200000_35.l1).getPrerenderId(), ((TTVideoPrerender.PrerenderTask) aLambdaS560S0200000_35.l1).getWebViewId(), nativeComponent, ParamsProvider.Companion.from(((TTVideoPrerender.PrerenderTask) aLambdaS560S0200000_35.l1).getParams()));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("videoId: ");
            sb2.append(str);
            sb2.append(", prerender id: ");
            sb2.append(((TTVideoPrerender.PrerenderTask) aLambdaS560S0200000_35.l1).getPrerenderId());
            sb2.append(", performPrerenderTask, isSuccess: ");
            sb2.append(extendDataFetchResultCreateComponentV1.isSuccess());
            sb2.append(", errMsg: ");
            sb2.append(extendDataFetchResultCreateComponentV1.getErrMsg());
            VideoLogger.i("TTVideoPrerender", StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.pre7.TTVideoPrerender$performPrerenderTask$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("videoId: ");
            sb3.append(str);
            sb3.append(", prerender id: ");
            sb3.append(((TTVideoPrerender.PrerenderTask) aLambdaS560S0200000_35.l1).getPrerenderId());
            sb3.append(", performPrerenderTask error: ");
            sb3.append(Log.getStackTraceString(e));
            VideoLogger.logOrThrow("TTVideoPrerender", StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        JumpAdImageHelper jumpAdImageHelper = JumpAdImageHelper.INSTANCE;
        if (jumpAdImageHelper.getRequestEd()) {
            ((VideoServiceImpl.GetImageCallback) aLambdaS560S0200000_35.l1).onGet(jumpAdImageHelper.getJumpAdImage());
        } else {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
            try {
                byte[] image = ImageUtil.readImage("https://p3-developer-sign.bytemaimg.com/tos-cn-i-zptclditwk/566c5579daca36a00bd20ef8ad795af8.png~tplv-ke512zj2cu-jpg.jpeg?x-expires=2007698593&x-signature=wGXGLjZhDle8twunRegzo9a1X%2FU%3D");
                if (image != null && image.length != 0) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(image, 0, image.length, options);
                    int screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(((BdpAppContext) aLambdaS560S0200000_35.l0).getCurrentActivity());
                    int i = options.outHeight;
                    int i2 = options.outWidth;
                    options.inSampleSize = ImageUtil.calculateInSampleSize(i2, i, screenAvailableWidth, (int) (((screenAvailableWidth * i) * 1.0f) / i2));
                    options.inJustDecodeBounds = false;
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(image, 0, image.length, options);
                }
                jumpAdImageHelper.setJumpAdImage(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                jumpAdImageHelper.setRequestEd(true);
                ((VideoServiceImpl.GetImageCallback) aLambdaS560S0200000_35.l1).onGet(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.vi.JumpAdImageHelper$getAJumpAdImage$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("JumpAdImageHelper", e);
                JumpAdImageHelper.INSTANCE.setRequestEd(true);
                ((VideoServiceImpl.GetImageCallback) aLambdaS560S0200000_35.l1).onGet(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        String schema;
        String schema2;
        JSONObject jSONObject = (JSONObject) aLambdaS560S0200000_35.l0;
        if (jSONObject == null) {
            BdpLogger.i("LiveShelfAnchorView", "page config is null");
            ((LiveShelfAnchorView) aLambdaS560S0200000_35.l1).LJFF();
        } else {
            ((LiveShelfAnchorView) aLambdaS560S0200000_35.l1).LJFF = jSONObject.optBoolean("isModify");
            ((LiveShelfAnchorView) aLambdaS560S0200000_35.l1).LJI = ((JSONObject) aLambdaS560S0200000_35.l0).optInt("mountedPageNum");
            ((LiveShelfAnchorView) aLambdaS560S0200000_35.l1).LJII = ((JSONObject) aLambdaS560S0200000_35.l0).optLong("roomId");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final LiveShelfAnchorView liveShelfAnchorView = (LiveShelfAnchorView) aLambdaS560S0200000_35.l1;
            final JSONObject jSONObject2 = (JSONObject) aLambdaS560S0200000_35.l0;
            Function1<GetPresetCardResponse, Unit> function1 = new Function1<GetPresetCardResponse, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView$updateInner$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.miniapp.bdp.api.GetPresetCardResponse r21) {
                    /*
                        Method dump skipped, instructions count: 803
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView$updateInner$1$1$1.invoke(java.lang.Object):java.lang.Object");
                }
            };
            final ALambdaS39S0100100_11 aLambdaS39S0100100_11 = new ALambdaS39S0100100_11((LiveShelfAnchorView) aLambdaS560S0200000_35.l1, jCurrentTimeMillis, 2);
            String appId = liveShelfAnchorView.LIZIZ.getAppInfo().getAppId();
            SchemaInfo schemeInfo = liveShelfAnchorView.LIZIZ.getAppInfo().getSchemeInfo();
            String str = "";
            if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                schema = "";
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
            builder.startPageAndQuery(liveShelfAnchorView.LIZJ(), new JSONObject());
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null && (schema2 = schemaInfoBuild.toSchema()) != null) {
                str = schema2;
            }
            String strLJIILLIIL = liveShelfAnchorView.LJIILLIIL(liveShelfAnchorView.LIZJ());
            LiveShelfApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(true).createBuilder("https://webcast.amemv.com").build().create(LiveShelfApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            Observable<Response<GetPresetCardResponse>> observableObserveOn = ((LiveShelfApi) objCreate).getPresetCard(appId, str, strLJIILLIIL).subscribeOn(Schedulers.io()).timeout(ProductShelfConfigSettings.INSTANCE.getProductShelfConfig().getTimeoutTime(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            final ALambdaS508S0200000_35 aLambdaS508S0200000_35 = new ALambdaS508S0200000_35(function1, (Function1<? super GetPresetCardResponse, Unit>) aLambdaS39S0100100_11, (Function1<? super Throwable, Unit>) 28);
            Consumer<? super Response<GetPresetCardResponse>> consumer = new Consumer(aLambdaS508S0200000_35) { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView$sam$io_reactivex_functions_Consumer$0
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS508S0200000_35, "function");
                    this.a = aLambdaS508S0200000_35;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            };
            final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView$fetchPresetCard$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Object obj;
                    Throwable th2 = th;
                    Object[] objArr = new Object[1];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch preset card error: ");
                    if (th2 != null) {
                        obj = th2;
                    } else {
                        obj = "null";
                    }
                    sb.append(obj);
                    objArr[0] = StringBuilderCache.release(sb);
                    BdpLogger.e("LiveShelfAnchorView", objArr);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("current thread: ");
                    sb2.append(ThreadMethodProxy.currentThread());
                    BdpLogger.d("LiveShelfAnchorView", StringBuilderCache.release(sb2));
                    aLambdaS39S0100100_11.invoke(th2);
                    return Unit.INSTANCE;
                }
            };
            liveShelfAnchorView.LJIIIIZZ = observableObserveOn.subscribe(consumer, new Consumer(function12) { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView$sam$io_reactivex_functions_Consumer$0
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS560S0200000_35 aLambdaS560S0200000_35) {
        ((AwemeUserCardView) aLambdaS560S0200000_35.l1).setHasFollowed(((AwemeUserInfoModel) aLambdaS560S0200000_35.l0).getHasFollowed());
        AwemeUserCardView awemeUserCardView = (AwemeUserCardView) aLambdaS560S0200000_35.l1;
        awemeUserCardView.changeFollowBtnStyle(awemeUserCardView.getHasFollowed());
        ((AwemeUserCardView) aLambdaS560S0200000_35.l1).getTvNickname().setText(((AwemeUserInfoModel) aLambdaS560S0200000_35.l0).getNickName());
        TextView tvNickname = ((AwemeUserCardView) aLambdaS560S0200000_35.l1).getTvNickname();
        final AwemeUserCardView awemeUserCardView2 = (AwemeUserCardView) aLambdaS560S0200000_35.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tvNickname, new View.OnClickListener() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserCardView$setUpUserData$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$1__onClick$___twin___(View view) {
                awemeUserCardView2.onNicknameClick();
                awemeUserCardView2.getReporter().reportCardClick(awemeUserCardView2.isFixed(), "nickname");
            }

            public static void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AwemeUserCardView$setUpUserData$1$1 awemeUserCardView$setUpUserData$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(awemeUserCardView$setUpUserData$1$1, view);
                } else {
                    OperateMonitor.onClick(view, awemeUserCardView$setUpUserData$1$1.getClass().getName());
                    com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(awemeUserCardView$setUpUserData$1$1, view);
                }
            }

            public static void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AwemeUserCardView$setUpUserData$1$1 awemeUserCardView$setUpUserData$1$1, View view) {
                String simpleName;
                awemeUserCardView$setUpUserData$1$1.com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(awemeUserCardView$setUpUserData$1$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.awemeuser.AwemeUserCardView$setUpUserData$1$1", "com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AwemeUserCardView) aLambdaS560S0200000_35.l1).getFollowPanelLayout(), R.id.mmg);
        int i = imageView.getLayoutParams().width / 2;
        if (((AwemeUserInfoModel) aLambdaS560S0200000_35.l0).getAvatar().length() > 0) {
            BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Application context = ((AwemeUserCardView) aLambdaS560S0200000_35.l1).getContext();
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(((AwemeUserInfoModel) aLambdaS560S0200000_35.l0).getAvatar());
            bdpLoadImageOptions.into(imageView);
            bdpLoadImageOptions.angle(com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(((AwemeUserCardView) aLambdaS560S0200000_35.l1).getContext(), i));
            bdpImageService.loadImage(context, bdpLoadImageOptions);
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f08465c);
        }
        final AwemeUserCardView awemeUserCardView3 = (AwemeUserCardView) aLambdaS560S0200000_35.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserCardView$setUpUserData$1$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$2__onClick$___twin___(View view) {
                awemeUserCardView3.onAvatarClick();
                awemeUserCardView3.getReporter().reportCardClick(awemeUserCardView3.isFixed(), "head");
            }

            public static void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AwemeUserCardView$setUpUserData$1$2 awemeUserCardView$setUpUserData$1$2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(awemeUserCardView$setUpUserData$1$2, view);
                } else {
                    OperateMonitor.onClick(view, awemeUserCardView$setUpUserData$1$2.getClass().getName());
                    com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(awemeUserCardView$setUpUserData$1$2, view);
                }
            }

            public static void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AwemeUserCardView$setUpUserData$1$2 awemeUserCardView$setUpUserData$1$2, View view) {
                String simpleName;
                awemeUserCardView$setUpUserData$1$2.com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(awemeUserCardView$setUpUserData$1$2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.awemeuser.AwemeUserCardView$setUpUserData$1$2", "com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((AwemeUserCardView) aLambdaS560S0200000_35.l1).getTvFollowTip().setVisibility(0);
        ((AwemeUserCardView) aLambdaS560S0200000_35.l1).getBtnFollow().setVisibility(0);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AwemeUserCardView) aLambdaS560S0200000_35.l1).getFollowPanelLayout(), R.id.lna)).setImageResource(AwemeUIUtil.INSTANCE.getVerifyIconResId(((AwemeUserInfoModel) aLambdaS560S0200000_35.l0).getVerifyType()));
        TextView btnFollow = ((AwemeUserCardView) aLambdaS560S0200000_35.l1).getBtnFollow();
        final AwemeUserCardView awemeUserCardView4 = (AwemeUserCardView) aLambdaS560S0200000_35.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnFollow, new View.OnClickListener() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserCardView$setUpUserData$1$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$3__onClick$___twin___(View view) {
                String str;
                awemeUserCardView4.onFollowClick();
                AwemeUserCardReporter reporter = awemeUserCardView4.getReporter();
                boolean zIsFixed = awemeUserCardView4.isFixed();
                if (awemeUserCardView4.getHasFollowed()) {
                    str = "unfollow";
                } else {
                    str = "follow";
                }
                reporter.reportCardClick(zIsFixed, str);
            }

            public static void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AwemeUserCardView$setUpUserData$1$3 awemeUserCardView$setUpUserData$1$3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(awemeUserCardView$setUpUserData$1$3, view);
                } else {
                    OperateMonitor.onClick(view, awemeUserCardView$setUpUserData$1$3.getClass().getName());
                    com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(awemeUserCardView$setUpUserData$1$3, view);
                }
            }

            public static void com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AwemeUserCardView$setUpUserData$1$3 awemeUserCardView$setUpUserData$1$3, View view) {
                String simpleName;
                awemeUserCardView$setUpUserData$1$3.com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(awemeUserCardView$setUpUserData$1$3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.awemeuser.AwemeUserCardView$setUpUserData$1$3", "com_tt_miniapp_component_awemeuser_AwemeUserCardView$setUpUserData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy launchAppStrategy, LaunchAppStrategyManager.ResultCallback resultCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = launchAppStrategy;
        this.l0 = resultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(C1772220w6r c1772220w6r, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1772220w6r;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(PreviewViewHelper previewViewHelper, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewViewHelper;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(AlbumAutoFileBottomDialog albumAutoFileBottomDialog, AlbumAutoFileBottomDialog albumAutoFileBottomDialog2, List<? extends MediaModel> list) {
        super(0);
        this.$t = list;
        this.l1 = albumAutoFileBottomDialog;
        this.l0 = albumAutoFileBottomDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(UserTotalInfoAuthView userTotalInfoAuthView, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = userTotalInfoAuthView;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(C1797010wkq c1797010wkq, TTVideoEngine tTVideoEngine, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1797010wkq;
        this.l0 = tTVideoEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS560S0200000_35(DarkWaterMarkLayout darkWaterMarkLayout, DarkWaterMarkLayout darkWaterMarkLayout2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = darkWaterMarkLayout;
        this.l0 = darkWaterMarkLayout2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS560S0200000_35(UserPrivacyAgreementServiceImpl userPrivacyAgreementServiceImpl, PrivacyAgreementAuthorizeCallback privacyAgreementAuthorizeCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = userPrivacyAgreementServiceImpl;
        this.l0 = privacyAgreementAuthorizeCallback;
    }
}
