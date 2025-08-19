package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.ranges.RangesKt___RangesKt;

@SettingsKey("AWEAlbumNewVideoPlayFinishThreshold")
/* loaded from: classes28.dex */
public final class PhotoPlayFinishThreshold {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(37));

    public static int LIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        int size;
        if (aweme == null || (list = aweme.images) == null || (size = list.size()) < 1) {
            return -1;
        }
        return RangesKt___RangesKt.coerceIn((int) Math.ceil(size * ((Number) LIZ.getValue()).floatValue()), 1, size) - 1;
    }
}
