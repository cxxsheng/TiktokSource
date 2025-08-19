package com.ss.android.ugc.aweme.mix.track_extension;

import X.C787702vg;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;

/* loaded from: classes28.dex */
public final class CompilationRecTrackNodeExtension implements TrackNodeExtension {
    public static volatile CompilationRecTrackNodeExtension a;

    public static CompilationRecTrackNodeExtension LJJIIJ() {
        if (a == null) {
            synchronized (CompilationRecTrackNodeExtension.class) {
                if (a == null) {
                    a = new CompilationRecTrackNodeExtension();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0197 A[PHI: r1
      0x0197: PHI (r1v16 com.ss.android.ugc.aweme.mix.model.MixVideoParam) = (r1v9 com.ss.android.ugc.aweme.mix.model.MixVideoParam), (r1v23 com.ss.android.ugc.aweme.mix.model.MixVideoParam) binds: [B:85:0x0195, B:72:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C03B7 r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r20) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.track_extension.CompilationRecTrackNodeExtension.LJIILL(X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
