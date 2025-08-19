package com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule;

import com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class PoiCardFeedPhotosModuleProvider implements IPhotoLeftGenericRootUIModuleExtension {
    public static volatile PoiCardFeedPhotosModuleProvider LIZ;

    public static PoiCardFeedPhotosModuleProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (PoiCardFeedPhotosModuleProvider.class) {
                if (LIZ == null) {
                    LIZ = new PoiCardFeedPhotosModuleProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension
    public final List<QUIModule> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PoiCardFeedPhotosModule());
        return arrayList;
    }
}
