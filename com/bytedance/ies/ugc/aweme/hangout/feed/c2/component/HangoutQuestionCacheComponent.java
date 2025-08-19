package com.bytedance.ies.ugc.aweme.hangout.feed.c2.component;

import X.C1671130tTo;
import X.C199962135p;
import X.C199963135q;
import X.C199965135s;
import X.C199970135x;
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
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS166S1200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HangoutQuestionCacheComponent extends C1B8J implements InterfaceC19956812vz {
    public static final Keva d = Keva.getRepo("hangout_feed_question");
    public boolean b;
    public boolean c;

    @Override // X.C1B8J
    public final void onDestroy() {
        SmartService service;
        this.c = true;
        if (this.b && (service = SmartServiceManager.Companion.instance().getService("smart_general_questionnaire")) != null && service.enable()) {
            service.LJIIJ(this);
            this.b = false;
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC19956812vz
    public final void LJIIZILJ(SmartOutputData smartOutputData) {
        boolean zBooleanValue;
        Integer num;
        int iIntValue;
        String str;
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
            Object extData3 = smartOutputData.getExtData(Scene.SCENE_SERVICE);
            if (extData3 instanceof Integer) {
                num = (Integer) extData3;
            } else {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 14;
            }
            if (zBooleanValue && extData2 != null && iIntValue == 14) {
                Object extData4 = smartOutputData.getExtData("aweme_id");
                if ((extData4 instanceof String) && (str = (String) extData4) != null) {
                    IGrootFeedService.LIZ.getClass();
                    QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(14, null);
                    d.storeLong("hangout_question_last_time_get_cache", System.currentTimeMillis());
                    Lazy lazy = QuestionnaireAILogger.LIZ;
                    QuestionnaireAILogger.LIZJ(LJIILIIL().getScene().getValue(), "fetch questionnaire success, try insert", questionCacheLJFF);
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS166S1200000_40(this, str, questionCacheLJFF, 0));
                }
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        long jLIZ;
        C199970135x c199970135xLIZ;
        C199970135x c199970135xLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        long j = d.getLong("hangout_question_last_time_get_cache", 0L);
        if (j != 0) {
            C199962135p c199962135pLIZ = C199965135s.LIZ.LIZ();
            if (c199962135pLIZ != null && (c199970135xLIZ2 = c199962135pLIZ.LIZ()) != null) {
                if (System.currentTimeMillis() < j + (c199970135xLIZ2.LJ() * 60 * 1000)) {
                    return;
                }
            } else {
                return;
            }
        }
        C199963135q c199963135q = C199965135s.LIZ;
        C199962135p c199962135pLIZ2 = C199965135s.LIZ.LIZ();
        if (c199962135pLIZ2 != null && (c199970135xLIZ = c199962135pLIZ2.LIZ()) != null) {
            jLIZ = c199970135xLIZ.LIZ();
        } else {
            jLIZ = 20;
        }
        IGrootFeedService.LIZ.getClass();
        C1671130tTo.LIZIZ.LJ(14, null, jLIZ * 1000, new ALambdaS871S0100000_40(this, 15), AFLambdaS338S0000000_40.get$arr$(53));
    }
}
