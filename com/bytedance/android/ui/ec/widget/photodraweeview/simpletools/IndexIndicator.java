package com.bytedance.android.ui.ec.widget.photodraweeview.simpletools;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class IndexIndicator extends AppCompatTextView implements IIndicatorView {
    public final String STR_NUM_FORMAT;
    public int count;
    public int currentPos;

    public boolean com_bytedance_android_ui_ec_widget_photodraweeview_simpletools_IndexIndicator__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ui_ec_widget_photodraweeview_simpletools_IndexIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionChanged(int i, float f) {
    }

    public final int getCount() {
        return this.count;
    }

    public final int getCurrentPos() {
        return this.currentPos;
    }

    public final void updateUI() {
        String str = String.format(Locale.getDefault(), this.STR_NUM_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(this.currentPos + 1), Integer.valueOf(this.count)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        setText(str);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public void onPageSelected(int i) {
        setCurrentPos(i);
    }

    public final void setCount(int i) {
        this.count = i;
        updateUI();
    }

    public final void setCurrentPos(int i) {
        this.currentPos = i;
        updateUI();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IndexIndicator(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public void onDataChanged(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        setCount(adapter.getItemCount());
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionBegin(int i) {
        if (i != 0 && i != 3) {
            return;
        }
        ExtensionsKt.gone(this);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        ExtensionsKt.visible(this);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public void onDetach(int i, TransitionPagerAdapter<?> transitionPagerAdapter) {
        IIndicatorView.DefaultImpls.onDetach(this, i, transitionPagerAdapter);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public void onAttach(int i, TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        setCurrentPos(i);
        setCount(adapter.getItemCount());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IndexIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ui_ec_widget_photodraweeview_simpletools_IndexIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(IndexIndicator indexIndicator, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(indexIndicator.com_bytedance_android_ui_ec_widget_photodraweeview_simpletools_IndexIndicator__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, indexIndicator);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.pho1.simpletools.IndexIndicator", "com_bytedance_android_ui_ec_widget_photodraweeview_simpletools_IndexIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.STR_NUM_FORMAT = "%s/%s";
        setTextSize(14.0f);
        setTextColor(-1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        setPadding(ExtensionsKt.getDp(5), 0, ExtensionsKt.getDp(5), 0);
        layoutParams.bottomMargin = ExtensionsKt.getDp(16);
        layoutParams.rightMargin = ExtensionsKt.getDp(16);
        layoutParams.gravity = 8388693;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }
}
