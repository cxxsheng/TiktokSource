package com.edu.onetex.widget;

import X.C0XNL;
import X.C1284304ta;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RetryImageLayout extends FrameLayout implements View.OnClickListener {
    public static final C1284304ta Companion = new Object() { // from class: X.04ta
    };
    public static final Handler HANDLER;
    public HashMap _$_findViewCache;
    public final Runnable enableAgain;
    public boolean enabledClick;
    public ImageView imageView;
    public View.OnClickListener outerRetryListener;
    public View retryBtn;

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public boolean com_edu_onetex_widget_RetryImageLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_edu_onetex_widget_RetryImageLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_edu_onetex_widget_RetryImageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final ImageView getImageView() {
        ImageView imageView = this.imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
        }
        return imageView;
    }

    public final View getRetryBtn() {
        View view = this.retryBtn;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        }
        return view;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.04ta] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RetryImageLayout_<clinit>_HANDLER");
        HANDLER = transmitHandler;
    }

    private final void doClick(View view) {
        View.OnClickListener onClickListener = this.outerRetryListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public final void setImageView(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.imageView = imageView;
    }

    public final void setOnRetryClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.outerRetryListener = clickListener;
    }

    public final void setRetryBtn(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.retryBtn = view;
    }

    public RetryImageLayout(Context context) {
        this(context, null, 0);
    }

    public final void setRetryVisible(boolean z) {
        int i;
        View view = this.retryBtn;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public void com_edu_onetex_widget_RetryImageLayout__onClick$___twin___(View view) {
        if (this.retryBtn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        }
        if (!(!Intrinsics.areEqual(r1, view)) && this.enabledClick) {
            this.enabledClick = false;
            HANDLER.postDelayed(this.enableAgain, 500L);
            doClick(view);
        }
    }

    public RetryImageLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void com_edu_onetex_widget_RetryImageLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(RetryImageLayout retryImageLayout, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_edu_onetex_widget_RetryImageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(retryImageLayout, view);
        } else {
            OperateMonitor.onClick(view, retryImageLayout.getClass().getName());
            com_edu_onetex_widget_RetryImageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(retryImageLayout, view);
        }
    }

    public static boolean com_edu_onetex_widget_RetryImageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RetryImageLayout retryImageLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(retryImageLayout.com_edu_onetex_widget_RetryImageLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, retryImageLayout);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void com_edu_onetex_widget_RetryImageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(RetryImageLayout retryImageLayout, View view) {
        String simpleName;
        retryImageLayout.com_edu_onetex_widget_RetryImageLayout__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(retryImageLayout.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryImageLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.enabledClick = true;
        this.enableAgain = new Runnable() { // from class: X.04tZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.enabledClick = true;
            }
        };
        FrameLayout.inflate(context, R.layout.__res_0x7f0d271d, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.si__res_0x7f0a7a75);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.onetex_image_iv)");
        this.imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.si__res_0x7f0a7a76);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.onetex_image_retry_tv)");
        this.retryBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
    }
}
