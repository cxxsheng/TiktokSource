package com.bytedance.bmf_mods_api;

import android.content.Context;
import java.util.Map;

/* loaded from: classes8.dex */
public class NoiseDetectAPIDefault implements NoiseDetectAPI {
    @Override // com.bytedance.bmf_mods_api.NoiseDetectAPI
    public final void DownloadModel(Context context, Map<String, String> map) {
    }

    @Override // com.bytedance.bmf_mods_api.NoiseDetectAPI
    public final void Free() {
    }

    @Override // com.bytedance.bmf_mods_api.NoiseDetectAPI
    public final int Init(int i, int i2, boolean z, String str) {
        return -1;
    }

    @Override // com.bytedance.bmf_mods_api.NoiseDetectAPI
    public final float Process(int i, int i2, int i3) {
        return 0.0f;
    }

    @Override // com.bytedance.bmf_mods_api.NoiseDetectAPI
    public final void SetCallback(NoiseDetectCallbackAPI noiseDetectCallbackAPI) {
    }
}
