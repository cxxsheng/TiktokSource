package com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire;

import X.C1671130tTo;
import X.C1687840tul;
import X.C1687850tum;
import X.C1EH0;
import X.C2322771FpI;
import X.C2322951Fpa;
import X.InterfaceC1240890iHs;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.QuestionnaireStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class DoubleColumnQuestionnaire {
    public final ViewGroup LIZ;
    public final Lazy LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public Aweme LJ;
    public HunterContainerView LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final View LIZIZ() {
        return (View) this.LIZIZ.getValue();
    }

    public DoubleColumnQuestionnaire(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 640));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 643));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 641));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 639));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 642));
    }

    public final void LIZ(Aweme aweme, ViewGroup.LayoutParams layoutParams) {
        QuestionnaireStruct questionnaireStruct;
        JSONObject jSONObject;
        QuestionnaireStruct questionnaireStruct2;
        ViewGroup.LayoutParams layoutParams2 = layoutParams;
        Lazy lazy = QuestionnaireAILogger.LIZ;
        if (aweme != null) {
            questionnaireStruct = aweme.questionnaire;
        } else {
            questionnaireStruct = null;
        }
        InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) QuestionnaireAILogger.LIZ.getValue();
        if (questionnaireStruct != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(questionnaireStruct);
        } else {
            jSONObject = null;
        }
        interfaceC1240890iHs.LJFF("homepage_mediumvideo", "questionnaire bind", jSONObject);
        if (aweme != null && aweme.getHasDislike()) {
            QuestionnaireAILogger.LIZ("homepage_mediumvideo", "questionnaire bind error: has dislike", null);
            return;
        }
        this.LJFF = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.kwd);
        if (aweme != null && (questionnaireStruct2 = aweme.questionnaire) != null) {
            View viewLIZIZ = LIZIZ();
            Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "<get-hunterCardView>(...)");
            ViewExtensionsKt.LJIIIIZZ(viewLIZIZ);
            this.LJ = aweme;
            ViewGroup.LayoutParams layoutParams3 = layoutParams2;
            if (layoutParams2 == null) {
                ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-1, this.LIZ.getHeight());
                layoutParams4.leftToLeft = 0;
                layoutParams4.rightToRight = 0;
                layoutParams4.topToTop = 0;
                layoutParams4.bottomToBottom = 0;
                layoutParams3 = layoutParams4;
            }
            this.LIZ.addView(LIZIZ(), layoutParams3);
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
                HunterContainerView hunterContainerView = this.LJFF;
                if (hunterContainerView != null) {
                    Intrinsics.checkNotNull(uri);
                    hunterContainerView.LIZ(uri, hunterDynamicData, new HunterConfig(null, new C1EH0(uri), null, null, false, null, null, 125), (C2322771FpI) this.LJII.getValue());
                }
                HunterContainerView hunterContainerView2 = this.LJFF;
                if (hunterContainerView2 != null) {
                    hunterContainerView2.registerListener("feedFallSurveyClose", (C1687840tul) this.LJIIIIZZ.getValue());
                }
                HunterContainerView hunterContainerView3 = this.LJFF;
                if (hunterContainerView3 != null) {
                    hunterContainerView3.registerListener("feedFallSurveySubmit", (C1687850tum) this.LJIIIZ.getValue());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.car.que.dou47", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                QuestionnaireAILogger.LIZ("homepage_mediumvideo", "questionnaire bind error", th);
            }
        }
    }

    public final void LIZJ(String eventName, QuestionnaireStruct questionnaireStruct, Aweme aweme, String str) {
        int i;
        String str2;
        String str3;
        String str4;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.LIZJ) {
            i = -3;
            str2 = this.LIZLLL;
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
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.DoubleColumnQuestionnaire", "com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.DoubleColumnQuestionnaire", "mobQuestionnaire", "(Ljava/lang/String;Lcom/ss/ugc/aweme/QuestionnaireStruct;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}
