package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.ProviderDataChannel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotoLaunchUnconsumedCache;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("restore_choose_first_feed_download_photo_count")
/* loaded from: classes21.dex */
public final class RestoreChooseFirstFeedDownloadPhotoCnt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(886));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(887));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static void LIZIZ(Aweme aweme, String tag) {
        int iCoerceAtMost;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (aweme == null) {
            return;
        }
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            iCoerceAtMost = list.size();
        } else {
            iCoerceAtMost = 0;
        }
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() != 0) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(((Number) lazy.getValue()).intValue(), iCoerceAtMost);
        }
        if (ABPhotoLaunchUnconsumedCache.LIZ().getEnable()) {
            PhotosService.LIZIZ.LJJIFFI(aweme, ProviderDataChannel.UNCONSUMED_DATA.getType());
        }
        PhotosService.LIZIZ.LJIILJJIL(0, iCoerceAtMost, aweme, AppContextManager.INSTANCE.getApplicationContext());
    }
}
