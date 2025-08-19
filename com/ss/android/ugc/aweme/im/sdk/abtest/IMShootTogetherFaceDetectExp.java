package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.im.IMShootTogetherFaceDetectConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_shoot_together_face_detect_exp")
/* loaded from: classes31.dex */
public final class IMShootTogetherFaceDetectExp {

    @Group(isDefault = true, value = "线上样式")
    public static final IMShootTogetherFaceDetectConfig LIZ = new IMShootTogetherFaceDetectConfig(0, 0.0f, "65748354");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(467));
}
