package com.ss.texturerender.effect;

import O.O;
import X.C1FA5;
import X.C2272161Dpr;
import X.InterfaceC2272151Dpq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.SharpenBaseWrapper;
import com.ss.texturerender.TextureRenderHelper;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: classes46.dex */
public class BMFAdaptiveSharpenDirectInvokeWrapper extends SharpenBaseWrapper {
    public int bmflogCount;
    public InterfaceC2272151Dpq mSharpenObject;
    public int mTexType;

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int GetAdaptiveSharpenOutput() {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        return interfaceC2272151Dpq.GetResult();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public void ReleaseAdaptiveSharpen() {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq != null) {
            interfaceC2272151Dpq.Free();
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "ReleaseAdaptiveSharpen");
        }
        this.mSharpenObject = null;
    }

    public BMFAdaptiveSharpenDirectInvokeWrapper(int i) {
        this.mTexType = i;
        TextureRenderLog.i(i, this.LOG_TAG, "new BMFAdaptiveSharpenWrapper");
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods_lite.Sharpen");
            if (clzUsingPluginLoader != null) {
                this.mSharpenObject = (InterfaceC2272151Dpq) clzUsingPluginLoader.newInstance();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.BMFAdaptiveSharpenDirectInvokeWrapper", "<i", "java/lang/Exception", ProfileManager.VERSION);
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, O.C("AdaptiveSharpen get fail:", e.toString()));
            this.mSharpenObject = null;
        }
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenProcess(int i, int i2, int i3) {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        int iProcessTexture = interfaceC2272151Dpq.ProcessTexture(i, i2, i3);
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessTexture == 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sharpen sucess");
            this.bmflogCount = 0;
            return iProcessTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenDirectDraw(int i, int i2, int i3, int[] iArr) {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        int iProcessTexture = interfaceC2272151Dpq.ProcessTexture(i, i2, i3, new C2272161Dpr(iArr));
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessTexture == 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "Sharpen DirectDraw successful");
            this.bmflogCount = 0;
            return iProcessTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z) {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        int iProcessOesTexture = interfaceC2272151Dpq.ProcessOesTexture(i, i2, i3, fArr3, new C1FA5(fArr, fArr2, z));
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessOesTexture == 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sharpen oes sucess");
            this.bmflogCount = 0;
            return iProcessOesTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessOesTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenOesDirectDraw(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, int[] iArr) {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        int iProcessOesTexture = interfaceC2272151Dpq.ProcessOesTexture(i, i2, i3, fArr3, new C1FA5(fArr, fArr2, z), new C2272161Dpr(iArr));
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessOesTexture == 0) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "Sharpen Oes DirectDraw successful");
            this.bmflogCount = 0;
            return iProcessOesTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessOesTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenProcess(int i, int i2, int i3, float f, float f2, float f3, boolean z, float f4, float f5) {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        int iProcessTexture = interfaceC2272151Dpq.ProcessTexture(i, i2, i3, f, f2, f3, z, f4, f5);
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessTexture == 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sharpen dy adjust param sucess");
            this.bmflogCount = 0;
            return iProcessTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenDirectDraw(int i, int i2, int i3, float f, float f2, float f3, boolean z, float f4, float f5, int[] iArr) {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        int iProcessTexture = interfaceC2272151Dpq.ProcessTexture(i, i2, i3, f, f2, f3, z, f4, f5, new C2272161Dpr(iArr));
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessTexture == 0) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "Sharpen DirectDraw successful");
            this.bmflogCount = 0;
            return iProcessTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int InitAdaptiveSharpen(int i, int i2, int i3, int i4, String str, float f, float f2, float f3, boolean z, float f4, float f5) {
        Integer numValueOf;
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq != null && (numValueOf = Integer.valueOf(interfaceC2272151Dpq.Init(i, i2, i3, i4, str, f, f2, f3, z, f4, f5))) != null) {
            if (numValueOf.intValue() == 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "bmfSharpTexture init success");
            }
            return numValueOf.intValue();
        }
        return -1;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, float f, float f2, float f3, boolean z2, float f4, float f5) {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        int iProcessOesTexture = interfaceC2272151Dpq.ProcessOesTexture(i, i2, i3, fArr3, f, f2, f3, z2, f4, f5, new C1FA5(fArr, fArr2, z));
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessOesTexture == 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sharpen  dy adjust param oes sucess");
            this.bmflogCount = 0;
            return iProcessOesTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessOesTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenOesDirectDraw(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, float f, float f2, float f3, boolean z2, float f4, float f5, int[] iArr) {
        InterfaceC2272151Dpq interfaceC2272151Dpq = this.mSharpenObject;
        if (interfaceC2272151Dpq == null) {
            return -1;
        }
        int iProcessOesTexture = interfaceC2272151Dpq.ProcessOesTexture(i, i2, i3, fArr3, f, f2, f3, z2, f4, f5, new C1FA5(fArr, fArr2, z), new C2272161Dpr(iArr));
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessOesTexture == 0) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "Sharpen Oes DirectDraw successful");
            this.bmflogCount = 0;
            return iProcessOesTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessOesTexture;
    }
}
