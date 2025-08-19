package com.bytedance.android.livesdk.livecommerce.room.controller;

import X.C0OWP;
import X.C0ZNH;
import X.C0ZNI;
import X.C2346411GmK;
import X.InterfaceC2344371Gj2;
import X.InterfaceC625260OXp;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class RealRoomController$roomResources$1 implements InterfaceC625260OXp {
    public final Lazy<MutableLiveData<Boolean>> LIZ = LazyKt__LazyJVMKt.lazy((RealRoomController$roomResources$1$playStatusFallback$1) new Function0<MutableLiveData<Boolean>>() { // from class: com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController$roomResources$1$playStatusFallback$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(Boolean.FALSE);
            return mutableLiveData;
        }
    });
    public final /* synthetic */ RealRoomController LIZIZ;

    @Override // X.InterfaceC625260OXp
    public final RealRoomController LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC625260OXp
    public final String LIZ() {
        return this.LIZIZ.LJJJI();
    }

    @Override // X.InterfaceC625260OXp
    public final boolean LIZIZ() {
        return this.LIZIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC625260OXp
    public final boolean LIZJ() {
        return this.LIZIZ.LJIIL();
    }

    @Override // X.InterfaceC625260OXp
    public final InterfaceC2344371Gj2 LIZLLL() {
        return this.LIZIZ.LJIIIZ();
    }

    @Override // X.InterfaceC625260OXp
    public final ECRoomState LJ() {
        return this.LIZIZ.LJII();
    }

    @Override // X.InterfaceC625260OXp
    public final C0OWP LJFF() {
        return this.LIZIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC625260OXp
    public final boolean LJIIIZ() {
        return this.LIZIZ.LJIILIIL();
    }

    @Override // X.InterfaceC625260OXp
    public final boolean LJIIJ() {
        return this.LIZIZ.j;
    }

    @Override // X.InterfaceC625260OXp
    public final Context context() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC625260OXp
    public final boolean isPreview() {
        return this.LIZIZ.LJJJJIZL();
    }

    @Override // X.InterfaceC625260OXp
    public final LiveRoomParams LJI() {
        RealRoomController realRoomController = this.LIZIZ;
        LiveRoomParams liveRoomParams = realRoomController.l;
        if (liveRoomParams == null) {
            return RealRoomController.LJIL(realRoomController, null);
        }
        return liveRoomParams;
    }

    @Override // X.InterfaceC625260OXp
    public final C2346411GmK LJII() {
        C2346411GmK c2346411GmK = this.LIZIZ.E;
        if (c2346411GmK == null) {
            C2346411GmK c2346411GmK2 = new C2346411GmK(isPreview());
            this.LIZIZ.E = c2346411GmK2;
            return c2346411GmK2;
        }
        return c2346411GmK;
    }

    @Override // X.InterfaceC625260OXp
    public final MutableLiveData<Boolean> playStatus() {
        if (this.LIZIZ.LJIIJ() != null) {
            C0ZNH c0znhLJIIJ = this.LIZIZ.LJIIJ();
            Intrinsics.checkNotNull(c0znhLJIIJ);
            return c0znhLJIIJ.getPlaying();
        }
        if (this.LIZIZ.LJIIJJI() != null) {
            C0ZNI c0zniLJIIJJI = this.LIZIZ.LJIIJJI();
            Intrinsics.checkNotNull(c0zniLJIIJJI);
            return c0zniLJIIJJI.getPlaying();
        }
        return this.LIZ.getValue();
    }

    public RealRoomController$roomResources$1(RealRoomController realRoomController) {
        this.LIZIZ = realRoomController;
    }
}
