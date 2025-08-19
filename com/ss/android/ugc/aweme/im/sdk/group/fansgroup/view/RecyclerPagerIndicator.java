package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view;

import X.C0XNL;
import X.C1707880uR5;
import X.C1865690yXc;
import Y.ASListenerS24S0100000_36;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.RecyclerPagerIndicator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class RecyclerPagerIndicator extends LinearLayout {
    public int a;
    public final int b;
    public final int c;
    public FansGroupBannerRecyclerView d;
    public int e;
    public final Lazy f;

    private final ASListenerS24S0100000_36 getScrollListener() {
        return (ASListenerS24S0100000_36) this.f.getValue();
    }

    public final void LIZIZ() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (i == this.e) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setAlpha(1.0f);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setAlpha(0.34f);
            }
        }
    }

    public final void setCurrent(int i) {
        this.e = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.v.RecyclerPagerIndicator", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_view_RecyclerPagerIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerPagerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        AhaUtil.Companion.getClass();
        this.b = C1865690yXc.LIZ(5.0f);
        this.c = C1865690yXc.LIZ(4.0f);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    }

    public final void LIZ(int i, FansGroupBannerRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = i;
        this.d = recyclerView;
        setOrientation(0);
        if (i <= 1) {
            C1707880uR5.LIZLLL(this);
            return;
        }
        FansGroupBannerRecyclerView fansGroupBannerRecyclerView = this.d;
        if (fansGroupBannerRecyclerView != null) {
            fansGroupBannerRecyclerView.addOnScrollListener(getScrollListener());
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0xln
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerPagerIndicator recyclerPagerIndicator = this.a;
                int i2 = recyclerPagerIndicator.a;
                IMViewExtKt.LJIIIZ(recyclerPagerIndicator, (recyclerPagerIndicator.b * i2) + ((i2 - 1) * recyclerPagerIndicator.c));
                int i3 = recyclerPagerIndicator.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    View view = new View(recyclerPagerIndicator.getContext());
                    int i5 = recyclerPagerIndicator.b;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(i5, i5));
                    if (i4 != 0) {
                        IMViewExtKt.LIZJ(view, recyclerPagerIndicator.c);
                    }
                    view.setBackground(ContextCompat.getDrawable(recyclerPagerIndicator.getContext(), R.drawable.im_pager_indicator));
                    recyclerPagerIndicator.addView(view);
                }
                recyclerPagerIndicator.LIZIZ();
                recyclerPagerIndicator.requestLayout();
            }
        });
    }
}
