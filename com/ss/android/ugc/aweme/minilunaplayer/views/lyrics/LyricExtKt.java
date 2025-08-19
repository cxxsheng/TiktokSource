package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics;

import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackLyric;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LyricExtKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(405));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(406));

    public static final boolean LJ(Track track) {
        Intrinsics.checkNotNullParameter(track, "<this>");
        TrackLyric trackLyric = track.getTrackLyric();
        if (trackLyric != null && trackLyric.getLyric() != null) {
            return false;
        }
        return true;
    }

    public static final LyricsStatus LIZIZ(TrackPlayable trackPlayable) {
        boolean z;
        String lyric;
        Intrinsics.checkNotNullParameter(trackPlayable, "<this>");
        Track track = trackPlayable.getTrack();
        Intrinsics.checkNotNullParameter(track, "<this>");
        boolean zIsInstrumental = track.isInstrumental();
        TrackLyric trackLyric = track.getTrackLyric();
        if (trackLyric != null && (lyric = trackLyric.getLyric()) != null && lyric.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        if (LJ(track)) {
            return LyricsStatus.LOADING;
        }
        if (z2) {
            return LyricsStatus.HAS_LYRICS;
        }
        if (zIsInstrumental) {
            return LyricsStatus.INSTRUMENTAL;
        }
        return LyricsStatus.NO_LYRICS;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa A[PHI: r0
      0x00fa: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v11 java.lang.String) binds: [B:45:0x00f6, B:8:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence> LIZ(com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable r16, X.C2198221Att r17) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricExtKt.LIZ(com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable, X.1Att):java.util.List");
    }

    public static final Sentence LIZJ(long j, long j2, String str) {
        if (str != null && str.length() != 0) {
            return new Sentence(j, null, j2, str);
        }
        return null;
    }

    public static final Integer LIZLLL(Sentence sentence, int i, long j) {
        Intrinsics.checkNotNullParameter(sentence, "<this>");
        if (i < 0) {
            return null;
        }
        long j2 = sentence.b;
        long j3 = sentence.c;
        if (j < j2) {
            if (i != 0) {
                i--;
            }
            return Integer.valueOf(i);
        }
        if (j >= j3) {
            return null;
        }
        return Integer.valueOf(i);
    }
}
