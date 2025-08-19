package com.ss.android.ugc.aweme.shortvideo.chapter;

import com.ss.android.ugc.aweme.services.chapter.IChapterService;

/* loaded from: classes10.dex */
public final class ChapterServiceImpl implements IChapterService {
    public static volatile ChapterServiceImpl LIZ;

    public static ChapterServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ChapterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ChapterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e2  */
    @Override // com.ss.android.ugc.aweme.services.chapter.IChapterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> getPublishMobMap(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r13) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.chapter.ChapterServiceImpl.getPublishMobMap(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext):java.util.Map");
    }
}
