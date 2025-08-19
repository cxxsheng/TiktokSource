package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("tools_record_down_fps")
/* loaded from: classes9.dex */
public final class ToolRecordDownFps {

    @Group("录制页面都会限制")
    public static final int ALL_OPEN = 2;

    @Group(isDefault = true, value = "不开启")
    public static final int DEFAULT = 0;

    @Group("仅用户使用道具时限制")
    public static final int ONLY_STICKER = 1;
    public static final ToolRecordDownFps INSTANCE = new ToolRecordDownFps();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(454));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    @JvmStatic
    public static final boolean allEnabled() {
        if (getValue() == 2) {
            return true;
        }
        return false;
    }

    public static final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean onlyStickerEnabled() {
        if (getValue() == 1) {
            return true;
        }
        return false;
    }
}
