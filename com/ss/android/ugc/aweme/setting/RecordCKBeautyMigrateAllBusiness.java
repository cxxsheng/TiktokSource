package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("tools_record_beauty_migrate_all_business")
/* loaded from: classes9.dex */
public final class RecordCKBeautyMigrateAllBusiness {

    @Group(english = "open", isDefault = true, value = "打开")
    public static final boolean CLOSE = false;
    public static final RecordCKBeautyMigrateAllBusiness INSTANCE = new RecordCKBeautyMigrateAllBusiness();
    public static final Lazy VALUE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(453));

    public final boolean getCLOSE() {
        return CLOSE;
    }

    @JvmStatic
    public static final boolean enable() {
        return INSTANCE.getVALUE();
    }

    private final boolean getVALUE() {
        return ((Boolean) VALUE$delegate.getValue()).booleanValue();
    }
}
