package com.ss.android.ugc.aweme.listen.v2.player;

import X.C20140813kZ;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayingItemInfo {
    public final C20140813kZ LIZ;
    public final PlayMethod LIZIZ;
    public final UpdateReason LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayingItemInfo) {
            return CheckNpe.checkEqual(((PlayingItemInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayingItemInfo:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes22.dex */
    public static final class UpdateReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateReason[] $VALUES;
        public static final UpdateReason COMPILATION_CHANGED;
        public static final UpdateReason INIT;
        public static final UpdateReason NORMAL_CHANGED;
        public static final UpdateReason RESTORE;

        public static EnumEntries<UpdateReason> getEntries() {
            return $ENTRIES;
        }

        public static UpdateReason[] values() {
            return (UpdateReason[]) $VALUES.clone();
        }

        static {
            UpdateReason updateReason = new UpdateReason("INIT", 0);
            INIT = updateReason;
            UpdateReason updateReason2 = new UpdateReason("NORMAL_CHANGED", 1);
            NORMAL_CHANGED = updateReason2;
            UpdateReason updateReason3 = new UpdateReason("COMPILATION_CHANGED", 2);
            COMPILATION_CHANGED = updateReason3;
            UpdateReason updateReason4 = new UpdateReason("RESTORE", 3);
            RESTORE = updateReason4;
            UpdateReason[] updateReasonArr = {updateReason, updateReason2, updateReason3, updateReason4};
            $VALUES = updateReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateReasonArr);
        }

        public static UpdateReason valueOf(String str) {
            return (UpdateReason) Enum.valueOf(UpdateReason.class, str);
        }

        public UpdateReason(String str, int i) {
        }
    }

    public PlayingItemInfo(C20140813kZ item, PlayMethod playMethod, UpdateReason updateReason) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(playMethod, "playMethod");
        Intrinsics.checkNotNullParameter(updateReason, "updateReason");
        this.LIZ = item;
        this.LIZIZ = playMethod;
        this.LIZJ = updateReason;
    }
}
