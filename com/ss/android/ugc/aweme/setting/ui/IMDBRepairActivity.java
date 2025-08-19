package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1297560jlH;
import X.C2336308ys;
import X.C562570LvA;
import X.C562580LvB;
import X.InterfaceC20451314tY;
import X.InterfaceC20451414tZ;
import X.InterfaceC562520Lv5;
import X.InterfaceC817150Vuo;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS541S0100000_13;
import Y.ACallableS400S0100000_13;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class IMDBRepairActivity extends C0XE4 implements InterfaceC20451314tY, InterfaceC20451414tZ {
    public static final C562570LvA Companion = new C562570LvA();
    public final MutableLiveData<Integer> changeStateLiveData;
    public int currentState;
    public TextView dbInRepairDetail;
    public TextView dbRepairDetail;
    public TextView dbRepairTitle;
    public boolean isNetAvailable;
    public boolean isRepairing;
    public boolean needContinueRepair;
    public boolean needRepair;
    public ProgressBar progressBar;
    public ObjectAnimator progressBarAnimator;
    public final int progressLimit;
    public final Handler refreshHandler;
    public InterfaceC562520Lv5 repairModel;
    public DmtButton startRepairBtn;
    public long startTime;
    public JSONObject status;
    public View statusBar;
    public TextTitleBar titleBar;

    @JvmStatic
    public static final void logAction(int i, int i2, int i3, JSONObject jSONObject) {
        Companion.getClass();
        C562570LvA.LIZ(i, i2, i3, jSONObject);
    }

    public boolean com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // X.C0XE4
    public int getLayout() {
        return R.layout.__res_0x7f0d3265;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public final int getCurrentState() {
        return this.currentState;
    }

    public final TextView getDbInRepairDetail() {
        return this.dbInRepairDetail;
    }

    public final TextView getDbRepairDetail() {
        return this.dbRepairDetail;
    }

    public final TextView getDbRepairTitle() {
        return this.dbRepairTitle;
    }

    public final boolean getNeedContinueRepair() {
        return this.needContinueRepair;
    }

    public final boolean getNeedRepair() {
        return this.needRepair;
    }

    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    public final ObjectAnimator getProgressBarAnimator() {
        return this.progressBarAnimator;
    }

    public final int getProgressLimit() {
        return this.progressLimit;
    }

    public final InterfaceC562520Lv5 getRepairModel() {
        return this.repairModel;
    }

    public final DmtButton getStartRepairBtn() {
        return this.startRepairBtn;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final JSONObject getStatus() {
        return this.status;
    }

    public final View getStatusBar() {
        return this.statusBar;
    }

    public final TextTitleBar getTitleBar() {
        return this.titleBar;
    }

    public final boolean isNetAvailable() {
        return this.isNetAvailable;
    }

    public final boolean isRepairing() {
        return this.isRepairing;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.repairModel.LIZIZ();
        EventBusWrapper.unregister(this);
    }

    public final void repair() {
        switchState(1);
        Task.callInBackground(new ACallableS400S0100000_13(this, 23));
    }

    public void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onResume$___twin___() {
        super.onResume();
        if (!this.isRepairing) {
            initPage(false, true);
            Task.callInBackground(new ACallableS400S0100000_13(this, 22));
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public IMDBRepairActivity() {
        InterfaceC562520Lv5 repairModel = IMProxy.get().getMiscService().getRepairModel();
        Intrinsics.checkNotNull(repairModel);
        this.repairModel = repairModel;
        this.progressLimit = 98;
        this.status = new JSONObject();
        this.currentState = -1;
        this.changeStateLiveData = new MutableLiveData<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IMDBRepairActivity_<init>_refreshHandler");
        this.refreshHandler = transmitHandler;
    }

    private final void changeToLongTimeRepair() {
        if (this.currentState == 1) {
            this.currentState = 5;
            TextView textView = this.dbRepairTitle;
            if (textView != null) {
                textView.setText(getResources().getString(R.string.__res_0x7f117cdf));
            }
            TextView textView2 = this.dbInRepairDetail;
            if (textView2 != null) {
                textView2.setText(getString(R.string.__res_0x7f117cde, AppContextManager.INSTANCE.getStringAppName()));
            }
        }
    }

    public final void showDiskRecheckDialog() {
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setTitle(R.string.__res_0x7f117cef);
        builder.setPositiveButton(R.string.__res_0x7f117cee, new ACListenerS541S0100000_13((Object) this, 16));
        builder.setNegativeButton(R.string.__res_0x7f117ced, new ACListenerS541S0100000_13((Object) this, 17));
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }

    private final void changeToRepairTimeOut() {
        int i = this.currentState;
        if (i != 1 && i != 5) {
            return;
        }
        this.currentState = 4;
        this.repairModel.LJJI(true);
        C562570LvA c562570LvA = Companion;
        JSONObject jSONObject = this.status;
        c562570LvA.getClass();
        C562570LvA.LIZ(1, 9, -1, jSONObject);
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setTitle(R.string.__res_0x7f117cf2);
        builder.setPositiveButton(getString(R.string.__res_0x7f117c06, AppContextManager.INSTANCE.getStringAppName()), new ACListenerS541S0100000_13((Object) this, 6));
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }

    private final void startRepair() {
        this.currentState = 1;
        this.isRepairing = true;
        DmtButton dmtButton = this.startRepairBtn;
        if (dmtButton != null) {
            dmtButton.setClickable(false);
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = this.dbRepairTitle;
        if (textView != null) {
            textView.setText(getResources().getString(R.string.__res_0x7f117bf2));
        }
        this.startTime = System.currentTimeMillis();
        TextView textView2 = this.dbRepairDetail;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.dbInRepairDetail;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        DmtButton dmtButton2 = this.startRepairBtn;
        if (dmtButton2 != null) {
            dmtButton2.setText(getResources().getString(R.string.__res_0x7f117bf3));
        }
        ObjectAnimator objectAnimator = this.progressBarAnimator;
        if (objectAnimator != null) {
            objectAnimator.reverse();
        }
        ObjectAnimator objectAnimator2 = this.progressBarAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
        this.refreshHandler.postDelayed(new Runnable() { // from class: X.0Lv0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.changeStateLiveData.postValue(5);
            }
        }, this.repairModel.LIZLLL());
        this.refreshHandler.postDelayed(new Runnable() { // from class: X.0Lv1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.changeStateLiveData.postValue(4);
            }
        }, this.repairModel.LJIIIZ());
    }

    @Override // X.C0XE4
    public void init() {
        super.init();
        this.startRepairBtn = (DmtButton) findViewById(R.id.fpm);
        this.dbInRepairDetail = (TextView) findViewById(R.id.fpu);
        this.progressBar = (ProgressBar) findViewById(R.id.fpx);
        this.titleBar = (TextTitleBar) findViewById(R.id.fpq);
        this.dbRepairDetail = (TextView) findViewById(R.id.fpw);
        this.dbRepairTitle = (TextView) findViewById(R.id.fps);
        this.statusBar = findViewById(R.id.status_bar);
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            this.progressBarAnimator = ObjectAnimator.ofInt(progressBar, "progress", this.progressLimit);
        }
        ObjectAnimator objectAnimator = this.progressBarAnimator;
        if (objectAnimator != null) {
            objectAnimator.setDuration(this.repairModel.LJIILIIL());
        }
        ObjectAnimator objectAnimator2 = this.progressBarAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.setInterpolator(new DecelerateInterpolator());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.needRepair && !this.isRepairing) {
            C562570LvA c562570LvA = Companion;
            JSONObject jSONObject = this.status;
            c562570LvA.getClass();
            C562570LvA.LIZ(2, -1, -1, jSONObject);
            super.onBackPressed();
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setTitle(R.string.__res_0x7f117c03);
        builder.setPositiveButton(R.string.__res_0x7f117bfa, new ACListenerS541S0100000_13((Object) this, 14));
        builder.setNegativeButton(R.string.__res_0x7f117c02, new ACListenerS541S0100000_13((Object) this, 15));
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }

    public final void setCurrentState(int i) {
        this.currentState = i;
    }

    public final void setDbInRepairDetail(TextView textView) {
        this.dbInRepairDetail = textView;
    }

    public final void setDbRepairDetail(TextView textView) {
        this.dbRepairDetail = textView;
    }

    public final void setDbRepairTitle(TextView textView) {
        this.dbRepairTitle = textView;
    }

    public final void setNeedContinueRepair(boolean z) {
        this.needContinueRepair = z;
    }

    public final void setNeedRepair(boolean z) {
        this.needRepair = z;
    }

    public final void setNetAvailable(boolean z) {
        this.isNetAvailable = z;
    }

    public final void setProgressBar(ProgressBar progressBar) {
        this.progressBar = progressBar;
    }

    public final void setProgressBarAnimator(ObjectAnimator objectAnimator) {
        this.progressBarAnimator = objectAnimator;
    }

    public final void setRepairing(boolean z) {
        this.isRepairing = z;
    }

    public final void setStartRepairBtn(DmtButton dmtButton) {
        this.startRepairBtn = dmtButton;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setStatusBar(View view) {
        this.statusBar = view;
    }

    public final void setTitleBar(TextTitleBar textTitleBar) {
        this.titleBar = textTitleBar;
    }

    public final void setRepairModel(InterfaceC562520Lv5 interfaceC562520Lv5) {
        Intrinsics.checkNotNullParameter(interfaceC562520Lv5, "<set-?>");
        this.repairModel = interfaceC562520Lv5;
    }

    public final void setStatus(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.status = jSONObject;
    }

    @Override // X.InterfaceC20451314tY
    public void onResult(final boolean z) {
        this.refreshHandler.post(new Runnable() { // from class: X.0Lv3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    this.switchState(3);
                } else {
                    this.switchState(2);
                }
            }
        });
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity$onRepairDBState$1", f = "IMDBRepairActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity$onRepairDBState$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $state;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$state = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMDBRepairActivity.this.new AnonymousClass1(this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                IMDBRepairActivity.this.sendRepairDBStateEvent(this.$state);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(IMDBRepairActivity iMDBRepairActivity) {
        com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(iMDBRepairActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(iMDBRepairActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.IMDBRepairActivity", "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(IMDBRepairActivity iMDBRepairActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(iMDBRepairActivity);
        iMDBRepairActivity.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(IMDBRepairActivity iMDBRepairActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(iMDBRepairActivity);
        iMDBRepairActivity.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onStart$___twin___();
    }

    public void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        this.repairModel.LJ(this, this);
        this.changeStateLiveData.observe(this, new C2336308ys(new ALambdaS897S0100000_13(this, 640)));
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onEvent(C1297560jlH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 0) {
            this.isNetAvailable = false;
            this.repairModel.LJJI(false);
            this.refreshHandler.post(new Runnable() { // from class: X.0Lv2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.switchState(2);
                }
            });
        }
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(IMDBRepairActivity iMDBRepairActivity) {
        iMDBRepairActivity.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(iMDBRepairActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.IMDBRepairActivity", "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC20451414tZ
    public void onRepairDBState(int i) {
        IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRepairDBState V1 state=");
        sb.append(i);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new AnonymousClass1(i, null), 2, null);
    }

    public final void switchState(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                changeToLongTimeRepair();
                                return;
                            }
                            return;
                        }
                        changeToRepairTimeOut();
                        return;
                    }
                    finishRepair(true, 1003);
                    return;
                }
                finishRepair(false, 1002);
                return;
            }
            startRepair();
            return;
        }
        initPage(false, true);
    }

    public final void sendRepairDBStateEvent(int i) {
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
                            JSONObject jSONObject = this.status;
                            c562580LvB.getClass();
                            C562580LvB.LIZ(1, 104, -1, jSONObject);
                            return;
                        }
                        return;
                    }
                    C562580LvB c562580LvB2 = IMDBRepairActivityV2.Companion;
                    JSONObject jSONObject2 = this.status;
                    c562580LvB2.getClass();
                    C562580LvB.LIZ(1, 101, 1, jSONObject2);
                    return;
                }
                C562580LvB c562580LvB3 = IMDBRepairActivityV2.Companion;
                JSONObject jSONObject3 = this.status;
                c562580LvB3.getClass();
                C562580LvB.LIZ(1, 101, 0, jSONObject3);
                return;
            }
            C562580LvB c562580LvB4 = IMDBRepairActivityV2.Companion;
            JSONObject jSONObject4 = this.status;
            c562580LvB4.getClass();
            C562580LvB.LIZ(1, 100, 0, jSONObject4);
            return;
        }
        C562580LvB c562580LvB5 = IMDBRepairActivityV2.Companion;
        JSONObject jSONObject5 = this.status;
        c562580LvB5.getClass();
        C562580LvB.LIZ(1, 100, 1, jSONObject5);
    }

    public static void com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(IMDBRepairActivity iMDBRepairActivity, Bundle bundle) {
        String name = iMDBRepairActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(iMDBRepairActivity.getSupportFragmentManager());
        }
        iMDBRepairActivity.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onCreate$___twin___(bundle);
    }

    private final void finishRepair(boolean z, int i) throws JSONException {
        int i2;
        int i3 = this.currentState;
        if (i3 != 1 && i3 != 5) {
            return;
        }
        if (z) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        this.currentState = i2;
        this.needRepair = false;
        this.isRepairing = false;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(100);
        }
        ObjectAnimator objectAnimator = this.progressBarAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        DmtButton dmtButton = this.startRepairBtn;
        if (dmtButton != null) {
            dmtButton.setClickable(false);
        }
        this.status.put("network", this.isNetAvailable);
        this.status.put("cost_time", System.currentTimeMillis() - this.startTime);
        C562570LvA c562570LvA = Companion;
        int i4 = !z ? 1 : 0;
        JSONObject jSONObject = this.status;
        c562570LvA.getClass();
        C562570LvA.LIZ(1, i, i4, jSONObject);
        if (z) {
            DmtDialog.Builder builder = new DmtDialog.Builder(this);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            builder.setTitle(getString(R.string.__res_0x7f117c09, appContextManager.getStringAppName()));
            builder.setPositiveButton(getString(R.string.__res_0x7f117c06, appContextManager.getStringAppName()), new ACListenerS541S0100000_13((Object) this, 7));
            builder.setCancelable(false);
            builder.create().showDmtDialog();
            return;
        }
        DmtDialog.Builder builder2 = new DmtDialog.Builder(this);
        builder2.setTitle(R.string.__res_0x7f117bff);
        builder2.setMessage(R.string.__res_0x7f117bfe);
        builder2.setPositiveButton(getString(R.string.__res_0x7f117c06, AppContextManager.INSTANCE.getStringAppName()), new ACListenerS541S0100000_13((Object) this, 8));
        builder2.setCancelable(false);
        builder2.create().showDmtDialog();
    }

    public final void initPage(final boolean z, final boolean z2) {
        ViewGroup.LayoutParams layoutParams;
        this.currentState = 0;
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
        this.startTime = 0L;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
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
        if (!this.needRepair) {
            TextView textView2 = this.dbRepairTitle;
            if (textView2 != null) {
                textView2.setText(getResources().getString(R.string.__res_0x7f117c0c));
            }
            TextView textView3 = this.dbRepairDetail;
            if (textView3 != null) {
                textView3.setText(getResources().getString(R.string.__res_0x7f117c0b));
            }
            DmtButton dmtButton2 = this.startRepairBtn;
            if (dmtButton2 != null) {
                dmtButton2.setVisibility(8);
            }
            DmtButton dmtButton3 = this.startRepairBtn;
            if (dmtButton3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, new ACListenerS50S0100000_13(this, 239));
            }
            TextTitleBar textTitleBar = this.titleBar;
            if (textTitleBar != null) {
                textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Lge
                    @Override // X.InterfaceC817150Vuo
                    public final void onEndBtnClick(View view3) {
                    }

                    @Override // X.InterfaceC817150Vuo
                    public final void onBackClick(View view3) {
                        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
                        JSONObject status = this.a.getStatus();
                        c562570LvA.getClass();
                        C562570LvA.LIZ(6, -1, -1, status);
                        this.a.finish();
                    }
                });
            }
        } else {
            DmtButton dmtButton4 = this.startRepairBtn;
            if (dmtButton4 != null) {
                dmtButton4.setVisibility(0);
            }
            TextView textView4 = this.dbRepairTitle;
            if (textView4 != null) {
                textView4.setText(getResources().getString(R.string.__res_0x7f117bee));
            }
            TextView textView5 = this.dbRepairDetail;
            if (textView5 != null) {
                textView5.setText(getResources().getString(R.string.__res_0x7f117c01));
            }
            DmtButton dmtButton5 = this.startRepairBtn;
            if (dmtButton5 != null) {
                dmtButton5.setText(getResources().getString(R.string.__res_0x7f117bf9));
            }
            DmtButton dmtButton6 = this.startRepairBtn;
            if (dmtButton6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton6, new View.OnClickListener() { // from class: X.0Lgc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, ViewOnClickListenerC553550Lgc.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(X.ViewOnClickListenerC553550Lgc r6, android.view.View r7) {
                        /*
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r0 = r6.a
                            boolean r0 = r0.isRepairing()
                            if (r0 != 0) goto L9a
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r0 = r6.a
                            boolean r0 = r0.getNeedContinueRepair()
                            r4 = 0
                            if (r0 != 0) goto L70
                            boolean r0 = r2
                            r5 = 2131852523(0x7f117ceb, float:1.9338667E38)
                            r1 = 2131852528(0x7f117cf0, float:1.9338677E38)
                            if (r0 != 0) goto L3c
                            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r3 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r0 = r6.a
                            r3.<init>(r0)
                            r3.setTitle(r1)
                            Y.ACListenerS541S0100000_13 r2 = new Y.ACListenerS541S0100000_13
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r1 = r6.a
                            r0 = 9
                            r2.<init>(r1, r0)
                            r3.setPositiveButton(r5, r2)
                            r3.setCancelable(r4)
                            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r3.create()
                            r0.showDmtDialog()
                            goto L9a
                        L3c:
                            boolean r0 = r3
                            if (r0 == 0) goto L70
                            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r3 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r0 = r6.a
                            r3.<init>(r0)
                            r3.setTitle(r1)
                            Y.ACListenerS541S0100000_13 r2 = new Y.ACListenerS541S0100000_13
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r1 = r6.a
                            r0 = 10
                            r2.<init>(r1, r0)
                            r0 = 2131852524(0x7f117cec, float:1.933867E38)
                            r3.setNegativeButton(r0, r2)
                            Y.ACListenerS541S0100000_13 r2 = new Y.ACListenerS541S0100000_13
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r1 = r6.a
                            r0 = 11
                            r2.<init>(r1, r0)
                            r3.setPositiveButton(r5, r2)
                            r3.setCancelable(r4)
                            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r3.create()
                            r0.showDmtDialog()
                            goto L9a
                        L70:
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r0 = r6.a
                            boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r0)
                            if (r0 != 0) goto L85
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r1 = r6.a
                            r0 = 2131852276(0x7f117bf4, float:1.9338166E38)
                            android.widget.Toast r0 = android.widget.Toast.makeText(r1, r0, r4)
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
                            goto L9a
                        L85:
                            X.0LvA r1 = com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity.Companion
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r0 = r6.a
                            org.json.JSONObject r2 = r0.getStatus()
                            r1.getClass()
                            r1 = 3
                            r0 = -1
                            X.C562570LvA.LIZ(r1, r0, r0, r2)
                            com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity r0 = r6.a
                            r0.repair()
                        L9a:
                            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Le9
                            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Le9
                            if (r0 == 0) goto Lf5
                            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Le9
                            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Le9
                            if (r0 == 0) goto Lf5
                            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Le9
                            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le9
                            r2.<init>()     // Catch: java.lang.Exception -> Le9
                            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le9
                            r2.append(r0)     // Catch: java.lang.Exception -> Le9
                            java.lang.String r0 = ",2,"
                            r2.append(r0)     // Catch: java.lang.Exception -> Le9
                            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Le9
                            r2.append(r0)     // Catch: java.lang.Exception -> Le9
                            r1 = 44
                            r2.append(r1)     // Catch: java.lang.Exception -> Le9
                            if (r7 == 0) goto Lcc
                            goto Lce
                        Lcc:
                            r0 = 0
                            goto Ld6
                        Lce:
                            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Le9
                            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Le9
                        Ld6:
                            r2.append(r0)     // Catch: java.lang.Exception -> Le9
                            r2.append(r1)     // Catch: java.lang.Exception -> Le9
                            r2.append(r3)     // Catch: java.lang.Exception -> Le9
                            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Le9
                            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Le9
                            r0.LIZ(r1)     // Catch: java.lang.Exception -> Le9
                            return
                        Le9:
                            r4 = move-exception
                            java.lang.String r3 = "c.s.a.u.aw.set.ui.IMDBRepairActivity$initPage$3"
                            java.lang.String r2 = "com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity$initPage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        Lf5:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC553550Lgc.LIZ(X.0Lgc, android.view.View):void");
                    }
                });
            }
            TextTitleBar textTitleBar2 = this.titleBar;
            if (textTitleBar2 != null) {
                textTitleBar2.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Lgd
                    @Override // X.InterfaceC817150Vuo
                    public final void onEndBtnClick(View view3) {
                    }

                    @Override // X.InterfaceC817150Vuo
                    public final void onBackClick(View view3) {
                        DmtDialog.Builder builder = new DmtDialog.Builder(this.a);
                        builder.setTitle(R.string.__res_0x7f117c03);
                        builder.setPositiveButton(R.string.__res_0x7f117bfa, new ACListenerS541S0100000_13((Object) this.a, 12));
                        builder.setNegativeButton(R.string.__res_0x7f117c02, new ACListenerS541S0100000_13((Object) this.a, 13));
                        builder.setCancelable(false);
                        builder.create().showDmtDialog();
                    }
                });
            }
        }
        TextView textView6 = this.dbRepairDetail;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        TextView textView7 = this.dbInRepairDetail;
        if (textView7 != null) {
            textView7.setVisibility(8);
        }
    }

    public static boolean com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(IMDBRepairActivity iMDBRepairActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), iMDBRepairActivity.getClass().getName(), null);
        }
        return iMDBRepairActivity.com_ss_android_ugc_aweme_setting_ui_IMDBRepairActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
