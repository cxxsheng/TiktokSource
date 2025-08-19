package com.ss.android.ugc.aweme.sec.accountseal;

import X.C1261570ipE;
import X.C291980BPt;
import X.C818860VxZ;
import X.InterfaceC296550Bd4;
import X.InterfaceC296560Bd5;
import Y.ACListenerS19S0200000_6;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class SecAccountSealDialogInterceptor implements InterfaceC296550Bd4 {

    public static final class SecAccountSealDialog extends Dialog {
        public final InterfaceC296560Bd5 call;
        public final JSONObject config;

        public void com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SecAccountSealDialog secAccountSealDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(secAccountSealDialog, false);
            }
            secAccountSealDialog.com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SecAccountSealDialog secAccountSealDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(secAccountSealDialog, true);
            }
            secAccountSealDialog.com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SecAccountSealDialog secAccountSealDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(secAccountSealDialog, false);
            }
            secAccountSealDialog.com_ss_android_ugc_aweme_sec_accountseal_SecAccountSealDialogInterceptor$SecAccountSealDialog__onStop$___twin___();
        }

        private final View generateDividerView(boolean z) {
            if (z) {
                View view = new View(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, (int) view.getContext().getResources().getDimension(R.dimen.__res_0x7f0700d4)));
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.LineReverse2));
                return view;
            }
            View view2 = new View(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams((int) view2.getContext().getResources().getDimension(R.dimen.__res_0x7f0700d4), -1));
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.LineReverse2));
            return view2;
        }

        private final TextView generateTextView(boolean z) {
            LinearLayout.LayoutParams layoutParams;
            if (z) {
                layoutParams = new LinearLayout.LayoutParams(-1, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f0700d3));
                layoutParams.setMargins((int) getContext().getResources().getDimension(R.dimen.__res_0x7f0700d5), 0, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f0700d5), 0);
            } else {
                layoutParams = new LinearLayout.LayoutParams(0, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f0700d3), 1.0f);
            }
            TextView textView = new TextView(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            textView.setGravity(17);
            TextViewCompat.setTextAppearance(textView, R.style.__res_0x7f1205d7);
            return textView;
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            boolean z;
            boolean z2;
            super.onCreate(bundle);
            setContentView(R.layout.__res_0x7f0d0bb2);
            setCancelable(false);
            TextView textView = (TextView) findViewById(R.id.rs);
            TextView textView2 = (TextView) findViewById(R.id.rr);
            String strOptString = this.config.optString("message");
            if (strOptString != null && strOptString.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                textView.setVisibility(8);
                textView2.setText(this.config.optString(MiPushMessage.KEY_TITLE));
            } else {
                textView.setText(this.config.optString(MiPushMessage.KEY_TITLE));
                textView2.setText(strOptString);
            }
            JSONArray jSONArrayOptJSONArray = this.config.optJSONArray("options");
            if (jSONArrayOptJSONArray != null) {
                LinearLayout linearLayout = (LinearLayout) findViewById(R.id.rq);
                if (jSONArrayOptJSONArray.length() > 2) {
                    linearLayout.setOrientation(1);
                    JSONArray jSONArray = new JSONArray();
                    for (int length = jSONArrayOptJSONArray.length() - 1; -1 < length; length--) {
                        jSONArray.put(jSONArrayOptJSONArray.optJSONObject(length));
                    }
                    jSONArrayOptJSONArray = jSONArray;
                    z2 = true;
                } else {
                    z2 = false;
                }
                int length2 = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length2; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    TextView textViewGenerateTextView = generateTextView(z2);
                    textViewGenerateTextView.setText(jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewGenerateTextView, new ACListenerS19S0200000_6(this, jSONObjectOptJSONObject, 122));
                    linearLayout.addView(textViewGenerateTextView);
                    if (i != jSONArrayOptJSONArray.length() - 1) {
                        linearLayout.addView(generateDividerView(z2));
                    }
                    if (jSONObjectOptJSONObject.optInt("id") == 4) {
                        textViewGenerateTextView.setTypeface(Typeface.DEFAULT);
                        textViewGenerateTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecAccountSealDialog(Context context, JSONObject config, InterfaceC296560Bd5 call) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(call, "call");
            this.config = config;
            this.call = call;
        }
    }

    @Override // X.InterfaceC296550Bd4
    public final void LIZ(Context context, JSONObject config, C291980BPt call) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(call, "call");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SecAccountSealDialog(context, config, call));
    }
}
