package com.ss.android.ugc.aweme.wavepublish.infini.compile;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_vq_compile_image_heif_config")
/* loaded from: classes2.dex */
public final class ToolsCompileImageHeifConfig {

    @Group(isDefault = true, value = "默认")
    public static final CompileHeifConfig LIZ = new CompileHeifConfig(16, 11);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(813));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(814));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(812));

    public static int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }
}
