package com.ss.android.ugc.aweme.privacy.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("privacy_permission_panel_list_config")
/* loaded from: classes.dex */
public final class PermissionPanelItemConfigExperiment {
    public static final List<List<String>> LIZ;
    public static final Lazy LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"public", "exclusion"}));
        arrayList.add(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"friends", "closeFriends", "partSee"}));
        arrayList.add(CollectionsKt__CollectionsJVMKt.listOf("private"));
        LIZ = arrayList;
        LIZIZ = LazyKt__LazyJVMKt.lazy((PermissionPanelItemConfigExperiment$permissionItemsArrays$2) new Function0<List<? extends List<? extends String>>>() { // from class: com.ss.android.ugc.aweme.privacy.exp.PermissionPanelItemConfigExperiment$permissionItemsArrays$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends List<? extends String>> invoke() {
                boolean z;
                List<List<String>> list = PermissionPanelItemConfigExperiment.LIZ;
                String stringValue = ABManager.getInstance().getStringValue(true, "privacy_permission_panel_list_config", 31744, "");
                if (stringValue != null && stringValue.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return PermissionPanelItemConfigExperiment.LIZ;
                }
                try {
                    return (List) new Gson().fromJson(ABManager.getInstance().getStringValue(true, "privacy_permission_panel_list_config", 31744, ""), new TypeToken<List<? extends List<? extends String>>>() { // from class: X.01Rs
                    }.getType());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.exp1.PermissionPanelItemConfigExperiment$permissionItemsArrays$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return PermissionPanelItemConfigExperiment.LIZ;
                }
            }
        });
    }
}
