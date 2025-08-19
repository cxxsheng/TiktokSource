package com.ss.android.ugc.aweme.mate.managepage;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("mate_manage_page_tab_list")
/* loaded from: classes.dex */
public final class MateManagePageTabListSetting {

    @Group(isDefault = true)
    public static final String[] LIZ = {"find_friends", "friend_application_list", "friends_list"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.mate.managepage.MateManagePageTabListSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            List<? extends String> list;
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = MateManagePageTabListSetting.LIZ;
            Object[] objArr = (Object[]) settingsManager.getValueSafely("mate_manage_page_tab_list", String[].class, strArr);
            if (objArr == null || (list = ArraysKt___ArraysKt.toList(objArr)) == null) {
                return ArraysKt___ArraysKt.toList(strArr);
            }
            return list;
        }
    });
}
