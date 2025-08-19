package com.bytedance.kmp.live.bean;

import X.C384720Evz;
import com.bytedance.kmp.live.bean.base.StreamUrl;
import com.bytedance.kmp.live.bean.feed.RoomFeedData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Room {
    public static final Companion Companion = new Companion();
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final UrlModel LJ;
    public final long LJFF;
    public final String LJI;
    public final User LJII;
    public final LabelInfo LJIIIIZZ;
    public final LabelInfo LJIIIZ;
    public final RoomStats LJIIJ;
    public final StreamUrl LJIIJJI;
    public final EpisodeExtraInfo LJIIL;
    public final long LJIILIIL;
    public final RoomFeedData LJIILJJIL;
    public final int LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;

    public static final class Companion {
        public final KSerializer<Room> serializer() {
            return C384720Evz.LIZ;
        }
    }

    public Room() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Room(id=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", user_count=");
        sb.append(this.LIZLLL);
        sb.append(", roomCover=");
        sb.append(this.LJ);
        sb.append(", ownerUserId=");
        sb.append(this.LJFF);
        sb.append(", secOwnerUserId=");
        sb.append(this.LJI);
        sb.append(", owner=");
        sb.append(this.LJII);
        sb.append(", dynamicLabel=");
        sb.append(this.LJIIIIZZ);
        sb.append(", episodeExtra=");
        sb.append(this.LJIIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(Room room) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        LabelInfo labelInfo;
        LabelInfo labelInfo2;
        if (room == null || this.LIZ != room.LIZ || this.LIZIZ != room.LIZIZ || !Intrinsics.areEqual(this.LIZJ, room.LIZJ)) {
            return false;
        }
        LabelInfo labelInfo3 = this.LJIIIIZZ;
        Long lValueOf4 = null;
        if (labelInfo3 != null) {
            lValueOf = Long.valueOf(labelInfo3.LIZJ);
        } else {
            lValueOf = null;
        }
        LabelInfo labelInfo4 = room.LJIIIIZZ;
        if (labelInfo4 != null) {
            lValueOf2 = Long.valueOf(labelInfo4.LIZJ);
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return false;
        }
        RoomFeedData roomFeedData = this.LJIILJJIL;
        if (roomFeedData != null && (labelInfo2 = roomFeedData.LIZ) != null) {
            lValueOf3 = Long.valueOf(labelInfo2.LIZJ);
        } else {
            lValueOf3 = null;
        }
        RoomFeedData roomFeedData2 = room.LJIILJJIL;
        if (roomFeedData2 != null && (labelInfo = roomFeedData2.LIZ) != null) {
            lValueOf4 = Long.valueOf(labelInfo.LIZJ);
        }
        if (!Intrinsics.areEqual(lValueOf3, lValueOf4) || this.LJIILL != room.LJIILL || this.LJIILLIIL != room.LJIILLIIL || this.LJIIZILJ != room.LJIIZILJ || this.LJFF != room.LJFF) {
            return false;
        }
        return true;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public Room(int i, long j, int i2, String str, int i3, UrlModel urlModel, long j2, String str2, User user, LabelInfo labelInfo, LabelInfo labelInfo2, RoomStats roomStats, StreamUrl streamUrl, EpisodeExtraInfo episodeExtraInfo, long j3, RoomFeedData roomFeedData, int i4, boolean z, boolean z2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C384720Evz.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0L;
        } else {
            this.LIZ = j;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = urlModel;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0L;
        } else {
            this.LJFF = j2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = user;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = labelInfo;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = labelInfo2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = roomStats;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = streamUrl;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = episodeExtraInfo;
        }
        this.LJIILIIL = (i & 8192) != 0 ? j3 : 0L;
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = roomFeedData;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = 0;
        } else {
            this.LJIILL = i4;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = false;
        } else {
            this.LJIILLIIL = z;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = false;
        } else {
            this.LJIIZILJ = z2;
        }
    }
}
