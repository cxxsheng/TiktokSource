package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C551470LdG;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("homepage_mediumvideo_view_load_opt")
/* loaded from: classes6.dex */
public final class MLViewLoadOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C551470LdG LIZ = new C551470LdG();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(367));

    public static C551470LdG LIZ() {
        return (C551470LdG) LIZIZ.getValue();
    }
}
