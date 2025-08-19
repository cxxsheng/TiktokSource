package com.bytedance.ies.ugc.aweme.novelapi;

import android.app.Application;
import com.bytedance.novel.container.NovelContainerGlobalConfig;
import com.bytedance.novel.open_novel_api.container.INovelContainerGlobalConfig;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NovelBulletProxy {
    public static final NovelBulletProxy INSTANCE = new NovelBulletProxy();
    public static volatile boolean LIZ;

    public final synchronized void init(Application application) {
        INovelContainerGlobalConfig iNovelContainerGlobalConfigLIZIZ;
        Intrinsics.checkNotNullParameter(application, "application");
        if (!LIZ) {
            LIZ = true;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelContainerGlobalConfig.class, false);
            if (serviceFromMap != null) {
                iNovelContainerGlobalConfigLIZIZ = (INovelContainerGlobalConfig) serviceFromMap;
            } else {
                iNovelContainerGlobalConfigLIZIZ = NovelContainerGlobalConfig.LIZIZ();
            }
            iNovelContainerGlobalConfigLIZIZ.LIZ(application);
        }
    }
}
