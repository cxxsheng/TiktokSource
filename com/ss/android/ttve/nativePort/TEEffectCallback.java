package com.ss.android.ttve.nativePort;

import X.C1762600vrL;
import X.C1762660vrR;
import X.C1762850vrk;
import X.C1764190vtu;
import X.C1765120vvP;
import X.InterfaceC1756340vhF;
import X.InterfaceC1761460vpV;
import X.InterfaceC1761630vpm;
import X.InterfaceC1762840vrj;
import X.InterfaceC1762970vrw;
import X.InterfaceC1763360vsZ;
import X.InterfaceC1763440vsh;
import X.InterfaceC1763560vst;
import X.InterfaceC1763730vtA;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.vesdk.VEBachAlgorithmCallback;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.faceinfo.VEFaceAttributeInfo;
import com.ss.android.vesdk.faceinfo.VEFaceDetectInfo;
import com.ss.android.vesdk.faceinfo.VESkeletonInfo;
import com.ss.android.vesdk.model.BefTextLayout;
import com.ss.android.vesdk.model.BefTextLayoutResult;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes30.dex */
public class TEEffectCallback {
    public final boolean fixCrashOpt = VEConfigCenter.getInstance().getValue("veabtest_fix_crash_opt", false).booleanValue();
    public InterfaceC1756340vhF mARTextBitmapCallback;
    public InterfaceC1761460vpV mARTextCallback;
    public InterfaceC1761460vpV mARTextLimitCountCallback;
    public List<VEBachAlgorithmCallback> mBachAlgorithmCallbacks;
    public InterfaceC1761630vpm mEffectAlgorithmCallback;
    public InterfaceC1763730vtA mFaceDetectListener;
    public InterfaceC1763360vsZ mFaceInfoCallback;
    public InterfaceC1763560vst mLandMarkDetectCallback;
    public byte[][] mResult;
    public InterfaceC1762970vrw mSkeletonDetectCallback;
    public InterfaceC1763440vsh mSmartBeautyListener;
    public IStickerRequestCallback mStickerRequestCallback;

    public void setEffectAlgorithmInfoCallback(InterfaceC1761630vpm interfaceC1761630vpm) {
    }

    public void setOnSmartBeautyListener(InterfaceC1763440vsh interfaceC1763440vsh) {
    }

    public void unregBachAlgorithmCallback() {
        this.mBachAlgorithmCallbacks = null;
    }

    public void regBachAlgorithmCallback(List<VEBachAlgorithmCallback> list) {
        this.mBachAlgorithmCallbacks = list;
    }

    public void setARTextBitmapCallback(InterfaceC1756340vhF interfaceC1756340vhF) {
        this.mARTextBitmapCallback = interfaceC1756340vhF;
    }

    public void setARTextLimitCountCallback(InterfaceC1761460vpV interfaceC1761460vpV) {
        this.mARTextLimitCountCallback = interfaceC1761460vpV;
    }

    public void setARTextParagraphContentCallback(InterfaceC1761460vpV interfaceC1761460vpV) {
        this.mARTextCallback = interfaceC1761460vpV;
    }

    public void setFaceDetectListener(InterfaceC1763730vtA interfaceC1763730vtA) {
        this.mFaceDetectListener = interfaceC1763730vtA;
    }

    public void setFaceInfoCallback(InterfaceC1763360vsZ interfaceC1763360vsZ) {
        this.mFaceInfoCallback = interfaceC1763360vsZ;
    }

    public void setLandmarkDetectListener(InterfaceC1763560vst interfaceC1763560vst) {
        this.mLandMarkDetectCallback = interfaceC1763560vst;
    }

    public void setSkeletonDetectCallback(InterfaceC1762970vrw interfaceC1762970vrw) {
        this.mSkeletonDetectCallback = interfaceC1762970vrw;
    }

    public void setStickerRequestCallback(IStickerRequestCallback iStickerRequestCallback) {
        this.mStickerRequestCallback = iStickerRequestCallback;
    }

    public ByteBuffer nativeCallbackWithResult(byte[][] bArr, int i) {
        if (i == 4) {
            if (this.mARTextBitmapCallback == null) {
                C1765120vvP.LIZJ("TEEffectCallback", "artext bitmap listener is null");
                return null;
            }
            if (bArr == null) {
                return null;
            }
            boolean z = false;
            C1764190vtu c1764190vtu = new C1764190vtu(bArr[0]);
            BefTextLayout befTextLayout = new BefTextLayout();
            befTextLayout.setCharSize(c1764190vtu.LIZJ());
            befTextLayout.setLetterSpacing(c1764190vtu.LIZJ());
            befTextLayout.setLineWidth(c1764190vtu.LIZJ());
            befTextLayout.setLineHeight(c1764190vtu.LIZIZ());
            befTextLayout.setTextAlign(c1764190vtu.LIZJ());
            befTextLayout.setTextIndent(c1764190vtu.LIZJ());
            befTextLayout.setSplit(c1764190vtu.LIZJ());
            befTextLayout.setLineCount(c1764190vtu.LIZJ());
            befTextLayout.setTextColor(c1764190vtu.LIZJ());
            befTextLayout.setBackColor(c1764190vtu.LIZJ());
            if (1 == c1764190vtu.LIZJ()) {
                z = true;
            }
            befTextLayout.setPlaceholder(z);
            befTextLayout.setFamilyName(c1764190vtu.LJFF());
            String strLJFF = c1764190vtu.LJFF();
            if (strLJFF == null) {
                C1765120vvP.LIZJ("TEEffectCallback", "Read content failed.");
                return null;
            }
            BefTextLayoutResult befTextLayoutResultOnBefTextLayoutResult = this.mARTextBitmapCallback.onBefTextLayoutResult(strLJFF, befTextLayout);
            if (befTextLayoutResultOnBefTextLayoutResult != null) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(befTextLayoutResultOnBefTextLayoutResult.getBitmap().getByteCount());
                befTextLayoutResultOnBefTextLayoutResult.getBitmap().copyPixelsToBuffer(byteBufferAllocate);
                C1762660vrR c1762660vrR = new C1762660vrR(befTextLayoutResultOnBefTextLayoutResult.getBitmap().getByteCount() + 16);
                c1762660vrR.LJII(befTextLayoutResultOnBefTextLayoutResult.getWidth());
                c1762660vrR.LJII(befTextLayoutResultOnBefTextLayoutResult.getHeight());
                c1762660vrR.LJII(befTextLayoutResultOnBefTextLayoutResult.getLineCount());
                c1762660vrR.LJII(befTextLayoutResultOnBefTextLayoutResult.getBitmap().getByteCount());
                c1762660vrR.LIZJ.put(byteBufferAllocate.array());
                c1762660vrR.LIZJ.rewind();
                return c1762660vrR.LIZJ;
            }
        }
        return null;
    }

    public void nativeCallback(byte[][] bArr, int i) {
        switch (i) {
            case 0:
                InterfaceC1763360vsZ interfaceC1763360vsZ = this.mFaceInfoCallback;
                if (interfaceC1763360vsZ == null) {
                    C1765120vvP.LIZJ("TEEffectCallback", "face info callback is null");
                    break;
                } else {
                    C1762850vrk c1762850vrk = (C1762850vrk) interfaceC1763360vsZ;
                    if (bArr == null) {
                        Iterator it = ((CopyOnWriteArrayList) c1762850vrk.LIZ.c).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1762840vrj) it.next()).LIZ(null, null);
                        }
                        break;
                    } else {
                        c1762850vrk.getClass();
                        VEFaceAttributeInfo vEFaceAttributeInfo = new VEFaceAttributeInfo();
                        vEFaceAttributeInfo.setParcelWrapper(new C1764190vtu(bArr[0]));
                        vEFaceAttributeInfo.readFromParcel();
                        VEFaceDetectInfo vEFaceDetectInfo = new VEFaceDetectInfo();
                        vEFaceDetectInfo.setParcelWrapper(new C1764190vtu(bArr[1]));
                        vEFaceDetectInfo.readFromParcel();
                        Iterator it2 = ((CopyOnWriteArrayList) c1762850vrk.LIZ.c).iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC1762840vrj) it2.next()).LIZ(vEFaceAttributeInfo, vEFaceDetectInfo);
                        }
                        break;
                    }
                }
            case 1:
                if (this.mFaceDetectListener == null) {
                    C1765120vvP.LIZJ("TEEffectCallback", "detect listener is null");
                    break;
                } else if (bArr != null) {
                    C1764190vtu c1764190vtu = new C1764190vtu(bArr[0]);
                    c1764190vtu.LIZJ();
                    c1764190vtu.LIZJ();
                    this.mFaceDetectListener.getClass();
                    break;
                }
                break;
            case 3:
                if (this.mLandMarkDetectCallback == null) {
                    C1765120vvP.LIZJ("TEEffectCallback", "detect listener is null");
                    break;
                } else if (bArr != null) {
                    this.mLandMarkDetectCallback.LIZ(new C1764190vtu(bArr[0]).LIZ());
                    break;
                }
                break;
            case 5:
                if (this.mARTextCallback == null) {
                    C1765120vvP.LIZJ("TEEffectCallback", "artext content listener is null");
                    break;
                } else if (bArr != null && bArr.length != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("artext param.length is ");
                    sb.append(bArr.length);
                    C1765120vvP.LJI("TEEffectCallback", StringBuilderCache.release(sb));
                    String[] strArr = new String[bArr.length];
                    for (int i2 = 0; i2 < bArr.length; i2++) {
                        strArr[i2] = new C1764190vtu(bArr[i2]).LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("artext param[");
                        sb2.append(i2);
                        sb2.append("] ");
                        sb2.append(strArr[i2]);
                        sb2.append(", ");
                        sb2.append(bArr[i2].length);
                        C1765120vvP.LJI("TEEffectCallback", StringBuilderCache.release(sb2));
                    }
                    this.mARTextCallback.onContentResult(strArr);
                    break;
                } else {
                    C1765120vvP.LIZJ("TEEffectCallback", "artext param is null");
                    break;
                }
                break;
            case 6:
                if (this.mStickerRequestCallback == null) {
                    C1765120vvP.LIZJ("TEEffectCallback", "sticker request callback listener is null");
                    break;
                } else if (bArr != null) {
                    C1764190vtu c1764190vtu2 = new C1764190vtu(bArr[0]);
                    boolean zLIZ = c1764190vtu2.LIZ();
                    long jLongValue = c1764190vtu2.LJ().longValue();
                    if (this.fixCrashOpt) {
                        IStickerRequestCallback iStickerRequestCallback = this.mStickerRequestCallback;
                        if (iStickerRequestCallback != null) {
                            iStickerRequestCallback.onStickerRequested(jLongValue, zLIZ);
                            break;
                        }
                    } else {
                        this.mStickerRequestCallback.onStickerRequested(jLongValue, zLIZ);
                        break;
                    }
                }
                break;
            case 7:
                List<VEBachAlgorithmCallback> list = this.mBachAlgorithmCallbacks;
                if (list == null) {
                    C1765120vvP.LIZJ("TEEffectCallback", "bach algorithm callbacks is null");
                    break;
                } else {
                    Iterator<VEBachAlgorithmCallback> it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (it3.next().LIZ == VEBachAlgorithmCallback.VEBachAlgorithmType.AFTER_EFFECT) {
                            C1764190vtu c1764190vtu3 = new C1764190vtu(bArr[0]);
                            C1762600vrL c1762600vrL = new C1762600vrL();
                            c1762600vrL.LIZ = c1764190vtu3;
                            c1762600vrL.LIZ();
                            break;
                        }
                    }
                    break;
                }
            case 8:
                C1765120vvP.LIZJ("TEEffectCallback", "effect algorithm listener is null");
                break;
            case 9:
                InterfaceC1762970vrw interfaceC1762970vrw = this.mSkeletonDetectCallback;
                if (interfaceC1762970vrw != null) {
                    interfaceC1762970vrw.LIZ(VESkeletonInfo.convert(bArr));
                    break;
                }
                break;
            case 10:
                if (this.mARTextLimitCountCallback == null) {
                    C1765120vvP.LIZJ("TEEffectCallback", "artext limit callback is null");
                    break;
                } else if (bArr == null) {
                    C1765120vvP.LIZJ("TEEffectCallback", "artext limit param is null");
                    break;
                } else {
                    this.mARTextLimitCountCallback.LIZ(new C1764190vtu(bArr[0]).LIZJ());
                    break;
                }
        }
    }
}
