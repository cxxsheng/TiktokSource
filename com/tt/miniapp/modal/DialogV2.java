package com.tt.miniapp.modal;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes43.dex */
public class DialogV2 implements DialogInterface {
    public boolean mCancelable = true;
    public final Context mContext;
    public final FrameLayout mDialogRoot;
    public DialogInterface.OnCancelListener mOnCancelListener;
    public final FrameLayout mParentContainer;

    @Override // android.content.DialogInterface
    public void cancel() {
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public final Context getContext() {
        return this.mContext;
    }

    public void show() {
        this.mParentContainer.addView(this.mDialogRoot);
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        FrameLayout frameLayout = this.mParentContainer;
        if (frameLayout != null && frameLayout.indexOfChild(this.mDialogRoot) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mParentContainer, this.mDialogRoot);
        }
    }

    public void setCancelable(boolean z) {
        this.mCancelable = z;
    }

    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
    }

    public <T extends View> T findViewById(int i) {
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mDialogRoot, i);
    }

    public void setContentView(View view) {
        this.mDialogRoot.addView(view);
    }

    public void setCanceledOnTouchOutside(boolean z) {
        if (z && !this.mCancelable) {
            this.mCancelable = true;
        }
        this.mDialogRoot.setClickable(z);
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDialogRoot, new View.OnClickListener() { // from class: com.tt.miniapp.modal.DialogV2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_modal_DialogV2$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_modal_DialogV2$1__onClick$___twin___(View view) {
                    DialogV2 dialogV2 = DialogV2.this;
                    if (dialogV2.mCancelable) {
                        dialogV2.cancel();
                    }
                }

                public static void com_tt_miniapp_modal_DialogV2$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_modal_DialogV2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_modal_DialogV2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_modal_DialogV2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_modal_DialogV2$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.modal.DialogV2$1", "com_tt_miniapp_modal_DialogV2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDialogRoot, null);
        }
    }

    public DialogV2(Activity activity, FrameLayout frameLayout, int i) {
        this.mContext = activity;
        this.mParentContainer = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.mDialogRoot = frameLayout2;
        frameLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F000000"));
    }
}
