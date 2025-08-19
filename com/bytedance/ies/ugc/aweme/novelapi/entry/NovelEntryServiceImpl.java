package com.bytedance.ies.ugc.aweme.novelapi.entry;

/* loaded from: classes33.dex */
public final class NovelEntryServiceImpl implements INovelEntryService {
    public static volatile NovelEntryServiceImpl LIZ;

    public static NovelEntryServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (NovelEntryServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NovelEntryServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.entry.INovelEntryService
    public final NovelProfileCardEntryService LIZ() {
        return NovelProfileCardEntryService.a.getValue();
    }
}
