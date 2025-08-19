package com.ss.android.ttve.nativePort;

import X.AbstractC730840Set;
import X.C730820Ser;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class TENativeFileDownloader {
    public AbstractC730840Set mTaskListener;

    public static native int nativeCheckTTNetAvailable();

    private native long nativeCreateFileDownload(String str, String str2, String str3, String str4, long j, long j2, int i, int i2, int i3, boolean z, String[] strArr, int i4);

    private native void nativeDestroyFileDownload(long j);

    private native int nativeGetBufferTimeWithTimestamp(long j, int i);

    public void destroyFileDownload(long j) {
        nativeDestroyFileDownload(j);
    }

    public void onConnected(String str) {
        AbstractC730840Set abstractC730840Set = this.mTaskListener;
        if (abstractC730840Set != null) {
            ((C730820Ser) abstractC730840Set).onConnected(str);
        }
    }

    public void onFinished(String str) {
        AbstractC730840Set abstractC730840Set = this.mTaskListener;
        if (abstractC730840Set != null) {
            ((C730820Ser) abstractC730840Set).onFinished(str);
        }
    }

    public int getBufferTimeWithTimestamp(long j, int i) {
        return nativeGetBufferTimeWithTimestamp(j, i);
    }

    public void onOpenResult(String str, boolean z) {
        AbstractC730840Set abstractC730840Set = this.mTaskListener;
        if (abstractC730840Set != null) {
            ((C730820Ser) abstractC730840Set).onOpenResult(str, z);
        }
    }

    public void onProgress(String str, float f) {
        AbstractC730840Set abstractC730840Set = this.mTaskListener;
        if (abstractC730840Set != null) {
            ((C730820Ser) abstractC730840Set).onProgress(str, f);
        }
    }

    public void onError(String str, int i, int i2, String str2) {
        AbstractC730840Set abstractC730840Set = this.mTaskListener;
        if (abstractC730840Set != null) {
            ((C730820Ser) abstractC730840Set).onError(str, i, i2, str2);
        }
    }

    public void onInfo(String str, int i, int i2, float f, String str2) {
        AbstractC730840Set abstractC730840Set = this.mTaskListener;
        if (abstractC730840Set != null) {
            abstractC730840Set.LIZ(str, i, i2, f, str2);
        }
    }

    public long createFileDownload(String str, String str2, String str3, String str4, long j, long j2, int i, int i2, int i3, boolean z, HashMap<String, String> map, int i4, AbstractC730840Set abstractC730840Set) {
        String[] strArr;
        this.mTaskListener = abstractC730840Set;
        if (map != null && !map.isEmpty()) {
            strArr = new String[map.size() * 2];
            int i5 = 0;
            for (String str5 : map.keySet()) {
                int i6 = i5 + 1;
                strArr[i5] = str5;
                i5 = i6 + 1;
                strArr[i6] = map.get(str5);
            }
        } else {
            strArr = null;
        }
        return nativeCreateFileDownload(str, str2, str3, str4, j, j2, i, i2, i3, z, strArr, i4);
    }
}
