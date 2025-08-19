package com.lynx.tasm.behavior.ui.utils;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.renderscript.Matrix4f;
import androidx.core.view.ViewCompat;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes46.dex */
public class BackgroundManager extends LynxBackground {
    public boolean mEnableTransformOrder;
    public PointF mPostTranslate;
    public TransformProps mTransformProps;
    public float mTranslateZ;
    public WeakReference<LynxUI> mUI;

    public TransformProps getTransformProps() {
        return this.mTransformProps;
    }

    public float getTranslateZ() {
        return this.mTranslateZ;
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LynxBackground, com.lynx.tasm.behavior.ui.utils.LynxDrawableManager
    public /* bridge */ /* synthetic */ LayerDrawable createLayerDrawable() {
        return createLayerDrawable();
    }

    private void updateViewTranslation() {
        float translationY;
        LynxUI lynxUI = this.mUI.get();
        if (lynxUI == null) {
            return;
        }
        PointF pointF = this.mPostTranslate;
        float translationX = 0.0f;
        if (pointF != null) {
            float f = pointF.x + 0.0f;
            translationY = 0.0f + pointF.y;
            translationX = f;
        } else {
            translationY = 0.0f;
        }
        TransformProps transformProps = this.mTransformProps;
        if (transformProps != null) {
            translationX += transformProps.getTranslationX();
            translationY += this.mTransformProps.getTranslationY();
        }
        if (lynxUI.getView() != null) {
            lynxUI.getView().setTranslationX(translationX);
            lynxUI.getView().setTranslationY(translationY);
        }
    }

    private void resetTransform() {
        LynxUI lynxUI = this.mUI.get();
        if (lynxUI != null && lynxUI.getView() != null) {
            lynxUI.getView().setTranslationX(0.0f);
            lynxUI.getView().setTranslationY(0.0f);
            lynxUI.getView().setRotation(0.0f);
            lynxUI.getView().setRotationX(0.0f);
            lynxUI.getView().setRotationY(0.0f);
            lynxUI.getView().setScaleX(1.0f);
            lynxUI.getView().setScaleY(1.0f);
            this.mTransformProps = null;
            updateViewTranslation();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LynxBackground, com.lynx.tasm.behavior.ui.utils.LynxDrawableManager
    public BackgroundDrawable createLayerDrawable() {
        LynxUI lynxUI = this.mUI.get();
        if (lynxUI == null) {
            return null;
        }
        BackgroundDrawable backgroundDrawableCreateLayerDrawable = super.createLayerDrawable();
        if (lynxUI.getView() != null) {
            Drawable background = lynxUI.getView().getBackground();
            ViewHelper.setBackground(lynxUI.getView(), null);
            if (background == null) {
                ViewHelper.setBackground(lynxUI.getView(), backgroundDrawableCreateLayerDrawable);
            } else {
                ViewHelper.setBackground(lynxUI.getView(), new android.graphics.drawable.LayerDrawable(new Drawable[]{backgroundDrawableCreateLayerDrawable, background}));
                return backgroundDrawableCreateLayerDrawable;
            }
        }
        return backgroundDrawableCreateLayerDrawable;
    }

    public void setTransformOrder(boolean z) {
        this.mEnableTransformOrder = z;
    }

    public void setPostTranlate(PointF pointF) {
        this.mPostTranslate = pointF;
        updateViewTranslation();
    }

    public void setTransformOrigin(TransformOrigin transformOrigin) {
        LynxUI lynxUI = this.mUI.get();
        if (lynxUI == null || lynxUI.getView() == null || transformOrigin == null) {
            return;
        }
        TransformProps transformPropsProcessTransformOrigin = TransformProps.processTransformOrigin(transformOrigin, lynxUI.getLatestWidth(), lynxUI.getLatestHeight());
        lynxUI.getView().setPivotX(transformPropsProcessTransformOrigin.getTransformOriginX());
        lynxUI.getView().setPivotY(transformPropsProcessTransformOrigin.getTransformOriginY());
        lynxUI.getView().invalidate();
    }

    public static float convertAngle(String str) {
        if (str.endsWith("deg")) {
            return Float.valueOf(str.substring(0, str.length() - 3)).floatValue();
        }
        if (str.endsWith("rad")) {
            return (Float.valueOf(str.substring(0, str.length() - 3)).floatValue() * 180.0f) / 3.1415927f;
        }
        if (str.endsWith("turn")) {
            return Float.valueOf(str.substring(0, str.length() - 4)).floatValue() * 360.0f;
        }
        return 0.0f;
    }

    public void appendTransform(List<TransformRaw> list) {
        LynxUI lynxUI = this.mUI.get();
        if (lynxUI == null || list == null) {
            return;
        }
        TransformProps transformPropsProcessTransform = TransformProps.processTransform(list, this.mContext.getUIBody().getFontSize(), this.mFontSize, this.mContext.getUIBody().getLatestWidth(), this.mContext.getUIBody().getLatestHeight(), lynxUI.getLatestWidth(), lynxUI.getLatestHeight());
        Matrix4f matrix4fTransformPropsToMatrix4f = this.mTransformProps.transformPropsToMatrix4f();
        matrix4fTransformPropsToMatrix4f.multiply(transformPropsProcessTransform.transformPropsToMatrix4f());
        TransformProps.matrix4fToTransformProps(matrix4fTransformPropsToMatrix4f, this.mTransformProps);
        updateViewTranslation();
        lynxUI.getView().setOutlineProvider(null);
        ViewCompat.setTranslationZ(lynxUI.getView(), this.mTransformProps.getTranslationZ());
        lynxUI.getView().setRotation(this.mTransformProps.getRotation());
        lynxUI.getView().setRotationX(this.mTransformProps.getRotationX());
        lynxUI.getView().setRotationY(this.mTransformProps.getRotationY());
        lynxUI.getView().setScaleX(this.mTransformProps.getScaleX());
        lynxUI.getView().setScaleY(this.mTransformProps.getScaleY());
        lynxUI.setSkewX(this.mTransformProps.getSkewX());
        lynxUI.setSkewY(this.mTransformProps.getSkewY());
        lynxUI.getView().invalidate();
    }

    public void setTransform(List<TransformRaw> list) {
        LynxUI lynxUI = this.mUI.get();
        if (lynxUI == null) {
            return;
        }
        resetTransform();
        if (list == null) {
            return;
        }
        if (this.mEnableTransformOrder) {
            this.mTransformProps = TransformProps.processTransformInOrder(list, this.mContext.getUIBody().getFontSize(), this.mFontSize, this.mContext.getUIBody().getLatestWidth(), this.mContext.getUIBody().getLatestHeight(), lynxUI.getLatestWidth(), lynxUI.getLatestHeight());
        } else {
            this.mTransformProps = TransformProps.processTransform(list, this.mContext.getUIBody().getFontSize(), this.mFontSize, this.mContext.getUIBody().getLatestWidth(), this.mContext.getUIBody().getLatestHeight(), lynxUI.getLatestWidth(), lynxUI.getLatestHeight());
        }
        updateViewTranslation();
        lynxUI.getView().setOutlineProvider(null);
        ViewCompat.setTranslationZ(lynxUI.getView(), this.mTransformProps.getTranslationZ());
        lynxUI.getView().setRotation(this.mTransformProps.getRotation());
        lynxUI.getView().setRotationX(this.mTransformProps.getRotationX());
        lynxUI.getView().setRotationY(this.mTransformProps.getRotationY());
        lynxUI.getView().setScaleX(this.mTransformProps.getScaleX());
        lynxUI.getView().setScaleY(this.mTransformProps.getScaleY());
        lynxUI.setSkewX(this.mTransformProps.getSkewX());
        lynxUI.setSkewY(this.mTransformProps.getSkewY());
        lynxUI.getView().invalidate();
    }

    public BackgroundManager(LynxUI lynxUI, LynxContext lynxContext) {
        super(lynxContext);
        this.mEnableTransformOrder = true;
        this.mUI = new WeakReference<>(lynxUI);
    }
}
