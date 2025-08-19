package com.bytedance.kmp.aweme;

import X.C367010EKi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ProfileRemind {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final RemindStyle LJ;
    public final RemindStyle LJFF;
    public final Popup LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<ProfileRemind> serializer() {
            return C367010EKi.LIZ;
        }
    }

    public ProfileRemind() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    public ProfileRemind(int i, Integer num, String str, String str2, String str3, RemindStyle remindStyle, RemindStyle remindStyle2, Popup popup, String str4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367010EKi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = remindStyle;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = remindStyle2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = popup;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str5;
        }
    }
}
