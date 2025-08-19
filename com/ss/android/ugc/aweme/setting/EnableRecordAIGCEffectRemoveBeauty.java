package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("enable_dyeh_ai_real_camera_background_record_remove_beauty")
/* loaded from: classes2.dex */
public final class EnableRecordAIGCEffectRemoveBeauty {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DEFAULT = false;

    @Group("开启")
    public static final boolean ENABLE = true;
    public static final EnableRecordAIGCEffectRemoveBeauty INSTANCE = new EnableRecordAIGCEffectRemoveBeauty();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(538));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
