package com.ss.android.ugc.aweme.feed.ui.seekbar.exp;

import X.C1399550mPm;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("seek_bar_tracking_play_progress")
/* loaded from: classes24.dex */
public final class SeekBarTrackingPlayProgressAb {

    @Group(isDefault = true, value = "线上对照")
    public static final C1399550mPm LIZ = new Object() { // from class: X.0mPm

        @SerializedName("enable")
        public final boolean LIZ;

        @SerializedName("distance")
        public final int LIZIZ = 10;

        @SerializedName("min_duration")
        public final int LIZJ = 60;

        public final int LIZ() {
            return this.LIZIZ;
        }

        public final boolean LIZIZ() {
            return this.LIZ;
        }

        public final int LIZJ() {
            return this.LIZJ;
        }
    };
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final int LIZLLL;
    public static final int LJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mPm] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(305));
        LIZIZ = lazy;
        LIZJ = ((C1399550mPm) lazy.getValue()).LIZIZ();
        LIZLLL = ((C1399550mPm) lazy.getValue()).LIZ();
        LJ = ((C1399550mPm) lazy.getValue()).LIZJ() * 1000;
    }
}
