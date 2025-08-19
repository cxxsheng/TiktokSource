package com.ss.android.ugc.aweme.o.oplayer.presenter;

import X.C09DR;
import X.C09DT;
import X.C1683960toV;
import X.C1683970toW;
import X.C878700YSj;
import X.InterfaceC1684230tow;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OPlayerLifecyclePresenter extends OBasePlayerPresenter {
    public final DClientConfig b;
    public final C1683960toV c;
    public boolean d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;

    public final void T() {
        DPlayerState playerState;
        DPlayerState playerState2;
        C09DR player;
        C09DR player2;
        C09DR player3;
        C09DR player4;
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerState = ");
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        DPlayerState playerState3 = null;
        if (interfaceC1684230tow != null && (player4 = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player4.getPlayerState();
        } else {
            playerState = null;
        }
        sb.append(playerState);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "OPlayerLifecyclePresenter", "tryPause", StringBuilderCache.release(sb), null, 48);
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player3 = interfaceC1684230tow2.getPlayer()) != null) {
            playerState2 = player3.getPlayerState();
        } else {
            playerState2 = null;
        }
        if (playerState2 == DPlayerState.STATE_PAUSED) {
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow3 = this.a;
        if (interfaceC1684230tow3 != null && (player2 = interfaceC1684230tow3.getPlayer()) != null) {
            playerState3 = player2.getPlayerState();
        }
        if (C878700YSj.LIZ(playerState3)) {
            this.e = true;
            InterfaceC1684230tow interfaceC1684230tow4 = this.a;
            if (interfaceC1684230tow4 != null && (player = interfaceC1684230tow4.getPlayer()) != null) {
                player.pause();
            }
        } else {
            this.e = false;
        }
        this.d = false;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Boolean> qArchLiveData;
        this.a = null;
        this.d = false;
        C1683960toV c1683960toV = this.c;
        if (c1683960toV != null && c1683960toV.LIZ) {
            getQContext().lifecycleOwner().getLifecycle().removeObserver((C1683970toW) this.f.getValue());
            return;
        }
        C09DT c09dt = (C09DT) getQContext().vmOfManager(C09DT.class);
        if (c09dt == null || (qArchLiveData = c09dt.a) == null) {
            return;
        }
        qArchLiveData.removeObserver((Observer) this.g.getValue());
    }

    public final void U() {
        DPlayerState playerState;
        C09DR player;
        C09DT c09dt;
        C09DR player2;
        C09DR player3;
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstCreate = ");
        sb.append(this.d);
        sb.append(" needResume = ");
        sb.append(this.e);
        sb.append(", playerState = ");
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        DPlayerState playerState2 = null;
        if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player3.getPlayerState();
        } else {
            playerState = null;
        }
        sb.append(playerState);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "OPlayerLifecyclePresenter", "tryResume", StringBuilderCache.release(sb), null, 48);
        if (this.d) {
            this.d = false;
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
            playerState2 = player2.getPlayerState();
        }
        if (C878700YSj.LIZ(playerState2)) {
            return;
        }
        if (this.e || ((c09dt = (C09DT) getQContext().vmOfManager(C09DT.class)) != null && c09dt.i)) {
            C09DT c09dt2 = (C09DT) getQContext().vmOfManager(C09DT.class);
            if (c09dt2 != null) {
                c09dt2.i = false;
            }
            InterfaceC1684230tow interfaceC1684230tow3 = this.a;
            if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
                player.resume();
            }
        }
    }

    public OPlayerLifecyclePresenter(DClientConfig clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.b = clientConfig;
        this.c = clientConfig.LJIJI;
        this.d = true;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 727));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 728));
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QArchLiveData<Boolean> qArchLiveData;
        super.onBind(qModel);
        C1683960toV c1683960toV = this.c;
        if (c1683960toV != null) {
            this.d = true;
            if (c1683960toV.LIZ) {
                getQContext().lifecycleOwner().getLifecycle().addObserver((C1683970toW) this.f.getValue());
                return;
            }
            C09DT c09dt = (C09DT) getQContext().vmOfManager(C09DT.class);
            if (c09dt == null || (qArchLiveData = c09dt.a) == null) {
                return;
            }
            qArchLiveData.observeForever((Observer) this.g.getValue());
        }
    }
}
