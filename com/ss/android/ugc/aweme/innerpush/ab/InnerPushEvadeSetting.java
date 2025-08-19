package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("inner_push_global_evade_scene")
/* loaded from: classes17.dex */
public final class InnerPushEvadeSetting {
    public static final InnerPushEvadeSetting INSTANCE = new InnerPushEvadeSetting();

    @Group(isDefault = true)
    public static final ArrayList<String> DEFAULT = new ArrayList<>();
    public static final Lazy evadeList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(725));

    public final ArrayList<String> getDEFAULT() {
        return DEFAULT;
    }

    public final ArrayList<String> getEvadeList() {
        return (ArrayList) evadeList$delegate.getValue();
    }
}
