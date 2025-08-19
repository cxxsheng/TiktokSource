package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C866630XsQ;
import X.C866660XsT;
import X.C866680XsV;
import X.C868200Xux;
import X.C868240Xv1;
import X.C868260Xv3;
import X.C868280Xv5;
import X.C868290Xv6;
import X.C870950XzO;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoMobPlayEventPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final Lazy e;
    public long f;
    public final AObjectS159S0100000_21 g;
    public final AObjectS159S0100000_21 h;
    public final AObjectS159S0100000_21 i;
    public final AObjectS159S0100000_21 j;
    public final AObjectS159S0100000_21 k;
    public final AObjectS159S0100000_21 l;

    public final C866680XsV W() {
        return (C866680XsV) this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EventMapBuilder V() {
        Map<String, Object> map;
        Set<Map.Entry<String, Object>> setEntrySet;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", "0");
        C866660XsT c866660XsT = (C866660XsT) this.b;
        if (c866660XsT != null && (map = c866660XsT.i) != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        return eventMapBuilderNewBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        String aid;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear play start time, aid=");
        C866660XsT c866660XsT = (C866660XsT) this.b;
        if (c866660XsT != null && (aweme = c866660XsT.a) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        this.f = 0L;
        C866680XsV c866680XsVW = W();
        if (c866680XsVW != null) {
            c866680XsVW.u = 0L;
        }
    }

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C868290Xv6> qLiveData;
        QLiveData<C870950XzO> qLiveData2;
        QArchLiveData<Integer> qArchLiveData;
        QLiveData<C868260Xv3> qLiveData3;
        QLiveData<C868240Xv1> qLiveData4;
        QLiveData<C868280Xv5> qLiveData5;
        super.onUnBind();
        C866680XsV c866680XsVW = W();
        if (c866680XsVW != null && (qLiveData5 = c866680XsVW.h) != null) {
            qLiveData5.removeObserver(this.h);
        }
        C866680XsV c866680XsVW2 = W();
        if (c866680XsVW2 != null && (qLiveData4 = c866680XsVW2.i) != null) {
            qLiveData4.removeObserver(this.i);
        }
        C866680XsV c866680XsVW3 = W();
        if (c866680XsVW3 != null && (qLiveData3 = c866680XsVW3.l) != null) {
            qLiveData3.removeObserver(this.l);
        }
        C866630XsQ c866630XsQ = (C866630XsQ) this.e.getValue();
        if (c866630XsQ != null && (qArchLiveData = c866630XsQ.b) != null) {
            qArchLiveData.removeObserver(this.g);
        }
        C866680XsV c866680XsVW4 = W();
        if (c866680XsVW4 != null && (qLiveData2 = c866680XsVW4.p) != null) {
            qLiveData2.removeObserver(this.j);
        }
        C866680XsV c866680XsVW5 = W();
        if (c866680XsVW5 != null && (qLiveData = c866680XsVW5.f) != null) {
            qLiveData.removeObserver(this.k);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMobPlayEventPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 354));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 353));
        this.g = new AObjectS159S0100000_21(this, 180);
        this.h = new AObjectS159S0100000_21(this, 184);
        this.i = new AObjectS159S0100000_21(this, 182);
        this.j = new AObjectS159S0100000_21(this, 181);
        this.k = new AObjectS159S0100000_21(this, 185);
        this.l = new AObjectS159S0100000_21(this, 183);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        QLiveData<C870950XzO> qLiveData;
        QArchLiveData<Integer> qArchLiveData;
        QLiveData<C868260Xv3> qLiveData2;
        QLiveData<C868240Xv1> qLiveData3;
        QLiveData<C868290Xv6> qLiveData4;
        QLiveData<C868280Xv5> qLiveData5;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        this.f = 0L;
        C866680XsV c866680XsVW = W();
        if (c866680XsVW != null && (qLiveData5 = c866680XsVW.h) != null) {
            qLiveData5.observeForever(this.h);
        }
        C866680XsV c866680XsVW2 = W();
        if (c866680XsVW2 != null && (qLiveData4 = c866680XsVW2.f) != null) {
            qLiveData4.observeForever(this.k);
        }
        C866680XsV c866680XsVW3 = W();
        if (c866680XsVW3 != null && (qLiveData3 = c866680XsVW3.i) != null) {
            qLiveData3.observeForever(this.i);
        }
        C866680XsV c866680XsVW4 = W();
        if (c866680XsVW4 != null && (qLiveData2 = c866680XsVW4.l) != null) {
            qLiveData2.observeForever(this.l);
        }
        C866630XsQ c866630XsQ = (C866630XsQ) this.e.getValue();
        if (c866630XsQ != null && (qArchLiveData = c866630XsQ.b) != null) {
            qArchLiveData.observeForever(this.g);
        }
        C866680XsV c866680XsVW5 = W();
        if (c866680XsVW5 != null && (qLiveData = c866680XsVW5.p) != null) {
            qLiveData.observeForever(this.j);
        }
    }
}
