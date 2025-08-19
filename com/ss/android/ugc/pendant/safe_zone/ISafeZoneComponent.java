package com.ss.android.ugc.pendant.safe_zone;

import android.app.Activity;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;

/* loaded from: classes19.dex */
public interface ISafeZoneComponent extends IGoldPendantAbility {
    void LJLIIIL();

    SafeZoneArea LLLLLLLLLL(Activity activity);

    SafeZoneArea LLLLLLZ(Activity activity);

    void updateSafeZone(Activity activity, boolean z, boolean z2, boolean z3, SafeZoneArea safeZoneArea, SafeZoneArea safeZoneArea2, long j);

    public static final class DefaultImpls {
        public static /* synthetic */ void updateSafeZone$default(ISafeZoneComponent iSafeZoneComponent, Activity activity, boolean z, boolean z2, boolean z3, SafeZoneArea safeZoneArea, SafeZoneArea safeZoneArea2, long j, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    activity = null;
                }
                if ((i & 2) != 0) {
                    z = true;
                }
                if ((i & 4) != 0) {
                    z2 = false;
                }
                if ((i & 8) != 0) {
                    z3 = true;
                }
                if ((i & 16) != 0) {
                    safeZoneArea = null;
                }
                if ((i & 32) != 0) {
                    safeZoneArea2 = null;
                }
                if ((i & 64) != 0) {
                    j = 0;
                }
                iSafeZoneComponent.updateSafeZone(activity, z, z2, z3, safeZoneArea, safeZoneArea2, j);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSafeZone");
        }
    }
}
