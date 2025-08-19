package com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter;

import X.C0YXE;
import X.C1685140tqP;
import X.InterfaceC2363391HWs;
import Y.AObjectS170S0100000_33;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowGestureCollectPresenter;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.DVideoGestureContainer;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelSmallWindowGestureCollectPresenter extends MLVideoChannelBaseQPresenter {
    public final float h;
    public float i;
    public float j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11347m;
    public final Lazy n;
    public final AObjectS170S0100000_33 o;
    public final C1685140tqP p;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C0YXE c0yxe = (C0YXE) this.f11347m.getValue();
        if (c0yxe != null && (mutableLiveData = c0yxe.b) != null) {
            mutableLiveData.removeObserver(this.o);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tqP] */
    public MLChannelSmallWindowGestureCollectPresenter() {
        super(null);
        this.h = 10.0f;
        this.k = true;
        this.f11347m = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 688));
        this.n = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 689));
        this.o = new AObjectS170S0100000_33(this, 310);
        this.p = new InterfaceC2363391HWs() { // from class: X.0tqP
            @Override // X.InterfaceC2363391HWs
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLJ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void onUp(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIZ(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJLJJL(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILLL(C09F6 scaleParams) {
                Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLIIZ(MotionEvent motionEvent) {
                C1685160tqR c1685160tqR;
                DVideoGestureContainer dVideoGestureContainer = (DVideoGestureContainer) this.a.getQuery().viewNullable();
                if (dVideoGestureContainer != null && !dVideoGestureContainer.getDisallowContainerInterceptEvent() && (c1685160tqR = (C1685160tqR) this.a.n.getValue()) != null) {
                    c1685160tqR.al1();
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void onLongPress(MotionEvent e) {
                ViewParent parent;
                Intrinsics.checkNotNullParameter(e, "e");
                DVideoGestureContainer dVideoGestureContainer = (DVideoGestureContainer) this.a.getQuery().viewNullable();
                if (dVideoGestureContainer != null && !dVideoGestureContainer.getDisallowContainerInterceptEvent()) {
                    C1685160tqR c1685160tqR = (C1685160tqR) this.a.n.getValue();
                    if (c1685160tqR != null) {
                        c1685160tqR.Yk1(true);
                    }
                    MLChannelSmallWindowGestureCollectPresenter mLChannelSmallWindowGestureCollectPresenter = this.a;
                    mLChannelSmallWindowGestureCollectPresenter.k = false;
                    View viewViewNullable = mLChannelSmallWindowGestureCollectPresenter.getQuery().viewNullable();
                    if (viewViewNullable != null && (parent = viewViewNullable.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }

            @Override // X.InterfaceC2363391HWs
            public void onTouchEvent(MotionEvent motionEvent) {
                C0YXE c0yxe;
                MutableLiveData<Boolean> mutableLiveData;
                ViewParent parent;
                C1685160tqR c1685160tqR;
                if (motionEvent != null && (c0yxe = (C0YXE) this.a.f11347m.getValue()) != null && (mutableLiveData = c0yxe.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    MLChannelSmallWindowGestureCollectPresenter mLChannelSmallWindowGestureCollectPresenter = this.a;
                    mLChannelSmallWindowGestureCollectPresenter.getClass();
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                        mLChannelSmallWindowGestureCollectPresenter.k = true;
                        mLChannelSmallWindowGestureCollectPresenter.l = false;
                        View viewViewNullable = mLChannelSmallWindowGestureCollectPresenter.getQuery().viewNullable();
                        if (viewViewNullable != null && (parent = viewViewNullable.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    MLChannelSmallWindowGestureCollectPresenter mLChannelSmallWindowGestureCollectPresenter2 = this.a;
                    if (mLChannelSmallWindowGestureCollectPresenter2.k) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action == 2) {
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float fAbs = Math.abs(x - mLChannelSmallWindowGestureCollectPresenter2.j);
                                float fAbs2 = Math.abs(y - mLChannelSmallWindowGestureCollectPresenter2.i);
                                if (fAbs < fAbs2 && fAbs2 > mLChannelSmallWindowGestureCollectPresenter2.h) {
                                    mLChannelSmallWindowGestureCollectPresenter2.l = true;
                                    return;
                                } else if (fAbs > fAbs2 && fAbs > mLChannelSmallWindowGestureCollectPresenter2.h) {
                                    mLChannelSmallWindowGestureCollectPresenter2.k = false;
                                }
                            }
                        } else {
                            mLChannelSmallWindowGestureCollectPresenter2.j = motionEvent.getX();
                            mLChannelSmallWindowGestureCollectPresenter2.i = motionEvent.getY();
                        }
                    }
                    if (!this.a.l && motionEvent.getPointerCount() == 1 && (c1685160tqR = (C1685160tqR) this.a.n.getValue()) != null) {
                        c1685160tqR.Zk1(motionEvent);
                    }
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void V(MLChannelPlayableCardModel params) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        C0YXE c0yxe = (C0YXE) this.f11347m.getValue();
        if (c0yxe != null && (mutableLiveData = c0yxe.b) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), this.o);
        }
    }
}
