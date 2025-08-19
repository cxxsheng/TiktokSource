package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("tag_creation_tab_order")
/* loaded from: classes.dex */
public final class TagCreationTabOrder {
    public static final TagCreationTabOrder INSTANCE = new TagCreationTabOrder();

    @Group(isDefault = true)
    public static final ArrayList<Integer> DEFAULT = CollectionsKt__CollectionsKt.arrayListOf(2, 3, 4, 1);

    public final ArrayList<Integer> getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final ArrayList<Integer> getTabOrderList() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<Integer> arrayList = DEFAULT;
        ArrayList<Integer> arrayList2 = (ArrayList) settingsManager.getValueSafely("tag_creation_tab_order", ArrayList.class, arrayList);
        if (arrayList2 != null) {
            return arrayList2;
        }
        return arrayList;
    }
}
