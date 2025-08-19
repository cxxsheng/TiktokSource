package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_ai_can_show_notice_setting")
/* loaded from: classes.dex */
public final class IMAICanShowNoticeSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(BalanceExecutionNormalLow.ID), 161, 162, 163, 164, 221, 258, 165, 222, 236);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMAICanShowNoticeSetting$value$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.IMAICanShowNoticeSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ArrayList<Integer> arrayList = IMAICanShowNoticeSetting.LIZ;
            List<? extends Integer> list = (List) settingsManager.getValueSafely("im_ai_can_show_notice_setting", ArrayList.class, arrayList);
            if (list == null) {
                ArrayList<Integer> arrayList2 = IMAICanShowNoticeSetting.LIZ;
                return arrayList;
            }
            return list;
        }
    });
}
