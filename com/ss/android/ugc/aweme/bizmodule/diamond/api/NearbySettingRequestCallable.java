package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import X.C979700bUb;
import X.C989680bkh;
import X.C989900bl3;
import X.C993750brG;
import X.C993920brX;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import io.reactivex.Observable;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbySettingRequestCallable implements Callable<Observable<NearbySettingResponse>> {
    public final C993750brG a;
    public final NearbyPageType b;

    @Override // java.util.concurrent.Callable
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Observable<NearbySettingResponse> call() throws InterruptedException {
        Boolean boolValueOf;
        Log.d("NearbyRequest", "fetch Settings data");
        C979700bUb c979700bUbLJIIJJI = C989900bl3.LJIIJJI(this.b);
        C989680bkh c989680bkh = this.a.LJIIL;
        if (c989680bkh != null) {
            boolValueOf = Boolean.valueOf(c989680bkh.LIZLLL);
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.FALSE;
        if (boolValueOf == null) {
            boolValueOf = bool;
        }
        Observable<NearbySettingResponse> observableLIZ = NearbySettingApi.LIZ(C993920brX.LIZ(new ALambdaS246S0300000_23(this, c979700bUbLJIIJJI, c989680bkh, 20)), this.b, boolValueOf.booleanValue());
        Intrinsics.checkNotNullExpressionValue(observableLIZ, "fetchNearbySetting(...)");
        return observableLIZ;
    }

    public NearbySettingRequestCallable(C993750brG model, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = model;
        this.b = pageType;
    }
}
