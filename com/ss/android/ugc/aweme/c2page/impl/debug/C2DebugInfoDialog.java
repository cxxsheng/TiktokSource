package com.ss.android.ugc.aweme.c2page.impl.debug;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class C2DebugInfoDialog extends Dialog {
    public final String info;

    public void com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            window.setLayout((int) (UIUtils.getScreenWidth(window.getContext()) * 0.75f), (int) (UIUtils.getScreenHeight(window.getContext()) * 0.6f));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(C2DebugInfoDialog c2DebugInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(c2DebugInfoDialog, false);
        }
        c2DebugInfoDialog.com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(C2DebugInfoDialog c2DebugInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(c2DebugInfoDialog, true);
        }
        c2DebugInfoDialog.com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(C2DebugInfoDialog c2DebugInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(c2DebugInfoDialog, false);
        }
        c2DebugInfoDialog.com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1107);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 1517));
        TextView textView = (TextView) findViewById(R.id._2g1_res_0x7f0ab922);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        textView.setText(this.info);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.05iU
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1470305iU.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1470305iU viewOnLongClickListenerC1470305iU, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1470305iU.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.deb.C2DebugInfoDialog$onCreate$2", "com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC1470305iU.getClass();
                try {
                    Object systemService = viewOnLongClickListenerC1470305iU.a.getContext().getSystemService("clipboard");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) systemService, TokenCert.Companion.with("bpea-clipboard_for_hangout_copy"), ClipData.newPlainText("debug_info", viewOnLongClickListenerC1470305iU.a.info));
                    DmtToast.makeNeutralToast(viewOnLongClickListenerC1470305iU.a.getContext(), "复制成功").show();
                } catch (SecurityException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2p.im.deb.C2DebugInfoDialog$onCreate$2", "com_ss_android_ugc_aweme_c2page_impl_debug_C2DebugInfoDialog$onCreate$2__onLongClick$___twin___", "java/lang/SecurityException", ProfileManager.VERSION);
                    DmtToast.makeNeutralToast(viewOnLongClickListenerC1470305iU.a.getContext(), "复制失败").show();
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2DebugInfoDialog(Context context, String info) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        this.info = info;
    }
}
