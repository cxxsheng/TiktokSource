package com.ss.android.ugc.aweme.location;

import X.C20783416Ej;
import X.C20783516Ek;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.callback.LightLocationSubmitNotification;
import com.bytedance.bdlocation.callback.LocationSubmitNotification;
import com.ss.android.ugc.aweme.location.SubmitListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class SubmitListener {
    public final C20783416Ej LIZ = new LocationSubmitNotification() { // from class: X.16Ej
        @Override // com.bytedance.bdlocation.callback.LocationSubmitNotification
        public final void onSubmitListener(BDLocation bDLocation) {
            SubmitListener submitListener = this.LIZ;
            Intrinsics.checkNotNull(bDLocation);
            submitListener.onSubmit(C16E8.LIZ(bDLocation));
        }
    };
    public final C20783516Ek LIZIZ = new LightLocationSubmitNotification() { // from class: X.16Ek
        @Override // com.bytedance.bdlocation.callback.LightLocationSubmitNotification
        public final void onSubmitListener() {
            this.LIZ.onLightSubmit(null);
        }
    };

    public void onLightSubmit(LocationResult locationResult) {
    }

    public abstract void onSubmit(LocationResult locationResult);
}
