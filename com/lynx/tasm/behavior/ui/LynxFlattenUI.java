package com.lynx.tasm.behavior.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.rendernode.compat.RenderNodeCompat;
import com.lynx.tasm.rendernode.compat.RenderNodeFactory;
import java.lang.reflect.Method;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class LynxFlattenUI extends LynxBaseUI {
    public static Method sSetUsageHint;
    public float mAlpha;
    public RenderNodeCompat mBackgroundRenderNode;
    public boolean mIsValidate;
    public RenderNodeCompat mRenderNode;

    public boolean enableRenderNode() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getRealTimeTranslationZ() {
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationX() {
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationY() {
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationZ() {
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isFlatten() {
        return true;
    }

    public float getAlpha() {
        return this.mAlpha;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDrawingPositionChanged() {
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void invalidate() {
        this.mIsValidate = false;
        UIParent uIParent = this.mDrawParent;
        if (uIParent != null) {
            uIParent.invalidate();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void requestLayout() {
        this.mIsValidate = false;
        UIParent uIParent = this.mDrawParent;
        if (uIParent != null) {
            uIParent.requestLayout();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().measure();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getInitialOverflowType() {
        if (this.mContext.getDefaultOverflowVisible()) {
            if ("view".equals(getTagName()) || "component".equals(getTagName())) {
                return 0;
            }
            return 1;
        }
        return 1;
    }

    public LynxFlattenUI(LynxContext lynxContext) {
        this(lynxContext, null);
    }

    private boolean isHardwareDraw(Canvas canvas) {
        return canvas.isHardwareAccelerated();
    }

    @LynxProp(defaultFloat = 1.0f, name = "opacity")
    public void setAlpha(float f) {
        this.mAlpha = f;
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "transform")
    public void setTransform(ReadableArray readableArray) {
        super.setTransform(readableArray);
        invalidate();
    }

    public LynxFlattenUI(Context context) {
        this((LynxContext) context);
    }

    public final void innerDraw(Canvas canvas) {
        if (this.mRenderNode != null && isHardwareDraw(canvas)) {
            boolean z = this.mIsValidate;
            this.mIsValidate = true;
            if (!z || !this.mRenderNode.hasDisplayList()) {
                updateRenderNode(this.mRenderNode);
            }
            if (!this.mRenderNode.hasDisplayList()) {
                return;
            }
            this.mRenderNode.drawRenderNode(canvas);
            return;
        }
        draw(canvas);
    }

    public void draw(Canvas canvas) {
        TraceEvent.beginSection("LynxFlattenUI.draw.");
        if (this.mAlpha <= 0.0f) {
            TraceEvent.endSection("LynxFlattenUI.draw.");
            return;
        }
        int left = getLeft();
        int top = getTop();
        int iSave = canvas.save();
        if ((left | top) != 0) {
            canvas.translate(left, top);
        }
        if (this.mAlpha < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.mAlpha * 255.0f), 31);
        }
        onDraw(canvas);
        canvas.restoreToCount(iSave);
        TraceEvent.endSection("LynxFlattenUI.draw.");
    }

    public void onDraw(Canvas canvas) {
        BackgroundDrawable drawable = this.mLynxBackground.getDrawable();
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, getWidth(), getHeight());
        if (this.mContext.getForceDarkAllowed() && sSetUsageHint != null && canvas.isHardwareAccelerated()) {
            try {
                RenderNodeCompat drawableRenderNode = getDrawableRenderNode(drawable, this.mBackgroundRenderNode);
                this.mBackgroundRenderNode = drawableRenderNode;
                if (drawableRenderNode.hasDisplayList()) {
                    drawableRenderNode.drawRenderNode(canvas);
                    return;
                } else {
                    drawable.draw(canvas);
                    return;
                }
            } catch (Exception unused) {
                drawable.draw(canvas);
                return;
            }
        }
        drawable.draw(canvas);
    }

    public void updateRenderNode(RenderNodeCompat renderNodeCompat) {
        int width = getWidth();
        int height = getHeight();
        int left = getLeft();
        int top = getTop();
        int i = left + width;
        int i2 = top + height;
        if (getOverflow() != 0) {
            Rect clipBounds = getClipBounds();
            i = clipBounds.right + left;
            i2 = clipBounds.bottom + top;
            left += clipBounds.left;
            top += clipBounds.top;
            width = i - left;
            height = i2 - top;
        }
        renderNodeCompat.setPosition(left, top, i, i2);
        Canvas canvasBeginRecording = renderNodeCompat.beginRecording(width, height);
        try {
            canvasBeginRecording.translate(-left, -top);
            draw(canvasBeginRecording);
        } finally {
            renderNodeCompat.endRecording(canvasBeginRecording);
        }
    }

    public LynxFlattenUI(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
        this.mAlpha = 1.0f;
        if (enableRenderNode()) {
            this.mRenderNode = RenderNodeFactory.getInstance().createRenderNodeCompat();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setPosition(int i, int i2) {
        if (getOriginTop() != i2) {
            setOriginTop(i2);
            setTop(i2);
        }
        if (getOriginLeft() != i) {
            setOriginLeft(i);
            setLeft(i);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setSign(int i, String str) {
        super.setSign(i, str);
        if (this.mContext.getDefaultOverflowVisible()) {
            if (str.equals("view") || str.equals("component")) {
                this.mOverflow = 3;
            }
        }
    }

    private RenderNodeCompat getDrawableRenderNode(Drawable drawable, RenderNodeCompat renderNodeCompat) {
        if (renderNodeCompat == null) {
            renderNodeCompat = RenderNodeFactory.getInstance().createRenderNodeCompat();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSetUsageHint, renderNodeCompat.getRenderNode(), new Object[]{1});
        }
        Rect bounds = drawable.getBounds();
        Canvas canvasBeginRecording = renderNodeCompat.beginRecording(bounds.width(), bounds.height());
        canvasBeginRecording.translate(-bounds.left, -bounds.top);
        try {
            drawable.draw(canvasBeginRecording);
            renderNodeCompat.endRecording(canvasBeginRecording);
            renderNodeCompat.setPosition(bounds.left, bounds.top, bounds.right, bounds.bottom);
            return renderNodeCompat;
        } catch (Throwable th) {
            renderNodeCompat.endRecording(canvasBeginRecording);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void layout(int r7, int r8, android.graphics.Rect r9) {
        /*
            r6 = this;
            r6.updateDrawingLayoutInfo(r7, r8, r9)
            android.graphics.Rect r2 = new android.graphics.Rect
            int r5 = r6.getLeft()
            int r4 = r6.getTop()
            int r3 = r6.getLeft()
            int r0 = r6.getWidth()
            int r3 = r3 + r0
            int r1 = r6.getTop()
            int r0 = r6.getHeight()
            int r1 = r1 + r0
            r2.<init>(r5, r4, r3, r1)
            int r3 = r6.getOverflow()
            r0 = r3 & 1
            r4 = 0
            if (r0 == 0) goto Lcb
            r1 = 1
        L2c:
            r0 = r3 & 2
            if (r0 == 0) goto L31
            r4 = 1
        L31:
            com.lynx.tasm.behavior.LynxContext r0 = r6.getLynxContext()
            android.util.DisplayMetrics r3 = r0.getScreenMetrics()
            if (r1 == 0) goto L8a
            if (r4 == 0) goto L75
            if (r9 != 0) goto L81
            r2 = 0
        L40:
            java.util.List<com.lynx.tasm.behavior.ui.LynxBaseUI> r0 = r6.mChildren
            java.util.Iterator r5 = r0.iterator()
        L46:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r4 = r5.next()
            com.lynx.tasm.behavior.ui.LynxBaseUI r4 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r4
            int r3 = r4.getOriginLeft()
            int r3 = r3 + r7
            int r1 = r4.getOriginTop()
            int r1 = r1 + r8
            boolean r0 = r4.isFlatten()
            if (r0 != 0) goto L69
            r4.updateDrawingLayoutInfo(r3, r1, r2)
            r4.layout()
            goto L46
        L69:
            boolean r0 = r4.isFlatten()
            if (r0 == 0) goto L46
            com.lynx.tasm.behavior.ui.LynxFlattenUI r4 = (com.lynx.tasm.behavior.ui.LynxFlattenUI) r4
            r4.layout(r3, r1, r2)
            goto L46
        L75:
            if (r9 != 0) goto L81
            int r1 = r3.widthPixels
            int r0 = -r1
            r2.left = r0
            int r0 = r1 * 2
            r2.right = r0
            goto L9e
        L81:
            int r0 = r9.left
            r2.left = r0
            int r0 = r9.right
            r2.right = r0
            goto L9e
        L8a:
            if (r9 == 0) goto L9e
            int r1 = r2.left
            int r0 = r9.left
            if (r1 > r0) goto L93
            r1 = r0
        L93:
            r2.left = r1
            int r1 = r2.right
            int r0 = r9.right
            if (r1 < r0) goto L9c
            r1 = r0
        L9c:
            r2.right = r1
        L9e:
            if (r4 == 0) goto Lb5
            if (r9 != 0) goto Lac
            int r1 = r3.heightPixels
            int r0 = -r1
            r2.top = r0
            int r0 = r1 * 2
            r2.bottom = r0
            goto L40
        Lac:
            int r0 = r9.top
            r2.top = r0
            int r0 = r9.bottom
            r2.bottom = r0
            goto L40
        Lb5:
            if (r9 == 0) goto L40
            int r1 = r2.top
            int r0 = r9.top
            if (r1 > r0) goto Lbe
            r1 = r0
        Lbe:
            r2.top = r1
            int r1 = r2.bottom
            int r0 = r9.bottom
            if (r1 < r0) goto Lc7
            r1 = r0
        Lc7:
            r2.bottom = r1
            goto L40
        Lcb:
            r1 = 0
            goto L2c
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.LynxFlattenUI.layout(int, int, android.graphics.Rect):void");
    }
}
