package com.bytedance.lynx.map.ng;

import X.C1905080zZ9;
import X.InterfaceC1905090zZA;
import X.InterfaceC2294751ElC;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.map.api.model.BDMarkerOptions;
import com.bytedance.map.api.model.IMarker;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UIView;

/* loaded from: classes46.dex */
public class LynxMapMarker extends UIView implements InterfaceC1905090zZA {
    public ReadableMap mAnnotation;
    public boolean mAnnotationUpdated;
    public boolean mEnableCustomizedView;
    public boolean mIsUserMarker;
    public InterfaceC2294751ElC mLynxMapView;
    public IMarker mMarker;
    public int mMarkerLeft;
    public int mMarkerTop;
    public MotionEvent mMotionEventAtLastTouchUp;

    private void updateView() {
    }

    @Override // X.InterfaceC1905090zZA
    public int getMarkerLeft() {
        return this.mMarkerLeft;
    }

    @Override // X.InterfaceC1905090zZA
    public int getMarkerTop() {
        return this.mMarkerTop;
    }

    @Override // X.InterfaceC1905090zZA
    public LynxBaseUI getMapUI() {
        return getParentBaseUI();
    }

    @Override // X.InterfaceC1905090zZA
    public int getMarkerHeight() {
        return getHeight();
    }

    @Override // X.InterfaceC1905090zZA
    public int getMarkerWidth() {
        return getWidth();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        if (this.mAnnotationUpdated) {
            this.mAnnotationUpdated = false;
            updateAnnotation(this.mAnnotation);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        IMarker iMarker = this.mMarker;
        if (iMarker != null) {
            this.mLynxMapView.removeMarker(iMarker, this.mIsUserMarker);
            this.mMarker = null;
        }
        super.destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getRectWithoutTransform() {
        Rect rectWithoutTransform = super.getRectWithoutTransform();
        if (this.mEnableCustomizedView) {
            rectWithoutTransform.left = this.mMarkerLeft;
            rectWithoutTransform.top = this.mMarkerTop;
        }
        return rectWithoutTransform;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeRemoved() {
        IMarker iMarker = this.mMarker;
        if (iMarker != null) {
            this.mLynxMapView.removeMarker(iMarker, this.mIsUserMarker);
            this.mMarker = null;
        }
        super.onNodeRemoved();
    }

    private Bitmap genBitmap() {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        requestLayoutRecursively(this.mView);
        measure();
        layout();
        ((AndroidView) this.mView).draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public LynxMapMarker(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC1905090zZA
    public void onTouchUp(MotionEvent motionEvent) {
        this.mMotionEventAtLastTouchUp = motionEvent;
    }

    @LynxProp(name = "android-enable-customized-view")
    public void setUseCustomizedView(boolean z) {
        this.mEnableCustomizedView = z;
    }

    @LynxProp(name = "user-marker")
    public void setUserMarker(boolean z) {
        this.mIsUserMarker = z;
    }

    private void requestLayoutRecursively(View view) {
        view.forceLayout();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                requestLayoutRecursively(viewGroup.getChildAt(i));
            }
        }
        layoutChildren();
    }

    @LynxProp(name = "annotation")
    public void setAnnotation(ReadableMap readableMap) {
        if (readableMap.getArray("points") != null && readableMap.getArray("points").getArray(0) != null) {
            this.mAnnotation = readableMap;
            this.mAnnotationUpdated = true;
        }
    }

    @LynxUIMethod
    public void refreshMarker(Callback callback) {
        IMarker iMarker = this.mMarker;
        if (iMarker == null) {
            if (callback != null) {
                callback.invoke(8, "marker is not rendered!");
            }
        } else {
            if (this.mEnableCustomizedView) {
                updateView();
            } else {
                iMarker.updateMarkerIcon(genBitmap());
            }
            if (callback != null) {
                callback.invoke(0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    private void updateAnnotation(ReadableMap readableMap) {
        Bitmap bitmapGenBitmap;
        if (this.mLynxMapView == null) {
            return;
        }
        if (this.mEnableCustomizedView) {
            bitmapGenBitmap = null;
        } else {
            bitmapGenBitmap = genBitmap();
        }
        BDMarkerOptions bDMarkerOptionsGenMarkerOptions = this.mLynxMapView.genMarkerOptions(readableMap, getWidth(), getHeight(), this.mEnableCustomizedView);
        if (this.mEnableCustomizedView) {
            bDMarkerOptionsGenMarkerOptions.LIZLLL = getView();
        } else {
            bDMarkerOptionsGenMarkerOptions.LIZJ = bitmapGenBitmap;
        }
        IMarker iMarker = this.mMarker;
        if (iMarker == null) {
            updateView();
            this.mMarker = this.mLynxMapView.addMarker(bDMarkerOptionsGenMarkerOptions, this.mIsUserMarker);
        } else {
            iMarker.updatePosition(bDMarkerOptionsGenMarkerOptions.getLatLng());
            if (this.mEnableCustomizedView) {
                updateView();
            } else if (bitmapGenBitmap != null) {
                this.mMarker.updateMarkerIcon(bitmapGenBitmap);
            }
            if (!this.mIsUserMarker) {
                this.mMarker.setRotateAngle(bDMarkerOptionsGenMarkerOptions.getRotateAngle());
            }
            this.mMarker.setAlpha(bDMarkerOptionsGenMarkerOptions.getAlpha());
            this.mMarker.setClickable(bDMarkerOptionsGenMarkerOptions.isClickable());
            this.mMarker.setZIndex(bDMarkerOptionsGenMarkerOptions.getZIndex());
        }
        startMarkerAnimationInternal(this.mMarker, readableMap.getMap("animate"));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context, Object obj) {
        C1905080zZ9 c1905080zZ9 = new C1905080zZ9(context);
        c1905080zZ9.a = this;
        return c1905080zZ9;
    }

    private void startMarkerAnimationInternal(IMarker iMarker, ReadableMap readableMap) {
        InterfaceC2294751ElC interfaceC2294751ElC;
        if (iMarker != null && readableMap != null && (interfaceC2294751ElC = this.mLynxMapView) != null) {
            this.mLynxMapView.startMarkerAnimation(iMarker, interfaceC2294751ElC.parseAnimationStyle(readableMap));
        }
    }

    @Override // X.InterfaceC1905090zZA
    public void setMarkerLayoutParams(int i, int i2, int i3, int i4) {
        this.mMarkerLeft = i;
        this.mMarkerTop = i2;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        int width = getWidth();
        int height = getHeight();
        super.updateLayout(0, 0, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        if ((width != getWidth() || height != getHeight()) && !this.mAnnotationUpdated) {
            refreshMarker(null);
        }
    }
}
