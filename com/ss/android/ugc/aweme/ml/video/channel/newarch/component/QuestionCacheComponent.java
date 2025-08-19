package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C13I5;
import X.C13I6;
import X.C1671130tTo;
import X.C1B8J;
import X.InterfaceC19956812vz;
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
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS166S1200000_40;
import kotlin.jvm.internal.ALambdaS184S0101000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class QuestionCacheComponent extends C1B8J implements InterfaceC19956812vz {
    public static final Keva e = Keva.getRepo("long_video_feed_question");
    public final MLVideoChannelType b;
    public boolean c;
    public boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    public final int LJJIIZI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 13;
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        SmartService service;
        this.d = true;
        if (this.c && (service = SmartServiceManager.Companion.instance().getService("smart_long_video_feed_questionnaire")) != null && service.enable()) {
            service.LJIIJ(this);
            this.c = false;
        }
        EventBusWrapper.unregister(this);
    }

    public QuestionCacheComponent(MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.b = type;
    }

    public final void LJJIIJZLJL(int i) {
        long j;
        if (i != 1) {
            if (i == 2 && C13I6.LIZ.LIZIZ()) {
                j = e.getLong("long_video_in_question_last_time_get_cache", 0L);
            } else {
                return;
            }
        } else if (!C13I6.LIZ.LIZJ()) {
            return;
        } else {
            j = e.getLong("long_video_out_question_last_time_get_cache", 0L);
        }
        if (j == 0 || System.currentTimeMillis() >= j + (C13I6.LIZ.LIZLLL() * 60 * 1000)) {
            C13I5 c13i5 = C13I6.LIZ;
            long jLIZ = C13I6.LIZ.LIZ() * 1000;
            IGrootFeedService.LIZ.getClass();
            C1671130tTo.LIZIZ.LJ(LJJIIZI(), Integer.valueOf(i), jLIZ, new ALambdaS184S0101000_40(i, this, 4), AFLambdaS338S0000000_40.get$arr$(664));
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
                        QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(LJJIIZI(), 1);
                        e.storeLong("long_video_out_question_last_time_get_cache", System.currentTimeMillis());
                        Lazy lazy = QuestionnaireAILogger.LIZ;
                        QuestionnaireAILogger.LIZJ(LJIILIIL().getScene().getValue(), "fetch questionnaire success, try insert", questionCacheLJFF);
                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS166S1200000_40(this, str2, questionCacheLJFF, 6));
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
                QuestionCache questionCacheLJFF2 = C1671130tTo.LIZIZ.LJFF(LJJIIZI(), 2);
                e.storeLong("long_video_in_question_last_time_get_cache", System.currentTimeMillis());
                Lazy lazy2 = QuestionnaireAILogger.LIZ;
                QuestionnaireAILogger.LIZJ(LJIILIIL().getScene().getValue(), "fetch inner questionnaire success, try insert", questionCacheLJFF2);
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS166S1200000_40(questionCacheLJFF2, this, str, 5));
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = false;
        if (this.b == MLVideoChannelType.ORIGIN) {
            LJJIIJZLJL(1);
            LJJIIJZLJL(2);
        }
        EventBusWrapper.register(this);
    }
}
