package com.ss.android.ugc.aweme.interaction.barrage;

import X.C08LZ;
import X.C0XNL;
import X.C1384100m0r;
import X.C1384110m0s;
import X.C1384140m0v;
import X.C21629419e5;
import X.C715600RvP;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.interaction.barrage.BarrageListView;
import com.ss.android.ugc.aweme.interaction.barrage.widget.VideoDescBarrageItemView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class BarrageListView extends C08LZ implements WeakHandler.IHandler {
    public final boolean b;
    public boolean c;
    public final float d;
    public final WeakHandler e;
    public final List<C1384140m0v> f;
    public final List<BaseBarrageItemView<?>> g;
    public final C1384100m0r h;
    public int i;
    public boolean j;
    public Function1<? super C715600RvP, Unit> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super C21629419e5, Unit> f10926m;
    public float n;

    public C1384100m0r getManager() {
        return this.h;
    }

    public final boolean getNoNeedScrollWhenOneBarrage() {
        return this.l;
    }

    public final int getCurrentPosition() {
        if (this.c) {
            return this.i + 1;
        }
        return this.i;
    }

    public final void LJFF() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.j = false;
        setMCurrentPosition(0);
        ((ArrayList) this.f).clear();
        ((ArrayList) this.g).clear();
    }

    public final void LJIIIIZZ() {
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            BaseBarrageItemView baseBarrageItemView = (BaseBarrageItemView) it.next();
            if (baseBarrageItemView instanceof VideoDescBarrageItemView) {
                ((VideoDescBarrageItemView) baseBarrageItemView).z.LJ();
                return;
            }
        }
    }

    public final void LJII() {
        if (this.j) {
            return;
        }
        List<BaseBarrageItemView<?>> list = this.g;
        if (list != null && !list.isEmpty()) {
            Iterator<BaseBarrageItemView<?>> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().d.pause();
            }
            this.e.sendEmptyMessage(1002);
        }
        this.j = true;
    }

    public final void LJIIIZ() {
        List<BaseBarrageItemView<?>> list;
        if (!this.j) {
            return;
        }
        this.j = false;
        if ((!this.c || ((ArrayList) this.f).size() != 1) && (list = this.g) != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) this.g).iterator();
            while (it.hasNext()) {
                ((BaseBarrageItemView) it.next()).d.resume();
            }
            LIZ(((BaseBarrageItemView) CollectionsKt___CollectionsKt.last((List) this.g)).LJ(0.0f));
        }
    }

    @Override // X.C08LZ
    public void setActionListener(Function1<? super C715600RvP, Unit> function1) {
        this.k = function1;
    }

    public final void setNoNeedScrollWhenOneBarrage(boolean z) {
        this.l = z;
    }

    public final void setDataCenterListener(Function1<? super C21629419e5, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f10926m = listener;
    }

    @Override // X.C08LZ
    public final void LIZ(long j) {
        if (this.c && ((ArrayList) this.f).size() == 1) {
            return;
        }
        this.j = false;
        if (!QmiHandler.hasMessages2(this.e, 1001)) {
            this.e.sendEmptyMessageDelayed(1001, j);
        }
    }

    public final void LIZLLL(C1384140m0v barrage) {
        Intrinsics.checkNotNullParameter(barrage, "barrage");
        this.c = true;
        ((ArrayList) this.f).add(barrage);
        C1384100m0r manager = getManager();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        manager.getClass();
        BaseBarrageItemView<?> baseBarrageItemViewLIZ = C1384100m0r.LIZ(context, barrage);
        baseBarrageItemViewLIZ.setActionListener(this.k);
        baseBarrageItemViewLIZ.setDataCenterListener(this.f10926m);
        LIZJ(baseBarrageItemViewLIZ, true);
    }

    public final void LJ(C1384110m0s c1384110m0s) {
        if (c1384110m0s == null) {
            return;
        }
        if (this.c) {
            ((ArrayList) this.f).add(c1384110m0s);
        } else {
            setMCurrentPosition(Math.min(this.i, ((ArrayList) this.f).size()));
            ((ArrayList) this.f).add(this.i, c1384110m0s);
        }
        LIZ(0L);
    }

    @Override // X.C08LZ, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.bar13", "com_ss_android_ugc_aweme_interaction_barrage_BarrageListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMCurrentPosition(int i) {
        Function2<Integer, C1384140m0v, Unit> positionChangeCallBack;
        this.i = i;
        if (i >= 0 && i < ((ArrayList) this.f).size() && (positionChangeCallBack = getPositionChangeCallBack()) != 0) {
            positionChangeCallBack.invoke(Integer.valueOf(i), ((ArrayList) this.f).get(i));
        }
    }

    public final void LJI(C1384110m0s c1384110m0s) {
        int i;
        if (c1384110m0s == null) {
            return;
        }
        int iIndexOf = ((ArrayList) this.f).indexOf(c1384110m0s);
        if (iIndexOf != -1 && iIndexOf < (i = this.i)) {
            setMCurrentPosition(i - 1);
        }
        ((ArrayList) this.f).remove(c1384110m0s);
        if (((ArrayList) this.f).size() == 1 && this.l) {
            LJII();
            LJIIIIZZ();
            C1384140m0v c1384140m0v = (C1384140m0v) ((ArrayList) this.f).get(0);
            LJFF();
            LIZLLL(c1384140m0v);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r9) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.barrage.BarrageListView.handleMsg(android.os.Message):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (isInLayout()) {
            super.addView(view, layoutParams);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lIf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.requestLayout();
                }
            });
            return;
        }
        try {
            super.addView(view, layoutParams);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.bar13", "av", "java/lang/NullPointerException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("child: " + view + ", params: " + layoutParams);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarrageListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
        this.d = UIUtils.dip2Px(context, 14.0f);
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BarrageListView_<init>_mHandler");
        this.e = weakHandler;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new C1384100m0r();
        this.f10926m = AFLambdaS385S0000000_27.get$arr$(75);
    }

    public final void LIZJ(final BaseBarrageItemView<?> baseBarrageItemView, boolean z) {
        float fDip2Px;
        if (!z && ((ArrayList) this.g).contains(baseBarrageItemView)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (z) {
            fDip2Px = 0.0f;
        } else {
            fDip2Px = (-baseBarrageItemView.getMeasureHeight()) + UIUtils.dip2Px(getContext(), 28.0f);
        }
        layoutParams.gravity = 80;
        layoutParams.leftMargin = (int) this.d;
        layoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), 80.0f);
        layoutParams.setMarginStart((int) this.d);
        layoutParams.setMarginEnd((int) UIUtils.dip2Px(getContext(), 80.0f));
        layoutParams.bottomMargin = (int) fDip2Px;
        addView(baseBarrageItemView, layoutParams);
        baseBarrageItemView.i = this.n;
        ((ArrayList) this.g).add(baseBarrageItemView);
        baseBarrageItemView.setAnimationListener(new Animator.AnimatorListener() { // from class: X.0m05
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, baseBarrageItemView);
                ((ArrayList) this.a.g).remove(baseBarrageItemView);
                BarrageListView barrageListView = this.a;
                if (!barrageListView.j && ((ArrayList) barrageListView.g).isEmpty()) {
                    BarrageListView barrageListView2 = this.a;
                    if (barrageListView2.b && !QmiHandler.hasMessages2(barrageListView2.e, 1001)) {
                        this.a.setMCurrentPosition(0);
                        this.a.LIZ(0L);
                    }
                }
            }
        });
    }
}
