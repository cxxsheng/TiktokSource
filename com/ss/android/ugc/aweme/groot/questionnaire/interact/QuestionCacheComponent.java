package com.ss.android.ugc.aweme.groot.questionnaire.interact;

import X.C1667170tNQ;
import X.C1671130tTo;
import X.C20028113Hw;
import X.C20028213Hx;
import X.InterfaceC1659530tB6;
import X.InterfaceC19956812vz;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionnaireType;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.groot.log.QuestionnaireAILogger;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class QuestionCacheComponent extends AbsFeedComponent implements InterfaceC19956812vz {

    /* renamed from: m, reason: collision with root package name */
    public static final Keva f10325m = Keva.getRepo("feed_question");
    public int j;
    public boolean k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "QuestionCacheComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        SmartService service;
        this.l = true;
        if (this.k && (service = SmartServiceManager.Companion.instance().getService("smart_feed_questionnaire")) != null && service.enable()) {
            service.LJIIJ(this);
            this.k = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        int i = this.j;
        this.j = i + 1;
        if (i == 1) {
            this.l = false;
            long j = f10325m.getLong("question_last_time_get_cache", 0L);
            if (j == 0 || System.currentTimeMillis() >= j + (C20028213Hx.LIZ.LIZJ() * 60 * 1000)) {
                C20028113Hw c20028113Hw = C20028213Hx.LIZ;
                long jLIZ = C20028213Hx.LIZ.LIZ() * 1000;
                IGrootFeedService.LIZ.getClass();
                C1671130tTo.LIZIZ.LJ(2, null, jLIZ, new ALambdaS871S0100000_40(this, 162), AFLambdaS338S0000000_40.get$arr$(507));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionCacheComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC19956812vz
    public final void LJIIZILJ(SmartOutputData smartOutputData) {
        boolean zBooleanValue;
        Boolean bool;
        if (smartOutputData != null && smartOutputData.success()) {
            Object extData = smartOutputData.getExtData("happen");
            if ((extData instanceof Boolean) && (bool = (Boolean) extData) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Object extData2 = smartOutputData.getExtData("task_id");
            if (!(extData2 instanceof String)) {
                extData2 = null;
            }
            if (zBooleanValue && extData2 != null) {
                IGrootFeedService.LIZ.getClass();
                QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(2, null);
                f10325m.storeLong("question_last_time_get_cache", System.currentTimeMillis());
                Lazy lazy = QuestionnaireAILogger.LIZ;
                QuestionnaireAILogger.LIZJ(getEventType(), "fetch questionnaire success, try insert", questionCacheLJFF);
                HashMap<QuestionnaireType, HashSet<QuestionnaireType>> map = C1667170tNQ.LIZ;
                QuestionnaireType type = QuestionnaireType.TYPE_36;
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1667170tNQ.LIZIZ.contains(type)) {
                    QuestionnaireAILogger.LIZ(getEventType(), "questionnaire show error:  questionnaire-36 has show", null);
                } else {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS565S0200000_40(questionCacheLJFF, this, 20));
                }
            }
        }
    }
}
