package com.ss.android.ugc.aweme.dsp.guider.background;

import X.C1358210lL6;
import X.InterfaceC1358230lL8;
import Y.AOSubscribeS763S0100000_12;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LunaGuideRepository implements InterfaceC1358230lL8 {
    public static Boolean LIZ;

    @Override // X.InterfaceC1358230lL8
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1358230lL8
    public final void LIZJ() {
        RxJavaExtensionKt.LIZLLL(new ALambdaS860S0100000_29(this, 247));
    }

    public static boolean LIZLLL() {
        Boolean bool = LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        Lazy lazy = MusicKVUtils.LIZ;
        Boolean bool2 = (Boolean) MusicKVUtils.LIZLLL("luna_guide", Boolean.FALSE);
        LIZ = Boolean.valueOf(bool2.booleanValue());
        return bool2.booleanValue();
    }

    @Override // X.InterfaceC1358230lL8
    public final Observable<Boolean> LIZ() {
        if (LIZ != null) {
            Observable<Boolean> observableJust = Observable.just(Boolean.valueOf(!r0.booleanValue()));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS763S0100000_12(this, 8));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return RxJavaExtensionKt.LJ(observableCreate);
    }

    public LunaGuideRepository(C1358210lL6 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
    }
}
