package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel;

import X.C11A6;
import X.C1707880uR5;
import X.InterfaceC20542515Js;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS79S0100000_42;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VerticalButtonDialogPanel extends BaseDialogPanel {
    public final View LJI;
    public final DuxTextView LJII;
    public final DuxTextView LJIIIIZZ;
    public final View LJIIIZ;
    public final DuxTextView LJIIJ;
    public final View LJIIJJI;
    public final DuxTextView LJIIL;
    public final View LJIILIIL;
    public final DuxTextView LJIILJJIL;
    public final View LJIILL;
    public final DuxTextView LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.BaseDialogPanel
    public final View LIZIZ() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.BaseDialogPanel
    public final void LJIIIIZZ(ImSecurityInterventionConfig config) {
        int i;
        ImSecurityButtonConfig imSecurityButtonConfig;
        ImSecurityButtonConfig imSecurityButtonConfig2;
        ImSecurityButtonConfig imSecurityButtonConfig3;
        Intrinsics.checkNotNullParameter(config, "config");
        DuxTextView titleView = this.LJII;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        C1707880uR5.LIZJ(titleView);
        DuxTextView titleView2 = this.LJII;
        Intrinsics.checkNotNullExpressionValue(titleView2, "titleView");
        Spannable spannableLJFF = C11A6.LJFF(config, new VerticalButtonDialogPanel$onBindData$1(this));
        if (titleView2.getMovementMethod() == null) {
            titleView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        titleView2.setHighlightColor(0);
        titleView2.setText(spannableLJFF);
        DuxTextView duxTextView = this.LJII;
        if (TextUtils.isEmpty(duxTextView.getText())) {
            i = 8;
        } else {
            i = 0;
        }
        duxTextView.setVisibility(i);
        DuxTextView button1 = this.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(button1, "button1");
        View splitter1 = this.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(splitter1, "splitter1");
        List<ImSecurityButtonConfig> listLIZIZ = config.LIZIZ();
        ImSecurityButtonConfig imSecurityButtonConfig4 = null;
        if (listLIZIZ != null) {
            imSecurityButtonConfig = (ImSecurityButtonConfig) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0);
        } else {
            imSecurityButtonConfig = null;
        }
        LJIIJ(button1, splitter1, imSecurityButtonConfig);
        DuxTextView button2 = this.LJIIJ;
        Intrinsics.checkNotNullExpressionValue(button2, "button2");
        View splitter2 = this.LJIIJJI;
        Intrinsics.checkNotNullExpressionValue(splitter2, "splitter2");
        List<ImSecurityButtonConfig> listLIZIZ2 = config.LIZIZ();
        if (listLIZIZ2 != null) {
            imSecurityButtonConfig2 = (ImSecurityButtonConfig) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ2, 1);
        } else {
            imSecurityButtonConfig2 = null;
        }
        LJIIJ(button2, splitter2, imSecurityButtonConfig2);
        DuxTextView button3 = this.LJIIL;
        Intrinsics.checkNotNullExpressionValue(button3, "button3");
        View splitter3 = this.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(splitter3, "splitter3");
        List<ImSecurityButtonConfig> listLIZIZ3 = config.LIZIZ();
        if (listLIZIZ3 != null) {
            imSecurityButtonConfig3 = (ImSecurityButtonConfig) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ3, 2);
        } else {
            imSecurityButtonConfig3 = null;
        }
        LJIIJ(button3, splitter3, imSecurityButtonConfig3);
        DuxTextView button4 = this.LJIILJJIL;
        Intrinsics.checkNotNullExpressionValue(button4, "button4");
        View splitter4 = this.LJIILL;
        Intrinsics.checkNotNullExpressionValue(splitter4, "splitter4");
        List<ImSecurityButtonConfig> listLIZIZ4 = config.LIZIZ();
        if (listLIZIZ4 != null) {
            imSecurityButtonConfig4 = (ImSecurityButtonConfig) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ4, 3);
        }
        LJIIJ(button4, splitter4, imSecurityButtonConfig4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILLIIL, new ACListenerS79S0100000_42(this, 40));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalButtonDialogPanel(View contentView, InterfaceC20542515Js host) {
        super(host);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LJI = contentView;
        this.LJII = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.tv_title);
        this.LJIIIIZZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._1to_res_0x7f0ab4da);
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.yup);
        this.LJIIJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.tv_button_2);
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.yuq);
        this.LJIIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._1tp_res_0x7f0ab4dc);
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.yur);
        this.LJIILJJIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._1tq_res_0x7f0ab4dd);
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.yus);
        this.LJIILLIIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._1ue_res_0x7f0ab4f9);
    }

    public final void LJIIJ(DuxTextView duxTextView, View view, ImSecurityButtonConfig imSecurityButtonConfig) {
        if (imSecurityButtonConfig != null && !TextUtils.isEmpty(imSecurityButtonConfig.LJII())) {
            view.setVisibility(0);
            duxTextView.setVisibility(0);
            duxTextView.setText(imSecurityButtonConfig.LJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS18S0200000_4(this, imSecurityButtonConfig, 205));
            return;
        }
        duxTextView.setVisibility(8);
        view.setVisibility(8);
    }
}
