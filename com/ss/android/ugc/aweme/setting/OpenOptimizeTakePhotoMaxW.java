package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("creative_tools_take_photo_max_w")
/* loaded from: classes.dex */
public final class OpenOptimizeTakePhotoMaxW {

    @Group(isDefault = true, value = "2000")
    public static final int OPTION_W = 720;
    public static final OpenOptimizeTakePhotoMaxW INSTANCE = new OpenOptimizeTakePhotoMaxW();
    public static final Lazy innerMaxWidth$delegate = LazyKt__LazyJVMKt.lazy((OpenOptimizeTakePhotoMaxW$innerMaxWidth$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW$innerMaxWidth$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "creative_tools_take_photo_max_w", 31744, OpenOptimizeTakePhotoMaxW.OPTION_W));
        }
    });

    public final int getMaxWidth() {
        return getInnerMaxWidth();
    }

    private final int getInnerMaxWidth() {
        return ((Number) innerMaxWidth$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final int getValue() {
        return ABManager.getInstance().getIntValue(true, "creative_tools_take_photo_max_w", 31744, OPTION_W);
    }
}
