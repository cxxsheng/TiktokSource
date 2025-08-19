package com.ss.android.ugc.aweme.comment.ui.publish;

import X.C05EM;
import X.C05EP;
import X.C0XNL;
import X.C1317804yz;
import X.C1317904z0;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.model.RiskRemindInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PublishRiskCheckBottomSheetDialogFragment extends BottomSheetDialogFragment implements View.OnClickListener, SceneInterface {
    public static final C05EM Companion = new C05EM();
    public boolean mHasClick;
    public C05EP mListener;
    public int peekHeight = UnitUtils.dp2px(203.0d);

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, Bundle bundle, C05EP c05ep) {
        Companion.getClass();
        C05EM.LIZ(fragmentManager, bundle, c05ep);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/publish/PublishRiskCheckBottomSheetDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PublishRiskCheckBottomSheetDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_comment_ui_publish_PublishRiskCheckBottomSheetDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mListener = null;
    }

    @JvmStatic
    public static final PublishRiskCheckBottomSheetDialogFragment newInstance() {
        Companion.getClass();
        return new PublishRiskCheckBottomSheetDialogFragment();
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        TrackerAttributionWrapper.LIZLLL("cmt_alert_show", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobRiskDialogShow", "()V", ProfileManager.VERSION);
        setPeekHeight();
    }

    private final void setPeekHeight() {
        int measuredHeight;
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ssn)) != null) {
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        this.peekHeight = Math.max(measuredHeight, this.peekHeight);
        View view3 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(this.peekHeight);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.peekHeight;
        }
    }

    public final void setListener(C05EP dismissListener) {
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        this.mListener = dismissListener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120646);
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C05EP c05ep = this.mListener;
        if (c05ep != null) {
            c05ep.onDismiss(this.mHasClick);
        }
        this.mListener = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05EO
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.05EN
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    public void com_ss_android_ugc_aweme_comment_ui_publish_PublishRiskCheckBottomSheetDialogFragment__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() != R.id.ssn && numValueOf.intValue() != R.id.v9__res_0x7f0a9185) {
                if (numValueOf.intValue() == R.id.hek) {
                    this.mHasClick = true;
                    C05EP c05ep = this.mListener;
                    if (c05ep != null) {
                        c05ep.LIZ();
                    }
                    dismissAllowingStateLoss();
                    return;
                }
                if (numValueOf.intValue() != R.id.u5h) {
                    return;
                }
                this.mHasClick = true;
                C05EP c05ep2 = this.mListener;
                if (c05ep2 != null) {
                    c05ep2.LIZIZ(true);
                }
                dismissAllowingStateLoss();
                return;
            }
            this.mHasClick = true;
            C05EP c05ep3 = this.mListener;
            if (c05ep3 != null) {
                c05ep3.LIZIZ(false);
            }
            dismissAllowingStateLoss();
        }
    }

    private final void initView(View view) {
        RiskRemindInfo riskRemindInfo;
        Bundle arguments = getArguments();
        String content = null;
        if (arguments != null) {
            riskRemindInfo = (RiskRemindInfo) arguments.getParcelable("key_risk_info");
        } else {
            riskRemindInfo = null;
        }
        float fDp2px = UnitUtils.dp2px(12);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            c1317904z0LIZ.LIZ(R.color.BGReverse);
            c1317904z0LIZ.LIZIZ(fDp2px, fDp2px, 0.0f, 0.0f);
            c1317904z0LIZ.LIZJ();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5h);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            c1317904z0LIZ2.LIZ(R.color.BGInputReverse);
            c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(4));
            c1317904z0LIZ2.LIZJ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hek);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        C1317904z0 c1317904z0LIZ3 = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        c1317904z0LIZ3.LIZ(R.color.__res_0x7f060156);
        c1317904z0LIZ3.LIZJ.setCornerRadius(UnitUtils.dp2px(4));
        c1317904z0LIZ3.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehv);
        if (textView != null) {
            if (riskRemindInfo != null) {
                content = riskRemindInfo.getContent();
            }
            textView.setText(content);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getResources().getConfiguration().orientation == 2) {
                int screenHeight = (ScreenUtils.getScreenHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getContext()) - UnitUtils.dp2px(375)) / 2;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setPadding(screenHeight, 0, screenHeight, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    public static void com_ss_android_ugc_aweme_comment_ui_publish_PublishRiskCheckBottomSheetDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PublishRiskCheckBottomSheetDialogFragment publishRiskCheckBottomSheetDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_comment_ui_publish_PublishRiskCheckBottomSheetDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(publishRiskCheckBottomSheetDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, publishRiskCheckBottomSheetDialogFragment.getClass().getName());
            com_ss_android_ugc_aweme_comment_ui_publish_PublishRiskCheckBottomSheetDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(publishRiskCheckBottomSheetDialogFragment, view);
        }
    }

    public static void com_ss_android_ugc_aweme_comment_ui_publish_PublishRiskCheckBottomSheetDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PublishRiskCheckBottomSheetDialogFragment publishRiskCheckBottomSheetDialogFragment, View view) {
        String simpleName;
        publishRiskCheckBottomSheetDialogFragment.com_ss_android_ugc_aweme_comment_ui_publish_PublishRiskCheckBottomSheetDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(publishRiskCheckBottomSheetDialogFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.pu.PublishRiskCheckBottomSheetDialogFragment", "com_ss_android_ugc_aweme_comment_ui_publish_PublishRiskCheckBottomSheetDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d04ad, viewGroup, false);
    }
}
