package com.ss.texturerender;

import com.ss.texturerender.effect.PicoTextureObj;
import java.util.HashMap;

/* loaded from: classes47.dex */
public interface VideoSurfaceTexturePicoInterface {
    int[] getFovResult();

    void setIsPicoVRScene(boolean z);

    void updatePicoTextureObj(HashMap<Integer, PicoTextureObj> map);
}
