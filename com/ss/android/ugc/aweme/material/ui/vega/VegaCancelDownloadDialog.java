package com.ss.android.ugc.aweme.material.ui.vega;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class VegaCancelDownloadDialog extends Dialog {
    public ImageView ivDialogIcon;
    public final Function0<Unit> onCancelDownload;
    public final Function0<Unit> onContinueDownload;
    public TextView tvCancelDownloadBtn;
    public TextView tvContinueDownloadBtn;
    public TextView tvDialogTitle;
    public final String vegaType;

    public void com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getOnCancelDownload() {
        return this.onCancelDownload;
    }

    public final Function0<Unit> getOnContinueDownload() {
        return this.onContinueDownload;
    }

    public final String getVegaType() {
        return this.vegaType;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(VegaCancelDownloadDialog vegaCancelDownloadDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vegaCancelDownloadDialog, false);
        }
        vegaCancelDownloadDialog.com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(VegaCancelDownloadDialog vegaCancelDownloadDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vegaCancelDownloadDialog, true);
        }
        vegaCancelDownloadDialog.com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(VegaCancelDownloadDialog vegaCancelDownloadDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vegaCancelDownloadDialog, false);
        }
        vegaCancelDownloadDialog.com_ss_android_ugc_aweme_material_ui_vega_VegaCancelDownloadDialog__onStop$___twin___();
    }

    private final void mobEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("install_pop", jSONObject, "com.ss.android.ugc.aweme.material.ui.vega.VegaCancelDownloadDialog", "com.ss.android.ugc.aweme.material.ui.vega.VegaCancelDownloadDialog", "mobEvent", "(Ljava/lang/String;)V", "0");
    }

    private final int getTitleResourceId(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -731943687) {
                if (iHashCode != 3836) {
                    if (iHashCode == 1333268606 && str.equals("video_cut")) {
                        return R.string.__res_0x7f112451;
                    }
                    return R.string.__res_0x7f11244f;
                }
                if (str.equals("xt")) {
                    return R.string.__res_0x7f112452;
                }
                return R.string.__res_0x7f11244f;
            }
            if (str.equals("dreamina")) {
                return R.string.__res_0x7f112450;
            }
            return R.string.__res_0x7f11244f;
        }
        return R.string.__res_0x7f11244f;
    }

    private final Integer getIconResourceId(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -731943687) {
                if (iHashCode != 3836) {
                    if (iHashCode == 1333268606 && str.equals("video_cut")) {
                        return Integer.valueOf(R.drawable.__res_0x7f081e22);
                    }
                    return null;
                }
                if (str.equals("xt")) {
                    return Integer.valueOf(R.drawable.__res_0x7f081e23);
                }
                return null;
            }
            if (str.equals("dreamina")) {
                return Integer.valueOf(R.drawable.__res_0x7f081e21);
            }
            return null;
        }
        return null;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0b57);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCanceledOnTouchOutside(false);
        this.ivDialogIcon = (ImageView) findViewById(R.id.mvg);
        Integer iconResourceId = getIconResourceId(this.vegaType);
        if (iconResourceId != null) {
            int iIntValue = iconResourceId.intValue();
            ImageView imageView = this.ivDialogIcon;
            if (imageView != null) {
                imageView.setImageResource(iIntValue);
            }
            ImageView imageView2 = this.ivDialogIcon;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        }
        this.tvDialogTitle = (TextView) findViewById(R.id._15g_res_0x7f0ab6b3);
        int titleResourceId = getTitleResourceId(this.vegaType);
        TextView textView = this.tvDialogTitle;
        if (textView != null) {
            textView.setText(titleResourceId);
        }
        TextView textView2 = (TextView) findViewById(R.id._1ug_res_0x7f0ab4fb);
        this.tvCancelDownloadBtn = textView2;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 3109));
        }
        TextView textView3 = (TextView) findViewById(R.id._105_res_0x7f0ab604);
        this.tvContinueDownloadBtn = textView3;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 3110));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VegaCancelDownloadDialog(Context context, String str, Function0<Unit> onCancelDownload, Function0<Unit> onContinueDownload) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCancelDownload, "onCancelDownload");
        Intrinsics.checkNotNullParameter(onContinueDownload, "onContinueDownload");
        this.vegaType = str;
        this.onCancelDownload = onCancelDownload;
        this.onContinueDownload = onContinueDownload;
    }
}
