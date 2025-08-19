package com.ss.android.ugc.aweme.im.abtest;

import X.C21443418pB;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("im_upload_speed_opt")
/* loaded from: classes40.dex */
public final class ImVideoUploadOptExperiment {

    @Group(isDefault = true, value = "对照组")
    public static final C21443418pB LIZ = new C21443418pB(false, 800, 524288, 2);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(665));
}
