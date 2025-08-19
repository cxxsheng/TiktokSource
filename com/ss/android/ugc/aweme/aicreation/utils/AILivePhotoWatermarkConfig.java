package com.ss.android.ugc.aweme.aicreation.utils;

import X.C760540Tlh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("ai_live_photo_watermark_config")
/* loaded from: classes11.dex */
public final class AILivePhotoWatermarkConfig {

    @Group(isDefault = true, value = "默认")
    public static final C760540Tlh LIZ = new C760540Tlh(true, "https://lf3-static.bytednsdoc.com/obj/eden-cn/teeh7plwupsnuhd/ai_creation/live_photo/watermark/watermark.png", 0.0339f, 0.0339f, 0.247f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(5));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(4));

    public static C760540Tlh LIZ() {
        return (C760540Tlh) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
