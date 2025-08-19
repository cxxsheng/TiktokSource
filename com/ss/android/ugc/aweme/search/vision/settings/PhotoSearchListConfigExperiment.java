package com.ss.android.ugc.aweme.search.vision.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("ec_image_search_srp_opt_config_android")
/* loaded from: classes20.dex */
public final class PhotoSearchListConfigExperiment {
    public static final PhotoSearchListConfigExperiment LIZ = new PhotoSearchListConfigExperiment();

    @Group(isDefault = true, value = "黑名单")
    public static final String[] LIZIZ = {"short_video_comment_top_bar", "shop_photo_search"};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(892));
}
