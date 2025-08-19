package com.ss.android.ugc.aweme.horizon.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("AWEPhotosVHPostBind")
/* loaded from: classes13.dex */
public final class PhotosBreakUpVHAB {

    @Group(isDefault = true, value = "线上，不打散")
    public static final PhotosBreakUpVHConfig LIZ = new PhotosBreakUpVHConfig(false, CollectionsKt__CollectionsKt.emptyList(), false);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final List<Integer> LIZLLL;
    public static final boolean LJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(661));
        LIZIZ = lazy;
        LIZJ = ((PhotosBreakUpVHConfig) lazy.getValue()).getEnable();
        LIZLLL = ((PhotosBreakUpVHConfig) lazy.getValue()).getScenes();
        LJ = ((PhotosBreakUpVHConfig) lazy.getValue()).getWindowFocusOpt();
    }
}
