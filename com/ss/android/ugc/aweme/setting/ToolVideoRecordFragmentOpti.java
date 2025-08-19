package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("tool_enable_video_record_fragment_opti")
/* loaded from: classes.dex */
public final class ToolVideoRecordFragmentOpti {

    @Group(isDefault = true, value = "关闭")
    public static final boolean OFF = false;
    public static final ToolVideoRecordFragmentOpti INSTANCE = new ToolVideoRecordFragmentOpti();

    @Group("开启")
    public static final boolean ON = true;
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.ToolVideoRecordFragmentOpti.enable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_enable_video_record_fragment_opti", 31744, false));
        }
    });

    public final boolean getOFF() {
        return OFF;
    }

    public final boolean getON() {
        return ON;
    }

    @JvmStatic
    public static final boolean enable() {
        return INSTANCE.getEnable();
    }

    private final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
