package com.bytedance.kmp.aweme;

import X.C0E9I;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FriendWatchExtraInfo {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final FriendWatchExtraInfoFriendWatchExtraInfoDiggList LIZIZ;
    public final FriendWatchExtraInfoFriendWatchExtraInfoMention LIZJ;
    public final FriendWatchExtraInfoFriendWatchExtraInfoMsg LIZLLL;
    public final String LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<FriendWatchExtraInfo> serializer() {
            return C0E9I.LIZ;
        }
    }

    public FriendWatchExtraInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public FriendWatchExtraInfo(int i, Integer num, FriendWatchExtraInfoFriendWatchExtraInfoDiggList friendWatchExtraInfoFriendWatchExtraInfoDiggList, FriendWatchExtraInfoFriendWatchExtraInfoMention friendWatchExtraInfoFriendWatchExtraInfoMention, FriendWatchExtraInfoFriendWatchExtraInfoMsg friendWatchExtraInfoFriendWatchExtraInfoMsg, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9I.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = friendWatchExtraInfoFriendWatchExtraInfoDiggList;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = friendWatchExtraInfoFriendWatchExtraInfoMention;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = friendWatchExtraInfoFriendWatchExtraInfoMsg;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
    }
}
