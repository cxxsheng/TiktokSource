package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("creative_tools_take_photo_max_h")
/* loaded from: classes.dex */
public final class OpenOptimizeTakePhotoMaxH {

    @Group(isDefault = true, value = "2000")
    public static final int OPTION_H = 1280;
    public static final OpenOptimizeTakePhotoMaxH INSTANCE = new OpenOptimizeTakePhotoMaxH();
    public static final Lazy innerMaxHeight$delegate = LazyKt__LazyJVMKt.lazy((OpenOptimizeTakePhotoMaxH$innerMaxHeight$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH$innerMaxHeight$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "creative_tools_take_photo_max_h", 31744, OpenOptimizeTakePhotoMaxH.OPTION_H));
        }
    });

    public final int getMaxHeight() {
        return getInnerMaxHeight();
    }

    private final int getInnerMaxHeight() {
        return ((Number) innerMaxHeight$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final int getValue() {
        return ABManager.getInstance().getIntValue(true, "creative_tools_take_photo_max_h", 31744, OPTION_H);
    }
}
