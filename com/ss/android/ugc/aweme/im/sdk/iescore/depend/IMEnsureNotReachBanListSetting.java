package com.ss.android.ugc.aweme.im.sdk.iescore.depend;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_sdk_ensure_not_reach_ban_list")
/* loaded from: classes.dex */
public final class IMEnsureNotReachBanListSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMEnsureNotReachBanListSetting$value$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.im.sdk.iescore.depend.IMEnsureNotReachBanListSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Lazy lazy = IMEnsureNotReachBanListSetting.LIZ;
            Object[] objArr = (Object[]) settingsManager.getValueSafely("im_sdk_ensure_not_reach_ban_list", String[].class, null);
            if (objArr == null) {
                objArr = new String[0];
            }
            return ArraysKt___ArraysKt.toSet(objArr);
        }
    });
}
