package com.ss.android.ugc.aweme.poi.ui;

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
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PoiAwemeAddPoiTipDialog extends Dialog {
    public final Function0<Unit> confirmAdd;
    public final String eventType;
    public final Context mContext;
    public final PoiStruct poiStruct;

    public void com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Context getMContext() {
        return this.mContext;
    }

    private final void initView() {
        ((TextView) findViewById(R.id.title)).setText(R.string.__res_0x7f116888);
        ((TextView) findViewById(R.id.content)).setText(R.string.__res_0x7f116886);
        ((TextView) findViewById(R.id.fur)).setText(R.string.__res_0x7f116887);
        ((TextView) findViewById(R.id.b5b)).setText(R.string.__res_0x7f116885);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.fur), new ACListenerS40S0100000_2(this, 3415));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 3416));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PoiAwemeAddPoiTipDialog poiAwemeAddPoiTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiAwemeAddPoiTipDialog, false);
        }
        poiAwemeAddPoiTipDialog.com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PoiAwemeAddPoiTipDialog poiAwemeAddPoiTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiAwemeAddPoiTipDialog, true);
        }
        poiAwemeAddPoiTipDialog.com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PoiAwemeAddPoiTipDialog poiAwemeAddPoiTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiAwemeAddPoiTipDialog, false);
        }
        poiAwemeAddPoiTipDialog.com_ss_android_ugc_aweme_poi_ui_PoiAwemeAddPoiTipDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d28c3);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAwemeAddPoiTipDialog(Context mContext, String eventType, PoiStruct poiStruct, Function0<Unit> confirmAdd) {
        super(mContext, R.style.__res_0x7f12092d);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        Intrinsics.checkNotNullParameter(confirmAdd, "confirmAdd");
        this.mContext = mContext;
        this.eventType = eventType;
        this.poiStruct = poiStruct;
        this.confirmAdd = confirmAdd;
    }
}
