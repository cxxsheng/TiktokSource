package com.ss.android.ugc.aweme.poi.ugc.component.feed_photos;

import com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class PoiRateFeedPhotosModuleProvider implements IPhotoLeftGenericRootUIModuleExtension {
    public static volatile PoiRateFeedPhotosModuleProvider LIZ;

    public static PoiRateFeedPhotosModuleProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (PoiRateFeedPhotosModuleProvider.class) {
                if (LIZ == null) {
                    LIZ = new PoiRateFeedPhotosModuleProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension
    public final List<QUIModule> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PoiRateScoreFeedPhotosModule());
        return arrayList;
    }
}
