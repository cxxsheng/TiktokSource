package kotlin.jvm.internal;

import X.AbstractC1793400wf1;
import X.C029P;
import X.C02EM;
import X.C0LBD;
import X.C1389660m9p;
import X.C1621630sBy;
import X.C1740710vI2;
import X.C1757460vj3;
import X.C1764010vtc;
import X.C1764370vuC;
import X.C1766480vxb;
import X.C1770720w4R;
import X.C1770770w4W;
import X.C1770870w4g;
import X.C1771190w5C;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1771950w6Q;
import X.C1771990w6U;
import X.C1773310w8c;
import X.C1773360w8h;
import X.C1774070w9q;
import X.C1774080w9r;
import X.C1775650wCO;
import X.C1775720wCV;
import X.C1776110wD8;
import X.C1776120wD9;
import X.C1776160wDD;
import X.C1776240wDL;
import X.C1776610wDw;
import X.C1783950wPm;
import X.C1786510wTu;
import X.C1787420wVN;
import X.C1787940wWD;
import X.C1788510wX8;
import X.C1788530wXA;
import X.C1788940wXp;
import X.C1790250wZw;
import X.C1790710wag;
import X.C1790900waz;
import X.C1791140wbN;
import X.C1791150wbO;
import X.C1791830wcU;
import X.C1795780wir;
import X.C1867640yal;
import X.C1FEY;
import X.C2254751D6w;
import X.C785520Ukt;
import X.C8334037h;
import X.C887703Se;
import X.InterfaceC1404360mXX;
import X.InterfaceC1766070vww;
import X.InterfaceC1770910w4k;
import X.InterfaceC1772210w6q;
import X.InterfaceC1772660w7Z;
import X.InterfaceC1772720w7f;
import X.InterfaceC1776060wD3;
import X.InterfaceC1776170wDE;
import X.InterfaceC1778310wGg;
import X.InterfaceC1791130wbM;
import X.InterfaceC1804600wx5;
import X.InterfaceC675480QUt;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bef.effectsdk.AssetResourceFinder;
import com.benchmark.port.BTCFeature;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.alligator.tools.now.camera.impl.NowComponentServiceImpl;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.utils.CameraPictureQualityParameters;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraAndroidSettings;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.android.livesdk.jsbridge.methods.subscribe.AudioRecordHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.pkg.config.RefererPolicy;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.defaults.map.BdpLocateService;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.im.core.api.exp.ImSdkThreadChatConfigExperiment;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ilasdk.jni.ABSettingManager;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.im.core.abtest.ThreadChatConfig;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.ui.SonicLooperFrameService;
import com.bytedance.sonic.base.utils.Library;
import com.bytedance.sonic.canvas.SonicCanvasService;
import com.google.common.cache.CacheBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import com.mammon.audiosdk.AutoVolume;
import com.ss.android.ttvecamera.TEVBoostInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKConfigHelper;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKLoggerImpl$logMap$2$1;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKLoggerImpl$logMap$2$2;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKLoggerImpl$logMap$2$3;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKLoggerImpl$logMap$2$4;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKLoggerImpl$logMap$2$5;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsRouterConstant$EnterMethod;
import com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService;
import com.ss.android.ugc.aweme.closefriends.api.NewMomentFriendsManageParams;
import com.ss.android.ugc.aweme.closefriends.api.model.FakeDualCameraConfig;
import com.ss.android.ugc.aweme.closefriends.api.model.FakeDualCameraConfigKt;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicConfig;
import com.ss.android.ugc.aweme.closefriends.api.model.SizeParams;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentPreloadConfigSetting;
import com.ss.android.ugc.aweme.closefriends.impls.MomentByteBenchServiceImpl;
import com.ss.android.ugc.aweme.closefriends.impls.MomentInitializeServiceImpl;
import com.ss.android.ugc.aweme.closefriends.impls.MomentSecurityCheckerServiceImpl;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsManageParams;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.MomentCameraRemoteSettings;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.MomentDownloadPicSettings;
import com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraftDatabase;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishSerialQueue;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.effect.DowngradeForEffectSlideSlip;
import com.ss.android.ugc.aweme.effect.EditSlideEffectDowngradeCategory;
import com.ss.android.ugc.aweme.effect.RecordSlideEffectDowngradeCategory;
import com.ss.android.ugc.aweme.effect.SlideEffectDowngradeCategory;
import com.ss.android.ugc.aweme.experiment.EffectAMGCacheConfig;
import com.ss.android.ugc.aweme.experiment.EffectAMGDiskCacheConfigModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ability.AVEffectServiceImpl;
import com.ss.android.ugc.aweme.external.ability.AVTransformServiceImpl;
import com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.abtest.BlurTransformExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.DoubleColorBallAnimExpConfig;
import com.ss.android.ugc.aweme.homepage.experiment.DoubleColorBallAnimExperiment;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.miniapp.entrance.MapPlugin;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPlugin;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController;
import com.ss.android.ugc.aweme.miniapp.entrance.V8Plugin;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.miniapp_api.experiment.BdpInMpPreloadAB;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.miniluna.vip.database.VipDatabase;
import com.ss.android.ugc.aweme.performance.content.RVMonitorSettings;
import com.ss.android.ugc.aweme.pizza_impl.db.PzConfigHelper;
import com.ss.android.ugc.aweme.pizza_impl.db.PzServiceConfigHelper;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaDBJournalCacheConfigAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaStrategyVerifyOptimizeAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaVerifyDelayLearningAB;
import com.ss.android.ugc.aweme.player.ab.abs.DynamicOptionConfig;
import com.ss.android.ugc.aweme.player.ab.abs.DynamicOptionModel;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerOptionReadOptExp;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.port.in.IESApplogPresenter;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignMob;
import com.ss.android.ugc.aweme.property.ManualCleanDiskDirsRemoteConfigPath;
import com.ss.android.ugc.aweme.property.bytebench.ILASDKByteBenchConfig;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ImageServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraABSettingsIM;
import com.ss.android.ugc.aweme.services.social.closefriends.INowAbService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentFlashLightInfo;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.services.video.ImVideoCompileService;
import com.ss.android.ugc.aweme.servicimpl.closefriends.CloseFriendsExternalServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.SharePlatformSettings;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterAndroidDatabaseUpgradeSettings;
import com.ss.android.ugc.aweme.userservice.settings.ProfileNicknameSpecialCharFilterSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.feedback.FeedbackController;
import com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImSwitchAlbumOptExperiment;
import com.ss.android.ugc.pizza_api.PzDomainName;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VEConstant$CODEC_ID;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VEUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.audio.module.StreamMediaDataSource;
import com.tt.miniapp.business.component.video.audiofocus.BDPAudioFocusManager;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.map.LocationCore;
import com.tt.miniapp.secrecy.SensitivePermissionHolderFlavor;
import com.tt.miniapp.service.audiocross.BdpAudioCrossConfig;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.share.ShareExperimentHelper;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.video.utils.VideoLogger;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AFLambdaS333S0000000_35 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(307);
    public final int $t;

    public static AFLambdaS333S0000000_35 get$arr$(int i) {
        AFLambdaS333S0000000_35 aFLambdaS333S0000000_35 = (AFLambdaS333S0000000_35) arr$.get(i);
        if (aFLambdaS333S0000000_35 != null) {
            return aFLambdaS333S0000000_35;
        }
        arr$.compareAndSet(i, null, new AFLambdaS333S0000000_35(i));
        return (AFLambdaS333S0000000_35) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return C1771990w6U.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return MomentSecurityCheckerServiceImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Comparator() { // from class: X.0wb2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                if (((C1790920wb1) obj).LIZIZ <= ((C1790920wb1) obj2).LIZIZ) {
                    return -1;
                }
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return "reset 重置所有动画";
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS333S0000000_35(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new SonicCanvasService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new SonicLooperFrameService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return C1788940wXp.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return C1788940wXp.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new IESApplogPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new InterfaceC1772720w7f() { // from class: X.0wAx
            @Override // X.InterfaceC1772720w7f
            public final boolean isUserAgreePrivacyPolicy() {
                return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            }

            @Override // X.InterfaceC1772720w7f
            public final boolean isGuestMode() {
                return ComplianceServiceProvider.businessService().isGuestMode();
            }

            @Override // X.InterfaceC1772720w7f
            public final boolean isLogin() {
                return AccountProxyService.userService().isLogin();
            }

            @Override // X.InterfaceC1772720w7f
            public final boolean isTeenModeOn() {
                return ComplianceServiceProvider.teenModeService().isTeenModeON();
            }

            @Override // X.InterfaceC1772720w7f
            public final C1775560wCF getCurUser() {
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null) {
                    return C1773820w9R.LIZIZ(curUser);
                }
                return null;
            }

            @Override // X.InterfaceC1772720w7f
            public final void LIZ(final InterfaceC1774780wAz listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0wAy
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final String getListenerTag() {
                        return "MomentAccountServiceImpl";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserLogin(User user) {
                        InterfaceC1774780wAz interfaceC1774780wAz = listener;
                        if (user != null) {
                            C1773820w9R.LIZIZ(user);
                        }
                        interfaceC1774780wAz.LIZIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserLogout(User user) {
                        Intrinsics.checkNotNullParameter(user, "user");
                        listener.LIZ(C1773820w9R.LIZIZ(user));
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserInfoUpdate(User user, User newUser) {
                        Intrinsics.checkNotNullParameter(newUser, "newUser");
                        InterfaceC1774780wAz interfaceC1774780wAz = listener;
                        if (user != null) {
                            C1773820w9R.LIZIZ(user);
                        }
                        interfaceC1774780wAz.LIZLLL(C1773820w9R.LIZIZ(newUser));
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserSwitched(User oldUser, User newUser) {
                        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                        Intrinsics.checkNotNullParameter(newUser, "newUser");
                        listener.LIZJ(C1773820w9R.LIZIZ(oldUser), C1773820w9R.LIZIZ(newUser));
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new MomentByteBenchServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new MomentInitializeServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new IMomentPrivacyPermissionService() { // from class: X.0w9w
            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJ() {
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJFF() {
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJIIIZ() {
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJIIJJI() {
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJIILIIL() {
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJIILLIIL() {
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final int LIZJ() {
                return C1405120mYl.LIZIZ.LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final String LJIJ() {
                String strLIZ = AnonymousClass1165.LIZ("mate_new_style_title");
                if (strLIZ == null) {
                    return "朋友可见";
                }
                return strLIZ;
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final boolean LIZIZ(Context context) {
                return CreativePermissionManager.LJIIIZ(40, context);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final boolean LJIIJ(Context context) {
                return CreativePermissionManager.LIZLLL(36, context);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final boolean LJIILJJIL(Context context) {
                return CreativePermissionManager.LJIILIIL(36, context);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final boolean LJIJJ(Context context) {
                return CreativePermissionManager.LJ(36, context);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final boolean LJIIZILJ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return C0HAM.LJFF(activity);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
            
                if (r3.equals("android.permission.CAMERA") == false) goto L4;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
            
                return 36;
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
            
                if (r3.equals("android.permission.RECORD_AUDIO") == false) goto L4;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:4:0x000d A[ORIG_RETURN, RETURN] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.lang.Integer LJIJJLI(java.lang.String r3) {
                /*
                    int r2 = r3.hashCode()
                    r0 = 51
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    switch(r2) {
                        case -406040016: goto L39;
                        case 175802396: goto L30;
                        case 463403621: goto L27;
                        case 1365911975: goto L18;
                        case 1831139720: goto Lf;
                        default: goto Ld;
                    }
                Ld:
                    r1 = 0
                Le:
                    return r1
                Lf:
                    java.lang.String r0 = "android.permission.RECORD_AUDIO"
                    boolean r0 = r3.equals(r0)
                    if (r0 != 0) goto L42
                    goto Ld
                L18:
                    java.lang.String r0 = "android.permission.WRITE_EXTERNAL_STORAGE"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto Ld
                    r0 = 40
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    return r1
                L27:
                    java.lang.String r0 = "android.permission.CAMERA"
                    boolean r0 = r3.equals(r0)
                    if (r0 != 0) goto L42
                    goto Ld
                L30:
                    java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
                    boolean r0 = r3.equals(r0)
                    if (r0 != 0) goto Le
                    goto Ld
                L39:
                    java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
                    boolean r0 = r3.equals(r0)
                    if (r0 != 0) goto Le
                    goto Ld
                L42:
                    r0 = 36
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1774130w9w.LJIJJLI(java.lang.String):java.lang.Integer");
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final boolean LJI(Context context, String permission) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(permission, "permission");
                return EzPermission.isGranted(context, permission);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final boolean LIZ(Activity activity, String permission) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permission, "permission");
                Integer numLJIJJLI = LJIJJLI(permission);
                if (numLJIJJLI != null) {
                    numLJIJJLI.intValue();
                    return CreativePermissionManager.LJJIII(activity, permission);
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final boolean LIZLLL(Context context, String... permissions) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                return EzPermission.isAllGranted(context, (String[]) Arrays.copyOf(permissions, permissions.length));
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJII(FragmentActivity activity, Function0<Unit> onSuccess, Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                SystemPermissionUtils.LIZ.LJII(activity, onSuccess, function0);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final String getVisiblePermissionDesc(int i, boolean z, String str) {
                Intrinsics.checkNotNullParameter(str, "default");
                return PrivacyPermissionService.LIZIZ.getVisiblePermissionDesc(i, z, str);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJIILL(Context context, Function0<Unit> onCancel, Function0<Unit> onConfirm) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
                C1DSH.LIZ(context, onCancel, onConfirm);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJIIL(FragmentActivity activity, String permission, final Function3<? super Boolean, ? super List<String>, ? super List<String>, Unit> callback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permission, "permission");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (Intrinsics.areEqual(permission, "android.permission.WRITE_EXTERNAL_STORAGE") && Build.VERSION.SDK_INT >= 30) {
                    callback.invoke(Boolean.TRUE, CollectionsKt__CollectionsJVMKt.listOf(permission), CollectionsKt__CollectionsKt.emptyList());
                    return;
                }
                Integer numLJIJJLI = LJIJJLI(permission);
                if (numLJIJJLI != null) {
                    CreativePermissionManager.LJJI(activity, new String[]{permission}, numLJIJJLI.intValue(), new PermissionResultListener() { // from class: X.08wr
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                            Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            callback.invoke(Boolean.valueOf(z), grantedList, deniedList);
                        }
                    });
                }
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJIIIIZZ(FragmentActivity activity, String[] permissions, IMomentPrivacyPermissionService.MomentPermissionScene permissionScene, final Function3<? super Boolean, ? super List<String>, ? super List<String>, Unit> callback) {
                int i;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (permissions.length == 1) {
                    LJIIL(activity, (String) ArraysKt___ArraysKt.first(permissions), callback);
                    return;
                }
                int i2 = C1773080w8F.LIZ[permissionScene.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = 51;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = 54;
                }
                CreativePermissionManager.LJJI(activity, permissions, i, new PermissionResultListener() { // from class: X.08ws
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        callback.invoke(Boolean.valueOf(z), grantedList, deniedList);
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService
            public final void LJIJI(FragmentActivity activity, String permission, IMomentPrivacyPermissionService.MomentPermissionScene permissionScene, final Function3<? super Boolean, ? super List<String>, ? super List<String>, Unit> callback) {
                int i;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permission, "permission");
                Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (Intrinsics.areEqual(permission, "android.permission.WRITE_EXTERNAL_STORAGE") && Build.VERSION.SDK_INT >= 30) {
                    callback.invoke(Boolean.TRUE, CollectionsKt__CollectionsJVMKt.listOf(permission), CollectionsKt__CollectionsKt.emptyList());
                    return;
                }
                int i2 = C1773080w8F.LIZ[permissionScene.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = 51;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = 54;
                }
                CreativePermissionManager.LJJI(activity, new String[]{permission}, i, new PermissionResultListener() { // from class: X.08wt
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        callback.invoke(Boolean.valueOf(z), grantedList, deniedList);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new InterfaceC1772210w6q() { // from class: X.0wGR
            @Override // X.InterfaceC1772210w6q
            public final LiveData<List<String>> LIZ() {
                return C194921117s.LIZIZ.LIZ();
            }

            @Override // X.InterfaceC1772210w6q
            public final int LIZIZ() {
                return C194921117s.LIZIZ.LIZIZ();
            }

            @Override // X.InterfaceC1772210w6q
            public final int LJI() {
                return CloseFriendsRelationService.LIZIZ.LIZJ();
            }

            @Override // X.InterfaceC1772210w6q
            public final Observable<Boolean> LJIIIIZZ() {
                return C118W.LIZIZ.LJIIIZ();
            }

            @Override // X.InterfaceC1772210w6q
            public final boolean needShowPublishObdBlockDialogV2() {
                return CloseFriendsRelationService.LIZIZ.needShowPublishObdBlockDialogV2();
            }

            @Override // X.InterfaceC1772210w6q
            public final boolean LIZLLL() {
                C118W c118w = C118W.LIZIZ;
                if (!c118w.LJII() && !c118w.LJI() && !MomentService.INSTANCE.LJIJ()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1772210w6q
            public final boolean LJII() {
                if (AnonymousClass1164.LIZIZ.LJIJJ() && MomentService.INSTANCE.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1772210w6q
            public final List<IMomentUser> getPartSeeUserList() {
                C1775560wCF c1775560wCFLIZIZ;
                List<User> listLJ = IExternalService.Companion.ensureReady().publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LJ();
                if (listLJ != null) {
                    ArrayList arrayList = new ArrayList();
                    for (User user : listLJ) {
                        if (user != null && (c1775560wCFLIZIZ = C1773820w9R.LIZIZ(user)) != null) {
                            arrayList.add(c1775560wCFLIZIZ);
                        }
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v2, types: [android.app.Activity] */
            @Override // X.InterfaceC1772210w6q
            public final String LJFF(FragmentActivity fragmentActivity) {
                String stringExtra;
                Intent intent;
                Intent intent2;
                FragmentActivity validTopActivity = fragmentActivity;
                if (fragmentActivity == null) {
                    validTopActivity = ActivityStack.getValidTopActivity();
                }
                if (validTopActivity == null || (intent2 = validTopActivity.getIntent()) == null || (stringExtra = intent2.getStringExtra("enter_from")) == null) {
                    stringExtra = "";
                }
                if (!Intrinsics.areEqual(stringExtra, "my_notes_cell")) {
                    return "";
                }
                if (validTopActivity != null && (intent = validTopActivity.getIntent()) != null && intent.getBooleanExtra("my_notes_cell_publish", false)) {
                    return ProfileManager.VERSION;
                }
                return "0";
            }

            @Override // X.InterfaceC1772210w6q
            public final Map<String, String> LIZJ(Activity activity, Map<String, String> mobParam) {
                String stringExtra;
                String value;
                String stringExtra2;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(mobParam, "mobParam");
                if (activity == null) {
                    return mobParam;
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                SocialCampaignMob socialCampaignMob = SocialCampaignMob.INSTANCE;
                ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
                Bundle bundle = new Bundle();
                bundle.putString(MiPushMessage.KEY_TOPIC, "cf_post");
                socialCampaignMob.appendParamIfSocialCampaignTaskActive(eventMapBuilder, "cf_post", "shoot_way", socialCampaignManager.getEnterFrom(bundle));
                Intent intent = activity.getIntent();
                if (intent == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
                    stringExtra = "direct_shoot";
                }
                eventMapBuilder.appendParam("enter_from", stringExtra);
                Intent intent2 = activity.getIntent();
                if (intent2 == null || (value = intent2.getStringExtra("enter_method")) == null) {
                    value = CloseFriendsRouterConstant$EnterMethod.OTHER_CLICK.getValue();
                }
                eventMapBuilder.appendParam("enter_method", value);
                Intent intent3 = activity.getIntent();
                int intExtra = -1;
                if (intent3 != null) {
                    intExtra = intent3.getIntExtra("relation_tag", -1);
                }
                eventMapBuilder.appendParam("relation_tag", intExtra);
                Intent intent4 = activity.getIntent();
                if (intent4 == null || (stringExtra2 = intent4.getStringExtra("previous_page")) == null) {
                    stringExtra2 = "";
                }
                eventMapBuilder.appendParam("previous_page", stringExtra2);
                Intent intent5 = activity.getIntent();
                if (intent5 != null) {
                    numValueOf = Integer.valueOf(intent5.getIntExtra("head_count", 0));
                } else {
                    numValueOf = null;
                }
                eventMapBuilder.appendParam("head_cnt", numValueOf);
                HashMap map = new HashMap(eventMapBuilder.builder());
                map.putAll(mobParam);
                return map;
            }

            @Override // X.InterfaceC1772210w6q
            public final void LJIIIZ(FragmentManager fragmentManager, NewMomentFriendsManageParams newMomentFriendsManageParams, Function0<Unit> function0, boolean z) {
                Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
                if (z) {
                    CloseFriendsRelationService.LIZIZ.showRebuildRelationDialog(fragmentManager, new CloseFriendsManageParams(newMomentFriendsManageParams.getScene(), newMomentFriendsManageParams.getEnterFrom(), newMomentFriendsManageParams.getEnterMethod(), newMomentFriendsManageParams.getCameraPreviousPage(), newMomentFriendsManageParams.getSuccessCallback(), null, null), function0);
                } else {
                    CloseFriendsRelationService.LIZIZ.showCloseFriendManageDialog(fragmentManager, new CloseFriendsManageParams(newMomentFriendsManageParams.getScene(), newMomentFriendsManageParams.getEnterFrom(), newMomentFriendsManageParams.getEnterMethod(), newMomentFriendsManageParams.getCameraPreviousPage(), newMomentFriendsManageParams.getSuccessCallback(), null, null), true, false, false, function0);
                }
            }

            @Override // X.InterfaceC1772210w6q
            public final DialogFragment LJ(FragmentManager fragmentManager, int i, List list, Function0 function0, String str, Function1 onPermissionSetListener, Function1 onPublishListener) {
                Intrinsics.checkNotNullParameter(onPermissionSetListener, "onPermissionSetListener");
                Intrinsics.checkNotNullParameter(onPublishListener, "onPublishListener");
                if (LJII()) {
                    InterfaceC1774060w9p interfaceC1774060w9pLJIILJJIL = MomentService.INSTANCE.LJIILJJIL(AppContextManager.INSTANCE.getApplicationContext());
                    interfaceC1774060w9pLJIILJJIL.setDefaultPublishText(str);
                    interfaceC1774060w9pLJIILJJIL.setOnClickListener(onPublishListener);
                    interfaceC1774060w9pLJIILJJIL.LIZ(i);
                    Object objLJJIIZ = PrivacyPermissionService.LIZIZ.LJJIIZ(fragmentManager, new C2255641DAh(0, i, 0, null, null, null, false, null, null, null, null, false, false, false, 0, false, null, null, false, null, false, false, false, true, false, true, new C1778170wGS(true, interfaceC1774060w9pLJIILJJIL), 50331645), null, new ALambdaS508S0200000_35(interfaceC1774060w9pLJIILJJIL, (InterfaceC1774060w9p) onPermissionSetListener, (Function1<? super C1772370w76, Unit>) 26));
                    if (!(objLJJIIZ instanceof DialogFragment)) {
                        return null;
                    }
                    return (DialogFragment) objLJJIIZ;
                }
                return MomentService.INSTANCE.LJIJJ(fragmentManager, i, list, function0, null, str, new ALambdaS919S0100000_35(onPermissionSetListener, (Function1<? super C1765930vwi, Unit>) 131), onPublishListener).show(fragmentManager);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C0LBD() { // from class: X.0w42
            @Override // X.C0LBD
            public final String LIZ(String str) {
                if (str != null && str.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1FEY.LJJI);
                    sb.append(str);
                    sb.append(File.separator);
                    return StringBuilderCache.release(sb);
                }
                String sMomentPhotoDir = C1FEY.LJJI;
                Intrinsics.checkNotNullExpressionValue(sMomentPhotoDir, "sMomentPhotoDir");
                return sMomentPhotoDir;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new InterfaceC1772660w7Z() { // from class: X.1DSZ
            public Keva LIZ;
            public final C1772340w73 LIZIZ = new C1772340w73(0);

            @Override // X.InterfaceC1772660w7Z
            public final C1772340w73 LIZLLL() {
                return this.LIZIZ;
            }

            {
                AVScreenAdaptPresenter.LIZ.LJIIIZ();
            }

            public final Keva LJ() {
                if (this.LIZ == null || !Intrinsics.areEqual(AccountProxyService.userService().getCurSecUserId(), (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("im_camera_repo_");
                    sb.append(AccountProxyService.userService().getCurUserId());
                    this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 0);
                }
                return this.LIZ;
            }

            @Override // X.InterfaceC1772660w7Z
            public final C728840Sbf LIZIZ(FragmentActivity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C728840Sbf(context);
            }

            @Override // X.InterfaceC1772660w7Z
            public final Dialog LIZ(C2260251DSa momentDialogConfig) {
                Intrinsics.checkNotNullParameter(momentDialogConfig, "momentDialogConfig");
                Context context = momentDialogConfig.LIZ;
                if (Intrinsics.areEqual(momentDialogConfig.LJIIIZ, C1777830wFu.LIZ)) {
                    C1DRD c1drd = new C1DRD();
                    String str = momentDialogConfig.LIZIZ;
                    if (str != null) {
                        c1drd.LIZ.LIZIZ = str;
                    }
                    String str2 = momentDialogConfig.LIZJ;
                    if (str2 != null) {
                        c1drd.LIZ.LIZ = str2;
                    }
                    c1drd.LIZ(momentDialogConfig.LIZLLL, momentDialogConfig.LJ);
                    c1drd.LIZIZ(momentDialogConfig.LJFF, momentDialogConfig.LJI);
                    boolean z = momentDialogConfig.LJII;
                    C2260271DSc c2260271DSc = c1drd.LIZ;
                    c2260271DSc.LJIILL = z;
                    c2260271DSc.LJIILLIIL = momentDialogConfig.LJIIIIZZ;
                    return CreativeStyleDialogFactory.LIZ(context, 1601, c1drd).LIZIZ();
                }
                throw new NoWhenBranchMatchedException();
            }

            @Override // X.InterfaceC1772660w7Z
            public final BubblePopupWindow LIZJ(Context context, View parent) {
                Keva kevaLJ;
                TextView textView;
                List<View> listLIZIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View view = null;
                if (LJ() == null || ((kevaLJ = LJ()) != null && kevaLJ.getBoolean("key_album_bubble_tip_showed_", false))) {
                    return null;
                }
                BubblePopupWindow bubblePopupWindow = new BubblePopupWindow((Activity) context, true);
                bubblePopupWindow.LJIIJJI(R.string.__res_0x7f11114c);
                View contentView = bubblePopupWindow.getContentView();
                if ((contentView instanceof ViewGroup) && contentView != null && (listLIZIZ = C1772870w7u.LIZIZ(contentView)) != null) {
                    view = (View) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0);
                }
                if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                    textView.setTextSize(14.0f);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                }
                bubblePopupWindow.LJIIZILJ = 250L;
                bubblePopupWindow.LJIILJJIL = 5000L;
                bubblePopupWindow.LJIILIIL(false);
                bubblePopupWindow.setOutsideTouchable(true);
                bubblePopupWindow.LJII = -((int) UIUtils.dip2Px(context, 5.0f));
                bubblePopupWindow.LJIILL(0.0f, 48, parent, true);
                Keva kevaLJ2 = LJ();
                if (kevaLJ2 != null) {
                    kevaLJ2.storeBoolean("key_album_bubble_tip_showed_", true);
                }
                return bubblePopupWindow;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 250L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return C1788940wXp.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new InterfaceC1804600wx5() { // from class: X.0wx6
            @Override // X.InterfaceC1804600wx5
            public final Rect LIZ(Rect originRect) {
                Intrinsics.checkNotNullParameter(originRect, "originRect");
                return originRect;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 1000L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new InterfaceC675480QUt() { // from class: X.0vwe
            @Override // X.InterfaceC675480QUt
            public final void LIZ() {
                TEVBoostInterface.VBoostCapabilityType vBoostCapabilityType = TEVBoostInterface.VBoostCapabilityType.CPU_FREQ_MIN;
                if (TEVBoostInterface.LIZIZ(vBoostCapabilityType)) {
                    C1G59.LJIILJJIL(C1145460fnx.LIZIZ, "CreativeVBoostService", "restoreCpuFreq");
                    TEVBoostInterface.LIZ(vBoostCapabilityType);
                }
            }

            @Override // X.InterfaceC675480QUt
            public final void LIZIZ(int i) {
                TEVBoostInterface.VBoostCapabilityType vBoostCapabilityType = TEVBoostInterface.VBoostCapabilityType.CPU_FREQ_MIN;
                if (TEVBoostInterface.LIZIZ(vBoostCapabilityType)) {
                    C1145460fnx c1145460fnx = C1145460fnx.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("boostCpuFreq timeout = ");
                    sb.append(i);
                    C1G59.LJIILJJIL(c1145460fnx, "CreativeVBoostService", StringBuilderCache.release(sb));
                    TEVBoostInterface.LIZJ(vBoostCapabilityType, i);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new AVEffectServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new AVTransformServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new IAVVeSdkService() { // from class: X.0vwc
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService
            public final float getAutoVolume(float[] vols) {
                Intrinsics.checkNotNullParameter(vols, "vols");
                return AutoVolume.GetAutoVolume(vols);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService
            public final int obtainCodecOrdinal(String codec) {
                Intrinsics.checkNotNullParameter(codec, "codec");
                try {
                    return VEConstant$CODEC_ID.valueOf(codec).ordinal();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.abi.avv", "obtcod1ord2", "java/lang/Exception", ProfileManager.VERSION);
                    return -1;
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService
            public final int getAudioFileInfo(String audioFile, int[] outInfo) {
                Intrinsics.checkNotNullParameter(audioFile, "audioFile");
                Intrinsics.checkNotNullParameter(outInfo, "outInfo");
                return VEUtils.getAudioFileInfo(audioFile, outInfo);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService
            public final float[] getBachRecommendInfo(List<String> resultFileList, String type) {
                Intrinsics.checkNotNullParameter(resultFileList, "resultFileList");
                Intrinsics.checkNotNullParameter(type, "type");
                return C765920TuN.LIZ(resultFileList, type);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService
            public final void transfCloudControlCommand(Context context, String jsonStr) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
                VESDK.transfCloudControlCommand(context, jsonStr);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService
            public final AVMusicWaveBean getMusicWaveData(String audioFile, int i, int i2) {
                Intrinsics.checkNotNullParameter(audioFile, "audioFile");
                return C0SH0.LIZJ(VEUtils.getMusicWaveData(audioFile, i, i2));
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService
            public final AVMusicWaveBean getResampleMusicWaveData(float[] waveData, int i, int i2) {
                Intrinsics.checkNotNullParameter(waveData, "waveData");
                return C0SH0.LIZJ(VEUtils.getResampleMusicWaveData(waveData, i, i2));
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService
            public final int getVideoFrames(String strMediaFile, int[] ptsMs, int i, int i2, boolean z, final IAVInfoService.VEFrameAvailableListener frameAvailable) {
                Intrinsics.checkNotNullParameter(strMediaFile, "strMediaFile");
                Intrinsics.checkNotNullParameter(ptsMs, "ptsMs");
                Intrinsics.checkNotNullParameter(frameAvailable, "frameAvailable");
                return VEUtils.getVideoFrames(strMediaFile, ptsMs, i, i2, z, new InterfaceC1760420vnp() { // from class: X.0K3b
                    @Override // X.InterfaceC1760420vnp
                    public final boolean processFrame(ByteBuffer byteBuffer, int i3, int i4, int i5) {
                        return frameAvailable.processFrame(byteBuffer, i3, i4, i5);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new WaterMarkServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Keva.getRepo("open_platform_local_data");
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new AbilityServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CloseFriendsExternalServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Keva.getRepo("pizza_data_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Runnable() { // from class: X.0wZx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = (PzDBCacheManager.LJII + PzDBCacheManager.LJI) - System.currentTimeMillis();
                if (jCurrentTimeMillis <= 0) {
                    PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
                    PzDBCacheManager.LJI("clean_cache", null, true);
                    return;
                }
                TransmitHandler transmitHandler = PzDBCacheManager.LJIIJ;
                if (transmitHandler != null) {
                    transmitHandler.postDelayed(this, jCurrentTimeMillis);
                }
                C1790560waR c1790560waR = C1790560waR.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("post delay cache clean task, delay:");
                sb.append(jCurrentTimeMillis);
                sb.append("ms");
                c1790560waR.LIZJ("JournalCache", StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ComponentCallbacks2() { // from class: X.0wZz
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public final void onTrimMemory(int i) {
                if (i != 5) {
                    if (i != 10 && i != 15) {
                        if (i != 20) {
                            if (i != 40 && i != 60 && i != 80) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("level:");
                    sb.append(i);
                    PzDBCacheManager.LJI("low_memory", StringBuilderCache.release(sb), false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ConcurrentLinkedQueue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ConcurrentLinkedQueue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Keva.getRepo("pizza_keva_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new SonicApp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C1764010vtc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new IESApplogPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new InterfaceC1766070vww() { // from class: X.0vx6
            @Override // X.InterfaceC1766070vww
            public final void ensureNotReachHere(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(throwable, "vesdk");
            }

            @Override // X.InterfaceC1756790vhy
            public final void monitorLog(String logType, JSONObject logExtra) {
                Intrinsics.checkNotNullParameter(logType, "logType");
                Intrinsics.checkNotNullParameter(logExtra, "logExtra");
                CreativeMonitorExperiment.LJIIJJI(logType, logExtra);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ImageServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ImVideoCompileService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new InterfaceC1404360mXX() { // from class: X.0w5Y
            @Override // X.InterfaceC1404360mXX
            public final void LIZ() {
                MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
            }

            @Override // X.InterfaceC1404360mXX
            public final boolean LIZJ() {
                return C1771260w5J.LIZJ;
            }

            @Override // X.InterfaceC1404360mXX
            public final C1771150w58 LIZIZ() {
                return new C1771150w58();
            }

            @Override // X.InterfaceC1404360mXX
            public final String LJ() {
                return C1770800w4Z.LIZ();
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0w5o] */
            @Override // X.InterfaceC1404360mXX
            public final C1771570w5o LJFF() {
                return new IMomentCameraABSettingsIM() { // from class: X.0w5o
                    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraABSettingsIM
                    public final boolean isRatioOne2One() {
                        return true;
                    }
                };
            }

            @Override // X.InterfaceC1404360mXX
            public final C1771650w5w LIZLLL(ImPictureSwitchCameraActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return C1771470w5e.LIZ(activity);
            }

            @Override // X.InterfaceC1404360mXX
            public final ImCameraFragment LJI(int i, C1745250vPM listener, C1745230vPK callback) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ImCameraFragment imCameraFragment = new ImCameraFragment();
                imCameraFragment.p = callback;
                imCameraFragment.c = listener;
                Bundle bundle = new Bundle();
                bundle.putInt("entrance_mode", i);
                imCameraFragment.setArguments(bundle);
                return imCameraFragment;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new INowAbService() { // from class: X.0w7t
            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowAbService
            public final boolean nowPreCreateViewEnable() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowAbService
            public final boolean nowPreInitVESDKEnable() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowAbService
            public final boolean nowPreOpenCameraEnable() {
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new NowComponentServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new INowPerformanceService() { // from class: X.0w6t
            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService
            public final void initVESDK() {
                C1795780wir.LIZ().LJFF().initVESDK();
            }

            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService
            public final boolean canOpenCameraBaseCondition() {
                NowCameraAndroidSettings.LIZ.getClass();
                if (!NowCameraAndroidSettings.LIZ().LIZ() && C1772690w7c.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService
            public final void preCreateView() {
                Nita nita = Nita.INSTANCE;
                nita.getClass();
                Nita.LJ(null, "NowCameraNitaViewTag");
                nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0Qn9
                    @Override // com.bytedance.nita.api.INitaView
                    public final int theme() {
                        return 0;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "NowCameraNitaViewTag";
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final NitaSchdulerType schdulerType() {
                        return NitaSchdulerType.AT_ONCE;
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return CollectionsKt___CollectionsKt.toIntArray(CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(R.layout.__res_0x7f0d129e), Integer.valueOf(R.layout.__res_0x7f0d203a), Integer.valueOf(R.layout.__res_0x7f0d2036)));
                    }
                });
                nita.preCreateView("NowCameraNitaViewTag", 1, null);
            }

            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService
            public final void preOpenCamera() {
                Log.INSTANCE.d("NowCameraRecorderProvider", "preCreateInitNowRecorder call");
                new NowCameraRecorder().LJIIZILJ(new C1770070w3O(C1795780wir.LIZ().LJI().getApplicationContext(), null, null, 4092));
            }

            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService
            public final void onEnterForCameraFirstFrame(String str) {
                C1771770w68.LIZ(str, true);
            }

            @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService
            public final void onEnterForUIFirstFrame(String str) {
                C1772700w7d.LIZJ = 0L;
                C1772700w7d.LIZLLL = 0L;
                C1772700w7d.LJ = "";
                C1772700w7d.LIZ = true;
                C1772700w7d.LIZIZ = false;
                C1772700w7d.LIZJ = System.currentTimeMillis();
                C1772700w7d.LJ = str;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new InterfaceC1776170wDE() { // from class: X.0wDF
            @Override // X.InterfaceC1776170wDE
            public final void LIZ() {
            }

            @Override // X.InterfaceC1776170wDE
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1776170wDE
            public final void LIZJ() {
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final int LIZLLL() {
                return -1;
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJ() {
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJFF(C2352351Gvu callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJI() {
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJII() {
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJIIIIZZ() {
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void LJIIL() {
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final int getFrameRotation() {
                return 0;
            }

            @Override // X.InterfaceC1776170wDE
            public final void onDestroy() {
            }

            @Override // com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener
            public final void onFinishReleaseLiveCore(String reason, boolean z) {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // X.InterfaceC1776170wDE
            public final void onResume() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new FeedbackController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new BDPAudioFocusManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new LocationCore(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new SensitivePermissionHolderFlavor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return MiniAppSettingsHelper.getSettings("bdp_audio_cross_talk_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return MiniAppSettingsHelper.getSettings("bdp_share_channel_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new StringBuilder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C1764370vuC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ColorDrawable(-1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C1775650wCO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C1775720wCV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new AbstractC1793400wf1() { // from class: X.0wf4
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C1766480vxb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C1776110wD8() { // from class: com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer$downloadCallback$2$1
            @Override // X.InterfaceC1776060wD3
            public final void LIZ() {
                C1776240wDL.LIZJ.LJ("[onModelDownloadFail]");
                InterfaceC1776060wD3 interfaceC1776060wD3 = this.LIZ;
                if (interfaceC1776060wD3 != null) {
                    interfaceC1776060wD3.LIZ();
                }
            }

            @Override // X.InterfaceC1776060wD3
            public final void LJFF() {
                C1776240wDL.LIZJ.LJIIJ("[onModelDownloadComplete]");
                InterfaceC1776060wD3 interfaceC1776060wD3 = this.LIZ;
                if (interfaceC1776060wD3 != null) {
                    interfaceC1776060wD3.LJFF();
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new ILASDKInitializer$downloadCallback$2$1$onModelDownloadComplete$1(System.currentTimeMillis() - ILASDKInitializer.LIZJ, null), 2, null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C1776120wD9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new SizeParams(1080, 1440);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new AssetResourceFinder(CukaieManifest.LIZ().getAssets(), "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_exchange_map_destroy_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_exchange_random_btn_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_change_pic_camera_btn_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_change_pic_camera_permission_split", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("qr_scan_crop_mode", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String stringValue = SettingsManager.getInstance().getStringValue("long_video_cocreate_tips", "");
        if (stringValue == null) {
            return "";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return C2254751D6w.LIZIZ.LJIIIZ("homepage", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mini_app_plugin_free_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PzConfigHelper(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new PzServiceConfigHelper(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
        PzDBCacheManager.LIZLLL("reload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        NowCameraRatio nowCameraRatio = NowCameraRatio.One2One;
        return new MutableLiveData(new Pair(nowCameraRatio, nowCameraRatio));
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return PlayerOptionReadOptExp.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new float[]{0.0f, 1.0f};
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(200L);
        return cacheBuilderNewBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tt_face", "tt_face_extra"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return C1774070w9q.LIZ.createBeautyRepo("cf-story-beauty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return C1774080w9r.LIZ.createBeautyRepo("cf-story-beauty");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return C1795780wir.LIZ().LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String string = Settings.BDP_STREAM_AUDIO_CONFIG.toString();
        Intrinsics.checkNotNullExpressionValue(string, "BDP_STREAM_AUDIO_CONFIG.toString()");
        return MiniAppSettingsHelper.getSettings(string);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        BdpLogger.e("AwemeUserCardController", "getFollowState failed, user not found");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return (BdpLocateService) BdpManager.getInst().getService(BdpLocateService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return (BdpMapService) BdpManager.getInst().getService(BdpMapService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return (MomentDownloadPicConfig) MomentDownloadPicSettings.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_COMPONENT_CONFIG});
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return TokenCert.Companion.with("bpea-format_live_audio_input_permission");
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return (BdpBpeaContentProviderService) BdpManager.getInst().getService(BdpBpeaContentProviderService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        return textPaint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        return textPaint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABSettingManager.instance().EnableAndroidNewDecoder());
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Library.load("effect", "efder", "sonic_amazing");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Library.load("sonic_camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Library.load("sonic_canvas");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Library.load("sonic_me_rec");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Library.load("effect", "efder", "sonic_vecamera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Library.load("sonic_zlib");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Library.load("effect", "efder", "bytenn_napi");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return (com.byted.mgl.merge.service.api.location.BdpMapService) BdpManager.getInst().getService(com.byted.mgl.merge.service.api.location.BdpMapService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ad_upload_file_polaris", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.permit")) == null) {
            return "";
        }
        return strOptString;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$103(kotlin.jvm.internal.AFLambdaS333S0000000_35 r3) {
        /*
            boolean r0 = X.C8284035j.LIZ()
            if (r0 == 0) goto L1a
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r2 = 1
            java.lang.String r1 = "enable_browse_audio_notes_moment"
            r0 = 31744(0x7c00, float:4.4483E-41)
            boolean r0 = r3.getBooleanValue(r2, r1, r0, r2)
            if (r0 == 0) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L1a:
            r2 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS333S0000000_35.invoke$103(kotlin.jvm.internal.AFLambdaS333S0000000_35):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1788510wX8 c1788510wX8 = MomentPreloadConfigSetting.LIZ;
        C1788510wX8 c1788510wX82 = (C1788510wX8) settingsManager.getValueSafely("moment_feed_preload_opt_config", C1788510wX8.class, c1788510wX8);
        if (c1788510wX82 != null) {
            return c1788510wX82;
        }
        return c1788510wX8;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_moment_story_mix", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.storage")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        C1788510wX8 c1788510wX8 = MomentPreloadConfigSetting.LIZ;
        return Long.valueOf(TimeUnit.HOURS.toSeconds(((C1788510wX8) MomentPreloadConfigSetting.LIZIZ.getValue()).LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = MomentCameraRemoteSettings.LIZ;
        C1771190w5C c1771190w5C = (C1771190w5C) settingsManager.getValueSafely("friends_moment_camera_config", C1771190w5C.class, null);
        if (c1771190w5C == null) {
            return new C1771190w5C();
        }
        return c1771190w5C;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = MomentDownloadPicSettings.LIZ;
        MomentDownloadPicConfig momentDownloadPicConfig = (MomentDownloadPicConfig) settingsManager.getValueSafely("moment_camera_download_polaroid_style_config", MomentDownloadPicConfig.class, null);
        if (momentDownloadPicConfig == null) {
            return null;
        }
        return momentDownloadPicConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("moment_camera_publish_queue_max_limit", 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new C1786510wTu(new C1773310w8c(CukaieManifest.LIZ(), MomentDraftDatabase.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        new C1389660m9p().LIZ(get$arr$(128), get$arr$(129));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Float.valueOf(((System.currentTimeMillis() % 500.0f) / 100.0f) + 4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Float.valueOf(((System.currentTimeMillis() % 500.0f) / 100.0f) + 4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_downgrade_for_effect_slide_slip", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        ABManager aBManager = ABManager.getInstance();
        EffectAMGDiskCacheConfigModel effectAMGDiskCacheConfigModel = EffectAMGCacheConfig.LIZ;
        EffectAMGDiskCacheConfigModel effectAMGDiskCacheConfigModel2 = (EffectAMGDiskCacheConfigModel) aBManager.getValueSafely(true, "effect_amg_disk_cache_config", 31744, EffectAMGDiskCacheConfigModel.class, effectAMGDiskCacheConfigModel);
        if (effectAMGDiskCacheConfigModel2 == null) {
            EffectAMGDiskCacheConfigModel effectAMGDiskCacheConfigModel3 = EffectAMGCacheConfig.LIZ;
            return effectAMGDiskCacheConfigModel;
        }
        return effectAMGDiskCacheConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        ABManager aBManager = ABManager.getInstance();
        C1776610wDw c1776610wDw = BlurTransformExperiment.LIZ;
        C1776610wDw c1776610wDw2 = (C1776610wDw) aBManager.getValueSafely(true, "plv_blur_transform_experiment", 31744, C1776610wDw.class, c1776610wDw);
        if (c1776610wDw2 == null) {
            C1776610wDw c1776610wDw3 = BlurTransformExperiment.LIZ;
            return c1776610wDw;
        }
        return c1776610wDw2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Context contextLIZJ = C1740710vI2.LIZJ();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            File fileLJIIL = FileHelper.LJIIL(contextLIZJ);
            if (fileLJIIL == null) {
                return FileHelper.getCacheDir(contextLIZJ);
            }
            return fileLJIIL;
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return SetsKt__SetsKt.setOf((Object[]) new MiniAppPluginController[]{MiniAppPlugin.INSTANCE, V8Plugin.LIZ, MapPlugin.LIZ});
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        ISettingsDepend settingsDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getSettingsDepend();
        int iOptInt = 10;
        if (settingsDepend != null) {
            iOptInt = settingsDepend.getPreloadMiniappConfig().optInt("maxPreloadCount", 10);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = RVMonitorSettings.LIZ;
        C1791830wcU c1791830wcU = (C1791830wcU) settingsManager.getValueSafely("related_video_support_aweme_type", C1791830wcU.class, null);
        if (c1791830wcU == null) {
            return new C1791830wcU();
        }
        return c1791830wcU;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_add_strategy_optimize_mob_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_add_verify_component_type_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "bugfix_pizza_total_show_limit_strategy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_component_default_save_keva_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_config_default_save_keva_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_config_migrate_to_keva_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        ABManager aBManager = ABManager.getInstance();
        C1790250wZw c1790250wZw = PizzaDBJournalCacheConfigAB.LIZ;
        C1790250wZw c1790250wZw2 = (C1790250wZw) aBManager.getValueSafely(true, "pizza_db_journal_cache_config_ab", 31744, C1790250wZw.class, c1790250wZw);
        if (c1790250wZw2 != null) {
            return c1790250wZw2;
        }
        return c1790250wZw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_domain_config_load_mob_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return (C8334037h) ABManager.getInstance().getValueSafely(true, "pizza_strategy_verify_optimize_config", 31744, C8334037h.class, PizzaStrategyVerifyOptimizeAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = PizzaVerifyDelayLearningAB.LIZ;
        return (C1790710wag) aBManager.getValueSafely(true, "pizza_verify_delay_learning_ab", 31744, C1790710wag.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_verify_delay_learning_exclude_main_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_db_monitor_mob", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pizza_popview_config_error_monitor_mob", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_dynamic_option_read_string_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean z;
        PlayerOptionReadOptExp.LIZ.getClass();
        if (((Number) PlayerOptionReadOptExp.LIZJ.getValue()).intValue() == PlayerOptionReadOptExp.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_effect_async_api", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ve_cache_gl_context", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ve_hook", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_preview_enable_camera2_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_preview_enable_camera2_restart_preview_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = ManualCleanDiskDirsRemoteConfigPath.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("tools_manual_clean_disk_remote_config_path", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = ManualCleanDiskDirsRemoteConfigPath.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "record_output_category", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_disable_bytebench_event", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000")};
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new float[]{0.0f, 0.1f, 0.3f, 0.45f, 0.6f, 1.0f};
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "inspire_tab_effect_support_video_cover", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        C785520Ukt c785520Ukt = (C785520Ukt) SettingsManager.getInstance().getValueSafely("ug_sharepanel_dynamic_config", C785520Ukt.class, SharePlatformSettings.f65default);
        if (c785520Ukt == null) {
            return SharePlatformSettings.INSTANCE.getDefault();
        }
        return c785520Ukt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "setting_search_track_delay", 31744, 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setAlpha(255);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = UserCenterAndroidDatabaseUpgradeSettings.LIZ;
        C1787940wWD c1787940wWD = (C1787940wWD) settingsManager.getValueSafely("user_center_android_database_upgrade_config", C1787940wWD.class, null);
        if (c1787940wWD == null) {
            return new C1787940wWD();
        }
        return c1787940wWD;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return (Map) SettingsManager.getInstance().getValueSafely("profile_name_map_rule", Map.class, ProfileNicknameSpecialCharFilterSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Object next;
        Iterator it = C1770720w4R.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((MomentFlashLightInfo) next).getMode() == 0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (MomentFlashLightInfo) next;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "im_switch_album_opt_key", 31744, 1);
        Lazy lazy = ImSwitchAlbumOptExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        int iOptInt;
        JSONObject streamConfig = StreamMediaDataSource.Companion.getStreamConfig();
        if (streamConfig != null) {
            iOptInt = streamConfig.optInt(Settings.StreamAudioConfig.ADD_AUDIO_DATA_LIMIT.toString());
        } else {
            iOptInt = UserPublishActiveness.INVALID_VALUE;
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        int iOptInt;
        JSONObject streamConfig = StreamMediaDataSource.Companion.getStreamConfig();
        if (streamConfig != null) {
            iOptInt = streamConfig.optInt(Settings.StreamAudioConfig.AUDIO_DATA_BUFFER_LIMIT.toString());
        } else {
            iOptInt = UserPublishActiveness.INVALID_VALUE;
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean zOptBoolean;
        JSONObject streamConfig = StreamMediaDataSource.Companion.getStreamConfig();
        if (streamConfig != null) {
            zOptBoolean = streamConfig.optBoolean(Settings.StreamAudioConfig.ENABLE_SIZE_LIMIT.toString());
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return ((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).createMapInstance(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        int iOptInt = 0;
        if (bdpAudioCrossConfig != null) {
            iOptInt = bdpAudioCrossConfig.optInt("ad_opt", 0);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        boolean z = false;
        if (bdpAudioCrossConfig != null && bdpAudioCrossConfig.optInt("background_audio_manager_opt", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        boolean z = false;
        if (bdpAudioCrossConfig != null && bdpAudioCrossConfig.optInt("cross_talk_opt", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        int iOptInt = 3000;
        if (bdpAudioCrossConfig != null) {
            iOptInt = bdpAudioCrossConfig.optInt("detect_delay_time", 3000);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        int iOptInt = 0;
        if (bdpAudioCrossConfig != null) {
            iOptInt = bdpAudioCrossConfig.optInt("live_room_opt", 0);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject shareChannelConfig = ShareExperimentHelper.INSTANCE.getShareChannelConfig();
        if (shareChannelConfig != null) {
            return shareChannelConfig.optJSONObject("block_category");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject shareChannelConfig = ShareExperimentHelper.INSTANCE.getShareChannelConfig();
        if (shareChannelConfig != null) {
            return shareChannelConfig.optJSONObject("block_appids");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return JsonUtils.Companion.jsonArray2List(ComponentConfig.Companion.getIgnoreRepeatedlyCreateRtc().optJSONArray("app_list_to_ignore"), true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return ComponentConfig.Companion.getBdpComponentConfig().optJSONObject(Settings.BdpComponentConfig.DIGTYPE.toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.DISABLE_COMPONENT_API_OPTIMIZE.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_VALUE_CHANGE_DEBOUNCE.toString(), true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getIgnoreRepeatedlyCreateRtc().optBoolean("enable"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject jSONObjectOptJSONObject = ComponentConfig.Companion.getBdpComponentConfig().optJSONObject(Settings.BdpComponentConfig.IGNORE_REPEATEDLY_CREATE_RTC.toString());
        if (jSONObjectOptJSONObject == null) {
            return new JSONObject();
        }
        return jSONObjectOptJSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.IGNORE_TEXTAREA_OFFSET_WITHOUT_KEYBOARD.toString(), true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.MEDIA_PLAYBACK_REQUIRES_USER_GESTURE.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ROLLBACK_BG_AUDIO_FIX.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ROLLBACK_VIDEO_BIND_SURFACE_FIX.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ROLLBACK_VIDEO_SEEK_FIX.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ROLLBACK_VIDEO_STUCK_FIX.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ROLLBACK_VIDEO_SURFACE_FIX.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.audio")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        NowCameraAndroidSettings nowCameraAndroidSettings = NowCameraAndroidSettings.LIZ;
        C1770770w4W c1770770w4W = (C1770770w4W) settingsManager.getValueSafely("familiar_now_camera_android_config", C1770770w4W.class, null);
        if (c1770770w4W == null) {
            return new C1770770w4W();
        }
        return c1770770w4W;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ROLLBACK_VIDEO_SWITCH_SURFACE_FIX.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.USING_TRANSLATION_TO_MOVE.toString(), true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_VIDEO_ASYNC.toString(), true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_VIDEO_SEEK_DIRTY_REPORT_BUGFIX.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return Boolean.valueOf(ComponentConfig.Companion.getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_VIDEO_STATE_BUGFIX.toString(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.camera")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Looper looper = HandlerThreadUtil.getDefaultHandlerThread().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getDefaultHandlerThread().looper");
        BdpHandler bdpHandler = new BdpHandler(looper);
        QmiHandler.setName2(bdpHandler, "LaunchTaskOptimizer$handler$2_invoke");
        return bdpHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean zOptBoolean;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_tma_download_lib");
        if (settings != null) {
            zOptBoolean = settings.optBoolean("use_downloader");
        } else {
            zOptBoolean = true;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("web_component_referer_policy_ab");
        if (settingJson == null || (strOptString = settingJson.optString("policy")) == null) {
            return "no-referrer";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(Settings.InnerReferrerPolicy.IMAGE_CUSTOM_REFERRER_POLICY.toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Lazy<JSONObject> lazy = RefererPolicy.LJIIIIZZ;
        return RefererPolicy.LJIIIIZZ.getValue().optJSONObject(Settings.InnerReferrerPolicy.IMAGE_CUSTOM_REFERRER_POLICY.toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.clipboard")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        ABManager aBManager = ABManager.getInstance();
        ThreadChatConfig threadChatConfig = ImSdkThreadChatConfigExperiment.DEFAULT;
        ThreadChatConfig threadChatConfig2 = (ThreadChatConfig) aBManager.getValueSafely(true, "im_sdk_thread_chat_configs", 31744, ThreadChatConfig.class, threadChatConfig);
        if (threadChatConfig2 != null) {
            return threadChatConfig2;
        }
        return threadChatConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.device")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Looper looper = HandlerThreadUtil.getDefaultHandlerThread().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getDefaultHandlerThread().looper");
        BdpHandler bdpHandler = new BdpHandler(looper);
        QmiHandler.setName2(bdpHandler, "LaunchTaskOptimizer$handler$2_invoke");
        return bdpHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.installer")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.location")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
        if (c1787420wVNLIZJ == null || (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) == null) {
            return null;
        }
        return (ILASDKByteBenchConfig) interfaceC1778310wGgLIZ.LIZLLL(ILASDKByteBenchConfig.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String strOptString;
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.media")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new FakeDualCameraConfig(FakeDualCameraConfigKt.LIZ(), 1080, 1080, 1500, 2560);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        InterfaceC1778310wGg interfaceC1778310wGg;
        EditSlideEffectDowngradeCategory editSlideEffectDowngradeCategory;
        if (!((Boolean) DowngradeForEffectSlideSlip.LIZ.getValue()).booleanValue() || (interfaceC1778310wGg = (InterfaceC1778310wGg) SlideEffectDowngradeCategory.LIZ.getValue()) == null || (editSlideEffectDowngradeCategory = (EditSlideEffectDowngradeCategory) interfaceC1778310wGg.LIZLLL(EditSlideEffectDowngradeCategory.class)) == null) {
            return null;
        }
        return editSlideEffectDowngradeCategory.downgradeCategory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        InterfaceC1778310wGg interfaceC1778310wGg;
        RecordSlideEffectDowngradeCategory recordSlideEffectDowngradeCategory;
        if (!((Boolean) DowngradeForEffectSlideSlip.LIZ.getValue()).booleanValue() || (interfaceC1778310wGg = (InterfaceC1778310wGg) SlideEffectDowngradeCategory.LIZ.getValue()) == null || (recordSlideEffectDowngradeCategory = (RecordSlideEffectDowngradeCategory) interfaceC1778310wGg.LIZLLL(RecordSlideEffectDowngradeCategory.class)) == null) {
            return null;
        }
        return recordSlideEffectDowngradeCategory.downgradeCategory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Lazy lazy = BlurTransformExperiment.LIZIZ;
        int iLIZ = ((C1776610wDw) lazy.getValue()).LIZ();
        boolean z = false;
        if (1 <= iLIZ && iLIZ < 26 && ((C1776610wDw) lazy.getValue()).LIZJ() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        C1791140wbN c1791140wbN = InterfaceC1791130wbM.LIZ;
        String domain = PzDomainName.FeedInteraction.getValue();
        C1791150wbO c1791150wbO = new C1791150wbO();
        c1791150wbO.LIZ = true;
        c1791150wbO.LIZIZ = true;
        C1790900waz c1790900waz = new C1790900waz(c1791150wbO.LIZ, c1791150wbO.LIZIZ);
        c1791140wbN.getClass();
        Intrinsics.checkNotNullParameter(domain, "domain");
        return C2254751D6w.LIZIZ.LJIIIZ(domain, c1790900waz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"bdzstd", "helios_bm", "delta", "alog", "bytehook", "monitorcollector-lib", "quick", "lynx", "v8_libfull.cr", "lynxdevtool", "quick", "napi", "worker", "debugrouter", "wasm", "lynx_v8_bridge", "warlock-fbjni", "flipper2", "isecgm", "livestrategy", "Encryptor"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String settingsString = BdpInMpPreloadAB.INSTANCE.getSettingsString(BdpInMpPreloadAB.key);
        int iOptInt = 0;
        if (settingsString != null) {
            try {
                iOptInt = new JSONObject(settingsString).optInt("dayUsed", 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.ex.BdpInMpPreloadAB$boxMiniAppDayUsed$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String settingsString = BdpInMpPreloadAB.INSTANCE.getSettingsString(BdpInMpPreloadAB.key);
        String strOptString = "";
        if (settingsString != null) {
            try {
                strOptString = new JSONObject(settingsString).optString("boxMiniAppId", "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.ex.BdpInMpPreloadAB$boxMiniAppId$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(strOptString);
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String settingsString = BdpInMpPreloadAB.INSTANCE.getSettingsString(BdpInMpPreloadAB.key);
        boolean zOptBoolean = false;
        if (settingsString != null) {
            try {
                zOptBoolean = new JSONObject(settingsString).optBoolean("enable", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.ex.BdpInMpPreloadAB$isEnable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String value = PzDomainName.HomePage.getValue();
        Boolean bool = Boolean.TRUE;
        return MapsKt__MapsKt.mapOf(TuplesKt.to(value, bool), TuplesKt.to(PzDomainName.FeedInteraction.getValue(), Boolean.FALSE), TuplesKt.to(PzDomainName.PopView.getValue(), bool));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        List<String> listLIZLLL;
        boolean z = false;
        if (PizzaDBJournalCacheConfigAB.LIZ().LJ() && (listLIZLLL = PizzaDBJournalCacheConfigAB.LIZ().LIZLLL()) != null && !listLIZLLL.isEmpty()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        if (C1771950w6Q.LJIIJJI > 0) {
            C1771900w6L.LIZIZ("rd_now_close_camera", C029P.LIZ(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - C1771950w6Q.LJIIJJI))));
            C1771950w6Q.LJIIJJI = 0L;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Keva keva = C1770870w4g.LIZ;
        C1770870w4g.LIZIZ = NowCameraRatio.Companion.of(C1770870w4g.LIZ.getInt("now_camera_last_ratio", NowCameraRatio.One2One.getCode()));
        return new MutableLiveData(new Pair(C1770870w4g.LIZIZ, Boolean.FALSE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        return new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9980535C"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#733E6078"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#732B4F71"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7317274D"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#6B5047B2"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9970B5CC")};
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String[] strArr = ManualCleanDiskDirsRemoteConfigPath.LIZ;
        String[] strArr2 = (String[]) ManualCleanDiskDirsRemoteConfigPath.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList(strArr2.length);
        for (String str : strArr2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1FEY.LIZ);
            sb.append(str);
            arrayList.add(StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        if (bdpAudioCrossConfig != null && (jSONArrayOptJSONArray = bdpAudioCrossConfig.optJSONArray("ad_opt_block_mpids")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayOptJSONArray.get(i).toString());
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        if (bdpAudioCrossConfig != null && (jSONArrayOptJSONArray = bdpAudioCrossConfig.optJSONArray("components_deal_black_list_mp_id")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayOptJSONArray.get(i).toString());
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        if (bdpAudioCrossConfig != null && (jSONArrayOptJSONArray = bdpAudioCrossConfig.optJSONArray("components_deal_enbale")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayOptJSONArray.get(i).toString());
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        if (bdpAudioCrossConfig != null && (jSONArrayOptJSONArray = bdpAudioCrossConfig.optJSONArray("components_upload_enable")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayOptJSONArray.get(i).toString());
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        JSONObject bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE.getBdpAudioCrossConfig();
        if (bdpAudioCrossConfig != null && (jSONArrayOptJSONArray = bdpAudioCrossConfig.optJSONArray("cross_reason_deal_enable")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayOptJSONArray.get(i).toString());
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean z;
        long jOptLong = ComponentConfig.Companion.getBdpComponentConfig().optLong(Settings.BdpComponentConfig.LIBVERSION.toString());
        if (jOptLong > 0 && MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt() >= jOptLong) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) throws JSONException {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_pad_config");
        if (settings != null) {
            long jOptLong = settings.optLong("libVersion");
            boolean z = true;
            if (jOptLong <= 0) {
                settings.put("libEnable", true);
                return settings;
            }
            if (MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt() < jOptLong) {
                z = false;
            }
            settings.put("libEnable", z);
            return settings;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONObject value = RefererPolicy.LJIIJ.getValue();
        if (value != null) {
            String string = Settings.InnerReferrerPolicy.ALLOW_LIST.toString();
            Intrinsics.checkNotNullExpressionValue(string, "ALLOW_LIST.toString()");
            List<String> listOptListString = MiniAppSettingsHelper.optListString(value, string);
            if (listOptListString != null) {
                return listOptListString;
            }
        }
        JSONObject value2 = RefererPolicy.LJIIIZ.getValue();
        if (value2 != null) {
            String string2 = Settings.InnerReferrerPolicy.ALLOW_LIST.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "ALLOW_LIST.toString()");
            List<String> listOptListString2 = MiniAppSettingsHelper.optListString(value2, string2);
            if (listOptListString2 != null) {
                return listOptListString2;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean zOptBoolean;
        JSONObject value = RefererPolicy.LJIIJ.getValue();
        if (value != null) {
            zOptBoolean = value.optBoolean(Settings.InnerReferrerPolicy.ENABLE.toString());
        } else {
            JSONObject value2 = RefererPolicy.LJIIIZ.getValue();
            if (value2 != null) {
                zOptBoolean = value2.optBoolean(Settings.InnerReferrerPolicy.ENABLE.toString());
            } else {
                zOptBoolean = false;
            }
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String scanDeviceInfoConfig;
        Object c1867640yal;
        ILASDKByteBenchConfig iLASDKByteBenchConfig = (ILASDKByteBenchConfig) ILASDKConfigHelper.LIZ.getValue();
        if (iLASDKByteBenchConfig == null || (scanDeviceInfoConfig = iLASDKByteBenchConfig.getScanDeviceInfoConfig()) == null) {
            scanDeviceInfoConfig = "{}";
        }
        try {
            c1867640yal = CukaieManifest.LJ().fromJson(scanDeviceInfoConfig, C1867640yal.class);
            if (c1867640yal == null) {
                c1867640yal = new C1867640yal();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ila.ILASDKConfigHelper$scanDeviceInfoModel$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1776240wDL.LIZJ.LJII(th);
            c1867640yal = new C1867640yal();
        }
        return (C1867640yal) c1867640yal;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        StringBuilder sb = new StringBuilder("enter background, pause publish.");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("wait_count: ");
        MomentPublishSerialQueue momentPublishSerialQueue = MomentPublishManager.LIZIZ;
        sb2.append(momentPublishSerialQueue.LIZJ.size());
        sb2.append(", ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("running_count: ");
        sb3.append(((ArrayList) momentPublishSerialQueue.LIZLLL).size());
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1771850w6G.LJIIIIZZ(string);
        if (!momentPublishSerialQueue.LJ) {
            C1771850w6G.LJIIIIZZ("pause queue");
            momentPublishSerialQueue.LJ = true;
            Iterator it = ((ArrayList) momentPublishSerialQueue.LIZLLL).iterator();
            while (it.hasNext()) {
                C1773360w8h c1773360w8h = (C1773360w8h) it.next();
                c1773360w8h.LJ("publish task pause");
                c1773360w8h.LIZLLL = true;
                c1773360w8h.LJ = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        try {
            IABParcelWrapperService.LIZ.getClass();
            IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
            DoubleColorBallAnimExperiment.LIZ.getClass();
            DoubleColorBallAnimExpConfig doubleColorBallAnimExpConfig = DoubleColorBallAnimExperiment.LIZIZ;
            DoubleColorBallAnimExpConfig doubleColorBallAnimExpConfig2 = (DoubleColorBallAnimExpConfig) iABParcelWrapperServiceLIZ.LIZIZ(false, DoubleColorBallAnimExperiment.class, DoubleColorBallAnimExpConfig.class, doubleColorBallAnimExpConfig);
            if (doubleColorBallAnimExpConfig2 == null) {
                doubleColorBallAnimExpConfig2 = (DoubleColorBallAnimExpConfig) ABManager.getInstance().getValueSafely(true, "dux_double_color_ball_new_style_v2", 31744, DoubleColorBallAnimExpConfig.class, doubleColorBallAnimExpConfig);
                if (doubleColorBallAnimExpConfig2 == null) {
                    return doubleColorBallAnimExpConfig;
                }
            }
            return doubleColorBallAnimExpConfig2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ex.DoubleColorBallAnimExperiment$expConfig$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            DoubleColorBallAnimExperiment.LIZ.getClass();
            return DoubleColorBallAnimExperiment.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        C1788530wXA c1788530wXA = new C1788530wXA(AppContextManager.INSTANCE.getApplicationContext());
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(c1788530wXA.LIZ, VipDatabase.class, c1788530wXA.LIZ.getDatabasePath("miniluna_vip_db").getAbsolutePath());
        Intrinsics.checkNotNullExpressionValue(builderDatabaseBuilder, "databaseBuilder(...)");
        builderDatabaseBuilder.fallbackToDestructiveMigration();
        builderDatabaseBuilder.allowMainThreadQueries();
        builderDatabaseBuilder.addCallback(VipDatabase.DefaultCallback.LIZ);
        RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        VipDatabase vipDatabase = (VipDatabase) roomDatabaseBuild;
        try {
            vipDatabase.getOpenHelper().getWritableDatabase();
            return vipDatabase;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.vip.dat1.vip5", "bu", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            return vipDatabase;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean z;
        PlayerAbDynamicOptionKeysExp.LIZ.getClass();
        List listLIZ = PlayerAbDynamicOptionKeysExp.LIZ();
        if (listLIZ != null) {
            listLIZ.size();
        }
        if (PlayerSettingCenter.getUserConfigEnableAfterColdBoot() && PlayerSettingCenter.getCcv2EnableUserconfig() && PlayerAbDynamicOptionKeysExp.LIZ() != null) {
            List listLIZ2 = PlayerAbDynamicOptionKeysExp.LIZ();
            Intrinsics.checkNotNull(listLIZ2);
            synchronized (listLIZ2) {
                List listLIZ3 = PlayerAbDynamicOptionKeysExp.LIZ();
                Intrinsics.checkNotNull(listLIZ3);
                Iterator it = listLIZ3.iterator();
                while (it.hasNext()) {
                    C1757460vj3 c1757460vj3 = (C1757460vj3) it.next();
                    PlayerAbDynamicOptionKeysExp playerAbDynamicOptionKeysExp = PlayerAbDynamicOptionKeysExp.LIZ;
                    int i = c1757460vj3.LIZ;
                    playerAbDynamicOptionKeysExp.getClass();
                    if (i < PlayerSettingCenter.getUserConfigRangeMin() || i >= PlayerSettingCenter.getUserConfigRangeMax()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && c1757460vj3.LIZJ == 1) {
                        ((ArrayList) PlayerAbDynamicOptionKeysExp.LJFF).add(c1757460vj3);
                        it.remove();
                    }
                }
            }
        }
        return PlayerAbDynamicOptionKeysExp.LJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Object objCreateFailure;
        C1771850w6G.LJII("CameraPictureQualityParameters get fakeDualCameraConfig，use bytebench config");
        CameraPictureQualityParameters cameraPictureQualityParameters = CameraPictureQualityParameters.LIZ;
        String fakeDualCameraConfig = ((InterfaceC1770910w4k) CameraPictureQualityParameters.LIZIZ.getValue()).getFakeDualCameraConfig();
        if (fakeDualCameraConfig != null) {
            Object obj = null;
            try {
                Object objFromJson = CukaieManifest.LJ().fromJson(fakeDualCameraConfig, new TypeToken<FakeDualCameraConfig>() { // from class: X.0w4j
                }.getType());
                if (!(objFromJson instanceof FakeDualCameraConfig)) {
                    objFromJson = null;
                }
                objCreateFailure = (FakeDualCameraConfig) objFromJson;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all1.t.now.cam1.ut.CameraPictureQualityParameters$fakeDualCameraConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            FakeDualCameraConfig fakeDualCameraConfig2 = (FakeDualCameraConfig) obj;
            if (fakeDualCameraConfig2 != null) {
                return fakeDualCameraConfig2;
            }
        }
        return (FakeDualCameraConfig) FakeDualCameraConfigKt.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        try {
            Gson gson = new Gson();
            JSONObject bdpComponentConfig = ComponentConfig.Companion.getBdpComponentConfig();
            if (bdpComponentConfig != null && (jSONArrayOptJSONArray = bdpComponentConfig.optJSONArray(Settings.BdpComponentConfig.ENABLE_COMPONENT_LAYOUT_FIX.toString())) != null) {
                hashSet.addAll((Collection) gson.fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<Set<? extends String>>() { // from class: com.tt.miniapp.view.webcore.ComponentConfig$Companion$enableAdLayoutFix$2$1$1
                }.getType()));
                return hashSet;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.ComponentConfig$Companion$enableAdLayoutFix$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableAdLayoutFix:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpTrustUITextConfigHelper", StringBuilderCache.release(sb));
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        boolean zCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated;
        Context applicationContext = C1621630sBy.LJI().getApplicationContext();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            TokenCert tokenCert = AudioRecordHelper.LIZ;
            Intrinsics.checkNotNull(applicationContext);
            try {
                zCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.sub.aud27", "gfil3dir", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                zCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated = false;
            }
            if (!zCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null)) != null) {
                if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdirs();
                }
            } else {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
            }
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            TokenCert tokenCert2 = AudioRecordHelper.LIZ;
            Intrinsics.checkNotNull(applicationContext);
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext);
            }
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) throws IllegalAccessException, InstantiationException {
        String iLASDKInitConfig;
        T tNewInstance;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ILASDKByteBenchConfig iLASDKByteBenchConfig = (ILASDKByteBenchConfig) ILASDKConfigHelper.LIZ.getValue();
            if (iLASDKByteBenchConfig == null || (iLASDKInitConfig = iLASDKByteBenchConfig.getILASDKInitConfig()) == null) {
                iLASDKInitConfig = "{}";
            }
            try {
                Object objFromJson = CukaieManifest.LJ().fromJson(iLASDKInitConfig, C1776160wDD.class);
                tNewInstance = objFromJson;
                if (objFromJson == null) {
                    tNewInstance = C1776160wDD.class.newInstance();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ila.ILASDKConfigHelper$initConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C1776240wDL.LIZJ.LJII(th);
                tNewInstance = C1776160wDD.class.newInstance();
            }
            callResult.value = tNewInstance;
        }
        return (C1776160wDD) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        Integer numValueOf = Integer.valueOf(LogSeverity.kLogDebug.swigValue());
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(numValueOf, new ILASDKLoggerImpl$logMap$2$1(c1776240wDL)), TuplesKt.to(Integer.valueOf(LogSeverity.kLogInfo.swigValue()), new ILASDKLoggerImpl$logMap$2$2(c1776240wDL)), TuplesKt.to(Integer.valueOf(LogSeverity.kLogError.swigValue()), new ILASDKLoggerImpl$logMap$2$3(c1776240wDL)), TuplesKt.to(Integer.valueOf(LogSeverity.kLogWarn.swigValue()), new ILASDKLoggerImpl$logMap$2$4(c1776240wDL)), TuplesKt.to(Integer.valueOf(LogSeverity.kLogFata.swigValue()), new ILASDKLoggerImpl$logMap$2$5(c1776240wDL)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        StringBuilder sb = new StringBuilder("enter foreground, resume publish.");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("wait_count: ");
        MomentPublishSerialQueue momentPublishSerialQueue = MomentPublishManager.LIZIZ;
        sb2.append(momentPublishSerialQueue.LIZJ.size());
        sb2.append(", ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("running_count: ");
        sb3.append(((ArrayList) momentPublishSerialQueue.LIZLLL).size());
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1771850w6G.LJIIIIZZ(string);
        if (momentPublishSerialQueue.LJ) {
            C1771850w6G.LJIIIIZZ("resume queue");
            momentPublishSerialQueue.LJ = false;
            int size = ((ArrayList) momentPublishSerialQueue.LIZLLL).size();
            if (size > 0) {
                Iterator it = ((ArrayList) momentPublishSerialQueue.LIZLLL).iterator();
                while (it.hasNext()) {
                    C1773360w8h c1773360w8h = (C1773360w8h) it.next();
                    c1773360w8h.LJ("publish task resume");
                    c1773360w8h.LIZLLL();
                }
            }
            if (size < momentPublishSerialQueue.LIZ) {
                momentPublishSerialQueue.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        C1783950wPm c1783950wPm = C1783950wPm.LIZJ;
        C1783950wPm c1783950wPm2 = C1783950wPm.LIZJ;
        if (c1783950wPm2.LIZ == 0 && !c1783950wPm2.LIZIZ) {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            int[] iArr = new int[2];
            EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0);
            if (iArr2[0] == 0) {
                c1783950wPm2.LIZIZ = true;
            }
            EGLConfig eGLConfig = eGLConfigArr[0];
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344}, 0);
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
            int[] iArr3 = new int[1];
            GLES20.glGetIntegerv(3379, iArr3, 0);
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
            EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
            EGL14.eglTerminate(eGLDisplayEglGetDisplay);
            int i = iArr3[0];
            if (i == 0) {
                c1783950wPm2.LIZIZ = true;
            }
            c1783950wPm2.LIZ = i;
        }
        int i2 = c1783950wPm2.LIZ;
        if (i2 == 0) {
            c1783950wPm2.LIZ = 2048;
        } else if (i2 > 20480) {
            c1783950wPm2.LIZ = 20480;
        }
        return Integer.valueOf(c1783950wPm2.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        ArrayList arrayList;
        String string;
        List<DynamicOptionModel> listLIZ;
        ArrayList arrayList2 = new ArrayList();
        if (PlayerSettingCenter.isEnableSettingCenterMapOpt().booleanValue()) {
            Set<String> setKeySet = PlayerSettingCenter.getNewMap().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            arrayList2.addAll(setKeySet);
        } else {
            PlayerSettingCenter.initMap();
            arrayList2.addAll(PlayerSettingCenter.getMap().keySet());
        }
        PlayerAbDynamicOptionKeysExp.LIZ.getClass();
        DynamicOptionConfig dynamicOptionConfig = (DynamicOptionConfig) PlayerAbDynamicOptionKeysExp.LIZIZ.getValue();
        if (dynamicOptionConfig != null && (listLIZ = dynamicOptionConfig.LIZ()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listLIZ) {
                if (StringUtilsKt.isNonNullOrEmpty(((DynamicOptionModel) obj).LIZJ())) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                String strLIZJ = ((DynamicOptionModel) it.next()).LIZJ();
                Intrinsics.checkNotNull(strLIZJ);
                arrayList.add(strLIZJ);
            }
        } else {
            arrayList = new ArrayList();
        }
        arrayList2.addAll(arrayList);
        JsonObject jsonObjectLIZLLL = C02EM.LJ.LIZLLL();
        if (jsonObjectLIZLLL != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                JsonElement jsonElement = jsonObjectLIZLLL.get(str);
                if (jsonElement instanceof JsonPrimitive) {
                    string = jsonElement.getAsString();
                } else if (jsonElement != null) {
                    string = jsonElement.toString();
                } else {
                    string = null;
                }
                PlayerAbDynamicOptionKeysExp.LIZ.getClass();
                if (string == null) {
                    Object value = PlayerAbDynamicOptionKeysExp.LJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((Keva) value).storeString(str, "--KEVA_EMPTY_OBJECT--");
                } else {
                    Object value2 = PlayerAbDynamicOptionKeysExp.LJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((Keva) value2).storeString(str, string);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        Boolean boolLJIIZILJ;
        String string;
        String string2;
        String string3;
        C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
        if (c1787420wVNLIZJ != null) {
            interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ();
        } else {
            interfaceC1778310wGgLIZ = null;
        }
        Bundle bundle = new Bundle();
        BTCFeature bTCFeature = BTCFeature.LJIILIIL;
        BTCFeature bTCFeature2 = BTCFeature.LJIIJJI;
        BTCFeature bTCFeature3 = BTCFeature.LJIIL;
        BTCFeature[] bTCFeatureArr = {bTCFeature, bTCFeature2, bTCFeature3};
        if (interfaceC1778310wGgLIZ != null && (boolLJIIZILJ = interfaceC1778310wGgLIZ.LJIIZILJ(bTCFeatureArr, bundle)) != null && boolLJIIZILJ.booleanValue()) {
            Pair[] pairArr = new Pair[3];
            Object obj = bundle.get(bTCFeature.LIZ);
            String str = GeckoXAdapter.INVALID_BUCKET_ID;
            if (obj == null || (string = obj.toString()) == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            pairArr[0] = TuplesKt.to("remain_memory", string);
            Object obj2 = bundle.get(bTCFeature2.LIZ);
            if (obj2 == null || (string2 = obj2.toString()) == null) {
                string2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            pairArr[1] = TuplesKt.to("temperature", string2);
            Object obj3 = bundle.get(bTCFeature3.LIZ);
            if (obj3 != null && (string3 = obj3.toString()) != null) {
                str = string3;
            }
            pairArr[2] = TuplesKt.to("battery_level", str);
            return MapsKt__MapsKt.mutableMapOf(pairArr);
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS333S0000000_35 aFLambdaS333S0000000_35) {
        String prerenderId;
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponentV1;
        String prerenderId2;
        Boolean boolValueOf;
        String errMsg;
        NativeComponentService nativeComponentService;
        TTVideoPrerender.PrerenderTask prerenderTask = TTVideoPrerender.prerenderTask;
        if (prerenderTask != null) {
            try {
                BdpAppContext bdpAppContext = prerenderTask.getContext().get();
                if (bdpAppContext != null && (nativeComponentService = (NativeComponentService) bdpAppContext.getService(NativeComponentService.class)) != null) {
                    extendOperateResultDestroyComponentV1 = nativeComponentService.destroyComponentV1(prerenderTask.getPrerenderId());
                } else {
                    extendOperateResultDestroyComponentV1 = null;
                }
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("destroyPrerenderVideoComponent, prerender id: ");
                TTVideoPrerender.PrerenderTask prerenderTask2 = TTVideoPrerender.prerenderTask;
                if (prerenderTask2 != null) {
                    prerenderId2 = prerenderTask2.getPrerenderId();
                } else {
                    prerenderId2 = null;
                }
                sb.append(prerenderId2);
                sb.append(", status: ");
                if (extendOperateResultDestroyComponentV1 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(extendOperateResultDestroyComponentV1.isSuccess());
                }
                sb.append(boolValueOf);
                sb.append(", message: ");
                if (extendOperateResultDestroyComponentV1 == null) {
                    errMsg = null;
                } else {
                    errMsg = extendOperateResultDestroyComponentV1.getErrMsg();
                }
                sb.append(errMsg);
                objArr[0] = StringBuilderCache.release(sb);
                VideoLogger.i("TTVideoPrerender", objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.pre7.TTVideoPrerender$destroyPrerenderVideoComponent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("destroyPrerenderVideoComponent error, prerender id: ");
                TTVideoPrerender.PrerenderTask prerenderTask3 = TTVideoPrerender.prerenderTask;
                if (prerenderTask3 != null) {
                    prerenderId = prerenderTask3.getPrerenderId();
                } else {
                    prerenderId = null;
                }
                sb2.append(prerenderId);
                sb2.append(", message: ");
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                sb2.append(message);
                VideoLogger.logOrThrow("TTVideoPrerender", StringBuilderCache.release(sb2));
            }
            TTVideoPrerender tTVideoPrerender = TTVideoPrerender.INSTANCE;
            TTVideoPrerender.prerenderTask = null;
        }
        return Unit.INSTANCE;
    }
}
