package com.bytedance.bmf_mods_api;

import android.content.Context;

/* loaded from: classes43.dex */
public class ByteStreamHDDefault implements ByteStreamHDAPI {
    @Override // com.bytedance.bmf_mods_api.ByteStreamHDAPI
    public final void DownloadModel(Context context, ByteStreamHDConfig byteStreamHDConfig) {
    }

    @Override // com.bytedance.bmf_mods_api.ByteStreamHDAPI
    public final void Free() {
    }

    @Override // com.bytedance.bmf_mods_api.ByteStreamHDAPI
    public final int GetResult() {
        return -1;
    }

    @Override // com.bytedance.bmf_mods_api.ByteStreamHDAPI
    public final int Init(int i, int i2, int i3, int i4, int i5, String str, String str2, ByteStreamHDConfig byteStreamHDConfig) {
        return -1;
    }

    @Override // com.bytedance.bmf_mods_api.ByteStreamHDAPI
    public final int ProcessTexture(int i, boolean z, int i2, int i3, float[] fArr, int i4, boolean z2, int i5, int i6) {
        return -1;
    }

    @Override // com.bytedance.bmf_mods_api.ByteStreamHDAPI
    public final void SetDownloadCallback(ByteStreamHDCallbackAPI byteStreamHDCallbackAPI) {
    }

    @Override // com.bytedance.bmf_mods_api.ByteStreamHDAPI
    public final ByteStreamHDInfo GetReport() {
        return new ByteStreamHDInfo();
    }
}
