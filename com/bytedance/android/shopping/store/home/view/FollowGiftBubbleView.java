package com.bytedance.android.shopping.store.home.view;

import X.C0XNL;
import X.C357840Dtj;
import X.InterfaceC601020Naz;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.view.FollowGiftBubbleView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class FollowGiftBubbleView extends AppCompatTextView implements InterfaceC601020Naz {
    public static final int d = C357840Dtj.LIZIZ(10);
    public static final int e = C357840Dtj.LIZIZ(14);
    public String a;
    public String b;
    public String c;

    public FollowGiftBubbleView() {
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FollowGiftBubbleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIJJLI() {
        ViewGroup viewGroup;
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
    }

    @Override // X.InterfaceC601020Naz
    public final void LJIIL() {
        Drawable background;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.a != null && this.b != null && this.c != null) {
            setVisibility(0);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = C357840Dtj.LIZIZ(-13);
                marginLayoutParams.setMarginEnd(marginLayoutParams.rightMargin);
                requestLayout();
            }
            setText(this.a);
            String str = this.b;
            if (str != null && StringUtilsKt.isNonNullOrEmpty(str)) {
                ECColorUtils.INSTANCE.getClass();
                setTextColor(ECColorUtils.LIZ(str, ViewCompat.MEASURED_SIZE_MASK));
            }
            String str2 = this.c;
            if (str2 != null && StringUtilsKt.isNonNullOrEmpty(str2) && (background = getBackground()) != null) {
                ECColorUtils.INSTANCE.getClass();
                background.setColorFilter(ECColorUtils.LIZ(str2, 16711760), PorterDuff.Mode.SRC_ATOP);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.hom.v.FollowGiftBubbleView", "com_bytedance_android_shopping_store_home_view_FollowGiftBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIL(final View view, final ViewGroup viewGroup) {
        if (view == null || viewGroup == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Na2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Drawable background;
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewGroup, iArr2);
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("FollowGiftBubbleView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("anchorView location: (");
                sb.append(iArr[0]);
                sb.append(',');
                sb.append(iArr[1]);
                sb.append("), containerLocation: (");
                sb.append(iArr2[0]);
                sb.append(", ");
                sb.append(iArr2[1]);
                sb.append(')');
                eCLoggerTag.d(StringBuilderCache.release(sb));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, FollowGiftBubbleView.e);
                layoutParams.rightMargin = (iArr2[0] + viewGroup.getWidth()) - (iArr[0] + view.getWidth());
                layoutParams.topMargin = (iArr[1] - iArr2[1]) - FollowGiftBubbleView.d;
                layoutParams.gravity = 8388661;
                FollowGiftBubbleView followGiftBubbleView = this;
                followGiftBubbleView.setText(followGiftBubbleView.a);
                String str = this.b;
                if (str != null && StringUtilsKt.isNonNullOrEmpty(str)) {
                    FollowGiftBubbleView followGiftBubbleView2 = this;
                    ECColorUtils.INSTANCE.getClass();
                    followGiftBubbleView2.setTextColor(ECColorUtils.LIZ(str, ViewCompat.MEASURED_SIZE_MASK));
                }
                String str2 = this.c;
                if (str2 != null && StringUtilsKt.isNonNullOrEmpty(str2) && (background = this.getBackground()) != null) {
                    ECColorUtils.INSTANCE.getClass();
                    background.setColorFilter(ECColorUtils.LIZ(str2, 16711760), PorterDuff.Mode.SRC_ATOP);
                }
                this.LJIJJLI();
                viewGroup.addView(this, layoutParams);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FollowGiftBubbleView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
    }

    public final void LJIJJ(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setBackground(PluginResourcesKt.drawable(context, R.drawable.__res_0x7f081aee));
        setEllipsize(TextUtils.TruncateAt.END);
        setGravity(17);
        setIncludeFontPadding(false);
        setMaxLines(1);
        setPadding(C357840Dtj.LIZIZ(6), 0, C357840Dtj.LIZIZ(6), 0);
        setTextSize(1, 10.0f);
        setTypeface(Typeface.DEFAULT_BOLD);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f061928));
    }
}
