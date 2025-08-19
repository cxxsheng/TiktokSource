package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class GroupedAvatars extends FrameLayout {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    private final int getMAvatarSizeIncludePadding() {
        return this.a + (this.b * 2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.GroupedAvatars", "com_ss_android_ugc_aweme_feed_ui_GroupedAvatars_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List list) {
        final boolean z;
        if (list.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ArrayList arrayList = (ArrayList) list;
        Iterator<Integer> it = RangesKt___RangesKt.downTo(arrayList.size() - 1, 0).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            UrlModel urlModel = (UrlModel) arrayList.get(iNextInt);
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final int i = this.a;
            final int i2 = this.b;
            final int i3 = this.c;
            if (iNextInt > 0) {
                z = true;
            } else {
                z = false;
            }
            CircleImageView circleImageView = new CircleImageView(context, i, i2, i3, z) { // from class: X.04HJ
                public final int r;
                public final int s;

                /* renamed from: t, reason: collision with root package name */
                public final int f1168t;
                public final boolean u;
                public final Path v;

                @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
                public final void onDetachedFromWindow() {
                    super.onDetachedFromWindow();
                    ImageStopLossLanect.clearImage(this);
                }

                @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, android.widget.ImageView, android.view.View
                public final void onDraw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    if (this.u) {
                        this.v.reset();
                        float f = -this.f1168t;
                        int i4 = this.r;
                        this.v.addCircle(f + (i4 / 2.0f), i4 / 2.0f, (i4 / 2.0f) + this.s, Path.Direction.CW);
                        canvas.clipPath(this.v, Region.Op.DIFFERENCE);
                        this.v.close();
                    }
                    super.onDraw(canvas);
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.HollowBorderCircleImageView", "com_ss_android_ugc_aweme_feed_ui_HollowBorderCircleImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.r = i;
                    this.s = i2;
                    this.f1168t = i3;
                    this.u = z;
                    this.v = new Path();
                }
            };
            int i4 = this.a;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i4, i4);
            layoutParams.setMargins(this.c * iNextInt, 0, 0, 0);
            layoutParams.gravity = 16;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView, layoutParams);
            GenericDraweeHierarchy hierarchy = circleImageView.getHierarchy();
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_START);
            hierarchy.setFailureImage(this.d);
            hierarchy.setPlaceholderImage(this.d);
            FrescoHelper.LJIIJJI(urlModel, circleImageView);
            addView(circleImageView);
        }
        if (getChildCount() > 0) {
            getLayoutParams().height = getMAvatarSizeIncludePadding();
            requestLayout();
        }
        getMAvatarSizeIncludePadding();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupedAvatars(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iDp2px = UnitUtils.dp2px(16.0d);
        this.a = iDp2px;
        int iDp2px2 = UnitUtils.dp2px(2.0d);
        this.b = iDp2px2;
        int iDp2px3 = UnitUtils.dp2px(12.0d);
        this.c = iDp2px3;
        this.d = R.color.__res_0x7f0623fc;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040164, R.attr.__res_0x7f04016e, R.attr.__res_0x7f040170, R.attr.__res_0x7f040172, R.attr.__res_0x7f040173});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, iDp2px);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iDp2px2);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iDp2px3);
        this.d = typedArrayObtainStyledAttributes.getResourceId(2, R.color.__res_0x7f0623fc);
        typedArrayObtainStyledAttributes.recycle();
    }
}
