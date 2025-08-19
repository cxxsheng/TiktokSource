package com.bytedance.ies.ugc.aweme.hangout.feed.debug;

import X.C1251604oJ;
import X.C1261570ipE;
import X.C1282504tI;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.hangout.feed.debug.HangoutDebugToolDialog;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;

/* loaded from: classes23.dex */
public final class HangoutDebugToolDialog extends Dialog {
    public static final C1282504tI Companion = new Object() { // from class: X.04tI
    };
    public final Lazy toolVM$delegate;

    private final void initFeTools() {
    }

    public void com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final C1251604oJ getToolVM() {
        return (C1251604oJ) this.toolVM$delegate.getValue();
    }

    private final void initDebug() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.jx7), new ACListenerS40S0100000_2(this, 1109));
    }

    private final void initSwitches() {
        Switch r1 = (Switch) findViewById(R.id._0it_res_0x7f0aacc9);
        Companion.getClass();
        r1.setChecked(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id._0it_res_0x7f0aacc9), new CompoundButton.OnCheckedChangeListener() { // from class: X.04tJ
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HangoutDebugToolDialog.Companion.getClass();
                HangoutUtilsKt.LIZ().storeBoolean("key_time_mock_switch", z);
            }
        });
    }

    private final void initKevaTools() {
        View viewFindViewById = findViewById(R.id.dut);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, viewFindViewById, 212));
        View viewFindViewById2 = findViewById(R.id.dus);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS4S0300000_2(viewFindViewById2, viewFindViewById2, this, 31));
        View viewFindViewById3 = findViewById(R.id.duu);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(viewFindViewById3, viewFindViewById3, 213));
    }

    public void com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.5f);
            window.setLayout((int) (UIUtils.getScreenWidth(window.getContext()) * 0.9f), (int) (UIUtils.getScreenHeight(window.getContext()) * 0.7f));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(HangoutDebugToolDialog hangoutDebugToolDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(hangoutDebugToolDialog, false);
        }
        hangoutDebugToolDialog.com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog__hide$___twin___();
    }

    public static void com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(HangoutDebugToolDialog hangoutDebugToolDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(hangoutDebugToolDialog, true);
        }
        hangoutDebugToolDialog.com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog__onStart$___twin___();
    }

    public static void com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(HangoutDebugToolDialog hangoutDebugToolDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(hangoutDebugToolDialog, false);
        }
        hangoutDebugToolDialog.com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog__onStop$___twin___();
    }

    public HangoutDebugToolDialog(Context context) {
        super(context);
        this.toolVM$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS833S0100000_2(context, 155));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1510);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.mgx), new ACListenerS40S0100000_2(this, 1110));
        initKevaTools();
        initFeTools();
        initSwitches();
        initDebug();
    }

    private final void setClearKevaListener(View view, Function1<? super View, Unit> function1) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(view, function1, view, 32));
    }
}
