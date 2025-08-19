package com.ss.android.ugc.aweme.cjpay.helper;

import android.view.SurfaceView;
import com.bytedance.caijing.sdk.infra.base.api.face.FaceService;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes30.dex */
public interface ICJVEProvider {
    void LIZ(List<String> list, FaceService.IFaceServiceCallback<Boolean> iFaceServiceCallback);

    void LIZIZ(SurfaceView surfaceView, int i, Pair<Integer, Integer> pair);

    void initVESDK();

    void release();

    void setImage(byte[] bArr, int i, int i2);
}
