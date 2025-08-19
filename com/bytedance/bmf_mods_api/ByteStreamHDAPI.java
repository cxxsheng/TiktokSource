package com.bytedance.bmf_mods_api;

import android.content.Context;

/* loaded from: classes43.dex */
public interface ByteStreamHDAPI {
    void DownloadModel(Context context, ByteStreamHDConfig byteStreamHDConfig);

    void Free();

    ByteStreamHDInfo GetReport();

    int GetResult();

    int Init(int i, int i2, int i3, int i4, int i5, String str, String str2, ByteStreamHDConfig byteStreamHDConfig);

    int ProcessTexture(int i, boolean z, int i2, int i3, float[] fArr, int i4, boolean z2, int i5, int i6);

    void SetDownloadCallback(ByteStreamHDCallbackAPI byteStreamHDCallbackAPI);
}
