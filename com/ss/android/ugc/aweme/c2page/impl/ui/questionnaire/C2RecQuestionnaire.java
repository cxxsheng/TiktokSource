package com.ss.android.ugc.aweme.c2page.impl.ui.questionnaire;

import X.C1671130tTo;
import X.C1687860tun;
import X.C1687870tuo;
import X.C1EH0;
import X.C2322781FpJ;
import X.C2322951Fpa;
import X.InterfaceC1240890iHs;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter_api.IHunterPreserveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.log.QuestionnaireAILogger;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.QuestionnaireStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class C2RecQuestionnaire {
    public final ViewGroup LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public Aweme LJFF;
    public HunterContainerView LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final View LIZIZ() {
        return (View) this.LIZJ.getValue();
    }

    public final void LIZ(Aweme aweme) {
        QuestionnaireStruct questionnaireStruct;
        JSONObject jSONObject;
        QuestionnaireStruct questionnaireStruct2;
        View viewLIZIZ;
        Lazy lazy = QuestionnaireAILogger.LIZ;
        String where = this.LIZIZ;
        if (aweme != null) {
            questionnaireStruct = aweme.questionnaire;
        } else {
            questionnaireStruct = null;
        }
        Intrinsics.checkNotNullParameter(where, "where");
        InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) QuestionnaireAILogger.LIZ.getValue();
        if (questionnaireStruct != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(questionnaireStruct);
        } else {
            jSONObject = null;
        }
        interfaceC1240890iHs.LJFF(where, "questionnaire bind", jSONObject);
        if (aweme != null && aweme.getHasDislike()) {
            QuestionnaireAILogger.LIZ(this.LIZIZ, "questionnaire bind error: has dislike", null);
            return;
        }
        this.LJI = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.kwd);
        if (aweme != null && (questionnaireStruct2 = aweme.questionnaire) != null) {
            View viewLIZIZ2 = LIZIZ();
            Intrinsics.checkNotNullExpressionValue(viewLIZIZ2, "<get-hunterCardView>(...)");
            ViewExtensionsKt.LJIIIIZZ(viewLIZIZ2);
            View viewLIZIZ3 = LIZIZ();
            if (viewLIZIZ3 != null && viewLIZIZ3.getHeight() == 0 && (viewLIZIZ = LIZIZ()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, new ViewGroup.LayoutParams(-1, this.LIZ.getHeight()));
            }
            this.LJFF = aweme;
            this.LIZ.addView(LIZIZ());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("fe_data", questionnaireStruct2.feData);
            jSONObject2.put("groupId", aweme.getAid());
            jSONObject2.put("version", questionnaireStruct2.version);
            IHunterPreserveData preserveData = aweme.getPreserveData();
            if (!(preserveData instanceof C2322951Fpa) || preserveData == null) {
                preserveData = new C2322951Fpa();
                aweme.setPreserveData(preserveData);
            }
            HunterDynamicData hunterDynamicData = new HunterDynamicData(null, jSONObject2, preserveData, null, null, null, null, null, 1017);
            try {
                IGrootFeedService.LIZ.getClass();
                Uri uri = Uri.parse(C1671130tTo.LIZIZ.LIZJ(questionnaireStruct2.schema));
                HunterContainerView hunterContainerView = this.LJI;
                if (hunterContainerView != null) {
                    Intrinsics.checkNotNull(uri);
                    hunterContainerView.LIZ(uri, hunterDynamicData, new HunterConfig(null, new C1EH0(uri), null, null, false, null, null, 125), (C2322781FpJ) this.LJIIIIZZ.getValue());
                }
                HunterContainerView hunterContainerView2 = this.LJI;
                if (hunterContainerView2 != null) {
                    hunterContainerView2.registerListener("feedFallSurveyClose", (C1687870tuo) this.LJIIIZ.getValue());
                }
                HunterContainerView hunterContainerView3 = this.LJI;
                if (hunterContainerView3 != null) {
                    hunterContainerView3.registerListener("feedFallSurveySubmit", (C1687860tun) this.LJIIJ.getValue());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.im.ui.que.c2r4", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = QuestionnaireAILogger.LIZ;
                QuestionnaireAILogger.LIZ(this.LIZIZ, "questionnaire bind error", th);
            }
        }
    }

    public C2RecQuestionnaire(ViewGroup parent, String eventType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = parent;
        this.LIZIZ = eventType;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 161));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 164));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 162));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, BalanceExecutionNormalLow.ID));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 163));
    }

    public final void LIZJ(String eventName, QuestionnaireStruct questionnaireStruct, Aweme aweme, String str) {
        int i;
        String str2;
        String str3;
        String str4;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.LIZLLL) {
            i = -3;
            str2 = this.LJ;
        } else {
            i = 0;
            str2 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String aid = null;
        if (questionnaireStruct != null) {
            str3 = questionnaireStruct.version;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("question_version", str3);
        if (questionnaireStruct != null) {
            str4 = questionnaireStruct.taskId;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("task_id", str4);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("rate", 0);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("error_msg", str2);
        if (str != null && str.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("quit_method", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.ui.questionnaire.C2RecQuestionnaire", "com.ss.android.ugc.aweme.c2page.impl.ui.questionnaire.C2RecQuestionnaire", "mobQuestionnaire", "(Ljava/lang/String;Lcom/ss/ugc/aweme/QuestionnaireStruct;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}
