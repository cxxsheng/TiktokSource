package com.ss.android.ugc.aweme.discover.mixfeed.components.header.content;

import X.AbstractC870630Xys;
import X.C21620319cc;
import X.C863050Xme;
import X.C864500Xoz;
import X.C864510Xp0;
import X.C938603ev;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.labels.ui.SearchCustomLabel;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class HeaderContentComponentModule extends BaseSearchComponentModule<SearchCardParams, C863050Xme> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HeaderContentComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C863050Xme> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C863050Xme>(interfaceC864540Xp3) { // from class: X.0XoJ
            public Aweme LIZLLL;

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                return Intrinsics.areEqual(this.LIZLLL, newModel.f8617m);
            }

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C863050Xme c863050Xme) {
                Aweme aweme;
                SearchCardParams searchCardParams2 = searchCardParams;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<SearchCardParams, C863050Xme> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AbstractC870630Xys<SearchCardParams, C863050Xme>(interfaceC864550Xp4LJJIII) { // from class: X.0Xmj
            public LinearLayout d;
            public LinearLayout e;
            public TextView f;
            public SearchCustomLabel g;
            public TextView h;
            public TextView i;
            public final ACListenerS58S0100000_21 j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC864550Xp4LJJIII);
                Intrinsics.checkNotNullParameter(interfaceC864550Xp4LJJIII, "modelProvider");
                this.j = new ACListenerS58S0100000_21(this, 103);
            }

            @Override // X.AbstractC870630Xys
            public final void T(C863050Xme c863050Xme) {
                boolean z;
                Integer num;
                Integer num2;
                C863050Xme moduleModel = c863050Xme;
                Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
                View view = getView();
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kor);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kos);
                this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.koq);
                this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_user_name);
                this.g = (SearchCustomLabel) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3dc_res_0x7f0abee0);
                this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3b2_res_0x7f0abeaa);
                this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c);
                final CharSequence charSequence = moduleModel.b.LIZ;
                TextView textView = this.f;
                if (textView != null) {
                    textView.setText(charSequence);
                    ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: X.093b
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setTooltipText(host.getResources().getString(R.string.__res_0x7f1130e1));
                            host.setContentDescription(charSequence);
                        }
                    });
                }
                C0CVM c0cvm = moduleModel.a;
                if (c0cvm != null && (num2 = c0cvm.LIZ) != null) {
                    int iIntValue = num2.intValue();
                    SearchCustomLabel searchCustomLabel = this.g;
                    if (searchCustomLabel != null) {
                        searchCustomLabel.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), iIntValue));
                    }
                }
                C0CVM c0cvm2 = moduleModel.a;
                if (c0cvm2 != null && (num = c0cvm2.LIZIZ) != null) {
                    int iIntValue2 = num.intValue();
                    SearchCustomLabel searchCustomLabel2 = this.g;
                    if (searchCustomLabel2 != null) {
                        searchCustomLabel2.setFillColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), iIntValue2));
                    }
                }
                String str = moduleModel.b.LIZJ;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    SearchCustomLabel searchCustomLabel3 = this.g;
                    if (searchCustomLabel3 != null) {
                        searchCustomLabel3.setVisibility(8);
                    }
                } else {
                    SearchCustomLabel searchCustomLabel4 = this.g;
                    if (searchCustomLabel4 != null) {
                        searchCustomLabel4.setVisibility(0);
                    }
                    SearchCustomLabel searchCustomLabel5 = this.g;
                    if (searchCustomLabel5 != null) {
                        searchCustomLabel5.setText(str);
                    }
                }
                String str2 = moduleModel.b.LIZLLL;
                if (str2 != null && str2.length() != 0) {
                    TextView textView2 = this.h;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                        textView2.setText(str2);
                    }
                } else {
                    TextView textView3 = this.h;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                }
                Context context = getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strLIZ = C866400Xs3.LIZ(moduleModel.b.LIZIZ * 1000, context);
                LinearLayout linearLayout = this.e;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                TextView textView4 = this.i;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
                TextView textView5 = this.i;
                if (textView5 != null) {
                    textView5.setText(strLIZ);
                }
                TextView textView6 = this.f;
                if (textView6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, this.j);
                }
                LinearLayout linearLayout2 = this.d;
                if (linearLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this.j);
                }
            }
        });
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderContentComponentModule(C864500Xoz bizProcessor) {
        super(bizProcessor, null, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int iLIZIZ;
        float fLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f81);
        ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.weight = 1.0f;
        if (SearchLargeFontModelAB.LIZ()) {
            iLIZIZ = 0;
        } else {
            iLIZIZ = (int) C938603ev.LIZIZ(6);
        }
        layoutParams2.topMargin = iLIZIZ;
        if (SearchLargeFontModelAB.LIZ() && C21620319cc.LIZIZ.LIZIZ() == FeedFontMode.SCALE_130) {
            fLIZIZ = C938603ev.LIZ(4);
        } else {
            fLIZIZ = C938603ev.LIZIZ(2);
        }
        layoutParams2.setMarginStart((int) fLIZIZ);
        layoutParams2.setMarginEnd((int) C938603ev.LIZIZ(20));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams2);
        return viewLJIIZILJ;
    }
}
