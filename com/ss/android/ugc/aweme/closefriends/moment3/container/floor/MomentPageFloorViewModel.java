package com.ss.android.ugc.aweme.closefriends.moment3.container.floor;

import X.C1403610mWK;
import X.C508030JpO;
import X.C979603lX;
import X.C983003m5;
import X.InterfaceC1403590mWI;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageFloorViewModel extends ViewModel implements IMomentPageFloorViewModel {
    public final Map<IMomentPageFloorViewModel.FLOOR, InterfaceC1403590mWI> a = new LinkedHashMap();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final MutableLiveData<IMomentPageFloorViewModel.ScrollState> c = new MutableLiveData<>();
    public final C983003m5<IMomentPageFloorViewModel.FLOOR> d;
    public final C983003m5<C979603lX<IMomentPageFloorViewModel.SelectedFloorReason>> e;
    public final QArchLiveData<Integer> f;
    public final MutableLiveData<Boolean> g;
    public final C983003m5<C1403610mWK> h;
    public final C983003m5<MomentPageFloorFloorType> i;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final QArchLiveData N8() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final MutableLiveData P30() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final C983003m5 c10() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final C983003m5 d41() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final C983003m5 ds() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final C983003m5 gE0() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final MutableLiveData u81() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final InterfaceC1403590mWI sL0() {
        IMomentPageFloorViewModel.FLOOR value = this.d.getValue();
        if (value != null) {
            return bs(value);
        }
        return null;
    }

    public MomentPageFloorViewModel() {
        C983003m5<IMomentPageFloorViewModel.FLOOR> c983003m5 = new C983003m5<>();
        this.d = c983003m5;
        this.e = new C983003m5<>();
        this.f = new QArchLiveData<>();
        this.g = new MutableLiveData<>();
        C983003m5<C1403610mWK> c983003m52 = new C983003m5<>();
        this.h = c983003m52;
        this.i = new C983003m5<>();
        c983003m5.observeForever(new C508030JpO(new ALambdaS913S0100000_29(this, 132)));
        c983003m52.observeForever(new C508030JpO(new ALambdaS913S0100000_29(this, 133)));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final InterfaceC1403590mWI bs(IMomentPageFloorViewModel.FLOOR floor) {
        Intrinsics.checkNotNullParameter(floor, "floor");
        return (InterfaceC1403590mWI) ((LinkedHashMap) this.a).get(floor);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final void FL(IMomentPageFloorViewModel.SelectedFloorReason selectedFloorReason) {
        C979603lX<IMomentPageFloorViewModel.SelectedFloorReason> c979603lX;
        C983003m5<C979603lX<IMomentPageFloorViewModel.SelectedFloorReason>> c983003m5 = this.e;
        if (selectedFloorReason != null) {
            c979603lX = new C979603lX<>(selectedFloorReason);
        } else {
            c979603lX = null;
        }
        c983003m5.setValue(c979603lX);
        this.d.LIZ(IMomentPageFloorViewModel.FLOOR.PAGE_FIRST_FLOOR);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final void YU(IMomentPageFloorViewModel.SelectedFloorReason selectedFloorReason) {
        C979603lX<IMomentPageFloorViewModel.SelectedFloorReason> c979603lX;
        C983003m5<C979603lX<IMomentPageFloorViewModel.SelectedFloorReason>> c983003m5 = this.e;
        if (selectedFloorReason != null) {
            c979603lX = new C979603lX<>(selectedFloorReason);
        } else {
            c979603lX = null;
        }
        c983003m5.setValue(c979603lX);
        this.d.LIZ(IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final InterfaceC1403590mWI Ni1(MomentPageFloorFloorType floorType) {
        Object next;
        Intrinsics.checkNotNullParameter(floorType, "floorType");
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1403590mWI) next).LIZIZ() == floorType) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC1403590mWI) next;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel
    public final void sp(IMomentPageFloorViewModel.FLOOR floor, InterfaceC1403590mWI content, boolean z) {
        Intrinsics.checkNotNullParameter(floor, "floor");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC1403590mWI interfaceC1403590mWI = (InterfaceC1403590mWI) ((LinkedHashMap) this.a).get(floor);
        this.a.put(floor, content);
        this.h.setValue(new C1403610mWK(floor, interfaceC1403590mWI, content, z));
    }
}
