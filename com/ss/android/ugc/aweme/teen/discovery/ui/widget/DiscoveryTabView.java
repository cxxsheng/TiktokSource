package com.ss.android.ugc.aweme.teen.discovery.ui.widget;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.ui.SearchTabTextView;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DiscoveryTabView extends FrameLayout {
    public SearchTabTextView a;
    public SmartImageView b;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (SearchTabTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text1);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.zuk);
    }

    public final void setText(String str) {
        SearchTabTextView searchTabTextView = this.a;
        if (searchTabTextView != null) {
            searchTabTextView.setText(str);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        float f;
        super.setSelected(z);
        SearchTabTextView searchTabTextView = this.a;
        if (searchTabTextView != null) {
            if (z) {
                f = 18.0f;
            } else {
                f = 16.0f;
            }
            searchTabTextView.setTextSize(1, f);
        }
        SearchTabTextView searchTabTextView2 = this.a;
        if (searchTabTextView2 != null) {
            searchTabTextView2.setSelected(z);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.dis.ui.w.DiscoveryTabView", "com_ss_android_ugc_aweme_teen_discovery_ui_widget_DiscoveryTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setImage(UrlModel urlModel) {
        Integer width;
        final float fFloatValue;
        if (urlModel != null) {
            Integer height = urlModel.getHeight();
            if ((height == null || height.intValue() != 0) && ((width = urlModel.getWidth()) == null || width.intValue() != 0)) {
                float fDp2px = UnitUtils.dp2px(40);
                Integer height2 = urlModel.getHeight();
                Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
                float fFloatValue2 = fDp2px / height2.floatValue();
                Integer width2 = urlModel.getWidth();
                Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
                fFloatValue = fFloatValue2 * width2.floatValue();
            } else {
                fFloatValue = UnitUtils.dp2px(80);
            }
            SmartImageView smartImageView = this.b;
            if (smartImageView != null) {
                UiExtKt.LIZLLL(smartImageView, new Function1<ViewGroup.LayoutParams, Unit>() { // from class: com.ss.android.ugc.aweme.teen.discovery.ui.widget.DiscoveryTabView$setImage$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ViewGroup.LayoutParams layoutParams) {
                        ViewGroup.LayoutParams configLayoutParams = layoutParams;
                        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
                        configLayoutParams.width = (int) fFloatValue;
                        return Unit.INSTANCE;
                    }
                });
            }
            FrescoHelper.LIZJ(this.b, urlModel);
            SearchTabTextView searchTabTextView = this.a;
            if (searchTabTextView != null) {
                UiExtKt.LJIILL(searchTabTextView);
            }
            SmartImageView smartImageView2 = this.b;
            if (smartImageView2 != null) {
                UiExtKt.LJJIFFI(smartImageView2, true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
