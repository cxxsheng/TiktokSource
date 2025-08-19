package com.ss.android.ugc.aweme.hotsoon.core.api;

import X.C112G;
import X.C1BT5;
import X.C808760VhH;
import X.RunnableC809170Vhw;
import com.ss.android.ugc.aweme.hotsoon.core.api.follow.HtsFollowRelationItemList;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class AwemeHotsoonServiceDefault implements IAwemeHotsoonService {
    public final boolean LIZ = true;

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJIIL(String landTab) {
        Intrinsics.checkNotNullParameter(landTab, "landTab");
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public void onAppEvent(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final boolean LJIIIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.112G] */
    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final C112G LIZ() {
        return new C1BT5() { // from class: X.112G
            @Override // X.C1BT5
            public final void LIZ(Function1 function1) {
                Intrinsics.checkNotNullParameter(function1, "switch");
            }

            @Override // X.C1BT5
            public final void LIZIZ(Function1 function1, Function0 resume) {
                Intrinsics.checkNotNullParameter(function1, "switch");
                Intrinsics.checkNotNullParameter(resume, "resume");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final C808760VhH LIZIZ() {
        return new C808760VhH();
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final void LJIILIIL(RunnableC809170Vhw runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        runnable.run();
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService
    public final Observable LIZLLL(String userId, String secUserId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Observable observableJust = Observable.just(new HtsFollowRelationItemList());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }
}
