package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick;

import X.C1675280taV;
import X.C21620319cc;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ACTTitleModule extends QUIModule {
    public final int a;
    public final C1675280taV b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ACTTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0L0I
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                VideoItemParams videoItemParams;
                C501030Je6 c501030Je6;
                C501020Je5 c501020Je5;
                Function2<Aweme, Context, View> function2;
                C501030Je6 c501030Je62;
                C501020Je5 c501020Je52;
                Aweme aweme;
                Aweme aweme2;
                C501030Je6 c501030Je63;
                C501010Je4 c501010Je4;
                Aweme aweme3;
                Aweme aweme4;
                Aweme aweme5 = null;
                if (qModel instanceof VideoItemParams) {
                    videoItemParams = (VideoItemParams) qModel;
                } else {
                    videoItemParams = null;
                }
                AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory = this.a.b.LIZIZ;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.aje);
                if (absAlienCardTemplateHolderFactory != null && (c501030Je63 = (C501030Je6) absAlienCardTemplateHolderFactory.LIZLLL.getValue()) != null && (c501010Je4 = c501030Je63.LIZ) != null) {
                    Function1<Aweme, String> function1 = c501010Je4.LIZ;
                    if (function1 != null) {
                        if (videoItemParams != null) {
                            aweme4 = videoItemParams.getAweme();
                        } else {
                            aweme4 = null;
                        }
                        String strInvoke = function1.invoke(aweme4);
                        if (strInvoke != null) {
                            textView.setText(strInvoke);
                        }
                    }
                    Function1<Aweme, Integer> function12 = c501010Je4.LIZIZ;
                    if (function12 != null) {
                        if (videoItemParams != null) {
                            aweme3 = videoItemParams.getAweme();
                        } else {
                            aweme3 = null;
                        }
                        Integer numInvoke = function12.invoke(aweme3);
                        if (numInvoke != null) {
                            textView.setTextColor(numInvoke.intValue());
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(c501010Je4, videoItemParams, 489));
                    textView.setTypeface(Typeface.create("PingFang SC", 1));
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ajf);
                if (absAlienCardTemplateHolderFactory != null && (c501030Je62 = (C501030Je6) absAlienCardTemplateHolderFactory.LIZLLL.getValue()) != null && (c501020Je52 = c501030Je62.LIZIZ) != null) {
                    Function1<Aweme, CharSequence> function13 = c501020Je52.LIZ;
                    if (function13 != null) {
                        if (videoItemParams != null) {
                            aweme2 = videoItemParams.getAweme();
                        } else {
                            aweme2 = null;
                        }
                        CharSequence charSequenceInvoke = function13.invoke(aweme2);
                        if (charSequenceInvoke != null) {
                            textView2.setText(charSequenceInvoke);
                        }
                    }
                    Function1<Aweme, Integer> function14 = c501020Je52.LIZIZ;
                    if (function14 != null) {
                        if (videoItemParams != null) {
                            aweme = videoItemParams.getAweme();
                        } else {
                            aweme = null;
                        }
                        Integer numInvoke2 = function14.invoke(aweme);
                        if (numInvoke2 != null) {
                            textView2.setTextColor(numInvoke2.intValue());
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(c501020Je52, videoItemParams, 490));
                }
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ajg);
                if (absAlienCardTemplateHolderFactory != null && (c501030Je6 = (C501030Je6) absAlienCardTemplateHolderFactory.LIZLLL.getValue()) != null && (c501020Je5 = c501030Je6.LIZIZ) != null && (function2 = c501020Je5.LIZLLL) != null) {
                    if (videoItemParams != null) {
                        aweme5 = videoItemParams.getAweme();
                    }
                    Context context = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    View viewInvoke = function2.invoke(aweme5, context);
                    if (viewInvoke != null) {
                        viewGroup.addView(viewInvoke);
                    }
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ACTTitleModule(C1675280taV actUIManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(actUIManager, "actUIManager");
        this.a = R.id.ajh;
        this.b = actUIManager;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory = this.b.LIZIZ;
        if (absAlienCardTemplateHolderFactory == null || absAlienCardTemplateHolderFactory.LIZLLL.getValue() != null) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (AlienCardLargeFontAdaption.LIZ()) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            FeedFontMode feedFontModeLIZIZ = c21620319cc.LIZIZ();
            FeedFontMode feedFontMode = FeedFontMode.SCALE_100;
            if (feedFontModeLIZIZ != feedFontMode && c21620319cc.LIZIZ() != feedFontMode) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aje);
                FeedFontMode feedFontMode2 = FeedFontMode.SCALE_115;
                appCompatTextView.setTextSize(1, 18 * feedFontMode2.getValue());
                ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ajf)).setTextSize(1, 15 * feedFontMode2.getValue());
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
