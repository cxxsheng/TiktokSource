package com.bytedance.kmp.aweme;

import X.C364210E9o;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SicilyCarouselBarInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final MainContentStructV2 LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final HeadIconStructV2 LJFF;

    public static final class Companion {
        public final KSerializer<SicilyCarouselBarInfoStructV2> serializer() {
            return C364210E9o.LIZ;
        }
    }

    public SicilyCarouselBarInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public SicilyCarouselBarInfoStructV2(int i, String str, String str2, MainContentStructV2 mainContentStructV2, String str3, String str4, HeadIconStructV2 headIconStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364210E9o.LIZIZ);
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
            this.LIZJ = mainContentStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = headIconStructV2;
        }
    }
}
