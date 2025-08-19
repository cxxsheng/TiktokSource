package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view;

import X.C0XNL;
import Y.ASListenerS0S0100000_2;
import Y.ATListenerS613S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.adapter.OperationBannerAdapter;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.FansGroupBannerRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.OperationBannerViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class FansGroupBannerRecyclerView extends RecyclerView implements ByteXGenericLifecycleObserver {
    public String a;
    public int b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public final String getEnterFrom() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        IMLog iMLog = IMLog.LIZ;
        setAutoPlay(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        IMLog iMLog = IMLog.LIZ;
        setAutoPlay(true);
    }

    public final OperationBannerAdapter getMAdapter() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter instanceof OperationBannerAdapter) {
            return (OperationBannerAdapter) adapter;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IMLog iMLog = IMLog.LIZ;
        setAutoPlay(false);
    }

    public final int getCurrentPosition() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            return linearLayoutManager.findLastVisibleItemPosition();
        }
        return 1073741823;
    }

    private final void setMAdapter(OperationBannerAdapter operationBannerAdapter) {
        setAdapter(operationBannerAdapter);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.v.FansGroupBannerRecyclerView", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_view_FansGroupBannerRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAutoPlay(boolean z) {
        OperationBannerAdapter operationBannerAdapter;
        OperationBannerAdapter operationBannerAdapter2;
        if (z) {
            RecyclerView.Adapter adapter = getAdapter();
            if ((adapter instanceof OperationBannerAdapter) && (operationBannerAdapter2 = (OperationBannerAdapter) adapter) != null) {
                operationBannerAdapter2.d = PageSessionHandleDelay.DEFAULT;
                QmiHandler.removeMessages2((Handler) operationBannerAdapter2.c.getValue(), 0);
                ((Handler) operationBannerAdapter2.c.getValue()).sendEmptyMessageDelayed(0, PageSessionHandleDelay.DEFAULT);
                return;
            }
            return;
        }
        RecyclerView.Adapter adapter2 = getAdapter();
        if (!(adapter2 instanceof OperationBannerAdapter) || (operationBannerAdapter = (OperationBannerAdapter) adapter2) == null) {
            return;
        }
        QmiHandler.removeMessages2((Handler) operationBannerAdapter.c.getValue(), 0);
    }

    public final void LJIJJLI(FansGroupOperationBannerConf bannerConf, String enterFrom) {
        int size;
        Intrinsics.checkNotNullParameter(bannerConf, "bannerConf");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = enterFrom;
        OperationBannerAdapter mAdapter = getMAdapter();
        if (mAdapter != null) {
            mAdapter.b = bannerConf;
            mAdapter.notifyDataSetChanged();
        }
        OperationBannerAdapter mAdapter2 = getMAdapter();
        if (mAdapter2 != null) {
            mAdapter2.notifyDataSetChanged();
        }
        List<FansGroupOperationBannerInfo> listLIZ = bannerConf.LIZ();
        if (listLIZ != null) {
            size = listLIZ.size();
        } else {
            size = 1;
        }
        this.b = 1073741823 - (1073741823 % size);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.05dF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FansGroupBannerRecyclerView fansGroupBannerRecyclerView = this.a;
                fansGroupBannerRecyclerView.scrollToPosition(fansGroupBannerRecyclerView.b);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansGroupBannerRecyclerView(final Context context, AttributeSet attributeSet) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = 1073741823;
        setLayoutManager(new LinearLayoutManager(context, 0, false));
        new PagerSnapHelper().attachToRecyclerView(this);
        setMAdapter(new OperationBannerAdapter(this));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS613S0100000_2(this, 5));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.05dC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getVisibility() == 0) {
                    int i = OperationBannerViewHolder.l;
                    Rect rectLIZ = C1437605dD.LIZ(context);
                    IMViewExtKt.LJIIIZ(this.a, rectLIZ.width());
                    IMViewExtKt.LIZIZ(this.a, rectLIZ.height());
                    this.a.requestLayout();
                }
            }
        });
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        addOnScrollListener(new ASListenerS0S0100000_2(this, 6));
    }
}
