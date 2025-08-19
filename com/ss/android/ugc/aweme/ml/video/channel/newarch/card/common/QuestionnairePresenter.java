package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common;

import X.AbstractC2204171B8i;
import X.C1173504bi;
import X.C1686390tsQ;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.DoubleColumnQuestionnaire;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.QuestionnaireStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class QuestionnairePresenter extends AbstractC2204171B8i {
    public View a;
    public DoubleColumnQuestionnaire b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 649));

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        QArchLiveData<String> qArchLiveData;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        C1686390tsQ c1686390tsQ = (C1686390tsQ) this.c.getValue();
        if (c1686390tsQ != null && (qArchLiveData = c1686390tsQ.f3644m) != null) {
            qArchLiveData.observe(getPageContext().getFragment(), new C1173504bi(new ALambdaS506S0200000_33(this, itemView, 60)));
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        String value;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        QArchLiveData<String> qArchLiveData;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1686390tsQ c1686390tsQ = (C1686390tsQ) this.c.getValue();
        String aid = null;
        if (c1686390tsQ != null && (qArchLiveData = c1686390tsQ.f3644m) != null) {
            value = qArchLiveData.getValue();
        } else {
            value = null;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        if (StringExtKt.LIZIZ(value, aid)) {
            View view = this.a;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kwc)) != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                return;
            }
            View view2 = this.a;
            if (view2 == null || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qjw)) == null) {
                return;
            }
            this.b = new DoubleColumnQuestionnaire(viewGroup);
            DoubleColumnQuestionnaire doubleColumnQuestionnaire = this.b;
            if (doubleColumnQuestionnaire == null) {
                return;
            }
            doubleColumnQuestionnaire.LIZ(getAweme(), new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        View view3 = this.a;
        if (view3 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.kwc)) == null) {
            return;
        }
        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        String value;
        String aid;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DoubleColumnQuestionnaire doubleColumnQuestionnaire;
        QuestionnaireStruct questionnaireStruct;
        QArchLiveData<String> qArchLiveData;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            C1686390tsQ c1686390tsQ = (C1686390tsQ) this.c.getValue();
            if (c1686390tsQ != null && (qArchLiveData = c1686390tsQ.f3644m) != null) {
                value = qArchLiveData.getValue();
            } else {
                value = null;
            }
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (StringExtKt.LIZIZ(value, aid) && (view = this.a) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kwc)) != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) && (doubleColumnQuestionnaire = this.b) != null) {
                Aweme aweme2 = getAweme();
                if (aweme2 != null) {
                    questionnaireStruct = aweme2.questionnaire;
                } else {
                    questionnaireStruct = null;
                }
                doubleColumnQuestionnaire.LIZJ("survey_try_show", questionnaireStruct, getAweme(), null);
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardGone(CardContextState contextState) {
        String value;
        String aid;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DoubleColumnQuestionnaire doubleColumnQuestionnaire;
        QArchLiveData<String> qArchLiveData;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            C1686390tsQ c1686390tsQ = (C1686390tsQ) this.c.getValue();
            QuestionnaireStruct questionnaireStruct = null;
            if (c1686390tsQ != null && (qArchLiveData = c1686390tsQ.f3644m) != null) {
                value = qArchLiveData.getValue();
            } else {
                value = null;
            }
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (StringExtKt.LIZIZ(value, aid) && (view = this.a) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kwc)) != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) && (doubleColumnQuestionnaire = this.b) != null) {
                Aweme aweme2 = getAweme();
                if (aweme2 != null) {
                    questionnaireStruct = aweme2.questionnaire;
                }
                doubleColumnQuestionnaire.LIZJ("survey_quit", questionnaireStruct, getAweme(), "slide");
            }
        }
    }
}
