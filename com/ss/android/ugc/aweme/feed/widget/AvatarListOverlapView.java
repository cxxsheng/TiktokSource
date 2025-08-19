package com.ss.android.ugc.aweme.feed.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AvatarListOverlapView extends FrameLayout {
    public int a;
    public float b;
    public float c;
    public float d;

    public final float getAvatarBorderSize() {
        return this.c;
    }

    public final float getAvatarOffset() {
        return this.d;
    }

    public final float getAvatarSize() {
        return this.b;
    }

    public final int getMaxAvatarNumber() {
        return this.a;
    }

    public final void setAvatarBorderSize(float f) {
        this.c = f;
    }

    public final void setAvatarOffset(float f) {
        this.d = f;
    }

    public final void setAvatarSize(float f) {
        this.b = f;
    }

    public final void setMaxAvatarNumber(int i) {
        this.a = i;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.AvatarListOverlapView", "com_ss_android_ugc_aweme_feed_widget_AvatarListOverlapView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.04HO, android.view.View, com.facebook.drawee.view.DraweeView, com.facebook.drawee.view.SimpleDraweeView] */
    public final void LIZ(List<? extends AppImageUri> list) {
        if (list.isEmpty()) {
            setVisibility(8);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setVisibility(0);
        List listTake = CollectionsKt___CollectionsKt.take(list, this.a);
        int size = listTake.size();
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.reversed(listTake)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AppImageUri appImageUri = (AppImageUri) obj;
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final AttributeSet attributeSet = null;
            ?? r2 = new CircleImageView(context, attributeSet) { // from class: X.04HO
                public final Paint r;
                public final PorterDuffXfermode s;

                /* renamed from: t, reason: collision with root package name */
                public Bitmap f1173t;
                public boolean u;
                public float v;

                private final float getXOffset() {
                    return this.v;
                }

                @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
                public final void onDetachedFromWindow() {
                    super.onDetachedFromWindow();
                    ImageStopLossLanect.clearImage(this);
                }

                public final void setCrescentEnable(boolean z) {
                    this.u = z;
                    postInvalidate();
                }

                public final void setXOffsetOfMask(float f) {
                    this.v = f;
                    postInvalidate();
                }

                @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, com.ss.android.ugc.aweme.base.ui.AnimatedImageView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.CrescentImageView", "com_ss_android_ugc_aweme_feed_widget_CrescentImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, android.widget.ImageView, android.view.View
                public final void onDraw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    if (this.u) {
                        if (this.f1173t == null) {
                            int measuredWidth = getMeasuredWidth();
                            float f = measuredWidth / 2.0f;
                            this.f1173t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, getMeasuredHeight(), Bitmap.Config.ALPHA_8);
                            Bitmap bitmap = this.f1173t;
                            Intrinsics.checkNotNull(bitmap);
                            Canvas canvas2 = new Canvas(bitmap);
                            canvas2.translate(getXOffset(), 0.0f);
                            canvas2.drawCircle(f, f, f, this.r);
                        }
                        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
                        super.onDraw(canvas);
                        this.r.setXfermode(this.s);
                        Bitmap bitmap2 = this.f1173t;
                        if (bitmap2 != null) {
                            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, this.r);
                        }
                        this.r.setXfermode(null);
                        canvas.restoreToCount(iSaveLayer);
                        return;
                    }
                    super.onDraw(canvas);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, attributeSet);
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.r = new Paint();
                    this.s = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
                    this.u = true;
                    this.v = UIUtils.dip2Px(context, -19.0f);
                }
            };
            if (i == size - 1) {
                r2.setCrescentEnable(false);
            } else {
                r2.setXOffsetOfMask(-com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, this.d));
            }
            GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) r2.getHierarchy();
            RoundingParams roundingParams = ((GenericDraweeHierarchy) r2.getHierarchy()).getRoundingParams();
            if (roundingParams == null) {
                roundingParams = new RoundingParams();
            }
            roundingParams.setBorder(0, com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, this.c));
            genericDraweeHierarchy.setRoundingParams(roundingParams);
            int iDip2Px = (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, this.c);
            r2.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            FrescoHelper.LIZIZ(r2, appImageUri, null);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, this.b), (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, this.b));
            layoutParams.gravity = 21;
            layoutParams.setMarginEnd(((int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, this.d)) * i);
            addView((View) r2, layoutParams);
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarListOverlapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        this.b = 31.0f;
        this.c = 3.5f;
        this.d = 19.0f;
    }
}
