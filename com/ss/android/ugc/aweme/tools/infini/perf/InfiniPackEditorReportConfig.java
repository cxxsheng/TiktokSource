package com.ss.android.ugc.aweme.tools.infini.perf;

import X.C747930TFk;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("infini_pack_editor_report_config")
/* loaded from: classes11.dex */
public final class InfiniPackEditorReportConfig {

    @Group(isDefault = true, value = "关")
    public static final C747930TFk LIZ = new C747930TFk(false, 16, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(648));

    public static C747930TFk LIZ() {
        return (C747930TFk) LIZIZ.getValue();
    }
}
