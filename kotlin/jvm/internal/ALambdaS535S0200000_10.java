package kotlin.jvm.internal;

import X.AbstractC463020Hyz;
import X.C0HQ8;
import X.C1621630sBy;
import X.C197347123a;
import X.C440100H7l;
import X.C440110H7m;
import X.C458560Hrn;
import X.C458570Hro;
import X.InterfaceC466570IBg;
import android.app.Dialog;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.OperationApplicationException;
import android.content.res.XmlResourceParser;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.RemoteException;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.floatview.VideoFloatWindowService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.utils.SDKVersionUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkGuideDialogUtil;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl;
import com.bytedance.mira.MiraPluginEventListener;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.task.NetworkObserveTask;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.video.experiment.PublishVideoIsolatedCacheStorageOptSwitch;
import com.ss.android.ugc.aweme.video.local.LocalVideoUrlModel;
import com.ss.android.ugc.aweme.video.util.IsolatedCacheStorageManager;
import com.tt.miniapp.base.file.FileServiceImpl;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ALambdaS535S0200000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS535S0200000_10(C440100H7l c440100H7l, C440100H7l c440100H7l2, Function1<? super Float, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c440100H7l;
        this.l0 = c440100H7l2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(AbstractC463020Hyz abstractC463020Hyz, ComponentName componentName, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC463020Hyz;
        this.l0 = componentName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS535S0200000_10(Dialog dialog, Dialog dialog2, Function1<? super Exception, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = dialog;
        this.l0 = dialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(TelecomManager telecomManager, PhoneAccountHandle phoneAccountHandle, int i) {
        super(0);
        this.$t = i;
        this.l1 = telecomManager;
        this.l0 = phoneAccountHandle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(VideoFloatWindowService videoFloatWindowService, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoFloatWindowService;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(ContentResolverTranslateEntry.Companion.InnerContentResolver innerContentResolver, ContentValues contentValues, int i) {
        super(0);
        this.$t = i;
        this.l1 = innerContentResolver;
        this.l0 = contentValues;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(ContentResolverTranslateEntry.Companion.InnerContentResolver innerContentResolver, ArrayList arrayList, int i) {
        super(0);
        this.$t = i;
        this.l1 = innerContentResolver;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(ShortcutServiceImpl shortcutServiceImpl, ApkRequest apkRequest, int i) {
        super(0);
        this.$t = i;
        this.l1 = shortcutServiceImpl;
        this.l0 = apkRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(Ref.IntRef intRef, XmlResourceParser xmlResourceParser, int i) {
        super(0);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = xmlResourceParser;
    }

    public static String com_bytedance_bpea_entry_api_device_info_TelecomManagerEntry$Companion$getLine1NumberUnsafe$1_1020186675_android_telecom_TelecomManager_getLine1Number$0(TelecomManager telecomManager, PhoneAccountHandle phoneAccountHandle) {
        if (HeliosOptimize.shouldSkip(102012, telecomManager)) {
            return telecomManager.getLine1Number(phoneAccountHandle);
        }
        Object[] objArr = {phoneAccountHandle};
        if (HeliosOptimize.shouldSkip(102012, telecomManager, objArr)) {
            return telecomManager.getLine1Number(phoneAccountHandle);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telecom/PhoneAccountHandle;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1020186675);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102012, "android/telecom/TelecomManager", "getLine1Number", telecomManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102012, "android/telecom/TelecomManager", "getLine1Number", telecomManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String line1Number = telecomManager.getLine1Number(phoneAccountHandle);
        heliosApiHook.postInvoke(102012, "android/telecom/TelecomManager", "getLine1Number", telecomManager, objArr, line1Number, extraInfo, true);
        return line1Number;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        ((AbstractC463020Hyz) aLambdaS535S0200000_10.l1).LIZIZ((ComponentName) aLambdaS535S0200000_10.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        final C458570Hro c458570Hro = (C458570Hro) aLambdaS535S0200000_10.l1;
        final AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS535S0200000_10.l0;
        return new MiraPluginEventListener() { // from class: X.0Hri
            @Override // com.bytedance.mira.MiraPluginEventListener
            public final void onPluginInstallResult(String str, boolean z) {
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x0182 A[Catch: all -> 0x01cb, TryCatch #1 {, blocks: (B:23:0x00a9, B:25:0x00b8, B:27:0x00c3, B:29:0x00cd, B:31:0x00e8, B:33:0x00ef, B:34:0x00ff, B:35:0x010d, B:36:0x0113, B:38:0x0119, B:40:0x0127, B:42:0x0152, B:43:0x0156, B:45:0x015b, B:46:0x0182, B:48:0x0192), top: B:60:0x00a9, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0192 A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #1 {, blocks: (B:23:0x00a9, B:25:0x00b8, B:27:0x00c3, B:29:0x00cd, B:31:0x00e8, B:33:0x00ef, B:34:0x00ff, B:35:0x010d, B:36:0x0113, B:38:0x0119, B:40:0x0127, B:42:0x0152, B:43:0x0156, B:45:0x015b, B:46:0x0182, B:48:0x0192), top: B:60:0x00a9, inners: #0 }] */
            @Override // com.bytedance.mira.MiraPluginEventListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPluginLoaded(java.lang.String r18) {
                /*
                    Method dump skipped, instructions count: 463
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C458510Hri.onPluginLoaded(java.lang.String):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        final C458560Hrn c458560Hrn = (C458560Hrn) aLambdaS535S0200000_10.l1;
        final AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS535S0200000_10.l0;
        return new MiraPluginEventListener() { // from class: X.0Hrg
            @Override // com.bytedance.mira.MiraPluginEventListener
            public final void onPluginInstallResult(String str, boolean z) {
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x016e A[Catch: all -> 0x01b4, TryCatch #0 {, blocks: (B:23:0x00ad, B:25:0x00bc, B:27:0x00c7, B:29:0x00d1, B:31:0x00ec, B:33:0x00f3, B:34:0x0103, B:35:0x0111, B:36:0x0117, B:38:0x011d, B:40:0x012b, B:42:0x0153, B:43:0x0157, B:45:0x015c, B:46:0x016e, B:48:0x017e), top: B:58:0x00ad, inners: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x017e A[Catch: all -> 0x01b4, TRY_LEAVE, TryCatch #0 {, blocks: (B:23:0x00ad, B:25:0x00bc, B:27:0x00c7, B:29:0x00d1, B:31:0x00ec, B:33:0x00f3, B:34:0x0103, B:35:0x0111, B:36:0x0117, B:38:0x011d, B:40:0x012b, B:42:0x0153, B:43:0x0157, B:45:0x015c, B:46:0x016e, B:48:0x017e), top: B:58:0x00ad, inners: #1 }] */
            @Override // com.bytedance.mira.MiraPluginEventListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPluginLoaded(java.lang.String r17) {
                /*
                    Method dump skipped, instructions count: 440
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C458490Hrg.onPluginLoaded(java.lang.String):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        return com_bytedance_bpea_entry_api_device_info_TelecomManagerEntry$Companion$getLine1NumberUnsafe$1_1020186675_android_telecom_TelecomManager_getLine1Number$0((TelecomManager) aLambdaS535S0200000_10.l1, (PhoneAccountHandle) aLambdaS535S0200000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS535S0200000_10 aLambdaS535S0200000_10) throws RemoteException, OperationApplicationException {
        ContentProviderResult[] contentProviderResultArrApplyBatch = ((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS535S0200000_10.l1).getContentResolver().applyBatch(((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS535S0200000_10.l1).getAuthority(), (ArrayList) aLambdaS535S0200000_10.l0);
        Intrinsics.checkExpressionValueIsNotNull(contentProviderResultArrApplyBatch, "contentResolver.applyBatch(authority, operations)");
        return contentProviderResultArrApplyBatch;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        ((Ref.IntRef) aLambdaS535S0200000_10.l1).element = ((XmlResourceParser) aLambdaS535S0200000_10.l0).next();
        return Integer.valueOf(((Ref.IntRef) aLambdaS535S0200000_10.l1).element);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS535S0200000_10.l1).getContentResolver(), ((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS535S0200000_10.l1).getUri(), (ContentValues) aLambdaS535S0200000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        BdpAppContext appContext = ((ShortcutServiceImpl) aLambdaS535S0200000_10.l1).getAppContext();
        final ShortcutServiceImpl shortcutServiceImpl = (ShortcutServiceImpl) aLambdaS535S0200000_10.l1;
        final ApkRequest apkRequest = (ApkRequest) aLambdaS535S0200000_10.l0;
        MicroApkGuideDialogUtil.showDialog(appContext, new MicroApkGuideDialogUtil.OnMicroApkDialogEventListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl$showUpdateDialog$1$1
            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkGuideDialogUtil.OnMicroApkDialogEventListener
            public void onDialogShow() {
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkGuideDialogUtil.OnMicroApkDialogEventListener
            public void onClickEvent(int i) {
                if (i == MicroApkGuideDialogUtil.INSTALL) {
                    shortcutServiceImpl.onlyAddMicroApk(apkRequest, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        if (Keva.getRepo("teenager_mode").getBoolean("is_reinstalled", true)) {
            Context context = (Context) aLambdaS535S0200000_10.l0;
            final NetworkObserveTask networkObserveTask = (NetworkObserveTask) aLambdaS535S0200000_10.l1;
            AppLog.resetDidWhenSwitchChildMode(context, false, ImSdkSlowDbOpCostLimitSettings.DEFAULT, new InterfaceC466570IBg() { // from class: X.0I1d
                @Override // X.InterfaceC466570IBg
                public final void LIZ() {
                    CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(networkObserveTask.getClass()).getSimpleName(), "did update success");
                    String simpleName = Reflection.getOrCreateKotlinClass(networkObserveTask.getClass()).getSimpleName();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("did_update", "success");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(simpleName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.task.NetworkObserveTask", "com.ss.android.ugc.aweme.compliance.protection.teenmode.task.NetworkObserveTask$tryGetComplianceSetting$1$1", "onDidUpdate", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                }

                @Override // X.InterfaceC466570IBg
                public final void onTimeout() {
                    CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(networkObserveTask.getClass()).getSimpleName(), "did update success");
                    String simpleName = Reflection.getOrCreateKotlinClass(networkObserveTask.getClass()).getSimpleName();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("did_update", "fail: time out");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(simpleName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.task.NetworkObserveTask", "com.ss.android.ugc.aweme.compliance.protection.teenmode.task.NetworkObserveTask$tryGetComplianceSetting$1$1", "onTimeout", "()V", "0");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show((Dialog) aLambdaS535S0200000_10.l1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.ut.UIUtilsExtension$safeShow$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C197347123a.LIZ("UIUtilsExtension", "Dialog.show, error = " + e);
            Function1 function1 = (Function1) aLambdaS535S0200000_10.l0;
            if (function1 != null) {
                function1.invoke(e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        boolean zLIZJ;
        Lazy lazy = IsolatedCacheStorageManager.LIZ;
        LocalVideoUrlModel localVideoUrlModel = (LocalVideoUrlModel) aLambdaS535S0200000_10.l0;
        Function1 function1 = (Function1) aLambdaS535S0200000_10.l1;
        if (((Boolean) PublishVideoIsolatedCacheStorageOptSwitch.LIZ.getValue()).booleanValue()) {
            try {
                String str = (String) IsolatedCacheStorageManager.LIZ.getValue();
                Unit unit = null;
                if (str != null && str.length() > 0) {
                    File file = new File(str);
                    if (file.exists() || file.mkdirs()) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        String localPath = localVideoUrlModel.getLocalPath();
                        if (localPath != null) {
                            File file2 = new File(localPath);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(localVideoUrlModel.getSourceId());
                            sb.append('_');
                            sb.append(UUID.randomUUID());
                            String strRelease = StringBuilderCache.release(sb);
                            String extension = FilesKt__UtilsKt.getExtension(file2);
                            if (extension.length() > 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strRelease);
                                sb2.append(extension);
                                strRelease = StringBuilderCache.release(sb2);
                            }
                            File file3 = new File(absolutePath, strRelease);
                            if (file2.isDirectory()) {
                                zLIZJ = C0HQ8.LIZIZ(file2, file3);
                            } else {
                                zLIZJ = C0HQ8.LIZJ(file2, file3);
                            }
                            if (zLIZJ && file2.length() == file3.length()) {
                                String absolutePath2 = file3.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                function1.invoke(absolutePath2);
                            }
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                kotlin.Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.uti.IsolatedCacheStorageManager$copyFile2Storage$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        String appId = ((BdpAppContext) aLambdaS535S0200000_10.l0).getAppInfo().getAppId();
        long j = 10485760;
        if (appId == null) {
            return 10485760L;
        }
        if (((BdpAppContext) aLambdaS535S0200000_10.l0).getAppInfo().isLiveInteractTool()) {
            j = 62914560;
        }
        if (!((FileServiceImpl) aLambdaS535S0200000_10.l1).getUserDirConfig().isEmpty()) {
            Iterator<T> it = ((FileServiceImpl) aLambdaS535S0200000_10.l1).getUserDirConfig().iterator();
            while (it.hasNext()) {
                try {
                    JSONObject jSONObject = new JSONObject((String) it.next());
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "appid");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                        if (string != null && Intrinsics.areEqual(string, appId)) {
                            long j2 = JSONObjectProtectorUtils.getLong(jSONObject, "limit");
                            if (j2 > 0) {
                                j = Config.DEFAULT_MAX_FILE_LENGTH * j2;
                            }
                            return Long.valueOf(j);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.ba.fil.FileServiceImpl$userDirLimitedSize$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(th);
                }
            }
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        long jLIZJ = ((C440110H7m) aLambdaS535S0200000_10.l1).LIZJ();
        Float fValueOf = Float.valueOf(-1.0f);
        if (jLIZJ == -1) {
            ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
        } else {
            long jLIZLLL = ((C440110H7m) aLambdaS535S0200000_10.l1).LIZLLL();
            if (jLIZLLL == -1) {
                ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
            } else {
                try {
                    Thread.sleep(360L);
                    kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.xb.sys3.idl3.br.XGetDeviceStatsMethod$getCpuUsage$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (((C440110H7m) aLambdaS535S0200000_10.l1).LIZJ() == -1) {
                    ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
                } else {
                    long jLIZLLL2 = ((C440110H7m) aLambdaS535S0200000_10.l1).LIZLLL();
                    if (jLIZLLL2 == -1) {
                        ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
                    } else {
                        long j = jLIZLLL2 - jLIZLLL;
                        if (j > 0) {
                            float f = (r5 - jLIZJ) / j;
                            ((C440110H7m) aLambdaS535S0200000_10.l1).f = f;
                            ((Function1) aLambdaS535S0200000_10.l0).invoke(Float.valueOf(f));
                        } else {
                            ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        String appId = ((BdpAppContext) aLambdaS535S0200000_10.l0).getAppInfo().getAppId();
        long j = 10485760;
        if (appId == null) {
            return 10485760L;
        }
        if (!((com.bytedance.minigame.webglgame.service.file.FileServiceImpl) aLambdaS535S0200000_10.l1).getUserDirConfig().isEmpty()) {
            Iterator<T> it = ((com.bytedance.minigame.webglgame.service.file.FileServiceImpl) aLambdaS535S0200000_10.l1).getUserDirConfig().iterator();
            while (it.hasNext()) {
                try {
                    JSONObject jSONObject = new JSONObject((String) it.next());
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "appid");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                        if (string != null && Intrinsics.areEqual(string, appId)) {
                            long j2 = JSONObjectProtectorUtils.getLong(jSONObject, "limit");
                            if (j2 > 0) {
                                j = Config.DEFAULT_MAX_FILE_LENGTH * j2;
                            }
                            return Long.valueOf(j);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.web4.se.fil.FileServiceImpl$userDirLimitedSize$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(th);
                }
            }
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        long jLIZ = ((C440100H7l) aLambdaS535S0200000_10.l1).LIZ();
        Float fValueOf = Float.valueOf(-1.0f);
        if (jLIZ == -1) {
            ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
        } else {
            long jLIZIZ = ((C440100H7l) aLambdaS535S0200000_10.l1).LIZIZ();
            if (jLIZIZ == -1) {
                ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
            } else {
                try {
                    Thread.sleep(360L);
                    kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.sys3.XGetDeviceStatsMethod$getCpuUsage$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (((C440100H7l) aLambdaS535S0200000_10.l1).LIZ() == -1) {
                    ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
                } else {
                    long jLIZIZ2 = ((C440100H7l) aLambdaS535S0200000_10.l1).LIZIZ();
                    if (jLIZIZ2 == -1) {
                        ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
                    } else {
                        long j = jLIZIZ2 - jLIZIZ;
                        if (j > 0) {
                            float f = (r5 - jLIZ) / j;
                            ((C440100H7l) aLambdaS535S0200000_10.l1).f = f;
                            ((Function1) aLambdaS535S0200000_10.l0).invoke(Float.valueOf(f));
                        } else {
                            ((Function1) aLambdaS535S0200000_10.l0).invoke(fValueOf);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r1 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        r1 = r12.getResources();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, "context.resources");
        r3 = r1.getAssets().open("sfw_strategies.json");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        r2 = new java.io.InputStreamReader(r3);
        r0 = new java.io.BufferedReader(r2);
        r1 = kotlin.io.TextStreamsKt.readText(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        r0.close();
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r3 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        r3 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.squirtle.sec.ut.FileUtils", "readAssets", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r3 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        if (r3 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0085, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS535S0200000_10 r12) {
        /*
            java.lang.Object r6 = r12.l0
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            java.lang.Object r12 = r12.l1
            android.content.Context r12 = (android.content.Context) r12
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/lang/Throwable"
            java.lang.String r7 = "readAssets"
            java.lang.String r5 = "c.b.squirtle.sec.ut.FileUtils"
            r4 = 0
            android.content.res.AssetManager r1 = r12.getAssets()     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = ""
            java.lang.String[] r11 = r1.list(r0)     // Catch: java.lang.Throwable -> L72
            java.lang.String r10 = "sfw_strategies.json"
            if (r11 == 0) goto L86
            int r3 = r11.length     // Catch: java.lang.Throwable -> L72
            r2 = 0
            goto L26
        L24:
            int r2 = r2 + 1
        L26:
            if (r2 >= r3) goto L86
            r1 = r11[r2]     // Catch: java.lang.Throwable -> L72
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r10)     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L24
            if (r1 == 0) goto L86
            android.content.res.Resources r1 = r12.getResources()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "context.resources"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L5f
            android.content.res.AssetManager r0 = r1.getAssets()     // Catch: java.lang.Throwable -> L5f
            java.io.InputStream r3 = r0.open(r10)     // Catch: java.lang.Throwable -> L5f
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L5c
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L5c
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5c
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r1 = kotlin.io.TextStreamsKt.readText(r0)     // Catch: java.lang.Throwable -> L5c
            r0.close()     // Catch: java.lang.Throwable -> L5a
            r2.close()     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L85
            goto L67
        L5a:
            r0 = move-exception
            goto L62
        L5c:
            r0 = move-exception
            r1 = r4
            goto L62
        L5f:
            r0 = move-exception
            r3 = r4
            r1 = r4
        L62:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L6b
            if (r3 == 0) goto L85
        L67:
            r3.close()     // Catch: java.lang.Throwable -> L72
            goto L85
        L6b:
            r0 = move-exception
            if (r3 == 0) goto L71
            r3.close()     // Catch: java.lang.Throwable -> L72
        L71:
            throw r0     // Catch: java.lang.Throwable -> L72
        L72:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r7, r8, r9)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L86
            r4 = r1
            goto L86
        L85:
            r4 = r1
        L86:
            r6.element = r4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS535S0200000_10.invoke$9(kotlin.jvm.internal.ALambdaS535S0200000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS535S0200000_10 aLambdaS535S0200000_10) {
        String action;
        int i;
        VideoFloatWindowService videoFloatWindowService = (VideoFloatWindowService) aLambdaS535S0200000_10.l1;
        if (videoFloatWindowService.b == null) {
            videoFloatWindowService.b = new NotificationCompat.Builder(videoFloatWindowService, "BroadcastVideoFloatWindow.notification").build();
        }
        VideoFloatWindowService videoFloatWindowService2 = (VideoFloatWindowService) aLambdaS535S0200000_10.l1;
        videoFloatWindowService2.startForeground(R.id.o2l, videoFloatWindowService2.b);
        Intent intent = (Intent) aLambdaS535S0200000_10.l0;
        if (intent != null && (action = intent.getAction()) != null) {
            VideoFloatWindowService videoFloatWindowService3 = (VideoFloatWindowService) aLambdaS535S0200000_10.l1;
            if (Intrinsics.areEqual(action, "com.bytedance.android.live.broadcast.floatview.video_action.SHOW")) {
                videoFloatWindowService3.getClass();
                ALogger.i("VideoFloatWindowService", "showNotification");
                NewBroadcastMonitor.LJIIL(NewBroadcastMonitor.SERVICE.SERVICE_VIDEO_FLOAT_WINDOW_CHANGE, "service_show_notify");
                ActivityUtil activityUtil = ActivityUtil.LIZ;
                String packageName = videoFloatWindowService3.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                activityUtil.getClass();
                Intent intentLIZ = ActivityUtil.LIZ(videoFloatWindowService3, packageName);
                if (intentLIZ != null) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        i = 201326592;
                    } else {
                        i = 134217728;
                    }
                    PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(videoFloatWindowService3, 0, intentLIZ, i);
                    NotificationCompat.Builder builder = new NotificationCompat.Builder(videoFloatWindowService3, "BroadcastVideoFloatWindow.notification");
                    builder.setSmallIcon(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appIcon());
                    builder.setPriority(1);
                    builder.setOngoing(true);
                    builder.setAutoCancel(true);
                    builder.setWhen(System.currentTimeMillis());
                    builder.setVisibility(1);
                    builder.setCategory("transport");
                    builder.setSound(null);
                    int iAppIcon = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appIcon();
                    builder.setContentTitle(C1621630sBy.LJJIII(R.string.__res_0x7f1190d5));
                    builder.setContentText("正在开播中");
                    builder.setLargeIcon(BitmapFactory.decodeResource(videoFloatWindowService3.getResources(), iAppIcon));
                    builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                    if (SDKVersionUtil.INSTANCE.isAboveJellyBeanMR1()) {
                        builder.setShowWhen(false);
                    }
                    videoFloatWindowService3.b = builder.build();
                    try {
                        videoFloatWindowService3.LIZ();
                        Notification notification = videoFloatWindowService3.b;
                        if (notification != null) {
                            NotificationManagerCompat.from(videoFloatWindowService3.getApplicationContext()).notify(R.id.o2l, notification);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.flo2.vid74", "snot2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } else if (Intrinsics.areEqual(action, "com.bytedance.android.live.broadcast.floatview.video_action.CANCEL")) {
                videoFloatWindowService3.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(BdpAppContext bdpAppContext, com.bytedance.minigame.webglgame.service.file.FileServiceImpl fileServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = fileServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(BdpAppContext bdpAppContext, FileServiceImpl fileServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = fileServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(Context context, NetworkObserveTask networkObserveTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = networkObserveTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS535S0200000_10(LocalVideoUrlModel localVideoUrlModel, LocalVideoUrlModel localVideoUrlModel2, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = localVideoUrlModel;
        this.l1 = localVideoUrlModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(Ref.ObjectRef objectRef, Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = objectRef;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(C458570Hro c458570Hro, AppCompatActivity appCompatActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c458570Hro;
        this.l0 = appCompatActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS535S0200000_10(C440110H7m c440110H7m, C440110H7m c440110H7m2, Function1<? super Float, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c440110H7m;
        this.l0 = c440110H7m2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS535S0200000_10(C458560Hrn c458560Hrn, AppCompatActivity appCompatActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c458560Hrn;
        this.l0 = appCompatActivity;
    }
}
