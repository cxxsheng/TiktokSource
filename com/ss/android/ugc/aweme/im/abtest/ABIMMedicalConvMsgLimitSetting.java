package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_medical_conv_del_dynamic_msg")
/* loaded from: classes.dex */
public final class ABIMMedicalConvMsgLimitSetting {

    @Group(isDefault = true, value = "默认值")
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(27);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ABIMMedicalConvMsgLimitSetting$listRoleList$2) new Function0<ArrayList<Integer>>() { // from class: com.ss.android.ugc.aweme.im.abtest.ABIMMedicalConvMsgLimitSetting$listRoleList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<Integer> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ArrayList<Integer> arrayList = ABIMMedicalConvMsgLimitSetting.LIZ;
            ArrayList<Integer> arrayList2 = (ArrayList) settingsManager.getValueSafely("im_medical_conv_del_dynamic_msg", ArrayList.class, arrayList);
            if (arrayList2 == null) {
                ArrayList<Integer> arrayList3 = ABIMMedicalConvMsgLimitSetting.LIZ;
                return arrayList;
            }
            return arrayList2;
        }
    });
}
