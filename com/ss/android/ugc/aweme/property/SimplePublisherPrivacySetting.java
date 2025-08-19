package com.ss.android.ugc.aweme.property;

import X.C758160Thr;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("simple_publihser_privacy_text_config")
/* loaded from: classes11.dex */
public final class SimplePublisherPrivacySetting {

    @Group(isDefault = true, value = "默认值")
    public static final C758160Thr LIZ = new C758160Thr("公开可见", "朋友可见", "密友可见", "部分可见", "仅自己可见");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(270));

    public static C758160Thr LIZ() {
        return (C758160Thr) LIZIZ.getValue();
    }
}
