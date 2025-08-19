package com.ss.android.ugc.aweme.shortvideo.ar.gesture;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("acc_sticker_disable_business_gesture_sticker_list")
/* loaded from: classes.dex */
public final class StickerGestureOptimizeListConfig {

    @Group(isDefault = true, value = "default")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((StickerGestureOptimizeListConfig$VALUE$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerGestureOptimizeListConfig$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                String[] strArr = StickerGestureOptimizeListConfig.LIZ;
                String[] strArr2 = (String[]) aBManager.getValueSafely(true, "acc_sticker_disable_business_gesture_sticker_list", 31744, strArr);
                if (strArr2 == null) {
                    String[] strArr3 = StickerGestureOptimizeListConfig.LIZ;
                    return strArr;
                }
                return strArr2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ar.ges.StickerGestureOptimizeListConfig$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                String[] strArr4 = StickerGestureOptimizeListConfig.LIZ;
                return StickerGestureOptimizeListConfig.LIZ;
            }
        }
    });
}
