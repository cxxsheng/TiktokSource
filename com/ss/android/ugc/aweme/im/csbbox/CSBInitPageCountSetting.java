package com.ss.android.ugc.aweme.im.csbbox;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@SettingsKey("csb_box_init_page_count")
/* loaded from: classes35.dex */
public final class CSBInitPageCountSetting {

    @Group(isDefault = true, value = "100")
    public static final int DEFAULT = 100;
    public static final CSBInitPageCountSetting INSTANCE = new CSBInitPageCountSetting();
    public static final Lazy count$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(602));

    public final int getCount() {
        return ((Number) count$delegate.getValue()).intValue();
    }
}
