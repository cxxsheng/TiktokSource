package com.ss.android.ugc.aweme.longervideo.landscape.danmaku;

import X.C0XAI;
import Y.AObjectS148S0100000_8;
import Y.AObjectS149S0100000_9;
import Y.AObjectS158S0100000_20;
import Y.AObjectS170S0100000_33;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DanmakuParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LandScapeDanmakuModelConvert implements IDanmakuQModelCovert<LandscapeFeedItem> {
    public static volatile LandScapeDanmakuModelConvert LIZ;

    public static LandScapeDanmakuModelConvert LIZIZ() {
        if (LIZ == null) {
            synchronized (LandScapeDanmakuModelConvert.class) {
                if (LIZ == null) {
                    LIZ = new LandScapeDanmakuModelConvert();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert
    public final Class<LandscapeFeedItem> h5() {
        return LandscapeFeedItem.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert
    public final C0XAI LIZ(final QContext qContext, QModel qModel) {
        final LandscapeFeedItem source = (LandscapeFeedItem) qModel;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(source, "source");
        return new C0XAI(qContext, source) { // from class: X.0tlh
            public final Aweme a;
            public final LandscapeActivityVM b;
            public final C2312108uy c;
            public final /* synthetic */ LandscapeFeedItem d;
            public final /* synthetic */ QContext e;

            @Override // X.C0XAI
            public final String cy0() {
                return "";
            }

            @Override // X.C0XAI
            public final boolean eW0() {
                return true;
            }

            @Override // X.C0XAI
            public final Fragment getFragment() {
                return null;
            }

            @Override // X.C0XAI
            public final int getPageType() {
                return 18000;
            }

            @Override // X.C0XAI
            public final String ha1() {
                return "danmaku";
            }

            @Override // X.C0XAI
            public final boolean isLandScape() {
                return true;
            }

            @Override // X.C0XAI
            public final boolean lb1() {
                return false;
            }

            @Override // X.C0XAI, com.ss.android.ugc.aweme.kiwi.model.QModel
            public final int modelType() {
                return 2;
            }

            @Override // X.C0XAI
            public final DanmakuParam x71() {
                return null;
            }

            @Override // X.C0XAI
            public final Boolean CU() {
                return Boolean.FALSE;
            }

            @Override // X.C0XAI
            public final QModel Lk1() {
                return this.d;
            }

            @Override // X.C0XAI
            public final Aweme getAweme() {
                return this.a;
            }

            @Override // X.C0XAI
            public final Fragment LJJLIL() {
                return this.e.getFragment();
            }

            @Override // X.C0XAI
            public final ISimPlayer LLIIJLIL() {
                return this.b.LLIIJLIL();
            }

            @Override // X.C0XAI
            public final int RM0() {
                return this.b.z4;
            }

            @Override // X.C0XAI
            public final FragmentActivity getActivity() {
                return this.e.activity();
            }

            @Override // X.C0XAI
            public final String getEventType() {
                return this.b.g1;
            }

            @Override // X.C0XAI
            public final String getPreviousPage() {
                return this.b.p1;
            }

            @Override // X.C0XAI
            public final String getSourceId() {
                return this.d.getSourceId();
            }

            @Override // X.C0XAI
            public final Map<String, String> getMobExtra() {
                return LongerVideoProxyService.landscapeService().LJI();
            }

            @Override // X.C0XAI
            public final boolean rK() {
                return Intrinsics.areEqual(this.c.Q.getValue(), Boolean.TRUE);
            }

            @Override // X.C0XAI
            public final void LJIIIZ() {
                C09DR player;
                InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(this.e);
                if (interfaceC1684230towLIZ != null && (player = interfaceC1684230towLIZ.getPlayer()) != null) {
                    player.pause();
                }
            }

            @Override // X.C0XAI
            public final boolean isPlaying() {
                DPlayerState playerState;
                C09DR player;
                InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(this.e);
                if (interfaceC1684230towLIZ != null && (player = interfaceC1684230towLIZ.getPlayer()) != null) {
                    playerState = player.getPlayerState();
                } else {
                    playerState = null;
                }
                if (playerState == DPlayerState.STATE_PLAYING) {
                    return true;
                }
                return false;
            }

            @Override // X.C0XAI
            public final boolean isValid() {
                Fragment fragment = this.e.getFragment();
                if (fragment == null || !fragment.isAdded()) {
                    return false;
                }
                return true;
            }

            @Override // X.C0XAI
            public final void tryResumePlay() {
                C09DR player;
                InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(this.e);
                if (interfaceC1684230towLIZ != null && (player = interfaceC1684230towLIZ.getPlayer()) != null) {
                    player.resume();
                }
            }

            @Override // X.C0XAI
            public final void jc1(Rect rect) {
                Intrinsics.checkNotNullParameter(rect, "rect");
            }

            @Override // X.C0XAI
            public final void Z10(Rect rect) {
                InterfaceC1684120tol interfaceC1684120tolLIZJ;
                ViewGroup view;
                Intrinsics.checkNotNullParameter(rect, "rect");
                InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(this.e);
                if (interfaceC1684230towLIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZ.LIZJ()) != null && (view = interfaceC1684120tolLIZJ.getView()) != null) {
                    C848670XAw.LIZIZ(view, rect, true);
                } else {
                    rect.set(0, 0, 0, 0);
                }
            }

            @Override // X.C0XAI
            public final void DG0(Fragment lifecycleOwner, C01WW observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void Sw0(LifecycleOwner lifecycleOwner, View.OnLayoutChangeListener layoutChangeListener) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(layoutChangeListener, "layoutChangeListener");
            }

            @Override // X.C0XAI
            public final void TL0(LifecycleOwner lifecycleOwner, AObjectS148S0100000_8 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void Wb1(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void XM0(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void nY0(Fragment lifecycleOwner, AObjectS149S0100000_9 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            @Deprecated(message = "Only for danmaku alphaPlayer activity. Use subscribePagePauseEvent instead.")
            public final void vR(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.C0XAI
            public final void wA0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.c.Q.observe(lifecycleOwner, observer);
            }

            {
                this.d = source;
                this.e = qContext;
                this.a = source.getAweme();
                this.b = (LandscapeActivityVM) qContext.vmOfActivity(LandscapeActivityVM.class);
                this.c = (C2312108uy) qContext.vmOfFragment(C2312108uy.class);
                qContext.vmOfActivity(C2330508xw.class);
            }

            @Override // X.C0XAI
            public final void Me1(Fragment lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                ((C2330508xw) this.e.vmOfActivity(C2330508xw.class)).i.observe(lifecycleOwner, new AObjectS170S0100000_33(observer, 412), true);
            }
        };
    }
}
