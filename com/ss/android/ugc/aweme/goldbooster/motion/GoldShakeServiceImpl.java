package com.ss.android.ugc.aweme.goldbooster.motion;

import X.C1HR4;
import X.C2361691HQe;
import X.C2361711HQg;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.MotionSensitivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.goldbooster_api.motion.IGoldShakeService;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class GoldShakeServiceImpl implements IGoldShakeService {
    public static volatile GoldShakeServiceImpl LIZ;

    public static GoldShakeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (GoldShakeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GoldShakeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.motion.IGoldShakeService
    public final IMotionDetector LIZ(LifecycleOwner lifecycleOwner, final Function0<Unit> onShake) {
        Intrinsics.checkNotNullParameter(onShake, "onShake");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        MotionConfig.Builder builder = new MotionConfig.Builder();
        builder.LIZ = "ug";
        builder.LIZIZ = LivePhotoEditExperiments.DEFAULT;
        builder.LJIIJJI = lifecycleOwner;
        MotionSensitivity motionSensitivity = MotionSensitivity.MOST_EASY;
        Intrinsics.checkNotNullParameter(motionSensitivity, "<set-?>");
        builder.LJI = motionSensitivity;
        builder.LJIIJ = "bpea-device_douyidou_ug_scene";
        String str = (String) UGMotionKitConfig.LIZ.getValue();
        if (str == null) {
            str = "";
        }
        builder.LJIIIIZZ = str;
        MotionConfig motionConfigLIZ = builder.LIZ(applicationContext);
        C2361711HQg.LIZ.getClass();
        IMotionDetector iMotionDetectorLIZ = C2361711HQg.LIZ(motionConfigLIZ);
        iMotionDetectorLIZ.LIZLLL(new C2361691HQe(motionSensitivity));
        iMotionDetectorLIZ.LIZJ(new C1HR4() { // from class: X.14Rz
            @Override // X.C1HR4
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C1HR4
            public final void LIZ() {
                onShake.invoke();
            }
        });
        return iMotionDetectorLIZ;
    }
}
