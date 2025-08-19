package com.lynx.tasm.behavior.ui.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.ContextUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.lang.ref.WeakReference;

/* loaded from: classes32.dex */
public class BackgroundImageDrawable extends BackgroundLayerDrawable {
    public boolean mAttached;
    public final LynxContext mContext;
    public int mHeight;
    public int mImgHeight;
    public int mImgWidth;
    public final LynxImageManager mLynxImageManager;
    public WeakReference<LynxBaseUI> mUI;
    public final String mUrl;
    public int mWidth;

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public int getImageHeight() {
        return this.mImgHeight;
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public int getImageWidth() {
        return this.mImgWidth;
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void onAttach() {
        attachIfNeeded();
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public boolean isReady() {
        if (this.mLynxImageManager.getSrcImageDrawable() != null) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void onDetach() {
        this.mAttached = false;
        this.mLynxImageManager.destroy();
    }

    private void attachIfNeeded() {
        if (!this.mAttached) {
            this.mAttached = true;
            if (this.mWidth > 0 && this.mHeight > 0) {
                this.mLynxImageManager.updateNodeProps();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.mLynxImageManager.onDraw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        updateImageDrawableBounds(rect);
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void setBitmapConfig(Bitmap.Config config) {
        this.mLynxImageManager.setImageConfig(config);
    }

    private void updateImageDrawableBounds(Rect rect) {
        if (this.mLynxImageManager.getSrcImageDrawable() != null) {
            this.mLynxImageManager.getSrcImageDrawable().setBounds(rect);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void setLynxUI(LynxBaseUI lynxBaseUI) {
        super.setLynxUI(lynxBaseUI);
        this.mUI = new WeakReference<>(lynxBaseUI);
        this.mLynxImageManager.setLocalCache(lynxBaseUI.getEnableLocalCache());
        this.mLynxImageManager.setLynxBaseUI(lynxBaseUI);
        this.mLynxImageManager.setSkipRedirection(lynxBaseUI.getSkipRedirection());
        this.mLynxImageManager.setSrc(this.mUrl);
        this.mLynxImageManager.updateRedirectCheckResult();
    }

    public BackgroundImageDrawable(final Context context, final String str) {
        LynxContext lynxContext = ContextUtils.toLynxContext(context);
        this.mContext = lynxContext;
        this.mUrl = str;
        LynxImageManager lynxImageManager = new LynxImageManager(lynxContext) { // from class: com.lynx.tasm.behavior.ui.image.BackgroundImageDrawable.1
            @Override // com.lynx.tasm.behavior.ui.image.LynxImageManager
            public void onImageLoadSuccess(int i, int i2) {
                WeakReference<LynxBaseUI> weakReference;
                BackgroundImageDrawable backgroundImageDrawable = BackgroundImageDrawable.this;
                backgroundImageDrawable.mImgWidth = i;
                backgroundImageDrawable.mImgHeight = i2;
                backgroundImageDrawable.mLynxImageManager.getSrcImageDrawable().setBounds(BackgroundImageDrawable.this.getBounds());
                if ((context instanceof LynxContext) && (weakReference = BackgroundImageDrawable.this.mUI) != null && weakReference.get() != null) {
                    LynxBaseUI lynxBaseUI = BackgroundImageDrawable.this.mUI.get();
                    if (lynxBaseUI.getEvents() != null && lynxBaseUI.getEvents().containsKey("bgload")) {
                        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxBaseUI.getSign(), "bgload");
                        lynxDetailEvent.addDetail("height", Integer.valueOf(i2));
                        lynxDetailEvent.addDetail("width", Integer.valueOf(i));
                        lynxDetailEvent.addDetail("url", str);
                        ((LynxContext) context).getEventEmitter().sendCustomEvent(lynxDetailEvent);
                    }
                }
            }

            @Override // com.lynx.tasm.behavior.ui.image.LynxImageManager
            public void onImageLoadError(LynxError lynxError, int i, int i2) {
                if (lynxError != null) {
                    Context context2 = context;
                    if (context2 instanceof LynxContext) {
                        ((LynxContext) context2).reportResourceError(str, "image", lynxError);
                        WeakReference<LynxBaseUI> weakReference = BackgroundImageDrawable.this.mUI;
                        if (weakReference != null && weakReference.get() != null) {
                            LynxBaseUI lynxBaseUI = BackgroundImageDrawable.this.mUI.get();
                            if (lynxBaseUI.getEvents() != null && lynxBaseUI.getEvents().containsKey("bgerror")) {
                                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxBaseUI.getSign(), "bgerror");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(lynxError.getSummaryMessage());
                                sb.append(": ");
                                sb.append(lynxError.getRootCause());
                                lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
                                lynxDetailEvent.addDetail("url", str);
                                lynxDetailEvent.addDetail("lynx_categorized_code", Integer.valueOf(i));
                                lynxDetailEvent.addDetail("error_code", Integer.valueOf(i2));
                                ((LynxContext) context).getEventEmitter().sendCustomEvent(lynxDetailEvent);
                            }
                        }
                    }
                }
            }
        };
        this.mLynxImageManager = lynxImageManager;
        lynxImageManager.setDisableDefaultResize(true);
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void onSizeChanged(int i, int i2) {
        if (this.mWidth != i || this.mHeight != i2) {
            this.mWidth = i;
            this.mHeight = i2;
            this.mLynxImageManager.onLayoutUpdated(i, i2, 0, 0, 0, 0);
            this.mLynxImageManager.updateNodeProps();
        }
    }
}
