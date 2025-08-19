package com.bytedance.minigame.merge.cpapi.impl.handler.ad;

import android.os.SystemClock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

/* loaded from: classes43.dex */
public final class InterstitialAdShowFrequencyController {
    public static final Companion Companion = new Companion();
    public static final Lazy<InterstitialADFrequency> adFrequency$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(54));

    public static final class InterstitialADFrequency {
        public int hasCloseAdTimes;
        public long lastCloseAdTime;
        public final int permCloseTimes;
        public final int permFreTime;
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

        public final int getPermFreTime() {
            return this.permFreTime;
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

        public InterstitialADFrequency(int i, int i2, int i3, int i4) {
            this.tempCloseTimes = i;
            this.tempFreTime = i2;
            this.permCloseTimes = i3;
            this.permFreTime = i4;
        }
    }

    public static final class Companion {
        public final InterstitialADFrequency getAdFrequency() {
            return InterstitialAdShowFrequencyController.adFrequency$delegate.getValue();
        }

        public final void initiativeCloseAd() {
            InterstitialADFrequency adFrequency = getAdFrequency();
            if (adFrequency != null) {
                adFrequency.addCloseAdTimes();
                adFrequency.updateLastCloseAdTime();
            }
        }

        public final boolean checkAdFrequencyIsAvailable() {
            InterstitialADFrequency adFrequency = getAdFrequency();
            if (adFrequency != null) {
                if (adFrequency.getHasCloseAdTimes() >= adFrequency.getPermCloseTimes() && (adFrequency.getPermFreTime() == -1 || SystemClock.elapsedRealtime() - adFrequency.getLastCloseAdTime() < adFrequency.getPermFreTime() * 1000)) {
                    return false;
                }
                int tempCloseTimes = adFrequency.getTempCloseTimes();
                int permCloseTimes = adFrequency.getPermCloseTimes();
                int hasCloseAdTimes = adFrequency.getHasCloseAdTimes();
                if (tempCloseTimes <= hasCloseAdTimes && hasCloseAdTimes < permCloseTimes && SystemClock.elapsedRealtime() - adFrequency.getLastCloseAdTime() < adFrequency.getTempFreTime() * 1000) {
                    return false;
                }
            }
            return true;
        }
    }
}
