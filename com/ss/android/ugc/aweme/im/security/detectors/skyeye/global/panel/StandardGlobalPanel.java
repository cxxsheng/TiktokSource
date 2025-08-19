package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel;

import X.C11A4;
import X.C15KI;
import X.C1707880uR5;
import Y.ACListenerS18S0200000_4;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeButton;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeUiConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class StandardGlobalPanel extends BaseGlobalPanel {
    public final View LIZLLL;
    public final SimpleDraweeView LJ;
    public final DuxTextView LJFF;
    public final DuxTextView LJI;
    public final DuxTextView LJII;
    public final View LJIIIIZZ;
    public final DuxTextView LJIIIZ;

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel.BaseGlobalPanel
    public final View LIZIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel.BaseGlobalPanel
    public final void LJI(SkyEyeUiConfig config) {
        boolean z;
        int i;
        int i2;
        SkyEyeButton skyEyeButton;
        Intrinsics.checkNotNullParameter(config, "config");
        String strLIZLLL = config.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        int i3 = 8;
        if (!z) {
            this.LJ.setVisibility(0);
            this.LJ.setMaxWidth(UIUtils.getScreenWidth(LIZJ()));
            this.LJ.setMaxHeight(UIUtils.getScreenHeight(LIZJ()));
            this.LJ.setImageURI(Uri.parse(config.LIZLLL()));
        } else {
            this.LJ.setVisibility(8);
        }
        DuxTextView titleView = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        C1707880uR5.LIZJ(titleView);
        DuxTextView titleView2 = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(titleView2, "titleView");
        StandardGlobalPanel$onBindData$1 standardGlobalPanel$onBindData$1 = new StandardGlobalPanel$onBindData$1(this);
        String strLJI = config.LJI();
        String str = "";
        if (strLJI == null) {
            strLJI = "";
        }
        Spannable spannableLIZ = C11A4.LIZ(config, strLJI, standardGlobalPanel$onBindData$1);
        if (titleView2.getMovementMethod() == null) {
            titleView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        titleView2.setHighlightColor(0);
        titleView2.setText(spannableLIZ);
        DuxTextView duxTextView = this.LJFF;
        if (TextUtils.isEmpty(duxTextView.getText())) {
            i = 8;
        } else {
            i = 0;
        }
        duxTextView.setVisibility(i);
        DuxTextView descView = this.LJI;
        Intrinsics.checkNotNullExpressionValue(descView, "descView");
        C1707880uR5.LIZJ(descView);
        DuxTextView duxTextView2 = this.LJI;
        if (Intrinsics.areEqual(config.LIZJ(), Boolean.TRUE)) {
            i2 = 8388611;
        } else {
            i2 = 1;
        }
        duxTextView2.setGravity(i2);
        DuxTextView descView2 = this.LJI;
        Intrinsics.checkNotNullExpressionValue(descView2, "descView");
        StandardGlobalPanel$onBindData$2 standardGlobalPanel$onBindData$2 = new StandardGlobalPanel$onBindData$2(this);
        String strLIZIZ = config.LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        Spannable spannableLIZ2 = C11A4.LIZ(config, str, standardGlobalPanel$onBindData$2);
        if (descView2.getMovementMethod() == null) {
            descView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        descView2.setHighlightColor(0);
        descView2.setText(spannableLIZ2);
        DuxTextView duxTextView3 = this.LJI;
        if (!TextUtils.isEmpty(duxTextView3.getText())) {
            i3 = 0;
        }
        duxTextView3.setVisibility(i3);
        DuxTextView button1 = this.LJII;
        Intrinsics.checkNotNullExpressionValue(button1, "button1");
        List<SkyEyeButton> listLIZ = config.LIZ();
        SkyEyeButton skyEyeButton2 = null;
        if (listLIZ != null) {
            skyEyeButton = (SkyEyeButton) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0);
        } else {
            skyEyeButton = null;
        }
        LJII(button1, null, skyEyeButton);
        DuxTextView button2 = this.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(button2, "button2");
        View view = this.LJIIIIZZ;
        List<SkyEyeButton> listLIZ2 = config.LIZ();
        if (listLIZ2 != null) {
            skyEyeButton2 = (SkyEyeButton) CollectionsKt___CollectionsKt.getOrNull(listLIZ2, 1);
        }
        LJII(button2, view, skyEyeButton2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardGlobalPanel(View contentView, C15KI host) {
        super(host);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZLLL = contentView;
        this.LJ = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._0yq_res_0x7f0aaf5d);
        this.LJFF = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.vz6);
        this.LJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.fw7);
        this.LJII = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._1to_res_0x7f0ab4da);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.yuq);
        this.LJIIIZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.tv_button_2);
    }

    public final void LJII(DuxTextView duxTextView, View view, SkyEyeButton skyEyeButton) {
        if (skyEyeButton != null && !TextUtils.isEmpty(skyEyeButton.LJFF())) {
            duxTextView.setVisibility(0);
            if (view != null) {
                view.setVisibility(0);
            }
            if (Intrinsics.areEqual(skyEyeButton.LIZIZ(), Boolean.TRUE)) {
                duxTextView.setTypeface(Typeface.DEFAULT_BOLD);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LIZJ().getResources(), R.color.TextReverse));
            } else {
                duxTextView.setTypeface(Typeface.DEFAULT);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LIZJ().getResources(), R.color.TextReverse2));
            }
            duxTextView.setText(skyEyeButton.LJFF());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS18S0200000_4(this, skyEyeButton, 207));
            return;
        }
        duxTextView.setVisibility(8);
        if (view != null) {
            view.setVisibility(8);
        }
    }
}
