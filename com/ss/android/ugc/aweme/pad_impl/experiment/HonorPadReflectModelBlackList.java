package com.ss.android.ugc.aweme.pad_impl.experiment;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("honor_pad_reflect_model_black_list")
/* loaded from: classes.dex */
public final class HonorPadReflectModelBlackList {

    @Group(isDefault = true, value = "默认黑名单")
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("LLD-AL10", "BLN-TL10", "BLN-AL20", "STF-AL00", "BND-AL10", "LLD-AL20", "BKL-AL00", "CHL-AN00", "bkl-al20", "nth-an00", "cor-al10", "tny-al00", "cdy-an90");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((HonorPadReflectModelBlackList$blackList$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.pad_impl.experiment.HonorPadReflectModelBlackList$blackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                ArrayList<String> arrayList = HonorPadReflectModelBlackList.LIZ;
                ArrayList<String> arrayList2 = (ArrayList) c385001UvLJ.LJII("honor_pad_reflect_model_black_list", "com/ss/android/ugc/aweme/pad_impl/experiment/HonorPadReflectModelBlackList", ArrayList.class, arrayList, "ExpGroup1");
                if (arrayList2 != null) {
                    return arrayList2;
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ex.HonorPadReflectModelBlackList$blackList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return HonorPadReflectModelBlackList.LIZ;
            }
        }
    });
}
