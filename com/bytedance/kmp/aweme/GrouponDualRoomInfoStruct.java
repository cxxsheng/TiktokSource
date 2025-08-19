package com.bytedance.kmp.aweme;

import X.C0E8Q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GrouponDualRoomInfoStruct {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final NearbyFeedDualAnchorInfoStruct LIZIZ;
    public final GrouponSubTitleInfoStruct LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final GrouponDualRoomProductStruct LJFF;
    public final Integer LJI;
    public final Integer LJII;

    public static final class Companion {
        public final KSerializer<GrouponDualRoomInfoStruct> serializer() {
            return C0E8Q.LIZ;
        }
    }

    public GrouponDualRoomInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public GrouponDualRoomInfoStruct(int i, Boolean bool, NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct, GrouponSubTitleInfoStruct grouponSubTitleInfoStruct, String str, Integer num, GrouponDualRoomProductStruct grouponDualRoomProductStruct, Integer num2, Integer num3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E8Q.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = nearbyFeedDualAnchorInfoStruct;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = grouponSubTitleInfoStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = grouponDualRoomProductStruct;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num3;
        }
    }
}
