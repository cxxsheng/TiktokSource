package com.ss.android.ugc.aweme.goldbooster.red_packet;

import X.C1144030fle;
import X.C1261570ipE;
import X.C1288404uF;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CloseAlienationPendantDialog extends Dialog {
    public static final C1288404uF Companion = new Object() { // from class: X.04uF
    };

    public void com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseAlienationPendantDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CloseAlienationPendantDialog closeAlienationPendantDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(closeAlienationPendantDialog, false);
        }
        closeAlienationPendantDialog.com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CloseAlienationPendantDialog closeAlienationPendantDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(closeAlienationPendantDialog, true);
        }
        closeAlienationPendantDialog.com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CloseAlienationPendantDialog closeAlienationPendantDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(closeAlienationPendantDialog, false);
        }
        closeAlienationPendantDialog.com_ss_android_ugc_aweme_goldbooster_red_packet_CloseAlienationPendantDialog__onStop$___twin___();
    }

    public final void sendClickEvent(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_bar_pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.red_packet.CloseAlienationPendantDialog", "com.ss.android.ugc.aweme.goldbooster.red_packet.CloseAlienationPendantDialog", "sendClickEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d14ca);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCanceledOnTouchOutside(false);
        TrackerAttributionWrapper.LIZLLL("close_bar_pop_show", "com.ss.android.ugc.aweme.goldbooster.red_packet.CloseAlienationPendantDialog", "com.ss.android.ugc.aweme.goldbooster.red_packet.CloseAlienationPendantDialog", "onCreate", "(Landroid/os/Bundle;)V", "0");
        TextView textView = (TextView) findViewById(R.id._24z_res_0x7f0abceb);
        if (textView != null) {
            textView.setText("是否确认关闭入口");
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT_BOLD;
            }
            textView.setTypeface(fontSync);
        }
        TextView textView2 = (TextView) findViewById(R.id._24y_res_0x7f0abcea);
        if (textView2 != null) {
            IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
            if (iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
                str = "关闭后还可以通过右上角-赚钱福袋登\n录领取";
            } else if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
                str = "关闭后还可以通过底部-赚钱福袋登\n录领取";
            } else {
                str = "";
            }
            textView2.setText(str);
        }
        View viewFindViewById = findViewById(R.id.nfh);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2286));
        }
        TextView textView3 = (TextView) findViewById(R.id._24w_res_0x7f0abce8);
        if (textView3 != null) {
            textView3.setText("确认关闭");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 2287));
        }
        TextView textView4 = (TextView) findViewById(R.id._24x_res_0x7f0abce9);
        if (textView4 != null) {
            textView4.setText("去登录领现金");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 2288));
        }
    }
}
