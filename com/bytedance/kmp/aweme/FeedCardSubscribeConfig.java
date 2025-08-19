package com.bytedance.kmp.aweme;

import X.C0EM3;
import X.C0EO0;
import X.C0EO1;
import X.C365910EGc;
import X.C367960ENz;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedCardSubscribeConfig {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, null, new ArrayListSerializer(C0EM3.LIZ), new ArrayListSerializer(C365910EGc.LIZ), new ArrayListSerializer(C0EO1.LIZ), new ArrayListSerializer(C367960ENz.LIZ)};
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final List<FeedCardSubscribePopupConfig> LIZLLL;
    public final List<FeedCardSubscribeCancelConfig> LJ;
    public final List<FeedCardSubscribeButtonConfig> LJFF;
    public final List<FeedCardSubscribeCardTypeConfig> LJI;

    public static final class Companion {
        public final KSerializer<FeedCardSubscribeConfig> serializer() {
            return C0EO0.LIZ;
        }
    }

    public FeedCardSubscribeConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public FeedCardSubscribeConfig(int i, Boolean bool, Boolean bool2, Boolean bool3, List list, List list2, List list3, List list4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EO0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool3;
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
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list4;
        }
    }
}
