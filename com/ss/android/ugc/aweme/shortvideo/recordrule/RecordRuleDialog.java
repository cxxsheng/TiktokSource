package com.ss.android.ugc.aweme.shortvideo.recordrule;

import X.C1017230cT8;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.recordrule.api.RecordRuleResponse;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecordRuleDialog extends AppCompatDialog {
    public static final C1017230cT8 Companion = new Object() { // from class: X.0cT8
    };
    public Integer articleType;
    public final Function0<Unit> hidePublishTips;
    public String popUpType;
    public Integer punishCode;
    public View ruleConfirmed;
    public TextView ruleContent;
    public View ruleDialogContainer;
    public TextView ruleTitle;
    public Integer ruleType;
    public final String uid;
    public Integer userType;

    public final void mobPublishRuleTipsClose() {
        CreativeMonitorExperiment.LJII("video_rule_popup_close", new ALambdaS907S0100000_23(this, 458));
    }

    public final void mobPublishRuleTipsShow() {
        CreativeMonitorExperiment.LJII("video_rule_popup_show", new ALambdaS907S0100000_23(this, 459));
    }

    public final void updateRuleTipsConfig(RecordRuleResponse recordRuleResponse) {
        if (recordRuleResponse != null) {
            Boolean boolLJJZZI = recordRuleResponse.LJJZZI();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLJJZZI, bool)) {
                TextView textView = this.ruleContent;
                if (textView != null) {
                    textView.setText(recordRuleResponse.LJJLL());
                }
                this.popUpType = "rule";
            }
            if (Intrinsics.areEqual(recordRuleResponse.LJJZ(), bool)) {
                TextView textView2 = this.ruleContent;
                if (textView2 != null) {
                    textView2.setText(recordRuleResponse.LJJLIIIJLJLI());
                }
                this.popUpType = "ban";
            }
            View view = this.ruleDialogContainer;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iDip2Px = (int) UIUtils.dip2Px(context, 412.0f);
                if (layoutParams2.height <= iDip2Px) {
                    iDip2Px = -2;
                }
                layoutParams2.height = iDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            }
            this.userType = recordRuleResponse.LJJLIIIJLLLLLLLZ();
            this.ruleType = recordRuleResponse.LJJLJ();
            this.articleType = recordRuleResponse.LJJLJLI();
            this.punishCode = recordRuleResponse.LJJLIIJ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        setContentView(R.layout.__res_0x7f0d20a7);
        this.ruleDialogContainer = findViewById(R.id.vow);
        this.ruleTitle = (TextView) findViewById(R.id.vo6);
        this.ruleContent = (TextView) findViewById(R.id._24l_res_0x7f0abcdd);
        this.ruleConfirmed = findViewById(R.id.vo5);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(getContext().getResources().getDrawable(R.color.__res_0x7f061c39));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), 1024);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window2.setAttributes(attributes);
        }
        setCancelable(false);
        TextView textView = this.ruleContent;
        if (textView != null) {
            textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        }
        View view = this.ruleConfirmed;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3941));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordRuleDialog(Context context, String uid, Function0<Unit> hidePublishTips) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(hidePublishTips, "hidePublishTips");
        this.uid = uid;
        this.hidePublishTips = hidePublishTips;
    }
}
