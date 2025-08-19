package com.ss.android.ugc.aweme.miniapp_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("comment_enable_preload_microgame")
/* loaded from: classes40.dex */
public final class CommentPreloadMicroGameExperiment {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;

    @Group("预加载小游戏")
    public static final int ENABLE = 1;
    public static final CommentPreloadMicroGameExperiment INSTANCE = new CommentPreloadMicroGameExperiment();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(727));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
