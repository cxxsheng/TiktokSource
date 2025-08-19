package com.ss.android.ugc.aweme.tools.infini.core.mode;

import X.C407750Fs2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

@ABKey("editkit_mode_change_biz_list")
/* loaded from: classes2.dex */
public final class EditKitModeChangeBizList {

    @Group(isDefault = true, value = "关")
    public static final C407750Fs2 LIZ = new C407750Fs2(CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(737));

    public static boolean LIZ(ModeChangeScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return ((C407750Fs2) LIZIZ.getValue()).LIZ().contains(scene.LIZ);
    }
}
