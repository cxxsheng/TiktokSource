package com.ss.android.ugc.aweme.search.api.absettings;

import X.C1211440hWN;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("aigc_long_image_video_generation_config")
/* loaded from: classes20.dex */
public final class SearchAISceneVideoGenerationConfig {

    @Group(isDefault = true, value = "默认")
    public static final C1211440hWN LIZ = new C1211440hWN(30, 1.7777778f, 1048576, "108745943", 11000, false, true, true, true, 60);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(639));

    public static C1211440hWN LIZ() {
        return (C1211440hWN) LIZIZ.getValue();
    }
}
