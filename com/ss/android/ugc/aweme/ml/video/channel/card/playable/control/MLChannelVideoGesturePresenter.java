package com.ss.android.ugc.aweme.ml.video.channel.card.playable.control;

import X.C1685130tqO;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import X.InterfaceC2334408yZ;
import X.InterfaceC2363391HWs;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.MLChannelVideoGesturePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.DVideoGestureContainer;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelVideoGesturePresenter extends MLVideoChannelBaseQPresenter {
    public final float h;
    public float i;
    public float j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11334m;
    public final C1685130tqO n;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tqO] */
    public MLChannelVideoGesturePresenter() {
        super(null);
        this.h = 10.0f;
        this.k = true;
        this.f11334m = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 617));
        this.n = new InterfaceC2363391HWs() { // from class: X.0tqO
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
                DVideoGestureContainer dVideoGestureContainer = (DVideoGestureContainer) this.a.getQuery().viewNullable();
                if (dVideoGestureContainer != null && !dVideoGestureContainer.getDisallowContainerInterceptEvent()) {
                    Log.d("VideoGesturePresenter", "[onSingleTapGesture]");
                    C1685160tqR c1685160tqR = (C1685160tqR) this.a.f11334m.getValue();
                    if (c1685160tqR != null) {
                        c1685160tqR.al1();
                    }
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void onLongPress(MotionEvent e) {
                ViewParent parent;
                Intrinsics.checkNotNullParameter(e, "e");
                DVideoGestureContainer dVideoGestureContainer = (DVideoGestureContainer) this.a.getQuery().viewNullable();
                if (dVideoGestureContainer != null && !dVideoGestureContainer.getDisallowContainerInterceptEvent()) {
                    Log.d("VideoGesturePresenter", "[onLongPress]");
                    C1685160tqR c1685160tqR = (C1685160tqR) this.a.f11334m.getValue();
                    if (c1685160tqR != null) {
                        c1685160tqR.Yk1(true);
                    }
                    MLChannelVideoGesturePresenter mLChannelVideoGesturePresenter = this.a;
                    mLChannelVideoGesturePresenter.k = false;
                    View viewViewNullable = mLChannelVideoGesturePresenter.getQuery().viewNullable();
                    if (viewViewNullable != null && (parent = viewViewNullable.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
            @Override // X.InterfaceC2363391HWs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onTouchEvent(android.view.MotionEvent r9) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1685130tqO.onTouchEvent(android.view.MotionEvent):void");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC2334408yZ gesture;
        super.onUnBind();
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(getQContext().getUiManager());
        if (interfaceC1684230towLIZIZ != null && (gesture = interfaceC1684230towLIZIZ.getGesture()) != null) {
            gesture.LLFF(this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        InterfaceC1684230tow interfaceC1684230towLIZIZ;
        InterfaceC2334408yZ gesture;
        super.onBind(qModel);
        if ((qModel instanceof MLChannelPlayableCardModel) && (interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(getQContext().getUiManager())) != null && (gesture = interfaceC1684230towLIZIZ.getGesture()) != null) {
            gesture.LL(this.n);
        }
    }
}
