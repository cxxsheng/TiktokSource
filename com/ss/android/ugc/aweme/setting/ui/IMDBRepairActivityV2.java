package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1314904yW;
import X.C562580LvB;
import X.InterfaceC20451314tY;
import X.InterfaceC20451414tZ;
import X.InterfaceC562520Lv5;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS541S0100000_13;
import Y.ACallableS25S0110000_13;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSettingV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS200S0101000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class IMDBRepairActivityV2 extends C0XE4 implements InterfaceC20451314tY, InterfaceC20451414tZ {
    public static final C562580LvB Companion = new C562580LvB();
    public static boolean firstTryRepair = true;
    public long appCacheSizeKb;
    public Job cleanAppCacheJob;
    public TextView dbErrorHint;
    public TextView dbRepairDetail;
    public TextView dbRepairTitle;
    public boolean disableHandleRepairState;
    public boolean disableHandleResumeState;
    public boolean diskFull;
    public int enterFrom;
    public boolean hasAlreadyRestarted;
    public boolean hasCleanedAppCacheSpace;
    public boolean hasCleanedAppDiskSpace;
    public ImageView icon;
    public boolean isFromServiceTool;
    public boolean isLoadingAndDiscardResume;
    public boolean isNetAvailable;
    public boolean isRepairing;
    public DmtStatusView mStatusView;
    public long needCleanSizeKb;
    public boolean needRepair;
    public Job prepareAppCacheCleanJob;
    public ProgressBar progressBar;
    public ObjectAnimator progressBarAnimator;
    public int pullDataFailedCount;
    public final Handler refreshHandler;
    public final Lazy repairModel$delegate;
    public int repairReason;
    public Job resumeJob;
    public DmtButton startRepairBtn;
    public long startTime;
    public View statusBar;
    public TextTitleBar titleBar;
    public final int progressLimit = 98;
    public JSONObject eventParametersJSON = new JSONObject();
    public int currentState = -1;
    public String pausedError = "";
    public boolean hasEnoughSpace = true;
    public final MutableLiveData<Integer> repairedDbState = new MutableLiveData<>();
    public final MutableLiveData<Integer> resumeStateLiveData = new MutableLiveData<>(0);
    public final MutableLiveData<Integer> changeStateLiveData = new MutableLiveData<>();

    @JvmStatic
    public static final void logAction(int i, int i2, int i3, JSONObject jSONObject) {
        Companion.getClass();
        C562580LvB.LIZ(i, i2, i3, jSONObject);
    }

    public boolean com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onStop$___twin___() {
        super.onStop();
    }

    @Override // X.C0XE4
    public int getLayout() {
        return R.layout.__res_0x7f0d3266;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        super.finish();
        cancelJob();
    }

    public final InterfaceC562520Lv5 getRepairModel() {
        return (InterfaceC562520Lv5) this.repairModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getRepairModel().LIZIZ();
        cancelJob();
    }

    private final boolean canOpenSoragePageSystem() {
        if (Build.VERSION.SDK_INT < 26 || StringsKt__StringsJVMKt.equals(Build.BRAND, "xiaomi", true) || OSUtils.isMIUI()) {
            return false;
        }
        return true;
    }

    private final void cancelJob() {
        Job job = this.prepareAppCacheCleanJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.cleanAppCacheJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.prepareAppCacheCleanJob = null;
        this.cleanAppCacheJob = null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.needRepair && !this.isRepairing) {
            C562580LvB c562580LvB = Companion;
            int leaveStatus = getLeaveStatus();
            JSONObject jSONObject = this.eventParametersJSON;
            c562580LvB.getClass();
            C562580LvB.LIZ(2, -1, leaveStatus, jSONObject);
            super.onBackPressed();
            return;
        }
        showQuitDialog();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    private final void onInitCleanAppCacheState() {
        this.disableHandleResumeState = true;
        Job job = this.resumeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.resumeJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new C2433711(null), 2, null);
    }

    private final void onInitCleanDiskCacheState() {
        this.disableHandleResumeState = true;
        Job job = this.resumeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.resumeJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new C2433721(null), 2, null);
    }

    private final void prepareCacheCleanJob() {
        try {
            trySendResultInfoIfNeeded(2, 1, null);
            trySendResultInfoIfNeeded(6, 1, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "pre2cacle1job", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.prepareAppCacheCleanJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2433732(null), 2, null);
    }

    private final void showQuitDialog() {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
        duxAlertDialogBuilder.title(R.string.__res_0x7f117c03);
        duxAlertDialogBuilder.LJIIL(R.string.__res_0x7f117c02, new ACListenerS541S0100000_13((Object) this, 22), ButtonStyleController.TextColorType.Negative);
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f117bfa, new ALambdaS950S0100000_13(this, 75));
        duxAlertDialogBuilder.cancelable(false);
        duxAlertDialogBuilder.show();
    }

    public final void cleanAppCache() {
        this.hasCleanedAppCacheSpace = true;
        try {
            this.eventParametersJSON.putOpt("has_clean_app_cache", Boolean.TRUE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "cle1appca", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.disableHandleResumeState = true;
        Job job = this.cleanAppCacheJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.cleanAppCacheJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2, null);
    }

    public void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onResume$___twin___() {
        Integer value;
        super.onResume();
        if (!this.isRepairing && !this.disableHandleResumeState && !this.isLoadingAndDiscardResume && (value = this.resumeStateLiveData.getValue()) != null && value.intValue() != 0) {
            handleOnResume(value.intValue());
        }
    }

    public final boolean isBasicDiskEnough() {
        try {
            if (DeviceInfo.getAvailableInternalStorageSize() > getRepairModel().LIZ()) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "isbas3dis3eno", "java/lang/Throwable", ProfileManager.VERSION);
            return this.hasEnoughSpace;
        }
    }

    public IMDBRepairActivityV2() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IMDBRepairActivityV2_<init>_refreshHandler");
        this.refreshHandler = transmitHandler;
        this.repairModel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(398));
    }

    private final void changeToRepairTimeOut() {
        if (this.currentState != 1) {
            return;
        }
        this.currentState = 4;
        getRepairModel().LJJI(true);
        C562580LvB c562580LvB = Companion;
        int leaveStatus = getLeaveStatus();
        JSONObject jSONObject = this.eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(1, 9, leaveStatus, jSONObject);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        duxAlertDialogBuilder.title(getString(R.string.__res_0x7f117c09, appContextManager.getStringAppName()));
        duxAlertDialogBuilder.message(R.string.__res_0x7f117cf2);
        String string = getString(R.string.__res_0x7f117c06, appContextManager.getStringAppName());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string, new ALambdaS939S0100000_2(this, 68));
        duxAlertDialogBuilder.cancelable(false);
        duxAlertDialogBuilder.show();
    }

    public final int getLeaveStatus() {
        Integer value = this.repairedDbState.getValue();
        if (value != null) {
            int iIntValue = value.intValue();
            if (iIntValue == 1) {
                return 205;
            }
            if (iIntValue == 4) {
                return 207;
            }
            if (iIntValue == 3) {
                return 206;
            }
            if (iIntValue == 0) {
                return 208;
            }
            return 210;
        }
        if (this.needRepair) {
            if (this.isRepairing) {
                return 204;
            }
            if (this.hasCleanedAppDiskSpace) {
                return 203;
            }
            if (this.hasCleanedAppCacheSpace) {
                return 202;
            }
            return CameraPositionSearchWaitTime.DEFAULT;
        }
        return 201;
    }

    public final void openStoragePage() {
        this.hasCleanedAppDiskSpace = true;
        try {
            this.eventParametersJSON.putOpt("has_clean_disk_cache", Boolean.TRUE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "opsto2pag", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (canOpenSoragePageSystem()) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.INTERNAL_STORAGE_SETTINGS");
                if (Build.VERSION.SDK_INT >= 26) {
                    intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
                    intent.putExtra("android.provider.extra.CHANNEL_ID", getApplicationInfo().uid);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.imd2", "opsto2pag", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent("android.settings.SETTINGS"));
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent("android.settings.SETTINGS"));
    }

    public final void updateCleanAppCacheBtn() {
        String str;
        try {
            String strConvertKBToHumanReadable = convertKBToHumanReadable(this.appCacheSizeKb);
            String tips_btn_clean = IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_btn_clean();
            Object[] objArr = new Object[1];
            if (StringExtKt.isNotNullOrEmpty(strConvertKBToHumanReadable)) {
                str = "(" + strConvertKBToHumanReadable + ')';
            } else {
                str = "";
            }
            objArr[0] = str;
            String str2 = String.format(tips_btn_clean, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            DmtButton dmtButton = this.startRepairBtn;
            if (dmtButton != null) {
                dmtButton.setText(str2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "ucle1appcabt", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void updateNeedCleanDiskDesc() {
        try {
            if (this.needCleanSizeKb > 0) {
                TextView textView = this.dbRepairDetail;
                if (textView != null) {
                    String str = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_desc_clean_app_cache(), Arrays.copyOf(new Object[]{convertKBToHumanReadable(this.needCleanSizeKb), AppContextManager.INSTANCE.getStringAppName()}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                    return;
                }
                return;
            }
            TextView textView2 = this.dbRepairDetail;
            if (textView2 != null) {
                textView2.setText(getString(R.string.__res_0x7f117cf3, AppContextManager.INSTANCE.getStringAppName()));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "uneecle1dis3des1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private final void initRepairPageAfterCleanDisk() {
        this.startTime = 0L;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 != null) {
            progressBar2.setVisibility(4);
        }
        TextView textView = this.dbRepairDetail;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextTitleBar textTitleBar = this.titleBar;
        if (textTitleBar != null) {
            textTitleBar.setVisibility(0);
        }
        TextView textView2 = this.dbRepairDetail;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        DmtButton dmtButton = this.startRepairBtn;
        if (dmtButton != null) {
            dmtButton.setVisibility(0);
        }
        TextView textView3 = this.dbRepairTitle;
        if (textView3 != null) {
            String str = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_title_disk_enough_to_repair(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setText(str);
        }
        TextView textView4 = this.dbRepairDetail;
        if (textView4 != null) {
            String str2 = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_desc_disk_enough_db_error(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView4.setText(str2);
        }
        ImageView imageView = this.icon;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0857af);
        }
        DmtButton dmtButton2 = this.startRepairBtn;
        if (dmtButton2 != null) {
            dmtButton2.setText(getResources().getString(R.string.__res_0x7f117bf9));
        }
        DmtButton dmtButton3 = this.startRepairBtn;
        if (dmtButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2.initRepairPageAfterCleanDisk.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2433681.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2433681 viewOnClickListenerC2433681, View view) throws JSONException {
                    String simpleName;
                    if (!NetworkUtils.isNetworkAvailable(IMDBRepairActivityV2.this)) {
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(IMDBRepairActivityV2.this);
                        duxAlertDialogBuilder.title(R.string.__res_0x7f117bf8);
                        duxAlertDialogBuilder.message(R.string.__res_0x7f117bf6);
                        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f117bf5, AFLambdaS417S0000000_4.get$arr$(108));
                        duxAlertDialogBuilder.cancelable(false);
                        duxAlertDialogBuilder.show();
                    } else {
                        IMDBRepairActivityV2 iMDBRepairActivityV2 = IMDBRepairActivityV2.this;
                        if (!iMDBRepairActivityV2.isRepairing) {
                            C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
                            int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
                            JSONObject jSONObject = IMDBRepairActivityV2.this.eventParametersJSON;
                            c562580LvB.getClass();
                            C562580LvB.LIZ(3, -1, leaveStatus, jSONObject);
                            IMDBRepairActivityV2.this.repair(IMDBRepairActivityV2.firstTryRepair);
                        } else {
                            C562580LvB c562580LvB2 = IMDBRepairActivityV2.Companion;
                            JSONObject jSONObject2 = iMDBRepairActivityV2.eventParametersJSON;
                            c562580LvB2.getClass();
                            C562580LvB.LIZ(3, 104, 209, jSONObject2);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2433681.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$initRepairPageAfterCleanDisk$1", "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2$initRepairPageAfterCleanDisk$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        TextTitleBar textTitleBar2 = this.titleBar;
        if (textTitleBar2 != null) {
            textTitleBar2.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2.initRepairPageAfterCleanDisk.2
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(IMDBRepairActivityV2.this);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f117c03);
                    duxAlertDialogBuilder.LJIIL(R.string.__res_0x7f117c02, new ACListenerS541S0100000_13((Object) IMDBRepairActivityV2.this, 20), ButtonStyleController.TextColorType.Negative);
                    duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f117bfa, new ALambdaS950S0100000_13(IMDBRepairActivityV2.this, 73));
                    duxAlertDialogBuilder.show();
                }
            });
        }
    }

    private final void initRestartAppPageAfterCleanDisk() {
        this.startTime = 0L;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        getRepairModel().LJFF(Boolean.TRUE);
        DmtButton dmtButton = this.startRepairBtn;
        if (dmtButton != null) {
            dmtButton.setClickable(true);
        }
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 != null) {
            progressBar2.setVisibility(4);
        }
        TextView textView = this.dbRepairDetail;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextTitleBar textTitleBar = this.titleBar;
        if (textTitleBar != null) {
            textTitleBar.setVisibility(0);
        }
        TextView textView2 = this.dbRepairDetail;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        DmtButton dmtButton2 = this.startRepairBtn;
        if (dmtButton2 != null) {
            dmtButton2.setVisibility(0);
        }
        TextView textView3 = this.dbRepairTitle;
        if (textView3 != null) {
            String str = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_title_disk_enough_to_repair(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setText(str);
        }
        TextView textView4 = this.dbRepairDetail;
        if (textView4 != null) {
            String str2 = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_desc_disk_enough_to_repair(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView4.setText(str2);
        }
        ImageView imageView = this.icon;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0857af);
        }
        DmtButton dmtButton3 = this.startRepairBtn;
        if (dmtButton3 != null) {
            String str3 = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_btn_restart_app(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            dmtButton3.setText(str3);
        }
        C562580LvB c562580LvB = Companion;
        int leaveStatus = getLeaveStatus();
        JSONObject jSONObject = this.eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(11, -1, leaveStatus, jSONObject);
        DmtButton dmtButton4 = this.startRepairBtn;
        if (dmtButton4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton4, new ACListenerS40S0100000_2(this, 3793));
        }
        TextTitleBar textTitleBar2 = this.titleBar;
        if (textTitleBar2 != null) {
            textTitleBar2.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2.initRestartAppPageAfterCleanDisk.2
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(IMDBRepairActivityV2.this);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f117c03);
                    duxAlertDialogBuilder.LJIIL(R.string.__res_0x7f117c02, new ACListenerS541S0100000_13((Object) IMDBRepairActivityV2.this, 21), ButtonStyleController.TextColorType.Negative);
                    duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f117bfa, new ALambdaS950S0100000_13(IMDBRepairActivityV2.this, 74));
                    duxAlertDialogBuilder.show();
                }
            });
        }
    }

    @Override // X.C0XE4
    public void init() {
        ViewGroup.LayoutParams layoutParams;
        super.init();
        this.startRepairBtn = (DmtButton) findViewById(R.id.fpm);
        this.progressBar = (ProgressBar) findViewById(R.id.fpx);
        this.titleBar = (TextTitleBar) findViewById(R.id.fpq);
        this.dbRepairDetail = (TextView) findViewById(R.id.fpw);
        this.dbRepairTitle = (TextView) findViewById(R.id.fps);
        this.statusBar = findViewById(R.id.status_bar);
        this.mStatusView = (DmtStatusView) findViewById(R.id.uje);
        this.icon = (ImageView) findViewById(R.id.fpk);
        this.dbErrorHint = (TextView) findViewById(R.id.fpv);
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            this.progressBarAnimator = ObjectAnimator.ofInt(progressBar, "progress", this.progressLimit);
        }
        ObjectAnimator objectAnimator = this.progressBarAnimator;
        if (objectAnimator != null) {
            objectAnimator.setDuration(getRepairModel().LJIILIIL());
        }
        ObjectAnimator objectAnimator2 = this.progressBarAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.setInterpolator(new DecelerateInterpolator());
        }
        View view = this.statusBar;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = StatusBarUtil.getStatusBarHeight();
            }
        } else {
            layoutParams = null;
        }
        View view2 = this.statusBar;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        TextTitleBar textTitleBar = this.titleBar;
        if (textTitleBar != null) {
            textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2.init.2
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view3) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view3) throws JSONException {
                    IMDBRepairActivityV2 iMDBRepairActivityV2 = IMDBRepairActivityV2.this;
                    if (!iMDBRepairActivityV2.needRepair) {
                        iMDBRepairActivityV2.trySendResultInfoIfNeeded(1, null, null);
                        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
                        int leaveStatus = IMDBRepairActivityV2.this.getLeaveStatus();
                        JSONObject jSONObject = IMDBRepairActivityV2.this.eventParametersJSON;
                        c562580LvB.getClass();
                        C562580LvB.LIZ(6, -1, leaveStatus, jSONObject);
                        IMDBRepairActivityV2.this.finish();
                        return;
                    }
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(iMDBRepairActivityV2);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f117c03);
                    duxAlertDialogBuilder.LJIIL(R.string.__res_0x7f117c02, new ACListenerS541S0100000_13((Object) IMDBRepairActivityV2.this, 18), ButtonStyleController.TextColorType.Negative);
                    duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f117bfa, new ALambdaS950S0100000_13(IMDBRepairActivityV2.this, 71));
                    duxAlertDialogBuilder.show();
                }
            });
        }
    }

    public final void hideLoading(PopupToast popupToast) {
        this.isLoadingAndDiscardResume = false;
        popupToast.hidePopupToast();
    }

    private final void handleOnResume(int i) {
        if (i == 9) {
            this.resumeStateLiveData.setValue(9);
        }
    }

    @Override // X.InterfaceC20451314tY
    public void onResult(final boolean z) {
        this.refreshHandler.post(new Runnable(this) { // from class: X.0Lv9
            public CallbackRunnable _d_p;
            public final /* synthetic */ IMDBRepairActivityV2 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    this.b.switchState(3);
                } else {
                    this.b.switchState(2);
                }
            }
        });
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(IMDBRepairActivityV2 iMDBRepairActivityV2) {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(iMDBRepairActivityV2);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(iMDBRepairActivityV2.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_BstHook_onResume(IMDBRepairActivityV2 iMDBRepairActivityV2) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(iMDBRepairActivityV2);
        iMDBRepairActivityV2.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_BstHook_onStart(IMDBRepairActivityV2 iMDBRepairActivityV2) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(iMDBRepairActivityV2);
        iMDBRepairActivityV2.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onStart$___twin___();
    }

    public final void showSimpleDiskCleanDialog(int i) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
        duxAlertDialogBuilder.title(R.string.__res_0x7f117ce8);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f117cf1, new ALambdaS200S0101000_13(i, this, 4));
        duxAlertDialogBuilder.cancelable(false);
        duxAlertDialogBuilder.show();
    }

    public final void transformResumeState(int i) {
        if (i != 0) {
            switch (i) {
                case 9:
                    onInitCleanDiskCacheState();
                    break;
                case 10:
                    initRestartAppPageAfterCleanDisk();
                    break;
                case 11:
                    initRepairPageAfterCleanDisk();
                    break;
            }
            return;
        }
        onInitCleanAppCacheState();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$handleRepairDbState$2", f = "IMDBRepairActivityV2.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$handleRepairDbState$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2433652 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $remainDuration;
        public int label;
        public final /* synthetic */ IMDBRepairActivityV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433652(long j, IMDBRepairActivityV2 iMDBRepairActivityV2, Continuation<? super C2433652> continuation) {
            super(2, continuation);
            this.$remainDuration = j;
            this.this$0 = iMDBRepairActivityV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433652(this.$remainDuration, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long j = this.$remainDuration - 10;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.forDelayFinishUi(true);
            return Unit.INSTANCE;
        }
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(IMDBRepairActivityV2 iMDBRepairActivityV2) {
        iMDBRepairActivityV2.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(iMDBRepairActivityV2.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private final PopupToast showLoading(int i) {
        this.isLoadingAndDiscardResume = true;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d0c5d, (ViewGroup) null);
        PopupToast popupToast = new PopupToast(this, viewInflate);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        if (textView != null) {
            textView.setText(getString(i));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab).setVisibility(8);
        popupToast.LIZ();
        popupToast.showToast();
        return popupToast;
    }

    @Override // X.InterfaceC20451414tZ
    public void onRepairDBState(int i) {
        IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRepairDBState V2 state=");
        sb.append(i);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Integer value = this.repairedDbState.getValue();
        if (value == null || value.intValue() != i) {
            this.repairedDbState.postValue(Integer.valueOf(i));
        }
    }

    public final void repair(boolean z) throws JSONException {
        if (this.isRepairing) {
            return;
        }
        this.isRepairing = true;
        trySendResultInfoIfNeeded(4, 1, null);
        getRepairModel().LJFF(Boolean.FALSE);
        this.disableHandleResumeState = true;
        switchState(1);
        Task.callInBackground(new ACallableS25S0110000_13(this, z, 6));
    }

    public final void switchState(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            changeToRepairTimeOut();
                            return;
                        }
                        return;
                    }
                    finishRepair(true, 103, false);
                    return;
                }
                finishRepair(false, 102, false);
                return;
            }
            startRepair(false);
            return;
        }
        initPage(this.diskFull, this.hasEnoughSpace);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$handleRepairDbState$1", f = "IMDBRepairActivityV2.kt", i = {}, l = {474}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$handleRepairDbState$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMDBRepairActivityV2.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long jLJIILIIL = IMDBRepairActivityV2.this.getRepairModel().LJIILIIL();
                this.label = 1;
                if (DelayKt.delay(jLJIILIIL, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Integer value = IMDBRepairActivityV2.this.repairedDbState.getValue();
            if (value != null && value.intValue() == 1) {
                TextView textView = IMDBRepairActivityV2.this.dbRepairTitle;
                if (textView != null) {
                    textView.setText(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_title_recover_soon());
                }
                TextView textView2 = IMDBRepairActivityV2.this.dbRepairDetail;
                if (textView2 != null) {
                    String str = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_desc_recover_soon(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView2.setText(str);
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final String convertKBToHumanReadable(long j) {
        if (j <= 0) {
            return "";
        }
        long j2 = 1024;
        long j3 = j / j2;
        long j4 = j3 / j2;
        long j5 = j4 / j2;
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        if (j5 >= 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(decimalFormat.format(j5));
            sb.append("TB");
            return StringBuilderCache.release(sb);
        }
        if (j4 >= 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(decimalFormat.format(j4));
            sb2.append("GB");
            return StringBuilderCache.release(sb2);
        }
        if (j3 >= 1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(decimalFormat.format(j3));
            sb3.append("MB");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(decimalFormat.format(j));
        sb4.append("KB");
        return StringBuilderCache.release(sb4);
    }

    private final String convertMBToHumanReadable(long j) {
        if (j <= 0) {
            return "";
        }
        long j2 = 1024;
        long j3 = j / j2;
        long j4 = j3 / j2;
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        if (j4 >= 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(decimalFormat.format(j4));
            sb.append("TB");
            return StringBuilderCache.release(sb);
        }
        if (j3 >= 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(decimalFormat.format(j3));
            sb2.append("GB");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(decimalFormat.format(j));
        sb3.append("MB");
        return StringBuilderCache.release(sb3);
    }

    public final void onClickRestartApp(int i) {
        cancelJob();
        C562580LvB c562580LvB = Companion;
        int leaveStatus = getLeaveStatus();
        JSONObject jSONObject = this.eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(14, i, leaveStatus, jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getStringAppName());
        sb.append("即将重启...");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, StringBuilderCache.release(sb), 0));
        DmtButton dmtButton = this.startRepairBtn;
        if (dmtButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, null);
        }
        getRepairModel().LJI(Long.valueOf(SystemClock.uptimeMillis()));
        trySendResultInfoIfNeeded(5, null, null);
        this.refreshHandler.postDelayed(new Runnable() { // from class: X.0Lv8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C809920Vj9.LIZ(this.a);
            }
        }, IMDBReconstructSettingV2.INSTANCE.delayMilliSecondsToRestartApp());
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2", f = "IMDBRepairActivityV2.kt", i = {}, l = {570}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2433732 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433732(Continuation<? super C2433732> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMDBRepairActivityV2.this.new C2433732(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2$1", f = "IMDBRepairActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ IMDBRepairActivityV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(IMDBRepairActivityV2 iMDBRepairActivityV2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = iMDBRepairActivityV2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws JSONException {
                Pair<Long, Long> pair;
                boolean z;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    IMDBRepairActivityV2 iMDBRepairActivityV2 = this.this$0;
                    try {
                        if (iMDBRepairActivityV2.appCacheSizeKb <= 0) {
                            iMDBRepairActivityV2.appCacheSizeKb = (long) (1024 * DiskCacheService.LJII().LIZLLL());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    IMDBRepairActivityV2 iMDBRepairActivityV22 = this.this$0;
                    try {
                        iMDBRepairActivityV22.hasAlreadyRestarted = iMDBRepairActivityV22.getRepairModel().LJFF(null);
                        KtSafeMethodExtensionKt.safePutAll(iMDBRepairActivityV22.eventParametersJSON, iMDBRepairActivityV22.getRepairModel().LIZJ());
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    IMDBRepairActivityV2 iMDBRepairActivityV23 = this.this$0;
                    boolean z2 = false;
                    try {
                        if (!iMDBRepairActivityV23.needRepair && !((Boolean) iMDBRepairActivityV23.getRepairModel().LJIIJ().second).booleanValue()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        iMDBRepairActivityV23.needRepair = z;
                        iMDBRepairActivityV23.eventParametersJSON.put("need_repair", z);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    IMDBRepairActivityV2 iMDBRepairActivityV24 = this.this$0;
                    try {
                        iMDBRepairActivityV24.diskFull = iMDBRepairActivityV24.getRepairModel().LJJIII();
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    IMDBRepairActivityV2 iMDBRepairActivityV25 = this.this$0;
                    iMDBRepairActivityV25.eventParametersJSON.put("is_disk_full", iMDBRepairActivityV25.diskFull);
                    IMDBRepairActivityV2 iMDBRepairActivityV26 = this.this$0;
                    if (iMDBRepairActivityV26.needCleanSizeKb <= 0) {
                        try {
                            pair = iMDBRepairActivityV26.getRepairModel().LJJJJZ(IMDBReconstructSetting.getReconstructMinFreeSpace());
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                            pair = new Pair<>(Boxing.boxLong(0L), Boxing.boxLong(0L));
                        }
                        IMDBRepairActivityV2 iMDBRepairActivityV27 = this.this$0;
                        if (((Number) pair.first).longValue() >= ((Number) pair.second).longValue()) {
                            z2 = true;
                        }
                        iMDBRepairActivityV27.hasEnoughSpace = z2;
                        IMDBRepairActivityV2 iMDBRepairActivityV28 = this.this$0;
                        long jLongValue = ((Number) pair.second).longValue();
                        Object first = pair.first;
                        Intrinsics.checkNotNullExpressionValue(first, "first");
                        iMDBRepairActivityV28.needCleanSizeKb = RangesKt___RangesKt.coerceAtLeast(jLongValue - ((Number) first).longValue(), 0L);
                    } else {
                        iMDBRepairActivityV26.hasEnoughSpace = false;
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            int i3 = 1;
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(IMDBRepairActivityV2.this, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            IMDBRepairActivityV2 iMDBRepairActivityV2 = IMDBRepairActivityV2.this;
            try {
                IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enterRepairPageV2 needRepair=");
                sb.append(iMDBRepairActivityV2.needRepair);
                sb.append(" hasEnoughSpace=");
                sb.append(iMDBRepairActivityV2.hasEnoughSpace);
                sb.append(" enterFrom=");
                sb.append(iMDBRepairActivityV2.enterFrom);
                sb.append(" needCleanSizeKb=");
                sb.append(iMDBRepairActivityV2.needCleanSizeKb);
                sb.append(" convCount=");
                sb.append(iMDBRepairActivityV2.eventParametersJSON.optInt("conv_count"));
                sb.append(" msgCount=");
                sb.append(iMDBRepairActivityV2.eventParametersJSON.optInt("msg_count"));
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            }
            IMDBRepairActivityV2 iMDBRepairActivityV22 = IMDBRepairActivityV2.this;
            try {
                Integer numBoxInt = Boxing.boxInt(2);
                Integer numBoxInt2 = Boxing.boxInt(2);
                if (iMDBRepairActivityV22.needRepair) {
                    i = 1;
                } else {
                    i = 0;
                }
                iMDBRepairActivityV22.trySendResultInfoIfNeeded(numBoxInt, numBoxInt2, Boxing.boxInt(i));
                Integer numBoxInt3 = Boxing.boxInt(6);
                Integer numBoxInt4 = Boxing.boxInt(2);
                if (!iMDBRepairActivityV22.hasEnoughSpace) {
                    i3 = 2;
                }
                iMDBRepairActivityV22.trySendResultInfoIfNeeded(numBoxInt3, numBoxInt4, Boxing.boxInt(i3));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$prepareCacheCleanJob$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$cleanAppCache$2", f = "IMDBRepairActivityV2.kt", i = {0}, l = {1371}, m = "invokeSuspend", n = {"popupToast"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$cleanAppCache$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMDBRepairActivityV2.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            PopupToast popupToastShowLoading$default;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    popupToastShowLoading$default = (PopupToast) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                popupToastShowLoading$default = IMDBRepairActivityV2.showLoading$default(IMDBRepairActivityV2.this, 0, 1, null);
                IMDBRepairActivityV2.this.trySendResultInfoIfNeeded(Boxing.boxInt(3), Boxing.boxInt(1), null);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                IMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1 iMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1 = new IMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1(null);
                this.L$0 = popupToastShowLoading$default;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, iMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            IMDBRepairActivityV2 iMDBRepairActivityV2 = IMDBRepairActivityV2.this;
            long j = iMDBRepairActivityV2.needCleanSizeKb - ((long) (1024 * dDoubleValue));
            iMDBRepairActivityV2.needCleanSizeKb = j;
            if (j > 0) {
                z = false;
            }
            iMDBRepairActivityV2.hasEnoughSpace = z;
            iMDBRepairActivityV2.trySendResultInfoIfNeeded(Boxing.boxInt(3), Boxing.boxInt(2), null);
            IMDBRepairActivityV2.this.hideLoading(popupToastShowLoading$default);
            IMDBRepairActivityV2 iMDBRepairActivityV22 = IMDBRepairActivityV2.this;
            if (iMDBRepairActivityV22.hasEnoughSpace) {
                if (iMDBRepairActivityV22.hasAlreadyRestarted) {
                    iMDBRepairActivityV22.resumeStateLiveData.postValue(Boxing.boxInt(11));
                } else {
                    iMDBRepairActivityV22.resumeStateLiveData.postValue(Boxing.boxInt(10));
                }
            } else {
                iMDBRepairActivityV22.resumeStateLiveData.postValue(Boxing.boxInt(9));
                IMDBRepairActivityV2.this.disableHandleResumeState = false;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$onInitCleanAppCacheState$1", f = "IMDBRepairActivityV2.kt", i = {}, l = {679}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$onInitCleanAppCacheState$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433711(Continuation<? super C2433711> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMDBRepairActivityV2.this.new C2433711(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Job job = IMDBRepairActivityV2.this.prepareAppCacheCleanJob;
                if (job != null) {
                    this.label = 1;
                    if (job.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
            IMDBRepairActivityV2 iMDBRepairActivityV2 = IMDBRepairActivityV2.this;
            int i2 = iMDBRepairActivityV2.enterFrom;
            JSONObject jSONObject = iMDBRepairActivityV2.eventParametersJSON;
            c562580LvB.getClass();
            C562580LvB.LIZ(0, i2, 0, jSONObject);
            if (!IMDBRepairActivityV2.this.isFromServiceTool && !IMDBReconstructSettingV2.INSTANCE.cleanDiskAndRestartApp()) {
                IMDBRepairActivityV2 iMDBRepairActivityV22 = IMDBRepairActivityV2.this;
                iMDBRepairActivityV22.initPage(iMDBRepairActivityV22.diskFull, iMDBRepairActivityV22.hasEnoughSpace);
            } else {
                IMDBRepairActivityV2 iMDBRepairActivityV23 = IMDBRepairActivityV2.this;
                boolean z2 = iMDBRepairActivityV23.hasEnoughSpace;
                if (z2 && !(z = iMDBRepairActivityV23.diskFull)) {
                    if (iMDBRepairActivityV23.needRepair) {
                        if (iMDBRepairActivityV23.repairReason == 2) {
                            iMDBRepairActivityV23.resumeStateLiveData.postValue(Boxing.boxInt(10));
                        } else {
                            iMDBRepairActivityV23.resumeStateLiveData.postValue(Boxing.boxInt(11));
                        }
                    } else {
                        iMDBRepairActivityV23.initPage(z, z2);
                    }
                } else {
                    TextView textView = iMDBRepairActivityV23.dbRepairTitle;
                    if (textView != null) {
                        textView.setText(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_title_disk_not_enough());
                    }
                    IMDBRepairActivityV2.this.updateNeedCleanDiskDesc();
                    DmtButton dmtButton = IMDBRepairActivityV2.this.startRepairBtn;
                    if (dmtButton != null) {
                        ViewExtensionsKt.LJIIJJI(dmtButton, true);
                    }
                    IMDBRepairActivityV2.this.updateCleanAppCacheBtn();
                    IMDBRepairActivityV2 iMDBRepairActivityV24 = IMDBRepairActivityV2.this;
                    DmtButton dmtButton2 = iMDBRepairActivityV24.startRepairBtn;
                    if (dmtButton2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton2, new ACListenerS50S0100000_13(iMDBRepairActivityV24, 241));
                    }
                    IMDBRepairActivityV2.this.disableHandleResumeState = false;
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void startRepair(boolean z) {
        this.disableHandleResumeState = true;
        firstTryRepair = false;
        this.currentState = 1;
        this.isRepairing = true;
        DmtButton dmtButton = this.startRepairBtn;
        if (dmtButton != null) {
            dmtButton.setVisibility(8);
        }
        TextView textView = this.dbErrorHint;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        ImageView imageView = this.icon;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0857af);
        }
        TextView textView2 = this.dbRepairTitle;
        if (textView2 != null) {
            textView2.setText(getResources().getString(R.string.__res_0x7f117bf2));
        }
        this.startTime = System.currentTimeMillis();
        TextView textView3 = this.dbRepairDetail;
        if (textView3 != null) {
            String str = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_desc_reparing(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setText(str);
        }
        ObjectAnimator objectAnimator = this.progressBarAnimator;
        if (objectAnimator != null) {
            objectAnimator.setCurrentPlayTime(0L);
        }
        ObjectAnimator objectAnimator2 = this.progressBarAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
        this.refreshHandler.postDelayed(new Runnable() { // from class: X.0Lv7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.changeStateLiveData.postValue(4);
            }
        }, getRepairModel().LJIIIZ());
    }

    public final void handleRepairDbState(int i) {
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            C562580LvB c562580LvB = Companion;
                            int leaveStatus = getLeaveStatus();
                            JSONObject jSONObject = this.eventParametersJSON;
                            c562580LvB.getClass();
                            C562580LvB.LIZ(1, 104, leaveStatus, jSONObject);
                            return;
                        }
                        return;
                    }
                    finishRepair(false, 101, false);
                    return;
                }
                this.disableHandleRepairState = true;
                TextView textView = this.dbRepairTitle;
                if (textView != null) {
                    textView.setText(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_title_recover_soon());
                }
                TextView textView2 = this.dbRepairDetail;
                if (textView2 != null) {
                    String str = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_desc_recover_soon(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView2.setText(str);
                }
                ObjectAnimator objectAnimator = this.progressBarAnimator;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                ProgressBar progressBar = this.progressBar;
                if (progressBar != null) {
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressBar, "progress", progressBar.getProgress(), 100);
                    this.progressBarAnimator = objectAnimatorOfInt;
                    if (objectAnimatorOfInt != null) {
                        objectAnimatorOfInt.setDuration(4000L);
                    }
                    ObjectAnimator objectAnimator2 = this.progressBarAnimator;
                    if (objectAnimator2 != null) {
                        objectAnimator2.start();
                    }
                }
                finishRepair(true, 101, true);
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C2433652(4000L, this, null), 3, null);
                return;
            }
            C562580LvB c562580LvB2 = Companion;
            JSONObject jSONObject2 = this.eventParametersJSON;
            c562580LvB2.getClass();
            C562580LvB.LIZ(1, 100, 0, jSONObject2);
            trySendResultInfoIfNeeded(4, 2, 1);
            if (!this.isFromServiceTool && !IMDBReconstructSettingV2.INSTANCE.ignoreIntervalToRepairDB()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
            return;
        }
        C562580LvB c562580LvB3 = Companion;
        JSONObject jSONObject3 = this.eventParametersJSON;
        c562580LvB3.getClass();
        C562580LvB.LIZ(1, 100, 1, jSONObject3);
        trySendResultInfoIfNeeded(4, 2, 4);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$onInitCleanDiskCacheState$1", f = "IMDBRepairActivityV2.kt", i = {}, l = {731}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$onInitCleanDiskCacheState$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433721(Continuation<? super C2433721> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMDBRepairActivityV2.this.new C2433721(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IMDBRepairActivityV2.this.trySendResultInfoIfNeeded(Boxing.boxInt(6), Boxing.boxInt(1), null);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                IMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1 iMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1 = new IMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1(IMDBRepairActivityV2.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, iMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Pair pair = (Pair) obj;
            if (((Number) pair.first).longValue() >= ((Number) pair.second).longValue()) {
                z = true;
            } else {
                z = false;
            }
            IMDBRepairActivityV2 iMDBRepairActivityV2 = IMDBRepairActivityV2.this;
            long jLongValue = ((Number) pair.second).longValue();
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            iMDBRepairActivityV2.needCleanSizeKb = RangesKt___RangesKt.coerceAtLeast(jLongValue - ((Number) first).longValue(), 0L);
            IMDBRepairActivityV2 iMDBRepairActivityV22 = IMDBRepairActivityV2.this;
            iMDBRepairActivityV22.hasEnoughSpace = z;
            Integer numBoxInt = Boxing.boxInt(6);
            int i2 = 2;
            Integer numBoxInt2 = Boxing.boxInt(2);
            if (z) {
                i2 = 1;
            }
            iMDBRepairActivityV22.trySendResultInfoIfNeeded(numBoxInt, numBoxInt2, Boxing.boxInt(i2));
            if (!z) {
                TextView textView = IMDBRepairActivityV2.this.dbRepairTitle;
                if (textView != null) {
                    textView.setText(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_title_disk_not_enough());
                }
                IMDBRepairActivityV2.this.updateNeedCleanDiskDesc();
                DmtButton dmtButton = IMDBRepairActivityV2.this.startRepairBtn;
                if (dmtButton != null) {
                    dmtButton.setText(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_desc_clean_go_settings());
                }
                DmtButton dmtButton2 = IMDBRepairActivityV2.this.startRepairBtn;
                if (dmtButton2 != null) {
                    ViewExtensionsKt.LJIIJJI(dmtButton2, true);
                }
                IMDBRepairActivityV2 iMDBRepairActivityV23 = IMDBRepairActivityV2.this;
                DmtButton dmtButton3 = iMDBRepairActivityV23.startRepairBtn;
                if (dmtButton3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, new ACListenerS50S0100000_13(iMDBRepairActivityV23, 242));
                }
                IMDBRepairActivityV2.this.disableHandleResumeState = false;
            } else if (IMDBRepairActivityV2.this.getRepairModel().LJFF(null)) {
                IMDBRepairActivityV2.this.resumeStateLiveData.postValue(Boxing.boxInt(11));
            } else {
                IMDBRepairActivityV2.this.resumeStateLiveData.postValue(Boxing.boxInt(10));
            }
            return Unit.INSTANCE;
        }
    }

    public void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onCreate$___twin___(Bundle bundle) throws JSONException {
        boolean z;
        boolean z2;
        TextTitleBar textTitleBar;
        super.onCreate(bundle);
        getRepairModel().LJ(this, this);
        this.enterFrom = 1;
        Intent intent = getIntent();
        if (intent != null) {
            this.enterFrom = !intent.hasExtra("from") ? 1 : 0;
            boolean zAreEqual = Intrinsics.areEqual("service", intent.getStringExtra("enter_from"));
            this.isFromServiceTool = zAreEqual;
            if (zAreEqual) {
                this.enterFrom = 2;
            }
            if (intent.hasExtra(MiPushMessage.KEY_TITLE)) {
                String stringExtra = intent.getStringExtra(MiPushMessage.KEY_TITLE);
                if (!TextUtils.isEmpty(stringExtra) && (textTitleBar = this.titleBar) != null) {
                    textTitleBar.setTitle(stringExtra);
                }
            }
            if (!this.needRepair && !intent.getBooleanExtra("need_repair", false)) {
                z = false;
            } else {
                z = true;
            }
            this.needRepair = z;
            if (!this.hasEnoughSpace && !intent.getBooleanExtra("is_space_enough", false)) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.hasEnoughSpace = z2;
            this.appCacheSizeKb = intent.getLongExtra("app_cache_kb", 0L);
            this.needCleanSizeKb = intent.getLongExtra("need_clean_app_space_kb", 0L);
            int intExtra = intent.getIntExtra("repair_reason", 0);
            this.repairReason = intExtra;
            this.eventParametersJSON.putOpt("repair_reason", Integer.valueOf(intExtra));
        }
        if (this.needRepair) {
            TextView textView = this.dbRepairDetail;
            if (textView != null) {
                textView.setVisibility(0);
            }
            DmtButton dmtButton = this.startRepairBtn;
            if (dmtButton != null) {
                dmtButton.setVisibility(0);
            }
            ImageView imageView = this.icon;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0857af);
            }
            if (this.hasEnoughSpace) {
                TextView textView2 = this.dbRepairTitle;
                if (textView2 != null) {
                    String str = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_title_disk_enough_to_repair(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView2.setText(str);
                }
            } else {
                TextView textView3 = this.dbRepairTitle;
                if (textView3 != null) {
                    textView3.setText(getResources().getString(R.string.__res_0x7f117bee));
                }
            }
            if (this.needCleanSizeKb > 0) {
                updateNeedCleanDiskDesc();
            } else {
                TextView textView4 = this.dbRepairDetail;
                if (textView4 != null) {
                    String str2 = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_desc_disk_enough_db_error(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView4.setText(str2);
                }
            }
            if (this.appCacheSizeKb > 0) {
                updateCleanAppCacheBtn();
            } else {
                DmtButton dmtButton2 = this.startRepairBtn;
                if (dmtButton2 != null) {
                    dmtButton2.setText(getResources().getString(R.string.__res_0x7f117bf9));
                }
            }
        }
        prepareCacheCleanJob();
        try {
            this.eventParametersJSON.putOpt("from", Integer.valueOf(this.enterFrom));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.changeStateLiveData.observe(this, new C1314904yW(new ALambdaS897S0100000_13(this, 641)));
        this.resumeStateLiveData.observe(this, new C1314904yW(new ALambdaS897S0100000_13(this, 642)));
        this.repairedDbState.observe(this, new C1314904yW(new ALambdaS897S0100000_13(this, 643)));
    }

    public final void forDelayFinishUi(boolean z) {
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        DmtButton dmtButton = this.startRepairBtn;
        if (dmtButton != null) {
            dmtButton.setVisibility(0);
        }
        TextView textView = this.dbErrorHint;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (z) {
            TextTitleBar textTitleBar = this.titleBar;
            if (textTitleBar != null) {
                textTitleBar.setVisibility(4);
            }
            ImageView imageView = this.icon;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0857b3);
            }
            TextView textView2 = this.dbRepairTitle;
            if (textView2 != null) {
                textView2.setText(getString(R.string.__res_0x7f117c09, AppContextManager.INSTANCE.getStringAppName()));
            }
            TextView textView3 = this.dbRepairDetail;
            if (textView3 != null) {
                textView3.setText("");
            }
            DmtButton dmtButton2 = this.startRepairBtn;
            if (dmtButton2 != null) {
                String str = String.format(IMDBReconstructSettingV2.INSTANCE.getConfig().getTips_btn_restart_app(), Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtButton2.setText(str);
            }
            DmtButton dmtButton3 = this.startRepairBtn;
            if (dmtButton3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, new ACListenerS40S0100000_2(this, 3791));
                return;
            }
            return;
        }
        ImageView imageView2 = this.icon;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f0857b1);
        }
        TextView textView4 = this.dbRepairTitle;
        if (textView4 != null) {
            textView4.setText(getResources().getString(R.string.__res_0x7f117bff));
        }
        TextView textView5 = this.dbRepairDetail;
        if (textView5 != null) {
            textView5.setText(getResources().getString(R.string.__res_0x7f117bfe));
        }
        int i = this.pullDataFailedCount + 1;
        this.pullDataFailedCount = i;
        if (i >= IMDBReconstructSettingV2.INSTANCE.getConfig().getMaxRetryCount()) {
            DmtButton dmtButton4 = this.startRepairBtn;
            if (dmtButton4 != null) {
                dmtButton4.setText(getString(R.string.__res_0x7f117c06, AppContextManager.INSTANCE.getStringAppName()));
            }
            DmtButton dmtButton5 = this.startRepairBtn;
            if (dmtButton5 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton5, new ACListenerS40S0100000_2(this, 3792));
            return;
        }
        DmtButton dmtButton6 = this.startRepairBtn;
        if (dmtButton6 != null) {
            dmtButton6.setText(getResources().getString(R.string.__res_0x7f117c07));
        }
        DmtButton dmtButton7 = this.startRepairBtn;
        if (dmtButton7 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton7, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2.forDelayFinishUi.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view) throws JSONException {
                String simpleName;
                if (!NetworkUtils.isNetworkAvailable(IMDBRepairActivityV2.this)) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(IMDBRepairActivityV2.this);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f117bf8);
                    duxAlertDialogBuilder.message(R.string.__res_0x7f117bf6);
                    duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f117bf5, AFLambdaS415S0000000_2.get$arr$(38));
                    duxAlertDialogBuilder.cancelable(false);
                    duxAlertDialogBuilder.show();
                } else {
                    IMDBRepairActivityV2.this.repair(false);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$forDelayFinishUi$3", "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2$forDelayFinishUi$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void showDiskCleanDialog(int i) {
        String strConvertKBToHumanReadable;
        long jLIZJ;
        String strConvertMBToHumanReadable = "";
        String string = getString(R.string.__res_0x7f117ce6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        long jLIZ = getRepairModel().LIZ() - DeviceInfo.getAvailableInternalStorageSize();
        try {
            strConvertKBToHumanReadable = convertKBToHumanReadable(jLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "sdis3cle1di", "java/lang/Throwable", ProfileManager.VERSION);
            strConvertKBToHumanReadable = "";
        }
        if (jLIZ > 0 && !TextUtils.isEmpty(strConvertKBToHumanReadable)) {
            try {
                jLIZJ = DiskCacheService.LJII().LIZJ();
                if (jLIZJ > PageSessionHandleDelay.DEFAULT) {
                    jLIZJ = 0;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.imd2", "sdis3cle1di", "java/lang/Throwable", ProfileManager.VERSION);
                jLIZJ = 0;
            }
            try {
                strConvertMBToHumanReadable = convertMBToHumanReadable(jLIZJ);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.set.ui.imd2", "sdis3cle1di", "java/lang/Throwable", ProfileManager.VERSION);
            }
            String string2 = getString(R.string.__res_0x7f117ce5, AppContextManager.INSTANCE.getStringAppName());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (jLIZJ != 0 && !TextUtils.isEmpty(strConvertMBToHumanReadable)) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
                duxAlertDialogBuilder.title(R.string.__res_0x7f117ce8);
                duxAlertDialogBuilder.message(string + ' ' + strConvertKBToHumanReadable + " 后再开始修复");
                duxAlertDialogBuilder.verticalButton();
                duxAlertDialogBuilder.positiveButton(string2 + " (" + strConvertMBToHumanReadable + ')', new ALambdaS200S0101000_13(this, i, 2));
                duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f117cf1, new ALambdaS200S0101000_13(i, this, 3));
                duxAlertDialogBuilder.cancelable(false);
                duxAlertDialogBuilder.show();
                return;
            }
            DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(this);
            duxAlertDialogBuilder2.title(R.string.__res_0x7f117ce8);
            duxAlertDialogBuilder2.message(string + ' ' + strConvertKBToHumanReadable + " 后再开始修复");
            duxAlertDialogBuilder2.verticalButton();
            duxAlertDialogBuilder2.positiveButton(string2, new ALambdaS200S0101000_13(this, i, 0));
            duxAlertDialogBuilder2.LJIIIIZZ(R.string.__res_0x7f117cf1, new ALambdaS200S0101000_13(this, i, 1));
            duxAlertDialogBuilder2.cancelable(false);
            duxAlertDialogBuilder2.show();
            return;
        }
        showSimpleDiskCleanDialog(i);
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(IMDBRepairActivityV2 iMDBRepairActivityV2, Bundle bundle) throws JSONException {
        String name = iMDBRepairActivityV2.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(iMDBRepairActivityV2.getSupportFragmentManager());
        }
        iMDBRepairActivityV2.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onCreate$___twin___(bundle);
    }

    public final void initPage(final boolean z, final boolean z2) {
        this.currentState = 0;
        this.startTime = 0L;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 != null) {
            progressBar2.setVisibility(4);
        }
        TextView textView = this.dbRepairDetail;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextTitleBar textTitleBar = this.titleBar;
        if (textTitleBar != null) {
            textTitleBar.setVisibility(0);
        }
        this.disableHandleResumeState = true;
        if (!this.needRepair) {
            TextView textView2 = this.dbRepairTitle;
            if (textView2 != null) {
                textView2.setText(getResources().getString(R.string.__res_0x7f117c0c));
            }
            TextView textView3 = this.dbRepairDetail;
            if (textView3 != null) {
                textView3.setText(getResources().getString(R.string.__res_0x7f117c0b));
            }
            ImageView imageView = this.icon;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0857b2);
            }
            DmtButton dmtButton = this.startRepairBtn;
            if (dmtButton != null) {
                dmtButton.setVisibility(8);
            }
            DmtButton dmtButton2 = this.startRepairBtn;
            if (dmtButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton2, new ACListenerS50S0100000_13(this, ReportExperiment.MASK_REPORT));
            }
            TextTitleBar textTitleBar2 = this.titleBar;
            if (textTitleBar2 != null) {
                textTitleBar2.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Lv6
                    @Override // X.InterfaceC817150Vuo
                    public final void onEndBtnClick(View view) {
                    }

                    @Override // X.InterfaceC817150Vuo
                    public final void onBackClick(View view) throws JSONException {
                        this.a.trySendResultInfoIfNeeded(1, null, null);
                        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
                        int leaveStatus = this.a.getLeaveStatus();
                        JSONObject jSONObject = this.a.eventParametersJSON;
                        c562580LvB.getClass();
                        C562580LvB.LIZ(6, -1, leaveStatus, jSONObject);
                        this.a.finish();
                    }
                });
                return;
            }
            return;
        }
        TextView textView4 = this.dbRepairDetail;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        DmtButton dmtButton3 = this.startRepairBtn;
        if (dmtButton3 != null) {
            dmtButton3.setVisibility(0);
        }
        TextView textView5 = this.dbRepairTitle;
        if (textView5 != null) {
            textView5.setText(getResources().getString(R.string.__res_0x7f117bee));
        }
        TextView textView6 = this.dbRepairDetail;
        if (textView6 != null) {
            textView6.setText(getString(R.string.__res_0x7f117bef, AppContextManager.INSTANCE.getStringAppName()));
        }
        ImageView imageView2 = this.icon;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f0857af);
        }
        DmtButton dmtButton4 = this.startRepairBtn;
        if (dmtButton4 != null) {
            dmtButton4.setText(getResources().getString(R.string.__res_0x7f117bf9));
        }
        DmtButton dmtButton5 = this.startRepairBtn;
        if (dmtButton5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2.initPage.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2433673.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2433673 viewOnClickListenerC2433673, View view) throws JSONException {
                    String simpleName;
                    if (!NetworkUtils.isNetworkAvailable(IMDBRepairActivityV2.this)) {
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(IMDBRepairActivityV2.this);
                        duxAlertDialogBuilder.title(R.string.__res_0x7f117bf8);
                        duxAlertDialogBuilder.message(R.string.__res_0x7f117bf6);
                        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f117bf5, AFLambdaS417S0000000_4.get$arr$(107));
                        duxAlertDialogBuilder.cancelable(false);
                        duxAlertDialogBuilder.show();
                    } else {
                        IMDBRepairActivityV2 iMDBRepairActivityV2 = IMDBRepairActivityV2.this;
                        if (!iMDBRepairActivityV2.isRepairing) {
                            if (iMDBRepairActivityV2.isBasicDiskEnough() && z2) {
                                if (z) {
                                    IMDBRepairActivityV2.this.showSimpleDiskCleanDialog(3);
                                }
                                C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
                                int leaveStatus = IMDBRepairActivityV2.this.getLeaveStatus();
                                JSONObject jSONObject = IMDBRepairActivityV2.this.eventParametersJSON;
                                c562580LvB.getClass();
                                C562580LvB.LIZ(3, -1, leaveStatus, jSONObject);
                                IMDBRepairActivityV2.this.repair(IMDBRepairActivityV2.firstTryRepair);
                            } else {
                                IMDBRepairActivityV2.this.showDiskCleanDialog(2);
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2433673.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$initPage$3", "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2$initPage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        TextTitleBar textTitleBar3 = this.titleBar;
        if (textTitleBar3 == null) {
            return;
        }
        textTitleBar3.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2.initPage.4
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(IMDBRepairActivityV2.this);
                duxAlertDialogBuilder.title(R.string.__res_0x7f117c03);
                duxAlertDialogBuilder.LJIIL(R.string.__res_0x7f117c02, new ACListenerS541S0100000_13((Object) IMDBRepairActivityV2.this, 19), ButtonStyleController.TextColorType.Negative);
                duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f117bfa, new ALambdaS950S0100000_13(IMDBRepairActivityV2.this, 72));
                duxAlertDialogBuilder.show();
            }
        });
    }

    public static boolean com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(IMDBRepairActivityV2 iMDBRepairActivityV2, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), iMDBRepairActivityV2.getClass().getName(), null);
        }
        return iMDBRepairActivityV2.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivityV2__onKeyDown$___twin___(i, keyEvent);
    }

    private final void finishRepair(boolean z, int i, boolean z2) {
        int i2;
        if (this.currentState != 1) {
            return;
        }
        if (z) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        this.currentState = i2;
        this.isRepairing = false;
        try {
            this.eventParametersJSON.putOpt("network", Boolean.valueOf(this.isNetAvailable));
            if (!this.eventParametersJSON.has("cost_time")) {
                this.eventParametersJSON.putOpt("cost_time", Long.valueOf(System.currentTimeMillis() - this.startTime));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.imd2", "fin1rep1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C562580LvB c562580LvB = Companion;
        int i3 = !z ? 1 : 0;
        JSONObject jSONObject = this.eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(1, i, i3, jSONObject);
        if (!z2) {
            forDelayFinishUi(z);
        }
    }

    public final void trySendResultInfoIfNeeded(Integer num, Integer num2, Integer num3) throws JSONException {
        if (!this.isFromServiceTool) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            jSONObject.putOpt("action", Integer.valueOf(num.intValue()));
        }
        if (num2 != null) {
            jSONObject.putOpt("subAction", Integer.valueOf(num2.intValue()));
        }
        if (num3 != null) {
            jSONObject.putOpt("result", Integer.valueOf(num3.intValue()));
        }
        jSONObject.putOpt("hasEnoughSpace", Boolean.valueOf(this.hasEnoughSpace));
        EventCenter.enqueueEvent(new Event("tool_recovery_chat_result_info", System.currentTimeMillis(), new ReadableMapImpl(jSONObject)));
    }

    public static /* synthetic */ PopupToast showLoading$default(IMDBRepairActivityV2 iMDBRepairActivityV2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = R.string.__res_0x7f117ce7;
        }
        return iMDBRepairActivityV2.showLoading(i);
    }
}
