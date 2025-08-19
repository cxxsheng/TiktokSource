package com.hihonor.android.magicx.media.audio.interfaces;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.android.magicx.media.audio.utils.LogUtils;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes43.dex */
public class EnhancedDeviceInfo {
    public static BluetoothAdapter mBluetoothAdapter;
    public static BluetoothDevice mBluetoothDevice;
    public AudioManager mAudioManager;
    public Context mContext;
    public int mDeviceType;
    public static final Object LOCK_ISKARAOKE_SUPPORTED = new Object();
    public static final Object LOCK_ISFULLBAND_RECORD_SUPPORTED = new Object();

    private void createAudioManager() {
        if (this.mAudioManager == null) {
            Object systemService = this.mContext.getSystemService("audio");
            if (systemService instanceof AudioManager) {
                this.mAudioManager = (AudioManager) systemService;
            }
        }
    }

    public static boolean isBluetoothFBRecording() {
        boolean z = false;
        try {
            boolean z2 = true;
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(BluetoothDevice.class.getMethod("getMetadata", Integer.TYPE), mBluetoothDevice, new Object[]{10005});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof byte[]) {
                byte[] bArr = (byte[]) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                if (bArr.length > 0) {
                    if (bArr[0] == 0) {
                        z2 = false;
                    }
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isBluetoothFBRecording byteArray[0]=");
                        sb.append((int) bArr[0]);
                        LogUtils.info("HnAudioEngine.EnhancedDeviceInfo", StringBuilderCache.release(sb));
                        return z2;
                    } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                        z = z2;
                        LogUtils.error("HnAudioEngine.EnhancedDeviceInfo", "isBluetoothFBRecording Exception");
                        return z;
                    } catch (NoSuchMethodException unused2) {
                        z = z2;
                        LogUtils.error("HnAudioEngine.EnhancedDeviceInfo", "No Such Method getMetadata");
                        return z;
                    }
                }
            }
            return false;
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused3) {
        } catch (NoSuchMethodException unused4) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isFullbandRecordSupported() {
        /*
            r5 = this;
            java.lang.Object r4 = com.hihonor.android.magicx.media.audio.interfaces.EnhancedDeviceInfo.LOCK_ISFULLBAND_RECORD_SUPPORTED
            monitor-enter(r4)
            int r1 = r5.mDeviceType     // Catch: java.lang.Throwable -> L45
            r0 = 3
            if (r1 == r0) goto L19
            r0 = 4
            r3 = 0
            if (r1 == r0) goto L24
            r0 = 8
            if (r1 == r0) goto L1b
            r0 = 11
            if (r1 == r0) goto L19
            r0 = 22
            if (r1 == r0) goto L19
            goto L24
        L19:
            r3 = 1
            goto L24
        L1b:
            r5.createAudioManager()     // Catch: java.lang.Throwable -> L45
            android.media.AudioManager r0 = r5.mAudioManager     // Catch: java.lang.Throwable -> L45
            boolean r3 = getBluetoothFBEnable(r0)     // Catch: java.lang.Throwable -> L45
        L24:
            java.lang.String r2 = "HnAudioEngine.EnhancedDeviceInfo"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "mDeviceType="
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            int r0 = r5.mDeviceType     // Catch: java.lang.Throwable -> L45
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = ",isFbRecordSupported="
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            r1.append(r3)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L45
            com.hihonor.android.magicx.media.audio.utils.LogUtils.info(r2, r0)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L45
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.android.magicx.media.audio.interfaces.EnhancedDeviceInfo.isFullbandRecordSupported():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isKaraokeSupported() {
        /*
            r5 = this;
            java.lang.Object r4 = com.hihonor.android.magicx.media.audio.interfaces.EnhancedDeviceInfo.LOCK_ISKARAOKE_SUPPORTED
            monitor-enter(r4)
            int r1 = r5.mDeviceType     // Catch: java.lang.Throwable -> L45
            r0 = 3
            if (r1 == r0) goto L19
            r0 = 4
            if (r1 == r0) goto L19
            r0 = 8
            if (r1 == r0) goto L1b
            r0 = 11
            if (r1 == r0) goto L19
            r0 = 22
            if (r1 == r0) goto L19
            r3 = 0
            goto L24
        L19:
            r3 = 1
            goto L24
        L1b:
            r5.createAudioManager()     // Catch: java.lang.Throwable -> L45
            android.media.AudioManager r0 = r5.mAudioManager     // Catch: java.lang.Throwable -> L45
            boolean r3 = getBluetoothFBEnable(r0)     // Catch: java.lang.Throwable -> L45
        L24:
            java.lang.String r2 = "HnAudioEngine.EnhancedDeviceInfo"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "mDeviceType="
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            int r0 = r5.mDeviceType     // Catch: java.lang.Throwable -> L45
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = ",isDeviceSupported="
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            r1.append(r3)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L45
            com.hihonor.android.magicx.media.audio.utils.LogUtils.info(r2, r0)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L45
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.android.magicx.media.audio.interfaces.EnhancedDeviceInfo.isKaraokeSupported():boolean");
    }

    public static boolean getBluetoothFBEnable(AudioManager audioManager) {
        mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        AudioDeviceInfo[] devices = new AudioDeviceInfo[0];
        if (audioManager != null) {
            devices = audioManager.getDevices(2);
        }
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (audioDeviceInfo.getType() == 8) {
                mBluetoothDevice = mBluetoothAdapter.getRemoteDevice(audioDeviceInfo.getAddress());
            }
        }
        if (mBluetoothDevice == null) {
            return false;
        }
        return isBluetoothFBRecording();
    }

    public EnhancedDeviceInfo(Context context, int i) {
        this.mContext = context;
        this.mDeviceType = i;
    }
}
