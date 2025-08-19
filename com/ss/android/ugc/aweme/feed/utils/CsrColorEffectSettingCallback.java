package com.ss.android.ugc.aweme.feed.utils;

import X.C0W5X;
import Y.AConsumerS106S0100000_19;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CsrColorEffectSettingCallback implements C0W5X {
    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Observable.just("io").subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS926S0100000_42(settings, 234), 137), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(323), 137));
    }
}
