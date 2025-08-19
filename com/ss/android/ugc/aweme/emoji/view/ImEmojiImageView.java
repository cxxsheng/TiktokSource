package com.ss.android.ugc.aweme.emoji.view;

import X.C0XNL;
import X.C1887140z6D;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public class ImEmojiImageView extends RemoteImageView {
    public static final /* synthetic */ int c = 0;
    public boolean a;
    public CloseableReference<CloseableImage> b;

    public final CloseableReference<CloseableImage> getFrameRef() {
        return this.b;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIIL();
    }

    public final void LJIIL() {
        GenericDraweeHierarchy hierarchy = getHierarchy();
        if (hierarchy != null) {
            hierarchy.setBackgroundImage(null);
        }
        if (this.a) {
            this.a = false;
            CloseableReference.closeSafely(this.b);
            this.b = null;
        }
    }

    public final void setFrameRef(CloseableReference<CloseableImage> closeableReference) {
        this.b = closeableReference;
    }

    public final void setUsingFrame(boolean z) {
        this.a = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImEmojiImageView(Context c2) {
        super(c2);
        Intrinsics.checkNotNullParameter(c2, "c");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.v.ImEmojiImageView", "com_ss_android_ugc_aweme_emoji_view_ImEmojiImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImEmojiImageView(Context c2, AttributeSet attrs) {
        super(c2, attrs);
        Intrinsics.checkNotNullParameter(c2, "c");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    public final boolean LJI(String str, ScalingUtils.ScaleType scaleType) {
        CloseableStaticBitmap closeableStaticBitmap;
        CloseableReference<Bitmap> closeableReferenceCloneUnderlyingBitmapReference;
        Bitmap bitmap;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        if (this.b != null && this.a) {
            LJIIL();
        }
        getHierarchy().setBackgroundImage(null);
        getHierarchy().setFadeDuration(300);
        EmojiServiceProxy.get().LJJIFFI();
        CloseableReference<CloseableImage> closeableReferenceLIZLLL = C1887140z6D.LIZ.LIZLLL(str);
        if (closeableReferenceLIZLLL != null && closeableReferenceLIZLLL.isValid()) {
            if (CloseableReference.isValid(closeableReferenceLIZLLL) && (closeableReferenceLIZLLL.get() instanceof CloseableStaticBitmap)) {
                CloseableImage closeableImage = closeableReferenceLIZLLL.get();
                if ((closeableImage instanceof CloseableStaticBitmap) && (closeableStaticBitmap = (CloseableStaticBitmap) closeableImage) != null && !closeableStaticBitmap.isClosed() && (closeableReferenceCloneUnderlyingBitmapReference = closeableStaticBitmap.cloneUnderlyingBitmapReference()) != null && (bitmap = closeableReferenceCloneUnderlyingBitmapReference.get()) != null && !bitmap.isRecycled()) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
                    this.a = true;
                    this.b = closeableReferenceLIZLLL;
                    GenericDraweeHierarchy hierarchy = getHierarchy();
                    if (scaleType == null) {
                        scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                    }
                    hierarchy.setBackgroundImage(new ScaleTypeDrawable(bitmapDrawable, scaleType));
                    getHierarchy().setFadeDuration(0);
                    return true;
                }
            }
            this.a = false;
            CloseableReference.closeSafely(closeableReferenceLIZLLL);
            this.b = null;
            getHierarchy().setBackgroundImage(null);
            return false;
        }
        CloseableReference.closeSafely(closeableReferenceLIZLLL);
        return false;
    }
}
