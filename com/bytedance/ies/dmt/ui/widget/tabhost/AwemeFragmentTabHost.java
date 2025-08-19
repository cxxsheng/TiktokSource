package com.bytedance.ies.dmt.ui.widget.tabhost;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AwemeFragmentTabHost extends FragmentTabHost {
    public static boolean a;

    @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        if (!a) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttachedToWindow: ");
            sb.append(this);
            ALog.e("AwemeFragmentTabHost", StringBuilderCache.release(sb), new Throwable());
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (!a) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetachedFromWindow: ");
            sb.append(this);
            ALog.e("AwemeFragmentTabHost", StringBuilderCache.release(sb), new Throwable());
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AwemeFragmentTabHost(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.tabhost.AwemeFragmentTabHost", "com_bytedance_ies_dmt_ui_widget_tabhost_AwemeFragmentTabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeFragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
