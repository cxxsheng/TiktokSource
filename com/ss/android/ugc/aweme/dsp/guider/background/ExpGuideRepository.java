package com.ss.android.ugc.aweme.dsp.guider.background;

import X.C1358210lL6;
import X.C501470Jeo;
import X.InterfaceC1358230lL8;
import Y.AOSubscribeS774S0100000_29;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ExpGuideRepository implements InterfaceC1358230lL8 {
    public static BackgroundPlayableGuideData LIZIZ;
    public static BackgroundPlayableGuideData LIZJ;
    public final C1358210lL6 LIZ;

    @Override // X.InterfaceC1358230lL8
    public final void LIZIZ() {
        C501470Jeo.LIZ(new ALambdaS860S0100000_29(this, 245));
    }

    @Override // X.InterfaceC1358230lL8
    public final void LIZJ() {
        C501470Jeo.LIZ(new ALambdaS860S0100000_29(this, 246));
    }

    @Override // X.InterfaceC1358230lL8
    public final Observable<Boolean> LIZ() {
        Observable observableCreate = Observable.create(new AOSubscribeS774S0100000_29(this, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return RxJavaExtensionKt.LJ(observableCreate);
    }

    public final BackgroundPlayableGuideData LIZLLL() {
        BackgroundPlayableGuideData backgroundPlayableGuideData;
        if (this.LIZ.LIZ) {
            backgroundPlayableGuideData = LIZIZ;
            if (backgroundPlayableGuideData == null) {
                Lazy lazy = MusicKVUtils.LIZ;
                backgroundPlayableGuideData = (BackgroundPlayableGuideData) MusicKVUtils.LIZJ(BackgroundPlayableGuideData.class, "master_background_playable");
                if (backgroundPlayableGuideData == null) {
                    backgroundPlayableGuideData = new BackgroundPlayableGuideData(0, 0L, Boolean.FALSE);
                }
                LIZIZ = backgroundPlayableGuideData;
            }
        } else {
            backgroundPlayableGuideData = LIZJ;
            if (backgroundPlayableGuideData == null) {
                Lazy lazy2 = MusicKVUtils.LIZ;
                BackgroundPlayableGuideData backgroundPlayableGuideData2 = (BackgroundPlayableGuideData) MusicKVUtils.LIZJ(BackgroundPlayableGuideData.class, "guest_background_playable");
                if (backgroundPlayableGuideData2 == null) {
                    backgroundPlayableGuideData2 = new BackgroundPlayableGuideData(0, 0L, Boolean.FALSE);
                }
                LIZJ = backgroundPlayableGuideData2;
                return backgroundPlayableGuideData2;
            }
        }
        return backgroundPlayableGuideData;
    }

    public ExpGuideRepository(C1358210lL6 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LIZ = requestParams;
    }
}
