package com.bytedance.android.livesdkapi.announcement;

import X.AnonymousClass1890;
import android.content.Context;

/* loaded from: classes39.dex */
public class OpenAnnounceBaseConfig {
    public static final Companion LIZLLL = new Companion();
    public static final int LJ = -1;
    public static final int LJFF = 1;
    public static final int LJI = 2;
    public static final int LJII = 4;
    public static final int LJIIIIZZ = 5;
    public static final int LJIIIZ = 6;
    public static final int LJIIJ = 7;
    public static final int LJIIJJI = 8;
    public static final int LJIIL = 9;
    public static final int LJIILIIL = 10;
    public static final int LJIILJJIL = 11;
    public static final int LJIILL = 12;
    public static final int LJIILLIIL = 13;
    public static final int LJIIZILJ = 14;
    public static final int LJIJ = 16;
    public final Context LIZ;
    public final int LIZIZ;
    public final AnonymousClass1890 LIZJ;

    public static final class Companion {
        public final int getError() {
            return OpenAnnounceBaseConfig.LJ;
        }

        public final int getFeCenterGrow() {
            return OpenAnnounceBaseConfig.LJIIJJI;
        }

        public final int getFeTrendAnnounceList() {
            return OpenAnnounceBaseConfig.LJIIIZ;
        }

        public final int getFeTrendDetail() {
            return OpenAnnounceBaseConfig.LJIIJ;
        }

        public final int getFeTrendHomePage() {
            return OpenAnnounceBaseConfig.LJIIIIZZ;
        }

        public final int getLiveMore() {
            return OpenAnnounceBaseConfig.LJFF;
        }

        public final int getLiveStartPage() {
            return 0;
        }

        public final int getLiveSticker() {
            return OpenAnnounceBaseConfig.LJI;
        }
    }

    public final AnonymousClass1890 getCallback() {
        return this.LIZJ;
    }

    public final Context getContext() {
        return this.LIZ;
    }

    public final int getEnterFromType() {
        return this.LIZIZ;
    }

    public OpenAnnounceBaseConfig(Context context, int i, AnonymousClass1890 anonymousClass1890) {
        this.LIZ = context;
        this.LIZIZ = i;
        this.LIZJ = anonymousClass1890;
    }
}
