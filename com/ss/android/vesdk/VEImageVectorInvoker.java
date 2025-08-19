package com.ss.android.vesdk;

import X.InterfaceC1777740wFl;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ttve.nativePort.TEImageVectorInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public class VEImageVectorInvoker implements InterfaceC1777740wFl {
    public TEImageVectorInterface mNativeVectorHandler;

    public int addVectorSticker(String str) {
        return this.mNativeVectorHandler.addVectorSticker(str);
    }

    public String getVectorCurrentGraphics(int i) {
        return this.mNativeVectorHandler.getVectorCurrentGraphics(i);
    }

    public VEImageVectorInvoker(VEImage vEImage) {
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        Intrinsics.checkNotNull(tEImageInterface);
        this.mNativeVectorHandler = new TEImageVectorInterface(tEImageInterface.getNativeHandler());
    }

    public void addVectorGraphicsWithParams(int i, String str) {
        this.mNativeVectorHandler.addVectorGraphicsWithParams(i, str, "");
    }

    public String getVectorGraphicsParamsWithId(int i, String str) {
        return this.mNativeVectorHandler.getVectorGraphicsParamsWithId(i, str);
    }

    public void removeVectorGraphicsWithId(int i, String str) {
        this.mNativeVectorHandler.removeVectorGraphicsWithId(i, str);
    }

    public void setVectorGraphicsBrushEnable(int i, Boolean bool) {
        this.mNativeVectorHandler.setVectorGraphicsBrushEnable(i, bool.booleanValue());
    }

    public void undoRedoVectorGraphics(int i, Boolean bool) {
        this.mNativeVectorHandler.setVectorGraphicsBrushEnable(i, bool.booleanValue());
    }

    public void addVectorGraphicsWithParams(int i, String str, String str2) {
        this.mNativeVectorHandler.addVectorGraphicsWithParams(i, str, str2);
    }

    public void updateVectorGraphicsParamsWithId(int i, String str, String str2, Boolean bool) {
        this.mNativeVectorHandler.updateVectorGraphicsParamsWithId(i, str, str2, bool.booleanValue());
    }
}
