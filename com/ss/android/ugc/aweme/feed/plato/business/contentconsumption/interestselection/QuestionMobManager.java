package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.QuestionnaireStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class QuestionMobManager {
    public final QuestionnaireStruct LIZ;
    public final VideoItemParams LIZIZ;
    public final Lazy LIZJ;

    public QuestionMobManager(QuestionnaireStruct questionInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(questionInfo, "questionInfo");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ = questionInfo;
        this.LIZIZ = videoItemParams;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 360));
    }
}
