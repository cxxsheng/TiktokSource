package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker;

import X.C1212310hXm;
import X.C1972707hK;
import X.C882420Ycn;
import X.InterfaceC1212360hXr;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class KiwiScrollMobHelper {
    public final InterfaceC1212360hXr LIZ;
    public LastTouch LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public static boolean LIZIZ(int i) {
        return i == 3 || i == 6 || i == 4;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MobAuto {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MobAuto[] $VALUES;
        public static final MobAuto AUTO;
        public static final MobAuto MANUAL;
        public final String value;

        public static EnumEntries<MobAuto> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static MobAuto[] values() {
            return (MobAuto[]) $VALUES.clone();
        }

        static {
            MobAuto mobAuto = new MobAuto("AUTO", 0, "auto");
            AUTO = mobAuto;
            MobAuto mobAuto2 = new MobAuto("MANUAL", 1, "manual");
            MANUAL = mobAuto2;
            MobAuto[] mobAutoArr = {mobAuto, mobAuto2};
            $VALUES = mobAutoArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mobAutoArr);
        }

        public static MobAuto valueOf(String str) {
            return (MobAuto) Enum.valueOf(MobAuto.class, str);
        }

        public MobAuto(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MobDirection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MobDirection[] $VALUES;
        public static final MobDirection DOWN;
        public static final MobDirection HOLD;
        public static final MobDirection UP;
        public final String value;

        public static EnumEntries<MobDirection> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static MobDirection[] values() {
            return (MobDirection[]) $VALUES.clone();
        }

        static {
            MobDirection mobDirection = new MobDirection("UP", 0, "up");
            UP = mobDirection;
            MobDirection mobDirection2 = new MobDirection("DOWN", 1, "down");
            DOWN = mobDirection2;
            MobDirection mobDirection3 = new MobDirection("HOLD", 2, "hold");
            HOLD = mobDirection3;
            MobDirection[] mobDirectionArr = {mobDirection, mobDirection2, mobDirection3};
            $VALUES = mobDirectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mobDirectionArr);
        }

        public static MobDirection valueOf(String str) {
            return (MobDirection) Enum.valueOf(MobDirection.class, str);
        }

        public MobDirection(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LastTouch {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LastTouch[] $VALUES;
        public static final LastTouch DOWN_HIT;
        public static final LastTouch DOWN_MISS;
        public static final LastTouch None;
        public static final LastTouch UP_HIT;
        public static final LastTouch UP_MISS;

        public static EnumEntries<LastTouch> getEntries() {
            return $ENTRIES;
        }

        public static LastTouch[] values() {
            return (LastTouch[]) $VALUES.clone();
        }

        static {
            LastTouch lastTouch = new LastTouch("None", 0);
            None = lastTouch;
            LastTouch lastTouch2 = new LastTouch("UP_HIT", 1);
            UP_HIT = lastTouch2;
            LastTouch lastTouch3 = new LastTouch("UP_MISS", 2);
            UP_MISS = lastTouch3;
            LastTouch lastTouch4 = new LastTouch("DOWN_HIT", 3);
            DOWN_HIT = lastTouch4;
            LastTouch lastTouch5 = new LastTouch("DOWN_MISS", 4);
            DOWN_MISS = lastTouch5;
            LastTouch[] lastTouchArr = {lastTouch, lastTouch2, lastTouch3, lastTouch4, lastTouch5};
            $VALUES = lastTouchArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lastTouchArr);
        }

        public static LastTouch valueOf(String str) {
            return (LastTouch) Enum.valueOf(LastTouch.class, str);
        }

        public LastTouch(String str, int i) {
        }
    }

    public final void onMobHideEvent() {
        if (!this.LIZ.getViewModel().isKiwiFruitMode()) {
            return;
        }
        C1212310hXm kiwiState = this.LIZ.getViewModel().getKiwiState();
        if (kiwiState == null || !Intrinsics.areEqual(kiwiState.LJIILIIL, Boolean.FALSE)) {
            this.LIZ.getViewModel().mobHide();
        }
    }

    public final void onMobShowEvent() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (!this.LIZ.getViewModel().isKiwiFruitMode()) {
            return;
        }
        C1212310hXm kiwiState = this.LIZ.getViewModel().getKiwiState();
        if (kiwiState != null && Intrinsics.areEqual(kiwiState.LJIILIIL, Boolean.FALSE)) {
            this.LIZ.getViewModel().mobShow();
            return;
        }
        C1212310hXm kiwiState2 = this.LIZ.getViewModel().getKiwiState();
        String str7 = null;
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(null);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (kiwiState2 != null) {
            str = kiwiState2.LIZJ;
        } else {
            str = null;
        }
        searchResultShowMobEvent.LJJLIIIJL(c882420Ycn.LJFF(str));
        if (kiwiState2 != null) {
            str2 = kiwiState2.LIZJ;
        } else {
            str2 = null;
        }
        searchResultShowMobEvent.LJJLIIIJ(str2);
        if (kiwiState2 != null) {
            str3 = kiwiState2.LIZ;
        } else {
            str3 = null;
        }
        searchResultShowMobEvent.LJJLL(str3);
        if (kiwiState2 != null) {
            str4 = kiwiState2.LIZLLL;
        } else {
            str4 = null;
        }
        searchResultShowMobEvent.LJLI(str4);
        if (kiwiState2 != null) {
            str5 = kiwiState2.LIZIZ;
        } else {
            str5 = null;
        }
        searchResultShowMobEvent.LJJZ(str5);
        searchResultShowMobEvent.LJJLIIJ(0);
        if (kiwiState2 != null) {
            str7 = kiwiState2.LJI;
        }
        searchResultShowMobEvent.LJJIJIIJI(str7);
        searchResultShowMobEvent.LJLLI("0");
        if (kiwiState2 == null || (str6 = kiwiState2.LJII) == null) {
            str6 = "kiwi_card";
        }
        searchResultShowMobEvent.LJZ(str6);
        searchResultShowMobEvent.post();
    }

    public KiwiScrollMobHelper(InterfaceC1212360hXr provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = LastTouch.None;
        this.LIZJ = -1;
        this.LIZLLL = -1;
    }

    public static MobDirection LIZ(int i, int i2) {
        if (i == i2) {
            return MobDirection.HOLD;
        }
        if (i == 3) {
            return MobDirection.DOWN;
        }
        if (i == 4) {
            return MobDirection.UP;
        }
        if (i == 6 && i2 == 3) {
            return MobDirection.UP;
        }
        return MobDirection.DOWN;
    }

    public final void onMobScrollEvent(MobAuto isAuto, MobDirection direction) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(isAuto, "isAuto");
        Intrinsics.checkNotNullParameter(direction, "direction");
        C1212310hXm kiwiState = this.LIZ.getViewModel().getKiwiState();
        KiwiFoldExtendEvent kiwiFoldExtendEvent = new KiwiFoldExtendEvent();
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        String str7 = null;
        if (kiwiState != null) {
            str = kiwiState.LIZJ;
        } else {
            str = null;
        }
        kiwiFoldExtendEvent.LJJLIIIJL(c882420Ycn.LJFF(str));
        if (kiwiState != null) {
            str2 = kiwiState.LIZJ;
        } else {
            str2 = null;
        }
        kiwiFoldExtendEvent.LJJLIIIJ(str2);
        if (kiwiState != null) {
            str3 = kiwiState.LIZ;
        } else {
            str3 = null;
        }
        kiwiFoldExtendEvent.LJJLL(str3);
        if (kiwiState != null) {
            str4 = kiwiState.LIZLLL;
        } else {
            str4 = null;
        }
        kiwiFoldExtendEvent.LJLI(str4);
        if (kiwiState != null) {
            str5 = kiwiState.LIZIZ;
        } else {
            str5 = null;
        }
        kiwiFoldExtendEvent.LJJZ(str5);
        kiwiFoldExtendEvent.LJJLIIJ(0);
        if (kiwiState != null) {
            str7 = kiwiState.LJI;
        }
        kiwiFoldExtendEvent.LJJIJIIJI(str7);
        kiwiFoldExtendEvent.LJLLI("0");
        if (kiwiState == null || (str6 = kiwiState.LJII) == null) {
            str6 = "kiwi_card";
        }
        kiwiFoldExtendEvent.LJZ(str6);
        kiwiFoldExtendEvent.LJJI("is_auto", isAuto.getValue());
        kiwiFoldExtendEvent.LJJI("act_direction", direction.getValue());
        kiwiFoldExtendEvent.post();
    }

    public final void onTouchEvent(MotionEvent motionEvent, boolean z) {
        LastTouch lastTouch;
        LastTouch lastTouch2;
        if (motionEvent != null) {
            Integer numValueOf = Integer.valueOf(motionEvent.getActionMasked());
            boolean z2 = true;
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    if (z) {
                        if (this.LIZLLL != 3) {
                            z2 = false;
                        }
                        this.LJFF = z2;
                        lastTouch2 = LastTouch.DOWN_HIT;
                    } else {
                        lastTouch2 = LastTouch.DOWN_MISS;
                    }
                    this.LIZIZ = lastTouch2;
                    this.LIZJ = this.LIZLLL;
                    return;
                }
                if (numValueOf.intValue() != 1) {
                    return;
                }
                if (this.LIZIZ == LastTouch.DOWN_MISS && LIZIZ(this.LIZLLL)) {
                    this.LIZIZ = LastTouch.None;
                    int i = this.LIZJ;
                    int i2 = this.LIZLLL;
                    if (i != i2) {
                        onMobScrollEvent(MobAuto.MANUAL, LIZ(i, i2));
                    }
                } else if (this.LIZIZ == LastTouch.DOWN_HIT && LIZIZ(this.LIZLLL)) {
                    this.LIZIZ = LastTouch.None;
                    if (!this.LJFF) {
                        onMobScrollEvent(MobAuto.MANUAL, LIZ(this.LIZJ, this.LIZLLL));
                    }
                }
                if (this.LIZIZ == LastTouch.DOWN_HIT) {
                    lastTouch = LastTouch.UP_HIT;
                } else {
                    lastTouch = LastTouch.UP_MISS;
                }
                this.LIZIZ = lastTouch;
            }
        }
    }
}
