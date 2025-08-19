package com.lynx.tasm.behavior.ui.background;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.LynxServiceCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public abstract class LayerManager implements Drawable.Callback {
    public Bitmap.Config mBitmapConfig;
    public LynxContext mContext;
    public float mCurFontSize;
    public Drawable mDrawable;
    public boolean mEnableBitmapGradient;
    public List<BackgroundLayerDrawable> mImageLayerDrawableList = new ArrayList();
    public List<BackgroundPosition> mImagePosList = new ArrayList();
    public List<Integer> mImageOriginList = new ArrayList();
    public List<Integer> mImageClipList = new ArrayList();
    public List<BackgroundRepeat> mImageRepeatList = new ArrayList();
    public List<BackgroundSize> mImageSizeList = new ArrayList();
    public ILynxImageService mImageService = (ILynxImageService) LynxServiceCenter.inst().getService(ILynxImageService.class);

    public abstract boolean isMask();

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    public void reset() {
        resetLayers();
    }

    public boolean hasImageLayers() {
        return !this.mImageLayerDrawableList.isEmpty();
    }

    public int getLayerClip() {
        if (this.mImageClipList.isEmpty()) {
            return 1;
        }
        List<Integer> list = this.mImageClipList;
        return list.get(list.size() - 1).intValue();
    }

    public void onAttach() {
        Iterator<BackgroundLayerDrawable> it = this.mImageLayerDrawableList.iterator();
        while (it.hasNext()) {
            it.next().onAttach();
        }
    }

    public void onDetach() {
        Iterator<BackgroundLayerDrawable> it = this.mImageLayerDrawableList.iterator();
        while (it.hasNext()) {
            it.next().onDetach();
        }
    }

    public void resetLayers() {
        this.mImageLayerDrawableList.clear();
        this.mImagePosList.clear();
        this.mImageSizeList.clear();
        this.mImageOriginList.clear();
        this.mImageRepeatList.clear();
        this.mImageClipList.clear();
    }

    public void setEnableBitmapGradient(boolean z) {
        this.mEnableBitmapGradient = z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        this.mDrawable.invalidateSelf();
    }

    public void configureBounds(Rect rect) {
        Iterator<BackgroundLayerDrawable> it = this.mImageLayerDrawableList.iterator();
        while (it.hasNext()) {
            it.next().onSizeChanged(rect.width(), rect.height());
        }
    }

    public void setBitmapConfig(Bitmap.Config config) {
        this.mBitmapConfig = config;
        List<BackgroundLayerDrawable> list = this.mImageLayerDrawableList;
        if (list == null) {
            return;
        }
        for (BackgroundLayerDrawable backgroundLayerDrawable : list) {
            if (backgroundLayerDrawable != null) {
                backgroundLayerDrawable.setBitmapConfig(this.mBitmapConfig);
            }
        }
    }

    public void setLayerRepeat(ReadableArray readableArray) {
        this.mImageRepeatList.clear();
        if (readableArray == null) {
            return;
        }
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            this.mImageRepeatList.add(BackgroundRepeat.valueOf(readableArray.getInt(i)));
        }
    }

    public void setLayerClip(ReadableArray readableArray) {
        this.mImageClipList.clear();
        if (readableArray == null) {
            return;
        }
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            int i2 = readableArray.getInt(i);
            if (i2 >= 0 && i2 <= 2) {
                this.mImageClipList.add(Integer.valueOf(i2));
            } else {
                this.mImageClipList.add(1);
            }
        }
    }

    public void setLayerOrigin(ReadableArray readableArray) {
        this.mImageOriginList.clear();
        if (readableArray == null) {
            return;
        }
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            int i2 = readableArray.getInt(i);
            if (i2 < 0 || i2 > 2) {
                i2 = 1;
            }
            this.mImageOriginList.add(Integer.valueOf(i2));
        }
    }

    public void setLayerPosition(ReadableArray readableArray) {
        this.mImagePosList.clear();
        if (readableArray != null && readableArray.size() % 2 == 0) {
            for (int i = 0; i < readableArray.size(); i += 2) {
                this.mImagePosList.add(new BackgroundPosition(readableArray.getDynamic(i), readableArray.getInt(i + 1)));
            }
        }
    }

    public void setLayerSize(ReadableArray readableArray) {
        this.mImageSizeList.clear();
        if (readableArray != null && readableArray.size() % 2 == 0) {
            int size = readableArray.size();
            for (int i = 0; i < size; i += 2) {
                this.mImageSizeList.add(new BackgroundSize(readableArray.getDynamic(i), readableArray.getInt(i + 1)));
            }
        }
    }

    public void setLayerImage(ReadableArray readableArray, LynxBaseUI lynxBaseUI) {
        BackgroundLayerDrawable backgroundLayerDrawableCreateBackgroundImageDrawable;
        Iterator<BackgroundLayerDrawable> it = this.mImageLayerDrawableList.iterator();
        while (it.hasNext()) {
            it.next().onDetach();
        }
        this.mImageLayerDrawableList.clear();
        if (readableArray == null) {
            return;
        }
        Rect bounds = this.mDrawable.getBounds();
        int size = readableArray.size();
        int i = 0;
        while (i < size) {
            int i2 = (int) readableArray.getLong(i);
            if (i2 == 1) {
                i++;
                ILynxImageService iLynxImageService = this.mImageService;
                if (iLynxImageService != null && (backgroundLayerDrawableCreateBackgroundImageDrawable = iLynxImageService.createBackgroundImageDrawable(this.mContext, readableArray.getString(i))) != null) {
                    backgroundLayerDrawableCreateBackgroundImageDrawable.setLynxUI(lynxBaseUI);
                    backgroundLayerDrawableCreateBackgroundImageDrawable.setCallback(this);
                    this.mImageLayerDrawableList.add(backgroundLayerDrawableCreateBackgroundImageDrawable);
                } else {
                    i++;
                }
            } else if (i2 == 2) {
                i++;
                this.mImageLayerDrawableList.add(new BackgroundLinearGradientLayer(readableArray.getArray(i)));
            } else if (i2 == 3) {
                i++;
                this.mImageLayerDrawableList.add(new BackgroundRadialGradientLayer(readableArray.getArray(i)));
            } else if (i2 == 0) {
                i++;
                this.mImageLayerDrawableList.add(new BackgroundNoneLayer());
            }
            if (!bounds.isEmpty()) {
                List<BackgroundLayerDrawable> list = this.mImageLayerDrawableList;
                list.get(list.size() - 1).onSizeChanged(bounds.width(), bounds.height());
            }
            i++;
        }
    }

    public LayerManager(LynxContext lynxContext, Drawable drawable, float f) {
        this.mContext = lynxContext;
        this.mDrawable = drawable;
        this.mCurFontSize = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x025b A[PHI: r3
      0x025b: PHI (r3v11 float) = (r3v10 float), (r3v13 float) binds: [B:102:0x0257, B:39:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r24, android.graphics.RectF r25, android.graphics.RectF r26, android.graphics.RectF r27, android.graphics.RectF r28, android.graphics.Path r29, android.graphics.Path r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.background.LayerManager.draw(android.graphics.Canvas, android.graphics.RectF, android.graphics.RectF, android.graphics.RectF, android.graphics.RectF, android.graphics.Path, android.graphics.Path, boolean):void");
    }
}
