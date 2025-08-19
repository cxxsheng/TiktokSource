package com.ss.android.ugc.aweme.shortvideo.ui.camera.landing;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("tools_record_tab_config")
/* loaded from: classes45.dex */
public final class ToolsRecordTabConfig {

    @Group(isDefault = true, value = "default")
    public static final RecordTabDefaultConfig LIZ = new RecordTabDefaultConfig(null, null, null, null, null, 31, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(921));

    public static final RecordTabDefaultConfig LIZ() {
        return (RecordTabDefaultConfig) LIZIZ.getValue();
    }
}
