package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ABKey("creator_center_item_data_schema")
/* loaded from: classes.dex */
public final class DetailVideoAnalyzeLinkSchemaExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DetailVideoAnalyzeLinkSchemaExperiment$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.DetailVideoAnalyzeLinkSchemaExperiment$schema$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "creator_center_item_data_schema", 31744, "");
        }
    });

    @JvmStatic
    public static final String LIZ(String str, String str2) {
        String str3;
        if (str != null && str.length() != 0 && str2.length() != 0) {
            Lazy lazy = LIZ;
            String str4 = (String) lazy.getValue();
            if (str4 != null && str4.length() != 0) {
                str3 = (String) lazy.getValue();
            } else {
                str3 = (String) DetailVideoAnalyzeLinkSchemaSetting.LIZ.getValue();
            }
            Intrinsics.checkNotNull(str3);
            return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str3, "itemIdValue", str, false, 4, (Object) null), "_creator_EntFrom_", str2, false, 4, (Object) null);
        }
        return "";
    }
}
