package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel;

import X.C11A4;
import X.C15KN;
import X.C15KP;
import X.C1707880uR5;
import Y.ACListenerS54S0200000_42;
import Y.ACListenerS79S0100000_42;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeButton;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeUiConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class StandardFloaterPanel extends C15KN {
    public final View LIZJ;
    public final SimpleDraweeView LIZLLL;
    public final DmtTextView LJ;
    public final DmtTextView LJFF;
    public final ImageView LJI;

    @Override // X.InterfaceC2241821Ci1
    public final View getContentView() {
        return this.LIZJ;
    }

    public final void LIZLLL(SkyEyeUiConfig config) {
        boolean z;
        SkyEyeButton skyEyeButton;
        Intrinsics.checkNotNullParameter(config, "config");
        String strLIZLLL = config.LIZLLL();
        int i = 1;
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.LIZLLL.setVisibility(0);
            this.LIZLLL.setImageURI(Uri.parse(config.LIZLLL()));
        } else {
            this.LIZLLL.setVisibility(8);
        }
        DmtTextView descView = this.LJ;
        Intrinsics.checkNotNullExpressionValue(descView, "descView");
        C1707880uR5.LIZJ(descView);
        DmtTextView dmtTextView = this.LJ;
        Boolean boolLIZJ = config.LIZJ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZJ, bool)) {
            i = 8388611;
        }
        dmtTextView.setGravity(i);
        DmtTextView descView2 = this.LJ;
        Intrinsics.checkNotNullExpressionValue(descView2, "descView");
        StandardFloaterPanel$onBindData$1 standardFloaterPanel$onBindData$1 = new StandardFloaterPanel$onBindData$1(this);
        String strLIZIZ = config.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        Spannable spannableLIZ = C11A4.LIZ(config, strLIZIZ, standardFloaterPanel$onBindData$1);
        if (descView2.getMovementMethod() == null) {
            descView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        descView2.setHighlightColor(0);
        descView2.setText(spannableLIZ);
        DmtTextView button1 = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(button1, "button1");
        List<SkyEyeButton> listLIZ = config.LIZ();
        if (listLIZ != null && (skyEyeButton = (SkyEyeButton) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null && !TextUtils.isEmpty(skyEyeButton.LJFF())) {
            button1.setVisibility(0);
            if (Intrinsics.areEqual(skyEyeButton.LIZIZ(), bool)) {
                button1.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                button1.setTypeface(Typeface.DEFAULT);
            }
            button1.setText(skyEyeButton.LJFF());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button1, new ACListenerS54S0200000_42(this, skyEyeButton, 31));
        } else {
            button1.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJI, new ACListenerS79S0100000_42(this, 41));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardFloaterPanel(View contentView, C15KP host) {
        super(host);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZJ = contentView;
        this.LIZLLL = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.nxa);
        this.LJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.desc);
        this.LJFF = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.button1);
        this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.c_x_res_0x7f0a19ab);
    }
}
