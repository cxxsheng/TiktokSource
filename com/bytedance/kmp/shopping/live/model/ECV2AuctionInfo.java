package com.bytedance.kmp.shopping.live.model;

import X.C0EM8;
import X.C367830ENm;
import X.C367880ENr;
import X.C367930ENw;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ECV2AuctionInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, null, null, null, null, new ArrayListSerializer(C367880ENr.LIZ), null, null, null, null};
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final ECV2AuctionUserInfo LJ;
    public final List<ECV2AuctionIncrPrice> LJFF;
    public final String LJI;
    public final long LJII;
    public final int LJIIIIZZ;
    public final long LJIIIZ;

    @Serializable
    public static final class ECV2AuctionImg {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(StringSerializer.INSTANCE), null, null};
        public final List<String> LIZ;
        public final int LIZIZ;
        public final int LIZJ;

        public static final class Companion {
            public final KSerializer<ECV2AuctionImg> serializer() {
                return C0EM8.LIZ;
            }
        }

        public ECV2AuctionImg() {
        }

        public ECV2AuctionImg(int i, List list, int i2, int i3) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C0EM8.LIZIZ);
            }
            this.LIZ = (i & 1) == 0 ? null : list;
            if ((i & 2) == 0) {
                this.LIZIZ = 0;
            } else {
                this.LIZIZ = i2;
            }
            if ((i & 4) == 0) {
                this.LIZJ = 0;
            } else {
                this.LIZJ = i3;
            }
        }
    }

    @Serializable
    public static final class ECV2AuctionIncrPrice {
        public static final Companion Companion = new Companion();
        public final long LIZ;
        public final long LIZIZ;

        public static final class Companion {
            public final KSerializer<ECV2AuctionIncrPrice> serializer() {
                return C367880ENr.LIZ;
            }
        }

        public ECV2AuctionIncrPrice() {
        }

        public ECV2AuctionIncrPrice(int i, long j, long j2) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C367880ENr.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = 0L;
            } else {
                this.LIZ = j;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = 0L;
            } else {
                this.LIZIZ = j2;
            }
        }
    }

    @Serializable
    public static final class ECV2AuctionUserInfo {
        public static final Companion Companion = new Companion();
        public final ECV2AuctionImg LIZ;
        public final String LIZIZ;
        public final long LIZJ;

        public static final class Companion {
            public final KSerializer<ECV2AuctionUserInfo> serializer() {
                return C367830ENm.LIZ;
            }
        }

        public ECV2AuctionUserInfo() {
        }

        public ECV2AuctionUserInfo(int i, ECV2AuctionImg eCV2AuctionImg, String str, long j) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C367830ENm.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = null;
            } else {
                this.LIZ = eCV2AuctionImg;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = null;
            } else {
                this.LIZIZ = str;
            }
            if ((i & 4) == 0) {
                this.LIZJ = 0L;
            } else {
                this.LIZJ = j;
            }
        }
    }

    public static final class Companion {
        public final KSerializer<ECV2AuctionInfo> serializer() {
            return C367930ENw.LIZ;
        }
    }

    public ECV2AuctionInfo() {
    }

    public ECV2AuctionInfo(int i, long j, String str, int i2, String str2, ECV2AuctionUserInfo eCV2AuctionUserInfo, List list, String str3, long j2, int i3, long j3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367930ENw.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0L;
        } else {
            this.LIZ = j;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0;
        } else {
            this.LIZJ = i2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = eCV2AuctionUserInfo;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = 0L;
        } else {
            this.LJII = j2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = 0;
        } else {
            this.LJIIIIZZ = i3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = 0L;
        } else {
            this.LJIIIZ = j3;
        }
    }
}
