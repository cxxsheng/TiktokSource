package com.ss.android.ugc.aweme.pad_impl.experiment.settings;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("pad_model_black_list")
/* loaded from: classes.dex */
public final class PadModelBlackList {

    @Group(isDefault = true, value = "默认黑名单")
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PadModelBlackList$blackList$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.pad_impl.experiment.settings.PadModelBlackList$blackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                ArrayList<String> arrayList = PadModelBlackList.LIZ;
                ArrayList<String> arrayList2 = (ArrayList) c385001UvLJ.LJII("pad_model_black_list", "com/ss/android/ugc/aweme/pad_impl/experiment/settings/PadModelBlackList", ArrayList.class, arrayList, "ExpGroup1");
                if (arrayList2 != null) {
                    return arrayList2;
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ex.set1.PadModelBlackList$blackList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return PadModelBlackList.LIZ;
            }
        }
    });
}
