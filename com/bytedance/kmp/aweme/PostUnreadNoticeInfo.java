package com.bytedance.kmp.aweme;

import X.C364360EAd;
import X.C365070ECw;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PostUnreadNoticeInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF;
    public final String LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final List<UnreadUserInfo> LIZLLL;
    public final List<UnreadUserInfo> LJ;

    public static final class Companion {
        public final KSerializer<PostUnreadNoticeInfo> serializer() {
            return C364360EAd.LIZ;
        }
    }

    public PostUnreadNoticeInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    static {
        C365070ECw c365070ECw = C365070ECw.LIZ;
        LJFF = new KSerializer[]{null, null, null, new ArrayListSerializer(c365070ECw), new ArrayListSerializer(c365070ECw)};
    }

    public PostUnreadNoticeInfo(int i, String str, Long l, Long l2, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364360EAd.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list2;
        }
    }
}
