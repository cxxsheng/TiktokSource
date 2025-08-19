package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm;

import X.C1072130dtg;
import X.C1077800e2p;
import androidx.lifecycle.ViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes18.dex */
public final class LargeScreenPageVM extends ViewModel {
    public final C1072130dtg<Integer> a = new C1072130dtg<>();
    public final C1072130dtg<Float> b = new C1072130dtg<>(Float.valueOf(1.0f));
    public float c = 1.0f;
    public float d = 1.0f;
    public final C1072130dtg<Orientation> e = new C1072130dtg<>();
    public final C1072130dtg<C1077800e2p> f = new C1072130dtg<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Orientation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Orientation[] $VALUES;
        public static final Orientation HORIZONTAL;
        public static final Orientation VERTICAL;

        public static EnumEntries<Orientation> getEntries() {
            return $ENTRIES;
        }

        public final boolean isHorizontal() {
            if (this == HORIZONTAL) {
                return true;
            }
            return false;
        }

        public final boolean isVertical() {
            if (this == VERTICAL) {
                return true;
            }
            return false;
        }

        public static Orientation[] values() {
            return (Orientation[]) $VALUES.clone();
        }

        static {
            Orientation orientation = new Orientation("HORIZONTAL", 0);
            HORIZONTAL = orientation;
            Orientation orientation2 = new Orientation("VERTICAL", 1);
            VERTICAL = orientation2;
            Orientation[] orientationArr = {orientation, orientation2};
            $VALUES = orientationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(orientationArr);
        }

        public static Orientation valueOf(String str) {
            return (Orientation) Enum.valueOf(Orientation.class, str);
        }

        public Orientation(String str, int i) {
        }
    }

    public final float Yk1() {
        Float value = this.b.getValue();
        if (value != null) {
            return value.floatValue();
        }
        return 1.0f;
    }
}
