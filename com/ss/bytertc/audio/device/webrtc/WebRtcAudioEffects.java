package com.ss.bytertc.audio.device.webrtc;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes8.dex */
public class WebRtcAudioEffects {
    public static Map<String, List<String>> audioEffectBlackList = new HashMap();
    public static AudioEffect.Descriptor[] cachedEffects;
    public AcousticEchoCanceler aec;
    public NoiseSuppressor ns;
    public boolean shouldEnableAec;
    public boolean shouldEnableNs;

    public static WebRtcAudioEffects create() {
        return new WebRtcAudioEffects();
    }

    public static boolean isAcousticEchoCancelerEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AEC);
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return isAcousticEchoCancelerEffectAvailable();
    }

    public static boolean isNoiseSuppressorEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_NS);
    }

    public static boolean isNoiseSuppressorSupported() {
        return isNoiseSuppressorEffectAvailable();
    }

    public WebRtcAudioEffects() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ctor");
        sb.append(WebRtcAudioUtils.getThreadInfo());
        RXLogging.i("WebRtcAudioEffects", StringBuilderCache.release(sb));
    }

    public static AudioEffect.Descriptor[] getAvailableEffects() {
        AudioEffect.Descriptor[] descriptorArr = cachedEffects;
        if (descriptorArr != null) {
            return descriptorArr;
        }
        try {
            AudioEffect.Descriptor[] descriptorArrQueryEffects = AudioEffect.queryEffects();
            cachedEffects = descriptorArrQueryEffects;
            return descriptorArrQueryEffects;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioEffects", "getAvailableEffects", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return cachedEffects;
        }
    }

    public static void initAudioEffectBlackList() {
        audioEffectBlackList.put("vivo", new ArrayList());
        audioEffectBlackList.get("vivo").add("Funtouch OS_3.1_PD1616_D_7.17.5");
    }

    public static boolean canUseAcousticEchoCanceler() {
        boolean z;
        if (isAcousticEchoCancelerSupported() && !WebRtcAudioUtils.useWebRtcBasedAcousticEchoCanceler() && !isAcousticEchoCancelerBlacklisted()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canUseAcousticEchoCanceler: ");
        sb.append(z);
        RXLogging.i("WebRtcAudioEffects", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean canUseNoiseSuppressor() {
        boolean z;
        if (isNoiseSuppressorSupported() && !WebRtcAudioUtils.useWebRtcBasedNoiseSuppressor() && !isNoiseSuppressorBlacklisted()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canUseNoiseSuppressor: ");
        sb.append(z);
        RXLogging.i("WebRtcAudioEffects", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean isAcousticEchoCancelerBlacklisted() {
        List<String> blackListedModelsForAecUsage = WebRtcAudioUtils.getBlackListedModelsForAecUsage();
        String str = Build.MODEL;
        boolean zContains = blackListedModelsForAecUsage.contains(str);
        if (zContains) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" is blacklisted for HW AEC usage!");
            RXLogging.w("WebRtcAudioEffects", StringBuilderCache.release(sb));
        }
        return zContains;
    }

    public static boolean isAcousticEchoCancelerExcludedByUUID() {
        UUID uuidFromString;
        try {
            uuidFromString = UUID.fromString("bb392ec0-8d4d-11e0-a896-0002a5d5c51b");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioEffects", "isAcousticEchoCancelerExcludedByUUID", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            uuidFromString = null;
        }
        for (AudioEffect.Descriptor descriptor : getAvailableEffects()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_AEC) && uuidFromString != null && descriptor.uuid.equals(uuidFromString)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNoiseSuppressorBlacklisted() {
        List<String> blackListedModelsForNsUsage = WebRtcAudioUtils.getBlackListedModelsForNsUsage();
        String str = Build.MODEL;
        boolean zContains = blackListedModelsForNsUsage.contains(str);
        if (zContains) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" is blacklisted for HW NS usage!");
            RXLogging.w("WebRtcAudioEffects", StringBuilderCache.release(sb));
        }
        return zContains;
    }

    public static boolean isNoiseSuppressorExcludedByUUID() {
        UUID uuidFromString;
        try {
            uuidFromString = UUID.fromString("c06c8400-8e06-11e0-9cb6-0002a5d5c51b");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioEffects", "isNoiseSuppressorExcludedByUUID", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            uuidFromString = null;
        }
        for (AudioEffect.Descriptor descriptor : getAvailableEffects()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_NS) && uuidFromString != null && descriptor.uuid.equals(uuidFromString)) {
                return true;
            }
        }
        return false;
    }

    public void release() {
        RXLogging.i("WebRtcAudioEffects", BuildConfig.BUILD_TYPE);
        try {
            AcousticEchoCanceler acousticEchoCanceler = this.aec;
            if (acousticEchoCanceler != null) {
                acousticEchoCanceler.release();
                this.aec = null;
            }
            NoiseSuppressor noiseSuppressor = this.ns;
            if (noiseSuppressor != null) {
                noiseSuppressor.release();
                this.ns = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioEffects", "rel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.aec = null;
            this.ns = null;
        }
    }

    public static boolean IsAudioEffectSupported() {
        if (audioEffectBlackList.isEmpty()) {
            initAudioEffectBlackList();
        }
        String productBrand = WebRtcAudioUtils.getProductBrand();
        if (productBrand.isEmpty() || !audioEffectBlackList.containsKey(productBrand)) {
            return true;
        }
        String romVersion = WebRtcAudioUtils.getRomVersion(productBrand);
        boolean zContains = audioEffectBlackList.get(productBrand).contains(romVersion);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IsAudioEffectSupported, ");
        sb.append(productBrand);
        sb.append(", ");
        sb.append(romVersion);
        sb.append(", in black list = ");
        sb.append(zContains);
        RXLogging.w("WebRtcAudioEffects", StringBuilderCache.release(sb));
        return !zContains;
    }

    public static void assertTrue(boolean z) {
        if (z) {
        } else {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private boolean effectTypeIsVoIP(UUID uuid) {
        if (!AudioEffect.EFFECT_TYPE_AEC.equals(uuid) || !isAcousticEchoCancelerSupported()) {
            if (AudioEffect.EFFECT_TYPE_NS.equals(uuid) && isNoiseSuppressorSupported()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean isEffectTypeAvailable(UUID uuid) {
        AudioEffect.Descriptor[] availableEffects = getAvailableEffects();
        if (availableEffects == null) {
            return false;
        }
        for (AudioEffect.Descriptor descriptor : availableEffects) {
            if (descriptor.type.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public boolean setAEC(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAEC(");
        sb.append(z);
        sb.append(")");
        RXLogging.i("WebRtcAudioEffects", StringBuilderCache.release(sb));
        if (!canUseAcousticEchoCanceler()) {
            RXLogging.w("WebRtcAudioEffects", "Platform AEC is not supported");
            this.shouldEnableAec = false;
            return false;
        }
        if (this.aec != null && z != this.shouldEnableAec) {
            RXLogging.e("WebRtcAudioEffects", "Platform AEC state can't be modified while recording");
            return false;
        }
        this.shouldEnableAec = z;
        return true;
    }

    public boolean setNS(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNS(");
        sb.append(z);
        sb.append(")");
        RXLogging.i("WebRtcAudioEffects", StringBuilderCache.release(sb));
        if (!canUseNoiseSuppressor()) {
            RXLogging.w("WebRtcAudioEffects", "Platform NS is not supported");
            this.shouldEnableNs = false;
            return false;
        }
        if (this.ns != null && z != this.shouldEnableNs) {
            RXLogging.e("WebRtcAudioEffects", "Platform NS state can't be modified while recording");
            return false;
        }
        this.shouldEnableNs = z;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void enable(int r15) throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.webrtc.WebRtcAudioEffects.enable(int):void");
    }
}
