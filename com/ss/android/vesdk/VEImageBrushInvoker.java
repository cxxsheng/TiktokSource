package com.ss.android.vesdk;

import X.InterfaceC1777720wFj;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEImageBrushInterface;
import com.ss.android.ttve.nativePort.TEImageInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public class VEImageBrushInvoker implements InterfaceC1777720wFj {
    public TEImageBrushInterface mNativeBrushHandler;

    public void endStickerBrush() {
        this.mNativeBrushHandler.endStickerBrush();
    }

    public int addBrushSticker(String str) {
        return this.mNativeBrushHandler.addBrushSticker(str);
    }

    public void beginStickerBrush(int i) {
        this.mNativeBrushHandler.beginStickerBrush(i);
    }

    public void clearBursh(String str) {
        this.mNativeBrushHandler.clearBursh(str);
    }

    public void clearStickerBrush(int i) {
        this.mNativeBrushHandler.clearStickerBrush(i);
    }

    public String getStickerBrushState(int i) {
        return this.mNativeBrushHandler.getStickerBrushState(i);
    }

    public void setEraseMattingMask(String str) {
        this.mNativeBrushHandler.setEraseMattingMask(str);
    }

    public void setStickerBrushParams(String str) {
        this.mNativeBrushHandler.setStickerBrushParams(str);
    }

    public void setStickerBrushResource(String str) {
        this.mNativeBrushHandler.setStickerBrushResource(str);
    }

    public int removeMagnifier(Boolean bool) {
        return this.mNativeBrushHandler.removeMagnifier(bool.booleanValue());
    }

    public VEImageBrushInvoker(VEImage vEImage) {
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        Intrinsics.checkNotNull(tEImageInterface);
        this.mNativeBrushHandler = new TEImageBrushInterface(tEImageInterface.getNativeHandler());
    }

    public void setSmartMattingMask(String str, int i) {
        this.mNativeBrushHandler.setSmartMattingMask(str, i);
    }

    public void enableEraseMatting(String str, Boolean bool) {
        this.mNativeBrushHandler.enableEraseMatting(str, bool.booleanValue());
    }

    public void enableImageMatting(String str, Boolean bool) {
        this.mNativeBrushHandler.enableImageMatting(str, bool.booleanValue());
    }

    public void undoRedoBursh(String str, Boolean bool) {
        this.mNativeBrushHandler.undoRedoBursh(str, bool.booleanValue());
    }

    public void undoRedoStickerBrush(Boolean bool, int i) {
        this.mNativeBrushHandler.undoRedoStickerBrush(bool.booleanValue(), i);
    }

    public void setEffectTextureCachePathAndSize(String str, int i, int i2) {
        this.mNativeBrushHandler.setEffectTextureCachePathAndSize(str, i, i2);
    }

    public void setPaintBrushEnable(String str, String str2, Boolean bool) {
        this.mNativeBrushHandler.setPaintBrushEnable(str, str2, bool.booleanValue());
    }

    public int updateMagnifier(Float f, Float f2, Float f3, Boolean bool) {
        return this.mNativeBrushHandler.updateMagnifier(f.floatValue(), f2.floatValue(), f3.floatValue(), bool.booleanValue());
    }

    public Boolean isBrushOverlapped(String str, Float f, Float f2, Float f3, Float f4) {
        return Boolean.valueOf(this.mNativeBrushHandler.isBrushOverlapped(str, f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue()));
    }

    public void setStrokeRgba(String str, Float f, Float f2, Float f3, Float f4, Long l) {
        this.mNativeBrushHandler.setStrokeRgba(str, f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue(), l.longValue());
    }

    public void setPaintParams(String str, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, int i) {
        String strRelease = "";
        if (f.floatValue() >= 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append("strokeSize:$strokeSize;");
            strRelease = StringBuilderCache.release(sb);
        }
        if (f2.floatValue() >= 0.0f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("strokeStep:$strokeStep;");
            strRelease = StringBuilderCache.release(sb2);
        }
        if (f3.floatValue() >= 0.0f) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("featherSize:$featherSize;");
            strRelease = StringBuilderCache.release(sb3);
        }
        if (f4.floatValue() >= 0.0f) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append("speedInfluence:$speedInfluence;");
            strRelease = StringBuilderCache.release(sb4);
        }
        if (f5.floatValue() >= 0.0f) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append("R:$R;");
            strRelease = StringBuilderCache.release(sb5);
        }
        if (f6.floatValue() >= 0.0f) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease);
            sb6.append("G:$G;");
            strRelease = StringBuilderCache.release(sb6);
        }
        if (f7.floatValue() >= 0.0f) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(strRelease);
            sb7.append("B:$B;");
            strRelease = StringBuilderCache.release(sb7);
        }
        if (f8.floatValue() >= 0.0f) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(strRelease);
            sb8.append("A:$A;");
            strRelease = StringBuilderCache.release(sb8);
        }
        if (i >= 0) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(strRelease);
            sb9.append("type:$type;");
            strRelease = StringBuilderCache.release(sb9);
        }
        this.mNativeBrushHandler.setPaintParams(str, strRelease);
    }
}
