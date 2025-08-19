package com.bytedance.novel.container;

import android.app.Activity;
import com.bytedance.ies.bullet.service.base.IPageConfig;
import com.bytedance.novel.open_novel_api.container.INovelContainerService;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes26.dex */
public final class PageConfig implements IPageConfig {
    @Override // com.bytedance.ies.bullet.service.base.IPageConfig
    public final Class<? extends Activity> getActivityClazz() {
        INovelContainerService iNovelContainerServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelContainerService.class, false);
        if (serviceFromMap != null) {
            iNovelContainerServiceLIZ = (INovelContainerService) serviceFromMap;
        } else {
            iNovelContainerServiceLIZ = NovelContainerService.LIZ();
        }
        return iNovelContainerServiceLIZ.getContainer();
    }
}
