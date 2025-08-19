package com.ss.android.ugc.aweme.im.abtest;

import X.C19905212nf;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("im_pic_upload_pre_heat")
/* loaded from: classes36.dex */
public final class IMPicUploadPreHeatExp {

    @Group(isDefault = true, value = "线上组: 不开启预热")
    public static final C19905212nf LIZ = new C19905212nf(false, 10, 4);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(550));
}
