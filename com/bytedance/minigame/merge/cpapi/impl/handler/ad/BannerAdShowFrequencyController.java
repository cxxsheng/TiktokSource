package com.bytedance.minigame.merge.cpapi.impl.handler.ad;

import android.os.SystemClock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

/* loaded from: classes43.dex */
public final class BannerAdShowFrequencyController {
    public static final Companion Companion = new Companion();
    public static final Lazy<BannerADFrequency> adFrequency$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(53));

    public static final class BannerADFrequency {
        public int hasCloseAdTimes;
        public long lastCloseAdTime;
        public final int permCloseTimes;
        public final int tempCloseTimes;
        public final int tempFreTime;

        public final int getHasCloseAdTimes() {
            return this.hasCloseAdTimes;
        }

        public final long getLastCloseAdTime() {
            return this.lastCloseAdTime;
        }

        public final int getPermCloseTimes() {
            return this.permCloseTimes;
        }

        public final int getTempCloseTimes() {
            return this.tempCloseTimes;
        }

        public final int getTempFreTime() {
            return this.tempFreTime;
        }

        public final synchronized void addCloseAdTimes() {
            this.hasCloseAdTimes++;
        }

        public final synchronized void updateLastCloseAdTime() {
            this.lastCloseAdTime = SystemClock.elapsedRealtime();
        }

        public final void setHasCloseAdTimes(int i) {
            this.hasCloseAdTimes = i;
        }

        public final void setLastCloseAdTime(long j) {
            this.lastCloseAdTime = j;
        }

        public BannerADFrequency(int i, int i2, int i3) {
            this.tempCloseTimes = i;
            this.tempFreTime = i2;
            this.permCloseTimes = i3;
        }
    }

    public static final class Companion {
        private final BannerADFrequency getAdFrequency() {
            return BannerAdShowFrequencyController.adFrequency$delegate.getValue();
        }

        public final void initiativeCloseAd() {
            BannerADFrequency adFrequency = getAdFrequency();
            if (adFrequency != null) {
                adFrequency.addCloseAdTimes();
                adFrequency.updateLastCloseAdTime();
            }
        }

        public final boolean checkAdFrequencyIsAvailable() {
            BannerADFrequency adFrequency = getAdFrequency();
            if (adFrequency != null) {
                if (adFrequency.getHasCloseAdTimes() >= adFrequency.getPermCloseTimes()) {
                    return false;
                }
                if (adFrequency.getHasCloseAdTimes() >= adFrequency.getTempCloseTimes() && SystemClock.elapsedRealtime() - adFrequency.getLastCloseAdTime() < adFrequency.getTempFreTime() * 1000) {
                    return false;
                }
            }
            return true;
        }
    }
}
