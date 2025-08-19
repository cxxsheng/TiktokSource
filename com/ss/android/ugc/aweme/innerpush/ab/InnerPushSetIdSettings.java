package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.innerpush.api.model.SetIdInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("inner_push_exit_range_mapping_v3")
/* loaded from: classes40.dex */
public final class InnerPushSetIdSettings {
    public static final InnerPushSetIdSettings INSTANCE = new InnerPushSetIdSettings();

    @Group(isDefault = true, value = "默认")
    public static final SetIdInfo[] DEFAULT = new SetIdInfo[0];
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(690));

    public final SetIdInfo[] getDEFAULT() {
        return DEFAULT;
    }

    private final SetIdInfo[] getValue() {
        return (SetIdInfo[]) value$delegate.getValue();
    }

    public final List<SetIdInfo> getConfig() {
        return ArraysKt___ArraysKt.toList(getValue());
    }
}
