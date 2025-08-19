package com.ss.android.ugc.aweme.commercialize.pitaya.ab;

import X.C19B2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("ad_video_quick_slide_for_anim")
/* loaded from: classes40.dex */
public final class AdQuickSlideAbForAnim {

    @Group(isDefault = true)
    public static final C19B2 LIZ = new C19B2(false, null, 0.95f, 1.05f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(327));

    public static C19B2 LIZ() {
        C19B2 c19b2 = (C19B2) LIZIZ.getValue();
        if (c19b2 == null) {
            return LIZ;
        }
        return c19b2;
    }
}
