package com.ss.android.ugc.aweme.services.external;

import android.content.Context;
import android.util.Size;

/* loaded from: classes5.dex */
public interface IVESdkServiceForMiniApp {
    int addAudioTrack(String str, int i, int i2, int i3, int i4);

    int addImageSticker(String str, float f, float f2, float f3, float f4);

    boolean cancel();

    boolean compile(String str, Size size, IVideoEditorListener iVideoEditorListener);

    void destroy();

    int init(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, float[] fArr);

    void initVesdk(Context context, String str);

    int prepare();

    int run(String str, IVideoEditorListener iVideoEditorListener);
}
