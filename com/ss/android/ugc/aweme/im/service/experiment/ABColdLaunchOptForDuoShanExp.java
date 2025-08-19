package com.ss.android.ugc.aweme.im.service.experiment;

import X.C385001Uv;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("cold_launch_opt_for_duoshan")
/* loaded from: classes.dex */
public final class ABColdLaunchOptForDuoShanExp {

    @Group(isDefault = true, value = "多闪启动优化对照组")
    public static final ColdLaunchOptForDuoShanConfig LIZ = new ColdLaunchOptForDuoShanConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ABColdLaunchOptForDuoShanExp$value$2) new Function0<ColdLaunchOptForDuoShanConfig>() { // from class: com.ss.android.ugc.aweme.im.service.experiment.ABColdLaunchOptForDuoShanExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ColdLaunchOptForDuoShanConfig invoke() {
            int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("cold_launch_opt_for_duoshan_version", 0);
            byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getBytes("cold_launch_opt_for_duoshan_parcel", new byte[0]);
            if (i == 4 && bytes != null && bytes.length > 0) {
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                parcelObtain.unmarshall(bytes, 0, bytes.length);
                parcelObtain.setDataPosition(0);
                ColdLaunchOptForDuoShanConfig.CREATOR.getClass();
                ColdLaunchOptForDuoShanConfig coldLaunchOptForDuoShanConfig = new ColdLaunchOptForDuoShanConfig(parcelObtain);
                parcelObtain.recycle();
                return coldLaunchOptForDuoShanConfig;
            }
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            ColdLaunchOptForDuoShanConfig coldLaunchOptForDuoShanConfig2 = ABColdLaunchOptForDuoShanExp.LIZ;
            ColdLaunchOptForDuoShanConfig coldLaunchOptForDuoShanConfig3 = (ColdLaunchOptForDuoShanConfig) c385001UvLJ.LJII("cold_launch_opt_for_duoshan", "com/ss/android/ugc/aweme/im/service/experiment/ABColdLaunchOptForDuoShanExp", ColdLaunchOptForDuoShanConfig.class, coldLaunchOptForDuoShanConfig2, "default");
            if (coldLaunchOptForDuoShanConfig3 == null) {
                return coldLaunchOptForDuoShanConfig2;
            }
            return coldLaunchOptForDuoShanConfig3;
        }
    });
}
