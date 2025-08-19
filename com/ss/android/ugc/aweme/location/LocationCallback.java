package com.ss.android.ugc.aweme.location;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public interface LocationCallback {

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static void onLocationError(LocationCallback locationCallback, LocationException locationException) {
            Intrinsics.checkNotNullParameter(locationException, "locationException");
        }
    }

    void onLocationError(LocationException locationException);

    void onLocationSuccess(LocationResult locationResult);
}
