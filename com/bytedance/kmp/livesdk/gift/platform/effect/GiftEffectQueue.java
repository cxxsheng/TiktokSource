package com.bytedance.kmp.livesdk.gift.platform.effect;

import X.C1639480sel;
import X.C212575180s;
import Y.AComparatorS794S0100000_9;

/* loaded from: classes39.dex */
public final class GiftEffectQueue {
    public final C212575180s<C1639480sel> LIZ = new C212575180s<>(new AComparatorS794S0100000_9(new GiftEffectQueue$assetMessages$1(this), 5));
    public final C212575180s<C1639480sel> LIZIZ = new C212575180s<>(new AComparatorS794S0100000_9(new GiftEffectQueue$toolsMessages$1(this), 6));
    public final C212575180s<C1639480sel> LIZJ = new C212575180s<>(new AComparatorS794S0100000_9(new GiftEffectQueue$selfGiftMessages$1(this), 7));
    public final C212575180s<C1639480sel> LIZLLL = new C212575180s<>(new AComparatorS794S0100000_9(new GiftEffectQueue$otherGiftMessages$1(this), 8));

    public final C1639480sel LIZIZ() {
        C212575180s<C1639480sel> c212575180s = this.LIZ;
        if (c212575180s.c > 0) {
            return c212575180s.poll();
        }
        C212575180s<C1639480sel> c212575180s2 = this.LIZJ;
        if (c212575180s2.c > 0) {
            return c212575180s2.poll();
        }
        C212575180s<C1639480sel> c212575180s3 = this.LIZIZ;
        if (c212575180s3.c > 0) {
            return c212575180s3.poll();
        }
        C212575180s<C1639480sel> c212575180s4 = this.LIZLLL;
        if (c212575180s4.c > 0) {
            return c212575180s4.poll();
        }
        return null;
    }

    public static int LIZ(C1639480sel c1639480sel, C1639480sel c1639480sel2) {
        if (c1639480sel == null || c1639480sel2 == null) {
            return 0;
        }
        int i = 0;
        int iCompareTo = i - i;
        if (iCompareTo == 0) {
            iCompareTo = c1639480sel2.LJI().compareTo(c1639480sel.LJI());
        }
        if (iCompareTo < 0) {
            return 1;
        }
        if (iCompareTo == 0) {
            long j = c1639480sel.f;
            long j2 = c1639480sel2.f;
            if (j > j2) {
                return -1;
            }
            if (j >= j2) {
                return 0;
            }
            return 1;
        }
        return -1;
    }
}
