package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C2203161B4l;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("homepage_mediumvideo_cache_category_opt")
/* loaded from: classes6.dex */
public final class MLChannelCacheCategoryOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C2203161B4l LIZ = new C2203161B4l();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(364));

    public static C2203161B4l LIZ() {
        return (C2203161B4l) LIZIZ.getValue();
    }
}
