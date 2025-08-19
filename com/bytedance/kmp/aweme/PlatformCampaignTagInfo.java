package com.bytedance.kmp.aweme;

import X.C0EOY;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PlatformCampaignTagInfo {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Integer LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public static final class Companion {
        public final KSerializer<PlatformCampaignTagInfo> serializer() {
            return C0EOY.LIZ;
        }
    }

    public PlatformCampaignTagInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }

    public PlatformCampaignTagInfo(int i, String str, String str2, Long l, Long l2, Long l3, Long l4, Integer num, String str3, String str4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EOY.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str5;
        }
    }
}
