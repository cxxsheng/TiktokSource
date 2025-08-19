package com.ss.android.ugc.aweme.teen.detailfeed.hotspot.feed;

import X.C0XNL;
import X.InterfaceC1306260jzJ;
import X.RunnableC1313760kBP;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.detailfeed.hotspot.feed.TeenHotSpotTextSwitcher;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenHotSpotTextSwitcher extends TextSwitcher {
    public final ScheduledExecutorService a;
    public ScheduledFuture<?> b;
    public final List<InterfaceC1306260jzJ> c;
    public Lifecycle d;
    public TeenHotSpot e;
    public int f;
    public List<TeenHotSpot> g;
    public int h;
    public boolean i;

    public final TeenHotSpot getCurrentItem() {
        return this.e;
    }

    public final int getIndex() {
        return this.f;
    }

    public final Lifecycle getLifecycle() {
        return this.d;
    }

    public final int getMCursor() {
        return this.h;
    }

    public final List<TeenHotSpot> getMList() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ScheduledFuture<?> scheduledFuture = this.b;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isCancelled()) {
                scheduledFuture.cancel(true);
            }
            this.b = null;
        }
        this.g.isEmpty();
        this.h = 0;
        this.f = 0;
    }

    public final void LIZ() {
        if (this.g.size() != 1 && this.b == null) {
            this.b = this.a.scheduleWithFixedDelay(new Runnable() { // from class: X.0kBQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TeenHotSpotTextSwitcher teenHotSpotTextSwitcher = this.a;
                    teenHotSpotTextSwitcher.getClass();
                    TimonTransmit.android_view_View_post(teenHotSpotTextSwitcher, new RunnableC1313760kBP(teenHotSpotTextSwitcher));
                }
            }, 0L, 3400L, TimeUnit.MILLISECONDS);
        }
    }

    public final List<TeenHotSpot> getHeaderList() {
        int i;
        if (this.g.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<TeenHotSpot> list = this.g;
        if (this.f < list.size()) {
            i = this.f;
        } else {
            i = 0;
        }
        TeenHotSpot teenHotSpot = list.get(i);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(teenHotSpot);
        for (TeenHotSpot teenHotSpot2 : this.g) {
            if (listMutableListOf.size() == 3) {
                break;
            }
            if (!Intrinsics.areEqual(teenHotSpot2.getTitle(), teenHotSpot.getTitle())) {
                listMutableListOf.add(teenHotSpot2);
            }
        }
        return CollectionsKt___CollectionsKt.toList(listMutableListOf);
    }

    public final void setCurrentItem(TeenHotSpot teenHotSpot) {
        this.e = teenHotSpot;
    }

    public final void setDialogShowing(boolean z) {
        this.i = z;
    }

    public final void setIndex(int i) {
        this.f = i;
    }

    public final void setLifecycle(Lifecycle lifecycle) {
        this.d = lifecycle;
    }

    public final void setMCursor(int i) {
        this.h = i;
    }

    public final void setMList(List<TeenHotSpot> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.g = list;
    }

    public final void setSpotChangeListener(InterfaceC1306260jzJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.c).add(listener);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.det2.hot.f.TeenHotSpotTextSwitcher", "com_ss_android_ugc_aweme_teen_detailfeed_hotspot_feed_TeenHotSpotTextSwitcher_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setHotSearchWords(List<TeenHotSpot> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return;
        }
        if (this.g.size() == list.size()) {
            int i = 0;
            for (Object obj : this.g) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((TeenHotSpot) obj).getHotId(), list.get(i).getHotId())) {
                    i = i2;
                }
            }
            return;
        }
        if (list.size() == 1) {
            this.g = list;
            this.h = 0;
            this.f = 0;
            TimonTransmit.android_view_View_post(this, new RunnableC1313760kBP(this));
            this.b = null;
            return;
        }
        this.h = 0;
        this.f = 0;
        this.g = list;
        LIZ();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View child, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        ((FrameLayout.LayoutParams) params).gravity = 17;
        super.addView(child, params);
    }

    public TeenHotSpotTextSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = ThreadPoolHelper.getScheduledExecutor();
        this.c = new ArrayList();
        setFactory(new ViewSwitcher.ViewFactory() { // from class: X.08fk
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                TextView textView = new TextView(this.LIZ.getContext());
                textView.setSingleLine();
                textView.setTextSize(1, 14.0f);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.__res_0x7f0606ba));
                textView.setIncludeFontPadding(false);
                textView.setGravity(8388627);
                return textView;
            }
        });
        setInAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f0102ef));
        setAnimateFirstView(false);
        setOutAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f0102f0));
        this.g = new ArrayList();
    }
}
