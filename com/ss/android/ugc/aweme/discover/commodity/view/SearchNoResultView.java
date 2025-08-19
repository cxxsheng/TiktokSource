package com.ss.android.ugc.aweme.discover.commodity.view;

import X.C0XNL;
import X.C0Z0A;
import X.C1184560gp1;
import Y.ACListenerS0S3200000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchNoResultView extends FrameLayout {
    public Map<Integer, View> a;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.sea305", "com_ss_android_ugc_aweme_discover_commodity_view_SearchNoResultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchNoResultView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2f60, this);
    }

    public final void LIZIZ(SearchClickLinkConfig linkConfig, String str, String str2, String str3, Integer num) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(linkConfig, "linkConfig");
        if (num != null) {
            int iIntValue = num.intValue();
            try {
                LinearLayout linearLayout = (LinearLayout) LIZ(R.id.root_layout);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                linearLayout.setBackgroundColor(C1184560gp1.LIZIZ(context, R.color.BGPrimary, iIntValue, false));
                TextView textView = (TextView) LIZ(R.id.ow0);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView.setTextColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060198, iIntValue, false));
                TextView textView2 = (TextView) LIZ(R.id.ou__res_0x7f0a6320);
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView2.setTextColor(C1184560gp1.LIZIZ(context3, R.color.__res_0x7f060117, iIntValue, false));
                Drawable drawableMutate = ((TextView) LIZ(R.id.ou__res_0x7f0a6320)).getBackground().mutate();
                if (drawableMutate instanceof GradientDrawable) {
                    gradientDrawable = (GradientDrawable) drawableMutate;
                    if (gradientDrawable != null) {
                        Context context4 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        gradientDrawable.setColor(C1184560gp1.LIZIZ(context4, R.color.__res_0x7f060180, iIntValue, false));
                    }
                } else {
                    gradientDrawable = null;
                }
                ((TextView) LIZ(R.id.ou__res_0x7f0a6320)).setBackground(gradientDrawable);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.sea305", "bi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ((TextView) LIZ(R.id.ow0)).setText(linkConfig.getTitle());
        ((TextView) LIZ(R.id.ou__res_0x7f0a6320)).setText(linkConfig.getRedirectTitle());
        C0Z0A.LIZLLL(str, str2, str3, "activity_no_result");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.ou__res_0x7f0a6320), new ACListenerS0S3200000_4(this, linkConfig, str, str2, str3, 1));
    }
}
