package com.ss.android.ugc.aweme.detail.ultra.component.arch.navigation;

import X.C0LOT;
import X.C0LOW;
import X.C0LP4;
import X.C21620319cc;
import X.C549540La9;
import Y.ACListenerS50S0100000_13;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ultra.config.style.DefaultTopNavigationStyle;
import com.ss.android.ugc.aweme.experiment.DetailFeedBackBtnLargeFontExperiment;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import defpackage.SearchComponent;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes6.dex */
public final class DefaultStyleTopNavComponent extends C0LOT implements C0LP4 {
    public final int c = R.layout.__res_0x7f0d0b52;
    public final Lazy d = IMExtKt.LJIIIZ(new ALambdaS844S0100000_13(this, 217));
    public View e;

    @Override // X.C0LOV
    public final int LJIJJ() {
        return this.c;
    }

    @Override // X.C0LP4
    public final TextView getTitleView() {
        return (TextView) this.d.getValue();
    }

    @Override // X.C0LOT
    public final void LJIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        SearchComponent searchComponent;
        C0LOW c0low = LJIILL().getConfig().LIZ.LIZLLL;
        if (c0low instanceof DefaultTopNavigationStyle) {
            DefaultTopNavigationStyle defaultTopNavigationStyle = (DefaultTopNavigationStyle) c0low;
            if (C549540La9.LIZ[defaultTopNavigationStyle.LIZIZ.ordinal()] != 1 && (view = this.b) != null && (searchComponent = (SearchComponent) LJIILL().LZ(Reflection.getOrCreateKotlinClass(SearchComponent.class))) != null) {
                searchComponent.LJIJJ(view, defaultTopNavigationStyle.LIZIZ);
            }
            if (!Intrinsics.areEqual(defaultTopNavigationStyle.LIZ, "")) {
                String title = defaultTopNavigationStyle.LIZ;
                Intrinsics.checkNotNullParameter(title, "title");
                TextView textView = (TextView) this.d.getValue();
                if (textView != null) {
                    textView.setText(title);
                }
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.back_btn);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (((Boolean) DetailFeedBackBtnLargeFontExperiment.LIZ.getValue()).booleanValue()) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            if (c21620319cc.LIZ()) {
                FeedFontMode feedFontModeLIZIZ = c21620319cc.LIZIZ();
                int iDp2px = DuxUnitExtensionKt.dp2px(12);
                if (feedFontModeLIZIZ == FeedFontMode.SCALE_115) {
                    iDp2px = DuxUnitExtensionKt.dp2px(10);
                } else if (feedFontModeLIZIZ == FeedFontMode.SCALE_130) {
                    iDp2px = DuxUnitExtensionKt.dp2px(9);
                }
                View view3 = this.e;
                if (view3 != null) {
                    view3.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
                }
            }
        }
        View view4 = this.e;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS50S0100000_13(this, 83));
        }
    }
}
