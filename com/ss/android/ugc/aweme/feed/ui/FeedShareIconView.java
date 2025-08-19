package com.ss.android.ugc.aweme.feed.ui;

import X.C0HHR;
import X.C0T9N;
import X.C0XNL;
import X.C1232170i3o;
import X.C2234501CQz;
import X.C791400UuN;
import X.InterfaceC1854170yF2;
import Y.ARunnableS372S0100000_36;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ui.FeedShareIconView;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class FeedShareIconView extends LinearLayout {
    public static final /* synthetic */ int p = 0;
    public RemoteImageView a;
    public TextView b;
    public ImageView c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String g;
    public Animator h;
    public Animator i;
    public final ARunnableS372S0100000_36 j;
    public final ARunnableS372S0100000_36 k;
    public final ARunnableS372S0100000_36 l;

    /* renamed from: m, reason: collision with root package name */
    public final ARunnableS372S0100000_36 f10096m;
    public InterfaceC1854170yF2 n;
    public boolean o;

    public InterfaceC1854170yF2 getCurrentConfig() {
        return this.n;
    }

    public final void LIZ() {
        if (this.f) {
            this.f = false;
            TimonTransmit.android_view_View_removeCallbacks(this, this.j);
            TimonTransmit.android_view_View_removeCallbacks(this, this.k);
            Animator animator = this.h;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.i;
            if (animator2 != null) {
                animator2.cancel();
            }
            C1232170i3o.LIZ.getClass();
            C1232170i3o.LIZIZ--;
        }
    }

    public final boolean LIZIZ(Long l) {
        InterfaceC1854170yF2 interfaceC1854170yF2 = this.n;
        if (interfaceC1854170yF2 == null) {
            return false;
        }
        if (!interfaceC1854170yF2.LJI(l) && !this.n.LIZ(l)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(boolean z) {
        InterfaceC1854170yF2 interfaceC1854170yF2 = this.n;
        if (interfaceC1854170yF2 != null) {
            interfaceC1854170yF2.LIZLLL(this.a, this.b, this.c);
            this.e = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.FeedShareIconView", "com_ss_android_ugc_aweme_feed_ui_FeedShareIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FeedShareIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = "";
        this.j = new ARunnableS372S0100000_36(this, 0);
        this.k = new ARunnableS372S0100000_36(this, 1);
        this.l = new ARunnableS372S0100000_36(this, 2);
        this.f10096m = new ARunnableS372S0100000_36(this, 3);
        this.o = false;
        if (!C791400UuN.LIZ() || ABManager.getInstance().getBooleanValue(true, "feed_layout_x2c_open_reverse_enable", 31744, false)) {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d09c3, this);
        } else {
            C2234501CQz.LIZJ(getContext(), R.layout.__res_0x7f0d09c3, this);
        }
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x3k);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x3l);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x3i);
        C0HHR.LJ(this.a, new C0T9N() { // from class: X.0yF3
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                FeedShareIconView feedShareIconView = this.LIZ;
                feedShareIconView.getClass();
                accessibilityNodeInfoCompat.setClassName(DmtTextView.class.getName());
                accessibilityNodeInfoCompat.setContentDescription(feedShareIconView.getContext().getString(R.string.__res_0x7f1181b8));
            }
        });
    }

    public final void LIZJ(int i, int i2, boolean z) {
        if (this.o == z) {
            return;
        }
        this.o = z;
        if (!z) {
            TimonTransmit.android_view_View_post(this, this.f10096m);
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.f10096m);
        InterfaceC1854170yF2 interfaceC1854170yF2 = this.n;
        if (interfaceC1854170yF2 == null) {
            return;
        }
        if (interfaceC1854170yF2.LJIIIIZZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("avatar_icon_call_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.FeedShareIconView", "com.ss.android.ugc.aweme.feed.ui.FeedShareIconView", "reportShowEvent", "()V", "0");
        }
        if (this.f) {
            return;
        }
        if (interfaceC1854170yF2.LJ(i2, i)) {
            if (this.d != this.e) {
                TimonTransmit.android_view_View_post(this, new ARunnableS372S0100000_36(this, 2));
            }
            InterfaceC1854170yF2 interfaceC1854170yF22 = this.n;
            if (interfaceC1854170yF22 != null) {
                interfaceC1854170yF22.LIZIZ();
            }
            InterfaceC1854170yF2 interfaceC1854170yF23 = this.n;
            if (interfaceC1854170yF23 != null) {
                interfaceC1854170yF23.LIZJ();
                return;
            }
            return;
        }
        if (!this.e) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new ARunnableS372S0100000_36(this, 4));
    }
}
