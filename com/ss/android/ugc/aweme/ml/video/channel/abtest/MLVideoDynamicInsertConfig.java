package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C2203321B5b;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@NoCache
@ABKey("homepage_medium_video_dynamic_insert_config")
/* loaded from: classes42.dex */
public final class MLVideoDynamicInsertConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final C2203321B5b LIZ = new C2203321B5b();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(418));

    public static C2203321B5b LIZ() {
        return (C2203321B5b) LIZIZ.getValue();
    }
}
