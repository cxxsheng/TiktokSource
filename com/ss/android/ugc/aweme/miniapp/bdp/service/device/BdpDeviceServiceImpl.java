package com.ss.android.ugc.aweme.miniapp.bdp.service.device;

import android.media.AudioManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BdpDeviceServiceImpl implements BdpDeviceService {
    public final ConcurrentHashMap<Integer, AudioManager.OnModeChangedListener> a = new ConcurrentHashMap<>();

    @Override // com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService
    public final void addAudioModeChangedListener(AudioManager manager, final BdpDeviceService.AudioModeChangedListener listener) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Build.VERSION.SDK_INT >= 31) {
            this.a.put(Integer.valueOf(listener.hashCode()), new AudioManager.OnModeChangedListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.device.BdpDeviceServiceImpl$addAudioModeChangedListener$complianceBusinessAudioModeChangedListener$1
                @Override // android.media.AudioManager.OnModeChangedListener
                public final void onModeChanged(int i) {
                    listener.onModeChanged(i);
                }
            });
            manager.addOnModeChangedListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new AudioManager.OnModeChangedListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.device.BdpDeviceServiceImpl$addAudioModeChangedListener$onModeChangedListener$1
                @Override // android.media.AudioManager.OnModeChangedListener
                public final void onModeChanged(int i) {
                    listener.onModeChanged(i);
                }
            });
            return;
        }
        listener.onModeChanged(0);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService
    public final void removeOnModeChangedListener(AudioManager manager, BdpDeviceService.AudioModeChangedListener listener) {
        AudioManager.OnModeChangedListener onModeChangedListenerRemove;
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Build.VERSION.SDK_INT >= 31 && (onModeChangedListenerRemove = this.a.remove(Integer.valueOf(listener.hashCode()))) != null) {
            manager.removeOnModeChangedListener(onModeChangedListenerRemove);
        }
    }
}
