package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C2206391BGw;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2rec_preload_api_save_disk_exp_v2")
/* loaded from: classes42.dex */
public final class C2RecPreloadApiSaveDiskExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C2206391BGw LIZ = new C2206391BGw(false, 604800000, C2PreloadType.COLD_LAUNCH_IDLE.getType(), false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(178));
}
