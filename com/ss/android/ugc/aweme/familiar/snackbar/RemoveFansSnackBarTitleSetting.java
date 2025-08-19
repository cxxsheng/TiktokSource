package com.ss.android.ugc.aweme.familiar.snackbar;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("remove_fans_show_new_snack_bar_title")
/* loaded from: classes.dex */
public final class RemoveFansSnackBarTitleSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RemoveFansSnackBarTitleSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.familiar.snackbar.RemoveFansSnackBarTitleSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("remove_fans_show_new_snack_bar_title", "移除粉丝成功，对方不会收到通知");
        }
    });
}
