package com.lynx.tasm.behavior.ui.image;

import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode;
import com.lynx.tasm.behavior.ui.text.AbsInlineImageSpan;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes32.dex */
public class InlineImageShadowNode extends AbsInlineImageShadowNode {
    public LynxImageManager mLynxImageManager;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void onAfterUpdateTransaction() {
        this.mLynxImageManager.updateRedirectCheckResult();
        markDirty();
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void onDestroy() {
        super.onDestroy();
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.behavior.ui.image.InlineImageShadowNode.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxImageManager lynxImageManager = InlineImageShadowNode.this.mLynxImageManager;
                if (lynxImageManager != null) {
                    lynxImageManager.destroy();
                }
            }
        });
    }

    @Override // com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode
    public AbsInlineImageSpan generateInlineImageSpan() {
        return new InlineImageSpan((int) Math.ceil(getStyle().getWidth()), (int) Math.ceil(getStyle().getHeight()), getStyle().getMargins(), this.mLynxImageManager);
    }

    @Override // com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode
    public void setMode(String str) {
        this.mLynxImageManager.setMode(str);
    }

    @Override // com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode
    public void setSource(String str) {
        this.mLynxImageManager.setSrc(str);
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode, com.lynx.tasm.behavior.shadow.ShadowNode
    public void setContext(LynxContext lynxContext) {
        super.setContext(lynxContext);
        this.mLynxImageManager = new LynxImageManager(this.mContext) { // from class: com.lynx.tasm.behavior.ui.image.InlineImageShadowNode.1
            @Override // com.lynx.tasm.behavior.ui.image.LynxImageManager
            public void invalidate() {
                InlineImageShadowNode.this.markDirty();
            }

            @Override // com.lynx.tasm.behavior.ui.image.LynxImageManager
            public void onImageLoadSuccess(int i, int i2) {
                InlineImageShadowNode.this.notifyLoadSuccessIfNeeded(i, i2);
            }

            @Override // com.lynx.tasm.behavior.ui.image.LynxImageManager
            public void onImageLoadError(LynxError lynxError, int i, int i2) {
                InlineImageShadowNode.this.notifyErrorIfNeeded(lynxError.getSummaryMessage());
            }
        };
    }
}
