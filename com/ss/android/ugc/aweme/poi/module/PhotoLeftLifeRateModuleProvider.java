package com.ss.android.ugc.aweme.poi.module;

import com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes12.dex */
public final class PhotoLeftLifeRateModuleProvider implements IPhotoLeftGenericRootUIModuleExtension {
    public static volatile PhotoLeftLifeRateModuleProvider LIZ;

    public static PhotoLeftLifeRateModuleProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (PhotoLeftLifeRateModuleProvider.class) {
                if (LIZ == null) {
                    LIZ = new PhotoLeftLifeRateModuleProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension
    public final List<QUIModule> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new PhotoLeftLifeRateModule());
    }
}
