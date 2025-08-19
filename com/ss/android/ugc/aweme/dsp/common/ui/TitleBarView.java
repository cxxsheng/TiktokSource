package com.ss.android.ugc.aweme.dsp.common.ui;

import X.C0L3A;
import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.dsp.common.ui.TitleBarView;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import defpackage.v2;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TitleBarView extends FrameLayout {
    public final TextView a;
    public final ImageView b;
    public C0L3A c;
    public final DuxTextView d;

    public final String getPurchaseID() {
        Object tag;
        DuxTextView duxTextView = this.d;
        if (duxTextView != null) {
            tag = duxTextView.getTag();
        } else {
            tag = null;
        }
        if (!(tag instanceof String)) {
            return null;
        }
        return (String) tag;
    }

    public final void setBackListener(C0L3A backInterceptListener) {
        Intrinsics.checkNotNullParameter(backInterceptListener, "backInterceptListener");
        this.c = backInterceptListener;
    }

    public final void setTitle(String str) {
        this.a.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.com.ui.TitleBarView", "com_ss_android_ugc_aweme_dsp_common_ui_TitleBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setArrowType(int i) {
        if (i == -1) {
            this.b.setVisibility(8);
        } else if (i == 0) {
            this.b.setImageResource(R.drawable.__res_0x7f0873d2);
        } else {
            if (i != 1) {
                return;
            }
            this.b.setImageResource(R.drawable.__res_0x7f0844f4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleBarView(Context context, AttributeSet attributeSet) throws Throwable {
        Context contextThemeWrapper;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(ViewUtils.getActivity(context).getTheme(), context.getTheme())) {
            contextThemeWrapper = new ContextThemeWrapper(context, R.style.__res_0x7f120590);
        } else {
            contextThemeWrapper = context;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextThemeWrapper), R.layout.__res_0x7f0d2463, this, true);
        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 10.0f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k4t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new DebounceOnClickListener() { // from class: X.0L3B
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                Activity activity;
                TitleBarView titleBarView = this.a;
                C0L3A c0l3a = titleBarView.c;
                if ((c0l3a != null && c0l3a.LIZ()) || (activity = ViewUtils.getActivity(titleBarView.getContext())) == null) {
                    return;
                }
                activity.finish();
            }
        });
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3j7_res_0x7f0abff5);
        if (duxTextView != null) {
            duxTextView.setTag(UUID.randomUUID().toString());
        } else {
            duxTextView = null;
        }
        this.d = duxTextView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04013e, R.attr.__res_0x7f040c2e});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(1);
        int i = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        setTitle(string);
        setArrowType(i);
    }
}
