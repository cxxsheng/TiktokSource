package com.ss.android.ugc.aweme.discover.ui.feedcontainer.image;

import X.C0Y0F;
import X.C0Y0H;
import X.C0Y5S;
import X.C0Y5T;
import X.C0ZF3;
import X.C0ZHJ;
import X.C1074340dxF;
import X.C1074360dxH;
import X.C1074380dxJ;
import X.C21629419e5;
import X.C2244551CmQ;
import X.C872650Y5c;
import X.C901330ZHk;
import X.C901390ZHq;
import X.InterfaceC872790Y5q;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class ImageDiggModule extends C901390ZHq implements C0Y5S<C0Y0H, C0Y5T<C0Y0H>, InterfaceC872790Y5q>, C0ZHJ {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(296));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(294));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(295));
    public final C872650Y5c g = new h() { // from class: X.0Y5c
        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void oZ(Exception exc, Aweme aweme) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void onItemDiggSuccess(Pair<String, Integer> pair) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void setPresenter(C1074340dxF c1074340dxF) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final boolean isViewValid() {
            return this.a.c;
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final Context getContext() {
            return this.a.LJIILLIIL().LIZ;
        }
    };

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
    }

    @Override // X.C0ZHJ
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.C0ZHJ
    public final void onDestroy() {
    }

    @Override // X.C0ZHJ
    public final void onDestroyView() {
    }

    @Override // X.C0ZHJ
    public final void onPause() {
    }

    @Override // X.C0ZHJ
    public final void onResume() {
    }

    @Override // X.C0ZHJ
    public final void onStart() {
    }

    @Override // X.C0ZHJ
    public final void onStop() {
    }

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C0Y5S
    public final C1074360dxH LJIILL() {
        return (C1074360dxH) this.f.getValue();
    }

    public final Map<String, C0Y0H> LJIJI() {
        return (Map) this.e.getValue();
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJFF() {
        this.c = false;
        ((Map) this.d.getValue()).clear();
        LJIJI().clear();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        Object value = this.f.getValue();
        value.getClass();
        EventBusWrapper.unregister(value);
    }

    @Override // X.C0Y5S
    public final void LJI(C0Y0H data) {
        String aid;
        Intrinsics.checkNotNullParameter(data, "data");
        Aweme awemeLIZ = data.LIZ();
        if (awemeLIZ != null && (aid = awemeLIZ.getAid()) != null) {
            LJIJI().remove(aid);
            ((Map) this.d.getValue()).remove(aid);
        }
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        Object value = this.f.getValue();
        value.getClass();
        EventBusWrapper.register(value);
        ((C2244551CmQ) this.f.getValue()).bindModel(new C1074380dxJ());
        ((C1074340dxF) this.f.getValue()).LJJ(this.g);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        C0Y5T c0y5t;
        C0Y0H c0y0h;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.c && event.LIZ == 13 && (c0y5t = (C0Y5T) ((Map) this.d.getValue()).get(event.LIZIZ)) != null && (c0y0h = LJIJI().get(event.LIZIZ)) != null) {
            c0y5t.LIZ(c0y0h);
        }
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0ZF3 c0zf3 = LJIILLIIL().LJIILJJIL;
        if (c0zf3 != null) {
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                cachalotContext.LIZJ("CACHALOT_DIGG_MODULE", this);
            }
        }
    }

    @Override // X.C0Y5S
    public final void LJIIJ(C0Y0H data, C0Y0F listener) {
        String aid;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Aweme awemeLIZ = data.LIZ();
        if (awemeLIZ != null && (aid = awemeLIZ.getAid()) != null) {
            LJIJI().put(aid, data);
            ((Map) this.d.getValue()).put(aid, listener);
        }
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
