package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C0W3L;
import X.C0W3M;
import X.C0XNL;
import X.C1074380dxJ;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CleanDeletedAwemeDialog extends AppCompatDialog implements View.OnClickListener, C0W3M {
    public final Activity mActivity;
    public Aweme mAweme;
    public final DmtTextView mCancelBtn;
    public final DmtTextView mConfirmBtn;
    public Function0<Unit> mConfirmCallback;
    public final Lazy mDiggPresenter$delegate;
    public final View mRootView;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_profile_ui_widget_CleanDeletedAwemeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final C0W3L getMDiggPresenter() {
        return (C0W3L) this.mDiggPresenter$delegate.getValue();
    }

    public final void setAweme(Aweme aweme) {
        this.mAweme = aweme;
    }

    public final void setConfirmCallBack(Function0<Unit> function0) {
        this.mConfirmCallback = function0;
    }

    @Override // X.C0W3M
    public void onItemDiggFailed(Exception exc) {
        String message;
        String message2 = null;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        if (!TextUtils.isEmpty(message)) {
            Activity activity = this.mActivity;
            if (exc != null) {
                message2 = exc.getMessage();
            }
            DmtToast.makePositiveToast(activity, message2).show();
        }
    }

    @Override // X.C0W3M
    public void onItemDiggSuccess(Pair<String, Integer> pair) {
        DmtToast.makePositiveToast(this.mActivity, R.string.__res_0x7f112ad2).show();
        Function0<Unit> function0 = this.mConfirmCallback;
        if (function0 != null) {
            function0.invoke();
        }
        dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanDeletedAwemeDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mActivity = (Activity) context;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d2a55, null);
        this.mRootView = viewInflate;
        this.mCancelBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b5b);
        this.mConfirmBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d5y);
        this.mDiggPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 546));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(this.mRootView);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-2, -2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelBtn, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirmBtn, this);
    }

    public void com_ss_android_ugc_aweme_profile_ui_widget_CleanDeletedAwemeDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        String aid = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.b5b) {
                dismiss();
                return;
            }
            if (numValueOf.intValue() != R.id.d5y) {
                return;
            }
            T t2 = getMDiggPresenter().mModel;
            if (t2 != 0 && (t2 instanceof C1074380dxJ)) {
                C0W3L mDiggPresenter = getMDiggPresenter();
                Object[] objArr = new Object[1];
                Aweme aweme = this.mAweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                objArr[0] = new DiggRequestParams(aid, false, 0, "personal_homepage", null, 0, 0, null, false, null, 65520);
                mDiggPresenter.sendRequest(objArr);
                return;
            }
            C0W3L mDiggPresenter2 = getMDiggPresenter();
            Object[] objArr2 = new Object[3];
            Aweme aweme2 = this.mAweme;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            objArr2[0] = aid;
            objArr2[1] = 0;
            objArr2[2] = "personal_homepage";
            mDiggPresenter2.sendRequest(objArr2);
        }
    }

    public static void com_ss_android_ugc_aweme_profile_ui_widget_CleanDeletedAwemeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CleanDeletedAwemeDialog cleanDeletedAwemeDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_profile_ui_widget_CleanDeletedAwemeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(cleanDeletedAwemeDialog, view);
        } else {
            OperateMonitor.onClick(view, cleanDeletedAwemeDialog.getClass().getName());
            com_ss_android_ugc_aweme_profile_ui_widget_CleanDeletedAwemeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(cleanDeletedAwemeDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_profile_ui_widget_CleanDeletedAwemeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CleanDeletedAwemeDialog cleanDeletedAwemeDialog, View view) {
        String simpleName;
        cleanDeletedAwemeDialog.com_ss_android_ugc_aweme_profile_ui_widget_CleanDeletedAwemeDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(cleanDeletedAwemeDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.CleanDeletedAwemeDialog", "com_ss_android_ugc_aweme_profile_ui_widget_CleanDeletedAwemeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
