package com.ss.android.ugc.aweme.search.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.filter.IterativeBoxBlurFilter;
import com.facebook.imagepipeline.filter.RenderScriptBlurFilter;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes12.dex */
public class BlurOverlapSimpleDraweeView extends LinearGradientDraweeView {
    public static final boolean i = RenderScriptBlurFilter.canUseRenderScript();
    public int f;
    public final Set<View> g;
    public Drawable h;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public void setBlurRadius(int i2) {
        this.f = i2;
    }

    public void setOverlapDrawable(Drawable drawable) {
        this.h = drawable;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.blu5", "com_ss_android_ugc_aweme_search_view_BlurOverlapSimpleDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.graphics.Bitmap] */
    @Override // android.view.View
    public final void draw(Canvas canvas) {
        String strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        ViewParent parent;
        super.draw(canvas);
        if (!((HashSet) this.g).isEmpty()) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
                super.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new BitmapDrawable(getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap), this.h});
                int intrinsicWidth = layerDrawable.getIntrinsicWidth();
                int intrinsicHeight = layerDrawable.getIntrinsicHeight();
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                layerDrawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                layerDrawable.draw(canvas2);
                Resources resources = getResources();
                Iterator it = ((HashSet) this.g).iterator();
                while (it.hasNext()) {
                    View view = (View) it.next();
                    if (view.getVisibility() == 0) {
                        Rect rect = new Rect();
                        Rect rect2 = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                        ViewGroup viewGroup = null;
                        while (true) {
                            strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = ProfileManager.VERSION;
                            if (viewGroup != null) {
                                try {
                                    parent = viewGroup.getParent();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.blu5", "gove6vrec16", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            } else {
                                parent = view.getParent();
                            }
                            viewGroup = (ViewGroup) parent;
                            if (viewGroup == null || (viewGroup.getWidth() == getWidth() && viewGroup.getHeight() == getHeight())) {
                                break;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(viewGroup, rect2);
                            int iWidth = rect.width();
                            int iHeight = rect.height();
                            int i2 = rect2.top + rect.top;
                            rect.top = i2;
                            int i3 = rect2.left + rect.left;
                            rect.left = i3;
                            rect.bottom = i2 + iHeight;
                            rect.right = i3 + iWidth;
                        }
                        if (rect.width() > 0 && rect.height() > 0) {
                            try {
                                strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, rect.left, rect.top, rect.width(), rect.height());
                                if (strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != 0) {
                                    if (i) {
                                        RenderScriptBlurFilter.blurBitmap(strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, getContext(), this.f);
                                    } else {
                                        IterativeBoxBlurFilter.boxBlurBitmapInPlace(strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 3, this.f);
                                    }
                                    float fApplyDimension = TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                                    Canvas canvas3 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3);
                                    Path path = new Path();
                                    RectF rectF = new RectF(0.0f, 0.0f, strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                                    path.addRoundRect(rectF, fApplyDimension, fApplyDimension, Path.Direction.CW);
                                    canvas3.clipPath(path);
                                    canvas3.drawBitmap((Bitmap) strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new Rect(0, 0, strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()), rectF, new Paint(1));
                                    view.setBackground(new BitmapDrawable(resources, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3));
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.v.blu5", "crorec16", "java/lang/Exception", strCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                    }
                }
                ((HashSet) this.g).clear();
            }
        }
    }

    public BlurOverlapSimpleDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = 13;
        this.g = new HashSet();
    }
}
