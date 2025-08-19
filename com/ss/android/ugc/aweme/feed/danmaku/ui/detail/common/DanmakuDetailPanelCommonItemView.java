package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common;

import X.C0XNL;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuDetailPanelCommonItemView extends ConstraintLayout {
    public static final Lazy<Integer> i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(343));
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public boolean h;

    public final boolean getEnableClickEffect() {
        return this.h;
    }

    public final View getArrowTailImageView() {
        return (View) this.c.getValue();
    }

    public final View getBottomDivider() {
        return (View) this.f.getValue();
    }

    public final FrameLayout getCustomTailContainer() {
        return (FrameLayout) this.e.getValue();
    }

    public final DuxImageView getIconImageView() {
        return (DuxImageView) this.b.getValue();
    }

    public final DuxSwitch getSwitchTail() {
        return (DuxSwitch) this.d.getValue();
    }

    public final ImageView getTitleHintView() {
        return (ImageView) this.g.getValue();
    }

    public final TextView getTitleTextView() {
        return (TextView) this.a.getValue();
    }

    public final void D1() {
        View arrowTailImageView = getArrowTailImageView();
        if (arrowTailImageView != null) {
            arrowTailImageView.setVisibility(0);
        }
        DuxSwitch switchTail = getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(8);
        }
        FrameLayout customTailContainer = getCustomTailContainer();
        if (customTailContainer != null) {
            customTailContainer.setVisibility(8);
        }
    }

    public final void setEnableClickEffect(boolean z) {
        this.h = z;
    }

    public final void H1(String t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        TextView titleTextView = getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setText(t2);
        }
    }

    public final void setDividerVisibility(int i2) {
        View bottomDivider;
        View bottomDivider2 = getBottomDivider();
        if ((bottomDivider2 != null && bottomDivider2.getVisibility() == i2) || (bottomDivider = getBottomDivider()) == null) {
            return;
        }
        bottomDivider.setVisibility(i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.de.com.DanmakuDetailPanelCommonItemView", "com_ss_android_ugc_aweme_feed_danmaku_ui_detail_common_DanmakuDetailPanelCommonItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void E1(DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemView, int i2) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i2);
        lightenImageRequestBuilderLoad.intoImageView(danmakuDetailPanelCommonItemView.getIconImageView());
        lightenImageRequestBuilderLoad.display();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) throws Resources.NotFoundException, NumberFormatException {
        ViewGroup viewGroup;
        super.onMeasure(i2, i3);
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            int childCount = viewGroup.getChildCount();
            if (childCount > 1 && !Intrinsics.areEqual(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount - 1))) {
                setDividerVisibility(0);
            } else {
                setDividerVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuDetailPanelCommonItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 209));
        this.b = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 359));
        this.c = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 356));
        this.d = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 360));
        this.e = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 358));
        this.f = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 357));
        this.g = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 361));
        this.h = true;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d1139, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ConstraintLayout.LayoutParams(-1, i.getValue().intValue()));
        if (getId() == -1) {
            setId(ViewGroup.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DanmakuDetailPanelCommonItemView.<init>()");
        }
        if (this.h) {
            setClickable(true);
            setForeground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823")), getBackground(), null));
        }
        TextView titleTextView = getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setTypeface(Typeface.create("sans-serif", 0));
            titleTextView.setTextSize(1, 16.0f);
        }
    }
}
