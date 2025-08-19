package com.bytedance.kmp.aweme;

import X.C0E9H;
import X.C0EA3;
import X.C2394311IhO;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class FriendInteractionInfoStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(C0EA3.LIZ), new ArrayListSerializer(C2394311IhO.LIZ), null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final List<FriendInteractionDiggStructV2> LIZ;
    public final List<CommonCommentStructV2> LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final Long LJ;
    public final List<String> LJFF;
    public final Integer LJI;

    public static final class Companion {
        public final KSerializer<FriendInteractionInfoStructV2> serializer() {
            return C0E9H.LIZ;
        }
    }

    public FriendInteractionInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public FriendInteractionInfoStructV2(int i, List list, List list2, Boolean bool, Boolean bool2, Long l, List list3, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9H.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num;
        }
    }
}
