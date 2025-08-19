package com.bytedance.android.xr.fusion.feedshare;

import X.C0XNL;
import X.C1814150xCU;
import X.C1816190xFm;
import X.C1828420xZV;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FeedShareFloatWindowInviteFriendView extends FrameLayout implements ByteXGenericLifecycleObserver {
    public final String a;
    public final View b;
    public final RecyclerView c;
    public final C1814150xCU d;
    public boolean e;
    public final List<C1816190xFm> f;
    public Long g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final Long getLastShowMemberUid() {
        return this.g;
    }

    public final void setLastShowMemberUid(Long l) {
        this.g = l;
    }

    public static final class AdvanceLinearLayoutManager extends LinearLayoutManager {
        public final Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdvanceLinearLayoutManager(Context context) {
            super(context, 0, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.a = context;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            C1828420xZV c1828420xZV = new C1828420xZV(this.a);
            c1828420xZV.setTargetPosition(i);
            startSmoothScroll(c1828420xZV);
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.FeedShareFloatWindowInviteFriendView", "com_bytedance_android_xr_fusion_feedshare_FeedShareFloatWindowInviteFriendView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareFloatWindowInviteFriendView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "FeedShareFloatWindowInviteFriendView";
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4520, this);
        this.b = viewInflate;
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wlw);
        this.d = new C1814150xCU(context);
        this.f = new ArrayList();
        XQContext.INSTANCE.getMainHandler();
    }
}
