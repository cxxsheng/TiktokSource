package com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire;

import X.C13I5;
import X.C13I6;
import X.C1671130tTo;
import X.C1B6Z;
import X.InterfaceC19956812vz;
import X.InterfaceC2203521B5v;
import android.os.Bundle;
import android.view.View;
import com.bytedance.keva.Keva;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.groot.log.QuestionnaireAILogger;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS166S1200000_40;
import kotlin.jvm.internal.ALambdaS216S1100000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LongVideoQuestionCacheComponent extends C1B6Z implements InterfaceC19956812vz {
    public static final Keva d = Keva.getRepo("long_video_feed_question");
    public boolean b;
    public boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    public final int LJJIFFI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 13;
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    @Override // X.C1B6Z
    public final void onDestroy() {
        SmartService service;
        this.c = true;
        if (this.b && (service = SmartServiceManager.Companion.instance().getService("smart_long_video_feed_questionnaire")) != null && service.enable()) {
            service.LJIIJ(this);
            this.b = false;
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoQuestionCacheComponent(InterfaceC2203521B5v vContext) {
        super(vContext);
        Intrinsics.checkNotNullParameter(vContext, "vContext");
    }

    public final void LJJ(int i) {
        long j;
        if (i != 1) {
            if (i == 2 && C13I6.LIZ.LIZIZ()) {
                j = d.getLong("long_video_in_question_last_time_get_cache", 0L);
            } else {
                return;
            }
        } else if (!C13I6.LIZ.LIZJ()) {
            return;
        } else {
            j = d.getLong("long_video_out_question_last_time_get_cache", 0L);
        }
        if (j == 0 || System.currentTimeMillis() >= j + (C13I6.LIZ.LIZLLL() * 60 * 1000)) {
            C13I5 c13i5 = C13I6.LIZ;
            long jLIZ = C13I6.LIZ.LIZ() * 1000;
            IGrootFeedService.LIZ.getClass();
            C1671130tTo.LIZIZ.LJ(LJJIFFI(), Integer.valueOf(i), jLIZ, new ALambdaS871S0100000_40(this, 189), AFLambdaS338S0000000_40.get$arr$(658));
        }
    }

    @Override // X.InterfaceC19956812vz
    public final void LJIIZILJ(SmartOutputData smartOutputData) {
        boolean zBooleanValue;
        Number number;
        String str;
        String str2;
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
            boolean z = smartOutputData.getExtData(Scene.SCENE_SERVICE) instanceof Number;
            boolean z2 = smartOutputData.getExtData("sub_scene") instanceof Number;
            Object extData3 = smartOutputData.getExtData("theme");
            if (extData3 instanceof Number) {
                number = (Number) extData3;
            } else {
                number = null;
            }
            if (zBooleanValue && extData2 != null && number != null) {
                if (number.intValue() == 13) {
                    Object extData4 = smartOutputData.getExtData("aweme_id");
                    if ((extData4 instanceof String) && (str2 = (String) extData4) != null) {
                        IGrootFeedService.LIZ.getClass();
                        QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(LJJIFFI(), 1);
                        d.storeLong("long_video_out_question_last_time_get_cache", System.currentTimeMillis());
                        QuestionnaireAILogger.LIZJ("homepage_mediumvideo", "[old] fetch questionnaire success, try insert", questionCacheLJFF);
                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS166S1200000_40(this, str2, questionCacheLJFF, 4));
                        return;
                    }
                    return;
                }
                if (number.intValue() != 14 && number.intValue() != 8) {
                    return;
                }
                Object extData5 = smartOutputData.getExtData("trigger_aweme_id");
                if (!(extData5 instanceof String) || (str = (String) extData5) == null) {
                    return;
                }
                IGrootFeedService.LIZ.getClass();
                QuestionCache questionCacheLJFF2 = C1671130tTo.LIZIZ.LJFF(LJJIFFI(), 2);
                d.storeLong("long_video_in_question_last_time_get_cache", System.currentTimeMillis());
                QuestionnaireAILogger.LIZJ("homepage_mediumvideo", "[old] fetch inner questionnaire success, try insert", questionCacheLJFF2);
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS216S1100000_40(questionCacheLJFF2, str, 5));
            }
        }
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = false;
        if (LJIIIIZZ().bl1() == MLVideoChannelType.ORIGIN) {
            LJJ(1);
            LJJ(2);
        }
        EventBusWrapper.register(this);
    }
}
