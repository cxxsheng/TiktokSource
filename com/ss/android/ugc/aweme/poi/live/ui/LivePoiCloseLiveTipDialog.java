package com.ss.android.ugc.aweme.poi.live.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LivePoiCloseLiveTipDialog extends Dialog {
    public final Function0<Unit> closeFun;

    public void com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void initView() {
        findViewById(R.id.title).setVisibility(8);
        findViewById(R.id.space).setVisibility(0);
        ((TextView) findViewById(R.id.content)).setText(R.string.__res_0x7f1169c3);
        ((TextView) findViewById(R.id.fur)).setText(R.string.__res_0x7f1169c2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.fur), new ACListenerS40S0100000_2(this, 3374));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 3375));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LivePoiCloseLiveTipDialog livePoiCloseLiveTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(livePoiCloseLiveTipDialog, false);
        }
        livePoiCloseLiveTipDialog.com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LivePoiCloseLiveTipDialog livePoiCloseLiveTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(livePoiCloseLiveTipDialog, true);
        }
        livePoiCloseLiveTipDialog.com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LivePoiCloseLiveTipDialog livePoiCloseLiveTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(livePoiCloseLiveTipDialog, false);
        }
        livePoiCloseLiveTipDialog.com_ss_android_ugc_aweme_poi_live_ui_LivePoiCloseLiveTipDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d28c3);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePoiCloseLiveTipDialog(Context mContext, Function0<Unit> closeFun) {
        super(mContext, R.style.__res_0x7f12092d);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(closeFun, "closeFun");
        this.closeFun = closeFun;
    }
}
