package com.ss.android.ugc.aweme.property;

import X.C1919490zwO;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("tools_album_first_frame_opt_preload_layout")
/* loaded from: classes33.dex */
public final class ToolsAlbumFirstFrameOptPreloadLayout {

    @Group(isDefault = true, value = "默认")
    public static final C1919490zwO LIZ = new C1919490zwO(false, 50);
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    public static final boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    static {
        new C1919490zwO(true, 50);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(616));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(617));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(615));
    }
}
