package com.ss.android.ugc.aweme.services;

import X.C2268221DjV;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.services.composer.publish.IPublishFileDirService;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PublishFileDirServiceImpl implements IPublishFileDirService {
    public static volatile PublishFileDirServiceImpl singletonServiceImplInstanceOfSPI;

    public static PublishFileDirServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (PublishFileDirServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new PublishFileDirServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IPublishFileDirService createIPublishFileDirServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishFileDirService.class, z);
        if (serviceFromMap != null) {
            return (IPublishFileDirService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.publish.IPublishFileDirService
    public File getPublishFileDirPathWithCover(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return C2268221DjV.LIZ().LJJIIJ().getPublishFileDirPathWithCover(creationId);
    }
}
