package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("imsdk_report_main_db_stack")
/* loaded from: classes33.dex */
public final class UploadMainDBStackSetting {

    @Group(isDefault = true)
    public static final float DEFAULT = 0.1f;
    public static final UploadMainDBStackSetting INSTANCE = new UploadMainDBStackSetting();
    public static final Lazy rate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(12));

    public final float getRate() {
        return ((Number) rate$delegate.getValue()).floatValue();
    }
}
