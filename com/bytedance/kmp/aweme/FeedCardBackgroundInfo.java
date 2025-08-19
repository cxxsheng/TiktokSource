package com.bytedance.kmp.aweme;

import X.C367500EMf;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class FeedCardBackgroundInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final Boolean LIZ;
    public final String LIZIZ;
    public final FeedCardBackgroundVideoInfo LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<String> LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<FeedCardBackgroundInfo> serializer() {
            return C367500EMf.LIZ;
        }
    }

    public FeedCardBackgroundInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public FeedCardBackgroundInfo(int i, Boolean bool, String str, FeedCardBackgroundVideoInfo feedCardBackgroundVideoInfo, String str2, String str3, List list, String str4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367500EMf.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = feedCardBackgroundVideoInfo;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str4;
        }
    }
}
