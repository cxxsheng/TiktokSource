package com.bytedance.kmp.aweme;

import X.C367000EKh;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchLifeBanner {
    public static final Companion Companion = new Companion();
    public final SearchLifeActivity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final SearchLifeBannerButton LJ;
    public final SearchLifePopup LJFF;
    public final String LJI;
    public final SearchLifeReward LJII;

    public static final class Companion {
        public final KSerializer<SearchLifeBanner> serializer() {
            return C367000EKh.LIZ;
        }
    }

    public SearchLifeBanner() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public SearchLifeBanner(int i, SearchLifeActivity searchLifeActivity, String str, String str2, String str3, SearchLifeBannerButton searchLifeBannerButton, SearchLifePopup searchLifePopup, String str4, SearchLifeReward searchLifeReward) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367000EKh.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = searchLifeActivity;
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
            this.LJ = searchLifeBannerButton;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = searchLifePopup;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = searchLifeReward;
        }
    }
}
