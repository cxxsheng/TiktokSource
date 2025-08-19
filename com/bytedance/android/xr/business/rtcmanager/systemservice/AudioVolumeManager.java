package com.bytedance.android.xr.business.rtcmanager.systemservice;

import android.media.AudioManager;
import com.bytedance.android.xferrari.context.XQContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public final class AudioVolumeManager {
    public static final AudioVolumeManager LIZ = new AudioVolumeManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AudioVolumeManager$audioManager$2) new Function0<AudioManager>() { // from class: com.bytedance.android.xr.business.rtcmanager.systemservice.AudioVolumeManager$audioManager$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AudioManager invoke() {
            Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("audio");
            if (systemService instanceof AudioManager) {
                return (AudioManager) systemService;
            }
            return null;
        }
    });

    public static boolean LIZ() {
        Integer numValueOf;
        AudioManager audioManager = (AudioManager) LIZIZ.getValue();
        if (audioManager != null && (numValueOf = Integer.valueOf(audioManager.getRingerMode())) != null && numValueOf.intValue() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer numValueOf;
        AudioManager audioManager = (AudioManager) LIZIZ.getValue();
        if (audioManager != null && (numValueOf = Integer.valueOf(audioManager.getRingerMode())) != null) {
            if (numValueOf.intValue() == 1 || numValueOf.intValue() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
