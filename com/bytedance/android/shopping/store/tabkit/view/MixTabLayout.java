package com.bytedance.android.shopping.store.tabkit.view;

import X.C0XNL;
import X.C357840Dtj;
import X.C590960Mzr;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class MixTabLayout extends FrameLayout {
    public final AttributeSet a;
    public final ECTabLayout b;
    public final C590960Mzr c;

    public final AttributeSet getAttrs() {
        return this.a;
    }

    public final C590960Mzr getHybridTabLayout() {
        return this.c;
    }

    public final ECTabLayout getNativeTabLayout() {
        return this.b;
    }

    public ECTabLayout LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ECTabLayout(context);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.MixTabLayout", "com_bytedance_android_shopping_store_tabkit_view_MixTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDefaultStyle(boolean z) {
        Drawable drawableMutate = null;
        if (z) {
            ECTabLayout eCTabLayout = this.b;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(44));
            layoutParams.leftMargin = C357840Dtj.LIZIZ(16);
            layoutParams.rightMargin = C357840Dtj.LIZIZ(16);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCTabLayout, layoutParams);
            ECTabLayout eCTabLayout2 = this.b;
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawable = companion.getDrawable(context, R.drawable.__res_0x7f081b22);
            if (drawable != null) {
                drawableMutate = drawable.mutate();
            }
            eCTabLayout2.setSelectedTabIndicator(drawableMutate);
            this.b.setTabMode(0);
            return;
        }
        this.b.setTabMaxWidth(UserPublishActiveness.INVALID_VALUE);
        this.b.setTabGravity(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, new FrameLayout.LayoutParams(-1, C357840Dtj.LIZIZ(48)));
        this.b.setSelectedTabIndicatorColor(0);
        this.b.setSelectedTabIndicator((Drawable) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MixTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = attributeSet;
        setClipChildren(false);
        ECTabLayout eCTabLayoutLIZ = LIZ(context);
        eCTabLayoutLIZ.setAnimation(null);
        eCTabLayoutLIZ.setNeedHideIndicatorWhenSingleTab(true);
        eCTabLayoutLIZ.setSelectedTabIndicatorHeight(C357840Dtj.LIZIZ(4));
        eCTabLayoutLIZ.setSelectedTabIndicatorColor(0);
        eCTabLayoutLIZ.setTabPaddingStart(0);
        eCTabLayoutLIZ.setTabPaddingEnd(0);
        eCTabLayoutLIZ.setClipChildren(false);
        addView(eCTabLayoutLIZ);
        this.b = eCTabLayoutLIZ;
        C590960Mzr c590960Mzr = new C590960Mzr(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c590960Mzr, new FrameLayout.LayoutParams(-1, -2));
        c590960Mzr.setClipChildren(false);
        addView(c590960Mzr);
        this.c = c590960Mzr;
        ExtensionsKt.gone(this);
        context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040bdc}).getString(0);
    }
}
