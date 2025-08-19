package com.ss.android.ugc.aweme.commerce.sdk.feed.module;

import com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class FeedPhotoModuleProvider implements IPhotoLeftGenericRootUIModuleExtension {
    public static volatile FeedPhotoModuleProvider LIZ;

    public static FeedPhotoModuleProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedPhotoModuleProvider.class) {
                if (LIZ == null) {
                    LIZ = new FeedPhotoModuleProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.ui.IPhotoLeftGenericRootUIModuleExtension
    public final List<QUIModule> LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new PhotoLeftNavModule(), new PhotoLeftProductModule()});
    }
}
