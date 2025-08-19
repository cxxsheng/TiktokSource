package kotlin.jvm.internal;

import X.AbstractC1776210wDI;
import X.AbstractC1796310wji;
import X.C0RZE;
import X.C1099204Bn;
import X.C1352030lB8;
import X.C1373670lk2;
import X.C1389660m9p;
import X.C1392630mEc;
import X.C1404370mXY;
import X.C1404390mXa;
import X.C1758640vkx;
import X.C1758650vky;
import X.C1762050vqS;
import X.C1762140vqb;
import X.C1762150vqc;
import X.C1762300vqr;
import X.C1763610vsy;
import X.C1764010vtc;
import X.C1764360vuB;
import X.C1764480vuN;
import X.C1764490vuO;
import X.C1764500vuP;
import X.C1764620vub;
import X.C1764630vuc;
import X.C1764720vul;
import X.C1764750vuo;
import X.C1764760vup;
import X.C1765960vwl;
import X.C1766190vx8;
import X.C1766590vxm;
import X.C1770070w3O;
import X.C1770500w45;
import X.C1770510w46;
import X.C1770650w4K;
import X.C1770930w4m;
import X.C1771120w55;
import X.C1771140w57;
import X.C1771170w5A;
import X.C1771210w5E;
import X.C1771290w5M;
import X.C1771330w5Q;
import X.C1771470w5e;
import X.C1771650w5w;
import X.C1771790w6A;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1771910w6M;
import X.C1771980w6T;
import X.C1772190w6o;
import X.C1772260w6v;
import X.C1772480w7H;
import X.C1772500w7J;
import X.C1772610w7U;
import X.C1772870w7u;
import X.C1773020w89;
import X.C1773140w8L;
import X.C1773870w9W;
import X.C1774070w9q;
import X.C1774080w9r;
import X.C1777140wEn;
import X.C1780390wK2;
import X.C1780660wKT;
import X.C1781100wLB;
import X.C1781110wLC;
import X.C1782930wO8;
import X.C1783740wPR;
import X.C1787420wVN;
import X.C1787450wVQ;
import X.C1789990wZW;
import X.C1790250wZw;
import X.C1792090wcu;
import X.C1795330wi8;
import X.C1797010wkq;
import X.C1800840wr1;
import X.C1807180x1F;
import X.C1809630x5C;
import X.C1810760x71;
import X.C1810770x72;
import X.C1878580ysP;
import X.C1I8K;
import X.C21505118z8;
import X.C2317371Fga;
import X.C486620Ivx;
import X.C496360JRv;
import X.C704230Rd4;
import X.C705400Rex;
import X.C705580RfF;
import X.C769250Tzk;
import X.C958840awx;
import X.InterfaceC1761530vpc;
import X.InterfaceC1764460vuL;
import X.InterfaceC1764730vum;
import X.InterfaceC1765840vwZ;
import X.InterfaceC1765970vwm;
import X.InterfaceC1766900vyH;
import X.InterfaceC1766950vyM;
import X.InterfaceC1771070w50;
import X.InterfaceC1771180w5B;
import X.InterfaceC1772420w7B;
import X.InterfaceC1772730w7g;
import X.InterfaceC1774520wAZ;
import X.InterfaceC1778310wGg;
import X.InterfaceC1787460wVR;
import X.InterfaceC1788980wXt;
import X.InterfaceC1804590wx4;
import X.InterfaceC1807230x1K;
import X.InterfaceC687550QrG;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.media.AudioManager;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility;
import com.byted.mgl.merge.ext.engine.krypton.canvas.LynxKryptonFrameServiceImpl;
import com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonUnityGameLoaderService;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.publish.ratio.PublishRatioComponent;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.BaseFeatureComponent;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.filter.NowCameraFilterComponent;
import com.bytedance.alligator.tools.now.camera.shoot.flash.NowCameraFlashComponent;
import com.bytedance.alligator.tools.now.camera.shoot.gesture.NowCameraGestureLayout;
import com.bytedance.alligator.tools.now.camera.shoot.topright.NewMomentTopRightComponent;
import com.bytedance.alligator.tools.now.camera.ui.NewMomentSettingsDialog;
import com.bytedance.alligator.tools.now.camera.ui.PublishBottomActionLayout;
import com.bytedance.alligator.tools.now.camera.ui.ShootBottomActionLayout;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeBatteryView;
import com.bytedance.android.livesdk.jsbridge.methods.subscribe.AudioRecordHelper;
import com.bytedance.android.livesdk.jsbridge.methods.subscribe.VipRecordMethod;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.app.miniapp.anniex.component.map.LynxMap;
import com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer;
import com.bytedance.bdp.app.miniapp.krypton.KryptonLoaderServiceImpl;
import com.bytedance.bdp.app.miniapp.pkg.config.RefererPolicy;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.im.AuthorizePrivateMessageApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerCheckFollowAwemeStateApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerFollowAwemeUserApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.FollowAwemeUserApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.OpenAwemeUserProfileApiHandler;
import com.bytedance.bdp.app.miniapp.se.debug.filemanager.Node;
import com.bytedance.bdp.app.miniapp.se.debug.filemanager.ProjectSettingFileManagerActivity;
import com.bytedance.bdp.app.miniapp.se.debug.settings.ShowHostSettingsActivity;
import com.bytedance.bdp.app.miniapp.se.debug.settings.ShowSettingsActivity;
import com.bytedance.bdp.app.miniapp.se.subscribe.data.SubscribeMessageCache;
import com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui.HideToastApi;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.InnerAppPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.DefaultValueConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.bdp.service.plug.liveplayer.ttlive.BDPGameLivePlayer;
import com.bytedance.bdp.service.plug.liveplayer.ttlive.BDPLivePlayer;
import com.bytedance.bdp.serviceapi.defaults.map.BdpLocateService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiAudioController;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiEffectComposer;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiEffectController;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiRecorderCallbackRegistry;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiRecorderImpl;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiRecorderSettingsHolder;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderImpl;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.VERecorderCallbackRegistry;
import com.bytedance.creativex.litecam.LiteCamRecorderCallbackRegistry;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController$generateCameraStateListener$1;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController$generateCameraZoomListener$1;
import com.bytedance.creativex.litecam.media.LiteCamVEMediaController;
import com.bytedance.creativex.litecam.preview.view.PreviewViewHelper;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.loki_component.resource.ResourceLoader;
import com.bytedance.ies.android.loki_lynx.LokiLynxView;
import com.bytedance.ies.android.loki_lynx.anniex.LokiAnnieXLynxView;
import com.bytedance.ies.android.loki_sheo.LokiSheoView;
import com.bytedance.ies.dmt.ui.widget.NoteLoadingAnimationView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.phoneinfo.battery.BatteryView;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.keva.Keva;
import com.bytedance.librarian.Librarian;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FloatBallCloseLayout;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sonic.media_recorder.MediaRecorderImpl;
import com.bytedance.timon.calendar.PermissionRequestHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.SimpleDraweeView;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonDownStreamManager;
import com.minigame.merge.miniapp.business.device.DeviceServiceImpl;
import com.minigame.merge.miniapp.business.rank.RankListAdapter;
import com.minigame.merge.miniapp.business.rank.RankListRequester;
import com.minigame.merge.miniapp.game.health.ui.delegate.AntiRealNameAuthDelegate;
import com.minigame.merge.miniapp.log.CpLogServiceImpl;
import com.minigame.merge.miniapp.map.LocationServiceImpl;
import com.minigame.merge.miniapp.net.contextservice.CpRequestServiceImpl;
import com.minigame.merge.miniapp.senser.AccelerometerManager;
import com.minigame.merge.miniapp.senser.CompassManager;
import com.minigame.merge.miniapp.senser.GyroscopeManager;
import com.ss.android.mannor.ability.feedback.FeedbackHelper;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import com.ss.android.ugc.asve.recorder.duet.IDuetController;
import com.ss.android.ugc.asve.recorder.effect.composer.VERecorderComposer;
import com.ss.android.ugc.asve.recorder.media.VEMediaController;
import com.ss.android.ugc.asve.wrap.model.InfiniRecordSegmentData;
import com.ss.android.ugc.asve.wrap.model.VERecordSegmentDataWrap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.QponDownloadStateButton;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.colorring.MomentColorRingStatusManager;
import com.ss.android.ugc.aweme.closefriends.impls.MomentByteBenchServiceImpl;
import com.ss.android.ugc.aweme.closefriends.recorder.filter.MomentEffectRepoImpl;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.MomentCameraRemoteSettings;
import com.ss.android.ugc.aweme.closefriends.runtime.util.ImgResizer;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedCornerMaskView;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.TouchDelegateFrameLayout;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterPlayerParams;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.ShortcutProxyActivity;
import com.ss.android.ugc.aweme.miniluna.idl.user.GetMySubscriptionsResponse;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekBar;
import com.ss.android.ugc.aweme.pizza_impl.PizzaKeva;
import com.ss.android.ugc.aweme.pizza_impl.PizzaServiceImpl;
import com.ss.android.ugc.aweme.pizza_impl.db.PzConfigHelper;
import com.ss.android.ugc.aweme.pizza_impl.db.PzDBHelper;
import com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase;
import com.ss.android.ugc.aweme.pizza_impl.db.PzServiceConfigHelper;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheHelper;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzJournalCacheDatabase;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaDBJournalCacheConfigAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzBackForeFetchDataInterval;
import com.ss.android.ugc.aweme.plugin.ECDowngradeStrategy;
import com.ss.android.ugc.aweme.plugin.ToolsECDowngradeStrategyDouyin;
import com.ss.android.ugc.aweme.poi.ocr.utils.OCRCameraHelper;
import com.ss.android.ugc.aweme.poi.player.video.PoiVideoView;
import com.ss.android.ugc.aweme.port.in.live.ILivePreviewFrameController;
import com.ss.android.ugc.aweme.port.in.live.SurfaceInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.LivePreviewEnableCamera2RestartPreviewOptimize;
import com.ss.android.ugc.aweme.property.PropertyStore;
import com.ss.android.ugc.aweme.property.bytebench.JingxuanMomentCameraConfiguration;
import com.ss.android.ugc.aweme.property.bytebench.MomentCameraConfiguration;
import com.ss.android.ugc.aweme.search.voice.view.VosMaskView;
import com.ss.android.ugc.aweme.services.IVEExternalLibraryLoader;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.camera.IMomentEffectRepo;
import com.ss.android.ugc.aweme.services.camera.MomentCameraFacing;
import com.ss.android.ugc.aweme.services.camera.MomentCameraInitConfig;
import com.ss.android.ugc.aweme.services.camera.MomentEffectRepoConfig;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IAVLoaderService;
import com.ss.android.ugc.aweme.services.external.ability.IAVTransformService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggAudioView;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.ItemFrameView;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.ScrollListenerView;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.SingleSelectFrameView;
import com.ss.android.ugc.aweme.tools.live.LivePreviewController;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.utils.superellipse.SuperEllipse;
import com.ss.android.ugc.aweme.video.feedback.FeedbackApi;
import com.ss.android.ugc.aweme.video.feedback.FeedbackController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.closefriends.camera.MomentCameraFragment;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootEventCenter;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.album.IMAlbumWidget;
import com.ss.android.ugc.closefriends.camera.shoot.effect.MomentFilterWidget;
import com.ss.android.ugc.closefriends.camera.shoot.gesture.MomentCameraGestureLayout;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.android.ugc.closefriends.editor.MomentEdit;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportLibraryLoader;
import com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDuetLayout;
import com.ss.android.vesdk.VEDuetSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecordMode;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.algorithm.VEAudioAlgorithmParam;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.filterparam.VEAudioLoudnessBalanceFilter;
import com.ss.android.vesdk.filterparam.VEBlurFilterParam;
import com.ss.android.vesdk.frame.TETextureCapturePipeline;
import com.ss.android.vesdk.runtime.VESafelyLibsLoader;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.android.editor.components.album.PickerActivity;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.videoarch.liveplayer.ILiveListener;
import com.ss.videoarch.liveplayer.ILiveSettingBundle;
import com.ss.videoarch.liveplayer.INetworkClient;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.log.LiveError;
import com.tt.miniapp.audio.RecorderManager;
import com.tt.miniapp.audio.audiocontext.StreamAudio;
import com.tt.miniapp.audio.module.StreamMediaDataSource;
import com.tt.miniapp.audio.module.StreamMediaDataSource$bufferQueue$2$1;
import com.tt.miniapp.audio.report.StreamAudioReport;
import com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy;
import com.tt.miniapp.card.MiniAppCardClient;
import com.tt.miniapp.component.nativeview.canvas.Canvas;
import com.tt.miniapp.component.nativeview.canvas.CanvasRendererService;
import com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscLoader;
import com.tt.miniapp.map.AppbrandChooseLocationActivity;
import com.tt.miniapp.map.LocationCore;
import com.tt.miniapp.offlinezip.OfflineZipUpdateManager;
import com.tt.miniapp.permission.ui.BaseLynxAuthView;
import com.tt.miniapp.permission.ui.BaseNativeAuthView;
import com.tt.miniapp.permission.ui.FacialVerifyAuthView;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.rtc.MiniAppRtcService;
import com.tt.miniapp.rtc.RtcOperateListener;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.video.plugin.feature.darkwatermark.DarkWaterMarkLayout;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.video.strategy.condition.ConditionConfigGroup;
import com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.loader.TELibraryLoaderManager;
import dmt.av.video.loader.ToolsVEPluginLoadHeifSoFix;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class ALambdaS866S0100000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(C1758640vkx c1758640vkx, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1758640vkx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(C1758650vky c1758650vky, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1758650vky;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(C1764480vuN c1764480vuN, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1764480vuN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(C1764720vul c1764720vul, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1764720vul;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(InterfaceC1772420w7B interfaceC1772420w7B, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1772420w7B;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(C1772500w7J c1772500w7J, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1772500w7J;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(C1773870w9W c1773870w9W, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1773870w9W;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(C1777140wEn c1777140wEn, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1777140wEn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(C1782930wO8 c1782930wO8, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1782930wO8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(InterfaceC1788980wXt interfaceC1788980wXt, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1788980wXt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(CompoundButton compoundButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = compoundButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        super(0);
        this.$t = i;
        this.l0 = supportSQLiteDatabase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LynxKryptonEngineAbility lynxKryptonEngineAbility, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxKryptonEngineAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LynxKryptonUnityGameLoaderService lynxKryptonUnityGameLoaderService, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxKryptonUnityGameLoaderService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NowCameraFragment nowCameraFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = nowCameraFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NotesMomentAudioComponent notesMomentAudioComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = notesMomentAudioComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NotesMomentTextComponent notesMomentTextComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = notesMomentTextComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NowCameraPublishView nowCameraPublishView, int i) {
        super(0);
        this.$t = i;
        this.l0 = nowCameraPublishView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PublishRatioComponent publishRatioComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = publishRatioComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NowCameraRecorder nowCameraRecorder, int i) {
        super(0);
        this.$t = i;
        this.l0 = nowCameraRecorder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BaseFeatureComponent baseFeatureComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseFeatureComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NowCameraShootView nowCameraShootView, int i) {
        super(0);
        this.$t = i;
        this.l0 = nowCameraShootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NowCameraFilterComponent nowCameraFilterComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = nowCameraFilterComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NowCameraFlashComponent nowCameraFlashComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = nowCameraFlashComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NewMomentTopRightComponent newMomentTopRightComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = newMomentTopRightComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NewMomentSettingsDialog newMomentSettingsDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = newMomentSettingsDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PublishBottomActionLayout publishBottomActionLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = publishBottomActionLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ShootBottomActionLayout shootBottomActionLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = shootBottomActionLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LandscapeBatteryView landscapeBatteryView, int i) {
        super(0);
        this.$t = i;
        this.l0 = landscapeBatteryView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(VipRecordMethod vipRecordMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = vipRecordMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NativeViewManager nativeViewManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = nativeViewManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LynxMap lynxMap, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(KryptonLoaderServiceImpl kryptonLoaderServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = kryptonLoaderServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(RefererPolicy refererPolicy, int i) {
        super(0);
        this.$t = i;
        this.l0 = refererPolicy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(CalendarResultCallback calendarResultCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = calendarResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = authorizePrivateMessageApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(InnerCheckFollowAwemeStateApiHandler innerCheckFollowAwemeStateApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerCheckFollowAwemeStateApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(InnerFollowAwemeUserApiHandler innerFollowAwemeUserApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerFollowAwemeUserApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(FollowAwemeUserApiHandler followAwemeUserApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = followAwemeUserApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = openAwemeUserProfileApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(Node node, int i) {
        super(0);
        this.$t = i;
        this.l0 = node;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ProjectSettingFileManagerActivity projectSettingFileManagerActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = projectSettingFileManagerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ShowHostSettingsActivity showHostSettingsActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = showHostSettingsActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ShowSettingsActivity showSettingsActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = showSettingsActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(SubscribeMessageCache subscribeMessageCache, int i) {
        super(0);
        this.$t = i;
        this.l0 = subscribeMessageCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS866S0100000_35(VideoProcessPipeline videoProcessPipeline, VideoProcessPipeline<T, CallbackData> videoProcessPipeline2) {
        super(0);
        this.$t = videoProcessPipeline2;
        this.l0 = videoProcessPipeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(HideToastApi hideToastApi, int i) {
        super(0);
        this.$t = i;
        this.l0 = hideToastApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(InnerAppPermissionRequester innerAppPermissionRequester, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerAppPermissionRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LiveSchemaInfo liveSchemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveSchemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BDPGameLivePlayer bDPGameLivePlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = bDPGameLivePlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BDPLivePlayer bDPLivePlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = bDPLivePlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(VEPrivacyCertCheckEntry.ApiInvoker apiInvoker, int i) {
        super(0);
        this.$t = i;
        this.l0 = apiInvoker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BizApiCameraController bizApiCameraController, int i) {
        super(0);
        this.$t = i;
        this.l0 = bizApiCameraController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BizApiRecorderImpl bizApiRecorderImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = bizApiRecorderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LiteCamVECameraController liteCamVECameraController, int i) {
        super(0);
        this.$t = i;
        this.l0 = liteCamVECameraController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PreviewViewHelper previewViewHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LokiLynxView lokiLynxView, int i) {
        super(0);
        this.$t = i;
        this.l0 = lokiLynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LokiSheoView lokiSheoView, int i) {
        super(0);
        this.$t = i;
        this.l0 = lokiSheoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BatteryView batteryView, int i) {
        super(0);
        this.$t = i;
        this.l0 = batteryView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(NaviRenderView naviRenderView, int i) {
        super(0);
        this.$t = i;
        this.l0 = naviRenderView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(FloatBallCloseLayout floatBallCloseLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = floatBallCloseLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(DeviceOrientationHandler deviceOrientationHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = deviceOrientationHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MediaRecorderImpl mediaRecorderImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaRecorderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PermissionRequestHandler permissionRequestHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = permissionRequestHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(DeviceServiceImpl deviceServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = deviceServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(RankListAdapter rankListAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = rankListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.minigame.merge.miniapp.debug.filemanager.Node node, int i) {
        super(0);
        this.$t = i;
        this.l0 = node;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(AntiRealNameAuthDelegate antiRealNameAuthDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = antiRealNameAuthDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(CpLogServiceImpl cpLogServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = cpLogServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LocationServiceImpl locationServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = locationServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(CpRequestServiceImpl cpRequestServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = cpRequestServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(AccelerometerManager accelerometerManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = accelerometerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(CompassManager compassManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = compassManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(GyroscopeManager gyroscopeManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = gyroscopeManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(VECameraController vECameraController, int i) {
        super(0);
        this.$t = i;
        this.l0 = vECameraController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(InfiniRecordSegmentData infiniRecordSegmentData, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniRecordSegmentData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(VERecordSegmentDataWrap vERecordSegmentDataWrap, int i) {
        super(0);
        this.$t = i;
        this.l0 = vERecordSegmentDataWrap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(QponDownloadStateButton qponDownloadStateButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = qponDownloadStateButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MomentColorRingStatusManager momentColorRingStatusManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentColorRingStatusManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MomentByteBenchServiceImpl momentByteBenchServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentByteBenchServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ImgResizer.Builder builder, int i) {
        super(0);
        this.$t = i;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.ss.android.ugc.aweme.longervideo.landscape.view.BatteryView batteryView, int i) {
        super(0);
        this.$t = i;
        this.l0 = batteryView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LandscapeEnterPlayerParams landscapeEnterPlayerParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = landscapeEnterPlayerParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ShortcutProxyActivity shortcutProxyActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortcutProxyActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(GetMySubscriptionsResponse getMySubscriptionsResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = getMySubscriptionsResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(SeekBar seekBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = seekBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PizzaServiceImpl pizzaServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = pizzaServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PzConfigHelper pzConfigHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = pzConfigHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PzDBHelper pzDBHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = pzDBHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PzServiceConfigHelper pzServiceConfigHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = pzServiceConfigHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PzDBCacheHelper pzDBCacheHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = pzDBCacheHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PzDomain pzDomain, int i) {
        super(0);
        this.$t = i;
        this.l0 = pzDomain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ToolsECDowngradeStrategyDouyin toolsECDowngradeStrategyDouyin, int i) {
        super(0);
        this.$t = i;
        this.l0 = toolsECDowngradeStrategyDouyin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(OCRCameraHelper oCRCameraHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = oCRCameraHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PoiVideoView poiVideoView, int i) {
        super(0);
        this.$t = i;
        this.l0 = poiVideoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(VosMaskView vosMaskView, int i) {
        super(0);
        this.$t = i;
        this.l0 = vosMaskView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS866S0100000_35(IAVCameraService.IAVCameraReadyCallback iAVCameraReadyCallback, IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner> iAVCameraReadyCallback2) {
        super(0);
        this.$t = iAVCameraReadyCallback2;
        this.l0 = iAVCameraReadyCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS866S0100000_35(IAVLoaderService.ILoaderCallback iLoaderCallback, IAVLoaderService.ILoaderCallback<Boolean> iLoaderCallback2) {
        super(0);
        this.$t = iLoaderCallback2;
        this.l0 = iLoaderCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS866S0100000_35(IAVTransformService.ITransformCallback iTransformCallback, IAVTransformService.ITransformCallback<MusicWaveBean> iTransformCallback2) {
        super(0);
        this.$t = iTransformCallback2;
        this.l0 = iTransformCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ThanksDiggAudioView thanksDiggAudioView, int i) {
        super(0);
        this.$t = i;
        this.l0 = thanksDiggAudioView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(SingleSelectFrameView singleSelectFrameView, int i) {
        super(0);
        this.$t = i;
        this.l0 = singleSelectFrameView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(SuperEllipse superEllipse, int i) {
        super(0);
        this.$t = i;
        this.l0 = superEllipse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(FeedbackController feedbackController, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedbackController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MomentPublishViewModel momentPublishViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentPublishViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MomentShootViewModel momentShootViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentShootViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(IMAlbumWidget iMAlbumWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMAlbumWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MomentFilterWidget momentFilterWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentFilterWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout publishBottomActionLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = publishBottomActionLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout shootBottomActionLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = shootBottomActionLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ImCameraFragment imCameraFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = imCameraFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ImPublishView imPublishView, int i) {
        super(0);
        this.$t = i;
        this.l0 = imPublishView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MomentCamera momentCamera, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentCamera;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView singleSelectFrameView, int i) {
        super(0);
        this.$t = i;
        this.l0 = singleSelectFrameView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(InspireVideoCoverController inspireVideoCoverController, int i) {
        super(0);
        this.$t = i;
        this.l0 = inspireVideoCoverController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(VEListener.VEEditorCompileListener vEEditorCompileListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = vEEditorCompileListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(PickerActivity pickerActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = pickerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(RecorderManager recorderManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = recorderManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(StreamAudio streamAudio, int i) {
        super(0);
        this.$t = i;
        this.l0 = streamAudio;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(StreamMediaDataSource streamMediaDataSource, int i) {
        super(0);
        this.$t = i;
        this.l0 = streamMediaDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.tt.miniapp.business.device.DeviceServiceImpl deviceServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = deviceServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ObtainAppStrategy obtainAppStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = obtainAppStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MiniAppCardClient miniAppCardClient, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppCardClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(SonicCanvasRenderer sonicCanvasRenderer, int i) {
        super(0);
        this.$t = i;
        this.l0 = sonicCanvasRenderer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BaseLivePlayerController baseLivePlayerController, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseLivePlayerController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(RemoteDebugStatusView remoteDebugStatusView, int i) {
        super(0);
        this.$t = i;
        this.l0 = remoteDebugStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(AppbrandChooseLocationActivity appbrandChooseLocationActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = appbrandChooseLocationActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LocationCore locationCore, int i) {
        super(0);
        this.$t = i;
        this.l0 = locationCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.tt.miniapp.map.LocationServiceImpl locationServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = locationServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BaseLynxAuthView baseLynxAuthView, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseLynxAuthView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(BaseNativeAuthView baseNativeAuthView, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseNativeAuthView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(FacialVerifyAuthView facialVerifyAuthView, int i) {
        super(0);
        this.$t = i;
        this.l0 = facialVerifyAuthView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MiniAppRtcService miniAppRtcService, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppRtcService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(RtcOperateListener rtcOperateListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = rtcOperateListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.tt.miniapp.senser.AccelerometerManager accelerometerManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = accelerometerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.tt.miniapp.senser.CompassManager compassManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = compassManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.tt.miniapp.senser.GyroscopeManager gyroscopeManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = gyroscopeManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(DarkWaterMarkLayout darkWaterMarkLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = darkWaterMarkLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(TTVideoPrerender.PrerenderCallback prerenderCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = prerenderCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(VideoSelectionStrategyModule videoSelectionStrategyModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoSelectionStrategyModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(TELibraryLoaderManager tELibraryLoaderManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = tELibraryLoaderManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS866S0100000_35(List list, List<C1878580ysP> list2) {
        super(0);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(Map map, int i) {
        super(0);
        this.$t = i;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS866S0100000_35(Function0 function0, Function0<Boolean> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS866S0100000_35(Function1 function1, Function1<? super PzJournalCacheDatabase, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l0 = function1;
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
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            case 433:
                return invoke$433(this);
            case 434:
                return invoke$434(this);
            case 435:
                return invoke$435(this);
            case 436:
                return invoke$436(this);
            case 437:
                return invoke$437(this);
            case 438:
                return invoke$438(this);
            case 439:
                return invoke$439(this);
            case 440:
                return invoke$440(this);
            case 441:
                return invoke$441(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new C1764360vuB();
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (List) aLambdaS866S0100000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (List) aLambdaS866S0100000_35.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (AwemeService) ((InnerCheckFollowAwemeStateApiHandler) aLambdaS866S0100000_35.l0).LIZ.getService(AwemeService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (AwemeService) ((OpenAwemeUserProfileApiHandler) aLambdaS866S0100000_35.l0).LIZ.getService(AwemeService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new C1780660wKT((ShowHostSettingsActivity) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new C1780660wKT((ShowSettingsActivity) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (StorageService) ((SubscribeMessageCache) aLambdaS866S0100000_35.l0).LIZ.getService(StorageService.class);
    }

    public static final Object invoke$128(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VEPrivacyCertCheckEntry.ApiInvoker) aLambdaS866S0100000_35.l0).invoke();
    }

    public static final Object invoke$129(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VEPrivacyCertCheckEntry.ApiInvoker) aLambdaS866S0100000_35.l0).invoke();
    }

    public static final Object invoke$130(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VEPrivacyCertCheckEntry.ApiInvoker) aLambdaS866S0100000_35.l0).invoke();
    }

    public static final Object invoke$131(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VEPrivacyCertCheckEntry.ApiInvoker) aLambdaS866S0100000_35.l0).invoke();
    }

    public static final Object invoke$132(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VEPrivacyCertCheckEntry.ApiInvoker) aLambdaS866S0100000_35.l0).invoke();
    }

    public static final Object invoke$133(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VEPrivacyCertCheckEntry.ApiInvoker) aLambdaS866S0100000_35.l0).invoke();
    }

    public static final Object invoke$134(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VEPrivacyCertCheckEntry.ApiInvoker) aLambdaS866S0100000_35.l0).invoke();
    }

    public static final Object invoke$135(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VEPrivacyCertCheckEntry.ApiInvoker) aLambdaS866S0100000_35.l0).invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BizApiCameraController bizApiCameraController = (BizApiCameraController) aLambdaS866S0100000_35.l0;
        return new C1766190vx8(bizApiCameraController.w, bizApiCameraController.f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BizApiCameraController bizApiCameraController = (BizApiCameraController) aLambdaS866S0100000_35.l0;
        return new C704230Rd4(bizApiCameraController.a, bizApiCameraController, bizApiCameraController.e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Function0 function0 = (Function0) aLambdaS866S0100000_35.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((NotesMomentAudioComponent) aLambdaS866S0100000_35.l0).n.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final IVERecorderBusiness iVERecorderBusinessLJI = ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJI();
        return new IDuetController(iVERecorderBusinessLJI) { // from class: X.0vqO
            public final IVERecorderBusiness LIZ;

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LIZJ() {
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LJ() {
            }

            {
                Intrinsics.checkNotNullParameter(iVERecorderBusinessLJI, "recBizApi");
                this.LIZ = iVERecorderBusinessLJI;
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LIZLLL(VEDuetLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                this.LIZ.getDuetControl().LJJLIIIJL(layout);
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void duetSwitchMain(boolean z, String str, String str2) {
                if (z) {
                    this.LIZ.getDuetControl().LJJLIIIJLJLI(null, null, null);
                }
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LIZ(String duetVideoPath, String str, boolean z, boolean z2, long j) {
                Intrinsics.checkNotNullParameter(duetVideoPath, "duetVideoPath");
                if (z2) {
                    this.LIZ.getDuetControl().setLoop(true);
                    this.LIZ.getDuetControl().LJJJJJ((int) (j * 1000));
                }
                InterfaceC1762020vqP duetControl = this.LIZ.getDuetControl();
                if (str == null) {
                    str = "";
                }
                duetControl.LJJLIIIJLJLI(duetVideoPath, str, null);
                this.LIZ.getDuetControl().LJJLIIIJL(VEDuetLayout.VEDuetLayoutHorizontal);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new C1762150vqc(((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ImageView imageView = ((C1772500w7J) aLambdaS866S0100000_35.l0).LJ;
        if (imageView != null) {
            imageView.setEnabled(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final VERecorder vERecorderLJFF = ((RecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
        return new IDuetController(vERecorderLJFF) { // from class: X.0vqM
            public final VERecorder LIZ;

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LIZIZ() {
                VERecorder vERecorder = this.LIZ;
                vERecorder.LIZIZ.changeRecordMode(VERecordMode.DUET);
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LIZJ() {
                this.LIZ.LIZIZ.setEnableDuetV2(true);
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LJ() {
                C705580RfF.LIZ.logD("syz change duet sing mode");
                VERecorder vERecorder = this.LIZ;
                vERecorder.LIZIZ.changeRecordMode(VERecordMode.DUET_KARAOKE);
            }

            {
                Intrinsics.checkNotNullParameter(vERecorderLJFF, "recoder");
                this.LIZ = vERecorderLJFF;
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LIZLLL(VEDuetLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                this.LIZ.getClass();
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void duetSwitchMain(boolean z, String str, String str2) {
                if (z) {
                    VERecorder vERecorder = this.LIZ;
                    vERecorder.LIZIZ.changeRecordMode(VERecordMode.DEFAULT);
                } else {
                    VERecorder vERecorder2 = this.LIZ;
                    vERecorder2.LIZIZ.changeRecordMode(VERecordMode.DUET);
                }
            }

            @Override // com.ss.android.ugc.asve.recorder.duet.IDuetController
            public final void LIZ(String duetVideoPath, String str, boolean z, boolean z2, long j) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(duetVideoPath, "duetVideoPath");
                if (str2 == null) {
                    str2 = "";
                }
                VEDuetSettings vEDuetSettings = new VEDuetSettings(duetVideoPath, str2, 0.0f, 0.25f, 0.6f, z);
                if (z2) {
                    vEDuetSettings.setLoop(true);
                    vEDuetSettings.setImageDuration((int) (1000 * j));
                }
                this.LIZ.LIZIZ.initDuet(vEDuetSettings);
                try {
                    if (!C1763970vtY.LIZJ) {
                        C1765520vw3.onEvent("vesdk_event_recorder_init_duet", new JSONObject(vEDuetSettings.toString()), "business");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "initDuet", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Boolean.valueOf(((RecorderImpl) aLambdaS866S0100000_35.l0).c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((RecorderImpl) aLambdaS866S0100000_35.l0).LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((RecorderImpl) aLambdaS866S0100000_35.l0).LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((C1764720vul) aLambdaS866S0100000_35.l0).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((C1772500w7J) aLambdaS866S0100000_35.l0).LIZLLL(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final VECameraCapture vECameraCaptureLJIIL = ((LiteCamVECameraController) aLambdaS866S0100000_35.l0).LJIIL();
        return new InterfaceC1766900vyH(vECameraCaptureLJIIL) { // from class: X.0vxE
            public final VECameraCapture LIZ;

            @Override // X.InterfaceC1766900vyH
            public final InterfaceC704500RdV LIZIZ(InterfaceC704500RdV interfaceC704500RdV) {
                return interfaceC704500RdV;
            }

            @Override // X.InterfaceC1766900vyH
            public final void LIZJ(TokenCert tokenCert) {
                this.LIZ.LJJIJ(tokenCert);
            }

            {
                Intrinsics.checkNotNullParameter(vECameraCaptureLJIIL, "cameraCapture");
                this.LIZ = vECameraCaptureLJIIL;
            }

            @Override // X.InterfaceC1766900vyH
            public final void LIZLLL(LiteCamVECameraController$generateCameraZoomListener$1 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.setZoomListener(listener);
            }

            @Override // X.InterfaceC1766900vyH
            public final void LJ(LiteCamVECameraController$generateCameraStateListener$1 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.setCameraStateListener(listener);
            }

            @Override // X.InterfaceC1766900vyH
            public final void LIZ(Context context, VECameraSettings settings) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(settings, "settings");
                this.LIZ.init(context, settings);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Boolean.valueOf(((C1773870w9W) aLambdaS866S0100000_35.l0).getExposureCompensationEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new C1099204Bn(((PreviewViewHelper) aLambdaS866S0100000_35.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        PreviewViewHelper previewViewHelper = (PreviewViewHelper) aLambdaS866S0100000_35.l0;
        return previewViewHelper.LIZ(previewViewHelper.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        PreviewViewHelper previewViewHelper = (PreviewViewHelper) aLambdaS866S0100000_35.l0;
        return previewViewHelper.LIZ(previewViewHelper.LJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new ResourceLoader(((LokiLynxView) aLambdaS866S0100000_35.l0).LJIILJJIL.LJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new ResourceLoader(((LokiAnnieXLynxView) aLambdaS866S0100000_35.l0).LJIILLIIL.LJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new ResourceLoader(((LokiSheoView) aLambdaS866S0100000_35.l0).LJIIIIZZ.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return BitmapFactory.decodeResource(((BatteryView) aLambdaS866S0100000_35.l0).getResources(), R.drawable.__res_0x7f08102e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new Paint(((BatteryView) aLambdaS866S0100000_35.l0).getCapPaint());
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((NotesMomentTextComponent) aLambdaS866S0100000_35.l0).n = NotesMomentTextComponent.Companion.NotesKeyboardStatus.HAS_HIDDEN;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        TextView textView = (TextView) aLambdaS866S0100000_35.l0;
        textView.setText(textView.getText());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((PermissionRequestHandler) aLambdaS866S0100000_35.l0).onPermissionGranted(new String[]{"android.permission.WRITE_CALENDAR"});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.cn5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((C1777140wEn) aLambdaS866S0100000_35.l0).LLLJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new AccelerometerManager((BdpAppContext) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new CompassManager((BdpAppContext) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new GyroscopeManager((BdpAppContext) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new RankListRequester(((RankListAdapter) aLambdaS866S0100000_35.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new RankListRequester((BdpAppContext) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.cn6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        TextView textView = (TextView) aLambdaS866S0100000_35.l0;
        textView.setText(textView.getText());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VECameraController vECameraController = (VECameraController) aLambdaS866S0100000_35.l0;
        return new C1766190vx8(vECameraController.A, vECameraController.h);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VECameraController vECameraController = (VECameraController) aLambdaS866S0100000_35.l0;
        return new C704230Rd4(vECameraController.a, vECameraController, vECameraController.e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Function0 function0 = (Function0) aLambdaS866S0100000_35.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((InfiniRecordSegmentData) aLambdaS866S0100000_35.l0).getDuration());
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((InfiniRecordSegmentData) aLambdaS866S0100000_35.l0).getInfiniAudioPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((InfiniRecordSegmentData) aLambdaS866S0100000_35.l0).getDuration());
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((InfiniRecordSegmentData) aLambdaS866S0100000_35.l0).getDuration());
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((InfiniRecordSegmentData) aLambdaS866S0100000_35.l0).getDuration());
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((InfiniRecordSegmentData) aLambdaS866S0100000_35.l0).getInfiniVideoPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mAudioLength);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mAudio;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Float.valueOf(((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mSpeed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.getCutTrimIn());
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.getCutTrimOut());
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mRotate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mTrimIn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mTrimOut);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Long.valueOf(((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mVideoLength);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mVideo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Float.valueOf(((VERecordSegmentDataWrap) aLambdaS866S0100000_35.l0).LIZ.mVideoSpeed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        NowPublishViewModel nowPublishViewModel = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).f5243t;
        if (nowPublishViewModel != null) {
            return nowPublishViewModel.bl1();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((InterfaceC1788980wXt) aLambdaS866S0100000_35.l0).onChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final MomentColorRingStatusManager momentColorRingStatusManager = (MomentColorRingStatusManager) aLambdaS866S0100000_35.l0;
        return new IAccountUserService.IAccountUserChangeListener() { // from class: X.0wXl
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "MomentColorRingStatusManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                MomentColorRingStatusManager momentColorRingStatusManager2 = momentColorRingStatusManager;
                momentColorRingStatusManager2.LIZLLL = false;
                momentColorRingStatusManager2.LIZ.clear();
                momentColorRingStatusManager.LJIIL();
                momentColorRingStatusManager.LJIILIIL();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                MomentColorRingStatusManager momentColorRingStatusManager2 = momentColorRingStatusManager;
                momentColorRingStatusManager2.LIZLLL = false;
                momentColorRingStatusManager2.LIZ.clear();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                MomentColorRingStatusManager momentColorRingStatusManager2 = momentColorRingStatusManager;
                momentColorRingStatusManager2.LIZLLL = false;
                momentColorRingStatusManager2.LIZ.clear();
                momentColorRingStatusManager.LJIIL();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final ImgResizer.Builder builder = (ImgResizer.Builder) aLambdaS866S0100000_35.l0;
        return new InterfaceC1804590wx4() { // from class: X.0wx3
            @Override // X.InterfaceC1804590wx4
            public final Matrix LIZ(Rect containerRect, Rect originRect) {
                Intrinsics.checkNotNullParameter(containerRect, "containerRect");
                Intrinsics.checkNotNullParameter(originRect, "originRect");
                float fWidth = builder.LIZIZ / originRect.width();
                Matrix matrix = new Matrix();
                matrix.postScale(fWidth, fWidth);
                return matrix;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((IAVTransformService.ITransformCallback) aLambdaS866S0100000_35.l0).finish(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((IAVTransformService.ITransformCallback) aLambdaS866S0100000_35.l0).finish(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((IAVCameraService.IAVCameraReadyCallback) aLambdaS866S0100000_35.l0).finish(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((IAVCameraService.IAVCameraReadyCallback) aLambdaS866S0100000_35.l0).finish(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((IAVLoaderService.ILoaderCallback) aLambdaS866S0100000_35.l0).finish(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Float.valueOf(((LandscapeEnterPlayerParams) aLambdaS866S0100000_35.l0).a / 2.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Float.valueOf(((LandscapeEnterPlayerParams) aLambdaS866S0100000_35.l0).b / 2.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return BitmapFactory.decodeResource(((com.ss.android.ugc.aweme.longervideo.landscape.view.BatteryView) aLambdaS866S0100000_35.l0).getResources(), R.drawable.__res_0x7f084455);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new Paint(((com.ss.android.ugc.aweme.longervideo.landscape.view.BatteryView) aLambdaS866S0100000_35.l0).getCapPaint());
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((ShortcutProxyActivity) aLambdaS866S0100000_35.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final PizzaServiceImpl pizzaServiceImpl = (PizzaServiceImpl) aLambdaS866S0100000_35.l0;
        return new ActivityStack.OnAppBackGroundListener() { // from class: X.0wa8
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                pizzaServiceImpl.LIZ = true;
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                if (pizzaServiceImpl.LIZ) {
                    Keva keva = (Keva) PizzaKeva.LIZ.getValue();
                    long j = -1;
                    if (keva != null) {
                        j = keva.getLong("last_fetch_data", -1L);
                    }
                    if ((SystemClock.elapsedRealtime() - j) / 1000 > ((Number) PzBackForeFetchDataInterval.LIZ.getValue()).longValue()) {
                        pizzaServiceImpl.LJIIJ("back_foreground");
                    }
                }
                pizzaServiceImpl.LIZ = false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final PizzaServiceImpl pizzaServiceImpl = (PizzaServiceImpl) aLambdaS866S0100000_35.l0;
        return new IAccountService.ILoginOrLogoutListener() { // from class: X.0waA
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "PizzaServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z && i == 1) {
                    pizzaServiceImpl.LJIIJ("account_changed");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new C1789990wZW(((PzDomain) aLambdaS866S0100000_35.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return KevaSpAopHook.getSharedPreferences((Context) aLambdaS866S0100000_35.l0, "av_ab_vesdk_effect_clone_flag_sp.xml", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VEListener.VEEditorCompileListener vEEditorCompileListener = (VEListener.VEEditorCompileListener) aLambdaS866S0100000_35.l0;
        if (vEEditorCompileListener != null) {
            vEEditorCompileListener.onCompileDone();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ThanksDiggAudioView) aLambdaS866S0100000_35.l0, R.id.gkw);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ThanksDiggAudioView) aLambdaS866S0100000_35.l0, R.id.mlc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new TTVideoEngine((Context) aLambdaS866S0100000_35.l0, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (AppCompatSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ThanksDiggAudioView) aLambdaS866S0100000_35.l0, R.id.xmn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.mgt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ItemFrameView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.l84);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.ni__res_0x7f0a5af2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.mhz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.nja);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ScrollListenerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.fn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id._34k_res_0x7f0ac32d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (FeedbackApi) ((FeedbackController) aLambdaS866S0100000_35.l0).generatorAPI(FeedbackApi.class, "https://feedback-c.zijieapi.com");
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        List<String> list = MomentPublishViewModel.q;
        return C1771170w5A.LIZ(((MomentCameraFragment) aLambdaS866S0100000_35.l0).getActivity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.nd7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        IMAlbumWidget iMAlbumWidget = (IMAlbumWidget) aLambdaS866S0100000_35.l0;
        iMAlbumWidget.LJFF(iMAlbumWidget.a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        View view = ((MomentFilterWidget) aLambdaS866S0100000_35.l0).h;
        if (view != null) {
            C1772870w7u.LIZJ(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        View view = ((MomentFilterWidget) aLambdaS866S0100000_35.l0).h;
        if (view != null) {
            C1772870w7u.LIZJ(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf__res_0x7f0a1438);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id._39z_res_0x7f0ac406);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (PinchImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.mq6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id._39y_res_0x7f0ac405);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf_);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf__res_0x7f0a143a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id._3_t_res_0x7f0ac428);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return C1771330w5Q.LIZ(((ImCameraFragment) aLambdaS866S0100000_35.l0).getActivity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return C1771290w5M.LIZ(((ImCameraFragment) aLambdaS866S0100000_35.l0).getActivity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((ImPublishView) aLambdaS866S0100000_35.l0).H = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.ndg);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((ImPublishView) aLambdaS866S0100000_35.l0).H = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.lcq);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((ImPublishView) aLambdaS866S0100000_35.l0).LJJ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.mj__res_0x7f0a54c4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.nd8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.nd7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.mq5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (PinchImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.njd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.mq7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.mq8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.pz2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.qhn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.mq5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.pe6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.pel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.pe6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id._212_res_0x7f0abc76);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id._1vi_res_0x7f0ab525);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImPublishView) aLambdaS866S0100000_35.l0, R.id.dvh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id.lcq);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TouchDelegateFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id.iwv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (MomentCameraGestureLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id.iw0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id.mq2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.pe7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id._35__res_0x7f0ac370);
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id._3_u_res_0x7f0ac429);
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        MomentCameraStageViewModel momentCameraStageViewModel = ((ImShootView) aLambdaS866S0100000_35.l0).f13787m;
        if (momentCameraStageViewModel != null) {
            momentCameraStageViewModel.onStageChange(MomentPageStage.RECORDING);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id._1vk_res_0x7f0ab527);
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id._1x0_res_0x7f0ab587);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ImShootView) aLambdaS866S0100000_35.l0, R.id._1x1_res_0x7f0ab588);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.uho);
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        CloseUtils.LJIIIZ((FragmentActivity) aLambdaS866S0100000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        CloseUtils.LJIIIZ((FragmentActivity) aLambdaS866S0100000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        CloseUtils.LJIIIZ((FragmentActivity) aLambdaS866S0100000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        CloseUtils.LJIIIZ((FragmentActivity) aLambdaS866S0100000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1392630mEc c1392630mEc = ((MomentCamera) aLambdaS866S0100000_35.l0).LJ;
        if (c1392630mEc != null) {
            c1392630mEc.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1392630mEc c1392630mEc = ((MomentCamera) aLambdaS866S0100000_35.l0).LJ;
        if (c1392630mEc != null) {
            c1392630mEc.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorder = ((MomentCamera) aLambdaS866S0100000_35.l0).LIZIZ;
        if (vERecorder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
            return null;
        }
        return vERecorder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VECameraCapture vECameraCapture = ((MomentCamera) aLambdaS866S0100000_35.l0).LIZJ;
        if (vECameraCapture == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraCapture");
            return null;
        }
        return vECameraCapture;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (com.ss.android.ugc.cut_ui_impl.process.clip.view.ItemFrameView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.l84);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.ni__res_0x7f0a5af2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.mhz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.nja);
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (com.ss.android.ugc.cut_ui_impl.process.clip.view.ScrollListenerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id.fn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView) aLambdaS866S0100000_35.l0).f, R.id._34k_res_0x7f0ac32d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (MiniAppSecrecyService) ((RecorderManager) aLambdaS866S0100000_35.l0).bdpAppContext.getService(MiniAppSecrecyService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new StreamAudioReport(((StreamAudio) aLambdaS866S0100000_35.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new StreamMediaDataSource$bufferQueue$2$1((StreamMediaDataSource) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((ObtainAppStrategy) aLambdaS866S0100000_35.l0).createDownloadTask();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((ObtainAppStrategy) aLambdaS866S0100000_35.l0).createDownloadTask();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id._212_res_0x7f0abc76);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (RemoteDebugManager) ((RemoteDebugStatusView) aLambdaS866S0100000_35.l0).mAppContext.getService(RemoteDebugManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((RemoteDebugStatusView) aLambdaS866S0100000_35.l0).setConnecting();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new com.tt.miniapp.senser.AccelerometerManager((BdpAppContext) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new com.tt.miniapp.senser.CompassManager((BdpAppContext) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new com.tt.miniapp.senser.GyroscopeManager((BdpAppContext) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id._213_res_0x7f0abc77);
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new LocationCore(((com.tt.miniapp.map.LocationServiceImpl) aLambdaS866S0100000_35.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        OfflineZipUpdateManager.INSTANCE.startUpdateOfflineZip((Context) aLambdaS866S0100000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BaseNativeAuthView.onAgreementClick$default((BaseNativeAuthView) aLambdaS866S0100000_35.l0, AuthEvent.EVENT_PRIVACY_AGREEMENT_CLICK, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BaseNativeAuthView.onAgreementClick$default((FacialVerifyAuthView) aLambdaS866S0100000_35.l0, AuthEvent.EVENT_PRIVACY_AGREEMENT_CLICK, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((RtcOperateListener) aLambdaS866S0100000_35.l0).onFail(21101, "invalid token");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraPublishView) aLambdaS866S0100000_35.l0, R.id.dvh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((TTVideoPrerender.PrerenderCallback) aLambdaS866S0100000_35.l0).performed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((TTVideoPrerender.PrerenderCallback) aLambdaS866S0100000_35.l0).canceledByNewTask();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorder = ((NowCameraRecorder) aLambdaS866S0100000_35.l0).LJFF;
        if (vERecorder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
            return null;
        }
        return vERecorder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VECameraCapture vECameraCapture = ((NowCameraRecorder) aLambdaS866S0100000_35.l0).LJI;
        if (vECameraCapture == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraCapture");
            return null;
        }
        return vECameraCapture;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (C1764010vtc) ((NowCameraRecorder) aLambdaS866S0100000_35.l0).LJII.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((NowCameraRecorder) aLambdaS866S0100000_35.l0).getClass();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (TouchDelegateFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraShootView) aLambdaS866S0100000_35.l0, R.id.iwu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (RoundedCornerMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraShootView) aLambdaS866S0100000_35.l0, R.id.c07);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (NowCameraGestureLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraShootView) aLambdaS866S0100000_35.l0, R.id.jxv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraShootView) aLambdaS866S0100000_35.l0, R.id.mq2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NowCameraShootView) aLambdaS866S0100000_35.l0, R.id.q_w_res_0x7f0a7223);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PublishBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id._39y_res_0x7f0ac405);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ShootBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.coa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ShootBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id.cf_);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ShootBottomActionLayout) aLambdaS866S0100000_35.l0).LIZ, R.id._3_t_res_0x7f0ac428);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((CompoundButton) aLambdaS866S0100000_35.l0).setChecked(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((Map) aLambdaS866S0100000_35.l0).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((Map) aLambdaS866S0100000_35.l0).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return C1771790w6A.LIZ(((NowCameraFragment) aLambdaS866S0100000_35.l0).getActivity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new Paint(((LandscapeBatteryView) aLambdaS866S0100000_35.l0).getCapPaint());
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((Function0) aLambdaS866S0100000_35.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new C1I8K((KryptonCanvasRenderer) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (JsRuntimeService) ((KryptonCanvasRenderer) aLambdaS866S0100000_35.l0).LIZ.getService(JsRuntimeService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((PermissionRequestHandler) aLambdaS866S0100000_35.l0).onPermissionGranted(new String[]{"android.permission.WRITE_CALENDAR"});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        CalendarResultCallback calendarResultCallback = (CalendarResultCallback) aLambdaS866S0100000_35.l0;
        if (calendarResultCallback != null) {
            calendarResultCallback.LIZJ(CalendarResultCallback.CalendarError.PERMISSION_2_DENY);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        CalendarResultCallback calendarResultCallback = (CalendarResultCallback) aLambdaS866S0100000_35.l0;
        if (calendarResultCallback != null) {
            calendarResultCallback.LIZJ(CalendarResultCallback.CalendarError.PERMISSION_2_DENY);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        boolean zIsSCGame;
        IAppInfo appInfo;
        LynxKryptonEngineAbility lynxKryptonEngineAbility = (LynxKryptonEngineAbility) aLambdaS866S0100000_35.l0;
        BdpAppContext bdpAppContext = lynxKryptonEngineAbility.mAppContext;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            zIsSCGame = appInfo.isSCGame();
        } else {
            zIsSCGame = false;
        }
        return new LynxKryptonFrameServiceImpl(lynxKryptonEngineAbility, zIsSCGame);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler = (AuthorizePrivateMessageApiHandler) aLambdaS866S0100000_35.l0;
        authorizePrivateMessageApiHandler.callbackData(AbsApiHandler.Companion.buildParamsIsRequired(authorizePrivateMessageApiHandler.getApiName(), "awemeId"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler = (AuthorizePrivateMessageApiHandler) aLambdaS866S0100000_35.l0;
        authorizePrivateMessageApiHandler.callbackData(ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler.getApiName(), "awemeId not exist", 21106, 7, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        InnerCheckFollowAwemeStateApiHandler innerCheckFollowAwemeStateApiHandler = (InnerCheckFollowAwemeStateApiHandler) aLambdaS866S0100000_35.l0;
        innerCheckFollowAwemeStateApiHandler.callbackData(ApiCallbackData.Builder.createFail(innerCheckFollowAwemeStateApiHandler.getApiName(), "awemeId not exist", 21103, 3, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        InnerFollowAwemeUserApiHandler innerFollowAwemeUserApiHandler = (InnerFollowAwemeUserApiHandler) aLambdaS866S0100000_35.l0;
        innerFollowAwemeUserApiHandler.callbackData(ApiCallbackData.Builder.createFail(innerFollowAwemeUserApiHandler.getApiName(), "awemeId not exist", 21101, 2, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FollowAwemeUserApiHandler followAwemeUserApiHandler = (FollowAwemeUserApiHandler) aLambdaS866S0100000_35.l0;
        followAwemeUserApiHandler.callbackData(ApiCallbackData.Builder.createFail(followAwemeUserApiHandler.getApiName(), "aweme uid is null", 21100, 1, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FollowAwemeUserApiHandler followAwemeUserApiHandler = (FollowAwemeUserApiHandler) aLambdaS866S0100000_35.l0;
        followAwemeUserApiHandler.callbackData(AbsApiHandler.Companion.buildParamsIsRequired(followAwemeUserApiHandler.getApiName(), "awemeId"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FollowAwemeUserApiHandler followAwemeUserApiHandler = (FollowAwemeUserApiHandler) aLambdaS866S0100000_35.l0;
        followAwemeUserApiHandler.callbackData(ApiCallbackData.Builder.createFail(followAwemeUserApiHandler.getApiName(), "awemeId not exist", 21103, 4, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler = (OpenAwemeUserProfileApiHandler) aLambdaS866S0100000_35.l0;
        openAwemeUserProfileApiHandler.callbackData(ApiCallbackData.Builder.createFail(openAwemeUserProfileApiHandler.getApiName(), "aweme uid is null", 21101, 1, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler = (OpenAwemeUserProfileApiHandler) aLambdaS866S0100000_35.l0;
        openAwemeUserProfileApiHandler.callbackData(AbsApiHandler.Companion.buildParamsIsRequired(openAwemeUserProfileApiHandler.getApiName(), "awemeId"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler = (OpenAwemeUserProfileApiHandler) aLambdaS866S0100000_35.l0;
        openAwemeUserProfileApiHandler.callbackData(ApiCallbackData.Builder.createFail(openAwemeUserProfileApiHandler.getApiName(), "awemeId not exist", 21102, 3, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        if (((Node) aLambdaS866S0100000_35.l0).LIZ.exists()) {
            return ((Node) aLambdaS866S0100000_35.l0).LIZ.getName();
        }
        return "not exists";
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ProjectSettingFileManagerActivity projectSettingFileManagerActivity = (ProjectSettingFileManagerActivity) aLambdaS866S0100000_35.l0;
        return new C1781100wLB(projectSettingFileManagerActivity.c, (int) UIUtils.dip2Px(projectSettingFileManagerActivity, 24.0f), (ProjectSettingFileManagerActivity) aLambdaS866S0100000_35.l0, AFLambdaS393S0000000_35.get$arr$(23));
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((AuthorizationService) ((BdpAppContext) aLambdaS866S0100000_35.l0).getService(AuthorizationService.class)).getAuthorizeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new SubscribeMessageCache(((BdpAppContext) aLambdaS866S0100000_35.l0).getAppInfo().getAppId(), (BdpAppContext) aLambdaS866S0100000_35.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = ((NowCameraFragment) aLambdaS866S0100000_35.l0).getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1771470w5e.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Activity currentActivity = ((VideoProcessPipeline) aLambdaS866S0100000_35.l0).LIZ.getCurrentActivity();
        final VideoProcessPipeline videoProcessPipeline = (VideoProcessPipeline) aLambdaS866S0100000_35.l0;
        return new C1807180x1F(currentActivity, new InterfaceC1807230x1K() { // from class: X.0x2u
            @Override // X.InterfaceC1807230x1K
            public final void onHide() {
            }

            @Override // X.InterfaceC1807230x1K
            public final void onShow() {
            }

            @Override // X.InterfaceC1807230x1K
            public final void onCancel() {
                Flow flow = videoProcessPipeline.LIZJ;
                if (flow != null) {
                    flow.cancel();
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((C1809630x5C) ((HideToastApi) aLambdaS866S0100000_35.l0).LIZIZ.LIZIZ(C1809630x5C.class)).LIZ.hideToast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((AuthorizationService) ((InnerAppPermissionRequester) aLambdaS866S0100000_35.l0).LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((AuthorizationService) ((InnerAppPermissionRequester) aLambdaS866S0100000_35.l0).LIZ.getService(AuthorizationService.class)).getAuthorizeUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new BizApiAudioController(((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJI(), (BizApiRecorderSettingsHolder) ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).j.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        if (((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).d.length() > 0 && ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).e.length() > 0) {
            return RecorderImpl.Mode.DUET;
        }
        return RecorderImpl.Mode.CUSTOM;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new BizApiRecorderSettingsHolder(((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJI(), ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).a.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final VERecorder vERecorderLJFF = ((RecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
        final InterfaceC1764460vuL interfaceC1764460vuL = ((RecorderImpl) aLambdaS866S0100000_35.l0).a.LIZIZ;
        return new IAudioController(interfaceC1764460vuL, vERecorderLJFF) { // from class: X.0vqY
            public final VERecorder LIZ;
            public final InterfaceC1764460vuL LIZIZ;
            public final VEAudioCapture LIZJ;
            public InterfaceC1767010vyS LIZLLL;
            public final List<C0RTG> LJ;
            public InterfaceC691860QyD LJFF;
            public boolean LJI;
            public boolean LJII;

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final boolean LIZIZ() {
                return false;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void LJ(TokenCert tokenCert) {
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void startAudioCapture() {
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final InterfaceC691860QyD LIZ() {
                return this.LJFF;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final boolean LIZLLL() {
                return this.LJII;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final boolean LJIIIIZZ() {
                return this.LJI;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final int getMicState() {
                return this.LIZJ.getMicState();
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final boolean LJII() {
                if (!this.LJII && !this.LJI) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void LJIILIIL(InterfaceC691860QyD interfaceC691860QyD) {
                this.LJFF = interfaceC691860QyD;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
                this.LIZLLL = interfaceC1767010vyS;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final int removeTrackAlgorithm(int i) {
                return removeTrackAlgorithm(i);
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final int removeTrackFilter(int i) {
                return removeTrackFilter(i);
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final int LIZJ(double d) {
                VEAudioLoudnessBalanceFilter vEAudioLoudnessBalanceFilter = new VEAudioLoudnessBalanceFilter();
                vEAudioLoudnessBalanceFilter.targetLoudness = d;
                return addTrackFilter(1, 0, vEAudioLoudnessBalanceFilter, 0, UserPublishActiveness.INVALID_VALUE);
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final int LJIIIZ(VEAudioAlgorithmParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                return addTrackAlgorithm(1, 0, param, 0, UserPublishActiveness.INVALID_VALUE);
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void LJIIJ(C0R6G device) {
                Intrinsics.checkNotNullParameter(device, "device");
                VEAudioCapture audioCapture = this.LIZ.LIZIZ.getAudioCapture();
                if (audioCapture != null) {
                    audioCapture.setAudioDevice(device);
                }
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void LJIIJJI(TokenCert tokenCert) {
                C705580RfF.LIZ.LIZ("CameraKit startAudioRecorder");
                this.LIZ.LIZIZ.startAudioRecorder(tokenCert);
                this.LJI = true;
                InterfaceC1767010vyS interfaceC1767010vyS = this.LIZLLL;
                if (interfaceC1767010vyS != null) {
                    interfaceC1767010vyS.LIZ();
                }
                InterfaceC1767010vyS interfaceC1767010vyS2 = this.LIZLLL;
                if (interfaceC1767010vyS2 != null) {
                    interfaceC1767010vyS2.LJIIJ();
                }
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final boolean addAudioCaptureListener(VEAudioCaptureListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(this, "<this>");
                VEAudioCapture audioCapture = this.LIZ.LIZIZ.getAudioCapture();
                if (audioCapture != null) {
                    return audioCapture.addCaptureListener(listener);
                }
                return false;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final boolean removeAudioCaptureListener(VEAudioCaptureListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(this, "<this>");
                VEAudioCapture audioCapture = this.LIZ.LIZIZ.getAudioCapture();
                if (audioCapture != null) {
                    return audioCapture.removeCaptureListener(listener);
                }
                return false;
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void LJFF(TokenCert tokenCert) {
                C705580RfF.LIZ.LIZ("CameraKit stopAudioRecorder");
                TERecorder tERecorder = this.LIZ.LIZIZ;
                if (tERecorder == null || tERecorder.getMicState() <= 2) {
                    this.LIZ.LIZIZ.stopAudioRecorder(tokenCert);
                }
                this.LJI = false;
                InterfaceC1767010vyS interfaceC1767010vyS = this.LIZLLL;
                if (interfaceC1767010vyS != null) {
                    interfaceC1767010vyS.LJIIIZ();
                }
                InterfaceC1767010vyS interfaceC1767010vyS2 = this.LIZLLL;
                if (interfaceC1767010vyS2 != null) {
                    interfaceC1767010vyS2.LJIIJJI();
                }
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void LJIIL(TokenCert tokenCert) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("policyPlaceholder: ");
                sb.append(tokenCert);
                C705490Rf6.LIZ("ACTION_NAME_RELEASE_AUDIO_CAPTURE", StringBuilderCache.release(sb));
                this.LIZJ.release(tokenCert);
                this.LIZJ.removeCaptureListener(null);
                if (TextUtils.equals(null, "record")) {
                    VERecorder vERecorder = this.LIZ;
                    Intrinsics.checkNotNullParameter(vERecorder, "<this>");
                    vERecorder.LIZIZ.enableAudio(false);
                    this.LIZJ.removeCaptureListener(this.LIZ.LIZIZ.getAudioConsumer());
                }
                Iterator it = ((ArrayList) this.LJ).iterator();
                while (it.hasNext()) {
                    ((C0RTG) it.next()).onRelease();
                }
            }

            {
                Intrinsics.checkNotNullParameter(vERecorderLJFF, "recorder");
                Intrinsics.checkNotNullParameter(interfaceC1764460vuL, "recorderContext");
                this.LIZ = vERecorderLJFF;
                this.LIZIZ = interfaceC1764460vuL;
                this.LIZJ = new VEAudioCapture();
                this.LJ = new ArrayList();
                this.LJII = true;
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
            /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(com.bytedance.bpea.basics.Cert r6, boolean r7) {
                /*
                    r5 = this;
                    X.0QyD r0 = r5.LJFF
                    if (r0 == 0) goto L56
                    boolean r0 = r0.LIZ(r7)
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
                    if (r4 == 0) goto L57
                    boolean r3 = r4.booleanValue()
                L12:
                    X.0RfF r2 = X.C705580RfF.LIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "CameraKit enableAudioRecorder,origin status -> "
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = ", current status -> "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ", is delegated -> "
                    r1.append(r0)
                    if (r4 == 0) goto L54
                    r0 = 1
                L30:
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.LIZ(r0)
                    r5.LJII = r3
                    com.ss.android.vesdk.VERecorder r0 = r5.LIZ
                    com.ss.android.vesdk.TERecorder r0 = r0.LIZIZ
                    r0.enableAudioRecorder(r3, r6)
                    if (r3 != 0) goto L53
                    X.0vyS r0 = r5.LIZLLL
                    if (r0 == 0) goto L4c
                    r0.LJIIIZ()
                L4c:
                    X.0vyS r0 = r5.LIZLLL
                    if (r0 == 0) goto L53
                    r0.LJIIJJI()
                L53:
                    return
                L54:
                    r0 = 0
                    goto L30
                L56:
                    r4 = 0
                L57:
                    r3 = r7
                    goto L12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1762110vqY.LJI(com.bytedance.bpea.basics.Cert, boolean):void");
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final int addBlurTrackFilter(VEBlurFilterParam param, int i, int i2) {
                Intrinsics.checkNotNullParameter(param, "param");
                return this.LIZ.LIZLLL().addTrackFilter(0, 0, param, i, i2);
            }

            @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
            public final void LJIILJJIL(boolean z, boolean z2, boolean z3, boolean z4) {
                C705580RfF c705580RfF = C705580RfF.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CameraKit useAudioGraphOutput useOutPut=");
                sb.append(z);
                sb.append(", useGraph=");
                sb.append(z2);
                sb.append(", useMicIn=");
                sb.append(z3);
                sb.append(", useBgm=");
                sb.append(z4);
                c705580RfF.logD(StringBuilderCache.release(sb));
                this.LIZ.LIZIZ.useAudioGraphOutput(z, z2, z3, z4);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = ((RecorderImpl) aLambdaS866S0100000_35.l0).a.LIZ;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver((RecorderImpl) aLambdaS866S0100000_35.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35((C1772500w7J) aLambdaS866S0100000_35.l0, 15));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        if (((RecorderImpl) aLambdaS866S0100000_35.l0).n.length() > 0 && ((RecorderImpl) aLambdaS866S0100000_35.l0).o.length() > 0) {
            return RecorderImpl.Mode.DUET;
        }
        return RecorderImpl.Mode.CUSTOM;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorderLJFF = ((RecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
        RecorderImpl recorderImpl = (RecorderImpl) aLambdaS866S0100000_35.l0;
        return new C1762140vqb(vERecorderLJFF, recorderImpl.a.LIZIZ, recorderImpl.e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final VERecorder vERecorderLIZ = ((C1764720vul) aLambdaS866S0100000_35.l0).LIZ();
        final InterfaceC1764730vum interfaceC1764730vum = ((C1764720vul) aLambdaS866S0100000_35.l0).LIZIZ;
        return new Object(vERecorderLIZ, interfaceC1764730vum) { // from class: X.0vue
            {
                Intrinsics.checkNotNullParameter(vERecorderLIZ, "recorder");
                Intrinsics.checkNotNullParameter(interfaceC1764730vum, "recorderContext");
                new VEAudioCapture();
                new ArrayList();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorderLIZ = ((C1764720vul) aLambdaS866S0100000_35.l0).LIZ();
        ((C1764720vul) aLambdaS866S0100000_35.l0).LIZIZ.LJIILL();
        return new C1762300vqr(vERecorderLIZ, false, ((C1764720vul) aLambdaS866S0100000_35.l0).LIZJ.LJII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new LiteCamVEMediaController(((C1764720vul) aLambdaS866S0100000_35.l0).LIZ(), ((C1764720vul) aLambdaS866S0100000_35.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorderLIZ = ((C1764720vul) aLambdaS866S0100000_35.l0).LIZ();
        C1764720vul c1764720vul = (C1764720vul) aLambdaS866S0100000_35.l0;
        return new LiteCamRecorderCallbackRegistry(vERecorderLIZ, c1764720vul.LIZIZ, c1764720vul.LIZJ.LJII, new ALambdaS866S0100000_35(c1764720vul, 169));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VECameraCapture vECameraCaptureInvoke;
        Function0<VECameraCapture> function0 = ((LiteCamVECameraController) aLambdaS866S0100000_35.l0).d;
        if (function0 == null || (vECameraCaptureInvoke = function0.invoke()) == null) {
            return new VECameraCapture();
        }
        return vECameraCaptureInvoke;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1764010vtc c1764010vtcInvoke;
        Function0<C1764010vtc> function0 = ((LiteCamVECameraController) aLambdaS866S0100000_35.l0).e;
        if (function0 == null || (c1764010vtcInvoke = function0.invoke()) == null) {
            return new C1764010vtc();
        }
        return c1764010vtcInvoke;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((LiteCamVECameraController) aLambdaS866S0100000_35.l0).b.getCameraContext().LJIIIIZZ();
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((LiteCamVECameraController) aLambdaS866S0100000_35.l0).getClass();
        final Context applicationContext = CukaieManifest.LIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final LiteCamVECameraController liteCamVECameraController = (LiteCamVECameraController) aLambdaS866S0100000_35.l0;
        final C1770650w4K c1770650w4K = liteCamVECameraController.c;
        return new InterfaceC1766950vyM(applicationContext, liteCamVECameraController, c1770650w4K) { // from class: X.0w4I
            public final C1770650w4K LIZ;

            @Override // X.InterfaceC1766950vyM
            public final void LIZ() {
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC1766950vyM
            public final void LIZJ() {
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC1766950vyM
            public final void LIZLLL() {
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC1766950vyM
            public final float LIZIZ(float f) {
                this.LIZ.getClass();
                return f;
            }

            {
                if (c1770650w4K != null) {
                    this.LIZ = c1770650w4K;
                } else {
                    this.LIZ = new C1770650w4K();
                }
                this.LIZ.getClass();
                C1770650w4K c1770650w4K2 = this.LIZ;
                c1770650w4K2.LIZ = liteCamVECameraController;
                c1770650w4K2.getClass();
                Intrinsics.checkNotNullParameter(applicationContext, "context");
                if (C1770640w4J.LIZIZ == null) {
                    synchronized (Reflection.getOrCreateKotlinClass(C1770640w4J.class)) {
                        if (C1770640w4J.LIZIZ == null) {
                            C1770640w4J.LIZIZ = new C1770640w4J(applicationContext);
                        }
                    }
                }
                C1770640w4J c1770640w4J = C1770640w4J.LIZIZ;
                Intrinsics.checkNotNull(c1770640w4J);
                c1770640w4J.LIZ.edit().putInt("key_camera_wide_mode", 2).apply();
                c1770650w4K2.getClass();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35((C1772500w7J) aLambdaS866S0100000_35.l0, 17));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        PreviewViewHelper previewViewHelper = (PreviewViewHelper) aLambdaS866S0100000_35.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(previewViewHelper.LIZIZ, previewViewHelper.LJI);
        ((PreviewViewHelper) aLambdaS866S0100000_35.l0).getClass();
        ((PreviewViewHelper) aLambdaS866S0100000_35.l0).LJIIJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Paint paint = new Paint(((BatteryView) aLambdaS866S0100000_35.l0).getBorderPaint());
        paint.setStrokeWidth(0.0f);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((DeviceServiceCn) ((DeviceOrientationHandler) aLambdaS866S0100000_35.l0).getAppContext().getService(DeviceServiceCn.class)).getSensorManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        InterfaceC1774520wAZ interfaceC1774520wAZ;
        ComponentCallbacks2 componentCallbacks2 = (Activity) aLambdaS866S0100000_35.l0;
        if ((componentCallbacks2 instanceof InterfaceC1774520wAZ) && (interfaceC1774520wAZ = (InterfaceC1774520wAZ) componentCallbacks2) != null) {
            interfaceC1774520wAZ.remove();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        AudioManager audioManager = ((DeviceServiceImpl) aLambdaS866S0100000_35.l0).getAudioManager();
        if (audioManager != null) {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        if (((com.minigame.merge.miniapp.debug.filemanager.Node) aLambdaS866S0100000_35.l0).LIZ.exists()) {
            return ((com.minigame.merge.miniapp.debug.filemanager.Node) aLambdaS866S0100000_35.l0).LIZ.getName();
        }
        return "not exists";
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        com.minigame.merge.miniapp.debug.filemanager.ProjectSettingFileManagerActivity projectSettingFileManagerActivity = (com.minigame.merge.miniapp.debug.filemanager.ProjectSettingFileManagerActivity) aLambdaS866S0100000_35.l0;
        return new C1781110wLC(projectSettingFileManagerActivity.c, (int) UIUtils.dip2Px(projectSettingFileManagerActivity, 24.0f), (com.minigame.merge.miniapp.debug.filemanager.ProjectSettingFileManagerActivity) aLambdaS866S0100000_35.l0, AFLambdaS393S0000000_35.get$arr$(38));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BdpAppContext context = ((AntiRealNameAuthDelegate) aLambdaS866S0100000_35.l0).LIZ.LJIIJ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new C1800840wr1(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject cpLogSettings = ((CpLogServiceImpl) aLambdaS866S0100000_35.l0).getCpLogSettings();
        boolean z = false;
        if (cpLogSettings != null && cpLogSettings.optBoolean("disable_feedback_log", false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject cpLogSettings = ((CpLogServiceImpl) aLambdaS866S0100000_35.l0).getCpLogSettings();
        boolean z = false;
        if (cpLogSettings != null && cpLogSettings.optBoolean("disable_realtime_log", false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject cpLogSettings = ((CpLogServiceImpl) aLambdaS866S0100000_35.l0).getCpLogSettings();
        int iOptInt = 5;
        if (cpLogSettings != null) {
            iOptInt = cpLogSettings.optInt("feedback_log_file_count", 5);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject cpLogSettings = ((CpLogServiceImpl) aLambdaS866S0100000_35.l0).getCpLogSettings();
        int iOptInt = 1048576;
        if (cpLogSettings != null) {
            iOptInt = cpLogSettings.optInt("feedback_log_file_size", 1048576);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService) ((LocationServiceImpl) aLambdaS866S0100000_35.l0).getAppContext().getService(com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new File(((PathService) ((BdpAppContext) aLambdaS866S0100000_35.l0).getService(PathService.class)).getCurrentContextTempDir(), "tma/downloadfile/").getAbsolutePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (RemoteDebugManager) ((CpRequestServiceImpl) aLambdaS866S0100000_35.l0).getAppContext().getService(RemoteDebugManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) ((AccelerometerManager) aLambdaS866S0100000_35.l0).a.getService(ForeBackgroundService.class);
        final AccelerometerManager accelerometerManager = (AccelerometerManager) aLambdaS866S0100000_35.l0;
        foreBackgroundService.registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: X.0woV
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onBackground() {
                if (!accelerometerManager.e) {
                    AccelerometerManager accelerometerManager2 = accelerometerManager;
                    synchronized (accelerometerManager2) {
                        if (accelerometerManager2.d) {
                            SensorManager sensorManager = accelerometerManager2.c;
                            if (sensorManager != null) {
                                sensorManager.unregisterListener(accelerometerManager2);
                            }
                            accelerometerManager2.e = true;
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onForeground() {
                if (accelerometerManager.e) {
                    AccelerometerManager accelerometerManager2 = accelerometerManager;
                    synchronized (accelerometerManager2) {
                        if (accelerometerManager2.d) {
                            accelerometerManager2.LIZ();
                        }
                        accelerometerManager2.e = false;
                    }
                }
            }
        });
        return foreBackgroundService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) ((CompassManager) aLambdaS866S0100000_35.l0).a.getService(ForeBackgroundService.class);
        final CompassManager compassManager = (CompassManager) aLambdaS866S0100000_35.l0;
        foreBackgroundService.registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: X.0woW
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onBackground() {
                CompassManager compassManager2 = compassManager;
                if (!compassManager2.h) {
                    synchronized (compassManager2) {
                        if (compassManager2.g) {
                            SensorManager sensorManager = compassManager2.c;
                            if (sensorManager != null) {
                                sensorManager.unregisterListener(compassManager2);
                            }
                            compassManager2.h = true;
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onForeground() {
                CompassManager compassManager2 = compassManager;
                if (compassManager2.h) {
                    synchronized (compassManager2) {
                        if (compassManager2.g) {
                            compassManager2.LIZIZ();
                        }
                        compassManager2.h = false;
                    }
                }
            }
        });
        return foreBackgroundService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) ((GyroscopeManager) aLambdaS866S0100000_35.l0).a.getService(MiniAppStatusService.class);
        C486620Ivx foreBackgroundManager = miniAppStatusService.getForeBackgroundManager();
        final GyroscopeManager gyroscopeManager = (GyroscopeManager) aLambdaS866S0100000_35.l0;
        foreBackgroundManager.LIZIZ(new C1783740wPR() { // from class: X.0woX
            @Override // X.C1783740wPR, X.InterfaceC486690Iw4
            public final void onBackground() {
                if (!gyroscopeManager.i) {
                    GyroscopeManager gyroscopeManager2 = gyroscopeManager;
                    synchronized (gyroscopeManager2) {
                        if (gyroscopeManager2.e) {
                            SensorManager sensorManager = gyroscopeManager2.b;
                            if (sensorManager != null) {
                                sensorManager.unregisterListener(gyroscopeManager2);
                            }
                            gyroscopeManager2.i = true;
                        }
                    }
                }
            }

            @Override // X.C1783740wPR, X.InterfaceC486690Iw4
            public final void onForeground() {
                if (gyroscopeManager.i) {
                    GyroscopeManager gyroscopeManager2 = gyroscopeManager;
                    synchronized (gyroscopeManager2) {
                        if (gyroscopeManager2.e) {
                            gyroscopeManager2.LIZIZ();
                        }
                        gyroscopeManager2.i = false;
                    }
                }
            }
        });
        return miniAppStatusService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        if (!(!FeedbackHelper.INSTANCE.getReportItems().isEmpty())) {
            C21505118z8.LIZ.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = ((VECameraController) aLambdaS866S0100000_35.l0).b;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver((VECameraController) aLambdaS866S0100000_35.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return C1772610w7U.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Paint paint = new Paint();
        QponDownloadStateButton qponDownloadStateButton = (QponDownloadStateButton) aLambdaS866S0100000_35.l0;
        paint.setColor(-1);
        paint.setTextSize(13 * qponDownloadStateButton.a);
        paint.setTextAlign(Paint.Align.CENTER);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        InterfaceC1778310wGg interfaceC1778310wGg = (InterfaceC1778310wGg) ((MomentByteBenchServiceImpl) aLambdaS866S0100000_35.l0).LIZ.getValue();
        if (interfaceC1778310wGg != null) {
            return (JingxuanMomentCameraConfiguration) interfaceC1778310wGg.LIZLLL(JingxuanMomentCameraConfiguration.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        InterfaceC1778310wGg interfaceC1778310wGg = (InterfaceC1778310wGg) ((MomentByteBenchServiceImpl) aLambdaS866S0100000_35.l0).LIZ.getValue();
        if (interfaceC1778310wGg != null) {
            return (MomentCameraConfiguration) interfaceC1778310wGg.LIZLLL(MomentCameraConfiguration.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        IAVTransformService.ITransformCallback iTransformCallback = (IAVTransformService.ITransformCallback) aLambdaS866S0100000_35.l0;
        if (iTransformCallback != null) {
            iTransformCallback.finish(-1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1771650w5w topNavigationBarViewModel = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getTopNavigationBarViewModel();
        if (topNavigationBarViewModel != null) {
            topNavigationBarViewModel.setTopBarNavigationBarViewVisible(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        c1766590vxm.LIZ(application).LIZ();
        ((IAVLoaderService.ILoaderCallback) aLambdaS866S0100000_35.l0).finish(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Paint paint = new Paint(((com.ss.android.ugc.aweme.longervideo.landscape.view.BatteryView) aLambdaS866S0100000_35.l0).getBorderPaint());
        paint.setStrokeWidth(0.0f);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new vip status");
        sb.append(((GetMySubscriptionsResponse) aLambdaS866S0100000_35.l0).LJJLIIIJLLLLLLLZ());
        sb.append(" recevied");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1771650w5w topNavigationBarViewModel = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getTopNavigationBarViewModel();
        if (topNavigationBarViewModel != null) {
            topNavigationBarViewModel.setTopBarNavigationBarViewVisible(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("database version ");
        sb.append(((SupportSQLiteDatabase) aLambdaS866S0100000_35.l0).getVersion());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Paint paint = new Paint();
        SeekBar seekBar = (SeekBar) aLambdaS866S0100000_35.l0;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(seekBar.getResources(), R.color.__res_0x7f061588));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return Integer.valueOf(ViewConfiguration.get(((SeekBar) aLambdaS866S0100000_35.l0).getContext()).getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return PzDatabase.LIZ.LIZ(((PzConfigHelper) aLambdaS866S0100000_35.l0).LIZ).LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return PzDatabase.LIZ.LIZ(((PzDBHelper) aLambdaS866S0100000_35.l0).LIZJ).LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return PzDatabase.LIZ.LIZ(((PzDBHelper) aLambdaS866S0100000_35.l0).LIZJ).LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return PzDatabase.LIZ.LIZ(((PzDBHelper) aLambdaS866S0100000_35.l0).LIZJ).LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return PzDatabase.LIZ.LIZ(((PzDBHelper) aLambdaS866S0100000_35.l0).LIZJ).LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return PzDatabase.LIZ.LIZ(((PzServiceConfigHelper) aLambdaS866S0100000_35.l0).LIZ).LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
        ((ConcurrentLinkedQueue) PzDBCacheManager.LIZLLL.getValue()).add((Function1) aLambdaS866S0100000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
        Function1 function1 = (Function1) aLambdaS866S0100000_35.l0;
        synchronized (pzDBCacheManager) {
            PzDBCacheManager.CacheData.LIZIZ(PzDBCacheManager.LIZ(), null, new ALambdaS866S0100000_35(function1, (Function1<? super PzJournalCacheDatabase, Unit>) 283), function1, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Object systemService = ((OCRCameraHelper) aLambdaS866S0100000_35.l0).LIZ.getSystemService("camera");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        return (CameraManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        NoteLoadingAnimationView noteLoadingAnimationView = new NoteLoadingAnimationView(((PoiVideoView) aLambdaS866S0100000_35.l0).c);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(noteLoadingAnimationView, layoutParams);
        return noteLoadingAnimationView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new PropertyStore(KevaSpAopHook.getSharedPreferences((Context) aLambdaS866S0100000_35.l0, "av_ab_vesdk_panel.xml", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new PropertyStore(KevaSpAopHook.getSharedPreferences((Context) aLambdaS866S0100000_35.l0, "av_ab_vesdk.xml", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Paint paint = new Paint();
        paint.setShader(((VosMaskView) aLambdaS866S0100000_35.l0).getGradient());
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity activity = ((NowCameraFragment) aLambdaS866S0100000_35.l0).getActivity();
        if (activity != null) {
            return C1772610w7U.LIZ(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Context context = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1772190w6o(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        LivePreviewController livePreviewController = (LivePreviewController) aLambdaS866S0100000_35.l0;
        final AtomicBoolean atomicBoolean = livePreviewController.f;
        final InterfaceC687550QrG interfaceC687550QrG = livePreviewController.c;
        final ILivePreviewFrameController iLivePreviewFrameController = (ILivePreviewFrameController) livePreviewController.g.getValue();
        return new AbstractC1776210wDI(atomicBoolean, interfaceC687550QrG, iLivePreviewFrameController) { // from class: X.0wDG
            public boolean LJ;

            @Override // X.AbstractC1776210wDI, com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJII() {
                SurfaceInfo surfaceInfo = this.LIZLLL;
                if (surfaceInfo != null) {
                    ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
                    if (iLivePreviewFrameController2 != null) {
                        iLivePreviewFrameController2.sendCameraPipelineLog("ADD_SURFACE_TEXTURE", "switchCamera");
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, surfaceInfo.getSurfaceTexture(), surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.ADD_SURFACE_TEXTURE));
                }
            }

            @Override // X.AbstractC1776210wDI, com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJIIL() {
                SurfaceInfo surfaceInfo;
                if (this.LJ) {
                    this.LJ = false;
                    return;
                }
                if (this.LIZIZ.l0().getCameraController().LLJJI().LJJIIJ() != 3 && (surfaceInfo = this.LIZLLL) != null) {
                    ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
                    if (iLivePreviewFrameController2 != null) {
                        iLivePreviewFrameController2.sendCameraPipelineLog("ADD_SURFACE_TEXTURE", "openCamera");
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, surfaceInfo.getSurfaceTexture(), surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.ADD_SURFACE_TEXTURE));
                }
            }

            @Override // X.AbstractC1776210wDI
            public final void LJIIJJI(String reason, boolean z) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (this.LIZLLL != null) {
                    ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
                    if (iLivePreviewFrameController2 != null) {
                        iLivePreviewFrameController2.sendCameraPipelineLog("REMOVE_SURFACE_TEXTURE", reason);
                    }
                    TETextureCapturePipeline tETextureCapturePipeline = new TETextureCapturePipeline(0, null, null, TETextureCapturePipeline.SURFACE_OPERATION.REMOVE_SURFACE_TEXTURE);
                    if (z) {
                        this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(tETextureCapturePipeline);
                        return;
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().stopPreview();
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(tETextureCapturePipeline);
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJIJLIJ();
                }
            }

            @Override // X.AbstractC1776210wDI
            public final void LJIIJ(SurfaceInfo surfaceInfo, String triggerReason) {
                Intrinsics.checkNotNullParameter(surfaceInfo, "surfaceInfo");
                Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
                TETextureCapturePipeline tETextureCapturePipeline = new TETextureCapturePipeline(surfaceInfo.LIZ, surfaceInfo.getSurfaceTexture(), surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.ADD_SURFACE_TEXTURE);
                if (this.LIZIZ.l0().getCameraController().LLJJI().LJJIIJ() != 3 && this.LIZIZ.l0().getCameraController().LLJJI().LJJIIJ() != 2) {
                    ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
                    if (iLivePreviewFrameController2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(triggerReason);
                        sb.append("_UpdatePipelineAndOpenCamera_");
                        sb.append(this.LIZIZ.l0().getCameraController().LLJJI().LJJIIJ());
                        iLivePreviewFrameController2.sendCameraPipelineLog("ADD_SURFACE_TEXTURE", StringBuilderCache.release(sb));
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(tETextureCapturePipeline);
                    this.LIZIZ.CO0(C1496380ovx.LIZ("bpea-camera_tools_live_scene_open"), true);
                    return;
                }
                ILivePreviewFrameController iLivePreviewFrameController3 = this.LIZJ;
                if (iLivePreviewFrameController3 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(triggerReason);
                    sb2.append("_UpdatePipelineAndReStartPreview");
                    iLivePreviewFrameController3.sendCameraPipelineLog("ADD_SURFACE_TEXTURE", StringBuilderCache.release(sb2));
                }
                this.LIZIZ.l0().getCameraController().LLJJI().stopPreview();
                this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(tETextureCapturePipeline);
                this.LIZIZ.l0().getCameraController().LLJJI().LJJIJLIJ();
                this.LJ = true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(atomicBoolean, interfaceC687550QrG, iLivePreviewFrameController);
                Intrinsics.checkNotNullParameter(atomicBoolean, "isAtLiveTab");
                Intrinsics.checkNotNullParameter(interfaceC687550QrG, "cameraApiComponent");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        LivePreviewController livePreviewController = (LivePreviewController) aLambdaS866S0100000_35.l0;
        final AtomicBoolean atomicBoolean = livePreviewController.f;
        final InterfaceC687550QrG interfaceC687550QrG = livePreviewController.c;
        final ILivePreviewFrameController iLivePreviewFrameController = (ILivePreviewFrameController) livePreviewController.g.getValue();
        return new AbstractC1776210wDI(atomicBoolean, interfaceC687550QrG, iLivePreviewFrameController) { // from class: X.0wDH
            public boolean LJ;
            public boolean LJFF;

            @Override // X.AbstractC1776210wDI, com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJIIL() {
                if (this.LJFF) {
                    this.LJFF = false;
                } else {
                    super.LJIIL();
                }
            }

            @Override // X.AbstractC1776210wDI
            public final void LJIIJJI(String reason, boolean z) {
                TETextureCapturePipeline tETextureCapturePipeline;
                Intrinsics.checkNotNullParameter(reason, "reason");
                SurfaceInfo surfaceInfo = this.LIZLLL;
                if (surfaceInfo != null) {
                    ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
                    if (iLivePreviewFrameController2 != null) {
                        iLivePreviewFrameController2.sendCameraPipelineLog("REMOVE_SURFACE", reason);
                    }
                    if (z) {
                        tETextureCapturePipeline = new TETextureCapturePipeline(surfaceInfo.LIZ, surfaceInfo.getSurfaceTexture(), surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.REMOVE_SURFACE);
                    } else {
                        tETextureCapturePipeline = new TETextureCapturePipeline(surfaceInfo.LIZ, surfaceInfo.getSurfaceTexture(), surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.REMOVE_SURFACE);
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(tETextureCapturePipeline);
                }
            }

            @Override // X.AbstractC1776210wDI
            public final void LJIIJ(SurfaceInfo surfaceInfo, String triggerReason) {
                Intrinsics.checkNotNullParameter(surfaceInfo, "surfaceInfo");
                Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
                if (this.LIZIZ.l0().getCameraController().LLJJI().LJJIIJ() != 3) {
                    ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
                    if (iLivePreviewFrameController2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(triggerReason);
                        sb.append("_UpdatePipelineAndOpenCamera_");
                        sb.append(this.LIZIZ.l0().getCameraController().LLJJI().LJJIIJ());
                        iLivePreviewFrameController2.sendCameraPipelineLog("ADD_SURFACE", StringBuilderCache.release(sb));
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, null, surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.ADD_SURFACE));
                    this.LIZIZ.CO0(C1496380ovx.LIZ("bpea-camera_tools_live_scene_open"), true);
                    this.LJ = true;
                    return;
                }
                if (((Boolean) LivePreviewEnableCamera2RestartPreviewOptimize.LIZ.getValue()).booleanValue() && this.LJ) {
                    ILivePreviewFrameController iLivePreviewFrameController3 = this.LIZJ;
                    if (iLivePreviewFrameController3 != null) {
                        iLivePreviewFrameController3.sendCameraPipelineLog("CHANGE_SURFACE", triggerReason);
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, null, surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.CHANGE_SURFACE));
                } else {
                    ILivePreviewFrameController iLivePreviewFrameController4 = this.LIZJ;
                    if (iLivePreviewFrameController4 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(triggerReason);
                        sb2.append("_UpdatePipelineAndReStartPreview");
                        iLivePreviewFrameController4.sendCameraPipelineLog("ADD_SURFACE", StringBuilderCache.release(sb2));
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().stopPreview();
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, null, surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.ADD_SURFACE));
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJIJLIJ();
                    this.LJFF = true;
                }
                this.LJ = true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(atomicBoolean, interfaceC687550QrG, iLivePreviewFrameController);
                Intrinsics.checkNotNullParameter(atomicBoolean, "isAtLiveTab");
                Intrinsics.checkNotNullParameter(interfaceC687550QrG, "cameraApiComponent");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        LivePreviewController livePreviewController = (LivePreviewController) aLambdaS866S0100000_35.l0;
        final AtomicBoolean atomicBoolean = livePreviewController.f;
        final InterfaceC687550QrG interfaceC687550QrG = livePreviewController.c;
        final ILivePreviewFrameController iLivePreviewFrameController = (ILivePreviewFrameController) livePreviewController.g.getValue();
        return new AbstractC1776210wDI(atomicBoolean, interfaceC687550QrG, iLivePreviewFrameController) { // from class: X.0wDJ
            @Override // X.AbstractC1776210wDI
            public final void LJIIJJI(String reason, boolean z) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                SurfaceInfo surfaceInfo = this.LIZLLL;
                if (surfaceInfo != null) {
                    ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
                    if (iLivePreviewFrameController2 != null) {
                        iLivePreviewFrameController2.sendCameraPipelineLog("REMOVE_SURFACE", reason);
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, null, surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.REMOVE_SURFACE));
                }
            }

            @Override // X.AbstractC1776210wDI
            public final void LJIIJ(SurfaceInfo surfaceInfo, String triggerReason) {
                Intrinsics.checkNotNullParameter(surfaceInfo, "surfaceInfo");
                Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
                if (this.LIZIZ.l0().getCameraController().LLJJI().LJJIIJ() != 3) {
                    ILivePreviewFrameController iLivePreviewFrameController2 = this.LIZJ;
                    if (iLivePreviewFrameController2 != null) {
                        iLivePreviewFrameController2.sendCameraPipelineLog("ADD_SURFACE", triggerReason);
                    }
                    this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, null, surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.ADD_SURFACE));
                    this.LIZIZ.CO0(C1496380ovx.LIZ("bpea-camera_tools_live_scene_open"), true);
                    return;
                }
                ILivePreviewFrameController iLivePreviewFrameController3 = this.LIZJ;
                if (iLivePreviewFrameController3 != null) {
                    iLivePreviewFrameController3.sendCameraPipelineLog("CHANGE_SURFACE", triggerReason);
                }
                this.LIZIZ.l0().getCameraController().LLJJI().LJJJJI(new TETextureCapturePipeline(surfaceInfo.LIZ, null, surfaceInfo.LIZIZ, TETextureCapturePipeline.SURFACE_OPERATION.CHANGE_SURFACE));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(atomicBoolean, interfaceC687550QrG, iLivePreviewFrameController);
                Intrinsics.checkNotNullParameter(atomicBoolean, "isAtLiveTab");
                Intrinsics.checkNotNullParameter(interfaceC687550QrG, "cameraApiComponent");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1771650w5w topNavigationBarViewModel = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getTopNavigationBarViewModel();
        if (topNavigationBarViewModel != null) {
            topNavigationBarViewModel.setTopBarNavigationBarViewVisible(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity activity = ((MomentCameraFragment) aLambdaS866S0100000_35.l0).getActivity();
        if (activity != null) {
            return (C1771120w55) ViewModelProviders.of(activity).get(C1771120w55.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (PreviewPanelViewModel) ViewModelProviders.of((MomentCameraFragment) aLambdaS866S0100000_35.l0).get(PreviewPanelViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivityRequireActivity = ((MomentCameraFragment) aLambdaS866S0100000_35.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return C1771140w57.LIZ(fragmentActivityRequireActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final MomentPublishViewModel momentPublishViewModel = (MomentPublishViewModel) aLambdaS866S0100000_35.l0;
        final MomentEdit momentEdit = momentPublishViewModel.p;
        if (momentEdit != null) {
            return new Object(momentEdit, momentPublishViewModel) { // from class: X.0w4p
                public final IMomentEdit LIZ;
                public final CoroutineScope LIZIZ;
                public final MutableSharedFlow<Boolean> LIZJ;

                {
                    Intrinsics.checkNotNullParameter(momentEdit, "iEdit");
                    Intrinsics.checkNotNullParameter(momentPublishViewModel, "externalScope");
                    this.LIZ = momentEdit;
                    this.LIZIZ = momentPublishViewModel;
                    this.LIZJ = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5, null);
                }
            };
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        MomentEffectRepoConfig momentEffectRepoConfig = new MomentEffectRepoConfig();
        momentEffectRepoConfig.setFilterPanel("cf-story-effect");
        IMomentEffectRepo iMomentEffectRepoCreateEffectRepo = C1774080w9r.LIZ.createEffectRepo(momentEffectRepoConfig);
        ((MomentEffectRepoImpl) iMomentEffectRepoCreateEffectRepo).preObserve(((MomentFilterWidget) aLambdaS866S0100000_35.l0).a);
        return iMomentEffectRepoCreateEffectRepo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        boolean zEnablePassiveSendLocation;
        IMomentCameraImCallback iMomentCameraImCallback = ((ImCameraFragment) aLambdaS866S0100000_35.l0).p;
        if (iMomentCameraImCallback != null) {
            zEnablePassiveSendLocation = iMomentCameraImCallback.enablePassiveSendLocation();
        } else {
            zEnablePassiveSendLocation = false;
        }
        return Boolean.valueOf(zEnablePassiveSendLocation);
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1771330w5Q.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        boolean zEnablePassiveSendLocation;
        IMomentCameraImCallback callback = ((ImPublishView) aLambdaS866S0100000_35.l0).getCallback();
        if (callback != null) {
            zEnablePassiveSendLocation = callback.enablePassiveSendLocation();
        } else {
            zEnablePassiveSendLocation = false;
        }
        return Boolean.valueOf(zEnablePassiveSendLocation);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((ImPublishView) aLambdaS866S0100000_35.l0).LJJII();
        ((ImPublishView) aLambdaS866S0100000_35.l0).LJIILL(true, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1404390mXa.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1404370mXY cameraActivityViewModel;
        ImShootView imShootView = (ImShootView) aLambdaS866S0100000_35.l0;
        boolean z = true;
        if (!imShootView.j && ((cameraActivityViewModel = imShootView.getCameraActivityViewModel()) == null || !cameraActivityViewModel.Yk1())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        List<String> list = MomentPublishViewModel.q;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1771170w5A.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1771470w5e.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        boolean enableTitian;
        MomentCameraInitConfig momentCameraInitConfig = ((MomentCamera) aLambdaS866S0100000_35.l0).LJIIIIZZ;
        if (momentCameraInitConfig != null) {
            enableTitian = momentCameraInitConfig.getEnableTitian();
        } else {
            enableTitian = false;
        }
        return Boolean.valueOf(enableTitian);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (PreviewPanelViewModel) ViewModelProviders.of(fragmentActivity).get(PreviewPanelViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) ((RecorderManager) aLambdaS866S0100000_35.l0).bdpAppContext.getService(ForeBackgroundService.class);
        final RecorderManager recorderManager = (RecorderManager) aLambdaS866S0100000_35.l0;
        foreBackgroundService.registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: com.tt.miniapp.audio.RecorderManager$mForeBackgroundService$2$1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
                RecorderManager recorderManager2 = recorderManager;
                synchronized (recorderManager2) {
                    if (recorderManager2.mIsRecord) {
                        recorderManager2.pause();
                    }
                }
            }
        });
        return foreBackgroundService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1771470w5e.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (PageTimeline) ((StreamAudioReport) aLambdaS866S0100000_35.l0).getAppContext().getService(PageTimeline.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        AudioManager audioManager = ((com.tt.miniapp.business.device.DeviceServiceImpl) aLambdaS866S0100000_35.l0).getAudioManager();
        if (audioManager != null) {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((CanvasRendererService) ((MiniAppCardClient) aLambdaS866S0100000_35.l0).appContext.getService(CanvasRendererService.class)).getCanvasRender(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BdpLogger.e("AwemeUserCardController", "getFollowState failed, user not found");
        ((Function1) aLambdaS866S0100000_35.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((CanvasRendererService) ((Canvas) aLambdaS866S0100000_35.l0).getAppContext().getService(CanvasRendererService.class)).getCanvasRender(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return (JsRuntimeService) ((SonicCanvasRenderer) aLambdaS866S0100000_35.l0).getAppContext().getService(JsRuntimeService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws Resources.NotFoundException {
        RemoteDebugStatusView remoteDebugStatusView = (RemoteDebugStatusView) aLambdaS866S0100000_35.l0;
        remoteDebugStatusView.setConnected(remoteDebugStatusView.getMRemoteDebugManager().getServerType(), ((RemoteDebugStatusView) aLambdaS866S0100000_35.l0).getMRemoteDebugManager().getMIsPerformanceTest());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((BdpLocateService) BdpManager.getInst().getService(BdpLocateService.class)).createLocateInstance(((AppbrandChooseLocationActivity) aLambdaS866S0100000_35.l0).getApplication());
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BdpLocateService locateService = ((LocationCore) aLambdaS866S0100000_35.l0).getLocateService();
        if (locateService != null) {
            return locateService.createLocateInstance(BdpBaseApp.getApplication());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BdpAppContext appContext = ((LocationCore) aLambdaS866S0100000_35.l0).getAppContext();
        if (appContext != null) {
            return (MiniAppSecrecyService) appContext.getService(MiniAppSecrecyService.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        AppAuthResultListener mResultListener;
        if (!((BaseLynxAuthView) aLambdaS866S0100000_35.l0).subscriberCallback.get() && (mResultListener = ((BaseLynxAuthView) aLambdaS866S0100000_35.l0).getMResultListener()) != null) {
            mResultListener.onError("operation time out");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject rtcConfig = ((MiniAppRtcService) aLambdaS866S0100000_35.l0).getRtcConfig();
        if (rtcConfig == null || (jSONArrayOptJSONArray = rtcConfig.optJSONArray(Settings.RtcRoomConfig.RUNTIME_PARAMETERS.toString())) == null) {
            return new JSONArray();
        }
        return jSONArrayOptJSONArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject rtcConfig = ((MiniAppRtcService) aLambdaS866S0100000_35.l0).getRtcConfig();
        if (rtcConfig == null || (jSONArrayOptJSONArray = rtcConfig.optJSONArray(Settings.RtcRoomConfig.SCENARIO_TYPE.toString())) == null) {
            return new JSONArray();
        }
        return jSONArrayOptJSONArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) ((com.tt.miniapp.senser.AccelerometerManager) aLambdaS866S0100000_35.l0).mBdpAppContext.getService(ForeBackgroundService.class);
        final com.tt.miniapp.senser.AccelerometerManager accelerometerManager = (com.tt.miniapp.senser.AccelerometerManager) aLambdaS866S0100000_35.l0;
        foreBackgroundService.registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: com.tt.miniapp.senser.AccelerometerManager$mForeBackgroundService$2$1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
                if (!accelerometerManager.mStopListenWhenBackground) {
                    AccelerometerManager accelerometerManager2 = accelerometerManager;
                    synchronized (accelerometerManager2) {
                        if (accelerometerManager2.mCurrentOpen) {
                            accelerometerManager2.stopListen();
                            accelerometerManager2.mStopListenWhenBackground = true;
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onForeground() {
                if (accelerometerManager.mStopListenWhenBackground) {
                    AccelerometerManager accelerometerManager2 = accelerometerManager;
                    synchronized (accelerometerManager2) {
                        if (accelerometerManager2.mCurrentOpen) {
                            accelerometerManager2.startListen();
                        }
                        accelerometerManager2.mStopListenWhenBackground = false;
                    }
                }
            }
        });
        return foreBackgroundService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) ((com.tt.miniapp.senser.CompassManager) aLambdaS866S0100000_35.l0).mBdpAppContext.getService(ForeBackgroundService.class);
        final com.tt.miniapp.senser.CompassManager compassManager = (com.tt.miniapp.senser.CompassManager) aLambdaS866S0100000_35.l0;
        foreBackgroundService.registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: com.tt.miniapp.senser.CompassManager$mForeBackgroundService$2$1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
                CompassManager compassManager2 = compassManager;
                if (!compassManager2.mStopListenWhenBackground) {
                    synchronized (compassManager2) {
                        if (compassManager2.mCurrentOpen) {
                            compassManager2.stopListen();
                            compassManager2.mStopListenWhenBackground = true;
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onForeground() {
                CompassManager compassManager2 = compassManager;
                if (compassManager2.mStopListenWhenBackground) {
                    synchronized (compassManager2) {
                        if (compassManager2.mCurrentOpen) {
                            compassManager2.startListen();
                        }
                        compassManager2.mStopListenWhenBackground = false;
                    }
                }
            }
        });
        return foreBackgroundService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) ((com.tt.miniapp.senser.GyroscopeManager) aLambdaS866S0100000_35.l0).bdpAppContext.getService(ForeBackgroundService.class);
        final com.tt.miniapp.senser.GyroscopeManager gyroscopeManager = (com.tt.miniapp.senser.GyroscopeManager) aLambdaS866S0100000_35.l0;
        foreBackgroundService.registerForeBackgroundListener(new ForeBackgroundService.ForeBackgroundListener() { // from class: com.tt.miniapp.senser.GyroscopeManager$mMiniAppStatusService$2$1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackgroundOverLimitTime() {
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
                if (!gyroscopeManager.mStopListenWhenBackground) {
                    GyroscopeManager gyroscopeManager2 = gyroscopeManager;
                    synchronized (gyroscopeManager2) {
                        if (gyroscopeManager2.mCurrentOpen) {
                            gyroscopeManager2.stopListen();
                            gyroscopeManager2.mStopListenWhenBackground = true;
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onForeground() {
                if (gyroscopeManager.mStopListenWhenBackground) {
                    GyroscopeManager gyroscopeManager2 = gyroscopeManager;
                    synchronized (gyroscopeManager2) {
                        if (gyroscopeManager2.mCurrentOpen) {
                            gyroscopeManager2.startListen();
                        }
                        gyroscopeManager2.mStopListenWhenBackground = false;
                    }
                }
            }
        });
        return foreBackgroundService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Looper looper = HandlerThreadUtil.getDefaultHandlerThread().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getDefaultHandlerThread().looper");
        BdpHandler bdpHandler = new BdpHandler(looper, (DarkWaterMarkLayout) aLambdaS866S0100000_35.l0);
        QmiHandler.setName2(bdpHandler, "DarkWaterMarkLayout$handler$2_invoke");
        return bdpHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject config = ((VideoSelectionStrategyModule) aLambdaS866S0100000_35.l0).getConfig();
        if (config != null && (jSONArrayOptJSONArray = config.optJSONArray("curve_config")) != null) {
            return ConditionConfigGroup.Companion.parse("curve", jSONArrayOptJSONArray);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject config = ((VideoSelectionStrategyModule) aLambdaS866S0100000_35.l0).getConfig();
        if (config != null && (jSONArrayOptJSONArray = config.optJSONArray("filter_config")) != null) {
            return ConditionConfigGroup.Companion.parse("filter", jSONArrayOptJSONArray);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((TELibraryLoaderManager) aLambdaS866S0100000_35.l0).getClass();
        final TELibraryLoaderManager tELibraryLoaderManager = (TELibraryLoaderManager) aLambdaS866S0100000_35.l0;
        return new DownloadableModelSupportLibraryLoader() { // from class: X.0vxn
            @Override // com.ss.android.ugc.effectmanager.DownloadableModelSupportLibraryLoader
            public final void loadLibrary(String str) {
                Librarian.LJ(tELibraryLoaderManager.LIZ, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((NowCameraFragment) aLambdaS866S0100000_35.l0).getClass();
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        return new C1772480w7H(brandService.getString(R.string.__res_0x7f116453, BrandService.LIZIZ), MomentTabState.NEW_MOMENT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1770070w3O c1770070w3O = ((NowCameraRecorder) aLambdaS866S0100000_35.l0).LJIIL;
        if (c1770070w3O == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initConfig");
            c1770070w3O = null;
        }
        return Boolean.valueOf(c1770070w3O.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Object systemService = ((BaseFeatureComponent) aLambdaS866S0100000_35.l0).LIZ.getSystemService("accessibility");
        if (systemService instanceof AccessibilityManager) {
            return (AccessibilityManager) systemService;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1404390mXa.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        NowCameraRecorder nowCameraRecorder;
        NowCameraController cameraController = ((NowCameraShootView) aLambdaS866S0100000_35.l0).getCameraController();
        if (cameraController != null && (nowCameraRecorder = cameraController.b) != null) {
            nowCameraRecorder.LJFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1404370mXY cameraActivityViewModel;
        NowCameraShootView nowCameraShootView = (NowCameraShootView) aLambdaS866S0100000_35.l0;
        boolean z = true;
        if (!nowCameraShootView.c && ((cameraActivityViewModel = nowCameraShootView.getCameraActivityViewModel()) == null || !cameraActivityViewModel.Yk1())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        NowShootViewModel nowShootViewModel = ((NowCameraShootView) aLambdaS866S0100000_35.l0).d;
        if (nowShootViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel = null;
        }
        nowShootViewModel.nl1();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((InterfaceC1772420w7B) aLambdaS866S0100000_35.l0).LJIJ();
        return new C1772480w7H("喊话", MomentTabState.NOTES_MOMENT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        C1771980w6T c1771980w6T = NowPublishViewModel.B;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        c1771980w6T.getClass();
        return C1771980w6T.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS866S0100000_35.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1771470w5e.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        MomentEffectRepoConfig momentEffectRepoConfig = new MomentEffectRepoConfig();
        momentEffectRepoConfig.setFilterPanel("cf-story-effect");
        IMomentEffectRepo iMomentEffectRepoCreateEffectRepo = C1774070w9q.LIZ.createEffectRepo(momentEffectRepoConfig);
        ((MomentEffectRepoImpl) iMomentEffectRepoCreateEffectRepo).preObserve(((NowCameraFilterComponent) aLambdaS866S0100000_35.l0).a);
        return iMomentEffectRepoCreateEffectRepo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1771980w6T c1771980w6T = NowPublishViewModel.B;
        FragmentActivity activity = ((NowCameraFragment) aLambdaS866S0100000_35.l0).getActivity();
        c1771980w6T.getClass();
        return C1771980w6T.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行Add动画   info=");
        sb.append((C1758650vky) aLambdaS866S0100000_35.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行Remove动画   info:");
        sb.append((C1758640vkx) aLambdaS866S0100000_35.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Paint paint = new Paint(((LandscapeBatteryView) aLambdaS866S0100000_35.l0).getBorderPaint());
        paint.setStrokeWidth(0.0f);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LynxMap lynxMap = (LynxMap) aLambdaS866S0100000_35.l0;
        lynxMap.addView(lynxMap.mMapView, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new File(((PathService) ((BdpAppContext) aLambdaS866S0100000_35.l0).getService(PathService.class)).getCurrentContextTempDir(), "tma/downloadfile/").getAbsolutePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        NowCameraPublishView nowCameraPublishView = ((NowCameraFragment) aLambdaS866S0100000_35.l0).r;
        if (nowCameraPublishView != null) {
            nowCameraPublishView.getRootContainerView();
            C1772870w7u.LIZLLL(nowCameraPublishView);
        }
        C1352030lB8 c1352030lB8VV = ((NowCameraFragment) aLambdaS866S0100000_35.l0).vV();
        if (c1352030lB8VV != null) {
            c1352030lB8VV.a = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = ((RefererPolicy) aLambdaS866S0100000_35.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("backgroundAudioManager");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new C1795330wi8(jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = ((RefererPolicy) aLambdaS866S0100000_35.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("canvasImage");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new C1795330wi8(jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = ((RefererPolicy) aLambdaS866S0100000_35.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("image");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new C1795330wi8(jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = ((RefererPolicy) aLambdaS866S0100000_35.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("innerAudioContext");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new C1795330wi8(jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = ((RefererPolicy) aLambdaS866S0100000_35.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("livePlayer");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new C1795330wi8(jSONObjectOptJSONObject, "origin");
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = ((RefererPolicy) aLambdaS866S0100000_35.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("previewImage");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new C1795330wi8(jSONObjectOptJSONObject, "origin");
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = ((RefererPolicy) aLambdaS866S0100000_35.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject(UGCMonitor.TYPE_VIDEO);
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new C1795330wi8(jSONObjectOptJSONObject, "origin");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        if (LynxKryptonEngineAbility.addedSurfaceId > 0 && ((LynxKryptonEngineAbility) aLambdaS866S0100000_35.l0).mKryptonApp != null) {
            KryptonDownStreamManager kryptonDownStreamManager = KryptonDownStreamManager.getInstance();
            KryptonApp kryptonApp = ((LynxKryptonEngineAbility) aLambdaS866S0100000_35.l0).mKryptonApp;
            Intrinsics.checkNotNull(kryptonApp);
            kryptonDownStreamManager.removeDownStreamSurface(kryptonApp, "miniGame", LynxKryptonEngineAbility.addedSurfaceId);
            LynxKryptonEngineAbility.addedSurfaceId = 0L;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        NowCameraFragment nowCameraFragment = (NowCameraFragment) aLambdaS866S0100000_35.l0;
        if (nowCameraFragment.w == 3) {
            NowCameraShootView nowCameraShootView = nowCameraFragment.s;
            if (nowCameraShootView != null) {
                nowCameraShootView.getRootContainerView();
                C1772870w7u.LIZLLL(nowCameraShootView);
            }
            C1352030lB8 c1352030lB8VV = ((NowCameraFragment) aLambdaS866S0100000_35.l0).vV();
            if (c1352030lB8VV != null) {
                c1352030lB8VV.a = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        NowCameraFragment nowCameraFragment = (NowCameraFragment) aLambdaS866S0100000_35.l0;
        if (nowCameraFragment.w == 4) {
            NowCameraShootView nowCameraShootView = nowCameraFragment.s;
            if (nowCameraShootView != null) {
                nowCameraShootView.getRootContainerView();
                C1772870w7u.LIZLLL(nowCameraShootView);
            }
            C1352030lB8 c1352030lB8VV = ((NowCameraFragment) aLambdaS866S0100000_35.l0).vV();
            if (c1352030lB8VV != null) {
                c1352030lB8VV.a = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        List<String> listSplit;
        String str = (String) ((LiveSchemaInfo) aLambdaS866S0100000_35.l0).l.getValue();
        if (str != null && (listSplit = new Regex("\\?").split(str, 0)) != null) {
            return (String) CollectionsKt___CollectionsKt.getOrNull(listSplit, 0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        List<String> listSplit;
        String str = (String) ((LiveSchemaInfo) aLambdaS866S0100000_35.l0).l.getValue();
        if (str != null && (listSplit = new Regex("\\?").split(str, 0)) != null) {
            return (String) CollectionsKt___CollectionsKt.getOrNull(listSplit, 1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        IVERecorderBusiness iVERecorderBusinessLJI = ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJI();
        BizApiRecorderImpl bizApiRecorderImpl = (BizApiRecorderImpl) aLambdaS866S0100000_35.l0;
        return new BizApiEffectController(iVERecorderBusinessLJI, bizApiRecorderImpl.a.LIZIZ, (BizApiRecorderSettingsHolder) bizApiRecorderImpl.j.getValue(), new BizApiEffectComposer(((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJI()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        IVERecorderBusiness iVERecorderBusinessLJI = ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJI();
        BizApiRecorderImpl bizApiRecorderImpl = (BizApiRecorderImpl) aLambdaS866S0100000_35.l0;
        return new BizApiRecorderCallbackRegistry(iVERecorderBusinessLJI, bizApiRecorderImpl.a.LIZIZ, new ALambdaS866S0100000_35(bizApiRecorderImpl, 146), new ALambdaS866S0100000_35((BizApiRecorderImpl) aLambdaS866S0100000_35.l0, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorderLJFF = ((RecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
        RecorderImpl recorderImpl = (RecorderImpl) aLambdaS866S0100000_35.l0;
        return new C1762050vqS(vERecorderLJFF, recorderImpl.e, recorderImpl.a.LIZIZ, new VERecorderComposer(recorderImpl.LJFF()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorderLJFF = ((RecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
        RecorderImpl recorderImpl = (RecorderImpl) aLambdaS866S0100000_35.l0;
        return new VEMediaController(vERecorderLJFF, recorderImpl.a.LIZIZ, recorderImpl.LJ().C, ((RecorderImpl) aLambdaS866S0100000_35.l0).LJ(), ((RecorderImpl) aLambdaS866S0100000_35.l0).getAudioController(), ((RecorderImpl) aLambdaS866S0100000_35.l0).a.LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorderLJFF = ((RecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
        RecorderImpl recorderImpl = (RecorderImpl) aLambdaS866S0100000_35.l0;
        return new VERecorderCallbackRegistry(vERecorderLJFF, recorderImpl.a.LIZIZ, recorderImpl.e, new ALambdaS866S0100000_35(recorderImpl, 161), new ALambdaS866S0100000_35((RecorderImpl) aLambdaS866S0100000_35.l0, 162));
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Function1<? super InterfaceC1765840vwZ, ? extends LifecycleObserver> function1;
        LifecycleObserver lifecycleObserverInvoke;
        VERecorder vERecorderLIZ = ((C1764720vul) aLambdaS866S0100000_35.l0).LIZ();
        C1764720vul c1764720vul = (C1764720vul) aLambdaS866S0100000_35.l0;
        InterfaceC1764730vum interfaceC1764730vum = c1764720vul.LIZIZ;
        C1764760vup c1764760vup = c1764720vul.LIZJ;
        LiteCamVECameraController liteCamVECameraController = new LiteCamVECameraController(vERecorderLIZ, interfaceC1764730vum, c1764760vup.LIZIZ, c1764760vup.LJFF, c1764760vup.LJI, c1764760vup.LJII);
        C1764720vul c1764720vul2 = (C1764720vul) aLambdaS866S0100000_35.l0;
        if (c1764720vul2.LIZ != null && (function1 = c1764720vul2.LIZJ.LIZLLL) != null && (lifecycleObserverInvoke = function1.invoke(liteCamVECameraController)) != null) {
            c1764720vul2.LIZ.getLifecycle().addObserver(lifecycleObserverInvoke);
        }
        return liteCamVECameraController;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        PreviewViewHelper previewViewHelper = (PreviewViewHelper) aLambdaS866S0100000_35.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(previewViewHelper.LIZIZ, previewViewHelper.LJI);
        PreviewViewHelper previewViewHelper2 = (PreviewViewHelper) aLambdaS866S0100000_35.l0;
        if (previewViewHelper2.LJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(previewViewHelper2.LIZIZ, previewViewHelper2.LIZIZ());
            ((PreviewViewHelper) aLambdaS866S0100000_35.l0).LJ = false;
        }
        ((PreviewViewHelper) aLambdaS866S0100000_35.l0).getClass();
        ((PreviewViewHelper) aLambdaS866S0100000_35.l0).LJIIJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(((NaviRenderView) aLambdaS866S0100000_35.l0).getContext()).getAbsolutePath());
        sb.append("/ve_recorder_navi");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JsRuntime orNull = ((JsRuntimeService) ((LynxKryptonUnityGameLoaderService) aLambdaS866S0100000_35.l0).getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        if (orNull != null) {
            return orNull.getJscLoader();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws NumberFormatException {
        C1792090wcu.LIZIZ("MediaRecorder", "Start recorder");
        MediaRecorderImpl mediaRecorderImpl = (MediaRecorderImpl) aLambdaS866S0100000_35.l0;
        MediaRecorderImpl.LJ(mediaRecorderImpl, mediaRecorderImpl.LJIJJ, 0, null, 0.0f, 0, null, 60);
        ((MediaRecorderImpl) aLambdaS866S0100000_35.l0).LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return new File(((PathService) ((CpRequestServiceImpl) aLambdaS866S0100000_35.l0).getAppContext().getService(PathService.class)).getCurrentContextTempDir(), "tma/downloadfile/").getAbsolutePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        SparseArray sparseArray = new SparseArray();
        Iterator<BdpPermission> it = ((AuthorizationService) ((BdpAppContext) aLambdaS866S0100000_35.l0).getService(AuthorizationService.class)).getAuthorizeManager().getAllPermissionList().iterator();
        while (it.hasNext()) {
            sparseArray.put(it.next().getPermissionId(), new Object());
        }
        return sparseArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        List<String> listLIZLLL;
        C1790250wZw c1790250wZw = PizzaDBJournalCacheConfigAB.LIZ;
        String domain = ((PzDBHelper) aLambdaS866S0100000_35.l0).LIZ;
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (((Boolean) PizzaDBJournalCacheConfigAB.LIZJ.getValue()).booleanValue() && (listLIZLLL = PizzaDBJournalCacheConfigAB.LIZ().LIZLLL()) != null && listLIZLLL.contains(domain)) {
            PzDBHelper pzDBHelper = (PzDBHelper) aLambdaS866S0100000_35.l0;
            return new PzDBCacheHelper(pzDBHelper.LIZ, pzDBHelper.LIZIZ, pzDBHelper.LIZJ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Fragment fragment = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).B;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostFragment");
            fragment = null;
        }
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new C1772260w6v(fragmentActivityRequireActivity, ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getTopRightBtn(), ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getTopNavigationBarViewModel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        View view = new View(((PoiVideoView) aLambdaS866S0100000_35.l0).c);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.common.utility.UIUtils.dip2Px(((PoiVideoView) aLambdaS866S0100000_35.l0).c, 400.0f));
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS393S0000000_35.get$arr$(57)));
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        View rootContainerView;
        C1771850w6G.LJII("hide publishView");
        InterfaceC1771070w50 interfaceC1771070w50 = ((MomentCameraFragment) aLambdaS866S0100000_35.l0).l;
        if (interfaceC1771070w50 != null && (rootContainerView = interfaceC1771070w50.getRootContainerView()) != null) {
            C1772870w7u.LIZJ(rootContainerView);
        }
        C1770930w4m c1770930w4m = ((MomentCameraFragment) aLambdaS866S0100000_35.l0).e;
        if (c1770930w4m != null) {
            c1770930w4m.a = false;
        }
        String str = C1770500w45.LIZ;
        C1770500w45.LIZLLL = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        boolean zLIZJ = MomentCameraRemoteSettings.LIZ().LIZJ();
        ((MomentShootViewModel) aLambdaS866S0100000_35.l0).getClass();
        if (MomentCameraRemoteSettings.LIZ().LJI()) {
            zLIZJ = C1771910w6M.LIZ.getBoolean("camera_facing_front_v2", zLIZJ);
        }
        if (zLIZJ) {
            return MomentCameraFacing.FRONT;
        }
        return MomentCameraFacing.BACK;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        MutableLiveData<Integer> mutableLiveData;
        IMAlbumWidget iMAlbumWidget = (IMAlbumWidget) aLambdaS866S0100000_35.l0;
        if (iMAlbumWidget.j != null) {
            iMAlbumWidget.LJ(true);
            RandomAnimViewModel randomAnimViewModel = ((IMAlbumWidget) aLambdaS866S0100000_35.l0).i;
            if (randomAnimViewModel != null && (mutableLiveData = randomAnimViewModel.g) != null) {
                mutableLiveData.setValue(1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        RandomAnimViewModel randomAnimViewModel;
        MutableLiveData<Integer> mutableLiveData;
        IMAlbumWidget iMAlbumWidget = (IMAlbumWidget) aLambdaS866S0100000_35.l0;
        if (iMAlbumWidget.j != null) {
            iMAlbumWidget.LJ(true);
            RandomAnimViewModel randomAnimViewModel2 = ((IMAlbumWidget) aLambdaS866S0100000_35.l0).i;
            if ((randomAnimViewModel2 == null || !((ArrayList) randomAnimViewModel2.h).isEmpty() || randomAnimViewModel2.d) && (randomAnimViewModel = ((IMAlbumWidget) aLambdaS866S0100000_35.l0).i) != null && (mutableLiveData = randomAnimViewModel.g) != null) {
                mutableLiveData.setValue(1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        C1389660m9p c1389660m9p = new C1389660m9p();
        ImPublishView imPublishView = (ImPublishView) aLambdaS866S0100000_35.l0;
        imPublishView.f13783J = c1389660m9p;
        c1389660m9p.LIZ(new ALambdaS866S0100000_35(imPublishView, 339), new ALambdaS866S0100000_35((ImPublishView) aLambdaS866S0100000_35.l0, 340));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        RandomAnimViewModel bitmapDataViewModel = ((ImPublishView) aLambdaS866S0100000_35.l0).getBitmapDataViewModel();
        if (bitmapDataViewModel == null || !((ArrayList) bitmapDataViewModel.h).isEmpty() || bitmapDataViewModel.d) {
            ((ImPublishView) aLambdaS866S0100000_35.l0).LJJII();
        }
        ((ImPublishView) aLambdaS866S0100000_35.l0).LJIILL(true, true);
        ((ImPublishView) aLambdaS866S0100000_35.l0).LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        RandomAnimViewModel bitmapDataViewModel = ((ImPublishView) aLambdaS866S0100000_35.l0).getBitmapDataViewModel();
        if (bitmapDataViewModel != null) {
            bitmapDataViewModel.c = null;
        }
        RandomAnimViewModel bitmapDataViewModel2 = ((ImPublishView) aLambdaS866S0100000_35.l0).getBitmapDataViewModel();
        if (bitmapDataViewModel2 != null) {
            RandomAnimViewModel.dl1(bitmapDataViewModel2, ((ImPublishView) aLambdaS866S0100000_35.l0).getContext());
        }
        ((ImPublishView) aLambdaS866S0100000_35.l0).LJJIIJZLJL(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        MomentShootEventCenter momentShootEventCenter;
        C1771210w5E c1771210w5E = ((ImShootView) aLambdaS866S0100000_35.l0).r;
        if (c1771210w5E != null && (momentShootEventCenter = c1771210w5E.b) != null) {
            momentShootEventCenter.LIZ.onNext(3);
        }
        Keva keva = C1771910w6M.LIZ;
        keva.storeInt("camera_record_guide_show_times", keva.getInt("camera_record_guide_show_times", 0) + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((ImShootView) aLambdaS866S0100000_35.l0).setFocusable(true);
        ((ImShootView) aLambdaS866S0100000_35.l0).setFocusableInTouchMode(true);
        ((ImShootView) aLambdaS866S0100000_35.l0).requestFocus();
        ((ImShootView) aLambdaS866S0100000_35.l0).setImportantForAccessibility(1);
        ((ImShootView) aLambdaS866S0100000_35.l0).performAccessibilityAction(64, null);
        ((ImShootView) aLambdaS866S0100000_35.l0).sendAccessibilityEvent(32768);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        MomentPageStage momentPageStage;
        NowCameraShootView nowCameraShootView = ((NowCameraFragment) aLambdaS866S0100000_35.l0).s;
        if (nowCameraShootView != null) {
            NowCameraStageViewModel nowCameraStageViewModel = nowCameraShootView.e;
            if (nowCameraStageViewModel != null) {
                momentPageStage = nowCameraStageViewModel.d;
            } else {
                momentPageStage = null;
            }
            if (momentPageStage == MomentPageStage.SHOOT && SystemPermissionUtils.LIZLLL()) {
                nowCameraShootView.LJFF(true);
                nowCameraShootView.LIZIZ("permission grant");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ITTLivePlayer iTTLivePlayerCreateLivePlayer = ((BdpLivePlayerService) BdpManager.getInst().getService(BdpLivePlayerService.class)).createLivePlayer(((BaseLivePlayerController) aLambdaS866S0100000_35.l0).getMMiniAppContext().getApplicationContext());
        if (iTTLivePlayerCreateLivePlayer != null) {
            return iTTLivePlayerCreateLivePlayer;
        }
        throw new RuntimeException("feature is not supported in app");
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        SparseArray sparseArray = new SparseArray();
        Iterator<BdpPermission> it = ((AuthorizationService) ((BdpAppContext) aLambdaS866S0100000_35.l0).getService(AuthorizationService.class)).getAuthorizeManager().getAllPermissionList().iterator();
        while (it.hasNext()) {
            sparseArray.put(it.next().getPermissionId(), new Object());
        }
        return sparseArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        String nextUrl;
        DarkWaterMarkLayout darkWaterMarkLayout = (DarkWaterMarkLayout) aLambdaS866S0100000_35.l0;
        if (darkWaterMarkLayout.playState && (nextUrl = darkWaterMarkLayout.getNextUrl()) != null) {
            DarkWaterMarkLayout darkWaterMarkLayout2 = (DarkWaterMarkLayout) aLambdaS866S0100000_35.l0;
            darkWaterMarkLayout2.performLoadImage(nextUrl);
            darkWaterMarkLayout2.getHandler().sendEmptyMessageDelayed(1001, 5000L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((PublishRatioComponent) aLambdaS866S0100000_35.l0).LIZLLL(C1773020w89.LJFF(), C1773020w89.LIZLLL(), C1773020w89.LJ().height(), C1773020w89.LIZJ().height(), C1773020w89.LJ().left, C1773020w89.LIZJ().left, C1773020w89.LJ().width(), C1773020w89.LIZJ().width());
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        DuxImageView duxImageView = ((PublishRatioComponent) aLambdaS866S0100000_35.l0).LIZJ;
        if (duxImageView != null) {
            duxImageView.setFocusable(true);
        }
        DuxImageView duxImageView2 = ((PublishRatioComponent) aLambdaS866S0100000_35.l0).LIZJ;
        if (duxImageView2 != null) {
            duxImageView2.setFocusableInTouchMode(true);
        }
        DuxImageView duxImageView3 = ((PublishRatioComponent) aLambdaS866S0100000_35.l0).LIZJ;
        if (duxImageView3 != null) {
            duxImageView3.setImportantForAccessibility(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        return ((PublishRatioComponent) aLambdaS866S0100000_35.l0).LIZLLL(C1773020w89.LIZLLL(), C1773020w89.LJFF(), C1773020w89.LIZJ().height(), C1773020w89.LJ().height(), C1773020w89.LIZJ().left, C1773020w89.LJ().left, C1773020w89.LIZJ().width(), C1773020w89.LJ().width());
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ImageView imageView = ((NewMomentTopRightComponent) aLambdaS866S0100000_35.l0).LJI;
        if (imageView != null) {
            imageView.setFocusable(true);
        }
        ImageView imageView2 = ((NewMomentTopRightComponent) aLambdaS866S0100000_35.l0).LJI;
        if (imageView2 != null) {
            imageView2.setFocusableInTouchMode(true);
        }
        ImageView imageView3 = ((NewMomentTopRightComponent) aLambdaS866S0100000_35.l0).LJI;
        if (imageView3 != null) {
            imageView3.setImportantForAccessibility(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        if (((NewMomentSettingsDialog) aLambdaS866S0100000_35.l0).getDialog() != null) {
            Dialog dialog = ((NewMomentSettingsDialog) aLambdaS866S0100000_35.l0).getDialog();
            Intrinsics.checkNotNull(dialog);
            if (dialog.isShowing()) {
                ((NewMomentSettingsDialog) aLambdaS866S0100000_35.l0).dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Collection<AbstractC1796310wji> collectionValues = ((NativeViewManager) aLambdaS866S0100000_35.l0).viewMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "viewMap.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((AbstractC1796310wji) it.next()).LIZJ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        JscLoader jscLoader;
        JsRuntime orNull = ((JsRuntimeService) ((KryptonLoaderServiceImpl) aLambdaS866S0100000_35.l0).LIZ.getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        if (orNull != null) {
            jscLoader = orNull.getJscLoader();
        } else {
            jscLoader = null;
        }
        Intrinsics.checkNotNull(jscLoader);
        return jscLoader;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        SubscribeMessageService.Companion.getClass();
        return Uri.parse(SubscribeMessageService.schemaPrefix$delegate.getValue()).buildUpon().appendQueryParameter(Constants.APP_ID, ((BdpAppContext) aLambdaS866S0100000_35.l0).getAppInfo().getAppId()).appendQueryParameter("app_name", Uri.encode(((BdpAppContext) aLambdaS866S0100000_35.l0).getAppInfo().getAppName())).appendQueryParameter("icon_url", ((BdpAppContext) aLambdaS866S0100000_35.l0).getAppInfo().getIcon()).appendQueryParameter("privacy_configured", String.valueOf(((SuffixMetaServiceInterface) ((BdpAppContext) aLambdaS866S0100000_35.l0).getService(SuffixMetaServiceInterface.class)).get().privacyConfigured)).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{((NotesMomentAudioComponent) aLambdaS866S0100000_35.l0).k.getSecond().intValue(), ((NotesMomentAudioComponent) aLambdaS866S0100000_35.l0).k.getFirst().intValue()});
        gradientDrawable.setShape(0);
        float f = ((NotesMomentAudioComponent) aLambdaS866S0100000_35.l0).u;
        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        BizApiRecorderImpl bizApiRecorderImpl = (BizApiRecorderImpl) aLambdaS866S0100000_35.l0;
        RecorderConfig recorderConfig = bizApiRecorderImpl.a;
        Context context = recorderConfig.LIZJ;
        InterfaceC1764460vuL interfaceC1764460vuL = recorderConfig.LIZIZ;
        IVERecorderBusiness iVERecorderBusinessLJI = bizApiRecorderImpl.LJI();
        BizApiRecorderSettingsHolder bizApiRecorderSettingsHolder = (BizApiRecorderSettingsHolder) ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).j.getValue();
        RecorderConfig recorderConfig2 = ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).a;
        C1764630vuc c1764630vuc = new C1764630vuc(context, bizApiRecorderSettingsHolder, interfaceC1764460vuL, recorderConfig2.LIZLLL, recorderConfig2.LJ, iVERecorderBusinessLJI);
        BizApiCameraController bizApiCameraController = new BizApiCameraController(c1764630vuc.LIZ, c1764630vuc.LIZLLL, c1764630vuc.LIZIZ, c1764630vuc.LJ, c1764630vuc.LJFF, c1764630vuc.LIZJ);
        c1764630vuc.LIZIZ.LIZJ();
        bizApiCameraController.B = c1764630vuc.LIZIZ.LJIILJJIL();
        bizApiCameraController.K = c1764630vuc.LIZIZ.LJIIJ();
        if (c1764630vuc.LIZIZ.LIZIZ()) {
            SparseIntArray sparseIntArray = new SparseIntArray(3);
            sparseIntArray.put(0, 2);
            sparseIntArray.put(2, 3);
            sparseIntArray.put(3, 0);
            bizApiCameraController.Q = sparseIntArray;
        }
        return bizApiCameraController;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        IVERecorderBusiness iVERecorderBusiness;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager preInitRecorder=");
        sb.append(((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).a.LIZIZ.LJIILLIIL());
        sb.append(" --Biz");
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).a.LIZIZ.LJIILLIIL()) {
            synchronized (VERecordPreInitManager.LIZ) {
                VERecordPreInitManager.LJ = VERecordPreInitManager.Step.STEP_POP;
                C1764490vuO c1764490vuO = VERecordPreInitManager.LIZIZ;
                if (c1764490vuO == null || (iVERecorderBusiness = c1764490vuO.LJ) == null) {
                    iVERecorderBusiness = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VERecordPreInitManager  popRecBizApi= ");
                sb2.append(iVERecorderBusiness);
                c705580RfF.LIZ(StringBuilderCache.release(sb2));
            }
            if (iVERecorderBusiness == null) {
                return ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJ();
            }
            return iVERecorderBusiness;
        }
        return ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        IVERecorderBusiness iVERecorderBusinessLJI = ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJI();
        BizApiRecorderSettingsHolder bizApiRecorderSettingsHolder = (BizApiRecorderSettingsHolder) ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).j.getValue();
        BizApiCameraController bizApiCameraControllerLJFF = ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).LJFF();
        IAudioController audioController = ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).getAudioController();
        BizApiRecorderImpl bizApiRecorderImpl = (BizApiRecorderImpl) aLambdaS866S0100000_35.l0;
        return new BizApiMediaController(iVERecorderBusinessLJI, bizApiRecorderSettingsHolder, bizApiCameraControllerLJFF, audioController, bizApiRecorderImpl.a.LJ, bizApiRecorderImpl.getRecorderCallbackRegistry(), ((BizApiRecorderImpl) aLambdaS866S0100000_35.l0).a.LIZIZ.LJIJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        RecorderImpl recorderImpl = (RecorderImpl) aLambdaS866S0100000_35.l0;
        RecorderConfig recorderConfig = recorderImpl.a;
        Context context = recorderConfig.LIZJ;
        InterfaceC1764460vuL interfaceC1764460vuL = recorderConfig.LIZIZ;
        LifecycleOwner lifecycleOwner = recorderConfig.LIZ;
        VERecorder vERecorderLJFF = recorderImpl.LJFF();
        RecorderImpl recorderImpl2 = (RecorderImpl) aLambdaS866S0100000_35.l0;
        RecorderConfig recorderConfig2 = recorderImpl2.a;
        BasicWideCameraOperation basicWideCameraOperation = recorderConfig2.LIZLLL;
        Function0<Boolean> function0 = recorderImpl2.e;
        C1764620vub c1764620vub = new C1764620vub(context, interfaceC1764460vuL, lifecycleOwner, vERecorderLJFF, basicWideCameraOperation, recorderConfig2.LJ, recorderImpl2.d, function0);
        Context context2 = c1764620vub.LIZ;
        LifecycleOwner lifecycleOwner2 = c1764620vub.LIZJ;
        VERecorder vERecorder = c1764620vub.LIZLLL;
        InterfaceC1764460vuL interfaceC1764460vuL2 = c1764620vub.LIZIZ;
        VECameraController vECameraController = new VECameraController(context2, lifecycleOwner2, vERecorder, interfaceC1764460vuL2, c1764620vub.LJ, interfaceC1764460vuL2.LJI(), c1764620vub.LJII, c1764620vub.LJFF, c1764620vub.LIZIZ.LJJIFFI());
        vECameraController.I = c1764620vub.LJI;
        vECameraController.G = c1764620vub.LIZIZ.LIZJ();
        vECameraController.H = c1764620vub.LIZIZ.LJIILJJIL();
        vECameraController.R = c1764620vub.LIZIZ.LJIIJ();
        vECameraController.S = c1764620vub.LIZIZ.LJJIIZ();
        if (c1764620vub.LIZIZ.LIZIZ()) {
            SparseIntArray sparseIntArray = new SparseIntArray(3);
            sparseIntArray.put(0, 2);
            sparseIntArray.put(2, 3);
            sparseIntArray.put(3, 0);
            vECameraController.f8355Y = sparseIntArray;
        }
        return vECameraController;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorder;
        synchronized (C0RZE.class) {
            vERecorder = C0RZE.LIZ;
            if (vERecorder != null) {
                C0RZE.LIZ = null;
                C705580RfF c705580RfF = C705580RfF.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VERecorderGlobalManager popRecorder, recorder=");
                sb.append(vERecorder);
                c705580RfF.logE(StringBuilderCache.release(sb));
            } else {
                vERecorder = null;
            }
        }
        if (vERecorder != null) {
            ((RecorderImpl) aLambdaS866S0100000_35.l0).d = true;
        } else {
            RecorderImpl recorderImpl = (RecorderImpl) aLambdaS866S0100000_35.l0;
            InterfaceC1761530vpc interfaceC1761530vpc = recorderImpl.a.LJ;
            String[] strArr = {"ve_recorder_create"};
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZ((String[]) Arrays.copyOf(strArr, 1));
            }
            vERecorder = new VERecorder(new C1764500vuP(recorderImpl.a.LIZIZ.LJIIIZ()), recorderImpl.a.LIZJ);
            C705580RfF c705580RfF2 = C705580RfF.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VERecordPreInitManager <Inner> VERecorder:Create!!!, VERecorder=");
            sb2.append(vERecorder);
            c705580RfF2.LIZ(StringBuilderCache.release(sb2));
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZIZ((String[]) Arrays.copyOf(strArr, 1));
                return vERecorder;
            }
        }
        return vERecorder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        VERecorder vERecorder;
        Function1<? super VERecorder, ? extends LifecycleObserver> function1;
        LifecycleObserver lifecycleObserverInvoke;
        Function0<? extends VERecorder> function0 = ((C1764720vul) aLambdaS866S0100000_35.l0).LIZJ.LJ;
        if (function0 == null || (vERecorder = function0.invoke()) == null) {
            vERecorder = new VERecorder(new C1764750vuo(((C1764720vul) aLambdaS866S0100000_35.l0).LIZIZ.LJIIIZ()), ((C1764720vul) aLambdaS866S0100000_35.l0).LIZJ.LIZ.getApplicationContext());
        }
        C1764720vul c1764720vul = (C1764720vul) aLambdaS866S0100000_35.l0;
        if (c1764720vul.LIZ != null && (function1 = c1764720vul.LIZJ.LIZJ) != null && (lifecycleObserverInvoke = function1.invoke(vERecorder)) != null) {
            c1764720vul.LIZ.getLifecycle().addObserver(lifecycleObserverInvoke);
        }
        return vERecorder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws NoSuchMethodException, SecurityException {
        Context context = ((NaviRenderView) aLambdaS866S0100000_35.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!C1763610vsy.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
            sb.append("/ve_workspace");
            VESDK.init(context.getApplicationContext(), StringBuilderCache.release(sb));
            C1763610vsy.LIZ = true;
        }
        File file = new File(((NaviRenderView) aLambdaS866S0100000_35.l0).getRecorderWorkspace());
        if (!file.exists() || !file.isDirectory()) {
            file.mkdir();
        }
        return new VERecorder(file.getAbsolutePath(), ((NaviRenderView) aLambdaS866S0100000_35.l0).getContext().getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        AnimatorSet animatorSet = new AnimatorSet();
        final FloatBallCloseLayout floatBallCloseLayout = (FloatBallCloseLayout) aLambdaS866S0100000_35.l0;
        animatorSet.playTogether(ObjectAnimator.ofFloat(floatBallCloseLayout, "translationX", 0.0f, floatBallCloseLayout._$_findCachedViewById(R.id.dw3).getWidth() * (-1.0f)).setDuration(250L), ObjectAnimator.ofFloat(floatBallCloseLayout, "translationY", 0.0f, floatBallCloseLayout._$_findCachedViewById(R.id.dw3).getHeight() * 1.0f).setDuration(250L));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FloatBallCloseLayout$hideAnimatorSet$2$1$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                floatBallCloseLayout.setVisibility(8);
            }
        });
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        AnimatorSet animatorSet = new AnimatorSet();
        final FloatBallCloseLayout floatBallCloseLayout = (FloatBallCloseLayout) aLambdaS866S0100000_35.l0;
        animatorSet.playTogether(ObjectAnimator.ofFloat(floatBallCloseLayout, "translationX", floatBallCloseLayout._$_findCachedViewById(R.id.dw3).getWidth() * (-1.0f), 0.0f).setDuration(250L), ObjectAnimator.ofFloat(floatBallCloseLayout, "translationY", floatBallCloseLayout._$_findCachedViewById(R.id.dw3).getHeight() * 1.0f, 0.0f).setDuration(250L));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FloatBallCloseLayout$showAnimatorSet$2$1$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                floatBallCloseLayout.setVisibility(0);
            }
        });
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((FloatBallCloseLayout) aLambdaS866S0100000_35.l0).getContext();
        float fLIZIZ = C496360JRv.LIZIZ(164.0f);
        ((FloatBallCloseLayout) aLambdaS866S0100000_35.l0).getContext();
        float fLIZIZ2 = fLIZIZ / C496360JRv.LIZIZ(150.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(((FloatBallCloseLayout) aLambdaS866S0100000_35.l0)._$_findCachedViewById(R.id.dw3), "scaleX", 1.0f, fLIZIZ2).setDuration(100L), ObjectAnimator.ofFloat(((FloatBallCloseLayout) aLambdaS866S0100000_35.l0)._$_findCachedViewById(R.id.dw3), "scaleY", 1.0f, fLIZIZ2).setDuration(100L));
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ((FloatBallCloseLayout) aLambdaS866S0100000_35.l0).getContext();
        float fLIZIZ = C496360JRv.LIZIZ(150.0f);
        ((FloatBallCloseLayout) aLambdaS866S0100000_35.l0).getContext();
        float fLIZIZ2 = fLIZIZ / C496360JRv.LIZIZ(164.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(((FloatBallCloseLayout) aLambdaS866S0100000_35.l0)._$_findCachedViewById(R.id.dw3), "scaleX", 1.0f, fLIZIZ2).setDuration(100L), ObjectAnimator.ofFloat(((FloatBallCloseLayout) aLambdaS866S0100000_35.l0)._$_findCachedViewById(R.id.dw3), "scaleY", 1.0f, fLIZIZ2).setDuration(100L));
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        try {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "getSystem()");
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                return Integer.valueOf(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.dev.DeviceServiceImpl$maxScreenBrightness$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(((DeviceServiceImpl) aLambdaS866S0100000_35.l0).getTAG(), "Can't get max brightness.");
        }
        return Integer.valueOf(((DeviceServiceImpl) aLambdaS866S0100000_35.l0).getDEFAULT_MAX_SCREEN_BRIGHTNESS());
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Integer numValueOf;
        MutableLiveData<Boolean> mutableLiveData;
        NowPublishViewModel nowPublishViewModel = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).f5243t;
        if (nowPublishViewModel != null && (mutableLiveData = nowPublishViewModel.n) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        InterfaceC1772730w7g interfaceC1772730w7g = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).l;
        if (interfaceC1772730w7g != null) {
            interfaceC1772730w7g.LIZIZ();
        }
        ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getBottomActionView().setVisibility(4);
        NowCameraPublishView nowCameraPublishView = (NowCameraPublishView) aLambdaS866S0100000_35.l0;
        View btnSetPublishPermission = nowCameraPublishView.getBtnSetPublishPermission();
        if (btnSetPublishPermission != null) {
            numValueOf = Integer.valueOf(btnSetPublishPermission.getVisibility());
        } else {
            numValueOf = null;
        }
        nowCameraPublishView.L = numValueOf;
        C1771650w5w topNavigationBarViewModel = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getTopNavigationBarViewModel();
        if (topNavigationBarViewModel != null) {
            topNavigationBarViewModel.setTopBarNavigationBarViewVisible(false);
        }
        View btnSetPublishPermission2 = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getBtnSetPublishPermission();
        Intrinsics.checkNotNullExpressionValue(btnSetPublishPermission2, "access$getBtnSetPublishPermission(...)");
        C1772870w7u.LIZLLL(btnSetPublishPermission2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS866S0100000_35 r7) {
        /*
            java.lang.Object r7 = r7.l0
            com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView r7 = (com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView) r7
            com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel r0 = r7.f5243t
            r6 = 0
            if (r0 == 0) goto L5a
            X.0w6e r5 = r0.f
        Lb:
            android.content.Context r4 = r7.getContext()
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L23
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 == 0) goto L23
            com.ss.android.ugc.aweme.closefriends.service.MomentService r0 = com.ss.android.ugc.aweme.closefriends.service.MomentService.INSTANCE
            boolean r0 = r0.LJFF()
            r3 = 0
            if (r0 == 0) goto L26
            com.bytedance.alligator.tools.now.camera.utils.CloseUtils.LIZ(r4, r3)
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            r2 = 1
            if (r5 == 0) goto L46
            com.bytedance.alligator.tools.now.camera.shoot.NowSourceType r1 = r5.LIZJ
            if (r1 == 0) goto L39
            java.util.List<com.bytedance.alligator.tools.now.camera.shoot.NowSourceType> r0 = X.C1772100w6f.LIZ
            boolean r0 = r1.isNormalMoment()
            if (r0 != r2) goto L39
            com.bytedance.alligator.tools.now.camera.utils.CloseUtils.LIZ(r4, r2)
            goto L23
        L39:
            com.bytedance.alligator.tools.now.camera.shoot.NowSourceType r1 = r5.LIZJ
            if (r1 == 0) goto L46
            java.util.List<com.bytedance.alligator.tools.now.camera.shoot.NowSourceType> r0 = X.C1772100w6f.LIZ
            boolean r0 = r1.getSupportSetting()
            if (r0 != r2) goto L46
            goto L50
        L46:
            com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel r0 = r7.s
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage r6 = r0.d
        L4c:
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage r0 = com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage.NOTES_PUBLISH
            if (r6 != r0) goto L23
        L50:
            java.lang.String r0 = "zhengyi.sakai NowCameraPublishView CloseUtils.showNewMomentSettings path 2"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            com.bytedance.alligator.tools.now.camera.utils.CloseUtils.LIZ(r4, r3)
            goto L23
        L5a:
            r5 = r6
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS866S0100000_35.invoke$24(kotlin.jvm.internal.ALambdaS866S0100000_35):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0wVT] */
    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        SystemClock.currentThreadTimeMillis();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "ec_dynamic_downgrade_strategy";
        }
        String str = (String) callScope.getCallResult().value;
        C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
        ECDowngradeStrategy eCDowngradeStrategy = null;
        if (c1787420wVNLIZJ != null && (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) != null) {
            Boolean bool = Boolean.FALSE;
            final ToolsECDowngradeStrategyDouyin toolsECDowngradeStrategyDouyin = (ToolsECDowngradeStrategyDouyin) aLambdaS866S0100000_35.l0;
            interfaceC1778310wGgLIZ.LJIJJ(new C1787450wVQ<>(str, bool, new InterfaceC1787460wVR() { // from class: X.0wVT
                @Override // X.InterfaceC1787460wVR
                public final void update(Object obj) {
                    toolsECDowngradeStrategyDouyin.LIZ = (Boolean) obj;
                }
            }));
            eCDowngradeStrategy = (ECDowngradeStrategy) interfaceC1778310wGgLIZ.LIZLLL(ECDowngradeStrategy.class);
        }
        SystemClock.currentThreadTimeMillis();
        return eCDowngradeStrategy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Context context = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NowCameraPublishView nowCameraPublishView = (NowCameraPublishView) aLambdaS866S0100000_35.l0;
        NowPublishViewModel nowPublishViewModel = nowCameraPublishView.f5243t;
        DuxImageView btnPublishRatio = nowCameraPublishView.getBtnPublishRatio();
        RoundedFrameLayout previewContainer = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getPreviewContainer();
        Intrinsics.checkNotNullExpressionValue(previewContainer, "access$getPreviewContainer(...)");
        PinchImageView ivPhotoEditPreview = ((NowCameraPublishView) aLambdaS866S0100000_35.l0).getIvPhotoEditPreview();
        Intrinsics.checkNotNullExpressionValue(ivPhotoEditPreview, "access$getIvPhotoEditPreview(...)");
        return new PublishRatioComponent(context, nowPublishViewModel, btnPublishRatio, previewContainer, ivPhotoEditPreview, new ALambdaS919S0100000_35((NowCameraPublishView) aLambdaS866S0100000_35.l0, 27));
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        Integer numValueOf;
        MutableLiveData<Boolean> mutableLiveData;
        MomentPublishViewModel viewModel = ((ImPublishView) aLambdaS866S0100000_35.l0).getViewModel();
        if (viewModel != null && (mutableLiveData = viewModel.i) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        ((ImPublishView) aLambdaS866S0100000_35.l0).getClass();
        ((ImPublishView) aLambdaS866S0100000_35.l0).getBottomActionView().setVisibility(4);
        ImPublishView imPublishView = (ImPublishView) aLambdaS866S0100000_35.l0;
        ViewGroup publishTitleContainer = imPublishView.getPublishTitleContainer();
        Integer numValueOf2 = null;
        if (publishTitleContainer != null) {
            numValueOf = Integer.valueOf(publishTitleContainer.getVisibility());
        } else {
            numValueOf = null;
        }
        imPublishView.L = numValueOf;
        ImPublishView imPublishView2 = (ImPublishView) aLambdaS866S0100000_35.l0;
        View ivPermissionContainer = imPublishView2.getIvPermissionContainer();
        if (ivPermissionContainer != null) {
            numValueOf2 = Integer.valueOf(ivPermissionContainer.getVisibility());
        }
        imPublishView2.M = numValueOf2;
        ViewGroup publishTitleContainer2 = ((ImPublishView) aLambdaS866S0100000_35.l0).getPublishTitleContainer();
        if (publishTitleContainer2 != null) {
            C1373670lk2.LIZJ(publishTitleContainer2);
        }
        View ivPermissionContainer2 = ((ImPublishView) aLambdaS866S0100000_35.l0).getIvPermissionContainer();
        Intrinsics.checkNotNullExpressionValue(ivPermissionContainer2, "access$getIvPermissionContainer(...)");
        C1373670lk2.LIZJ(ivPermissionContainer2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ToolsLogUtil.d(ToolsLogBusiness.RecordInspire.INSTANCE, "InspireVideoCoverController", "lastCandidates 内容 ：：：：：：：：：：：：：：");
        int i = 0;
        for (C1797010wkq c1797010wkq : ((InspireVideoCoverController) aLambdaS866S0100000_35.l0).LJIIIIZZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1797010wkq c1797010wkq2 = c1797010wkq;
            ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last[");
            sb.append(i);
            sb.append("] pos = ");
            sb.append(c1797010wkq2.LIZLLL);
            sb.append(" videoItem = ");
            sb.append(c1797010wkq2);
            ToolsLogUtil.d(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
            i = i2;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        int i = 0;
        for (C1797010wkq c1797010wkq : ((InspireVideoCoverController) aLambdaS866S0100000_35.l0).LJII) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1797010wkq c1797010wkq2 = c1797010wkq;
            ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("candidate[");
            sb.append(i);
            sb.append("], pos = ");
            sb.append(c1797010wkq2.LIZLLL);
            sb.append(", videoItem = ");
            sb.append(c1797010wkq2);
            sb.append('\n');
            ToolsLogUtil.i(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
            i = i2;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        String strRelease;
        PickerActivity pickerActivity = (PickerActivity) aLambdaS866S0100000_35.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((PickerActivity) aLambdaS866S0100000_35.l0).getString(R.string.__res_0x7f115e7a));
        long j = ((PickerActivity) aLambdaS866S0100000_35.l0).h;
        if (j <= 0) {
            strRelease = "0";
        } else {
            double d = j;
            int iLog10 = (int) (Math.log10(d) / Math.log10(1024.0d));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(new DecimalFormat("#,##0.#").format(d / Math.pow(1024.0d, iLog10)));
            sb2.append(" ");
            sb2.append(new String[]{"B", "kB", "MB", "GB", "TB"}[iLog10]);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(pickerActivity, StringBuilderCache.release(sb), 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        try {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "getSystem()");
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                return Integer.valueOf(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.dev.DeviceServiceImpl$maxScreenBrightness$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(((com.tt.miniapp.business.device.DeviceServiceImpl) aLambdaS866S0100000_35.l0).getTAG(), "Can't get max brightness.");
        }
        return Integer.valueOf(((com.tt.miniapp.business.device.DeviceServiceImpl) aLambdaS866S0100000_35.l0).getDEFAULT_MAX_SCREEN_BRIGHTNESS());
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        InterfaceC1765970vwm interfaceC1765970vwm;
        IVEExternalLibraryLoader vELibraryLoaderService;
        if (ABManager.getInstance().getBooleanValue(true, "load_so_from_sdcard", 31744, false)) {
            LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
            Object objExternalLibraryLoader = null;
            if (localTestApi != null && (vELibraryLoaderService = localTestApi.getVELibraryLoaderService()) != null) {
                objExternalLibraryLoader = vELibraryLoaderService.externalLibraryLoader(((TELibraryLoaderManager) aLambdaS866S0100000_35.l0).LIZ);
            }
            if (!(objExternalLibraryLoader instanceof InterfaceC1765970vwm) || (interfaceC1765970vwm = (InterfaceC1765970vwm) objExternalLibraryLoader) == null) {
                return new C1765960vwl();
            }
            return interfaceC1765970vwm;
        }
        ((TELibraryLoaderManager) aLambdaS866S0100000_35.l0).getClass();
        if (((TELibraryLoaderManager) aLambdaS866S0100000_35.l0).LIZIZ) {
            return new InterfaceC1765970vwm() { // from class: X.0bLR
                public static void LIZIZ(String str) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append("load library ");
                        sb.append(str);
                        sb.append(" by safeLoadLibrary \n");
                        StringBuilderCache.release(sb);
                    } catch (Throwable th) {
                        C1G59.LJIIIIZZ(C530450KkS.LIZIZ, "safeLoadLibrary error", th);
                        if (!VESafelyLibsLoader.loadLibrary(str, AppContextManager.INSTANCE.getApplicationContext())) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("load library ");
                                sb2.append(str);
                                sb2.append(" success by System \n");
                                StringBuilderCache.release(sb2);
                                return;
                            } catch (Throwable th2) {
                                C1G59.LJIIIIZZ(C530450KkS.LIZIZ, "VESafelyLibsLoader error", th2);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("load library ");
                                sb3.append(str);
                                sb3.append(" failed by loadSoByPath\n");
                                StringBuilderCache.release(sb3);
                                return;
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("load library ");
                        sb4.append(str);
                        sb4.append(" success by VESafelyLibsLoader \n");
                        StringBuilderCache.release(sb4);
                    }
                }

                @Override // X.InterfaceC1765970vwm
                public final boolean LIZ(List<String> list) {
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C1G59.LJIILIIL(C530450KkS.LIZIZ, (String) it.next());
                        }
                    }
                    if (list != null) {
                        for (String str : list) {
                            if (Intrinsics.areEqual(str, "ttheif_enc")) {
                                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                                C1G59.LJIILIIL(c530450KkS, "PluginLibraryLoader load callback has ttheif_enc");
                                int iIntValue = ((Number) ToolsVEPluginLoadHeifSoFix.LIZ.getValue()).intValue();
                                if (iIntValue != 1) {
                                    if (iIntValue != 2) {
                                        C1G59.LJIILIIL(c530450KkS, "PluginLibraryLoader load ttheif_enc");
                                        LIZIZ(str);
                                    }
                                } else {
                                    C1G59.LJIILIIL(c530450KkS, "PluginLibraryLoader load bytevc1enc");
                                    LIZIZ("bytevc1enc");
                                    LIZIZ(str);
                                }
                            } else {
                                LIZIZ(str);
                            }
                        }
                    }
                    C1G59.LJIILIIL(C530450KkS.LIZIZ, "");
                    return true;
                }
            };
        }
        return new InterfaceC1765970vwm() { // from class: X.0cMt
            @Override // X.InterfaceC1765970vwm
            public final boolean LIZ(List<String> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                try {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Librarian.LIZLLL((String) it.next());
                    }
                    return true;
                } catch (Throwable th) {
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(th, "VESDK load so");
                    return true;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        ImageView imageView = ((NowCameraFlashComponent) aLambdaS866S0100000_35.l0).LJ;
        if (imageView != null) {
            imageView.setFocusable(true);
        }
        ImageView imageView2 = ((NowCameraFlashComponent) aLambdaS866S0100000_35.l0).LJ;
        if (imageView2 != null) {
            imageView2.setFocusableInTouchMode(true);
        }
        ImageView imageView3 = ((NowCameraFlashComponent) aLambdaS866S0100000_35.l0).LJ;
        if (imageView3 != null) {
            imageView3.requestFocus();
        }
        ImageView imageView4 = ((NowCameraFlashComponent) aLambdaS866S0100000_35.l0).LJ;
        if (imageView4 != null) {
            imageView4.setImportantForAccessibility(1);
        }
        ImageView imageView5 = ((NowCameraFlashComponent) aLambdaS866S0100000_35.l0).LJ;
        if (imageView5 != null) {
            imageView5.performAccessibilityAction(64, null);
        }
        ImageView imageView6 = ((NowCameraFlashComponent) aLambdaS866S0100000_35.l0).LJ;
        if (imageView6 != null) {
            imageView6.sendAccessibilityEvent(32768);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws JSONException {
        final BDPGameLivePlayer bDPGameLivePlayer = (BDPGameLivePlayer) aLambdaS866S0100000_35.l0;
        C1810760x71 c1810760x71 = bDPGameLivePlayer.LIZ;
        ILiveListener.Stub stub = new ILiveListener.Stub() { // from class: X.0x6x
            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onCompletion() {
                bDPGameLivePlayer.LIZIZ(IGameTTLivePlayer.PlayerState.COMPLETED);
                IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                if (iGameTTLivePlayerListener != null) {
                    iGameTTLivePlayerListener.onCompletion();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onPrepared() {
                bDPGameLivePlayer.LIZIZ(IGameTTLivePlayer.PlayerState.PREPARED);
                IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                if (iGameTTLivePlayerListener != null) {
                    iGameTTLivePlayerListener.onLivePlayerPrepared();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onStallEnd() {
                bDPGameLivePlayer.LIZIZ(IGameTTLivePlayer.PlayerState.PLAYING);
                IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                if (iGameTTLivePlayerListener != null) {
                    iGameTTLivePlayerListener.onStallEnd();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onStallStart() {
                bDPGameLivePlayer.LIZIZ(IGameTTLivePlayer.PlayerState.STALLING);
                IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                if (iGameTTLivePlayerListener != null) {
                    iGameTTLivePlayerListener.onStallStart();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onResolutionDegrade(String str) {
                IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                if (iGameTTLivePlayerListener != null) {
                    iGameTTLivePlayerListener.onResolutionDegrade(str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onSeiUpdate(String str) {
                IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                if (iGameTTLivePlayerListener != null) {
                    iGameTTLivePlayerListener.onSeiUpdate(str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onFirstFrame(boolean z) {
                bDPGameLivePlayer.LIZIZ(IGameTTLivePlayer.PlayerState.PLAYING);
                IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                if (iGameTTLivePlayerListener != null) {
                    iGameTTLivePlayerListener.onFirstFrame(z);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onError(LiveError liveError) {
                if (liveError != null) {
                    BDPGameLivePlayer bDPGameLivePlayer2 = bDPGameLivePlayer;
                    switch (liveError.code) {
                        case -100015:
                        case -100009:
                        case -100007:
                            bDPGameLivePlayer2.LIZIZ(IGameTTLivePlayer.PlayerState.STREAM_DRY_UP);
                            break;
                        case -100014:
                        case -100013:
                        case -100011:
                        case -100010:
                        case -100008:
                        case -100006:
                        case -100005:
                        case -100004:
                        case -100002:
                        case -100000:
                            bDPGameLivePlayer2.LIZIZ(IGameTTLivePlayer.PlayerState.REQUEST_PLAY_URL_ERROR);
                            break;
                        case -100012:
                        case -100003:
                        case -100001:
                        default:
                            bDPGameLivePlayer2.LIZIZ(IGameTTLivePlayer.PlayerState.ERROR);
                            BdpLogger.i(bDPGameLivePlayer2.LIZIZ, liveError);
                            break;
                    }
                    IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                    if (iGameTTLivePlayerListener != null) {
                        iGameTTLivePlayerListener.onError(new IGameTTLivePlayer.LiveError(liveError.code, liveError.getMessage(), liveError.getInfoJSON()));
                    }
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onVideoSizeChanged(int i, int i2) {
                IGameTTLivePlayerListener iGameTTLivePlayerListener = bDPGameLivePlayer.LIZLLL;
                if (iGameTTLivePlayerListener != null) {
                    iGameTTLivePlayerListener.onVideoSizeChanged(i, i2);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onMonitorLog(JSONObject jSONObject, String str) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String str2 = bDPGameLivePlayer.LIZIZ;
                Object[] objArr = new Object[2];
                objArr[0] = str;
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                objArr[1] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                BdpLogger.i(str2, objArr);
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onReportALog(int i, String str) {
                BdpLogger.i(bDPGameLivePlayer.LIZIZ, Integer.valueOf(i), str);
            }
        };
        c1810760x71.getClass();
        VideoLiveManager.Builder builderNewBuilder = VideoLiveManager.newBuilder(c1810760x71.LIZ);
        builderNewBuilder.setProjectKey("appbrand-live-player");
        builderNewBuilder.setForceHttpDns(false);
        builderNewBuilder.setRetryTimeout(c1810760x71.LIZIZ);
        builderNewBuilder.setForceTTNetHttpDns(false);
        builderNewBuilder.setListener(stub);
        builderNewBuilder.setPlayerType(1);
        INetworkClient iNetworkClient = c1810760x71.LIZJ;
        Intrinsics.checkNotNull(iNetworkClient);
        builderNewBuilder.setNetworkClient(iNetworkClient);
        builderNewBuilder.setSettingsBundle(new ILiveSettingBundle() { // from class: X.0GvK
            @Override // com.ss.videoarch.liveplayer.ILiveSettingBundle
            public final <T> T getSettingsValueForKey(String str, T t2) {
                if (Intrinsics.areEqual(str, "live_sdk_cancel_sdk_dns_fail_retry") && (t2 instanceof Boolean)) {
                    return (T) Boolean.TRUE;
                }
                return t2;
            }
        });
        builderNewBuilder.setEnableResolutionAutoDegrade(c1810760x71.LIZLLL);
        VideoLiveManager videoLiveManagerBuild = builderNewBuilder.build();
        int size = c1810760x71.LJ.size();
        for (int i = 0; i < size; i++) {
            videoLiveManagerBuild.setIntOption(c1810760x71.LJ.keyAt(i), c1810760x71.LJ.valueAt(i));
        }
        int size2 = c1810760x71.LJI.size();
        for (int i2 = 0; i2 < size2; i2++) {
            int iKeyAt = c1810760x71.LJI.keyAt(i2);
            Float fValueAt = c1810760x71.LJI.valueAt(i2);
            Intrinsics.checkNotNullExpressionValue(fValueAt, "floatOption.valueAt(index)");
            videoLiveManagerBuild.setFloatOption(iKeyAt, fValueAt.floatValue());
        }
        int size3 = c1810760x71.LJFF.size();
        for (int i3 = 0; i3 < size3; i3++) {
            videoLiveManagerBuild.setStringOption(c1810760x71.LJFF.keyAt(i3), c1810760x71.LJFF.valueAt(i3));
        }
        Intrinsics.checkNotNullExpressionValue(videoLiveManagerBuild, "newBuilder(applicationCo…          }\n            }");
        return videoLiveManagerBuild;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws JSONException {
        final BDPLivePlayer bDPLivePlayer = (BDPLivePlayer) aLambdaS866S0100000_35.l0;
        C1810770x72 c1810770x72 = bDPLivePlayer.LIZ;
        ILiveListener.Stub stub = new ILiveListener.Stub() { // from class: X.0x6w
            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onCompletion() {
                bDPLivePlayer.LIZIZ(ITTLivePlayer.PlayerState.COMPLETED);
                ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                if (iTTLivePlayerListener != null) {
                    iTTLivePlayerListener.onCompletion();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onPrepared() {
                bDPLivePlayer.LIZIZ(ITTLivePlayer.PlayerState.PREPARED);
                ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                if (iTTLivePlayerListener != null) {
                    iTTLivePlayerListener.onLivePlayerPrepared();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onStallEnd() {
                bDPLivePlayer.LIZIZ(ITTLivePlayer.PlayerState.PLAYING);
                ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                if (iTTLivePlayerListener != null) {
                    iTTLivePlayerListener.onStallEnd();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onStallStart() {
                bDPLivePlayer.LIZIZ(ITTLivePlayer.PlayerState.STALLING);
                ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                if (iTTLivePlayerListener != null) {
                    iTTLivePlayerListener.onStallStart();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onResolutionDegrade(String str) {
                ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                if (iTTLivePlayerListener != null) {
                    iTTLivePlayerListener.onResolutionDegrade(str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onSeiUpdate(String str) {
                ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                if (iTTLivePlayerListener != null) {
                    iTTLivePlayerListener.onSeiUpdate(str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onFirstFrame(boolean z) {
                bDPLivePlayer.LIZIZ(ITTLivePlayer.PlayerState.PLAYING);
                ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                if (iTTLivePlayerListener != null) {
                    iTTLivePlayerListener.onFirstFrame(z);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onError(LiveError liveError) {
                if (liveError != null) {
                    BDPLivePlayer bDPLivePlayer2 = bDPLivePlayer;
                    switch (liveError.code) {
                        case -100015:
                        case -100009:
                        case -100007:
                            bDPLivePlayer2.LIZIZ(ITTLivePlayer.PlayerState.STREAM_DRY_UP);
                            break;
                        case -100014:
                        case -100013:
                        case -100011:
                        case -100010:
                        case -100008:
                        case -100006:
                        case -100005:
                        case -100004:
                        case -100002:
                        case -100000:
                            bDPLivePlayer2.LIZIZ(ITTLivePlayer.PlayerState.REQUEST_PLAY_URL_ERROR);
                            break;
                        case -100012:
                        case -100003:
                        case -100001:
                        default:
                            bDPLivePlayer2.LIZIZ(ITTLivePlayer.PlayerState.ERROR);
                            BdpLogger.i(bDPLivePlayer2.LIZIZ, liveError);
                            break;
                    }
                    ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                    if (iTTLivePlayerListener != null) {
                        iTTLivePlayerListener.onError(new ITTLivePlayer.LiveError(liveError.code, liveError.getMessage(), liveError.getInfoJSON()));
                    }
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onVideoSizeChanged(int i, int i2) {
                ITTLivePlayerListener iTTLivePlayerListener = bDPLivePlayer.LIZLLL;
                if (iTTLivePlayerListener != null) {
                    iTTLivePlayerListener.onVideoSizeChanged(i, i2);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onMonitorLog(JSONObject jSONObject, String str) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String str2 = bDPLivePlayer.LIZIZ;
                Object[] objArr = new Object[2];
                objArr[0] = str;
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                objArr[1] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                BdpLogger.i(str2, objArr);
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
            public final void onReportALog(int i, String str) {
                BdpLogger.i(bDPLivePlayer.LIZIZ, Integer.valueOf(i), str);
            }
        };
        c1810770x72.getClass();
        VideoLiveManager.Builder builderNewBuilder = VideoLiveManager.newBuilder(c1810770x72.LIZ);
        builderNewBuilder.setProjectKey("appbrand-live-player");
        builderNewBuilder.setForceHttpDns(false);
        builderNewBuilder.setRetryTimeout(c1810770x72.LIZIZ);
        builderNewBuilder.setForceTTNetHttpDns(false);
        builderNewBuilder.setListener(stub);
        builderNewBuilder.setPlayerType(1);
        INetworkClient iNetworkClient = c1810770x72.LIZJ;
        Intrinsics.checkNotNull(iNetworkClient);
        builderNewBuilder.setNetworkClient(iNetworkClient);
        builderNewBuilder.setSettingsBundle(new ILiveSettingBundle() { // from class: X.0GvL
            @Override // com.ss.videoarch.liveplayer.ILiveSettingBundle
            public final <T> T getSettingsValueForKey(String str, T t2) {
                if (Intrinsics.areEqual(str, "live_sdk_cancel_sdk_dns_fail_retry") && (t2 instanceof Boolean)) {
                    return (T) Boolean.TRUE;
                }
                return t2;
            }
        });
        builderNewBuilder.setEnableResolutionAutoDegrade(c1810770x72.LIZLLL);
        VideoLiveManager videoLiveManagerBuild = builderNewBuilder.build();
        int size = c1810770x72.LJ.size();
        for (int i = 0; i < size; i++) {
            videoLiveManagerBuild.setIntOption(c1810770x72.LJ.keyAt(i), c1810770x72.LJ.valueAt(i));
        }
        int size2 = c1810770x72.LJI.size();
        for (int i2 = 0; i2 < size2; i2++) {
            int iKeyAt = c1810770x72.LJI.keyAt(i2);
            Float fValueAt = c1810770x72.LJI.valueAt(i2);
            Intrinsics.checkNotNullExpressionValue(fValueAt, "floatOption.valueAt(index)");
            videoLiveManagerBuild.setFloatOption(iKeyAt, fValueAt.floatValue());
        }
        int size3 = c1810770x72.LJFF.size();
        for (int i3 = 0; i3 < size3; i3++) {
            videoLiveManagerBuild.setStringOption(c1810770x72.LJFF.keyAt(i3), c1810770x72.LJFF.valueAt(i3));
        }
        Intrinsics.checkNotNullExpressionValue(videoLiveManagerBuild, "newBuilder(applicationCo…          }\n            }");
        return videoLiveManagerBuild;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final PreviewViewHelper previewViewHelper = (PreviewViewHelper) aLambdaS866S0100000_35.l0;
        previewViewHelper.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        if (!previewViewHelper.LIZLLL.invoke().booleanValue()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(previewViewHelper.LJI, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 1.1f, 0.95f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(previewViewHelper.LJI, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 1.1f, 0.95f);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.bytedance.creativex.litecam.preview.view.PreviewViewHelper$getDefaultAnimation$1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    previewViewHelper.LJIIJ = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(previewViewHelper, 182));
                }
            });
            objectAnimatorOfFloat.setInterpolator(new C705400Rex());
            objectAnimatorOfFloat2.setInterpolator(new C705400Rex());
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(1500L);
            return animatorSet;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(previewViewHelper.LJI, (Property<ImageView, Float>) View.SCALE_X, 1.2f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(previewViewHelper.LJI, (Property<ImageView, Float>) View.SCALE_Y, 1.2f, 1.0f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: com.bytedance.creativex.litecam.preview.view.PreviewViewHelper$getDefaultAnimation$2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                previewViewHelper.LJIIJ = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(previewViewHelper, 183));
            }
        });
        objectAnimatorOfFloat3.setInterpolator(new C1773140w8L());
        objectAnimatorOfFloat4.setInterpolator(new C1773140w8L());
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setDuration(1000L);
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws Resources.NotFoundException {
        Resources resources = ((BdpAppContext) aLambdaS866S0100000_35.l0).getApplicationContext().getResources();
        int color = UIUtils.parseColor("#FFFFFFFF", "#FFFFFFFF");
        int color2 = UIUtils.parseColor("#3C88FF", "#3C88FF");
        int color3 = UIUtils.parseColor("#FFFFFFFF", "#FFFFFFFF");
        int color4 = UIUtils.parseColor("#0A000000", "#0A000000");
        int color5 = UIUtils.parseColor("#3C88FF", "#3C88FF");
        int color6 = UIUtils.parseColor("#3C88FF", "#3C88FF");
        int color7 = UIUtils.parseColor("#FFFFFFFF", "#FFFFFFFF");
        int color8 = UIUtils.parseColor("#00000000", "#00000000");
        Rect rect = new Rect(0, 0, 0, 0);
        StringBuilder sb = StringBuilderCache.get();
        String string = resources.getString(R.string.__res_0x7f115c5a);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…_request_your_permission)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(' ');
        sb2.append(string);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(resources.getString(R.string.__res_0x7f115c36));
        String strRelease = StringBuilderCache.release(sb);
        String string2 = resources.getString(R.string.__res_0x7f115c43);
        Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.string.minigame_auth_ok)");
        String string3 = resources.getString(R.string.__res_0x7f115c35);
        Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.string.minigame_auth_cancel)");
        String string4 = resources.getString(R.string.__res_0x7f115c32);
        Intrinsics.checkNotNullExpressionValue(string4, "resources.getString(R.st…_auth_always_keep_choice)");
        return new DefaultValueConfig(color, color2, color3, color4, color5, color6, color7, color8, rect, strRelease, string2, string3, string4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS866S0100000_35 aLambdaS866S0100000_35) {
        final Path path;
        HashMap map = (HashMap) SuperEllipse.LJFF;
        C769250Tzk c769250Tzk = (C769250Tzk) map.get(((SuperEllipse) aLambdaS866S0100000_35.l0).LIZ);
        if (c769250Tzk == null) {
            SuperEllipse superEllipse = (SuperEllipse) aLambdaS866S0100000_35.l0;
            C958840awx c958840awx = superEllipse.LIZ;
            if (c958840awx.LIZJ) {
                float f = c958840awx.LIZ;
                float f2 = c958840awx.LIZIZ;
                PointF startPoint = superEllipse.LIZIZ;
                Intrinsics.checkNotNullParameter(startPoint, "startPoint");
                path = new Path();
                path.moveTo(startPoint.x, startPoint.y);
                final PointF pointF = new PointF();
                C1780390wK2.LIZJ(f, f2, new Function3<Integer, Float, Float, Integer>() { // from class: com.ss.android.ugc.aweme.utils.superellipse.SuperEllipse$Companion$getSuperEllipseCornerPath$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Float f3, Float f4) {
                        int iIntValue = num.intValue();
                        float fFloatValue = f3.floatValue();
                        float fFloatValue2 = f4.floatValue();
                        path.lineTo(fFloatValue, fFloatValue2);
                        PointF pointF2 = pointF;
                        pointF2.y = fFloatValue2;
                        pointF2.x = fFloatValue;
                        return Integer.valueOf(iIntValue + 1);
                    }
                });
                path.lineTo(startPoint.x, pointF.y);
                path.lineTo(startPoint.x, startPoint.y);
                path.close();
            } else {
                float f3 = c958840awx.LIZ;
                float f4 = c958840awx.LIZIZ;
                PointF pointF2 = superEllipse.LIZIZ;
                PointF pointF3 = superEllipse.LIZJ;
                path = new Path();
                if (pointF2 != null) {
                    path.moveTo(pointF2.x, pointF2.y);
                } else {
                    float f5 = (float) ((180 / 180.0f) * 3.141592653589793d);
                    path.moveTo(C1780390wK2.LIZ(f5, f3), C1780390wK2.LIZIZ(f5, f3, f4));
                }
                C1780390wK2.LIZJ(f3, f4, new ALambdaS990S0100000_1(path, 3));
                if (pointF3 != null) {
                    path.lineTo(pointF3.x, pointF3.y);
                }
                path.close();
            }
            Path path2 = new Path();
            path.transform(superEllipse.LIZLLL, path2);
            Path path3 = new Path();
            path2.transform(superEllipse.LIZLLL, path3);
            Path path4 = new Path();
            path3.transform(superEllipse.LIZLLL, path4);
            c769250Tzk = new C769250Tzk(path, path2, path3, path4);
        }
        map.put(((SuperEllipse) aLambdaS866S0100000_35.l0).LIZ, c769250Tzk);
        return c769250Tzk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws JSONException {
        MomentShootInfo momentShootInfo;
        String str;
        String str2;
        Integer videoType;
        View rootContainerView;
        C1771850w6G.LJII("hide shoot view");
        InterfaceC1771180w5B interfaceC1771180w5B = ((MomentCameraFragment) aLambdaS866S0100000_35.l0).f13778m;
        if (interfaceC1771180w5B != null && (rootContainerView = interfaceC1771180w5B.getRootContainerView()) != null) {
            C1772870w7u.LIZJ(rootContainerView);
        }
        MomentCameraFragment momentCameraFragment = (MomentCameraFragment) aLambdaS866S0100000_35.l0;
        C1770930w4m c1770930w4m = momentCameraFragment.e;
        if (c1770930w4m != null) {
            c1770930w4m.a = false;
        }
        Result<MomentShootInfo> value = momentCameraFragment.wV().i.getValue();
        PublishMediaType sourceType = null;
        if (value != null) {
            Object objM1875unboximpl = value.m1875unboximpl();
            if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                objM1875unboximpl = null;
            }
            momentShootInfo = (MomentShootInfo) objM1875unboximpl;
        } else {
            momentShootInfo = null;
        }
        String str3 = C1770500w45.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (momentShootInfo != null && (videoType = momentShootInfo.getVideoType()) != null && videoType.intValue() == 0) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = UGCMonitor.TYPE_PHOTO;
        }
        if (momentShootInfo != null) {
            sourceType = momentShootInfo.getSourceType();
        }
        if (sourceType == PublishMediaType.CONTENT_TYPE_UPLOAD_SINGLE_PICTURE) {
            str2 = "upload";
        } else {
            str2 = "shoot";
        }
        C1770510w46 c1770510w46 = new C1770510w46(jCurrentTimeMillis, str, str2);
        C1770500w45.LJIIIIZZ = c1770510w46.LIZ;
        if (C1770500w45.LJII > 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", C1770500w45.LJIIIIZZ - C1770500w45.LJII);
            jSONObject.put("content_type", c1770510w46.LIZIZ);
            jSONObject.put("content_source", c1770510w46.LIZJ);
            C1771900w6L.LIZIZ("im_camera_performance_edit_page_first_frame", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws Resources.NotFoundException {
        int color = UIUtils.parseColor("#FFFFFFFF", "#FFFFFFFF");
        int color2 = UIUtils.parseColor("#FE2C55", "#FE2C55");
        int color3 = UIUtils.parseColor("#FFFFFFFF", "#FFFFFFFF");
        int color4 = UIUtils.parseColor("#ffffff", "#ffffff");
        int color5 = UIUtils.parseColor("#FE2C55", "#FE2C55");
        int color6 = UIUtils.parseColor("#FFFFFF", "#FFFFFF");
        int color7 = UIUtils.parseColor("#FFFFFFFF", "#FFFFFFFF");
        int color8 = UIUtils.parseColor("#00000000", "#00000000");
        Rect rect = new Rect(20, 12, 20, 0);
        String string = ((BdpAppContext) aLambdaS866S0100000_35.l0).getApplicationContext().getResources().getString(R.string.__res_0x7f110c41);
        Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationCo…tring.bdp_auth_apply_use)");
        String string2 = ((BdpAppContext) aLambdaS866S0100000_35.l0).getApplicationContext().getResources().getString(R.string.__res_0x7f110c3c);
        Intrinsics.checkNotNullExpressionValue(string2, "appContext.applicationCo…(R.string.bdp_auth_agree)");
        String string3 = ((BdpAppContext) aLambdaS866S0100000_35.l0).getApplicationContext().getResources().getString(R.string.__res_0x7f110c47);
        Intrinsics.checkNotNullExpressionValue(string3, "appContext.applicationCo…g(R.string.bdp_auth_deny)");
        String string4 = ((BdpAppContext) aLambdaS866S0100000_35.l0).getApplicationContext().getResources().getString(R.string.__res_0x7f110c40);
        Intrinsics.checkNotNullExpressionValue(string4, "appContext.applicationCo…_auth_always_keep_choice)");
        return new DefaultValueConfig(color, color2, color3, color4, color5, color6, color7, color8, rect, string, string2, string3, string4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS866S0100000_35 aLambdaS866S0100000_35) throws IllegalStateException, IOException {
        String absolutePath;
        if (AudioRecordHelper.LIZLLL == 0) {
            MediaRecorder mediaRecorder = new MediaRecorder();
            mediaRecorder.setAudioSource(1);
            mediaRecorder.setOutputFormat(2);
            mediaRecorder.setAudioSamplingRate(44100);
            mediaRecorder.setAudioEncoder(3);
            mediaRecorder.setAudioEncodingBitRate(96000);
            Lazy lazy = AudioRecordHelper.LJFF;
            File file = (File) lazy.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/vip_broadcast");
            sb.append(System.currentTimeMillis());
            sb.append(".m4a");
            AudioRecordHelper.LJ = new File(file, StringBuilderCache.release(sb));
            File parentFile = ((File) lazy.getValue()).getParentFile();
            Intrinsics.checkNotNullExpressionValue(parentFile, "getParentFile(...)");
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            File file2 = AudioRecordHelper.LJ;
            if (file2 != null) {
                file2.createNewFile();
            }
            File file3 = AudioRecordHelper.LJ;
            if (file3 != null) {
                absolutePath = file3.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            mediaRecorder.setOutputFile(absolutePath);
            try {
                AudioRecordHelper.LIZ(mediaRecorder);
                AudioRecordHelper.LIZIZ = SystemClock.uptimeMillis();
                MediaRecorderEntry.Companion.start(mediaRecorder, AudioRecordHelper.LIZ);
                AudioRecordHelper.LIZLLL = 1;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.sub.aud27", "stnerec", "java/io/IOException", ProfileManager.VERSION);
                File file4 = AudioRecordHelper.LJ;
                if (file4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                }
            }
            AudioRecordHelper.LIZJ = mediaRecorder;
            ((VipRecordMethod) aLambdaS866S0100000_35.l0).finishWithSuccess();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("illegal record state, stop/cancel it before start");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(MomentCameraFragment momentCameraFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentCameraFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LokiAnnieXLynxView lokiAnnieXLynxView, int i) {
        super(0);
        this.$t = i;
        this.l0 = lokiAnnieXLynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(RecorderImpl recorderImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = recorderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(LivePreviewController livePreviewController, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePreviewController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(com.minigame.merge.miniapp.debug.filemanager.ProjectSettingFileManagerActivity projectSettingFileManagerActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = projectSettingFileManagerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(KryptonCanvasRenderer kryptonCanvasRenderer, int i) {
        super(0);
        this.$t = i;
        this.l0 = kryptonCanvasRenderer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(ImShootView imShootView, int i) {
        super(0);
        this.$t = i;
        this.l0 = imShootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS866S0100000_35(StreamAudioReport streamAudioReport, int i) {
        super(0);
        this.$t = i;
        this.l0 = streamAudioReport;
    }
}
