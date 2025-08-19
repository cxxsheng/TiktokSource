package com.bytedance.android.livesdk.notification;

import X.C04VB;
import X.C0C7H;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C442650HHg;
import X.C906530Zaa;
import X.C914540ZnV;
import X.C914550ZnW;
import X.C945080aal;
import X.InterfaceC1604770rkm;
import X.InterfaceC915670ZpK;
import Y.AConsumerS109S0100000_22;
import android.app.Application;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.utils.LiveBgPlayUtil;
import com.bytedance.android.livesdk.config.LIVE_BG_NOTIFY_DOWNLOAD_BITMAP_RESIZE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS48S0210000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AudioLiveService extends Service {
    public static boolean j;
    public static boolean k;
    public static final CompositeDisposable l = new CompositeDisposable();
    public NotificationManager a;
    public Disposable b;
    public Disposable c;
    public Disposable d;
    public Notification e;
    public Boolean f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(93));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 397));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 398));

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    public static boolean LIZJ() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.isDouyinPreInstall()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZLLL() {
        boolean z;
        boolean z2;
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.isAudienceLinkEngineOn()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }

    public final PendingIntent LJ() {
        Intent intent = new Intent("com.bytedance.android.livesdk.switch_play");
        intent.setComponent(new ComponentName(this, (Class<?>) AudioLiveService.class));
        if (Build.VERSION.SDK_INT >= 31 && getApplicationInfo().targetSdkVersion >= 31) {
            PendingIntent service = PendingIntent.getService(this, 0, intent, 67108864);
            Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
            return service;
        }
        PendingIntent service2 = PendingIntent.getService(this, 0, intent, 0);
        Intrinsics.checkNotNullExpressionValue(service2, "getService(...)");
        return service2;
    }

    public final void LIZ() {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                startForeground(101, new NotificationCompat.Builder(this, "audio_live_notify_channel").build());
            } else {
                startForeground(101, new NotificationCompat.Builder(this, "audio_live_notify_channel").build(), 128);
            }
            stopForeground(true);
            NotificationManagerCompat.from(this).cancel(101);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideNotification hasCode:");
            sb.append(hashCode());
            ALogger.i("AudioLiveService", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.no.aud19", "hinot2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static boolean LIZIZ() {
        Room currentRoom;
        boolean zIsPlaying;
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService == null || (currentRoom = iLiveRoomService.getCurrentRoom()) == null) {
            return false;
        }
        long id = currentRoom.getId();
        Intrinsics.checkNotNullExpressionValue(currentRoom.getOwnerUserIdString(), "getOwnerUserIdString(...)");
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(id, false);
        if (iLivePlayerClientCurPlayer == null) {
            return false;
        }
        boolean zIsMute = iLivePlayerClientCurPlayer.isMute();
        if (!zIsMute && iLivePlayerClientCurPlayer.isPlaying()) {
            zIsPlaying = true;
        } else {
            zIsPlaying = false;
        }
        IRoomEventHub eventHub = iLivePlayerClientCurPlayer.getEventHub();
        if (LiveBgPlayUtil.LIZ().LIZJ()) {
            if (!zIsMute && Intrinsics.areEqual(eventHub.getStartPullStream().getValue(), Boolean.TRUE)) {
                zIsPlaying = true;
            } else {
                zIsPlaying = false;
            }
        }
        IMediaReplayService iMediaReplayService = (IMediaReplayService) ServiceManager.getService(IMediaReplayService.class);
        if (iMediaReplayService != null && iMediaReplayService.isReplaySync(id)) {
            zIsPlaying = iMediaReplayService.isPlaying();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playing result:");
        sb.append(zIsPlaying);
        sb.append(" ---- Player status[isPlaying:");
        sb.append(iLivePlayerClientCurPlayer.isPlaying());
        sb.append(", mute:");
        sb.append(zIsMute);
        sb.append(", state:");
        sb.append(iLivePlayerClientCurPlayer.getCurrentState());
        sb.append(" focus:");
        sb.append(iLivePlayerClientCurPlayer.getHasAudioFocus());
        sb.append(" prepare:");
        sb.append(eventHub.getPlayPrepared().getValue());
        sb.append(" startPullStream:");
        sb.append(eventHub.getStartPullStream().getValue());
        sb.append(" eventPlaying:");
        sb.append(eventHub.getPlaying().getValue());
        sb.append(']');
        ALogger.i("AudioLiveService", StringBuilderCache.release(sb));
        return zIsPlaying;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ILiveRoomService iLiveRoomService;
        Room currentRoom;
        ILivePlayerClient iLivePlayerClientCurPlayer;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> startPullStream;
        Disposable disposable;
        Disposable disposable2;
        Disposable disposable3;
        super.onDestroy();
        l.clear();
        this.f = null;
        j = false;
        k = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_live_backstage_on_destory, , hashCode:");
        sb.append(hashCode());
        ALogger.i("AudioLiveService", StringBuilderCache.release(sb));
        LIZ();
        Disposable disposable4 = this.b;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable3 = this.b) != null) {
            disposable3.dispose();
        }
        Disposable disposable5 = this.c;
        if (disposable5 != null && !disposable5.isDisposed() && (disposable2 = this.c) != null) {
            disposable2.dispose();
        }
        Disposable disposable6 = this.d;
        if (disposable6 != null && !disposable6.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
        if (LiveBgPlayUtil.LIZ().LIZIZ() && (iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class)) != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(currentRoom.getId(), false)) != null && (eventHub = iLivePlayerClientCurPlayer.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS547S0200000_22((MutableLiveData) startPullStream, (MutableLiveData<Boolean>) this, (AudioLiveService) 99));
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        ILiveRoomService iLiveRoomService;
        Room currentRoom;
        ILivePlayerClient iLivePlayerClientCurPlayer;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> startPullStream;
        Integer value;
        super.onCreate();
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.a = (NotificationManager) systemService;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("audio_live_notify_channel", "audio_live_channel", 3);
            notificationChannel.setDescription("audio_live_notification");
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setLockscreenVisibility(1);
            NotificationManager notificationManager = this.a;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        if (i >= 30) {
            startForeground(101, new NotificationCompat.Builder(this, "audio_live_notify_channel").build(), 128);
        } else {
            startForeground(101, new NotificationCompat.Builder(this, "audio_live_notify_channel").build());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, hashCode:");
        sb.append(hashCode());
        ALogger.i("AudioLiveService", StringBuilderCache.release(sb));
        j = true;
        if (!((C914550ZnW) AudioLiveNotificationUtil.LIZ.getValue()).LIZ() && k) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("livesdk_live_backstage_stopped_when_create, hashCode:");
            sb2.append(hashCode());
            ALogger.i("AudioLiveService", StringBuilderCache.release(sb2));
            C914540ZnV.LIZ();
            k = false;
            C04VB c04vb = C04VB.LIZ;
            Integer value2 = c04vb.getValue();
            if ((value2 != null && value2.intValue() == 2) || ((value = c04vb.getValue()) != null && value.intValue() == 3)) {
                Intent intent = new Intent(C442650HHg.LIZ(), (Class<?>) AudioLiveService.class);
                intent.setAction("com.bytedance.android.livesdk.audio_action.SHOW");
                Application applicationLIZ = C442650HHg.LIZ();
                if (applicationLIZ != null) {
                    try {
                        if (i >= 26) {
                            applicationLIZ.startForegroundService(intent);
                            return;
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(applicationLIZ, intent);
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.no.aud19", "stsersaf1", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                }
                return;
            }
        }
        this.c = RxBus.LIZJ().LIZIZ(LiveEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 242), 111));
        this.d = RxBus.LIZJ().LIZIZ(C906530Zaa.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 243), 111));
        if (LiveBgPlayUtil.LIZ().LIZIZ() && (iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class)) != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(currentRoom.getId(), false)) != null && (eventHub = iLivePlayerClientCurPlayer.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS547S0200000_22((MutableLiveData) startPullStream, (MutableLiveData<Boolean>) this, (AudioLiveService) 98));
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public final void LJI(String str, final boolean z) {
        final Room currentRoom;
        List<String> urls;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNotification from: ");
        sb.append(str);
        sb.append("， isStarted:");
        sb.append(j);
        sb.append(", isStopped: ");
        sb.append(k);
        sb.append(", hashCode:");
        sb.append(hashCode());
        ALogger.i("AudioLiveService", StringBuilderCache.release(sb));
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
            if (currentRoom.getCover() == null) {
                ALogger.i("AudioLiveService", "showNotification the cover is null");
                LJFF(currentRoom, z, null);
                return;
            }
            if (LIVE_BG_NOTIFY_DOWNLOAD_BITMAP_RESIZE.INSTANCE.getValue().booleanValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showNotification, load cover img, img is ");
                sb2.append(currentRoom.getCover());
                ALogger.i("AudioLiveService", StringBuilderCache.release(sb2));
                int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(120);
                if (!LiveBgPlayUtil.LIZ().LIZLLL()) {
                    Observable<Bitmap> observableLoadFirstAvailableImageBitmap = LiveImageUtils.loadFirstAvailableImageBitmap(currentRoom.getCover(), iLJIIJ, iLJIIJ, false, null);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    this.b = observableLoadFirstAvailableImageBitmap.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS48S0210000_22(this, currentRoom, z, 4), 111), new AConsumerS109S0100000_22((Function1) new ALambdaS48S0210000_22(this, currentRoom, z, 5), 111));
                    return;
                }
                LJFF(currentRoom, z, null);
                ImageModel cover = currentRoom.getCover();
                if (cover == null || (urls = cover.getUrls()) == null) {
                    return;
                }
                for (String str2 : urls) {
                    Intrinsics.checkNotNull(str2);
                    if (str2.length() > 0) {
                        Uri uri = Uri.parse(str2);
                        if (uri == null) {
                            return;
                        }
                        ImagePipeline imagePipeline = Fresco.getImagePipeline();
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(iLJIIJ, iLJIIJ));
                        imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
                        imagePipeline.fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0Zmb
                            @Override // com.facebook.datasource.BaseDataSubscriber
                            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                ALogger.i("AudioLiveService", "[NEW] showNotification, load cover fail");
                            }

                            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                            public final void onNewResultImpl(Bitmap bitmap) {
                                ALogger.i("AudioLiveService", "[NEW] showNotification, load cover success");
                                if (bitmap != null && !bitmap.isRecycled()) {
                                    this.LIZ.LJFF(currentRoom, z, bitmap.copy(Bitmap.Config.ARGB_8888, false));
                                } else {
                                    this.LIZ.LJFF(currentRoom, z, null);
                                }
                            }
                        }, CallerThreadExecutor.getInstance());
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(currentRoom.getCover(), new InterfaceC915670ZpK() { // from class: X.0Zmc
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        if (new SSettingKey<Boolean>() { // from class: X.0On2
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            this.LIZ.LJFF(currentRoom, z, bitmap.copy(Bitmap.Config.ARGB_8888, false));
                            return;
                        } else {
                            this.LIZ.LJFF(currentRoom, z, bitmap);
                            return;
                        }
                    }
                    this.LIZ.LJFF(currentRoom, z, null);
                }
            });
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        String action;
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartCommand, hashCode:");
        sb.append(hashCode());
        sb.append(", intent.action:");
        if (intent != null) {
            action = intent.getAction();
        } else {
            action = null;
        }
        sb.append(action);
        ALogger.i("AudioLiveService", StringBuilderCache.release(sb));
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.notification.AudioLiveService.onStartCommand.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String action2;
                String action3;
                String str;
                String str2;
                Object objCreateFailure;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStartCommand action:");
                Intent intent2 = intent;
                Room currentRoom = null;
                if (intent2 != null) {
                    action2 = intent2.getAction();
                } else {
                    action2 = null;
                }
                sb2.append(action2);
                ALogger.i("AudioLiveService", StringBuilderCache.release(sb2));
                AudioLiveService audioLiveService = this;
                if (audioLiveService.e == null) {
                    audioLiveService.e = new NotificationCompat.Builder(audioLiveService, "audio_live_notify_channel").build();
                }
                AudioLiveService audioLiveService2 = this;
                Notification notification = audioLiveService2.e;
                if (notification != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        audioLiveService2.startForeground(101, notification, 128);
                    } else {
                        audioLiveService2.startForeground(101, notification);
                    }
                }
                Intent intent3 = intent;
                if (intent3 != null && (action3 = intent3.getAction()) != null) {
                    AudioLiveService audioLiveService3 = this;
                    int iHashCode = action3.hashCode();
                    String str3 = ProfileManager.VERSION;
                    if (iHashCode != -105855280) {
                        if (iHashCode != 1121966330) {
                            if (iHashCode == 1463101821 && action3.equals("com.bytedance.android.livesdk.audio_action.SHOW")) {
                                try {
                                    audioLiveService3.getClass();
                                    audioLiveService3.LJI("ACTION_SHOW_NOTIFICATION", AudioLiveService.LIZIZ());
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.no.AudioLiveService$onStartCommand$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        audioLiveService3.stopSelf();
                                        JSONObject jSONObject = new JSONObject();
                                        JSONObject jSONObject2 = new JSONObject();
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("error", Log.getStackTraceString(th));
                                        LiveTracingMonitor.LJII("ttlive_audio_live_npe", jSONObject, jSONObject2, jSONObject3);
                                        objCreateFailure = Unit.INSTANCE;
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.a.li.no.AudioLiveService$onStartCommand$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th2);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    Result.m1865boximpl(objCreateFailure);
                                }
                            }
                        } else if (action3.equals("com.bytedance.android.livesdk.audio_action.CANCEL")) {
                            audioLiveService3.LIZ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("hideNotification from: ACTION_CANCEL_NOTIFICATION, , hashCode:");
                            sb3.append(audioLiveService3.hashCode());
                            ALogger.i("AudioLiveService", StringBuilderCache.release(sb3));
                        }
                    } else if (action3.equals("com.bytedance.android.livesdk.switch_play") && NetworkUtils.isNetworkAvailable(audioLiveService3)) {
                        audioLiveService3.getClass();
                        RxBus.LIZJ().LIZ(new Object() { // from class: X.04NK
                        });
                        boolean z = !AudioLiveService.LIZIZ();
                        audioLiveService3.LJI("ACTION_SWITCH_LIVE_PLAY", z);
                        if (z) {
                            str = "livesdk_play_backstage";
                        } else {
                            str = "livesdk_pause_backstage";
                        }
                        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                        if (iLiveRoomService != null) {
                            currentRoom = iLiveRoomService.getCurrentRoom();
                        }
                        if (currentRoom != null) {
                            C2359291HGy.LIZLLL().sendLog(str, currentRoom);
                        }
                        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                        Pair[] pairArr = new Pair[2];
                        if (z) {
                            str2 = "play";
                        } else {
                            str2 = "pause";
                        }
                        pairArr[0] = TuplesKt.to("click_type", str2);
                        if (!((KeyguardManager) audioLiveService3.h.getValue()).isKeyguardLocked()) {
                            str3 = "0";
                        }
                        pairArr[1] = TuplesKt.to("lock_screen_status", str3);
                        middlewareLiveLoggerInst.sendLog("livesdk_background_live_play", MapsKt__MapsKt.mutableMapOf(pairArr), IRoom.class, C274780Aj3.class);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(AudioLiveService.class.getName())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(AudioLiveService.class.getName());
            sb2.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return 2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(AudioLiveService.class.getName());
        sb3.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb3));
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0171, code lost:
    
        if (r2 != 0) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.livesdkapi.depend.model.live.Room r15, boolean r16, android.graphics.Bitmap r17) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.notification.AudioLiveService.LJFF(com.bytedance.android.livesdkapi.depend.model.live.Room, boolean, android.graphics.Bitmap):void");
    }
}
