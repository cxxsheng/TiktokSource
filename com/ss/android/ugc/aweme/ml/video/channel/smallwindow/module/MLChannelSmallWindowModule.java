package com.ss.android.ugc.aweme.ml.video.channel.smallwindow.module;

import X.C0M4N;
import X.C0Y4W;
import X.C0Y4X;
import X.C1683830toI;
import X.C1683920toR;
import X.C1683980toX;
import X.C1690690tzM;
import X.C1B52;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelGestureOpt;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.ControlWeakenPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.PlayableCardControlModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.PlayableCardMultiSpeedModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.cover.PlayableCoverViewModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku.PlayableCardDanmakuModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardSeekbarBGModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardSeekbarModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardSeekbarPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.status.PlayableCardFailModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.status.PlayableCardLoadingModule;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowGestureCollectPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowGestureHandlePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowGesturePresenterNew;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowPresenter;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelSmallWindowModule extends QUIModule {
    public final C0M4N a;
    public final Fragment b;
    public final LifecycleOwner c;
    public final boolean d;
    public final Integer e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MLChannelSmallWindowModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new MLChannelSmallWindowPresenter(getUiManager(), this.c, this.d, this.e));
        if (MLChannelGestureOpt.LIZ()) {
            qGroupPresenter2.add(new MLChannelSmallWindowGesturePresenterNew(this.b, this.c));
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C0M4N c0m4n = this.a;
        Fragment fragment = this.b;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1683830toI c1683830toI = new C1683830toI(DPlayerScene.ML_VIDEO_CHANNEL_SMALL_WINDOW);
        c1683830toI.LIZJ(CollectionsKt__CollectionsKt.mutableListOf(new PlayableCoverViewModule(R.id.smr, true, true), new PlayableCardSeekbarBGModule(), new PlayableCardSeekbarModule(), new PlayableCardMultiSpeedModule(), new MLChannelSmallWindowCloseModule(c0m4n), new PlayableCardControlModule(c0m4n), new PlayableCardLoadingModule(), new PlayableCardFailModule(), new PlayableCardDanmakuModule()));
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PlayableCardSeekbarPresenter(), new PlayableCardPlayPresenter(), new C0Y4W(), new C0Y4X());
        listMutableListOf.add(new ControlWeakenPresenter());
        if (!MLChannelGestureOpt.LIZ()) {
            listMutableListOf.add(new MLChannelSmallWindowGestureCollectPresenter());
            listMutableListOf.add(new MLChannelSmallWindowGestureHandlePresenter(fragment));
        }
        c1683830toI.LJ(listMutableListOf);
        c1683830toI.LJI(RenderType.FIT_CROP);
        C1690690tzM.LIZJ().getClass();
        ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
        Intrinsics.checkNotNullExpressionValue(iSimPlayerLJI, "getSimPlayer(...)");
        c1683830toI.LJII(iSimPlayerLJI);
        c1683830toI.LIZ.LJ = R.id.ymb;
        if (!MLChannelGestureOpt.LIZ()) {
            c1683830toI.LIZ.LJIIJJI = new C1683980toX();
        }
        C1683920toR c1683920toR = new C1683920toR();
        c1683920toR.LIZ = false;
        c1683920toR.LIZIZ = true;
        DClientConfig dClientConfig = c1683830toI.LIZ;
        dClientConfig.LJIILIIL = c1683920toR;
        dClientConfig.LJIILL.LIZ = false;
        arrayList.add(new DVideoContainerModule(dClientConfig, dClientConfig.LJ, dClientConfig.LJFF));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (MLChannelGestureOpt.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2607, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2608, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLChannelSmallWindowModule(C1B52 dispatcher, MLVideoChannelFragment fragment, LifecycleOwner lifecycleOwner, boolean z, Integer num) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = dispatcher;
        this.b = fragment;
        this.c = lifecycleOwner;
        this.d = z;
        this.e = num;
    }
}
