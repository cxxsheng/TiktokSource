package com.ss.android.ugc.aweme.search.vision.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("enable_ecom_photo_search_header_schema")
/* loaded from: classes20.dex */
public final class PhotoSearchHeaderLynxPreloadExperiment {

    @Group(isDefault = true)
    public static final HeaderLynxPreloadConfig LIZ = new HeaderLynxPreloadConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(887));

    public static boolean LIZ(String str) {
        HeaderLynxPreloadConfig headerLynxPreloadConfig;
        List<String> entrance;
        if (str == null || (headerLynxPreloadConfig = (HeaderLynxPreloadConfig) LIZIZ.getValue()) == null || (entrance = headerLynxPreloadConfig.getEntrance()) == null || !entrance.contains(str)) {
            return false;
        }
        return true;
    }
}
