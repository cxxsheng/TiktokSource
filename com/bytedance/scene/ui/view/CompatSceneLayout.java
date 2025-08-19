package com.bytedance.scene.ui.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class CompatSceneLayout extends LinearLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.sce.ui.v.CompatSceneLayout", "com_bytedance_scene_ui_view_CompatSceneLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wwj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent() == this) {
                windowInsets = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.dispatchApplyWindowInsets(windowInsets);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StatusBarView parent must be ");
                sb.append(getClass().getSimpleName());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
        if (windowInsets.isConsumed()) {
            return windowInsets;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wwa);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent() == this) {
                windowInsets = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.dispatchApplyWindowInsets(windowInsets);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NavigationBarView parent must be ");
                sb2.append(getClass().getSimpleName());
                throw new IllegalStateException(StringBuilderCache.release(sb2));
            }
        }
        if (windowInsets.isConsumed()) {
            return windowInsets;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById && childAt != viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) {
                windowInsets = childAt.dispatchApplyWindowInsets(windowInsets);
                if (windowInsets.isConsumed()) {
                    break;
                }
            }
        }
        return windowInsets;
    }

    public CompatSceneLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
