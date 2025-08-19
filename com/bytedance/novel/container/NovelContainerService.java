package com.bytedance.novel.container;

import com.bytedance.novel.open_novel_api.container.INovelContainerService;

/* loaded from: classes26.dex */
public final class NovelContainerService implements INovelContainerService {
    public static volatile NovelContainerService LIZ;

    public static NovelContainerService LIZ() {
        if (LIZ == null) {
            synchronized (NovelContainerService.class) {
                if (LIZ == null) {
                    LIZ = new NovelContainerService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.novel.open_novel_api.container.INovelContainerService
    public final Class getContainer() {
        return NovelContainerActivity.class;
    }
}
