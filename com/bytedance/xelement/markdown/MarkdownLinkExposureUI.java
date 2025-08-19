package com.bytedance.xelement.markdown;

import X.C2292891EiC;
import android.graphics.RectF;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;

/* loaded from: classes46.dex */
public class MarkdownLinkExposureUI extends LynxFlattenUI {
    public final String a;
    public final C2292891EiC b;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final String getExposeUniqueID() {
        return this.a;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final LynxBaseUI getExposeReceiveTarget() {
        return getParentBaseUI();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final boolean getEnableExposureUIMargin() {
        return getExposeReceiveTarget().getEnableExposureUIMargin();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final float getExposureScreenMarginBottom() {
        return getExposeReceiveTarget().getExposureScreenMarginBottom();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final float getExposureScreenMarginLeft() {
        return getExposeReceiveTarget().getExposureScreenMarginLeft();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final float getExposureScreenMarginRight() {
        return getExposeReceiveTarget().getExposureScreenMarginRight();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final float getExposureScreenMarginTop() {
        return getExposeReceiveTarget().getExposureScreenMarginTop();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final EventTarget hitTest(float f, float f2, boolean z) {
        return getExposeReceiveTarget();
    }

    public MarkdownLinkExposureUI(LynxContext lynxContext, C2292891EiC c2292891EiC, String str) {
        super(lynxContext);
        this.a = str;
        this.b = c2292891EiC;
        RectF rectF = c2292891EiC.LIZLLL;
        setWidth((int) rectF.width());
        setHeight((int) rectF.height());
        setTop((int) rectF.top);
        setLeft((int) rectF.left);
    }
}
