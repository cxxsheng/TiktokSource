package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C09DR;
import X.C1399070mP0;
import X.C2312108uy;
import X.C2316008vb;
import X.InterfaceC1684230tow;
import X.InterfaceC21590319Us;
import X.InterfaceC2315508vW;
import X.InterfaceC2316108vc;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapePanelPresenter$panelProxy$1 implements InterfaceC2315508vW, InterfaceC21590319Us {
    public final /* synthetic */ LandscapePanelPresenter a;

    @Override // X.InterfaceC2315508vW
    public final InterfaceC21590319Us getCallBack() {
        return this;
    }

    @Override // X.InterfaceC2302308tO
    public final void onHide() {
    }

    @Override // X.InterfaceC2302308tO
    public final void onShow() {
    }

    @Override // X.InterfaceC2315508vW
    public final void LJIIL() {
        this.a.V().ql1(-1);
    }

    @Override // X.InterfaceC2315508vW
    public final String getEventType() {
        return this.a.V().g1;
    }

    @Override // X.InterfaceC21590319Us
    public final void LJIJJ() {
        InterfaceC2316108vc interfaceC2316108vcLIZ;
        InterfaceC1684230tow interfaceC1684230towGl1 = this.a.V().gl1();
        if (interfaceC1684230towGl1 != null && (interfaceC2316108vcLIZ = interfaceC1684230towGl1.LIZ()) != null) {
            interfaceC2316108vcLIZ.LJFF();
        }
    }

    @Override // X.InterfaceC2315508vW
    public final Aweme getCurrentAweme() {
        LandscapeFeedItem landscapeFeedItem = this.a.V().A;
        if (landscapeFeedItem != null) {
            return landscapeFeedItem.getAweme();
        }
        return null;
    }

    @Override // X.InterfaceC21590319Us
    public final long getCurrentPosition() {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C2312108uy c2312108uyHl1 = this.a.V().hl1();
        if (c2312108uyHl1 != null && (mutableLiveData = c2312108uyHl1.e) != null && (value = mutableLiveData.getValue()) != null) {
            return value.intValue();
        }
        return 0L;
    }

    public LandscapePanelPresenter$panelProxy$1(LandscapePanelPresenter landscapePanelPresenter) {
        this.a = landscapePanelPresenter;
    }

    @Override // X.InterfaceC21590319Us
    public final Callable<C1399070mP0> LJ(float f) {
        InterfaceC2316108vc interfaceC2316108vcLIZ;
        InterfaceC1684230tow interfaceC1684230towGl1 = this.a.V().gl1();
        if (interfaceC1684230towGl1 != null && (interfaceC2316108vcLIZ = interfaceC1684230towGl1.LIZ()) != null) {
            return interfaceC2316108vcLIZ.LJ(f);
        }
        return null;
    }

    @Override // X.InterfaceC21590319Us
    public final void seek(float f) {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230towGl1 = this.a.V().gl1();
        if (interfaceC1684230towGl1 != null && (player = interfaceC1684230towGl1.getPlayer()) != null) {
            player.seek(f);
        }
    }

    @Override // X.InterfaceC21590319Us
    public final void LJJIL(float f) {
        Aweme aweme;
        Integer num;
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        LandscapeFeedItem landscapeFeedItem = this.a.V().A;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (num = aweme.duration) != null && (iIntValue = num.intValue()) > 0) {
            int i = (int) (iIntValue * f);
            C2312108uy c2312108uyHl1 = this.a.V().hl1();
            if (c2312108uyHl1 != null && (mutableLiveData = c2312108uyHl1.e) != null) {
                mutableLiveData.postValue(Integer.valueOf(i));
            }
        }
    }

    @Override // X.InterfaceC21590319Us
    public final void LLIZLLLIL(LifecycleOwner owner, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC21590319Us
    public final void LLILLIZIL(LifecycleOwner owner, final Function1<? super Long, Unit> callback) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2312108uy c2312108uyHl1 = this.a.V().hl1();
        if (c2312108uyHl1 != null && (mutableLiveData = c2312108uyHl1.e) != null) {
            mutableLiveData.observe(owner, new C2316008vb(new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePanelPresenter$panelProxy$1$observerProgressChanged$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    callback.invoke(Long.valueOf(num.intValue()));
                    return Unit.INSTANCE;
                }
            }));
        }
    }
}
