package com.ss.android.ugc.aweme.dsp.musicforwarding;

import X.C02HA;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TitleAndArtistPart implements C02HA {
    public final String singer;
    public final String title;

    private Object[] getObjects() {
        return new Object[]{this.title, this.singer};
    }

    public final TitleAndArtistPart copy(String title, String singer) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(singer, "singer");
        return new TitleAndArtistPart(title, singer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TitleAndArtistPart) {
            return CheckNpe.checkEqual(((TitleAndArtistPart) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TitleAndArtistPart:%s,%s", getObjects());
    }

    public final String getSinger() {
        return this.singer;
    }

    public final String getTitle() {
        return this.title;
    }

    public TitleAndArtistPart(String title, String singer) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(singer, "singer");
        this.title = title;
        this.singer = singer;
    }
}
