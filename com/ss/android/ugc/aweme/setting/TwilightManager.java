package com.ss.android.ugc.aweme.setting;

import X.C1919410zwG;
import X.C840820Wrt;
import android.content.Context;
import android.location.LocationManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.ILocationAbility;
import com.ss.android.ugc.aweme.common.ability.LocationAbility;
import java.util.Calendar;

/* loaded from: classes38.dex */
public class TwilightManager {
    public static TwilightManager sInstance;
    public final Context mContext;
    public final LocationManager mLocationManager;
    public final TwilightState mTwilightState = new TwilightState();
    public long lastCheckTime = 0;

    private TwilightState currentState() {
        return this.mTwilightState;
    }

    public static TwilightManager getInstance() {
        if (sInstance == null) {
            Context contextLIZJ = C840820Wrt.LIZJ();
            sInstance = new TwilightManager(contextLIZJ, (LocationManager) contextLIZJ.getSystemService("location"));
        }
        return sInstance;
    }

    private boolean isStateValid() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mTwilightState.nextUpdate > jCurrentTimeMillis && this.lastCheckTime < jCurrentTimeMillis) {
            return true;
        }
        this.lastCheckTime = jCurrentTimeMillis;
        return false;
    }

    public boolean isNight() {
        ILocationAbility iLocationAbilityLIZ;
        C1919410zwG lastKnownLocation;
        TwilightState twilightState = this.mTwilightState;
        if (isStateValid()) {
            return twilightState.isNight;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocationAbility.class, false);
        if (serviceFromMap != null) {
            iLocationAbilityLIZ = (ILocationAbility) serviceFromMap;
        } else {
            iLocationAbilityLIZ = LocationAbility.LIZ();
        }
        if (iLocationAbilityLIZ != null && (lastKnownLocation = iLocationAbilityLIZ.getLastKnownLocation()) != null) {
            updateState(lastKnownLocation);
            return twilightState.isNight;
        }
        int i = Calendar.getInstance().get(11);
        if (i >= 6 && i < 19) {
            return false;
        }
        return true;
    }

    public static class TwilightState {
        public boolean isNight;
        public long nextUpdate;
        public long todaySunrise;
        public long todaySunset;
        public long tomorrowSunrise;
        public long yesterdaySunset;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TwilightState{isNight=");
            sb.append(this.isNight);
            sb.append(", yesterdaySunset=");
            sb.append(this.yesterdaySunset);
            sb.append(", todaySunrise=");
            sb.append(this.todaySunrise);
            sb.append(", todaySunset=");
            sb.append(this.todaySunset);
            sb.append(", tomorrowSunrise=");
            sb.append(this.tomorrowSunrise);
            sb.append(", nextUpdate=");
            sb.append(this.nextUpdate);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static void setInstance(TwilightManager twilightManager) {
        sInstance = twilightManager;
    }

    private void updateState(C1919410zwG c1919410zwG) {
        long j;
        long j2;
        TwilightState twilightState = this.mTwilightState;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TwilightCalculator twilightCalculator = TwilightCalculator.getInstance();
        twilightCalculator.calculateTwilight(jCurrentTimeMillis - 86400000, c1919410zwG.LIZ, c1919410zwG.LIZIZ);
        long j3 = twilightCalculator.sunset;
        twilightCalculator.calculateTwilight(jCurrentTimeMillis, c1919410zwG.LIZ, c1919410zwG.LIZIZ);
        boolean z = true;
        if (twilightCalculator.state != 1) {
            z = false;
        }
        long j4 = twilightCalculator.sunrise;
        long j5 = twilightCalculator.sunset;
        twilightCalculator.calculateTwilight(jCurrentTimeMillis + 86400000, c1919410zwG.LIZ, c1919410zwG.LIZIZ);
        long j6 = twilightCalculator.sunrise;
        if (j4 != -1 && j5 != -1) {
            if (jCurrentTimeMillis > j5) {
                j2 = 0 + j6;
            } else if (jCurrentTimeMillis > j4) {
                j2 = 0 + j5;
            } else {
                j2 = 0 + j4;
            }
            j = j2 + 60000;
        } else {
            j = jCurrentTimeMillis + 43200000;
        }
        twilightState.isNight = z;
        twilightState.yesterdaySunset = j3;
        twilightState.todaySunrise = j4;
        twilightState.todaySunset = j5;
        twilightState.tomorrowSunrise = j6;
        twilightState.nextUpdate = j;
    }

    public TwilightManager(Context context, LocationManager locationManager) {
        this.mContext = context;
        this.mLocationManager = locationManager;
    }
}
