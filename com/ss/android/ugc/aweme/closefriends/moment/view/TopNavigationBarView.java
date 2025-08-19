package com.ss.android.ugc.aweme.closefriends.moment.view;

import X.C0XNL;
import X.C1119820f8b;
import X.C1474405j9;
import X.C8389039k;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetIconRedDotBeat;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TopNavigationBarView extends FrameLayout {
    public final ImageView a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final DuxImageView f;
    public final ImageView g;
    public final ImageView h;
    public boolean i;

    public final int getBackIcon() {
        return R.drawable.__res_0x7f081d72;
    }

    public final void setEnterFrom(String str) {
    }

    public final View getPublishRatioIcon() {
        return this.h;
    }

    public final View getTextStickerIcon() {
        return this.g;
    }

    public final void setCameraFeatureViewAlpha(float f) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(f);
        }
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            imageView2.setAlpha(f);
        }
    }

    public final void setLeftClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        ImageView imageView = this.a;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, clickListener);
        }
    }

    public final void setLeftIcon(int i) {
        ImageView imageView;
        if (i != 0 && (imageView = this.a) != null) {
            imageView.setImageResource(i);
        }
    }

    public final void setOnClickFeedWidgetGuideListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        View view = this.e;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, clickListener);
        }
    }

    public final void setRightIcon(int i) {
        ImageView imageView;
        if (i != 0 && (imageView = this.b) != null) {
            imageView.setImageResource(i);
        }
    }

    public final void setBackToCameraAlpha(float f) {
        View view;
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setAlpha(f);
        }
        if (C8389039k.LIZ() && (view = this.e) != null) {
            view.setAlpha(f);
        }
    }

    public final void setRightAlpha(float f) {
        boolean z;
        int i = (int) (255 * f);
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageAlpha(i);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
        }
    }

    public final void setRightClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        ImageView imageView = this.b;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, clickListener, 358));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.v.TopNavigationBarView", "com_ss_android_ugc_aweme_closefriends_moment_view_TopNavigationBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCameraFeatureViewImageAlpha(float f) {
        boolean z;
        int i = (int) (255 * f);
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setImageAlpha(i);
        }
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            imageView2.setImageAlpha(i);
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            imageView3.setEnabled(z);
        }
        ImageView imageView4 = this.d;
        if (imageView4 != null) {
            imageView4.setEnabled(z);
        }
    }

    public final void setFoundationViewVisible(boolean z) {
        int i;
        ImageView imageView;
        ImageView imageView2;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        ImageView imageView3 = this.c;
        if ((imageView3 == null || imageView3.getVisibility() != 8) && (imageView = this.c) != null) {
            imageView.setVisibility(i);
        }
        ImageView imageView4 = this.d;
        if ((imageView4 != null && imageView4.getVisibility() == 8) || (imageView2 = this.d) == null) {
            return;
        }
        imageView2.setVisibility(i);
    }

    public static void LIZ(TopNavigationBarView topNavigationBarView, boolean z) {
        int i;
        DuxImageView duxImageView;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        if (C8389039k.LIZ()) {
            C1119820f8b c1119820f8b = C1119820f8b.LIZ;
            Context context = topNavigationBarView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!c1119820f8b.LIZ(context)) {
                View view = topNavigationBarView.e;
                if (view != null) {
                    view.setVisibility(i);
                }
                if (z && !topNavigationBarView.i) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
                    if (C8389039k.LIZ() && CloseFriendsWidgetIconRedDotBeat.LJ.LIZIZ()) {
                        i2 = 1;
                    }
                    eventMapBuilderNewBuilder.appendParam("unread_dot", i2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_widget_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.view.TopNavigationBarView", "com.ss.android.ugc.aweme.closefriends.moment.view.TopNavigationBarView", "mobFeedWidgetIconShow", "()V", "0");
                    topNavigationBarView.i = true;
                }
                if (C8389039k.LIZ() && CloseFriendsWidgetIconRedDotBeat.LJ.LIZIZ() && (duxImageView = topNavigationBarView.f) != null) {
                    duxImageView.setVisibility(i);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopNavigationBarView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1017, this, true);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nqt);
        this.a = imageView;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nq2);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nqs);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nqp);
        if (C8389039k.LIZ()) {
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mzq);
            if (C8389039k.LIZ()) {
                this.f = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mzr);
            }
        }
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nq7);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nq0);
        setLeftIcon(getBackIcon());
        C1474405j9.LIZ(imageView, "关闭，按钮");
    }
}
