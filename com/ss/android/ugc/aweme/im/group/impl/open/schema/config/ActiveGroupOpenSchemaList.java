package com.ss.android.ugc.aweme.im.group.impl.open.schema.config;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("active_group_open_schema_list")
/* loaded from: classes.dex */
public final class ActiveGroupOpenSchemaList {

    @Group(isDefault = true)
    public static final String[] LIZ = {"group_management", "create_public_group", "join_group", "invite_public_group_member", "public_group_active_dialog", "entry_limit_setting", "other_public_group_list"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ActiveGroupOpenSchemaList$list$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.im.group.impl.open.schema.config.ActiveGroupOpenSchemaList$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            String[] strArr;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                strArr = ActiveGroupOpenSchemaList.LIZ;
                String[] strArr2 = (String[]) settingsManager.getValueSafely("active_group_open_schema_list", String[].class, strArr);
                if (strArr2 == null) {
                    String[] strArr3 = ActiveGroupOpenSchemaList.LIZ;
                } else {
                    strArr = strArr2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.ope1.sc.con1.ActiveGroupOpenSchemaList$list$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZJ(IMModuleTag.OPEN_GROUP_SCHEMA, e.toString());
                String[] strArr4 = ActiveGroupOpenSchemaList.LIZ;
                strArr = ActiveGroupOpenSchemaList.LIZ;
            }
            return ArraysKt___ArraysKt.toList(strArr);
        }
    });

    public static boolean LIZ(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return ((List) LIZIZ.getValue()).contains(target);
    }
}
