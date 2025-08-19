package com.ss.android.ugc.aweme.common.ability;

import X.C1919410zwG;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.ability.ILocationAbility;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;

/* loaded from: classes38.dex */
public final class LocationAbility implements ILocationAbility {
    public static volatile LocationAbility LIZ;

    public static LocationAbility LIZ() {
        if (LIZ == null) {
            synchronized (LocationAbility.class) {
                if (LIZ == null) {
                    LIZ = new LocationAbility();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.ILocationAbility
    public final C1919410zwG getLastKnownLocation() {
        LocationResult locationFromCache;
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (!companion.isLocationPermissionsGranted() || (locationFromCache = companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-poi_theme_auto_twilight"))) == null) {
            return null;
        }
        C1919410zwG c1919410zwG = new C1919410zwG(0);
        c1919410zwG.LIZ = locationFromCache.getLatitude();
        c1919410zwG.LIZIZ = locationFromCache.getLongitude();
        return c1919410zwG;
    }
}
