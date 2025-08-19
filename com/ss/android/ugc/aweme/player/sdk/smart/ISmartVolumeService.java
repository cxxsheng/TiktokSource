package com.ss.android.ugc.aweme.player.sdk.smart;

import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;

/* loaded from: classes36.dex */
public interface ISmartVolumeService {
    void addMediaList(String str, List<SimVideoUrlModel> list, boolean z);

    float getTargetLoudness(String str, String str2);

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ISmartVolumeService get() {
            return (ISmartVolumeService) InjectedConfigManager.getConfig(ISmartVolumeService.class);
        }
    }
}
