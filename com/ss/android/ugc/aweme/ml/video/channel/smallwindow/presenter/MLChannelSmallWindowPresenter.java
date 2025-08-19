package com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter;

import X.C09DR;
import X.C0YXD;
import X.C0YXE;
import X.C1684210tou;
import X.C1686390tsQ;
import X.C1686790tt4;
import X.C1686900ttF;
import X.C1689490txQ;
import X.C20106213ez;
import X.C510230Jsw;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689750txq;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.SmallWindowParamProvider;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoSuperResolutionExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MLChannelSmallWindowPresenter extends MLVideoChannelBaseQPresenter {
    public final QUIManager h;
    public final LifecycleOwner i;
    public final boolean j;
    public final Integer k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11350m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void V(MLChannelPlayableCardModel params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public final C1686390tsQ Z() {
        return (C1686390tsQ) this.f11350m.getValue();
    }

    public final C0YXE a0() {
        return (C0YXE) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void onCreate() {
        QArchLiveData<Long> qArchLiveData;
        C0YXE c0yxeA0 = a0();
        if (c0yxeA0 != null && (qArchLiveData = c0yxeA0.k) != null) {
            qArchLiveData.setValue(Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC1684230tow interfaceC1684230towLIZIZ;
        C09DR player;
        super.onUnBind();
        QUIManager qUIManager = this.h;
        if (qUIManager != null && (interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(qUIManager)) != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void onPause() {
        QArchLiveData<Integer> qArchLiveData;
        C09DR player;
        C1689490txQ playInfo;
        InterfaceC1684230tow interfaceC1684230towLJ;
        C09DR player2;
        MutableLiveData<Boolean> mutableLiveData;
        C0YXE c0yxeA0 = a0();
        if (c0yxeA0 != null && (mutableLiveData = c0yxeA0.b) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        InterfaceC1684230tow interfaceC1684230tow = this.e;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
            QUIManager qUIManager = this.h;
            if (qUIManager != null && (interfaceC1684230towLJ = C1684210tou.LJ(qUIManager)) != null && (player2 = interfaceC1684230towLJ.getPlayer()) != null) {
                player2.pause();
            }
            String strLJZI = playInfo.LJZI();
            if (strLJZI == null) {
                return;
            } else {
                C1686900ttF.LIZIZ((int) playInfo.getCurrentPosition(), strLJZI);
            }
        }
        C1686390tsQ c1686390tsQZ = Z();
        if (c1686390tsQZ != null && (qArchLiveData = c1686390tsQZ.a) != null) {
            qArchLiveData.setValue(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void onResume() {
        QArchLiveData<Integer> qArchLiveData;
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        QArchLiveData<Long> qArchLiveData2;
        MutableLiveData<Boolean> mutableLiveData;
        C0YXE c0yxeA0 = a0();
        if (c0yxeA0 != null && (mutableLiveData = c0yxeA0.b) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        C0YXE c0yxeA02 = a0();
        if (c0yxeA02 != null && (qArchLiveData2 = c0yxeA02.k) != null) {
            qArchLiveData2.setValue(Long.valueOf(System.currentTimeMillis()));
        }
        MLChannelPlayableCardModel mLChannelPlayableCardModel = this.f;
        if (mLChannelPlayableCardModel != null && (interfaceC1684230tow = (InterfaceC1684230tow) this.o.getValue()) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJJLJ(Y(mLChannelPlayableCardModel));
        }
        C1686390tsQ c1686390tsQZ = Z();
        if (c1686390tsQZ != null && (qArchLiveData = c1686390tsQZ.a) != null) {
            qArchLiveData.setValue(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void W(MLChannelPlayableCardModel model) {
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Integer> qArchLiveData3;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData4;
        C09DR player;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1684230tow interfaceC1684230tow = (InterfaceC1684230tow) this.o.getValue();
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJJLIIIJLLLLLLLZ(new SmallWindowParamProvider(getQContext()));
            player.LJJLJ(Y(model));
        }
        C0YXE c0yxeA0 = a0();
        if (c0yxeA0 != null && (qArchLiveData4 = c0yxeA0.d) != null) {
            qArchLiveData4.setValue(model);
        }
        C0YXE c0yxeA02 = a0();
        if (c0yxeA02 != null && (qArchLiveData3 = c0yxeA02.i) != null) {
            qArchLiveData3.setValue(this.k);
        }
        C1686390tsQ c1686390tsQZ = Z();
        if (c1686390tsQZ != null && (qArchLiveData2 = c1686390tsQZ.d) != null) {
            qArchLiveData2.setValue(Boolean.valueOf(this.j));
        }
        C1686390tsQ c1686390tsQZ2 = Z();
        if (c1686390tsQZ2 != null && (qArchLiveData = c1686390tsQZ2.e) != null) {
            qArchLiveData.setValue(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void X(MLChannelPlayableCardModel model) {
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        C09DR player;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1684230tow interfaceC1684230tow = (InterfaceC1684230tow) this.o.getValue();
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ((InterfaceC1689750txq) this.p.getValue());
        }
        C0YXE c0yxeA0 = a0();
        if (c0yxeA0 != null && (qArchLiveData2 = c0yxeA0.j) != null) {
            qArchLiveData2.setValue(Boolean.TRUE);
        }
        C1686390tsQ c1686390tsQZ = Z();
        if (c1686390tsQZ != null && (qArchLiveData = c1686390tsQZ.l) != null) {
            qArchLiveData.observe(this.i, new C510230Jsw(new ALambdaS905S0100000_21(this, 144)));
        }
    }

    public final InterfaceC1685040tqF Y(MLChannelPlayableCardModel mLChannelPlayableCardModel) {
        C20106213ez c20106213ezLIZIZ = InterfaceC1685040tqF.LIZIZ.LIZIZ(mLChannelPlayableCardModel.a, null);
        c20106213ezLIZIZ.setMute(C1686790tt4.LIZ);
        c20106213ezLIZIZ.setSpeed(1.0f);
        c20106213ezLIZIZ.setLoop(true);
        c20106213ezLIZIZ.setSubTag("homepage_mediumvideo");
        c20106213ezLIZIZ.LJJJJL(C1686900ttF.LIZ(mLChannelPlayableCardModel.a));
        c20106213ezLIZIZ.LJFF = true;
        c20106213ezLIZIZ.LJJIFFI(C0YXD.LIZ(mLChannelPlayableCardModel.a));
        if (((Boolean) MLChannelVideoSuperResolutionExperiments.LIZ.getValue()).booleanValue()) {
            c20106213ezLIZIZ.LJJIJL(true);
        }
        return c20106213ezLIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLChannelSmallWindowPresenter(QUIManager qUIManager, LifecycleOwner lifecycleOwner, boolean z, Integer num) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.h = qUIManager;
        this.i = lifecycleOwner;
        this.j = z;
        this.k = num;
        this.f11350m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 801));
        this.n = FeedDescExternalKt.LIZLLL(new ALambdaS852S0100000_21(this, 802));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 803));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 804));
    }
}
