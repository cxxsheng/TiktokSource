package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick;

import X.C1675280taV;
import X.C21620319cc;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateBottomTipsView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ACTBottomTipsModule extends QUIModule {
    public final int a;
    public final C1675280taV b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ACTBottomTipsModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0tae
            /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
                /*
                    r6 = this;
                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
                    r5 = 0
                    if (r0 == 0) goto L41
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r7 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r7
                L7:
                    com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTBottomTipsModule r0 = r6.a
                    X.0taV r0 = r0.b
                    com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory r2 = r0.LIZIZ
                    android.view.View r3 = r6.getView()
                    boolean r0 = r3 instanceof com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateBottomTipsView
                    if (r0 == 0) goto L3e
                    com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateBottomTipsView r3 = (com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateBottomTipsView) r3
                    if (r3 == 0) goto L3e
                    if (r2 == 0) goto L43
                    kotlin.Lazy r0 = r2.LIZ
                    java.lang.Object r0 = r0.getValue()
                    X.07td r0 = (X.C2049007td) r0
                    if (r0 == 0) goto L43
                    kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer> r1 = r0.LIZIZ
                    if (r1 == 0) goto L43
                    if (r7 == 0) goto L3f
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
                L2f:
                    java.lang.Object r0 = r1.invoke(r0)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L43
                    int r0 = r0.intValue()
                    r3.setColor(r0)
                L3e:
                    return
                L3f:
                    r0 = r5
                    goto L2f
                L41:
                    r7 = r5
                    goto L7
                L43:
                    r4 = 0
                    if (r2 == 0) goto La2
                    kotlin.Lazy r0 = r2.LIZ
                    java.lang.Object r0 = r0.getValue()
                    X.07td r0 = (X.C2049007td) r0
                    if (r0 == 0) goto La2
                    kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Boolean> r0 = r0.LIZ
                    if (r0 == 0) goto La2
                    if (r7 == 0) goto L5a
                    com.ss.android.ugc.aweme.feed.model.Aweme r5 = r7.getAweme()
                L5a:
                    java.lang.Object r0 = r0.invoke(r5)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    if (r0 == 0) goto La2
                    boolean r0 = r0.booleanValue()
                L66:
                    r3.setNightMode(r0)
                    r0 = 12
                    float r2 = (float) r0
                    android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                    android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
                    r0 = 1
                    float r0 = android.util.TypedValue.applyDimension(r0, r2, r1)
                    int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                    int r0 = X.C14HE.LJIIL
                    X.14HE r0 = X.C920003bv.LIZ
                    r0.getClass()
                    boolean r0 = X.C14HE.LJJI()
                    if (r0 == 0) goto L9a
                    com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                    if (r0 == 0) goto L9a
                    android.view.View r0 = r0.getContainerView()
                    if (r0 == 0) goto L9a
                    int r4 = r0.getHeight()
                L9a:
                    int r1 = r1 + r4
                    X.C1214150hak.LJFF(r3, r1)
                    r3.requestLayout()
                    return
                La2:
                    r0 = 0
                    goto L66
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1675370tae.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ACTBottomTipsModule(C1675280taV actUIManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(actUIManager, "actUIManager");
        this.a = R.id.ai__res_0x7f0a0808;
        this.b = actUIManager;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory = this.b.LIZIZ;
        if (absAlienCardTemplateHolderFactory == null || absAlienCardTemplateHolderFactory.LIZ.getValue() != null) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        AlienCardTemplateBottomTipsView alienCardTemplateBottomTipsView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if (AlienCardLargeFontAdaption.LIZ()) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            FeedFontMode feedFontModeLIZIZ = c21620319cc.LIZIZ();
            FeedFontMode feedFontMode = FeedFontMode.SCALE_100;
            if (feedFontModeLIZIZ != feedFontMode && c21620319cc.LIZIZ() != feedFontMode && (view instanceof AlienCardTemplateBottomTipsView) && (alienCardTemplateBottomTipsView = (AlienCardTemplateBottomTipsView) view) != null) {
                alienCardTemplateBottomTipsView.setTextSize(14.0f);
                alienCardTemplateBottomTipsView.setIconSize(14.0f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.a)) == null) {
            return new FrameLayout(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
