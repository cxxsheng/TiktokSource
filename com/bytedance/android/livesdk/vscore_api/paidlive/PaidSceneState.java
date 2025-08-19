package com.bytedance.android.livesdk.vscore_api.paidlive;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class PaidSceneState {
    public final String LIZ;

    public final String getName() {
        return this.LIZ;
    }

    public final boolean hasFullRight() {
        return this instanceof Delivery;
    }

    public final boolean isDeliveryTipShow() {
        return this instanceof Undelivery;
    }

    public final boolean isTempWatchEnd() {
        return this instanceof TempWatchEnd;
    }

    public final boolean isTempWatching() {
        return this instanceof TempWatching;
    }

    public final String toString() {
        return this.LIZ;
    }

    /* loaded from: classes49.dex */
    public static final class Delivery extends PaidSceneState {
        public Delivery() {
            super("Delivery");
        }
    }

    /* loaded from: classes49.dex */
    public static final class Idle extends PaidSceneState {
        public Idle() {
            super("Idle");
        }
    }

    public static final class None extends PaidSceneState {
        public static final None INSTANCE = new None();

        public None() {
            super("None");
        }
    }

    /* loaded from: classes49.dex */
    public static final class TempWatchEnd extends PaidSceneState {
        public TempWatchEnd() {
            super("TempWatchEnd");
        }
    }

    /* loaded from: classes49.dex */
    public static final class TempWatching extends PaidSceneState {
        public TempWatching() {
            super("TempWatching");
        }
    }

    /* loaded from: classes49.dex */
    public static final class Undelivery extends PaidSceneState {
        public Undelivery() {
            super("Undelivery");
        }
    }

    public final boolean isActive() {
        return !(this instanceof None);
    }

    public final boolean hasBuyTicket() {
        if (!(this instanceof Undelivery) && !(this instanceof Delivery)) {
            return false;
        }
        return true;
    }

    public PaidSceneState(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }
}
