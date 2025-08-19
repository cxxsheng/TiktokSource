package kotlin.jvm.internal;

import X.C0HAY;
import X.C0HDQ;
import X.C0HDU;
import X.C0HZA;
import X.C0I19;
import X.C0I84;
import X.C0IF6;
import X.C0IF9;
import X.C1740710vI2;
import X.C2374709Cc;
import X.C440360H8l;
import X.C442010HEu;
import X.C442020HEv;
import X.C450750HfC;
import X.C451060Hfh;
import X.C467930IGm;
import X.C817390VvC;
import X.InterfaceC1490310omA;
import X.InterfaceC437720GzH;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.MediaStore;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.aweme.account.weiboauth.WeiboAuth;
import com.bytedance.android.live.broadcast.floatview.VideoFloatWindowService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog;
import com.bytedance.android.push.permission.boot.dialog.SysPermissionDialog;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.ug.legacy.shortcut.ShortcutDeviceAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.AsyncTaskUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.phoneinfo.battery.BatteryView;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.services.BaseSCXService;
import com.bytedance.services.apm.api.IFileUploadCallback;
import com.sina.weibo.sdk.auth.sso.SsoHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskInfoListResponse;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.XiaoyiDonationConfig;
import com.ss.android.ugc.aweme.im.abtest.ImOnlySeeScreenShotExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.process.MainProcessExitMonitor;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class ALambdaS894S0100000_10 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(C0HDU c0hdu, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0hdu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(C0I19 c0i19, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0i19;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(C0I84 c0i84, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0i84;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(C0IF6 c0if6, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0if6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(InterfaceC1490310omA interfaceC1490310omA, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1490310omA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(VideoFloatWindowService videoFloatWindowService, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoFloatWindowService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(BasePermissionBootDialog basePermissionBootDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = basePermissionBootDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(BaseSCXService baseSCXService, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseSCXService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(IFileUploadCallback iFileUploadCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = iFileUploadCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(CertificateTaskViewModel certificateTaskViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = certificateTaskViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS894S0100000_10(Function0 function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l0 = function0;
    }

    public static int LIZ$0(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2069189325);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(ImCameraFragment imCameraFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = imCameraFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        ((BaseSCXService) aLambdaS894S0100000_10.l0).stopForeground(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        File file = (File) obj;
        Function1 function1 = (Function1) aLambdaS894S0100000_10.l0;
        if (function1 != null) {
            function1.invoke(file);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        File file = (File) obj;
        Function1 function1 = (Function1) aLambdaS894S0100000_10.l0;
        if (function1 != null) {
            function1.invoke(file);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS894S0100000_10(Function1 function1, Function1<? super File, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = function1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        if (!C440360H8l.LJII()) {
            ((Function0) aLambdaS894S0100000_10.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        C0IF6 c0if6 = (C0IF6) aLambdaS894S0100000_10.l0;
        System.currentTimeMillis();
        c0if6.getClass();
        C0IF9 c0if9 = ((C0IF6) aLambdaS894S0100000_10.l0).LIZ;
        if (c0if9 != null) {
            c0if9.refresh();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MainProcessExitMonitor mainProcessExitMonitor = MainProcessExitMonitor.LIZ;
            MainProcessExitMonitor.LIZ((Context) aLambdaS894S0100000_10.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        Uri uri = (Uri) obj;
        if (!Intrinsics.areEqual(uri, Uri.EMPTY)) {
            ((Function1) aLambdaS894S0100000_10.l0).invoke(uri);
        } else {
            ((Function1) aLambdaS894S0100000_10.l0).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        Uri uri = (Uri) obj;
        if (uri != null) {
            ImCameraFragment imCameraFragment = (ImCameraFragment) aLambdaS894S0100000_10.l0;
            imCameraFragment.w = uri;
            if (imCameraFragment.u) {
                imCameraFragment.EV(uri);
            } else {
                imCameraFragment.v = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        ALogger.e("VideoFloatWindowService", (Throwable) obj);
        VideoFloatWindowService videoFloatWindowService = (VideoFloatWindowService) aLambdaS894S0100000_10.l0;
        Disposable disposable = videoFloatWindowService.c;
        if (disposable != null) {
            disposable.dispose();
        }
        videoFloatWindowService.d = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        ((IFileUploadCallback) aLambdaS894S0100000_10.l0).onFail(th.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.get(), (InterfaceC437720GzH) aLambdaS894S0100000_10.l0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS894S0100000_10(List list, List<Integer> list2) {
        super(1);
        this.$t = list2;
        this.l0 = list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        SsoHandler ssoHandler = ((WeiboAuth) aLambdaS894S0100000_10.l0).LIZLLL;
        if (ssoHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSsoHandler");
            ssoHandler = null;
        }
        C467930IGm c467930IGm = ((WeiboAuth) aLambdaS894S0100000_10.l0).LIZJ;
        KProperty<Object> property = WeiboAuth.LJ[0];
        c467930IGm.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        ssoHandler.authorize((WeiboAuth) c467930IGm.LIZ.get());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        boolean z;
        C0HDQ it = (C0HDQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.LIZ.get(), (C0HDU) aLambdaS894S0100000_10.l0) && it.LIZ.get() != null) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ShortcutDeviceAdapterUtil.LIZIZ = true;
            ALog.d("UgShortCutHelper", "getAppEnterBackgroundOb");
        } else {
            ALog.d("UgShortCutHelper", "hot lunch");
            ((Function0) aLambdaS894S0100000_10.l0).invoke();
            Disposable disposable = ShortcutDeviceAdapterUtil.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            ShortcutDeviceAdapterUtil.LIZIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        boolean z;
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.get(), (InterfaceC1490310omA) aLambdaS894S0100000_10.l0) && it.get() != null) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        final Context context = (Context) aLambdaS894S0100000_10.l0;
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            System.currentTimeMillis();
        }
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        if (!StringUtils.isEmpty(deviceidManager.tryGetClientId()) && !StringUtils.isEmpty(deviceidManager.tryGetDeviceId())) {
            AsyncTaskUtils.executeAsyncTask(new PthreadAsyncTask<Void, Void, Void>() { // from class: X.0HcQ
                @Override // android.os.AsyncTask
                public final Object doInBackground(Object[] params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Context context2 = context;
                    Map<String, String> mapTryGetSSIDs = DeviceidManager.INSTANCE.tryGetSSIDs();
                    if (context2 != null && mapTryGetSSIDs != null) {
                        Logger.debug();
                        try {
                            C2177631A4g.LIZIZ(1, context2, StringUtils.mapToString(mapTryGetSSIDs));
                            return null;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ttn.ut.MultiProcessFileUtils", "saveSSIDs", "java/lang/Exception", ProfileManager.VERSION);
                            return null;
                        }
                    }
                    return null;
                }
            }, new Void[0]);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        boolean z;
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.get(), (InterfaceC1490310omA) aLambdaS894S0100000_10.l0) && it.get() != null) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        boolean z;
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.get(), (InterfaceC1490310omA) aLambdaS894S0100000_10.l0) && it.get() != null) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            MainProcessExitMonitor mainProcessExitMonitor = MainProcessExitMonitor.LIZ;
            Handler handler = (Handler) MainProcessExitMonitor.LIZJ.getValue();
            final Context context = (Context) aLambdaS894S0100000_10.l0;
            handler.postDelayed(new Runnable() { // from class: X.0HEo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppMonitorProcessHelper processHelper = AppMonitor.INSTANCE.getProcessHelper();
                    if (processHelper != null && !processHelper.LJI()) {
                        MainProcessExitMonitor mainProcessExitMonitor2 = MainProcessExitMonitor.LIZ;
                        MainProcessExitMonitor.LIZ(context);
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) throws JSONException {
        if (((Boolean) obj).booleanValue()) {
            C0HZA.LIZIZ(((BasePermissionBootDialog) aLambdaS894S0100000_10.l0).TAG, "[fromBackgroundToForeground]success open system permission");
            Application application = C0HAY.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(application, "AppProvider.getApp()");
            String strLIZ = C450750HfC.LIZ(application);
            PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
            C451060Hfh eventCommonParam = ((BasePermissionBootDialog) aLambdaS894S0100000_10.l0).getEventCommonParam();
            if (eventCommonParam == null) {
                Intrinsics.throwNpe();
            }
            permissionBootEventServiceImpl.onAuthStatusChangeEvent(eventCommonParam, strLIZ);
        } else {
            C0HZA.LIZIZ(((BasePermissionBootDialog) aLambdaS894S0100000_10.l0).TAG, "[fromBackgroundToForeground]failed open system permission");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        boolean z;
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.get() != null && !Intrinsics.areEqual(it.get(), (InterfaceC437720GzH) aLambdaS894S0100000_10.l0)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(C817390VvC c817390VvC, int i) {
        super(1);
        this.$t = i;
        this.l0 = c817390VvC;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(11);
            int i2 = calendar.get(12);
            XiaoyiDonationConfig.DonationConfig donationConfigLIZ = XiaoyiDonationConfig.LIZ();
            if (SettingsManager.getInstance().getBooleanValue("donate_start_end_time_opt", false) || i > donationConfigLIZ.getDonationStartHour() || (i == donationConfigLIZ.getDonationStartHour() && i2 >= donationConfigLIZ.getDonationStartMin())) {
                DonationCenterImpl.a.LJ((C0I19) aLambdaS894S0100000_10.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) throws JSONException {
        if (((Boolean) obj).booleanValue()) {
            C0HZA.LIZIZ(((SysPermissionDialog) aLambdaS894S0100000_10.l0).TAG, "[onDialogDismiss]success open system permission");
            ((SysPermissionDialog) aLambdaS894S0100000_10.l0).onAgree(false);
            Application application = C0HAY.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(application, "AppProvider.getApp()");
            String strLIZ = C450750HfC.LIZ(application);
            PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
            C451060Hfh eventCommonParam = ((SysPermissionDialog) aLambdaS894S0100000_10.l0).getEventCommonParam();
            if (eventCommonParam == null) {
                Intrinsics.throwNpe();
            }
            permissionBootEventServiceImpl.onAuthStatusChangeEvent(eventCommonParam, strLIZ);
        } else {
            C0HZA.LIZIZ(((SysPermissionDialog) aLambdaS894S0100000_10.l0).TAG, "[onDialogDismiss]failed open system permission");
            ((SysPermissionDialog) aLambdaS894S0100000_10.l0).onReject();
        }
        ((SysPermissionDialog) aLambdaS894S0100000_10.l0).release();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l0 = uri;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        boolean z;
        String str;
        C442010HEu it = (C442010HEu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0I84 c0i84 = (C0I84) aLambdaS894S0100000_10.l0;
        int i = it.LIZ;
        int i2 = it.LIZIZ;
        int i3 = it.LIZJ;
        c0i84.getClass();
        int i4 = (i2 * 100) / i;
        Query queryFind = c0i84.getQuery().find(R.id.dt9);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i4);
        sb.append('%');
        queryFind.text(StringBuilderCache.release(sb));
        View view = queryFind.view();
        BatteryView batteryView = (BatteryView) c0i84.getQuery().find(R.id.dt__res_0x7f0a1d01).view();
        if (i3 != 2 && i3 != 5) {
            z = false;
        } else {
            z = true;
        }
        float f = i2 / i;
        if (f > 1.0f) {
            f = 1.0f;
        }
        batteryView.b = f;
        batteryView.c = z;
        batteryView.LIZ();
        batteryView.invalidate();
        StringBuilder sb2 = StringBuilderCache.get();
        if (z) {
            str = "充电中，";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("电量百分之");
        sb2.append(i4);
        batteryView.setContentDescription(StringBuilderCache.release(sb2));
        view.setContentDescription(batteryView.getContentDescription());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        List<CertificateTaskStruct> downloadInfos = ((CertificateTaskInfoListResponse) obj).getDownloadInfos();
        ((CertificateTaskViewModel) aLambdaS894S0100000_10.l0).d.clear();
        if (downloadInfos != null) {
            ((CertificateTaskViewModel) aLambdaS894S0100000_10.l0).d.addAll(downloadInfos);
        }
        try {
            Cursor cursorLIZIZ = C2374709Cc.LIZIZ(((CertificateTaskViewModel) aLambdaS894S0100000_10.l0).c);
            if (cursorLIZIZ != null) {
                CertificateTaskViewModel certificateTaskViewModel = (CertificateTaskViewModel) aLambdaS894S0100000_10.l0;
                Throwable th = null;
                try {
                    if (cursorLIZIZ.moveToFirst()) {
                        do {
                            String string = cursorLIZIZ.getString(LIZ$0(cursorLIZIZ, "downloadId"));
                            int i = cursorLIZIZ.getInt(LIZ$0(cursorLIZIZ, "status"));
                            CopyOnWriteArrayList<CertificateTaskStruct> copyOnWriteArrayList = certificateTaskViewModel.d;
                            ArrayList arrayList = new ArrayList();
                            Iterator<CertificateTaskStruct> it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                CertificateTaskStruct next = it.next();
                                if (Intrinsics.areEqual(next.getDownloadId(), string)) {
                                    arrayList.add(next);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                CertificateTaskStruct certificateTaskStruct = (CertificateTaskStruct) it2.next();
                                certificateTaskStruct.setStatus(i);
                                certificateTaskStruct.setFileUrl(cursorLIZIZ.getString(LIZ$0(cursorLIZIZ, "fileUrl")));
                                arrayList2.add(Unit.INSTANCE);
                            }
                        } while (cursorLIZIZ.moveToNext());
                    }
                    CloseableKt.closeFinally(cursorLIZIZ, null);
                } finally {
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.CertificateTaskViewModel$refreshList$disposable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ((CertificateTaskViewModel) aLambdaS894S0100000_10.l0).dl1();
        CertificateTaskViewModel certificateTaskViewModel2 = (CertificateTaskViewModel) aLambdaS894S0100000_10.l0;
        certificateTaskViewModel2.cl1(certificateTaskViewModel2.d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) {
        boolean z;
        String str;
        C442020HEv c442020HEv = (C442020HEv) obj;
        C817390VvC c817390VvC = (C817390VvC) aLambdaS894S0100000_10.l0;
        int i = c442020HEv.LIZ;
        int i2 = c442020HEv.LIZIZ;
        int i3 = c442020HEv.LIZJ;
        c817390VvC.getClass();
        int i4 = (i2 * 100) / i;
        Query queryFind = c817390VvC.getQuery().find(R.id.p69);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i4);
        sb.append('%');
        queryFind.text(StringBuilderCache.release(sb));
        View view = queryFind.view();
        com.ss.android.ugc.aweme.longervideo.landscape.view.BatteryView batteryView = (com.ss.android.ugc.aweme.longervideo.landscape.view.BatteryView) c817390VvC.getQuery().find(R.id.p6__res_0x7f0a6b46).view();
        if (i3 != 2 && i3 != 5) {
            z = false;
        } else {
            z = true;
        }
        float f = i2 / i;
        if (f > 1.0f) {
            f = 1.0f;
        }
        batteryView.b = f;
        batteryView.c = z;
        batteryView.LIZ();
        batteryView.invalidate();
        StringBuilder sb2 = StringBuilderCache.get();
        if (z) {
            str = "充电中，";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("电量百分之");
        sb2.append(i4);
        batteryView.setContentDescription(StringBuilderCache.release(sb2));
        view.setContentDescription(batteryView.getContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(WeiboAuth weiboAuth, int i) {
        super(1);
        this.$t = i;
        this.l0 = weiboAuth;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS894S0100000_10 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS894S0100000_10.invoke$12(kotlin.jvm.internal.ALambdaS894S0100000_10, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS894S0100000_10 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS894S0100000_10.invoke$13(kotlin.jvm.internal.ALambdaS894S0100000_10, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x008a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS894S0100000_10 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS894S0100000_10.invoke$18(kotlin.jvm.internal.ALambdaS894S0100000_10, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS894S0100000_10 aLambdaS894S0100000_10, Object obj) throws Throwable {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        boolean z;
        boolean z2;
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0IF6 c0if6 = (C0IF6) aLambdaS894S0100000_10.l0;
        c0if6.getClass();
        IMLog.i("ScreenshotManager getPicPath start");
        String str = "_data";
        String[] strArr = {"date_added", "_data"};
        try {
            Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
            Lazy lazy = ImOnlySeeScreenShotExp.LIZ;
            if (((Boolean) lazy.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 29 && RomUtils.isHonorRom()) {
                EXTERNAL_CONTENT_URI = MediaStore.Images.Media.getContentUri("external_primary");
                Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "getContentUri(...)");
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(C1740710vI2.LIZJ().getContentResolver(), EXTERNAL_CONTENT_URI, strArr, null, null, "date_modified desc");
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    int count = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount();
                    int i = c0if6.LIZLLL;
                    if (i == 0) {
                        c0if6.LIZLLL = count;
                    } else if (i >= count) {
                        try {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            return "";
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.scr1.scr9", "gpicpat", "java/lang/Exception", ProfileManager.VERSION);
                            return "";
                        }
                    }
                    c0if6.LIZLLL = count;
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        if (((Boolean) lazy.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 29 && RomUtils.isHonorRom()) {
                            str = "relative_path";
                        }
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(C0IF6.LIZJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, str));
                        long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(C0IF6.LIZJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "date_added"));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ScreenshotManager getPicPath pathKey ");
                        sb.append(str);
                        sb.append(' ');
                        sb.append(string);
                        sb.append(' ');
                        sb.append(j);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (System.currentTimeMillis() - (j * 1000) >= 6500) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            Intrinsics.checkNotNull(string);
                            Locale ROOT = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                            String lowerCase = string.toLowerCase(ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            String[] strArr2 = C0IF6.LJ;
                            int length = strArr2.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    String str2 = strArr2[i2];
                                    Locale ROOT2 = Locale.ROOT;
                                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                                    String lowerCase2 = str2.toLowerCase(ROOT2);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                                        i2++;
                                    } else {
                                        z2 = true;
                                        break;
                                    }
                                } else {
                                    z2 = false;
                                    break;
                                }
                            }
                            if (z2) {
                                try {
                                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                    return string;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.ut.scr1.scr9", "gpicpat", "java/lang/Exception", ProfileManager.VERSION);
                                    return string;
                                }
                            }
                        }
                    }
                    try {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return "";
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.ut.scr1.scr9", "gpicpat", "java/lang/Exception", ProfileManager.VERSION);
                        return "";
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                        try {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            throw th;
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.ut.scr1.scr9", "gpicpat", "java/lang/Exception", ProfileManager.VERSION);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(InterfaceC437720GzH interfaceC437720GzH, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC437720GzH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS894S0100000_10(SysPermissionDialog sysPermissionDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = sysPermissionDialog;
    }
}
