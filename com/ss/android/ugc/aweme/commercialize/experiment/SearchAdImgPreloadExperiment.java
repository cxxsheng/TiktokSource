package com.ss.android.ugc.aweme.commercialize.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_ad_image_preload_android")
/* loaded from: classes15.dex */
public final class SearchAdImgPreloadExperiment {

    @Group(isDefault = true, value = "默认配置，不预加载")
    public static final SearchAdImgPreloadConfig LIZ = new SearchAdImgPreloadConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(43));
}
