package com.ss.android.ugc.aweme.teen.fallback.ui;

import X.AbstractC2139108Jm;
import X.C0XNL;
import X.C2138708Ji;
import Y.ACListenerS31S1100000_4;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MainBottomTabViewFallback extends LinearLayout {
    public LinearLayout a;
    public View b;
    public int c;
    public final LinkedHashMap<String, AbstractC2139108Jm> d;
    public String e;

    public final String getCurrentTab() {
        return this.e;
    }

    public final LinearLayout getMTabRootView() {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTabRootView");
        return null;
    }

    public final void setCurrentTab(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void setMTabRootView(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.a = linearLayout;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.ui.MainBottomTabViewFallback", "com_ss_android_ugc_aweme_teen_fallback_ui_MainBottomTabViewFallback_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainBottomTabViewFallback(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        LinkedHashMap<String, AbstractC2139108Jm> linkedHashMap = new LinkedHashMap<>();
        this.d = linkedHashMap;
        this.e = "TEEN_TAB_HOME";
        setOrientation(1);
        View view = new View(getContext());
        this.b = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, 1));
        View view2 = this.b;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDivider");
            view2 = null;
        }
        addView(view2);
        setMTabRootView(new LinearLayout(getContext()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMTabRootView(), new LinearLayout.LayoutParams(-1, -1));
        getMTabRootView().setOrientation(0);
        addView(getMTabRootView());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        linkedHashMap.put("TEEN_TAB_HOME", new C2138708Ji(context2, R.string.__res_0x7f1188fa, "TEEN_TAB_HOME"));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        linkedHashMap.put("TEEN_TAB_DISCOVER", new C2138708Ji(context3, R.string.__res_0x7f1188f3, "TEEN_TAB_DISCOVER"));
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        linkedHashMap.put("TEEN_TAB_PROFILE", new C2138708Ji(context4, R.string.__res_0x7f118900, "TEEN_TAB_PROFILE"));
        if (getMTabRootView().getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getMTabRootView());
        }
        int screenWidth = UIUtils.getScreenWidth(getContext()) / linkedHashMap.size();
        Activity activity = ViewUtils.getActivity(getContext());
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        for (Map.Entry<String, AbstractC2139108Jm> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            AbstractC2139108Jm value = entry.getValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(value, new LinearLayout.LayoutParams(screenWidth, -1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(value, new ACListenerS31S1100000_4(fragmentActivity, key, 12));
            getMTabRootView().addView(value);
        }
    }
}
