package com.ss.android.ugc.aweme.base.module.press;

import X.C0UMS;
import X.C861140XjZ;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS159S0100000_21;
import Y.ATListenerS627S0100000_21;
import android.os.Message;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.vm.SearchCardClickArea;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class AbsPressTapPresenter extends SearchBasePresenter implements WeakHandler.IHandler {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public MotionEvent f8655m;
    public MotionEvent n;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 124));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 125));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 126));
    public final ATListenerS627S0100000_21 o = new ATListenerS627S0100000_21(this, 0);
    public final AObjectS159S0100000_21 p = new AObjectS159S0100000_21(this, 125);
    public final AObjectS159S0100000_21 q = new AObjectS159S0100000_21(this, 124);

    public abstract void e0(SearchCardParams searchCardParams);

    public abstract void f0(SearchCardParams searchCardParams, int i);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public void a0() {
        QmiHandler.removeCallbacksAndMessages2(d0(), null);
    }

    public final WeakHandler d0() {
        return (WeakHandler) this.j.getValue();
    }

    public long c0(MotionEvent event) {
        long eventTime;
        Intrinsics.checkNotNullParameter(event, "event");
        long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() - event.getEventTime();
        MotionEvent motionEvent = this.f8655m;
        if (motionEvent != null) {
            eventTime = motionEvent.getEventTime();
        } else {
            eventTime = 0;
        }
        return doubleTapTimeout + eventTime;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C861140XjZ c861140XjZ;
        QLiveData<SearchCardClickArea> qLiveData;
        if (message != null && message.what == 0 && (c861140XjZ = (C861140XjZ) this.k.getValue()) != null && (qLiveData = c861140XjZ.k) != null) {
            qLiveData.postValue(SearchCardClickArea.CLICK_VIDEO_LAYOUT);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LongPressLayout longPressLayout = (LongPressLayout) this.i.getValue();
        if (longPressLayout != null) {
            longPressLayout.setTapListener(this.o);
        }
        LongPressLayout longPressLayout2 = (LongPressLayout) this.i.getValue();
        if (longPressLayout2 != null) {
            longPressLayout2.setDisabilityOnClickListener(new ACListenerS41S0100000_3(this, 282));
        }
        LongPressLayout longPressLayout3 = (LongPressLayout) this.i.getValue();
        if (longPressLayout3 != null) {
            longPressLayout3.setTimeInterval(C0UMS.LIZ());
        }
        C861140XjZ c861140XjZ = (C861140XjZ) this.k.getValue();
        if (c861140XjZ != null) {
            c861140XjZ.l.observe(getQContext().lifecycleOwner(), this.q);
            c861140XjZ.k.observe(getQContext().lifecycleOwner(), this.p);
        }
    }
}
