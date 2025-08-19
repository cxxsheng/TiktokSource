package com.ss.android.ugc.aweme.property;

import X.C1294660jgb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("upload_extract_frame_use_new_ratio")
/* loaded from: classes21.dex */
public final class UploadExtractFrameNewRatioConfig {

    @Group(isDefault = true, value = "默认，512x512")
    public static final C1294660jgb LIZ = new C1294660jgb(512, 512);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1344));

    public static final C1294660jgb LIZ() {
        return (C1294660jgb) LIZIZ.getValue();
    }
}
