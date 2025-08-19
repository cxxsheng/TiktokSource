package com.ss.android.ugc.aweme.applet.publish;

import X.C1236304lq;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class AppletPublishOutPageDialog extends BottomSheetDialogFragment {
    public static final C1236304lq Companion = new C1236304lq();
    public Function0<Unit> action1ClickListener;
    public Function0<Unit> action2ClickListener;
    public boolean mCallDismiss;
    public AppletPublishOutPageParams mData;
    public DmtTextView mTvAction1;
    public DmtTextView mTvAction2;
    public DmtTextView mTvCancel;

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, AppletPublishOutPageParams appletPublishOutPageParams, Function0<Unit> function0, Function0<Unit> function02) {
        Companion.getClass();
        C1236304lq.LIZ(fragmentManager, appletPublishOutPageParams, function0, function02);
    }

    public final Function0<Unit> getAction1ClickListener() {
        return this.action1ClickListener;
    }

    public final Function0<Unit> getAction2ClickListener() {
        return this.action2ClickListener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.04lr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.bottom_dialog_anim);
                    }
                }
            }, 50L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Window window;
        if (!this.mCallDismiss && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(0);
        }
        super.onStop();
    }

    public final void setAction1ClickListener(Function0<Unit> function0) {
        this.action1ClickListener = function0;
    }

    public final void setAction2ClickListener(Function0<Unit> function0) {
        this.action2ClickListener = function0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mCallDismiss = true;
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1202e9);
        Bundle arguments = getArguments();
        AppletPublishOutPageParams appletPublishOutPageParams = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("args_data");
        } else {
            serializable = null;
        }
        if (serializable instanceof AppletPublishOutPageParams) {
            appletPublishOutPageParams = (AppletPublishOutPageParams) serializable;
        }
        this.mData = appletPublishOutPageParams;
    }

    private final void initViews(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0mo_res_0x7f0aad64);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mTvAction1 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0mp_res_0x7f0aad65);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mTvAction2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mTvCancel = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        AppletPublishOutPageParams appletPublishOutPageParams = this.mData;
        DmtTextView dmtTextView = null;
        if (appletPublishOutPageParams != null) {
            DmtTextView dmtTextView2 = this.mTvAction1;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvAction1");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(appletPublishOutPageParams.getAction1Text());
            DmtTextView dmtTextView3 = this.mTvAction2;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvAction2");
                dmtTextView3 = null;
            }
            dmtTextView3.setText(appletPublishOutPageParams.getAction2Text());
        }
        DmtTextView dmtTextView4 = this.mTvAction1;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvAction1");
            dmtTextView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS40S0100000_2(this, 1446));
        DmtTextView dmtTextView5 = this.mTvAction2;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvAction2");
            dmtTextView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS40S0100000_2(this, 1447));
        DmtTextView dmtTextView6 = this.mTvCancel;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvCancel");
        } else {
            dmtTextView = dmtTextView6;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 1448));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0261, viewGroup, false);
    }
}
