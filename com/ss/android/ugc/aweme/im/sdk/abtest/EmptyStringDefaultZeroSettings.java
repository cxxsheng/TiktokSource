package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_empty_string_deserialize_to_zero")
/* loaded from: classes.dex */
public final class EmptyStringDefaultZeroSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EmptyStringDefaultZeroSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.EmptyStringDefaultZeroSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_empty_string_deserialize_to_zero", true));
        }
    });
}
