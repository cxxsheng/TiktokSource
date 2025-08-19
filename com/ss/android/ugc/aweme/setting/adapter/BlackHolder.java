package com.ss.android.ugc.aweme.setting.adapter;

import X.AbstractC19301010Wf;
import X.C08CP;
import X.C0LWJ;
import X.C0XNL;
import X.C1050920dLT;
import X.C19270310Kk;
import X.C19301110Wg;
import X.C556160Lkp;
import Y.ACListenerS560S0100000_38;
import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.api.BlockApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class BlackHolder extends AbstractC19301010Wf implements View.OnClickListener, WeakHandler.IHandler {
    public String mEnterFrom;
    public WeakHandler mHandler;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_setting_adapter_BlackHolder_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private boolean isBlock() {
        return this.mUser.isBlock();
    }

    private void removeItem() {
        Function1<User, Unit> function1;
        if (C19301110Wg.LIZ() && (function1 = this.removeListener) != null) {
            function1.invoke(this.mUser);
        }
    }

    private void showBlockDialog() {
        Activity activity = this.mActivity;
        if (activity != null && !activity.isFinishing()) {
            if (this.mUser.getUserNotShow() == 0) {
                DmtDialog.Builder builder = new DmtDialog.Builder(this.mActivity);
                builder.setMessage(R.string.__res_0x7f113bc0);
                builder.setPositiveButton(R.string.__res_0x7f116c49, new ACListenerS560S0100000_38(this, 15));
                builder.setNegativeButton(R.string.__res_0x7f116c48, (DialogInterface.OnClickListener) null);
                builder.create().showDefaultDialog();
                return;
            }
            C19270310Kk.LIZIZ.LJI(this, this.mUser, this.mEnterFrom, getActivity());
        }
    }

    @Override // X.AbstractC19301010Wf
    public void displayBlockStatus() {
        if (isBlock()) {
            this.mBlackBtn.setText(R.string.__res_0x7f116c60);
            this.mBlackBtn.setBackgroundResource(getUnBlockBackgroundResId());
            this.mBlackBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.TextPrimary));
        } else {
            this.mBlackBtn.setText(R.string.__res_0x7f116c47);
            this.mBlackBtn.setBackgroundResource(getBlockBackgroundResId());
            this.mBlackBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060095));
        }
    }

    public void bind(User user) {
        bind(user, 0);
    }

    private void doBlock(boolean z) {
        BlockApi.LIZJ(this.mHandler, this.mUser.getUid(), this.mUser.getSecUid(), !z ? 1 : 0, this.mBlockSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$1(C1050920dLT c1050920dLT) {
        User user;
        if (c1050920dLT != null && (user = this.mUser) != null && TextUtils.equals(user.getUid(), c1050920dLT.LIZ)) {
            User user2 = this.mUser;
            boolean z = true;
            if (c1050920dLT.LIZJ != 1) {
                z = false;
            }
            user2.setBlock(z);
            if (!isBlock()) {
                removeItem();
            }
            displayBlockStatus();
        }
    }

    public void com_ss_android_ugc_aweme_setting_adapter_BlackHolder__onClick$___twin___(View view) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), R.string.__res_0x7f116c58).show();
            return;
        }
        int id = view.getId();
        if (id != R.id.b0h && id != R.id.b0i) {
            if (id == R.id.b0m) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.mActivity, "aweme://user/profile/");
                smartRouteBuildRoute.withParam("uid", this.mUser.getUid());
                smartRouteBuildRoute.withParam("sec_user_id", this.mUser.getSecUid());
                smartRouteBuildRoute.open();
                return;
            }
            return;
        }
        if (!isBlock()) {
            showBlockDialog();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFrom);
            eventMapBuilderNewBuilder.appendParam("to_user_id", this.mUser.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_block", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.adapter.BlackHolder", "com.ss.android.ugc.aweme.setting.adapter.BlackHolder", "com_ss_android_ugc_aweme_setting_adapter_BlackHolder__onClick$___twin___", "(Landroid/view/View;)V", "0");
            return;
        }
        doBlock(true);
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.mEnterFrom);
        eventMapBuilderNewBuilder2.appendParam("to_user_id", this.mUser.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_unblock", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.adapter.BlackHolder", "com.ss.android.ugc.aweme.setting.adapter.BlackHolder", "com_ss_android_ugc_aweme_setting_adapter_BlackHolder__onClick$___twin___", "(Landroid/view/View;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a5  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleMsg(android.os.Message r12) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.adapter.BlackHolder.handleMsg(android.os.Message):void");
    }

    public void bind(User user, int i) {
        bind(user, i, 0);
    }

    public static void com_ss_android_ugc_aweme_setting_adapter_BlackHolder_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BlackHolder blackHolder, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_setting_adapter_BlackHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(blackHolder, view);
        } else {
            OperateMonitor.onClick(view, blackHolder.getClass().getName());
            com_ss_android_ugc_aweme_setting_adapter_BlackHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(blackHolder, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit lambda$new$0(Activity activity, C0LWJ c0lwj) {
        LifecycleOwner lifecycleOwner;
        if (activity instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) activity;
        } else {
            ComponentCallbacks2 validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) validTopActivity;
            } else {
                lifecycleOwner = null;
            }
        }
        c0lwj.LIZ = lifecycleOwner;
        return null;
    }

    public static void toastUnBlockSuccess(Context context, boolean z) {
        int i;
        if (context != null) {
            Resources resources = context.getResources();
            if (z) {
                i = R.string.__res_0x7f116c46;
            } else {
                i = R.string.__res_0x7f117f7a;
            }
            DmtToast.makeNegativeToast(context, resources.getString(i)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBlockDialog$2(DialogInterface dialogInterface, int i) {
        doBlock(false);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFrom);
        eventMapBuilderNewBuilder.appendParam("to_user_id", this.mUser.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_block", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.adapter.BlackHolder", "com.ss.android.ugc.aweme.setting.adapter.BlackHolder", "lambda$showBlockDialog$2", "(Landroid/content/DialogInterface;I)V", "0");
    }

    public BlackHolder(View view, Activity activity) {
        super(view, activity);
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BlackHolder_<init>_mHandler");
        this.mHandler = weakHandler;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mLlRoot, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBlackBtn, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBlackBtnClick, this);
        String stringExtra = activity.getIntent().getStringExtra("enter_from");
        this.mEnterFrom = stringExtra;
        if (TextUtils.equals(stringExtra, "privacy_setting")) {
            this.mEnterFrom = "blocklist";
        }
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new AObjectS327S0100000_38(activity, 22)), new AObjectS175S0100000_38(this, 209));
    }

    public static void com_ss_android_ugc_aweme_setting_adapter_BlackHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BlackHolder blackHolder, View view) {
        String simpleName;
        blackHolder.com_ss_android_ugc_aweme_setting_adapter_BlackHolder__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(blackHolder.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ada.BlackHolder", "com_ss_android_ugc_aweme_setting_adapter_BlackHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
