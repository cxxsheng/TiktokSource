package com.ss.android.ugc.aweme.profile.ui.view;

import X.C0XNL;
import X.C2227308hI;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class GroupedIconsView extends FrameLayout {
    public final int a;
    public final int b;
    public final int c;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.v.GroupedIconsView", "com_ss_android_ugc_aweme_profile_ui_view_GroupedIconsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final DuxRadiusImageView LIZIZ(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxRadiusImageView duxRadiusImageView = new DuxRadiusImageView(context, null, 6, 0);
        duxRadiusImageView.setRadius(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        duxRadiusImageView.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxRadiusImageView.getContext(), R.color.__res_0x7f060004), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
        duxRadiusImageView.setScaleType(ImageView.ScaleType.CENTER);
        duxRadiusImageView.setImageDrawable(drawable);
        duxRadiusImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxRadiusImageView.getContext(), R.color.__res_0x7f060035));
        int i = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadiusImageView, new FrameLayout.LayoutParams(i, i, 16));
        return duxRadiusImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupedIconsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iDp2px = UnitUtils.dp2px(16.0d);
        this.a = iDp2px;
        int iDp2px2 = UnitUtils.dp2px(2.0d);
        this.b = iDp2px2;
        int iDp2px3 = UnitUtils.dp2px(12.0d);
        this.c = iDp2px3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040621, R.attr.__res_0x7f040623, R.attr.__res_0x7f040625});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, iDp2px);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, iDp2px2);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iDp2px3);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void LIZ(List<? extends UrlModel> list, Drawable drawable, int i) {
        boolean z;
        DuxRadiusImageView duxRadiusImageViewLIZIZ;
        DuxRadiusImageView duxRadiusImageViewLIZIZ2;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        int i2 = 6;
        AttributeSet attributeSet = null;
        double d = 0.5d;
        int i3 = R.color.__res_0x7f060004;
        int i4 = 2;
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            Iterator<Integer> it = RangesKt___RangesKt.downTo(i - 1, 0).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                Context context = getContext();
                if (context != null) {
                    DuxRadiusImageView duxRadiusImageView = new DuxRadiusImageView(context, null, i2, 0);
                    duxRadiusImageView.setRadius(TypedValue.applyDimension(1, i4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    duxRadiusImageView.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060004), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                    int i5 = this.a;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i5);
                    layoutParams.setMargins(this.c * iNextInt, 0, 0, 0);
                    layoutParams.gravity = 16;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadiusImageView, layoutParams);
                    duxRadiusImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060128));
                    addView(duxRadiusImageView);
                }
                if (iNextInt == 0 && (duxRadiusImageViewLIZIZ2 = LIZIZ(drawable)) != null) {
                    addView(duxRadiusImageViewLIZIZ2);
                }
                i2 = 6;
                d = 0.5d;
                i4 = 2;
            }
            if (getChildCount() > 0) {
                getLayoutParams().height = getMAvatarSizeIncludePadding();
                requestLayout();
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<Integer> it2 = RangesKt___RangesKt.downTo(list.size() - 1, 0).iterator();
        while (it2.hasNext()) {
            int iNextInt2 = ((IntIterator) it2).nextInt();
            UrlModel urlModel = list.get(iNextInt2);
            if (urlModel != null) {
                Context context2 = getContext();
                if (context2 != null) {
                    DuxRadiusImageView duxRadiusImageView2 = new DuxRadiusImageView(context2, attributeSet, 6, 0);
                    duxRadiusImageView2.setRadius(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    duxRadiusImageView2.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i3), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                    int i6 = this.a;
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i6, i6);
                    layoutParams2.setMargins(this.c * iNextInt2, 0, 0, 0);
                    layoutParams2.gravity = 16;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadiusImageView2, layoutParams2);
                    duxRadiusImageView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060128));
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad.intoImageView(duxRadiusImageView2);
                    lightenImageRequestBuilderLoad.display();
                    addView(duxRadiusImageView2);
                }
                if (iNextInt2 == 0 && (duxRadiusImageViewLIZIZ = LIZIZ(drawable)) != null) {
                    addView(duxRadiusImageViewLIZIZ);
                }
            }
            attributeSet = null;
            i3 = R.color.__res_0x7f060004;
        }
        if (getChildCount() > 0) {
            getLayoutParams().height = getMAvatarSizeIncludePadding();
            requestLayout();
        }
    }
}
