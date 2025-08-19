package com.bytedance.bdp.app.miniapp.reader.domain.model.raw;

import X.C2222881BsZ;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class Chapter {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C2222881BsZ LIZLLL;
    public final LockState LJ;
    public final int LJFF;
    public final String LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;

    public enum LockState {
        UNLOCKED,
        LOCKED,
        UNKNOWN,
        FREE_WORDS_LOCK
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), this.LJI, Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Chapter) {
            return CheckNpe.checkEqual(((Chapter) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Chapter:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public Chapter(String chapterId, String title, String content, C2222881BsZ meta, LockState unlocked, int i, String coverImgUrl, int i2, int i3, String endingText) {
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(unlocked, "unlocked");
        Intrinsics.checkNotNullParameter(coverImgUrl, "coverImgUrl");
        Intrinsics.checkNotNullParameter(endingText, "endingText");
        this.LIZ = chapterId;
        this.LIZIZ = title;
        this.LIZJ = content;
        this.LIZLLL = meta;
        this.LJ = unlocked;
        this.LJFF = i;
        this.LJI = coverImgUrl;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = endingText;
        this.LJIIJ = (i + title.length()) - 1;
    }
}
