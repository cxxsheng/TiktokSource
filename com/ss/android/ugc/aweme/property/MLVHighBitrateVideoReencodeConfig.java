package com.ss.android.ugc.aweme.property;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("mlv_high_bitrate_reencode_config")
/* loaded from: classes.dex */
public final class MLVHighBitrateVideoReencodeConfig {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MLVHighBitrateVideoReencodeConfig$value$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.property.MLVHighBitrateVideoReencodeConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                ArrayList<String> arrayList = MLVHighBitrateVideoReencodeConfig.LIZ;
                ArrayList<String> arrayList2 = (ArrayList) aBManager.getValueSafely(true, "mlv_high_bitrate_reencode_config", 31744, ArrayList.class, arrayList);
                if (arrayList2 != null) {
                    return arrayList2;
                }
                return arrayList;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.MLVHighBitrateVideoReencodeConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return MLVHighBitrateVideoReencodeConfig.LIZ;
            }
        }
    });
}
