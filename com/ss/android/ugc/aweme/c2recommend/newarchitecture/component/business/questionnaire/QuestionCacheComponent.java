package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.questionnaire;

import X.C13I2;
import X.C13I3;
import X.C1671130tTo;
import X.C1B8J;
import X.InterfaceC19956812vz;
import android.os.Bundle;
import android.view.View;
import com.bytedance.keva.Keva;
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
public final class QuestionCacheComponent extends C1B8J implements InterfaceC19956812vz {
    public static final Keva d = Keva.getRepo("square_feed_question");
    public boolean b;
    public boolean c;

    @Override // X.C1B8J
    public final void onDestroy() {
        SmartService service;
        this.c = true;
        if (this.b && (service = SmartServiceManager.Companion.instance().getService("smart_square_feed_questionnaire")) != null && service.enable()) {
            service.LJIIJ(this);
            this.b = false;
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC19956812vz
    public final void LJIIZILJ(SmartOutputData smartOutputData) {
        boolean zBooleanValue;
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
            if (zBooleanValue && extData2 != null) {
                Object extData3 = smartOutputData.getExtData("aweme_id");
                if ((extData3 instanceof String) && (str = (String) extData3) != null) {
                    IGrootFeedService.LIZ.getClass();
                    QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(12, null);
                    d.storeLong("square_question_last_time_get_cache", System.currentTimeMillis());
                    Lazy lazy = QuestionnaireAILogger.LIZ;
                    QuestionnaireAILogger.LIZJ(LJIILIIL().getScene().getValue(), "fetch questionnaire success, try insert", questionCacheLJFF);
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS166S1200000_40(this, str, questionCacheLJFF, 1));
                }
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        long j = d.getLong("square_question_last_time_get_cache", 0L);
        if (j == 0 || System.currentTimeMillis() >= j + (C13I2.LIZ.LIZJ() * 60 * 1000)) {
            C13I3 c13i3 = C13I2.LIZ;
            long jLIZ = C13I2.LIZ.LIZ() * 1000;
            IGrootFeedService.LIZ.getClass();
            C1671130tTo.LIZIZ.LJ(12, null, jLIZ, new ALambdaS871S0100000_40(this, 73), AFLambdaS338S0000000_40.get$arr$(177));
        }
        EventBusWrapper.register(this);
    }
}
