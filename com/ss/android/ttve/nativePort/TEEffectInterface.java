package com.ss.android.ttve.nativePort;

import X.C1765120vvP;
import X.InterfaceC1756340vhF;
import X.InterfaceC1761460vpV;
import X.InterfaceC1761630vpm;
import X.InterfaceC1762970vrw;
import X.InterfaceC1763360vsZ;
import X.InterfaceC1763440vsh;
import X.InterfaceC1763560vst;
import X.InterfaceC1763730vtA;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.vesdk.VEBachAlgorithmCallback;
import java.util.List;

/* loaded from: classes30.dex */
public class TEEffectInterface {
    public TEEffectCallback mEffectCallback = new TEEffectCallback();
    public volatile long mHandle;

    private native int nativeCallEffectInterface(long j, long j2);

    private native Object nativeCallEffectInterfaceWithObjectResult(long j, long j2);

    private native int nativeCallEffectInterfaceWithResult(long j, long j2, long j3);

    private native int nativeSetEffectCallback(long j, TEEffectCallback tEEffectCallback);

    public void unregBachAlgorithmCallback() {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.unregBachAlgorithmCallback();
        }
    }

    private void setEffectCallback() {
        if (this.mEffectCallback != null) {
            nativeSetEffectCallback(this.mHandle, this.mEffectCallback);
        }
    }

    public void release() {
        C1765120vvP.LJI("TEEffectInterface", "release...");
        this.mEffectCallback = null;
        this.mHandle = 0L;
    }

    public void regBachAlgorithmCallback(List<VEBachAlgorithmCallback> list) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.regBachAlgorithmCallback(list);
        }
    }

    public void setARTextBitmapCallback(InterfaceC1756340vhF interfaceC1756340vhF) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setARTextBitmapCallback(interfaceC1756340vhF);
        }
    }

    public void setARTextLimitCountCallback(InterfaceC1761460vpV interfaceC1761460vpV) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setARTextLimitCountCallback(interfaceC1761460vpV);
        }
    }

    public void setARTextParagraphContentCallback(InterfaceC1761460vpV interfaceC1761460vpV) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setARTextParagraphContentCallback(interfaceC1761460vpV);
        }
    }

    public void setEffectAlgorithmInfoCallback(InterfaceC1761630vpm interfaceC1761630vpm) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setEffectAlgorithmInfoCallback(interfaceC1761630vpm);
        }
    }

    public void setFaceDetectListener(InterfaceC1763730vtA interfaceC1763730vtA) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setFaceDetectListener(interfaceC1763730vtA);
        }
    }

    public void setFaceInfoCallback(InterfaceC1763360vsZ interfaceC1763360vsZ) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setFaceInfoCallback(interfaceC1763360vsZ);
        }
    }

    public void setLandMarkDetectCallback(InterfaceC1763560vst interfaceC1763560vst) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setLandmarkDetectListener(interfaceC1763560vst);
        }
    }

    public void setSmartBeautyCallback(InterfaceC1763440vsh interfaceC1763440vsh) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setOnSmartBeautyListener(interfaceC1763440vsh);
        }
    }

    public void setStickerRequestCallback(IStickerRequestCallback iStickerRequestCallback) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setStickerRequestCallback(iStickerRequestCallback);
        }
    }

    public TEEffectInterface(long j) {
        this.mHandle = j;
        setEffectCallback();
    }

    public void setSkeletonDetectCallback(InterfaceC1762970vrw interfaceC1762970vrw) {
        TEEffectCallback tEEffectCallback = this.mEffectCallback;
        if (tEEffectCallback != null) {
            tEEffectCallback.setSkeletonDetectCallback(interfaceC1762970vrw);
        } else {
            C1765120vvP.LIZJ("TEEffectInterface", "setSkeletonDetectCallback failed");
        }
    }

    public int callEffectInterface(TEBundle tEBundle) {
        if (this.mHandle == 0) {
            C1765120vvP.LJIIIIZZ("TEEffectInterface", "callEffectInterface, but mHandle is invalid.");
            return -1;
        }
        int iNativeCallEffectInterface = nativeCallEffectInterface(this.mHandle, tEBundle.getHandle());
        tEBundle.recycle();
        return iNativeCallEffectInterface;
    }

    public Object callEffectInterfaceWithResult(TEBundle tEBundle) {
        if (this.mHandle == 0) {
            C1765120vvP.LJIIIIZZ("TEEffectInterface", "callEffectInterfaceWithResult, but mHandle is invalid.");
            return null;
        }
        Object objNativeCallEffectInterfaceWithObjectResult = nativeCallEffectInterfaceWithObjectResult(this.mHandle, tEBundle.getHandle());
        tEBundle.recycle();
        return objNativeCallEffectInterfaceWithObjectResult;
    }

    public int callEffectInterfaceWithResult(TEBundle tEBundle, TEBundle tEBundle2) {
        if (this.mHandle == 0) {
            C1765120vvP.LJIIIIZZ("TEEffectInterface", "callEffectInterfaceWithResult, but mHandle is invalid.");
            return -1;
        }
        int iNativeCallEffectInterfaceWithResult = nativeCallEffectInterfaceWithResult(this.mHandle, tEBundle.getHandle(), tEBundle2.getHandle());
        tEBundle.recycle();
        return iNativeCallEffectInterfaceWithResult;
    }
}
