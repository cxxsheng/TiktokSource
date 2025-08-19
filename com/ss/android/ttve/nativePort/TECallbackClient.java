package com.ss.android.ttve.nativePort;

import X.C1762780vrd;
import X.C1763050vs4;
import X.C1764190vtu;
import X.C1765120vvP;
import X.C1766350vxO;
import X.C698600RLr;
import X.C698610RLs;
import X.InterfaceC1755570vg0;
import X.InterfaceC1755810vgO;
import X.InterfaceC1763130vsC;
import X.InterfaceC1763640vt1;
import X.InterfaceC1763740vtB;
import android.graphics.PointF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.nativePort.NativeCallbacks;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERectF;
import com.ss.android.vesdk.algorithm.VEBachQRCodeResult;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes30.dex */
public class TECallbackClient {
    public InterfaceC1755810vgO mCommonCallback;
    public InterfaceC1763740vtB mDisplayParamsListener;
    public NativeCallbacks.IGetFrameCallback mGetFrameCallback;
    public InterfaceC1755570vg0 mOpenGLCallback;
    public Map<String, NativeCallbacks.IGetFrameCallback> mGetFrameCallbacks = new HashMap();
    public NativeCallbacks.ICameraFrameCallback mBufferedFrameCallback = null;
    public NativeCallbacks.ICameraFrameCallback mTextureFrameCallback = null;
    public NativeCallbacks.ILensCallback mLensCallback = null;
    public NativeCallbacks.IAudioCaptureCallback mAudioCaptureCallback = null;
    public NativeCallbacks.VEDistortionInfoCallback mDistortionInfoCallback = null;
    public NativeCallbacks.AudioManagerCallback mAudioManagerCallback = null;
    public NativeCallbacks.IFrameEffectCallback mFrameEffectCallback = null;
    public InterfaceC1763130vsC mScanListener = null;
    public InterfaceC1763640vt1 mByteBufferAllocator = null;

    public void nativeCallback_onCameraFacingChangedCallback(boolean z) {
    }

    public void nativeCallback_onDisplaySizeChangedCallback(int i, int i2, int i3, int i4) {
    }

    public void setDisplayParamsListener(InterfaceC1763740vtB interfaceC1763740vtB) {
    }

    public InterfaceC1755570vg0 getOpenGLListeners() {
        return this.mOpenGLCallback;
    }

    public boolean nativeCallback_onIntercept() {
        NativeCallbacks.AudioManagerCallback audioManagerCallback = this.mAudioManagerCallback;
        if (audioManagerCallback != null) {
            return audioManagerCallback.onIntercept();
        }
        return false;
    }

    public void setAudioCaptureListener(NativeCallbacks.IAudioCaptureCallback iAudioCaptureCallback) {
        this.mAudioCaptureCallback = iAudioCaptureCallback;
    }

    public void setAudioManagerCallback(NativeCallbacks.AudioManagerCallback audioManagerCallback) {
        this.mAudioManagerCallback = audioManagerCallback;
    }

    public void setBufferedFrameListener(NativeCallbacks.ICameraFrameCallback iCameraFrameCallback) {
        this.mBufferedFrameCallback = iCameraFrameCallback;
    }

    public void setCommonCallback(InterfaceC1755810vgO interfaceC1755810vgO) {
        this.mCommonCallback = interfaceC1755810vgO;
    }

    public void setDistortionInfoCallback(NativeCallbacks.VEDistortionInfoCallback vEDistortionInfoCallback) {
        this.mDistortionInfoCallback = vEDistortionInfoCallback;
    }

    public void setFrameEffectCallback(NativeCallbacks.IFrameEffectCallback iFrameEffectCallback) {
        this.mFrameEffectCallback = iFrameEffectCallback;
    }

    public void setLensCallback(NativeCallbacks.ILensCallback iLensCallback) {
        this.mLensCallback = iLensCallback;
    }

    public void setOpenGLListeners(InterfaceC1755570vg0 interfaceC1755570vg0) {
        this.mOpenGLCallback = interfaceC1755570vg0;
    }

    public void setTextureFrameListener(NativeCallbacks.ICameraFrameCallback iCameraFrameCallback) {
        this.mTextureFrameCallback = iCameraFrameCallback;
    }

    public ByteBuffer nativeCallback_allocateBuffer(int i) {
        return nativeCallback_allocateBuffer(i, true);
    }

    public void nativeCallback_onAudioCaptureCallback(ByteBuffer byteBuffer) {
        NativeCallbacks.IAudioCaptureCallback iAudioCaptureCallback = this.mAudioCaptureCallback;
        if (iAudioCaptureCallback != null) {
            iAudioCaptureCallback.onReceive(byteBuffer);
        }
    }

    public void nativeCallback_onFrameEffectCallback(long j) {
        NativeCallbacks.IFrameEffectCallback iFrameEffectCallback = this.mFrameEffectCallback;
        if (iFrameEffectCallback != null) {
            iFrameEffectCallback.onResult(j);
        }
    }

    public void nativeCallback_onOpenGLCreate(int i) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LIZJ(i);
        }
    }

    public void nativeCallback_onOpenGLDestroy(int i) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LIZ(i);
        }
    }

    public void nativeCallback_onPreviewSurface(int i) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LIZLLL(i);
        }
    }

    public ByteBuffer nativeCallback_allocateBufferFromAllocator(int i) {
        InterfaceC1763640vt1 interfaceC1763640vt1 = this.mByteBufferAllocator;
        if (interfaceC1763640vt1 != null) {
            C1762780vrd c1762780vrd = (C1762780vrd) interfaceC1763640vt1;
            synchronized (c1762780vrd) {
                if (!c1762780vrd.LIZ.isEmpty()) {
                    ByteBuffer byteBuffer = (ByteBuffer) ((LinkedList) c1762780vrd.LIZ).get(0);
                    ((LinkedList) c1762780vrd.LIZ).remove(0);
                    return byteBuffer;
                }
                return VEFrame.allocateFrame(i);
            }
        }
        return null;
    }

    public void nativeCallback_onDistortionResult(String str, String str2) {
        NativeCallbacks.VEDistortionInfoCallback vEDistortionInfoCallback = this.mDistortionInfoCallback;
        if (vEDistortionInfoCallback != null) {
            vEDistortionInfoCallback.onResult(str, str2);
        }
    }

    public void nativeCallback_onOpenGLDrawAfter(int i, double d) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LIZIZ(d, i);
        }
    }

    public void nativeCallback_onOpenGLDrawBefore(int i, double d) {
        InterfaceC1755570vg0 interfaceC1755570vg0 = this.mOpenGLCallback;
        if (interfaceC1755570vg0 != null) {
            interfaceC1755570vg0.LJ(d);
        }
    }

    public void setGetFrameListener(NativeCallbacks.IGetFrameCallback iGetFrameCallback, String str) {
        this.mGetFrameCallbacks.put(str, iGetFrameCallback);
    }

    public void setScanListener(InterfaceC1763130vsC interfaceC1763130vsC, InterfaceC1763640vt1 interfaceC1763640vt1) {
        this.mScanListener = interfaceC1763130vsC;
        this.mByteBufferAllocator = interfaceC1763640vt1;
    }

    public ByteBuffer nativeCallback_allocateBuffer(int i, boolean z) {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        if (z) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        return byteBufferAllocateDirect.order(byteOrder);
    }

    public String nativeCallback_onStyleAudioResult(String str, String str2) {
        NativeCallbacks.AudioManagerCallback audioManagerCallback = this.mAudioManagerCallback;
        if (audioManagerCallback != null) {
            return audioManagerCallback.onResult(str, str2);
        }
        return null;
    }

    public void nativeCallback_onLensCallbackError(int i, int i2, String str) {
        NativeCallbacks.ILensCallback iLensCallback = this.mLensCallback;
        if (iLensCallback != null) {
            iLensCallback.onError(i, i2, str);
        }
    }

    public void nativeCallback_onLensCallbackSuccess(int i, float f, int i2) {
        NativeCallbacks.ILensCallback iLensCallback = this.mLensCallback;
        if (iLensCallback != null) {
            iLensCallback.onSuccess(i, f, i2);
        }
    }

    public void nativeCallback_onLensCallbackInfo(int i, int i2, int i3, String str) {
        NativeCallbacks.ILensCallback iLensCallback = this.mLensCallback;
        if (iLensCallback != null) {
            iLensCallback.onInfo(i, i2, i3, str);
        }
    }

    public void nativeCallback_onBufferedFrameCallback(ByteBuffer byteBuffer, int i, int i2, long j) {
        NativeCallbacks.ICameraFrameCallback iCameraFrameCallback = this.mBufferedFrameCallback;
        if (iCameraFrameCallback != null) {
            iCameraFrameCallback.onResult(byteBuffer, i, i2, j);
        }
    }

    public void nativeCallback_onCommonCallback(int i, int i2, float f, String str) {
        InterfaceC1755810vgO interfaceC1755810vgO = this.mCommonCallback;
        if (interfaceC1755810vgO != null) {
            if (i == VEInfo.TE_INFO_PREVIEW_SET_SURFACE_DONE || i == VEInfo.TE_INFO_PREVIEW_EFFECT_FRAME_RENDER_START || i == VEInfo.TE_INFO_PREVIEW_EFFECT_FRAME_RENDER_END || i == VEInfo.TE_INFO_PREVIEW_NO_EFFECT_FRAME_RENDER_START || i == VEInfo.TE_INFO_PREVIEW_NO_EFFECT_FRAME_RENDER_END || i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN_TRACK || i == VEInfo.TE_INFO_EFFECT_INIT_START || i == VEInfo.TE_INFO_EFFECT_INIT_FINISH) {
                try {
                    interfaceC1755810vgO.LIZ(i, i2, f, Long.parseLong(str));
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.nativePort.TECallbackClient", "nativeCallback_onCommonCallback", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    C1765120vvP.LIZLLL("TECallbackClient", "msg is not a num", e);
                }
            }
            this.mCommonCallback.onCallback(i, i2, f, str);
        }
    }

    private void nativeCallback_onScanCallback(ByteBuffer byteBuffer, byte[][] bArr, int i, int i2) {
        C1763050vs4 c1763050vs4;
        InterfaceC1763130vsC interfaceC1763130vsC = this.mScanListener;
        if (interfaceC1763130vsC != null) {
            VEFrame vEFrameCreateByteBufferFrame = null;
            if (bArr != null && bArr.length != 0) {
                ArrayList arrayList = new ArrayList(bArr.length);
                int i3 = 0;
                if (i == 12) {
                    if (i2 == 2) {
                        for (byte[] bArr2 : bArr) {
                            InterfaceC1763640vt1 interfaceC1763640vt1 = this.mByteBufferAllocator;
                            C1764190vtu c1764190vtu = new C1764190vtu(bArr2);
                            C698610RLs c698610RLs = new C698610RLs();
                            c698610RLs.LIZ = c1764190vtu.LIZJ();
                            c698610RLs.LIZIZ = c1764190vtu.LJI(c1764190vtu.LIZJ());
                            c698610RLs.LJ = c1764190vtu.LJI(c1764190vtu.LIZJ());
                            c698610RLs.LIZJ = c1764190vtu.LJI(c1764190vtu.LIZJ());
                            c698610RLs.LIZLLL = c1764190vtu.LJI(c1764190vtu.LIZJ());
                            c698610RLs.LJFF = c1764190vtu.LIZIZ();
                            VERectF vERectF = new VERectF();
                            vERectF.fX = c1764190vtu.LIZIZ();
                            vERectF.fY = c1764190vtu.LIZIZ();
                            vERectF.fWidth = c1764190vtu.LIZIZ();
                            vERectF.fHeight = c1764190vtu.LIZIZ();
                            c698610RLs.LJI = vERectF;
                            PointF pointF = new PointF();
                            pointF.x = c1764190vtu.LIZIZ();
                            pointF.y = c1764190vtu.LIZIZ();
                            c698610RLs.LJII = pointF;
                            c698610RLs.LJIIJ = c1764190vtu.LIZ();
                            int iLIZJ = c1764190vtu.LIZJ();
                            int iLIZJ2 = c1764190vtu.LIZJ();
                            if (vEFrameCreateByteBufferFrame == null && byteBuffer != null && iLIZJ > 0 && iLIZJ2 > 0) {
                                vEFrameCreateByteBufferFrame = VEFrame.createByteBufferFrame(byteBuffer, iLIZJ, iLIZJ2, 0, 0L, VEFrame.ETEPixelFormat.TEPixFmt_RGBA8, interfaceC1763640vt1);
                            }
                            c698610RLs.LJIIIIZZ = vEFrameCreateByteBufferFrame;
                            arrayList.add(c698610RLs);
                        }
                    } else {
                        VEFrame vEFrameCreateByteBufferFrame2 = null;
                        for (byte[] bArr3 : bArr) {
                            InterfaceC1763640vt1 interfaceC1763640vt12 = this.mByteBufferAllocator;
                            if (bArr3 == null) {
                                c1763050vs4 = null;
                            } else {
                                C1764190vtu c1764190vtu2 = new C1764190vtu(bArr3);
                                c1763050vs4 = new C1763050vs4();
                                c1764190vtu2.LIZJ();
                                c1764190vtu2.LIZJ();
                                c1763050vs4.LIZ = c1764190vtu2.LIZIZ();
                                new VERectF();
                                c1764190vtu2.LIZIZ();
                                c1764190vtu2.LIZIZ();
                                c1764190vtu2.LIZIZ();
                                c1764190vtu2.LIZIZ();
                                int iLIZJ3 = c1764190vtu2.LIZJ();
                                int iLIZJ4 = c1764190vtu2.LIZJ();
                                if (vEFrameCreateByteBufferFrame2 == null && byteBuffer != null && iLIZJ3 > 0 && iLIZJ4 > 0) {
                                    vEFrameCreateByteBufferFrame2 = VEFrame.createByteBufferFrame(byteBuffer, iLIZJ3, iLIZJ4, 0, 0L, VEFrame.ETEPixelFormat.TEPixFmt_RGBA8, interfaceC1763640vt12);
                                }
                                c1763050vs4.LIZIZ = vEFrameCreateByteBufferFrame2;
                            }
                            vEFrameCreateByteBufferFrame2 = c1763050vs4.LIZIZ;
                            arrayList.add(c1763050vs4);
                        }
                    }
                } else if (i != 11) {
                    if (i == 13) {
                        while (i3 < bArr.length) {
                            C1764190vtu c1764190vtu3 = new C1764190vtu(bArr[i3]);
                            C698600RLr c698600RLr = new C698600RLr();
                            c698600RLr.LIZ = c1764190vtu3.LIZIZ();
                            c698600RLr.setRetCode(c1764190vtu3.LIZJ());
                            arrayList.add(c698600RLr);
                            i3++;
                        }
                    }
                } else {
                    while (i3 < bArr.length) {
                        arrayList.add(VEBachQRCodeResult.fromCameraParcel(bArr[i3], byteBuffer));
                        i3++;
                    }
                }
                interfaceC1763130vsC.onResult(arrayList);
                return;
            }
            interfaceC1763130vsC.onResult(null);
        }
    }

    public void nativeCallback_onTextureFrameCallback(int i, float[] fArr, int i2, int i3, int i4, long j) {
        NativeCallbacks.ICameraFrameCallback iCameraFrameCallback = this.mTextureFrameCallback;
        if (iCameraFrameCallback != null) {
            iCameraFrameCallback.onResult(i, fArr, i2, i3, i4, j);
        }
    }

    public void nativeCallback_onGetFrameCallback(int[] iArr, int i, int i2, long j, boolean z, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nativeCallback_onGetFrameCallback key is ");
        sb.append(str);
        C1766350vxO.LIZLLL("TECallbackClient", StringBuilderCache.release(sb));
        if (!this.mGetFrameCallbacks.isEmpty()) {
            NativeCallbacks.IGetFrameCallback iGetFrameCallback = this.mGetFrameCallbacks.get(str);
            this.mGetFrameCallbacks.remove(str);
            if (iGetFrameCallback != null) {
                iGetFrameCallback.onResult(iArr, i, i2, j, z);
            }
        }
    }

    public void nativeCallback_onGetFrameCallback(String str, int i, int i2, long j, boolean z, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetFrameCallback texDesc=");
        sb.append(str);
        sb.append(", isEffect=");
        sb.append(z);
        sb.append(" ,key is ");
        sb.append(str2);
        C1766350vxO.LIZLLL("TECallbackClient", StringBuilderCache.release(sb));
        if (!this.mGetFrameCallbacks.isEmpty()) {
            NativeCallbacks.IGetFrameCallback iGetFrameCallback = this.mGetFrameCallbacks.get(str2);
            this.mGetFrameCallbacks.remove(str2);
            if (iGetFrameCallback != null) {
                iGetFrameCallback.onResult(VEFrame.createTextureFrame(str, i, i2, 0, j, VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8.ordinal()), z);
            }
        }
    }
}
