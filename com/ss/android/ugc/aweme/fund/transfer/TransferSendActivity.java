package com.ss.android.ugc.aweme.fund.transfer;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1AXP;
import X.C801702xw;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel;
import com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferSendViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class TransferSendActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int g = 0;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 691));
    public TransferSendPanel f;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "im_transfer_send";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        TransferSendParams transferSendParams = ((TransferSendViewModel) this.e.getValue()).c;
        Intrinsics.checkNotNull(transferSendParams);
        C1AXP.LJIIL("back", transferSendParams);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
        TransferSendPanel transferSendPanel = this.f;
        if (transferSendPanel != null) {
            transferSendPanel.LJIIL().cl1().setValue(Boolean.FALSE);
            transferSendPanel.LJIIL().a = true;
        }
        TransferPaymentUtils.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.tra.TransferSendActivity", "com_ss_android_ugc_aweme_fund_transfer_TransferSendActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fun.tra.TransferSendActivity", "com_ss_android_ugc_aweme_fund_transfer_TransferSendActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void X3(TransferSendActivity transferSendActivity) {
        transferSendActivity.getClass();
        EventBusWrapper.unregister(transferSendActivity);
        transferSendActivity.finish();
        transferSendActivity.overridePendingTransition(0, R.anim.__res_0x7f0101b8);
    }

    @Subscribe
    public final void onEvent(C801702xw event) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(event, "event");
        TransferSendPanel transferSendPanel = this.f;
        if (transferSendPanel != null && (viewGroup2 = transferSendPanel.LIZIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        TransferSendPanel transferSendPanel2 = this.f;
        if (transferSendPanel2 != null && (viewGroup = transferSendPanel2.LIZIZ) != null) {
            viewGroup.setVisibility(8);
        }
        CJPayKotlinExtensionsKt.postDelaySafely(this, new ALambdaS877S0100000_46(this, 690), 300L);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TransferSendParams transferSendParams;
        String name = TransferSendActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (IMProxy.get().getMessageService().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        super.onCreate(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("params");
        View view = null;
        if ((serializableExtra instanceof TransferSendParams) && (transferSendParams = (TransferSendParams) serializableExtra) != null && transferSendParams.isValid()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1670);
            if (this.d == null) {
                this.d = new LinkedHashMap();
            }
            View viewFindViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(R.id.e2m));
            if (viewFindViewById == null) {
                viewFindViewById = findViewById(R.id.e2m);
                if (viewFindViewById != null) {
                    this.d.put(Integer.valueOf(R.id.e2m), viewFindViewById);
                    view = viewFindViewById;
                }
            } else {
                view = viewFindViewById;
            }
            TransferSendPanel transferSendPanel = new TransferSendPanel(this, (ViewGroup) view);
            this.f = transferSendPanel;
            transferSendPanel.LJIILIIL(transferSendParams);
            EventBusWrapper.register(this);
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TransferSendActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
