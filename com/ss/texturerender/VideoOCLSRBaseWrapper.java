package com.ss.texturerender;

import android.os.Bundle;

/* loaded from: classes47.dex */
public abstract class VideoOCLSRBaseWrapper {
    public final String LOG_TAG = TextureRenderLog.getLogTag(this);

    public int GetVideoOclSrOutput() {
        return -1;
    }

    public boolean InitVideoAsyncOclSr(String str, int i, boolean z, boolean z2, int i2, int i3, String str2, int i4, int i5, int i6, String str3, String str4, Bundle bundle) {
        return false;
    }

    public boolean InitVideoOclSr(String str, int i, boolean z, int i2, int i3) {
        return false;
    }

    public boolean InitVideoOclSr(String str, int i, boolean z, String str2, int i2, int i3, int i4, String str3, String str4) {
        return false;
    }

    public boolean InitVideoOclSr(String str, int i, boolean z, boolean z2, int i2, int i3, String str2, int i4, int i5, int i6, String str3, String str4) {
        return false;
    }

    public void ReleaseVideoOclSr() {
    }

    public int VideoOclSrDirectDraw(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9, Bundle bundle, int[] iArr) {
        return -1;
    }

    public int VideoOclSrOesDirectDraw(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, Bundle bundle, int[] iArr) {
        return -1;
    }

    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) {
        return -1;
    }

    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, Bundle bundle) {
        return -1;
    }

    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, Bundle bundle) {
        return -1;
    }

    public int VideoOclSrProcess(int i, int i2, int i3, boolean z) {
        return -1;
    }

    public int VideoOclSrProcess(int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) {
        return -1;
    }

    public boolean glSrInit(String str, int i, boolean z, int i2, int i3) {
        return false;
    }

    public int videoOclSrProcess(int i, int i2, int i3, boolean z, int i4) {
        return -1;
    }
}
