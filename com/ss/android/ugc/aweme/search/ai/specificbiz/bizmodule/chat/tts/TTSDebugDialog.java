package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.tts;

import X.C1261570ipE;
import X.C818860VxZ;
import X.C964950b6o;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class TTSDebugDialog extends Dialog {
    public final FragmentActivity activity;

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTSDebugDialog(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(TTSDebugDialog tTSDebugDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(tTSDebugDialog, false);
        }
        tTSDebugDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(TTSDebugDialog tTSDebugDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(tTSDebugDialog, true);
        }
        tTSDebugDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(TTSDebugDialog tTSDebugDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(tTSDebugDialog, false);
        }
        tTSDebugDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_TTSDebugDialog__onStop$___twin___();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x01b3  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.tts.TTSDebugDialog.onCreate(android.os.Bundle):void");
    }

    private final LinearLayout buildTile(String str, List<C964950b6o> list) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setPadding(16, 16, 16, 16);
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextSize(18.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        for (C964950b6o c964950b6o : list) {
            Button button = new Button(getContext());
            button.setText(c964950b6o.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, new LinearLayout.LayoutParams(-2, -2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(c964950b6o.LIZIZ, (Function1<? super View, Unit>) 3668));
            linearLayout2.addView(button);
        }
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }
}
