package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("enable_slides_use_new_cover_edit")
/* loaded from: classes2.dex */
public final class PublishSlidesNewPreviewStyleExperiment {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final PublishSlidesNewPreviewStyleExperiment INSTANCE = new PublishSlidesNewPreviewStyleExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(544));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    public static final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
