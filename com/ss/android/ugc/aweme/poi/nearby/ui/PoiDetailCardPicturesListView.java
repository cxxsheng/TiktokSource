package com.ss.android.ugc.aweme.poi.nearby.ui;

import X.C0E4I;
import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.ATListenerS626S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.poi.nearby.ui.PoiDetailCardPicturesListView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class PoiDetailCardPicturesListView extends FrameLayout {
    public final int a;
    public final int b;
    public String c;
    public SmartImageView d;
    public RecyclerView e;
    public View.OnClickListener f;
    public View.OnLongClickListener g;

    public final View.OnClickListener getMClickListener() {
        return this.f;
    }

    public final View.OnLongClickListener getMLongClickListener() {
        return this.g;
    }

    public final RecyclerView getRecyclerView() {
        return this.e;
    }

    public final SmartImageView getSinglePictureView() {
        return this.d;
    }

    public final void setMClickListener(View.OnClickListener onClickListener) {
        this.f = onClickListener;
    }

    public final void setMLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.g = onLongClickListener;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.e = recyclerView;
    }

    public final void setSinglePictureView(SmartImageView smartImageView) {
        this.d = smartImageView;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.g = onLongClickListener;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onLongClickListener = new C0E4I(this, onLongClickListener);
        }
        super.setOnLongClickListener(onLongClickListener);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.nea.ui.PoiDetailCardPicturesListView", "com_ss_android_ugc_aweme_poi_nearby_ui_PoiDetailCardPicturesListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f = onClickListener;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(this, onClickListener);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(this, onClickListener);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListener);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailCardPicturesListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int iDp2px = UnitUtils.dp2px(2.0d);
        this.a = iDp2px;
        this.b = UnitUtils.dp2px(35.0d) + (iDp2px * 2);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2958, this);
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ncs);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wpa);
        this.e = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0WRp
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int i;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    super.getItemOffsets(outRect, view, parent, state);
                    if (childAdapterPosition == 0) {
                        i = 0;
                    } else {
                        i = this.a.a;
                    }
                    outRect.set(i, 0, 0, 0);
                }
            });
        }
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 != null) {
            TimonTransmit.android_view_View_post(recyclerView3, new Runnable() { // from class: X.0WRm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height;
                    int width;
                    RecyclerView recyclerView4;
                    ViewGroup.LayoutParams layoutParams;
                    RecyclerView recyclerView5 = this.a.getRecyclerView();
                    if (recyclerView5 != null) {
                        height = recyclerView5.getHeight();
                    } else {
                        height = 0;
                    }
                    PoiDetailCardPicturesListView poiDetailCardPicturesListView = this.a;
                    int i = (height * 2) + poiDetailCardPicturesListView.b;
                    RecyclerView recyclerView6 = poiDetailCardPicturesListView.getRecyclerView();
                    if (recyclerView6 != null && 1 <= (width = recyclerView6.getWidth()) && width < i && (recyclerView4 = this.a.getRecyclerView()) != null) {
                        RecyclerView recyclerView7 = this.a.getRecyclerView();
                        if (recyclerView7 != null && (layoutParams = recyclerView7.getLayoutParams()) != null) {
                            layoutParams.height = (width - this.a.b) / 2;
                        } else {
                            layoutParams = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView4, layoutParams);
                    }
                }
            });
        }
        Context context2 = viewInflate.getContext();
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0WRn
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLongPress(e);
                View.OnLongClickListener mLongClickListener = this.a.getMLongClickListener();
                if (mLongClickListener != null) {
                    mLongClickListener.onLongClick(this.a);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                View.OnClickListener mClickListener = this.a.getMClickListener();
                if (mClickListener != null) {
                    mClickListener.onClick(this.a);
                    return true;
                }
                return true;
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiDetailCardPicturesListView_<init>");
        GestureDetector gestureDetector = new GestureDetector(context2, simpleOnGestureListener, transmitHandler);
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView4, new ATListenerS626S0100000_20(gestureDetector, 12));
        }
    }
}
