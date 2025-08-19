package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick;

import X.C1675280taV;
import X.C1675390tag;
import X.C1675400tah;
import X.C21620319cc;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ACTActionModule extends QUIModule {
    public final int a;
    public final C1675280taV b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ACTActionModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AnonymousClass1();
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule$presenter$1, reason: invalid class name */
    public static final class AnonymousClass1 extends QPresenter {
        public VideoItemParams a;
        public Aweme b;
        public AlienCardTemplateInteractionView c;
        public final Lazy d;

        public AnonymousClass1() {
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(ACTActionModule.this, this, 17));
        }

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onBind(QModel qModel) {
            VideoItemParams videoItemParams;
            Aweme aweme;
            AlienCardTemplateInteractionView alienCardTemplateInteractionView;
            C1675390tag c1675390tagLJIIIZ;
            C1675400tah c1675400tah;
            int actActionColor;
            int iIntValue;
            String strInvoke;
            Integer numInvoke;
            Integer numInvoke2;
            Object objInvoke = null;
            if (qModel instanceof VideoItemParams) {
                videoItemParams = (VideoItemParams) qModel;
            } else {
                videoItemParams = null;
            }
            this.a = videoItemParams;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
            this.b = aweme;
            AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory = ACTActionModule.this.b.LIZIZ;
            View view = getView();
            if ((view instanceof AlienCardTemplateInteractionView) && (alienCardTemplateInteractionView = (AlienCardTemplateInteractionView) view) != null) {
                ACTActionModule aCTActionModule = ACTActionModule.this;
                this.c = alienCardTemplateInteractionView;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(alienCardTemplateInteractionView, (View.OnClickListener) this.d.getValue());
                aCTActionModule.b.LJII = alienCardTemplateInteractionView;
                if (absAlienCardTemplateHolderFactory != null && (c1675390tagLJIIIZ = absAlienCardTemplateHolderFactory.LJIIIZ()) != null && (c1675400tah = c1675390tagLJIIIZ.LIZLLL) != null) {
                    Function1<Aweme, Integer> function1 = c1675400tah.LIZ;
                    if (function1 != null && (numInvoke2 = function1.invoke(this.b)) != null) {
                        actActionColor = numInvoke2.intValue();
                    } else {
                        actActionColor = alienCardTemplateInteractionView.getActActionColor();
                    }
                    alienCardTemplateInteractionView.setButtonColor(actActionColor);
                    Function1<Aweme, Integer> function12 = c1675400tah.LIZIZ;
                    if (function12 != null && (numInvoke = function12.invoke(this.b)) != null) {
                        iIntValue = numInvoke.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    alienCardTemplateInteractionView.setTextColor(iIntValue);
                    Function1<Aweme, String> function13 = c1675400tah.LIZJ;
                    if (function13 == null || (strInvoke = function13.invoke(this.b)) == null) {
                        strInvoke = "行动按钮";
                    }
                    alienCardTemplateInteractionView.setText(strInvoke);
                    Function1<Aweme, Object> function14 = c1675400tah.LIZLLL;
                    if (function14 != null) {
                        objInvoke = function14.invoke(this.b);
                    }
                    alienCardTemplateInteractionView.setIcon(objInvoke);
                    Function1<TextView, Unit> function15 = c1675400tah.LJFF;
                    if (function15 != null) {
                        function15.invoke(alienCardTemplateInteractionView.getTextView());
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
                alienCardTemplateInteractionView.setButtonColor(alienCardTemplateInteractionView.getActActionColor());
                alienCardTemplateInteractionView.setTextColor(-1);
                alienCardTemplateInteractionView.setText("行动按钮");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ACTActionModule(C1675280taV actUIManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(actUIManager, "actUIManager");
        this.a = R.id.ai__res_0x7f0a0807;
        this.b = actUIManager;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        AlienCardTemplateInteractionView alienCardTemplateInteractionView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if ((view instanceof AlienCardTemplateInteractionView) && (alienCardTemplateInteractionView = (AlienCardTemplateInteractionView) view) != null && AlienCardLargeFontAdaption.LIZ() && C21620319cc.LIZIZ.LIZIZ() != FeedFontMode.SCALE_100) {
            alienCardTemplateInteractionView.setTextSize(18.0f);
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
