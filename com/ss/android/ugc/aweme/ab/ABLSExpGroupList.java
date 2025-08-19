package com.ss.android.ugc.aweme.ab;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.common.util.ToolUtils;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ab_launch_snapshot_group_enable_list")
/* loaded from: classes.dex */
public final class ABLSExpGroupList {

    @Group(isDefault = true, value = "默认列表")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ABLSExpGroupList$groupList$2) new Function0<HashSet<String>>() { // from class: com.ss.android.ugc.aweme.ab.ABLSExpGroupList$groupList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashSet<String> invoke() {
            List<String> list;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                try {
                    Object objFromJson = new Gson().fromJson(Keva.getRepo("ab_repo_cold_boot").getString("ab_launch_snapshot_group_enable_list", ""), new TypeToken<List<? extends String>>() { // from class: X.01Ra
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson);
                    list = (List) objFromJson;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.ABLSExpGroupList$groupList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    List<String> list2 = ABLSExpGroupList.LIZ;
                    list = ABLSExpGroupList.LIZ;
                }
            } else {
                List<String> list3 = ABLSExpGroupList.LIZ;
                list = ABLSExpGroupList.LIZ;
            }
            return CollectionsKt___CollectionsKt.toHashSet(list);
        }
    });

    @JvmStatic
    public static final void LIZ() {
        boolean z;
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            try {
                List listListOf = (List) ABManager.getInstance().getValueSafely(true, "ab_launch_snapshot_group_enable_list", 31744, List.class, LIZ);
                if (listListOf == null || listListOf.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    if (TextUtils.equals("local_test", appContextManager.getChannel()) || TextUtils.equals("qtp", appContextManager.getChannel())) {
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ExpGroup1", "ExpGroup2", "ExpGroup3", "ExpMira"});
                    }
                    if (listListOf == null || listListOf.isEmpty()) {
                        Keva.getRepo("ab_repo_cold_boot").erase("ab_launch_snapshot_group_enable_list");
                        return;
                    }
                }
                Keva.getRepo("ab_repo_cold_boot").storeString("ab_launch_snapshot_group_enable_list", new Gson().toJson(listListOf, new TypeToken<List<? extends String>>() { // from class: X.01RZ
                }.getType()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.ABLSExpGroupList", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
