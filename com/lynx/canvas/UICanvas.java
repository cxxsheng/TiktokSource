package com.lynx.canvas;

import X.TextureViewSurfaceTextureListenerC1778620wHB;
import android.graphics.Rect;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonModule;
import com.lynx.tasm.event.LynxEventDetail;

/* loaded from: classes30.dex */
public class UICanvas extends LynxUI<TextureViewSurfaceTextureListenerC1778620wHB> {
    public String a;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final boolean dispatchEvent(LynxEventDetail lynxEventDetail) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        ((TextureViewSurfaceTextureListenerC1778620wHB) this.mView).LIZ();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void layout() {
        super.layout();
        Rect boundingClientRect = getBoundingClientRect();
        TextureViewSurfaceTextureListenerC1778620wHB textureViewSurfaceTextureListenerC1778620wHB = (TextureViewSurfaceTextureListenerC1778620wHB) this.mView;
        PlatformCanvasView platformCanvasView = textureViewSurfaceTextureListenerC1778620wHB.j;
        if (platformCanvasView != null) {
            platformCanvasView.LIZJ(textureViewSurfaceTextureListenerC1778620wHB.getWidth(), textureViewSurfaceTextureListenerC1778620wHB.getHeight(), boundingClientRect);
        }
    }

    public UICanvas(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final boolean dispatchTouch(MotionEvent motionEvent) {
        if (isUserInteractionEnabled()) {
            Rect boundingClientRect = getLynxContext().getUIBody().getBoundingClientRect();
            Rect boundingClientRect2 = getBoundingClientRect();
            PlatformCanvasView platformCanvasView = ((TextureViewSurfaceTextureListenerC1778620wHB) this.mView).j;
            if (platformCanvasView != null) {
                platformCanvasView.LIZ(motionEvent, boundingClientRect, boundingClientRect2);
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r2.getCanvasManager() != null) goto L9;
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View createView(android.content.Context r4) {
        /*
            r3 = this;
            r3.getLynxContext()
            com.lynx.tasm.behavior.LynxContext r1 = r3.getLynxContext()
            java.lang.String r0 = "LynxKryptonModule"
            X.0wx8 r0 = r1.getExtensionModuleByKey(r0)
            com.lynx.tasm.behavior.ui.krypton.LynxKryptonModule r0 = (com.lynx.tasm.behavior.ui.krypton.LynxKryptonModule) r0
            if (r0 == 0) goto L3b
            com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper r2 = r0.getLynxKryptonHelper()
            if (r2 == 0) goto L3b
            com.lynx.tasm.behavior.ui.krypton.ICanvasManager r0 = r2.getCanvasManager()
            java.lang.String r1 = "UICanvas"
            if (r0 == 0) goto L2c
            java.lang.String r0 = "Canvas manager is already created."
            com.lynx.tasm.base.LLog.i(r1, r0)
        L24:
            X.0wHB r0 = new X.0wHB
            r0.<init>(r4)
            r3.mView = r0
            return r0
        L2c:
            java.lang.String r0 = "Setup canvas environment from UICanvas in lazy mode."
            com.lynx.tasm.base.LLog.i(r1, r0)
            r2.setupCanvasIfCanvasViewCreated()
            com.lynx.tasm.behavior.ui.krypton.ICanvasManager r0 = r2.getCanvasManager()
            if (r0 == 0) goto L3b
            goto L24
        L3b:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Canvas environment has not setup!!"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.canvas.UICanvas.createView(android.content.Context):android.view.View");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "name")
    public void setName(String str) {
        super.setName(str);
        LynxKryptonModule lynxKryptonModule = (LynxKryptonModule) getLynxContext().getExtensionModuleByKey("LynxKryptonModule");
        if (lynxKryptonModule == null) {
            return;
        }
        LynxKryptonHelper lynxKryptonHelper = lynxKryptonModule.getLynxKryptonHelper();
        if (str != null && lynxKryptonHelper != null) {
            ((TextureViewSurfaceTextureListenerC1778620wHB) this.mView).LIZJ(str, ((CanvasManager) lynxKryptonHelper.getCanvasManager()).getKryptonApp());
            if (this.a == null) {
                this.a = str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url:");
                sb.append(getLynxContext().getTemplateUrl());
                sb.append(", tag_name:");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set tag to canvas view: ");
                sb2.append(strRelease);
                LLog.i("UICanvas", StringBuilderCache.release(sb2));
                this.mView.setTag(strRelease);
            }
        }
    }
}
