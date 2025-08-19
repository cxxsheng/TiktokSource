package kotlin.jvm.internal;

import X.C0H3X;
import X.C0H56;
import X.C0HFQ;
import X.C0HFU;
import X.C0HFX;
import X.C0HJY;
import X.C0I2R;
import X.C0I7A;
import X.C0I7G;
import X.C0IG7;
import X.C0VXD;
import X.C1740710vI2;
import X.C2249061Cth;
import X.C2318031Fhe;
import X.C437640Gz9;
import X.C437650GzA;
import X.C457040HpL;
import X.C459620HtV;
import X.C459630HtW;
import X.C461650Hwm;
import X.C468660IJh;
import X.C568020M9l;
import X.InterfaceC465590I7m;
import X.InterfaceC468650IJg;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import android.provider.MediaStore;
import android.provider.Settings;
import android.telephony.CellIdentityLte;
import android.telephony.CellLocation;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.aweme.account.qqauth.QQAuth;
import com.aweme.account.weiboauth.WeiboAuth;
import com.bytedance.ad.common.zaid.ZDataModel;
import com.bytedance.android.accessibilityLib_Core.config.remote.subjob.LocalFileCheckJob;
import com.bytedance.android.shopping.anchorv4.helper.shot.ECScreenshotWatcher;
import com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper;
import com.bytedance.bdp.app.interactgame.biz.device.InteractDeviceInfoServiceImpl;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySdkDao;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.LogWriter;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.dns.NetAddressUtil;
import com.bytedance.bdp.appbase.service.shortcut.MicroApkManager;
import com.bytedance.bdp.appbase.service.shortcut.ShortcutManager;
import com.bytedance.bdp.appbase.service.shortcut.ShortcutServiceImpl;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser;
import com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultVideoCursorParser;
import com.bytedance.creativex.mediaimport.repository.internal.fetcher.DefaultMaterialItemLocalFetcher;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.minigame.merge.appbase.base.utils.NetInfoUtil;
import com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager.MicroApkInstallQueue;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager.ShortcutInstallQueue;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.user.engagement.widget.add.ability.SysDialogAbility;
import com.minigame.merge.miniapp.business.device.TmgDeviceInfoServiceImpl;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.UploadReason;
import com.ss.android.ugc.aweme.album.repo.compat.VivoVideoCursorParser;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentFeedVideoComponent;
import com.ss.android.ugc.aweme.common.net.NetWorkStateReceiver;
import com.ss.android.ugc.aweme.deximage.ClassCollector;
import com.ss.android.ugc.aweme.deximage.Logger;
import com.ss.android.ugc.aweme.experiment.EcomSearchClassPreloadScatterExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FakeIconExperimentV2;
import com.ss.android.ugc.aweme.feed.fakeicon.ActionType;
import com.ss.android.ugc.aweme.feed.fakeicon.AppWidgetGuideHelper;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconEventReactorWorkStatus;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconStatusSore;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorOptExp;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MABroadcastComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MACommonAbilityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFScrollMonitorComponent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.legoImp.task.EcomSearchBoostTask;
import com.ss.android.ugc.aweme.live.LiveMultiProcessMiddleActivity;
import com.ss.android.ugc.aweme.live.LivePreviewTransparentActivity;
import com.ss.android.ugc.aweme.live.multiprocess.LiveMultiProcessChildService;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.VolumeChangeObserver;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OVolumeControlPresenter;
import com.ss.android.ugc.aweme.o.pip.floatwindow.OFloatWindow;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.EarPhoneUnplugReceiver;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment;
import com.ss.android.ugc.push.permission_dialog.systemview.MultiSystemDialogFragment;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.tt.miniapp.business.device.TmaDeviceInfoServiceImpl;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ALambdaS841S0100000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(C0HFQ c0hfq, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0hfq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(C0HJY c0hjy, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0hjy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(C461650Hwm c461650Hwm, int i) {
        super(0);
        this.$t = i;
        this.l0 = c461650Hwm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(BluetoothAdapter bluetoothAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = bluetoothAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(NetworkInfo networkInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = networkInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(WifiInfo wifiInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = wifiInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(WifiManager wifiManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = wifiManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(SubscriptionInfo subscriptionInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = subscriptionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(SubscriptionManager subscriptionManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = subscriptionManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(TelephonyManager telephonyManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = telephonyManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(CdmaCellLocation cdmaCellLocation, int i) {
        super(0);
        this.$t = i;
        this.l0 = cdmaCellLocation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(GsmCellLocation gsmCellLocation, int i) {
        super(0);
        this.$t = i;
        this.l0 = gsmCellLocation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(Window window, int i) {
        super(0);
        this.$t = i;
        this.l0 = window;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(QQAuth qQAuth, int i) {
        super(0);
        this.$t = i;
        this.l0 = qQAuth;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(WeiboAuth weiboAuth, int i) {
        super(0);
        this.$t = i;
        this.l0 = weiboAuth;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(ZDataModel zDataModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = zDataModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(LocalFileCheckJob localFileCheckJob, int i) {
        super(0);
        this.$t = i;
        this.l0 = localFileCheckJob;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(UgShortCutHelper ugShortCutHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = ugShortCutHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(IndustrySdkDao industrySdkDao, int i) {
        super(0);
        this.$t = i;
        this.l0 = industrySdkDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(MicroApkManager microApkManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = microApkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(ShortcutManager shortcutManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortcutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(ShortcutServiceImpl shortcutServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortcutServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(ConnectEvent connectEvent, int i) {
        super(0);
        this.$t = i;
        this.l0 = connectEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS841S0100000_10(AbstractMediaCursorParser abstractMediaCursorParser, AbstractMediaCursorParser<DATA> abstractMediaCursorParser2) {
        super(0);
        this.$t = abstractMediaCursorParser2;
        this.l0 = abstractMediaCursorParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(DefaultVideoCursorParser defaultVideoCursorParser, int i) {
        super(0);
        this.$t = i;
        this.l0 = defaultVideoCursorParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(DefaultMaterialItemLocalFetcher defaultMaterialItemLocalFetcher, int i) {
        super(0);
        this.$t = i;
        this.l0 = defaultMaterialItemLocalFetcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(AppMonitorProcessHelper appMonitorProcessHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = appMonitorProcessHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager microApkManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = microApkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager shortcutManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortcutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl shortcutServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortcutServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(AbstractProcessChain abstractProcessChain, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractProcessChain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(SysDialogAbility sysDialogAbility, int i) {
        super(0);
        this.$t = i;
        this.l0 = sysDialogAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(TmgDeviceInfoServiceImpl tmgDeviceInfoServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = tmgDeviceInfoServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(VivoVideoCursorParser vivoVideoCursorParser, int i) {
        super(0);
        this.$t = i;
        this.l0 = vivoVideoCursorParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(MomentFeedVideoComponent momentFeedVideoComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentFeedVideoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(ClassCollector classCollector, int i) {
        super(0);
        this.$t = i;
        this.l0 = classCollector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(FakeIconEventReactorWorkStatus fakeIconEventReactorWorkStatus, int i) {
        super(0);
        this.$t = i;
        this.l0 = fakeIconEventReactorWorkStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(FloatWinMgr floatWinMgr, int i) {
        super(0);
        this.$t = i;
        this.l0 = floatWinMgr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(MABroadcastComponent mABroadcastComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mABroadcastComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(MACommonAbilityComponent mACommonAbilityComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mACommonAbilityComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(MPFScrollMonitorComponent mPFScrollMonitorComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFScrollMonitorComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(VolumeChangeObserver volumeChangeObserver, int i) {
        super(0);
        this.$t = i;
        this.l0 = volumeChangeObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(OVolumeControlPresenter oVolumeControlPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = oVolumeControlPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(ImCameraFragment imCameraFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = imCameraFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(MultiSystemDialogFragment multiSystemDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiSystemDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(NetResponse netResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = netResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(TmaDeviceInfoServiceImpl tmaDeviceInfoServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = tmaDeviceInfoServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(RemoteDebugManager remoteDebugManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = remoteDebugManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(InputStream inputStream, int i) {
        super(0);
        this.$t = i;
        this.l0 = inputStream;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(InetAddress inetAddress, int i) {
        super(0);
        this.$t = i;
        this.l0 = inetAddress;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(NetworkInterface networkInterface, int i) {
        super(0);
        this.$t = i;
        this.l0 = networkInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS841S0100000_10(AtomicReference atomicReference, AtomicReference<Object> atomicReference2) {
        super(0);
        this.$t = atomicReference2;
        this.l0 = atomicReference;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$getAddressUnsafe$1_-480347233_android_bluetooth_BluetoothAdapter_getAddress$0, reason: not valid java name */
    public static String m3151x38868a76(BluetoothAdapter bluetoothAdapter) {
        if (HeliosOptimize.shouldSkip(100015, bluetoothAdapter)) {
            return bluetoothAdapter.getAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100015, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.getAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-480347233);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100015, "android/bluetooth/BluetoothAdapter", "getAddress", bluetoothAdapter, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100015, "android/bluetooth/BluetoothAdapter", "getAddress", bluetoothAdapter, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String address = bluetoothAdapter.getAddress();
        heliosApiHook.postInvoke(100015, "android/bluetooth/BluetoothAdapter", "getAddress", bluetoothAdapter, objArr, address, extraInfo, true);
        return address;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startDiscoveryUnsafe$1_-352858243_android_bluetooth_BluetoothAdapter_startDiscovery$1, reason: not valid java name */
    public static boolean m3152xdb527cf5(BluetoothAdapter bluetoothAdapter) {
        if (HeliosOptimize.shouldSkip(100018, bluetoothAdapter)) {
            return bluetoothAdapter.startDiscovery();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100018, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.startDiscovery();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(-352858243);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100018, "android/bluetooth/BluetoothAdapter", "startDiscovery", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.startDiscovery();
    }

    public static String com_bytedance_bpea_entry_api_device_info_InetAddressEntry$Companion$getHostAddressUnsafe$1_1706819113_java_net_InetAddress_getHostAddress$2(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1706819113);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_NetworkInfoEntry$Companion$getExtraInfoUnsafe$1_-1465283881_android_net_NetworkInfo_getExtraInfo$3, reason: not valid java name */
    public static String m3153x625402b3(NetworkInfo networkInfo) {
        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
            return networkInfo.getExtraInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
            return networkInfo.getExtraInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1465283881);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String extraInfo2 = networkInfo.getExtraInfo();
        heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, extraInfo2, extraInfo, true);
        return extraInfo2;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_NetworkInterfaceEntry$Companion$getHardwareAddressUnsafe$1_-310423413_java_net_NetworkInterface_getHardwareAddress$4, reason: not valid java name */
    public static byte[] m3154xe0b22dd0(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(101701, networkInterface)) {
            return networkInterface.getHardwareAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101701, networkInterface, objArr)) {
            return networkInterface.getHardwareAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(-310423413);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101701, "java/net/NetworkInterface", "getHardwareAddress", networkInterface, objArr, "byte[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (byte[]) resultPreInvoke.getReturnValue() : networkInterface.getHardwareAddress();
    }

    public static String com_bytedance_bpea_entry_api_device_info_SettingsEntry$Companion$getAndroidIdUnsafe$1_530962116_android_provider_Settings$System_getString$5(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102003, Settings.System.class)) {
            return Settings.System.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102003, Settings.System.class, objArr)) {
            return Settings.System.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(530962116);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.System.getString(contentResolver, str);
        heliosApiHook.postInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, string, extraInfo, true);
        return string;
    }

    public static String com_bytedance_bpea_entry_api_device_info_SettingsEntry$Companion$getOAIDUnsafe$1_983390239_android_provider_Settings$Global_getString$6(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(983390239);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, str);
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getActiveSubscriptionInfoCountUnsafe$1_-1037522008_android_telephony_SubscriptionManager_getActiveSubscriptionInfoCount$7, reason: not valid java name */
    public static int m3155x1744e914(SubscriptionManager subscriptionManager) {
        if (HeliosOptimize.shouldSkip(102006, subscriptionManager)) {
            return subscriptionManager.getActiveSubscriptionInfoCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102006, subscriptionManager, objArr)) {
            return subscriptionManager.getActiveSubscriptionInfoCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1037522008);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102006, "android/telephony/SubscriptionManager", "getActiveSubscriptionInfoCount", subscriptionManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : subscriptionManager.getActiveSubscriptionInfoCount();
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getActiveSubscriptionInfoListUnsafe$1_-707925899_android_telephony_SubscriptionManager_getActiveSubscriptionInfoList$8, reason: not valid java name */
    public static List m3156x5c251e25(SubscriptionManager subscriptionManager) {
        if (HeliosOptimize.shouldSkip(102008, subscriptionManager)) {
            return subscriptionManager.getActiveSubscriptionInfoList();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102008, subscriptionManager, objArr)) {
            return subscriptionManager.getActiveSubscriptionInfoList();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-707925899);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102008, "android/telephony/SubscriptionManager", "getActiveSubscriptionInfoList", subscriptionManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : subscriptionManager.getActiveSubscriptionInfoList();
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getAllCellInfoUnsafe$1_-1680909564_android_telephony_TelephonyManager_getAllCellInfo$9, reason: not valid java name */
    public static List m3157x56d014a(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(100909, telephonyManager)) {
            return telephonyManager.getAllCellInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100909, telephonyManager, objArr)) {
            return telephonyManager.getAllCellInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-1680909564);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100909, "android/telephony/TelephonyManager", "getAllCellInfo", telephonyManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : telephonyManager.getAllCellInfo();
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getBaseStationIdUnsafe$1_-1021075097_android_telephony_cdma_CdmaCellLocation_getBaseStationId$10, reason: not valid java name */
    public static int m3158xa559fb1f(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100901, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100901, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1021075097);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100901, "android/telephony/cdma/CdmaCellLocation", "getBaseStationId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getBaseStationId();
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getBaseStationLatitudeUnsafe$1_-2023864072_android_telephony_cdma_CdmaCellLocation_getBaseStationLatitude$11, reason: not valid java name */
    public static int m3159xbe1fe5b6(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100902, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationLatitude();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100902, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationLatitude();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-2023864072);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int baseStationLatitude = cdmaCellLocation.getBaseStationLatitude();
        heliosApiHook.postInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, Integer.valueOf(baseStationLatitude), extraInfo, true);
        return baseStationLatitude;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getBaseStationLongitudeUnsafe$1_-52511063_android_telephony_cdma_CdmaCellLocation_getBaseStationLongitude$12, reason: not valid java name */
    public static int m3160xceea9546(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100903, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationLongitude();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100903, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationLongitude();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-52511063);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int baseStationLongitude = cdmaCellLocation.getBaseStationLongitude();
        heliosApiHook.postInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, Integer.valueOf(baseStationLongitude), extraInfo, true);
        return baseStationLongitude;
    }

    public static CellLocation com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getCellLocationUnsafe$1_1403410254_android_telephony_TelephonyManager_getCellLocation$13(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(100900, telephonyManager)) {
            return telephonyManager.getCellLocation();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100900, telephonyManager, objArr)) {
            return telephonyManager.getCellLocation();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/telephony/CellLocation;");
        extraInfo.setHashTokenValue(1403410254);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100900, "android/telephony/TelephonyManager", "getCellLocation", telephonyManager, objArr, "android.telephony.CellLocation", extraInfo);
        return resultPreInvoke.isIntercept() ? (CellLocation) resultPreInvoke.getReturnValue() : telephonyManager.getCellLocation();
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getCidUnsafe$1_-812219385_android_telephony_gsm_GsmCellLocation_getCid$14, reason: not valid java name */
    public static int m3161x2692c38e(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation)) {
            return gsmCellLocation.getCid();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation, objArr)) {
            return gsmCellLocation.getCid();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-812219385);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100906, "android/telephony/gsm/GsmCellLocation", "getCid", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getCid();
    }

    public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getDeviceSoftwareVersionUnsafe$1_585109287_android_telephony_TelephonyManager_getDeviceSoftwareVersion$15(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102015, telephonyManager)) {
            return telephonyManager.getDeviceSoftwareVersion();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102015, telephonyManager, objArr)) {
            return telephonyManager.getDeviceSoftwareVersion();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(585109287);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102015, "android/telephony/TelephonyManager", "getDeviceSoftwareVersion", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getDeviceSoftwareVersion();
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getLacUnsafe$1_-720317225_android_telephony_gsm_GsmCellLocation_getLac$16, reason: not valid java name */
    public static int m3162x684504b2(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation)) {
            return gsmCellLocation.getLac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation, objArr)) {
            return gsmCellLocation.getLac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-720317225);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100907, "android/telephony/gsm/GsmCellLocation", "getLac", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getLac();
    }

    public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getLine1NumberUnsafe$1_305836050_android_telephony_TelephonyManager_getLine1Number$17(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102000, telephonyManager)) {
            return telephonyManager.getLine1Number();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102000, telephonyManager, objArr)) {
            return telephonyManager.getLine1Number();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(305836050);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102000, "android/telephony/TelephonyManager", "getLine1Number", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102000, "android/telephony/TelephonyManager", "getLine1Number", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String line1Number = telephonyManager.getLine1Number();
        heliosApiHook.postInvoke(102000, "android/telephony/TelephonyManager", "getLine1Number", telephonyManager, objArr, line1Number, extraInfo, true);
        return line1Number;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getNetworkCountryIsoUnsafe$1_-1234068983_android_telephony_TelephonyManager_getNetworkCountryIso$18, reason: not valid java name */
    public static String m3163x2514dd28(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102022, telephonyManager)) {
            return telephonyManager.getNetworkCountryIso();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102022, telephonyManager, objArr)) {
            return telephonyManager.getNetworkCountryIso();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1234068983);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102022, "android/telephony/TelephonyManager", "getNetworkCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getNetworkCountryIso();
    }

    public static int com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getNetworkIdUnsafe$1_1114828722_android_telephony_cdma_CdmaCellLocation_getNetworkId$19(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100905, cdmaCellLocation)) {
            return cdmaCellLocation.getNetworkId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100905, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getNetworkId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1114828722);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100905, "android/telephony/cdma/CdmaCellLocation", "getNetworkId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getNetworkId();
    }

    public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getNetworkOperatorNameUnsafe$1_756956489_android_telephony_TelephonyManager_getNetworkOperatorName$20(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102047, telephonyManager)) {
            return telephonyManager.getNetworkOperatorName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102047, telephonyManager, objArr)) {
            return telephonyManager.getNetworkOperatorName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(756956489);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, networkOperatorName, extraInfo, true);
        return networkOperatorName;
    }

    public static int com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getPscUnsafe$1_1439536137_android_telephony_gsm_GsmCellLocation_getPsc$21(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100908, gsmCellLocation)) {
            return gsmCellLocation.getPsc();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100908, gsmCellLocation, objArr)) {
            return gsmCellLocation.getPsc();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1439536137);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100908, "android/telephony/gsm/GsmCellLocation", "getPsc", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getPsc();
    }

    public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSimCountIsoUnsafe$1_1559183257_android_telephony_TelephonyManager_getSimCountryIso$22(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102023, telephonyManager)) {
            return telephonyManager.getSimCountryIso();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102023, telephonyManager, objArr)) {
            return telephonyManager.getSimCountryIso();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1559183257);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102023, "android/telephony/TelephonyManager", "getSimCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimCountryIso();
    }

    public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSimOperatorUnsafe$1_1102240071_android_telephony_TelephonyManager_getSimOperator$23(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102021, telephonyManager)) {
            return telephonyManager.getSimOperator();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
            return telephonyManager.getSimOperator();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1102240071);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimOperator();
    }

    public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSimSerialNumberUnsafe$1_1584060288_android_telephony_TelephonyManager_getSimSerialNumber$24(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(101400, telephonyManager)) {
            return telephonyManager.getSimSerialNumber();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101400, telephonyManager, objArr)) {
            return telephonyManager.getSimSerialNumber();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1584060288);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101400, "android/telephony/TelephonyManager", "getSimSerialNumber", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101400, "android/telephony/TelephonyManager", "getSimSerialNumber", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String simSerialNumber = telephonyManager.getSimSerialNumber();
        heliosApiHook.postInvoke(101400, "android/telephony/TelephonyManager", "getSimSerialNumber", telephonyManager, objArr, simSerialNumber, extraInfo, true);
        return simSerialNumber;
    }

    public static int com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSystemIdUnsafe$1_1674465159_android_telephony_cdma_CdmaCellLocation_getSystemId$25(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100904, cdmaCellLocation)) {
            return cdmaCellLocation.getSystemId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100904, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getSystemId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1674465159);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100904, "android/telephony/cdma/CdmaCellLocation", "getSystemId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getSystemId();
    }

    public static int com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getTacUnsafe$1_2083941087_android_telephony_CellIdentityLte_getTac$26(CellIdentityLte cellIdentityLte) {
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte)) {
            return cellIdentityLte.getTac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte, objArr)) {
            return cellIdentityLte.getTac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(2083941087);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int tac = cellIdentityLte.getTac();
        heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, Integer.valueOf(tac), extraInfo, true);
        return tac;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_WifiInfoEntry$Companion$getBSSIDUnsafe$1_-2124445193_android_net_wifi_WifiInfo_getBSSID$27, reason: not valid java name */
    public static String m3164x1ea3daa8(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101100, wifiInfo)) {
            return wifiInfo.getBSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101100, wifiInfo, objArr)) {
            return wifiInfo.getBSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2124445193);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String bssid = wifiInfo.getBSSID();
        heliosApiHook.postInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, bssid, extraInfo, true);
        return bssid;
    }

    public static int com_bytedance_bpea_entry_api_device_info_WifiInfoEntry$Companion$getIpAddressUnsafe$1_1247241092_android_net_wifi_WifiInfo_getIpAddress$28(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(102304, wifiInfo)) {
            return wifiInfo.getIpAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102304, wifiInfo, objArr)) {
            return wifiInfo.getIpAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1247241092);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102304, "android/net/wifi/WifiInfo", "getIpAddress", wifiInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102304, "android/net/wifi/WifiInfo", "getIpAddress", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int ipAddress = wifiInfo.getIpAddress();
        heliosApiHook.postInvoke(102304, "android/net/wifi/WifiInfo", "getIpAddress", wifiInfo, objArr, Integer.valueOf(ipAddress), extraInfo, true);
        return ipAddress;
    }

    public static String com_bytedance_bpea_entry_api_device_info_WifiInfoEntry$Companion$getMacAddressUnsafe$1_1123329847_android_net_wifi_WifiInfo_getMacAddress$29(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101700, wifiInfo)) {
            return wifiInfo.getMacAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101700, wifiInfo, objArr)) {
            return wifiInfo.getMacAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1123329847);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101700, "android/net/wifi/WifiInfo", "getMacAddress", wifiInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101700, "android/net/wifi/WifiInfo", "getMacAddress", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String macAddress = wifiInfo.getMacAddress();
        heliosApiHook.postInvoke(101700, "android/net/wifi/WifiInfo", "getMacAddress", wifiInfo, objArr, macAddress, extraInfo, true);
        return macAddress;
    }

    public static List com_bytedance_bpea_entry_api_device_info_WifiManagerEntry$Companion$getConfiguredNetworksUnsafe$1_187619841_android_net_wifi_WifiManager_getConfiguredNetworks$30(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(101001, wifiManager)) {
            return wifiManager.getConfiguredNetworks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101001, wifiManager, objArr)) {
            return wifiManager.getConfiguredNetworks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(187619841);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101001, "android/net/wifi/WifiManager", "getConfiguredNetworks", wifiManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : wifiManager.getConfiguredNetworks();
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_WifiManagerEntry$Companion$getScanResultsUnsafe$1_-2039699659_android_net_wifi_WifiManager_getScanResults$31, reason: not valid java name */
    public static List m3165x4c78a36e(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102300, wifiManager)) {
            return wifiManager.getScanResults();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102300, wifiManager, objArr)) {
            return wifiManager.getScanResults();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-2039699659);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ScanResult> scanResults = wifiManager.getScanResults();
        heliosApiHook.postInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, scanResults, extraInfo, true);
        return scanResults;
    }

    public static boolean com_bytedance_bpea_entry_api_device_info_WifiManagerEntry$Companion$startScanUnsafe$1_1060555118_android_net_wifi_WifiManager_startScan$32(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102302, wifiManager)) {
            return wifiManager.startScan();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102302, wifiManager, objArr)) {
            return wifiManager.startScan();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(1060555118);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102302, "android/net/wifi/WifiManager", "startScan", wifiManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : wifiManager.startScan();
    }

    public static String com_tt_miniapp_debug_remote_RemoteDebugManager$deviceName$2_818682863_android_provider_Settings$Global_getString$33(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(818682863);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, str);
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return (QQAuth) aLambdaS841S0100000_10.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return (WeiboAuth) aLambdaS841S0100000_10.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return ((com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager) aLambdaS841S0100000_10.l0).new ShortcutInstallQueue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return new com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager(((com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl) aLambdaS841S0100000_10.l0).getContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return new com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager(((com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl) aLambdaS841S0100000_10.l0).getContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        AbstractProcessChain.Callback mCallback$minigame_basic_release = ((AbstractProcessChain) aLambdaS841S0100000_10.l0).getMCallback$minigame_basic_release();
        if (mCallback$minigame_basic_release != null) {
            mCallback$minigame_basic_release.onShowDialog();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        ((SysDialogAbility) aLambdaS841S0100000_10.l0).LJIILLIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        final FloatWinMgr floatWinMgr = (FloatWinMgr) aLambdaS841S0100000_10.l0;
        return new BroadcastReceiver() { // from class: X.0H1Y
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                Function1<? super String, Unit> function1 = floatWinMgr.LIZ.LJIILIIL;
                if (function1 != null) {
                    function1.invoke(intent.getAction());
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        AudioUtils.unregisterVolumeChangedListener(((MACommonAbilityComponent) aLambdaS841S0100000_10.l0).getActivity());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        final LiveMultiProcessMiddleActivity liveMultiProcessMiddleActivity = (LiveMultiProcessMiddleActivity) aLambdaS841S0100000_10.l0;
        return new ServiceConnection() { // from class: X.0Hv5
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(iBinder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
            }

            public final void LIZ(IBinder iBinder) throws RemoteException, IOException {
                ParcelFileDescriptor parcelFileDescriptorLJJIFFI;
                final InterfaceC460630Hv8 interfaceC460630Hv8LLJJ = AbstractBinderC460640Hv9.LLJJ(iBinder);
                if (iBinder != null) {
                    final LiveMultiProcessMiddleActivity liveMultiProcessMiddleActivity2 = liveMultiProcessMiddleActivity;
                    iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: X.0Hv4
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            LiveMultiProcessMiddleActivity liveMultiProcessMiddleActivity3 = liveMultiProcessMiddleActivity2;
                            liveMultiProcessMiddleActivity3.getClass();
                            Intent intent = new Intent();
                            intent.putExtra("multi_process_extra_scene", liveMultiProcessMiddleActivity3.a);
                            intent.putExtra("extra_start_live_multi_process_start", true);
                            intent.putExtra("extra_multi_process_middle_activity_on_create_timestamp", liveMultiProcessMiddleActivity3.e);
                            intent.putExtra("extra_multi_process_middle_activity_on_end_timestamp", System.currentTimeMillis());
                            intent.putExtra("multi_process_extra_process_id", Process.myPid());
                            if (liveMultiProcessMiddleActivity3.d) {
                                intent.putExtra("multi_process_extra_is_has_data", true);
                                liveMultiProcessMiddleActivity3.getIntent().getStringExtra("multi_process_extra_data");
                                intent.putExtra("multi_process_extra_data", liveMultiProcessMiddleActivity3.getIntent().getStringExtra("multi_process_extra_data"));
                            }
                            intent.setClass(liveMultiProcessMiddleActivity3, LivePreviewTransparentActivity.class);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(liveMultiProcessMiddleActivity3, intent);
                            liveMultiProcessMiddleActivity3.overridePendingTransition(0, 0);
                            liveMultiProcessMiddleActivity3.unbindService((ServiceConnection) liveMultiProcessMiddleActivity3.g.getValue());
                        }
                    }, 0);
                }
                if (interfaceC460630Hv8LLJJ != null) {
                    if (!liveMultiProcessMiddleActivity.d) {
                        ParcelFileDescriptor parcelFileDescriptorLJJIFFI2 = interfaceC460630Hv8LLJJ.LJJIFFI(0);
                        LiveMultiProcessChildService.Companion.getClass();
                        LiveMultiProcessChildService.parcelFileDescriptor = parcelFileDescriptorLJJIFFI2;
                    }
                    final LiveMultiProcessMiddleActivity liveMultiProcessMiddleActivity3 = liveMultiProcessMiddleActivity;
                    if (liveMultiProcessMiddleActivity3.c && (parcelFileDescriptorLJJIFFI = interfaceC460630Hv8LLJJ.LJJIFFI(1)) != null) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorLJJIFFI.getFileDescriptor());
                            byte[] bArr = new byte[4];
                            fileInputStream.read(bArr);
                            int i = ByteBuffer.wrap(bArr).getInt();
                            byte[] bArr2 = new byte[i];
                            fileInputStream.read(bArr2);
                            fileInputStream.close();
                            parcelFileDescriptorLJJIFFI.close();
                            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr2, 0, i);
                            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                                ((Handler) liveMultiProcessMiddleActivity3.f.getValue()).post(new Runnable() { // from class: X.0Hv6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ImageView imageView = (ImageView) liveMultiProcessMiddleActivity3.findViewById(R.id.o8z);
                                        if (imageView != null) {
                                            imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                                        }
                                    }
                                });
                            }
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveMultiProcessMiddleActivity", "convertParcelToBitmap", "java/io/IOException", ProfileManager.VERSION);
                            e.getMessage();
                        }
                    }
                    Handler handler = (Handler) liveMultiProcessMiddleActivity.f.getValue();
                    final LiveMultiProcessMiddleActivity liveMultiProcessMiddleActivity4 = liveMultiProcessMiddleActivity;
                    handler.post(new Runnable() { // from class: X.0Hv7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!liveMultiProcessMiddleActivity4.b) {
                                interfaceC460630Hv8LLJJ.LJJJ();
                            }
                        }
                    });
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        final OFloatWindow oFloatWindow = (OFloatWindow) aLambdaS841S0100000_10.l0;
        return new BroadcastReceiver() { // from class: X.0H0b
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                Function1<? super String, Unit> function1 = oFloatWindow.LIZ.LJIIL;
                if (function1 != null) {
                    function1.invoke(intent.getAction());
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        final C0HJY c0hjy = (C0HJY) aLambdaS841S0100000_10.l0;
        return new BroadcastReceiver() { // from class: X.0H0p
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.SCREEN_OFF")) {
                    c0hjy.c.LIZIZ();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Dialog dialog = ((MultiSystemDialogFragment) aLambdaS841S0100000_10.l0).getDialog();
        if (dialog != null) {
            dialog.cancel();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return NetAddressUtil.isInLocalNetwork(((RemoteDebugManager) aLambdaS841S0100000_10.l0).getIDEIp());
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        ((UgShortCutHelper) aLambdaS841S0100000_10.l0).LIZ = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return new C457040HpL((MicroApkManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return new C0HFU((ShortcutManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return new MicroApkManager(((ShortcutServiceImpl) aLambdaS841S0100000_10.l0).getContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return new ShortcutManager(((ShortcutServiceImpl) aLambdaS841S0100000_10.l0).getContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        C0HFX c0hfx = ((C0HFQ) aLambdaS841S0100000_10.l0).LJFF;
        if (c0hfx != null) {
            c0hfx.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return m3151x38868a76((BluetoothAdapter) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Boolean.valueOf(m3152xdb527cf5((BluetoothAdapter) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_InetAddressEntry$Companion$getHostAddressUnsafe$1_1706819113_java_net_InetAddress_getHostAddress$2((InetAddress) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return m3153x625402b3((NetworkInfo) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return m3154xe0b22dd0((NetworkInterface) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_SettingsEntry$Companion$getAndroidIdUnsafe$1_530962116_android_provider_Settings$System_getString$5(((Context) aLambdaS841S0100000_10.l0).getContentResolver(), "android_id");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_SettingsEntry$Companion$getOAIDUnsafe$1_983390239_android_provider_Settings$Global_getString$6(((Context) aLambdaS841S0100000_10.l0).getContentResolver(), "pps_oaid");
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(((Context) aLambdaS841S0100000_10.l0).getContentResolver(), "android_id");
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId((SubscriptionInfo) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(m3155x1744e914((SubscriptionManager) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return m3156x5c251e25((SubscriptionManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return m3157x56d014a((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(m3158xa559fb1f((CdmaCellLocation) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(m3159xbe1fe5b6((CdmaCellLocation) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(m3160xceea9546((CdmaCellLocation) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getCellLocationUnsafe$1_1403410254_android_telephony_TelephonyManager_getCellLocation$13((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(m3161x2692c38e((GsmCellLocation) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getDataNetworkType((TelephonyManager) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDeviceId_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getDeviceId((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getDeviceSoftwareVersionUnsafe$1_585109287_android_telephony_TelephonyManager_getDeviceSoftwareVersion$15((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return ((TelephonyManager) aLambdaS841S0100000_10.l0).getGroupIdLevel1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(m3162x684504b2((GsmCellLocation) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        ((LocalFileCheckJob) aLambdaS841S0100000_10.l0).getClass();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("AccessibilityLibRepo", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getLine1NumberUnsafe$1_305836050_android_telephony_TelephonyManager_getLine1Number$17((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        String networkCountryIso = m3163x2514dd28((TelephonyManager) aLambdaS841S0100000_10.l0);
        Intrinsics.checkExpressionValueIsNotNull(networkCountryIso, "networkCountryIso");
        return networkCountryIso;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getNetworkIdUnsafe$1_1114828722_android_telephony_cdma_CdmaCellLocation_getNetworkId$19((CdmaCellLocation) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        String networkOperatorName = com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getNetworkOperatorNameUnsafe$1_756956489_android_telephony_TelephonyManager_getNetworkOperatorName$20((TelephonyManager) aLambdaS841S0100000_10.l0);
        Intrinsics.checkExpressionValueIsNotNull(networkOperatorName, "networkOperatorName");
        return networkOperatorName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return ((TelephonyManager) aLambdaS841S0100000_10.l0).getNetworkOperator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType((TelephonyManager) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getPscUnsafe$1_1439536137_android_telephony_gsm_GsmCellLocation_getPsc$21((GsmCellLocation) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        String simCountryIso = com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSimCountIsoUnsafe$1_1559183257_android_telephony_TelephonyManager_getSimCountryIso$22((TelephonyManager) aLambdaS841S0100000_10.l0);
        Intrinsics.checkExpressionValueIsNotNull(simCountryIso, "simCountryIso");
        return simCountryIso;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSimOperatorUnsafe$1_1102240071_android_telephony_TelephonyManager_getSimOperator$23((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSimSerialNumberUnsafe$1_1584060288_android_telephony_TelephonyManager_getSimSerialNumber$24((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getSubscriberId((TelephonyManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSystemIdUnsafe$1_1674465159_android_telephony_cdma_CdmaCellLocation_getSystemId$25((CdmaCellLocation) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getTacUnsafe$1_2083941087_android_telephony_CellIdentityLte_getTac$26((CellIdentityLte) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Boolean.valueOf(((TelephonyManager) aLambdaS841S0100000_10.l0).isWorldPhone());
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return m3164x1ea3daa8((WifiInfo) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(com_bytedance_bpea_entry_api_device_info_WifiInfoEntry$Companion$getIpAddressUnsafe$1_1247241092_android_net_wifi_WifiInfo_getIpAddress$28((WifiInfo) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_WifiInfoEntry$Companion$getMacAddressUnsafe$1_1123329847_android_net_wifi_WifiInfo_getMacAddress$29((WifiInfo) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return com_bytedance_bpea_entry_api_device_info_WifiManagerEntry$Companion$getConfiguredNetworksUnsafe$1_187619841_android_net_wifi_WifiManager_getConfiguredNetworks$30((WifiManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo((WifiManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return m3165x4c78a36e((WifiManager) aLambdaS841S0100000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Boolean.valueOf(com_bytedance_bpea_entry_api_device_info_WifiManagerEntry$Companion$startScanUnsafe$1_1060555118_android_net_wifi_WifiManager_startScan$32((WifiManager) aLambdaS841S0100000_10.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        DefaultMaterialItemLocalFetcher defaultMaterialItemLocalFetcher = (DefaultMaterialItemLocalFetcher) aLambdaS841S0100000_10.l0;
        return defaultMaterialItemLocalFetcher.LIZIZ.LIZ(defaultMaterialItemLocalFetcher.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return ToolUtils.getCurProcessName(((AppMonitorProcessHelper) aLambdaS841S0100000_10.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Boolean.valueOf(ToolUtils.isMainProcess(((AppMonitorProcessHelper) aLambdaS841S0100000_10.l0).LIZ));
    }

    public static final Object invoke$98(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return ((AtomicReference) aLambdaS841S0100000_10.l0).get();
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return ((com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager) aLambdaS841S0100000_10.l0).new MicroApkInstallQueue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Activity activity = ((ECScreenshotWatcher) aLambdaS841S0100000_10.l0).LIZ;
        Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
        return new C0H3X(activity, INTERNAL_CONTENT_URI, new ALambdaS947S0100000_10((ECScreenshotWatcher) aLambdaS841S0100000_10.l0, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Object extraInfo;
        Response response = ((C461650Hwm) aLambdaS841S0100000_10.l0).LJIJ;
        if (response != null) {
            extraInfo = response.getExtraInfo();
        } else {
            extraInfo = null;
        }
        if (!(extraInfo instanceof BaseHttpRequestInfo)) {
            extraInfo = null;
        }
        BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo;
        if (baseHttpRequestInfo == null) {
            return null;
        }
        return baseHttpRequestInfo.requestLog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Object systemService;
        Activity currentActivity = ((BdpAppContext) aLambdaS841S0100000_10.l0).getCurrentActivity();
        if (currentActivity != null) {
            systemService = currentActivity.getSystemService("audio");
        } else {
            systemService = null;
        }
        return (AudioManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Object systemService;
        Context applicationContext;
        Context context = (Context) aLambdaS841S0100000_10.l0;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            systemService = applicationContext.getSystemService("audio");
        } else {
            systemService = null;
        }
        if (!(systemService instanceof AudioManager)) {
            return null;
        }
        return (AudioManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        final String strOutputPath = ((ClassCollector) aLambdaS841S0100000_10.l0).LIZ().outputPath();
        final String updateVersionCode = ((ClassCollector) aLambdaS841S0100000_10.l0).LIZ().getUpdateVersionCode();
        return new InterfaceC465590I7m(strOutputPath, updateVersionCode) { // from class: X.0I7i
            public final String LIZ;
            public final String LIZIZ;
            public final Set<String> LIZJ = Collections.synchronizedSet(new HashSet());

            @Override // X.InterfaceC465590I7m
            public final void LIZ() {
            }

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strOutputPath);
                sb.append(File.separator);
                sb.append("deximage");
                this.LIZ = StringBuilderCache.release(sb);
                this.LIZIZ = updateVersionCode;
            }

            @Override // X.InterfaceC465590I7m
            public final void LIZIZ(String str, Set<String> set) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                String str2 = File.separator;
                sb.append(str2);
                sb.append(this.LIZIZ);
                sb.append(str2);
                sb.append(str);
                sb.append(".deximage");
                String strRelease = StringBuilderCache.release(sb);
                Logger.LIZIZ("DexImageManager", "store: " + strRelease);
                if (!FileHelper.LIZ(strRelease) && FileHelper.LIZJ(strRelease, true) == null) {
                    return;
                }
                try {
                    set.addAll(FileUtils.LJII(strRelease));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dex.dex4", "sto1", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                StringBuilder sb2 = new StringBuilder();
                for (String str3 : set) {
                    if (sb2.length() > 0) {
                        sb2.append("\n");
                    }
                    sb2.append(str3);
                }
                FileHelper.LJJ(strRelease, sb2.toString());
                Logger.LIZIZ("DexImageManager", "store: " + strRelease + "  " + set.size());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        C468660IJh c468660IJh = new C468660IJh();
        final MPFScrollMonitorComponent mPFScrollMonitorComponent = (MPFScrollMonitorComponent) aLambdaS841S0100000_10.l0;
        c468660IJh.LIZLLL.add(new InterfaceC468650IJg() { // from class: X.19WY
            @Override // X.InterfaceC468650IJg
            public final void LIZIZ() {
                final MPFScrollMonitorComponent mPFScrollMonitorComponent2 = mPFScrollMonitorComponent;
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.19WX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        mPFScrollMonitorComponent2.Lj(UploadReason.SCREEN_RECORD);
                    }
                });
            }

            @Override // X.InterfaceC468650IJg
            public final void LIZ() {
                if ((HomeScrollMonitorOptExp.LIZ() & 16) != 0) {
                    return;
                }
                final MPFScrollMonitorComponent mPFScrollMonitorComponent2 = mPFScrollMonitorComponent;
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.19WZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        mPFScrollMonitorComponent2.Lj(UploadReason.SCREEN_SHOT);
                    }
                });
            }
        });
        return c468660IJh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Object systemService;
        Context applicationContext;
        Context context = (Context) aLambdaS841S0100000_10.l0;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            systemService = applicationContext.getSystemService("audio");
        } else {
            systemService = null;
        }
        if (!(systemService instanceof AudioManager)) {
            return null;
        }
        return (AudioManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return new ParcelFileDescriptor.AutoCloseInputStream(C1740710vI2.LIZJ().getContentResolver().openFileDescriptor((Uri) aLambdaS841S0100000_10.l0, "r"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Object systemService;
        Context applicationContext;
        Context context = ((VolumeChangeObserver) aLambdaS841S0100000_10.l0).LIZ;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            systemService = applicationContext.getSystemService("audio");
        } else {
            systemService = null;
        }
        if (!(systemService instanceof AudioManager)) {
            return null;
        }
        return (AudioManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveConnectEvent connectionState=");
        sb.append(((ConnectEvent) aLambdaS841S0100000_10.l0).connectionState.name());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        int i;
        WindowManager.LayoutParams attributes = ((Window) aLambdaS841S0100000_10.l0).getAttributes();
        if (attributes != null) {
            i = attributes.flags;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardLifecycleReceiver sendNewData error:");
        sb.append(Log.getStackTraceString((RemoteException) aLambdaS841S0100000_10.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return new C0H56(((ImCameraFragment) aLambdaS841S0100000_10.l0).getContext(), new ALambdaS894S0100000_10((ImCameraFragment) aLambdaS841S0100000_10.l0, 29));
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Object systemService;
        Activity currentActivity = ((BdpAppContext) aLambdaS841S0100000_10.l0).getCurrentActivity();
        if (currentActivity != null) {
            systemService = currentActivity.getSystemService("audio");
        } else {
            systemService = null;
        }
        return (AudioManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Application applicationContext = ((BdpAppContext) aLambdaS841S0100000_10.l0).getApplicationContext();
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        String string = applicationContext.getString(R.string.__res_0x7f115b3c);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…icroapp_m_video_ad_no_ad)");
        toastUtils.showToast(applicationContext, string, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = ((IndustrySdkDao) aLambdaS841S0100000_10.l0).LIZJ().optJSONObject("subPackage");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("md5")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = ((IndustrySdkDao) aLambdaS841S0100000_10.l0).LIZJ().optJSONObject("subPackage");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("url")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        JSONObject jSONObjectLIZLLL = ((MicroApkManager) aLambdaS841S0100000_10.l0).LIZLLL();
        boolean z = false;
        if (jSONObjectLIZLLL != null && jSONObjectLIZLLL.optInt("appendChannel", 1) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        JSONObject jSONObjectLIZLLL = ((MicroApkManager) aLambdaS841S0100000_10.l0).LIZLLL();
        int iOptInt = 15000;
        if (jSONObjectLIZLLL != null) {
            iOptInt = jSONObjectLIZLLL.optInt("backUpLimitTime", 15000);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        JSONObject jSONObjectLIZLLL = ((MicroApkManager) aLambdaS841S0100000_10.l0).LIZLLL();
        if (jSONObjectLIZLLL != null) {
            return BdpRequestHelper.optListString(jSONObjectLIZLLL, "blackList");
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$23(kotlin.jvm.internal.ALambdaS841S0100000_10 r1) {
        /*
            java.lang.Object r0 = r1.l0
            com.bytedance.bdp.appbase.service.shortcut.MicroApkManager r0 = (com.bytedance.bdp.appbase.service.shortcut.MicroApkManager) r0
            kotlin.Lazy r0 = r0.LJIIIIZZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L1c
            int r0 = r0.intValue()
            r1 = 1
            r0 = r0 & 1
            if (r0 != r1) goto L1c
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1c:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS841S0100000_10.invoke$23(kotlin.jvm.internal.ALambdaS841S0100000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        boolean z;
        Integer num = (Integer) ((MicroApkManager) aLambdaS841S0100000_10.l0).LJIIIIZZ.getValue();
        if (num != null && (num.intValue() & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        boolean z;
        Integer num = (Integer) ((MicroApkManager) aLambdaS841S0100000_10.l0).LJIIIIZZ.getValue();
        if (num != null && (num.intValue() & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        boolean z;
        Integer num = (Integer) ((MicroApkManager) aLambdaS841S0100000_10.l0).LJIIIIZZ.getValue();
        if (num != null && (num.intValue() & 16) == 16) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        String strOptString;
        JSONObject jSONObjectLIZLLL = ((MicroApkManager) aLambdaS841S0100000_10.l0).LIZLLL();
        if (jSONObjectLIZLLL == null || (strOptString = jSONObjectLIZLLL.optString("link_url")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        JSONObject jSONObjectLIZLLL = ((MicroApkManager) aLambdaS841S0100000_10.l0).LIZLLL();
        if (jSONObjectLIZLLL != null) {
            return Integer.valueOf(jSONObjectLIZLLL.optInt("newLogic", 31));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        String strOptString;
        JSONObject jSONObjectLIZLLL = ((MicroApkManager) aLambdaS841S0100000_10.l0).LIZLLL();
        if (jSONObjectLIZLLL == null || (strOptString = jSONObjectLIZLLL.optString("version_url")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveBcmConfig, has content: ");
        if (((InputStream) aLambdaS841S0100000_10.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive gecko resource, has content: ");
        if (((InputStream) aLambdaS841S0100000_10.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("date_added"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("height"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("_id"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("mime_type"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("date_modified"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("_display_name"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Activity activity = ((ECScreenshotWatcher) aLambdaS841S0100000_10.l0).LIZ;
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        return new C0H3X(activity, EXTERNAL_CONTENT_URI, new ALambdaS947S0100000_10((ECScreenshotWatcher) aLambdaS841S0100000_10.l0, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("_size"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return Integer.valueOf(((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("width"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Context applicationContext;
        ((QQAuth) aLambdaS841S0100000_10.l0).getClass();
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        Activity activity = ((QQAuth) aLambdaS841S0100000_10.l0).LIZIZ;
        if (activity != null) {
            applicationContext = activity.getApplicationContext();
        } else {
            applicationContext = null;
        }
        C0IG7 c0ig7LIZJ = C0IG7.LIZJ(applicationContext, "1105602870");
        C0IG7.LJI();
        return c0ig7LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager) aLambdaS841S0100000_10.l0).sPrefixShortcutThread);
        sb.append(((com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager) aLambdaS841S0100000_10.l0).sThreadNo.incrementAndGet());
        return HandlerThreadUtil.getNewHandlerThread(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        TmgDeviceInfoServiceImpl tmgDeviceInfoServiceImpl = (TmgDeviceInfoServiceImpl) aLambdaS841S0100000_10.l0;
        tmgDeviceInfoServiceImpl.mCacheBattery = DevicesUtil.getCurrentBattery(tmgDeviceInfoServiceImpl.getMAppContext().a);
        TmgDeviceInfoServiceImpl tmgDeviceInfoServiceImpl2 = (TmgDeviceInfoServiceImpl) aLambdaS841S0100000_10.l0;
        tmgDeviceInfoServiceImpl2.mCacheWifiSignal = NetInfoUtil.getWifiSignal(tmgDeviceInfoServiceImpl2.getMAppContext().a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Context context = ((MomentFeedVideoComponent) aLambdaS841S0100000_10.l0).getContext();
        if (context != null) {
            try {
                C437640Gz9 c437640Gz9 = C437650GzA.LIZ;
                if (c437640Gz9 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, c437640Gz9);
                    C437650GzA.LIZIZ = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.vi.mom17", "unr1rec4", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        ((FakeIconEventReactorWorkStatus) aLambdaS841S0100000_10.l0).getClass();
        if (((Boolean) AppWidgetGuideHelper.LIZIZ.getValue()).booleanValue() && !FakeIconStatusSore.LJ()) {
            C0I7A c0i7a = C0I7A.LIZ;
            if (!C0I7A.LIZIZ() && ((Boolean) FakeIconExperimentV2.LIZJ.getValue()).booleanValue()) {
                return new C0I7G() { // from class: X.0I7D
                    @Override // X.C0I7G, X.C0I7E
                    public final void LJ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C0I7A.LIZ.LIZJ(context, ActionType.FINISH);
                    }

                    @Override // X.C0I7G, X.C0I7E
                    public final void LIZ(Context context, ActionType type) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(type, "type");
                        C0I7A.LIZ.LIZJ(context, type);
                    }
                };
            }
        }
        return new C0I7G();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0H3B] */
    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        VolumeChangeObserver volumeChangeObserver = (VolumeChangeObserver) aLambdaS841S0100000_10.l0;
        if (!volumeChangeObserver.LJ) {
            final WeakReference weakReference = new WeakReference((VolumeChangeObserver) aLambdaS841S0100000_10.l0);
            volumeChangeObserver.LIZJ = new BroadcastReceiver(weakReference) { // from class: X.0H3B
                public final WeakReference<VolumeChangeObserver> LIZ;
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(context, intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "mObserverWeakReference");
                    this.LIZ = weakReference;
                }

                public final void LIZ(Context context, Intent intent) {
                    VolumeChangeObserver volumeChangeObserver2;
                    int iLIZIZ;
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    if (intent != null) {
                        try {
                            String action = intent.getAction();
                            if (action != null && Intrinsics.areEqual(action, "android.media.VOLUME_CHANGED_ACTION") && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && (volumeChangeObserver2 = this.LIZ.get()) != null && (iLIZIZ = volumeChangeObserver2.LIZIZ()) >= 0) {
                                ALog.i("mute_open_douyin", "receive volume change action, context is " + context + " and intent is " + intent);
                                C0H3C c0h3c = volumeChangeObserver2.LIZIZ;
                                if (c0h3c != null) {
                                    c0h3c.LIZ(iLIZIZ);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mut.mut1.ut.vol10", "com_ss_android_ugc_aweme_mute_mutebusiness_utils_VolumeChangeObserver$VolumeBroadcastReceiver__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.i("mute_open_douyin", "receive volume change action failed by " + e.getMessage());
                        }
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            VolumeChangeObserver volumeChangeObserver2 = (VolumeChangeObserver) aLambdaS841S0100000_10.l0;
            Context context = volumeChangeObserver2.LIZ;
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, volumeChangeObserver2.LIZJ, intentFilter);
            }
            ((VolumeChangeObserver) aLambdaS841S0100000_10.l0).LJ = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        int iIntValue;
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume((AudioManager) ((OVolumeControlPresenter) aLambdaS841S0100000_10.l0).f.getValue(), 3));
        if (numValueOf.intValue() > 0) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 15;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        TmaDeviceInfoServiceImpl tmaDeviceInfoServiceImpl = (TmaDeviceInfoServiceImpl) aLambdaS841S0100000_10.l0;
        tmaDeviceInfoServiceImpl.mCacheBattery = DevicesUtil.getCurrentBattery(tmaDeviceInfoServiceImpl.getMAppContext().getApplicationContext());
        TmaDeviceInfoServiceImpl tmaDeviceInfoServiceImpl2 = (TmaDeviceInfoServiceImpl) aLambdaS841S0100000_10.l0;
        tmaDeviceInfoServiceImpl2.mCacheWifiSignal = com.bytedance.bdp.appbase.base.utils.NetInfoUtil.getWifiSignal(tmaDeviceInfoServiceImpl2.getMAppContext().getApplicationContext());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        InteractDeviceInfoServiceImpl interactDeviceInfoServiceImpl = (InteractDeviceInfoServiceImpl) aLambdaS841S0100000_10.l0;
        interactDeviceInfoServiceImpl.mCacheBattery = DevicesUtil.getCurrentBattery(interactDeviceInfoServiceImpl.getMAppContext().getApplicationContext());
        InteractDeviceInfoServiceImpl interactDeviceInfoServiceImpl2 = (InteractDeviceInfoServiceImpl) aLambdaS841S0100000_10.l0;
        interactDeviceInfoServiceImpl2.mCacheWifiSignal = com.bytedance.bdp.appbase.base.utils.NetInfoUtil.getWifiSignal(interactDeviceInfoServiceImpl2.getMAppContext().getApplicationContext());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Integer num;
        boolean z = false;
        if (((MicroApkManager) aLambdaS841S0100000_10.l0).LJ() && (num = (Integer) ((MicroApkManager) aLambdaS841S0100000_10.l0).LJIIIIZZ.getValue()) != null && (num.intValue() & 2) == 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ShortcutManager) aLambdaS841S0100000_10.l0).LIZLLL);
        sb.append(((ShortcutManager) aLambdaS841S0100000_10.l0).LJ.incrementAndGet());
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS841S0100000_10 aLambdaS841S0100000_10) throws IllegalArgumentException {
        int columnIndexOrThrow;
        if (C568020M9l.LIZLLL()) {
            columnIndexOrThrow = ((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("relative_path");
        } else {
            columnIndexOrThrow = ((AbstractMediaCursorParser) aLambdaS841S0100000_10.l0).LIZLLL().getColumnIndexOrThrow("_data");
        }
        return Integer.valueOf(columnIndexOrThrow);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        List<Header> headers = ((C461650Hwm) aLambdaS841S0100000_10.l0).LJIIZILJ.getHeaders();
        if (headers != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Header header : headers) {
                Intrinsics.checkExpressionValueIsNotNull(header, "header");
                String name = header.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "header.name");
                Locale locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                Object arrayList = linkedHashMap.get(lowerCase);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(lowerCase, arrayList);
                }
                List list = (List) arrayList;
                String value = header.getValue();
                if (value == null) {
                    value = "";
                }
                list.add(value);
            }
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        List<Header> headers;
        Response response = ((C461650Hwm) aLambdaS841S0100000_10.l0).LJIJ;
        if (response != null && (headers = response.getHeaders()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Header header : headers) {
                Intrinsics.checkExpressionValueIsNotNull(header, "header");
                String name = header.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "header.name");
                Locale locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                Object arrayList = linkedHashMap.get(lowerCase);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(lowerCase, arrayList);
                }
                String value = header.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "header.value");
                ((List) arrayList).add(value);
            }
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$111(kotlin.jvm.internal.ALambdaS841S0100000_10 r11) {
        /*
            java.lang.Object r0 = r11.l0
            com.ss.android.ugc.aweme.album.repo.compat.VivoVideoCursorParser r0 = (com.ss.android.ugc.aweme.album.repo.compat.VivoVideoCursorParser) r0
            android.database.Cursor r7 = r0.LIZLLL()
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r2 = "live_photo"
            if (r0 != 0) goto L72
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L72
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = 147023269(0x8c365a5, float:1.1760032E-33)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L61
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L61:
            int r0 = r7.getColumnIndex(r2)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L5c
        L72:
            int r0 = r7.getColumnIndex(r2)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS841S0100000_10.invoke$111(kotlin.jvm.internal.ALambdaS841S0100000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        AudioUtils.registerVolumeChangedListener(((MACommonAbilityComponent) aLambdaS841S0100000_10.l0).getActivity());
        FragmentActivity activity = ((MACommonAbilityComponent) aLambdaS841S0100000_10.l0).getActivity();
        Intrinsics.checkNotNullParameter(activity, "activity");
        String string = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "applog_stats", 0).getString("app_track", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                String strOptString = new JSONObject(string).optString("openurl");
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJI(activity, strOptString);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.on.gop", "gopro", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Object objCreateFailure;
        try {
            if (!SnapBoost.hasInited()) {
                SnapBoost.init(AppContextManager.INSTANCE.getApplicationContext(), false);
            }
            ClassList classListFindClassList = SnapBoost.findClassList("snapboost_ecom_search.txt");
            Intrinsics.checkNotNullExpressionValue(classListFindClassList, "findClassList(...)");
            if (((Boolean) EcomSearchClassPreloadScatterExp.LIZ.getValue()).booleanValue()) {
                C0I2R.LIZIZ(classListFindClassList);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = classListFindClassList.tryPreloadClasses();
            }
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.EcomSearchBoostTask$preloadEcomSearchClass$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("zyh", "exception when snapboost ecom search", thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Object objCreateFailure;
        try {
            if (!SnapBoost.hasInited()) {
                SnapBoost.init(AppContextManager.INSTANCE.getApplicationContext(), false);
            }
            ClassList classListFindClassList = SnapBoost.findClassList("snapboost_photo_search.txt");
            Intrinsics.checkNotNullExpressionValue(classListFindClassList, "findClassList(...)");
            if (((Boolean) EcomSearchClassPreloadScatterExp.LIZ.getValue()).booleanValue()) {
                C0I2R.LIZIZ(classListFindClassList);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = classListFindClassList.tryPreloadClasses();
            }
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.EcomSearchBoostTask$preloadEcomSearchClass$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("zyh", "exception when snapboost ecom search", thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        if (((VolumeChangeObserver) aLambdaS841S0100000_10.l0).LJ) {
            try {
                ALog.i("mute_open_douyin", "try unregister VolumeBroadcastReceiver");
                VolumeChangeObserver volumeChangeObserver = (VolumeChangeObserver) aLambdaS841S0100000_10.l0;
                Context context = volumeChangeObserver.LIZ;
                if (context != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, volumeChangeObserver.LIZJ);
                }
                VolumeChangeObserver volumeChangeObserver2 = (VolumeChangeObserver) aLambdaS841S0100000_10.l0;
                volumeChangeObserver2.LIZIZ = null;
                volumeChangeObserver2.LIZJ = null;
                volumeChangeObserver2.LJ = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mut.mut1.ut.VolumeChangeObserver$unregister$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("mute_open_douyin", "unregister VolumeBroadcastReceiver fail, exception msg: " + e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Set<String> setKeySet;
        Map<String, String> map;
        String str;
        Map<String, String> map2;
        Map<String, String> map3 = ((NetResponse) aLambdaS841S0100000_10.l0).LJFF;
        if (map3 == null || (setKeySet = map3.keySet()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String lowerCase = ((String) obj).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            if (Intrinsics.areEqual(lowerCase, "x-tt-logid")) {
                arrayList.add(obj);
            }
        }
        NetResponse netResponse = (NetResponse) aLambdaS841S0100000_10.l0;
        if (!(!arrayList.isEmpty()) || (map = netResponse.LJFF) == null || (str = map.get(arrayList.get(0))) == null || StringsKt__StringsKt.isBlank(str) || (map2 = netResponse.LJFF) == null) {
            return null;
        }
        return map2.get(arrayList.get(0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        Application applicationContext = ((RemoteDebugManager) aLambdaS841S0100000_10.l0).getAppContext().getApplicationContext();
        if (applicationContext.getApplicationInfo().targetSdkVersion <= 31) {
            try {
                String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(applicationContext.getContentResolver(), "bluetooth_name");
                if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString != null) {
                    return strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.deb.rem.RemoteDebugManager$deviceName$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("RemoteDebugManager", th);
            }
        }
        if (Build.VERSION.SDK_INT >= 25) {
            try {
                String strCom_tt_miniapp_debug_remote_RemoteDebugManager$deviceName$2_818682863_android_provider_Settings$Global_getString$33 = com_tt_miniapp_debug_remote_RemoteDebugManager$deviceName$2_818682863_android_provider_Settings$Global_getString$33(applicationContext.getContentResolver(), "device_name");
                if (strCom_tt_miniapp_debug_remote_RemoteDebugManager$deviceName$2_818682863_android_provider_Settings$Global_getString$33 != null) {
                    return strCom_tt_miniapp_debug_remote_RemoteDebugManager$deviceName$2_818682863_android_provider_Settings$Global_getString$33;
                }
                return "unknown";
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.tt.m.deb.rem.RemoteDebugManager$deviceName$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("RemoteDebugManager", th2);
                return "unknown";
            }
        }
        return "unknown";
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        String strOptString;
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = ((IndustrySdkDao) aLambdaS841S0100000_10.l0).LIZJ().optJSONObject("aliasPages");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "aliasJson.keys()");
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(k);
                if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) != null && strOptString.length() != 0) {
                    Intrinsics.checkNotNullExpressionValue(k, "k");
                    map.put(k, strOptString);
                }
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS841S0100000_10 aLambdaS841S0100000_10) throws IOException {
        LogWriter logWriter = (LogWriter) aLambdaS841S0100000_10.l0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logWriter.getClass();
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId("");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jCurrentTimeMillis);
        sb.append('_');
        sb.append(deviceId);
        sb.append(".log");
        File file = new File((File) ((LogWriter) aLambdaS841S0100000_10.l0).LJ.getValue(), StringBuilderCache.release(sb));
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            file.createNewFile();
        }
        ((LogWriter) aLambdaS841S0100000_10.l0).LIZJ = new BufferedWriter(new FileWriter(file, true));
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("client_tun", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZ), TuplesKt.to("disk", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZIZ), TuplesKt.to("memory", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZJ), TuplesKt.to("boot_time_sec", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZLLL), TuplesKt.to("u_t", ((ZDataModel) aLambdaS841S0100000_10.l0).LJI.LIZ()), TuplesKt.to("pkg_info", ((ZDataModel) aLambdaS841S0100000_10.l0).LJ), TuplesKt.to("inode", ((ZDataModel) aLambdaS841S0100000_10.l0).LJFF));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS841S0100000_10 aLambdaS841S0100000_10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("client_tun", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZ);
        jSONObject.put("disk", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZIZ);
        jSONObject.put("memory", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZJ);
        jSONObject.put("boot_time_sec", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZLLL);
        jSONObject.put("u_t", ((ZDataModel) aLambdaS841S0100000_10.l0).LJI.LIZ());
        jSONObject.put("pkg_info", ((ZDataModel) aLambdaS841S0100000_10.l0).LJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(ArraysKt___ArraysKt.joinToString$default(((ZDataModel) aLambdaS841S0100000_10.l0).LJFF, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        sb.append(']');
        jSONObject.put("inode", StringBuilderCache.release(sb));
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$82(kotlin.jvm.internal.ALambdaS841S0100000_10 r11) {
        /*
            java.lang.Object r0 = r11.l0
            com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser r0 = (com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser) r0
            android.database.Cursor r7 = r0.LIZLLL()
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r2 = "bucket_id"
            if (r0 != 0) goto L72
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L72
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = -2119849260(0xffffffff81a5aad4, float:-6.0856554E-38)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L61
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L61:
            int r0 = r7.getColumnIndex(r2)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L5c
        L72:
            int r0 = r7.getColumnIndex(r2)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS841S0100000_10.invoke$82(kotlin.jvm.internal.ALambdaS841S0100000_10):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$83(kotlin.jvm.internal.ALambdaS841S0100000_10 r11) {
        /*
            java.lang.Object r0 = r11.l0
            com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser r0 = (com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser) r0
            android.database.Cursor r7 = r0.LIZLLL()
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r2 = "bucket_display_name"
            if (r0 != 0) goto L72
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L72
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = -29737820(0xfffffffffe3a3ca4, float:-6.188782E37)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L61
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L61:
            int r0 = r7.getColumnIndex(r2)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L5c
        L72:
            int r0 = r7.getColumnIndex(r2)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS841S0100000_10.invoke$83(kotlin.jvm.internal.ALambdaS841S0100000_10):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$89(kotlin.jvm.internal.ALambdaS841S0100000_10 r11) {
        /*
            java.lang.Object r0 = r11.l0
            com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser r0 = (com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser) r0
            android.database.Cursor r7 = r0.LIZLLL()
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r2 = "orientation"
            if (r0 != 0) goto L73
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L73
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = 372334623(0x1631601f, float:1.4328277E-25)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L62
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L62:
            int r0 = r7.getColumnIndex(r2)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L5d
        L73:
            int r0 = r7.getColumnIndex(r2)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS841S0100000_10.invoke$89(kotlin.jvm.internal.ALambdaS841S0100000_10):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$92(kotlin.jvm.internal.ALambdaS841S0100000_10 r11) {
        /*
            java.lang.Object r0 = r11.l0
            com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser r0 = (com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser) r0
            android.database.Cursor r7 = r0.LIZLLL()
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r2 = "datetaken"
            if (r0 != 0) goto L72
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L72
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = 1511122312(0x5a11e588, float:1.0266561E16)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L61
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L61:
            int r0 = r7.getColumnIndex(r2)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L5c
        L72:
            int r0 = r7.getColumnIndex(r2)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS841S0100000_10.invoke$92(kotlin.jvm.internal.ALambdaS841S0100000_10):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$94(kotlin.jvm.internal.ALambdaS841S0100000_10 r11) {
        /*
            java.lang.Object r0 = r11.l0
            com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultVideoCursorParser r0 = (com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultVideoCursorParser) r0
            android.database.Cursor r7 = r0.LIZLLL()
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r2 = "duration"
            if (r0 != 0) goto L72
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L72
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = 232547961(0xddc6679, float:1.3583216E-30)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L61
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L61:
            int r0 = r7.getColumnIndex(r2)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L5c
        L72:
            int r0 = r7.getColumnIndex(r2)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS841S0100000_10.invoke$94(kotlin.jvm.internal.ALambdaS841S0100000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        if (((MABroadcastComponent) aLambdaS841S0100000_10.l0).getActivity().getApplication() != null) {
            C459630HtW c459630HtW = ((MABroadcastComponent) aLambdaS841S0100000_10.l0).a;
            if (c459630HtW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBroadCastRegister");
                c459630HtW = null;
            }
            Application context = ((MABroadcastComponent) aLambdaS841S0100000_10.l0).getActivity().getApplication();
            synchronized (c459630HtW) {
                Intrinsics.checkNotNullParameter(context, "context");
                System.currentTimeMillis();
                ((ArrayList) c459630HtW.a).add(new C459620HtV(new BroadcastReceiver() { // from class: X.0H0P
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(context2, intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public static void LIZ(Context context2, Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        if (context2 != null && intent != null && Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
                            if (NetworkUtils.isNetworkAvailable(context2)) {
                                EventBusWrapper.post(new C0H0Q(true));
                            } else {
                                EventBusWrapper.post(new C0H0Q(false));
                            }
                        }
                    }
                }, CollectionsKt__CollectionsJVMKt.listOf("android.net.conn.CONNECTIVITY_CHANGE")));
                ((ArrayList) c459630HtW.a).add(new C459620HtV(new NetWorkStateReceiver(), CollectionsKt__CollectionsJVMKt.listOf("android.net.conn.CONNECTIVITY_CHANGE")));
                ((ArrayList) c459630HtW.a).add(new C459620HtV(new EarPhoneUnplugReceiver(), CollectionsKt__CollectionsJVMKt.listOf("android.media.AUDIO_BECOMING_NOISY")));
                c459630HtW.LIZIZ(context);
            }
            ((MABroadcastComponent) aLambdaS841S0100000_10.l0).b = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS841S0100000_10 aLambdaS841S0100000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(ArraysKt___ArraysKt.joinToString$default(((ZDataModel) aLambdaS841S0100000_10.l0).LJFF, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        sb.append(']');
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("client_tun", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZ), TuplesKt.to("disk", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZIZ), TuplesKt.to("memory", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZJ), TuplesKt.to("boot_time_sec", ((ZDataModel) aLambdaS841S0100000_10.l0).LIZLLL), TuplesKt.to("u_t", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((ZDataModel) aLambdaS841S0100000_10.l0).LJI.LIZ())), TuplesKt.to("pkg_info", ((ZDataModel) aLambdaS841S0100000_10.l0).LJ.toString()), TuplesKt.to("inode", StringBuilderCache.release(sb)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(InteractDeviceInfoServiceImpl interactDeviceInfoServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactDeviceInfoServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(LiveMultiProcessMiddleActivity liveMultiProcessMiddleActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveMultiProcessMiddleActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(LogWriter logWriter, int i) {
        super(0);
        this.$t = i;
        this.l0 = logWriter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(CellIdentityLte cellIdentityLte, int i) {
        super(0);
        this.$t = i;
        this.l0 = cellIdentityLte;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(ECScreenshotWatcher eCScreenshotWatcher, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCScreenshotWatcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(EcomSearchBoostTask ecomSearchBoostTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecomSearchBoostTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(OFloatWindow oFloatWindow, int i) {
        super(0);
        this.$t = i;
        this.l0 = oFloatWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS841S0100000_10(RemoteException remoteException, int i) {
        super(0);
        this.$t = i;
        this.l0 = remoteException;
    }
}
