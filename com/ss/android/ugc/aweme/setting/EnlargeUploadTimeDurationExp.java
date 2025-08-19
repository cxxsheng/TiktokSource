package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("record_enlarge_upload_time_duration")
/* loaded from: classes35.dex */
public final class EnlargeUploadTimeDurationExp {
    public static final EnlargeUploadTimeDurationExp INSTANCE = new EnlargeUploadTimeDurationExp();

    @Group(isDefault = true, value = "默认为15min")
    public static final int DEFAULT = 900;
    public static final Lazy enlargedTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(739));
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(740));

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final long getEnlargedTime() {
        return ((Number) enlargedTime$delegate.getValue()).longValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
