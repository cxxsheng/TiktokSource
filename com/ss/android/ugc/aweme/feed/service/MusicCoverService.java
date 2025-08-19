package com.ss.android.ugc.aweme.feed.service;

/* loaded from: classes22.dex */
public final class MusicCoverService implements IMusicCoverService {
    public static volatile MusicCoverService LIZ;

    public static MusicCoverService LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicCoverService.class) {
                if (LIZ == null) {
                    LIZ = new MusicCoverService();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x013a  */
    @Override // com.ss.android.ugc.aweme.feed.service.IMusicCoverService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(androidx.fragment.app.FragmentActivity r10, com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.service.MusicCoverService.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
