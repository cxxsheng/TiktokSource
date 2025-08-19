package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("edit_skip_extract_cover_pre_load_switch")
/* loaded from: classes11.dex */
public final class SkipExtractCoverPreLoadSwitch {

    @Group(isDefault = true)
    public static final PublishPagePreLoadCoverConfig LIZ = new PublishPagePreLoadCoverConfig(true, true, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(338));
}
