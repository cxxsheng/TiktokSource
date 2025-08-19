package com.bytedance.novel;

import com.bytedance.novel.open_novel_api.service.INovelNotificationService;
import com.bytedance.novel.setting.NovelNotificationConfig;
import com.bytedance.novel.setting.NovelNotificationSetting;

/* loaded from: classes42.dex */
public final class NovelNotificationService implements INovelNotificationService {
    public static volatile NovelNotificationService LIZ;

    public static NovelNotificationService LIZIZ() {
        if (LIZ == null) {
            synchronized (NovelNotificationService.class) {
                if (LIZ == null) {
                    LIZ = new NovelNotificationService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelNotificationService
    public final boolean LIZ() {
        NovelNotificationSetting.LIZ.getClass();
        return ((NovelNotificationConfig) NovelNotificationSetting.LIZJ.getValue()).LIZ();
    }
}
