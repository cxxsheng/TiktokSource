package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_disable_use_voip_roleid_toast")
/* loaded from: classes.dex */
public final class PrivateVoidRoleIdToast {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PrivateVoidRoleIdToast$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.abtest.PrivateVoidRoleIdToast$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Lazy lazy = PrivateVoidRoleIdToast.LIZ;
            return (String) settingsManager.getValueSafely("im_disable_use_voip_roleid_toast", String.class, "暂时无法使用该功能");
        }
    });
}
