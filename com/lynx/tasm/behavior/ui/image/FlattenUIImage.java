package com.lynx.tasm.behavior.ui.image;

import android.graphics.Canvas;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.event.EventsListener;
import java.util.Map;

/* loaded from: classes32.dex */
public class FlattenUIImage extends LynxFlattenUI {
    public LynxImageManager mLynxImageManager;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        this.mLynxImageManager.destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        this.mLynxImageManager.onPropsUpdated();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        this.mLynxImageManager.onLayoutUpdated(getWidth(), getHeight(), getPaddingLeft(), getPaddingRight(), getPaddingTop(), getPaddingBottom());
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        if (this.mLynxBackground.getDrawable() != null) {
            this.mLynxImageManager.setBorderWidth(this.mLynxBackground.getDrawable().getDirectionAwareBorderInsets());
            if (this.mLynxBackground.getBorderRadius() != null && this.mLynxBackground.getBorderRadius().updateSize(getWidth(), getHeight())) {
                this.mLynxImageManager.setBorderRadius(this.mLynxBackground.getBorderRadius().getArray());
            }
        }
        this.mLynxImageManager.onNodeReady();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxFlattenUI
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mLynxImageManager.onDraw(canvas);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        this.mLynxImageManager.setEvents(map);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setImageRendering(int i) {
        boolean z;
        super.setImageRendering(i);
        LynxImageManager lynxImageManager = this.mLynxImageManager;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        lynxImageManager.setIsPixelated(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        super.updatePropertiesInterval(stylesDiffMap);
        this.mLynxImageManager.updatePropertiesInterval(stylesDiffMap);
    }

    public FlattenUIImage(LynxContext lynxContext) {
        super(lynxContext);
        LynxImageManager lynxImageManager = new LynxImageManager(getLynxContext());
        this.mLynxImageManager = lynxImageManager;
        lynxImageManager.setLynxBaseUI(this);
    }

    @LynxUIMethod
    public void pauseAnimation(ReadableMap readableMap, Callback callback) {
        this.mLynxImageManager.pauseAnimation(readableMap, callback);
    }

    @LynxUIMethod
    public void resumeAnimation(ReadableMap readableMap, Callback callback) {
        this.mLynxImageManager.resumeAnimation(readableMap, callback);
    }

    @LynxUIMethod
    public void startAnimate(ReadableMap readableMap, Callback callback) {
        this.mLynxImageManager.startAnimate(readableMap, callback);
    }

    @LynxUIMethod
    public void stopAnimation(ReadableMap readableMap, Callback callback) {
        this.mLynxImageManager.stopAnimation(readableMap, callback);
    }
}
