package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_dual_album_slides_detail_config")
/* loaded from: classes28.dex */
public final class SlidesDualAlbumDetailConfig {
    public static boolean LIZ = true;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final List<String> LJI;

    public static final class DualConfig {

        @SerializedName("search_dual_album_dc_loop")
        public final Integer autoLoop;

        @SerializedName("search_dual_album_dc_sound")
        public final Integer autoSound;

        @SerializedName("search_dual_album_dc_sound_follow_previous_state")
        public final int followStatus;

        @SerializedName("search_dual_album_dc_loop_sync_with_sound")
        public final int loopWithSound;

        @SerializedName("search_dual_album_trigger")
        public final int trigger;

        public final DualConfig copy(int i, Integer num, Integer num2, int i2, int i3) {
            return new DualConfig(i, num, num2, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DualConfig)) {
                return false;
            }
            DualConfig dualConfig = (DualConfig) obj;
            return this.trigger == dualConfig.trigger && Intrinsics.areEqual(this.autoLoop, dualConfig.autoLoop) && Intrinsics.areEqual(this.autoSound, dualConfig.autoSound) && this.followStatus == dualConfig.followStatus && this.loopWithSound == dualConfig.loopWithSound;
        }

        public int hashCode() {
            int i = this.trigger * 31;
            Integer num = this.autoLoop;
            int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.autoSound;
            return ((((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + this.followStatus) * 31) + this.loopWithSound;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DualConfig(trigger=");
            sb.append(this.trigger);
            sb.append(", autoLoop=");
            sb.append(this.autoLoop);
            sb.append(", autoSound=");
            sb.append(this.autoSound);
            sb.append(", followStatus=");
            sb.append(this.followStatus);
            sb.append(", loopWithSound=");
            sb.append(this.loopWithSound);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getAutoLoop() {
            return this.autoLoop;
        }

        public final Integer getAutoSound() {
            return this.autoSound;
        }

        public final int getFollowStatus() {
            return this.followStatus;
        }

        public final int getLoopWithSound() {
            return this.loopWithSound;
        }

        public final int getTrigger() {
            return this.trigger;
        }

        public DualConfig() {
            this(0, 1, 1, 0, 1);
        }

        public DualConfig(int i, Integer num, Integer num2, int i2, int i3) {
            this.trigger = i;
            this.autoLoop = num;
            this.autoSound = num2;
            this.followStatus = i2;
            this.loopWithSound = i3;
        }
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        DualConfig dualConfig = new DualConfig(0, 1, 1, 0, 1);
        DualConfig dualConfig2 = (DualConfig) ABManager.getInstance().getValueSafely(true, "search_dual_album_slides_detail_config", 31744, DualConfig.class, dualConfig);
        if (dualConfig2 != null) {
            dualConfig = dualConfig2;
        }
        if (dualConfig.getTrigger() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        Integer autoLoop = dualConfig.getAutoLoop();
        if (autoLoop != null && autoLoop.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        Integer autoSound = dualConfig.getAutoSound();
        if (autoSound != null && autoSound.intValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (dualConfig.getFollowStatus() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJ = z4;
        if (dualConfig.getLoopWithSound() != 1) {
            z5 = false;
        }
        LJFF = z5;
        LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"general_search_scan", "search_question_scan"});
    }
}
