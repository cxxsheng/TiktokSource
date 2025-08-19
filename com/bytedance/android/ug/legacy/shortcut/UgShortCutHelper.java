package com.bytedance.android.ug.legacy.shortcut;

import X.C0H3A;
import X.C0H6U;
import X.C0HF6;
import X.C1110190et4;
import X.C1111090euW;
import X.C441330HCe;
import X.C442030HEw;
import X.C442040HEx;
import X.C464450I3c;
import Y.AConsumerS98S0100000_10;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.desktopguide.installstrategy.ShortcutDesktopInstallStrategy$show$1;
import com.bytedance.android.ug.legacy.shortcut.IShortcutListener;
import com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper.ShortcutStatusReceiver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS3S4300000_10;
import kotlin.jvm.internal.ALambdaS483S0200000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class UgShortCutHelper {
    public static ShortcutStatusReceiver LJIIIIZZ;
    public volatile int LIZ;
    public Disposable LIZIZ;
    public IShortcutListener LIZJ;
    public String LIZLLL;
    public int LJFF;
    public boolean LJII;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((UgShortCutHelper$shortcutManager$2) new Function0<ShortcutManager>() { // from class: com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper$shortcutManager$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ShortcutManager invoke() {
            return (ShortcutManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService(ShortcutManager.class);
        }
    });
    public final int LJI = 3;

    public final class ShortcutStatusReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public ShortcutStatusReceiver() {
        }

        public final void LIZ(Intent intent) {
            String action;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceive: ");
            String action2 = null;
            if (intent != null) {
                action = intent.getAction();
            } else {
                action = null;
            }
            sb.append(action);
            ALog.i("UgShortCutHelper", StringBuilderCache.release(sb));
            try {
                if (UgShortCutHelper.this.LJII) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("has accept receive: ");
                    if (intent != null) {
                        action2 = intent.getAction();
                    }
                    sb2.append(action2);
                    sb2.append(", shortcut is ");
                    sb2.append(UgShortCutHelper.this.LIZLLL);
                    ALog.i("UgShortCutHelper", StringBuilderCache.release(sb2));
                    return;
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                ShortcutStatusReceiver shortcutStatusReceiver = UgShortCutHelper.LJIIIIZZ;
                if (shortcutStatusReceiver != null) {
                    if (applicationContext != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(applicationContext, shortcutStatusReceiver);
                    }
                    UgShortCutHelper.LJIIIIZZ = null;
                }
                UgShortCutHelper.this.LIZ = 1;
                Disposable disposable = UgShortCutHelper.this.LIZIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                if (!ShortcutDeviceAdapterUtil.LIZIZ()) {
                    MapModeKtxKt.runOnUiThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), 0L, AFLambdaS300S0000000_4.get$arr$(97));
                }
                UgShortCutHelper ugShortCutHelper = UgShortCutHelper.this;
                ugShortCutHelper.LJII = true;
                IShortcutListener iShortcutListener = ugShortCutHelper.LIZJ;
                if (iShortcutListener != null) {
                    iShortcutListener.onInstallResult(IShortcutListener.InstallResult.SUCCESS);
                }
                UgShortCutHelper.this.LIZJ = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.ugs4", "com_bytedance_android_ug_legacy_shortcut_UgShortCutHelper$ShortcutStatusReceiver__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Receive onException: ");
                sb3.append(e.getMessage());
                ALog.i("UgShortCutHelper", StringBuilderCache.release(sb3));
            }
        }
    }

    public static ShortcutInfo LIZ(Bitmap bitmap, String str, String str2, String str3) {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intent intent = new Intent();
        intent.setPackage(applicationContext.getPackageName());
        C464450I3c.LIZ.getClass();
        intent.setData(Uri.parse(C464450I3c.LJFF(str3)));
        intent.setAction("android.intent.action.VIEW");
        ShortcutInfo.Builder longLabel = new ShortcutInfo.Builder(validTopActivity, str).setShortLabel(str2).setLongLabel(str2);
        Intrinsics.checkNotNull(bitmap);
        ShortcutInfo shortcutInfoBuild = longLabel.setIcon(IconCompat.createWithBitmap(bitmap).toIcon(appContextManager.getApplicationContext())).setIntent(intent).build();
        Intrinsics.checkNotNullExpressionValue(shortcutInfoBuild, "build(...)");
        return shortcutInfoBuild;
    }

    public final void LIZIZ(final String str, String str2, final String str3, final String str4, final Map<String, String> map, final IShortcutListener iShortcutListener) {
        C1111090euW.LIZ(str2, new Function2<Bitmap, Drawable, Unit>() { // from class: com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper$loadImageAndPinned$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Drawable drawable) {
                Boolean boolValueOf;
                Bitmap bitmap2 = bitmap;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lighten get bitmap, bitmap is ");
                sb.append(bitmap2);
                ALog.i("UgShortCutHelper", StringBuilderCache.release(sb));
                if (bitmap2 != null) {
                    UgShortCutHelper ugShortCutHelper = this.this$0;
                    String str5 = str;
                    if (str5 == null) {
                        str5 = "ug_ecom_shortcut_icon1";
                    }
                    String str6 = str3;
                    if (str6 == null) {
                        str6 = "商城";
                    }
                    String str7 = str4;
                    if (str7 == null) {
                        str7 = "snssdk1128://mall/xtab?enter_from=ug_ecom_shortcut_icon1&launch_mode=shortcut";
                    }
                    Map<String, String> map2 = map;
                    ugShortCutHelper.getClass();
                    try {
                        C442040HEx.LIZIZ.getClass();
                        if (!C441330HCe.LIZ(str5)) {
                            ShortcutInfo shortcutInfoLIZ = UgShortCutHelper.LIZ(bitmap2, str5, str6, str7);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("system start request shortcut, shortcut is ");
                            sb2.append(shortcutInfoLIZ);
                            ALog.i("UgShortCutHelper", StringBuilderCache.release(sb2));
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            Intent intent = new Intent();
                            intent.putExtra("event_params", new HashMap(map2));
                            intent.setAction("com.douyin.shortcut.action.INSTALL_SHORTCUT");
                            PendingIntent broadcast = PendingIntent.getBroadcast(applicationContext, 0, intent, 201326592);
                            if (UgShortCutHelper.LJIIIIZZ == null) {
                                UgShortCutHelper.LJIIIIZZ = ugShortCutHelper.new ShortcutStatusReceiver();
                                IntentFilter intentFilter = new IntentFilter();
                                intentFilter.addAction("com.douyin.shortcut.action.INSTALL_SHORTCUT");
                                if (applicationContext != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, UgShortCutHelper.LJIIIIZZ, intentFilter);
                                }
                            }
                            ShortcutManager shortcutManager = (ShortcutManager) ugShortCutHelper.LJ.getValue();
                            if (shortcutManager != null) {
                                boolValueOf = Boolean.valueOf(shortcutManager.requestPinShortcut(shortcutInfoLIZ, broadcast.getIntentSender()));
                            } else {
                                boolValueOf = null;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("res is ");
                            sb3.append(boolValueOf);
                            ALog.i("UgShortCutHelper", StringBuilderCache.release(sb3));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.ugs", "pin4sho2cut", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("pinned has exception ");
                        sb4.append(e.getMessage());
                        ALog.i("UgShortCutHelper", StringBuilderCache.release(sb4));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZJ(final String str, final String str2, final String str3, final String str4, final Map<String, String> eventParams, final IShortcutListener iShortcutListener) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener(this) { // from class: com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper$showPermissionGuideDialog$dialogListener$1
            public final /* synthetic */ UgShortCutHelper c;

            {
                this.c = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
                String type;
                IShortcutListener iShortcutListener2 = iShortcutListener;
                if (iShortcutListener2 != null) {
                    if (i == -1) {
                        type = IShortcutListener.ShortcutClickType.CLICK_SET_TYPE.getType();
                    } else {
                        type = IShortcutListener.ShortcutClickType.CLICK_CANCEL_TYPE.getType();
                    }
                    iShortcutListener2.onMiddleUIClick(type);
                }
                if (i == -1) {
                    C0HF6.LIZ("set", eventParams);
                    UgShortCutHelper ugShortCutHelper = this.c;
                    ALambdaS3S4300000_10 aLambdaS3S4300000_10 = new ALambdaS3S4300000_10(ugShortCutHelper, str, str2, str3, str4, eventParams, iShortcutListener, 0);
                    ugShortCutHelper.getClass();
                    ugShortCutHelper.LIZIZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS483S0200000_10((Function0) aLambdaS3S4300000_10, (Function0<Unit>) ugShortCutHelper, (UgShortCutHelper) 0), 4));
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity != null) {
                        C1110190et4.LIZLLL();
                        C0H6U.LIZJ(validTopActivity);
                        return;
                    }
                    return;
                }
                C0HF6.LIZ("cancel", eventParams);
                dialogInterface.dismiss();
            }
        };
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            ALog.i("UgShortCutHelper", "alert dialog ac is null");
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(validTopActivity);
        duxAlertDialogBuilder.title("开启系统权限");
        duxAlertDialogBuilder.message("在桌面添加快捷方式，需前往系统设置，为抖音打开「创建桌面快捷方式」权限");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "知道了", onClickListener, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "去设置", onClickListener, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        if (duxAlertDialogBuild != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        }
        if (iShortcutListener != null) {
            iShortcutListener.onMiddleUIShow();
        }
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(new HashMap<>(eventParams));
        eventMapBuilderNewBuilder.appendParam("enter_from", "add_shortcut_authority");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shortcut_guide_mid_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.mob.MicroAndShortcutMob", "com.bytedance.android.ug.legacy.mob.MicroAndShortcutMob", "logShortcutGuideMidShow", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public final void LIZLLL(final String str, final String str2, final String str3, final String str4, final Map eventParams, final ShortcutDesktopInstallStrategy$show$1 shortcutDesktopInstallStrategy$show$1) {
        int iLJ;
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        this.LIZ = 0;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        ShortcutStatusReceiver shortcutStatusReceiver = LJIIIIZZ;
        if (shortcutStatusReceiver != null) {
            if (applicationContext != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(applicationContext, shortcutStatusReceiver);
            }
            LJIIIIZZ = null;
        }
        if (!((ShortcutManager) this.LJ.getValue()).isRequestPinShortcutSupported()) {
            LIZJ(str, str2, str3, str4, eventParams, shortcutDesktopInstallStrategy$show$1);
        }
        try {
            iLJ = C0H6U.LJ(appContextManager.getApplicationContext());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryAddShortCut permission is ");
            sb.append(iLJ);
            ALog.i("UgShortCutHelper", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.sho2.ugs", "trasho2cut", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("t is ");
            sb2.append(th.getMessage());
            CrashlyticsWrapper.log("UgShortCutHelper", StringBuilderCache.release(sb2));
            iLJ = 2;
        }
        this.LIZJ = shortcutDesktopInstallStrategy$show$1;
        this.LIZLLL = str;
        if (iLJ != 0) {
            if (iLJ != 1) {
                AppMonitor.INSTANCE.getActivityPausedOb().subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS894S0100000_10(new ALambdaS841S0100000_10(this, 14), (Function0<Unit>) 11), 3));
                LIZIZ(str, str2, str3, str4, eventParams, shortcutDesktopInstallStrategy$show$1);
                Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper$tryAddShortCut$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("success install is ");
                        sb3.append(zBooleanValue);
                        sb3.append(", dialog statusGuide is ");
                        sb3.append(this.this$0.LIZ);
                        ALog.i("UgShortCutHelper", StringBuilderCache.release(sb3));
                        if (!zBooleanValue) {
                            if (this.this$0.LIZ != 1) {
                                this.this$0.LIZJ(str, str2, str3, str4, eventParams, shortcutDesktopInstallStrategy$show$1);
                            } else {
                                UgShortCutHelper ugShortCutHelper = this.this$0;
                                String str5 = str;
                                String str6 = str2;
                                String str7 = str3;
                                String str8 = str4;
                                Map<String, String> map = eventParams;
                                IShortcutListener iShortcutListener = shortcutDesktopInstallStrategy$show$1;
                                ugShortCutHelper.getClass();
                                try {
                                    C0H3A.LIZ.getClass();
                                    if (C0H3A.LIZJ()) {
                                        ShortcutDeviceAdapterUtil.LIZ(new ALambdaS3S4300000_10(ugShortCutHelper, str5, str6, str7, str8, map, iShortcutListener, 1));
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.ugs", "watsysdista", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("adapterDevices has e, e is ");
                                    sb4.append(e.getMessage());
                                    CrashlyticsWrapper.log("UgShortCutHelper", StringBuilderCache.release(sb4));
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                Task<Void> taskDelay = Task.delay(1500L);
                C442030HEw c442030HEw = new C442030HEw(1500L, str, function1);
                Executor executor = Task.UI_THREAD_EXECUTOR;
                taskDelay.continueWith(c442030HEw, executor);
                ALog.i("UgShortCutHelper", "checkShortcutStatusToCallback is begin");
                if (this.LJFF < this.LJI) {
                    long j = 2 * 5000;
                    Task.delay(j).continueWith(new C442030HEw(j, str, new UgShortCutHelper$checkShortcutStatusToCallback$1(this, 5000L, str)), executor);
                    this.LJFF++;
                    return;
                }
                return;
            }
            LIZIZ(str, str2, str3, str4, eventParams, shortcutDesktopInstallStrategy$show$1);
            return;
        }
        LIZJ(str, str2, str3, str4, eventParams, shortcutDesktopInstallStrategy$show$1);
    }
}
