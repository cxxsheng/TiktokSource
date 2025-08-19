package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C1184770gpM;
import X.C866090XrY;
import X.C866660XsT;
import X.C866670XsU;
import X.C866680XsV;
import X.C866710XsY;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoMobSearchResultEventPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final AObjectS159S0100000_21 e;
    public final AObjectS159S0100000_21 f;
    public final AObjectS159S0100000_21 g;

    public final C866680XsV W() {
        return (C866680XsV) this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EventMapBuilder V() {
        Map<String, Object> map;
        Set<Map.Entry<String, Object>> setEntrySet;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C866660XsT c866660XsT = (C866660XsT) this.b;
        if (c866660XsT != null && (map = c866660XsT.i) != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "apply(...)");
        return eventMapBuilderNewBuilder;
    }

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C866670XsU> qLiveData;
        QLiveData<C866090XrY> qLiveData2;
        C1184770gpM<C866710XsY> c1184770gpM;
        super.onUnBind();
        C866680XsV c866680XsVW = W();
        if (c866680XsVW != null && (c1184770gpM = c866680XsVW.a) != null) {
            c1184770gpM.removeObserver(this.e);
        }
        C866680XsV c866680XsVW2 = W();
        if (c866680XsVW2 != null && (qLiveData2 = c866680XsVW2.o) != null) {
            qLiveData2.removeObserver(this.f);
        }
        C866680XsV c866680XsVW3 = W();
        if (c866680XsVW3 != null && (qLiveData = c866680XsVW3.q) != null) {
            qLiveData.removeObserver(this.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMobSearchResultEventPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 355));
        this.e = new AObjectS159S0100000_21(this, 188);
        this.f = new AObjectS159S0100000_21(this, 187);
        this.g = new AObjectS159S0100000_21(this, 186);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        QLiveData<C866670XsU> qLiveData;
        QLiveData<C866090XrY> qLiveData2;
        C1184770gpM<C866710XsY> c1184770gpM;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C866680XsV c866680XsVW = W();
        if (c866680XsVW != null && (c1184770gpM = c866680XsVW.a) != null) {
            c1184770gpM.observeForever(this.e);
        }
        C866680XsV c866680XsVW2 = W();
        if (c866680XsVW2 != null && (qLiveData2 = c866680XsVW2.o) != null) {
            qLiveData2.observeForever(this.f);
        }
        C866680XsV c866680XsVW3 = W();
        if (c866680XsVW3 != null && (qLiveData = c866680XsVW3.q) != null) {
            qLiveData.observeForever(this.g);
        }
    }
}
