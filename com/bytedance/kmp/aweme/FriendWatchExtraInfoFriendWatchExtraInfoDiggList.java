package com.bytedance.kmp.aweme;

import X.C365380EEb;
import X.C958010avc;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FriendWatchExtraInfoFriendWatchExtraInfoDiggList {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, null, new ArrayListSerializer(C958010avc.LIZ)};
    public final Long LIZ;
    public final Long LIZIZ;
    public final Boolean LIZJ;
    public final List<UserStructV2> LIZLLL;

    public static final class Companion {
        public final KSerializer<FriendWatchExtraInfoFriendWatchExtraInfoDiggList> serializer() {
            return C365380EEb.LIZ;
        }
    }

    public FriendWatchExtraInfoFriendWatchExtraInfoDiggList() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public FriendWatchExtraInfoFriendWatchExtraInfoDiggList(int i, Long l, Long l2, Boolean bool, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365380EEb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
    }
}
