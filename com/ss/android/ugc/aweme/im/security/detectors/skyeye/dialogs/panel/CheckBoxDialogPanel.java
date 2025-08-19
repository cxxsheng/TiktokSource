package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel;

import X.C11A6;
import X.C15K6;
import X.C1707880uR5;
import X.C1751510vZS;
import X.C1833610xhs;
import X.C1866710yZG;
import X.InterfaceC20542515Js;
import Y.ACListenerS14S1200000_34;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS79S0100000_42;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.AudioConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOption;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOptionItem;
import com.ss.android.ugc.exview.ExView;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CheckBoxDialogPanel extends BaseDialogPanel {
    public final View LJI;
    public final SimpleDraweeView LJII;
    public final DuxTextView LJIIIIZZ;
    public final DuxTextView LJIIIZ;
    public final C1751510vZS LJIIJ;
    public final DuxTextView LJIIJJI;
    public final View LJIIL;
    public final DuxTextView LJIILIIL;
    public final DuxImageView LJIILJJIL;
    public final C15K6 LJIILL;

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.BaseDialogPanel
    public final View LIZIZ() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.BaseDialogPanel
    public final void LJIIIZ() {
        C1833610xhs c1833610xhs = this.LJIIJ.LJII;
        if (c1833610xhs != null) {
            c1833610xhs.LJIILL("onStop", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.BaseDialogPanel
    public final void LJII() throws JSONException {
        long jLongValue;
        String str;
        AudioConfig audioConfigLIZ;
        Long lLIZ;
        float f = this.LJIIJ.LJIIIZ;
        if (!TextUtils.isEmpty(this.LJFF)) {
            ImSecurityInterventionConfig imSecurityInterventionConfig = this.LIZIZ;
            if (imSecurityInterventionConfig != null && (audioConfigLIZ = imSecurityInterventionConfig.LIZ()) != null && (lLIZ = audioConfigLIZ.LIZ()) != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jLongValue / 1000.0f);
            sb.append(',');
            sb.append(f);
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("toast_id", LIZ());
            jSONObject.put("window_type", LJ());
            if (this.LJ) {
                str = "group";
            } else {
                str = "private";
            }
            jSONObject.put("chat_type", str);
            jSONObject.put("conversation_id", this.LIZLLL);
            jSONObject.put("action_type", "play_audio");
            jSONObject.put("report_value", strRelease);
            jSONObject.put("skyeye_extra", LIZLLL());
            C1866710yZG.LJI("im_warning_window", jSONObject);
        }
    }

    public final void LJIIL(DuxTextView duxTextView) {
        ImSecurityButtonConfig imSecurityButtonConfig;
        boolean z;
        float f;
        Object tag = duxTextView.getTag();
        if ((tag instanceof ImSecurityButtonConfig) && (imSecurityButtonConfig = (ImSecurityButtonConfig) tag) != null) {
            Boolean boolLJI = imSecurityButtonConfig.LJI();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLJI, bool) && this.LJIILL.LIZIZ()) {
                z = false;
            } else {
                z = true;
            }
            duxTextView.setEnabled(z);
            if (z) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            duxTextView.setAlpha(f);
            if (Intrinsics.areEqual(imSecurityButtonConfig.LIZLLL(), bool)) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LIZJ().getResources(), R.color.ConstTextInverse));
                duxTextView.setBackgroundResource(R.drawable.im_bg_security_red_button);
            } else {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LIZJ().getResources(), R.color.TextReverse));
                duxTextView.setBackgroundResource(R.drawable.im_bg_security_normal_button);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.BaseDialogPanel
    public final void LJIIIIZZ(ImSecurityInterventionConfig config) throws Throwable {
        boolean z;
        int i;
        ImSecurityButtonConfig imSecurityButtonConfig;
        List<SkyEyeOptionItem> listLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        String strLJFF = config.LJFF();
        if (strLJFF != null && strLJFF.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.LJII.setVisibility(0);
            this.LJII.setMaxWidth(UIUtils.getScreenWidth(LIZJ()));
            this.LJII.setMaxHeight(UIUtils.getScreenHeight(LIZJ()));
            this.LJII.setImageURI(Uri.parse(config.LJFF()));
        } else {
            this.LJII.setVisibility(8);
        }
        DuxTextView titleView = this.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        C1707880uR5.LIZJ(titleView);
        DuxTextView titleView2 = this.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(titleView2, "titleView");
        Spannable spannableLJFF = C11A6.LJFF(config, new CheckBoxDialogPanel$onBindData$1(this));
        if (titleView2.getMovementMethod() == null) {
            titleView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        titleView2.setHighlightColor(0);
        titleView2.setText(spannableLJFF);
        DuxTextView duxTextView = this.LJIIIIZZ;
        if (TextUtils.isEmpty(duxTextView.getText())) {
            i = 8;
        } else {
            i = 0;
        }
        duxTextView.setVisibility(i);
        if (!TextUtils.isEmpty(this.LJFF)) {
            DuxTextView duxTextView2 = this.LJIIIZ;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            ViewGroup viewGroup = this.LJIIJ.LIZIZ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            C1751510vZS c1751510vZS = this.LJIIJ;
            String str = this.LJFF;
            c1751510vZS.LIZIZ(false);
            ExView exView = c1751510vZS.LIZLLL;
            if (exView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exView, new ACListenerS14S1200000_34(c1751510vZS, str, config, 2));
            }
            DuxTextView duxTextView3 = this.LJIIJ.LJFF;
            if (duxTextView3 != null) {
                LJIIJJI(config, duxTextView3);
            }
        } else {
            ViewGroup viewGroup2 = this.LJIIJ.LIZIZ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            DuxTextView descView = this.LJIIIZ;
            Intrinsics.checkNotNullExpressionValue(descView, "descView");
            LJIIJJI(config, descView);
        }
        SkyEyeOption skyEyeOptionLJIIJJI = config.LJIIJJI();
        if (skyEyeOptionLJIIJJI != null && (listLIZ = skyEyeOptionLJIIJJI.LIZ()) != null && !listLIZ.isEmpty()) {
            this.LJIILL.LIZ(skyEyeOptionLJIIJJI);
        } else {
            this.LJIILL.LIZJ();
        }
        DuxTextView button1 = this.LJIIJJI;
        Intrinsics.checkNotNullExpressionValue(button1, "button1");
        List<ImSecurityButtonConfig> listLIZIZ = config.LIZIZ();
        ImSecurityButtonConfig imSecurityButtonConfig2 = null;
        if (listLIZIZ != null) {
            imSecurityButtonConfig = (ImSecurityButtonConfig) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0);
        } else {
            imSecurityButtonConfig = null;
        }
        LJIIJ(button1, null, imSecurityButtonConfig);
        DuxTextView button2 = this.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(button2, "button2");
        View view = this.LJIIL;
        List<ImSecurityButtonConfig> listLIZIZ2 = config.LIZIZ();
        if (listLIZIZ2 != null) {
            imSecurityButtonConfig2 = (ImSecurityButtonConfig) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ2, 1);
        }
        LJIIJ(button2, view, imSecurityButtonConfig2);
        if (Intrinsics.areEqual(config.LIZLLL(), Boolean.TRUE)) {
            DuxImageView duxImageView = this.LJIILJJIL;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            DuxImageView duxImageView2 = this.LJIILJJIL;
            if (duxImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS79S0100000_42(this, 39));
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.LJIILJJIL;
        if (duxImageView3 == null) {
            return;
        }
        duxImageView3.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckBoxDialogPanel(View contentView, InterfaceC20542515Js host) {
        super(host);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LJI = contentView;
        this.LJII = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._0yq_res_0x7f0aaf5d);
        this.LJIIIIZZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.vz6);
        this.LJIIIZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.fw7);
        this.LJIIJ = new C1751510vZS(contentView);
        LinearLayout optionContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.soj);
        this.LJIIJJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._1to_res_0x7f0ab4da);
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.yuq);
        this.LJIILIIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.tv_button_2);
        this.LJIILJJIL = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.cjk);
        Intrinsics.checkNotNullExpressionValue(optionContainer, "optionContainer");
        this.LJIILL = new C15K6(optionContainer, false, new ALambdaS873S0100000_42(this, 386));
    }

    public final void LJIIJJI(ImSecurityInterventionConfig imSecurityInterventionConfig, DuxTextView duxTextView) {
        int i;
        C1707880uR5.LIZJ(duxTextView);
        if (Intrinsics.areEqual(imSecurityInterventionConfig.LJIIIZ(), Boolean.TRUE)) {
            i = 8388611;
        } else {
            i = 1;
        }
        duxTextView.setGravity(i);
        CheckBoxDialogPanel$bindDescView$1 checkBoxDialogPanel$bindDescView$1 = new CheckBoxDialogPanel$bindDescView$1(this);
        String strLJIIIIZZ = imSecurityInterventionConfig.LJIIIIZZ();
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        Spannable spannableLIZIZ = C11A6.LIZIZ(imSecurityInterventionConfig, strLJIIIIZZ, checkBoxDialogPanel$bindDescView$1);
        if (duxTextView.getMovementMethod() == null) {
            duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        int i2 = 0;
        duxTextView.setHighlightColor(0);
        duxTextView.setText(spannableLIZIZ);
        if (TextUtils.isEmpty(duxTextView.getText())) {
            i2 = 8;
        }
        duxTextView.setVisibility(i2);
    }

    public final void LJIIJ(DuxTextView duxTextView, View view, ImSecurityButtonConfig imSecurityButtonConfig) {
        if (imSecurityButtonConfig != null && !TextUtils.isEmpty(imSecurityButtonConfig.LJII())) {
            duxTextView.setTag(imSecurityButtonConfig);
            duxTextView.setVisibility(0);
            if (view != null) {
                view.setVisibility(0);
            }
            LJIIL(duxTextView);
            duxTextView.setText(imSecurityButtonConfig.LJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS18S0200000_4(this, imSecurityButtonConfig, 204));
            return;
        }
        duxTextView.setTag(null);
        duxTextView.setVisibility(8);
        if (view != null) {
            view.setVisibility(8);
        }
    }
}
