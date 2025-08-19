package com.ss.android.ugc.aweme.im.abtest;

import X.C01LT;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("biz_message_mob_list_settings")
/* loaded from: classes.dex */
public final class BizMessageMobListSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C01LT LIZ = new C01LT(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 9999, 1006, 103}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BizMessageMobListSetting$whiteList$2) new Function0<C01LT>() { // from class: com.ss.android.ugc.aweme.im.abtest.BizMessageMobListSetting$whiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01LT invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C01LT c01lt = BizMessageMobListSetting.LIZ;
            C01LT c01lt2 = (C01LT) settingsManager.getValueSafely("biz_message_mob_list_settings", C01LT.class, c01lt);
            if (c01lt2 != null) {
                return c01lt2;
            }
            return c01lt;
        }
    });

    public static List LIZ() {
        List<Integer> listLIZ = ((C01LT) LIZIZ.getValue()).LIZ();
        if (listLIZ == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 9999, 1006, 103});
        }
        return listLIZ;
    }
}
