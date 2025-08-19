package com.bytedance.kmp.aweme;

import X.C0EL0;
import X.C0ENX;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchAnchorTrack {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL;
    public final List<SearchAnchorTrackItem> LIZ;
    public final List<SearchAnchorTrackItem> LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<SearchAnchorTrack> serializer() {
            return C0ENX.LIZ;
        }
    }

    public SearchAnchorTrack() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    static {
        C0EL0 c0el0 = C0EL0.LIZ;
        LIZLLL = new KSerializer[]{new ArrayListSerializer(c0el0), new ArrayListSerializer(c0el0), null};
    }

    public SearchAnchorTrack(int i, List list, List list2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ENX.LIZIZ);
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
            this.LIZJ = str;
        }
    }
}
