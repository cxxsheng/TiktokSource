package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.autoplay;

import X.AbstractC2204171B8i;
import X.AnonymousClass0976;
import X.C09DR;
import X.C1230120i0V;
import X.C1686200ts7;
import X.C1686210ts8;
import X.C1686270tsE;
import X.C1BCM;
import X.C20106213ez;
import X.C21331418Td;
import X.C872460Y4j;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1685070tqI;
import X.InterfaceC1687100ttZ;
import X.InterfaceC1689750txq;
import X.InterfaceC20176913qO;
import X.InterfaceC2204151B8g;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.autoplay.AutoPlayPresenter;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class AutoPlayPresenter extends AbstractC2204171B8i implements InterfaceC2204151B8g {
    public final InterfaceC1687100ttZ a;
    public final String b;
    public View c;
    public final Lazy d;
    public final Lazy e;
    public final QUIManager f;
    public final DVideoContainerModule g;
    public C20106213ez h;
    public Aweme i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f11342m;
    public long n;
    public boolean o;
    public boolean p;
    public final C1686200ts7 q;
    public final C1686210ts8 r;

    public final C09DR LIZ() {
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.f);
        if (interfaceC1684230towLIZIZ != null) {
            return interfaceC1684230towLIZIZ.getPlayer();
        }
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        View view = (View) this.e.getValue();
        if (view == null) {
            return null;
        }
        return view;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return getPageContext().y31().LIZLLL();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        super.onCardClick();
        LIZLLL();
        this.j = false;
    }

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(", pause");
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C09DR c09drLIZ = LIZ();
        if (c09drLIZ != null) {
            c09drLIZ.pause();
        }
    }

    public final void LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(", play");
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        Lazy lazy = ItemImgDisplayManager.LIZ;
        ItemImgDisplayManager.LJIIIIZZ(getAweme());
        C20106213ez c20106213ez = this.h;
        if (c20106213ez != null) {
            c20106213ez.setMute(true);
            C09DR c09drLIZ = LIZ();
            if (c09drLIZ != null) {
                c09drLIZ.LJJLJ(c20106213ez);
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() throws JSONException {
        String nickname;
        User author;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        super.onViewRecycled();
        this.i = getAweme();
        getPageContext().getFragment().getLifecycle().removeObserver(this.r);
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.f);
        if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJJIJIIJI(this.q);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(", stop by ");
        sb.append("unbind");
        sb.append(", author: ");
        Aweme aweme = getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C09DR c09drLIZ = LIZ();
        if (c09drLIZ != null) {
            c09drLIZ.stop();
        }
        this.f.unbind(DVideoContainerModule.class);
        this.h = null;
        this.o = false;
        View view = (View) this.d.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void LIZIZ(Aweme aweme) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo"));
        eventMapBuilderNewBuilder.appendParam("cost_time", this.n);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_client_cover_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.autoplay.AutoPlayPresenter", "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.autoplay.AutoPlayPresenter", "mobClientCoverPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(", lost focus");
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (this.k) {
            this.k = false;
            LIZLLL();
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(", gain focus");
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (this.k) {
            return;
        }
        this.k = true;
        if (this.j && this.l) {
            LJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0ts7] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0ts8] */
    public AutoPlayPresenter(InterfaceC1687100ttZ coverConfig) {
        Intrinsics.checkNotNullParameter(coverConfig, "coverConfig");
        this.a = coverConfig;
        this.b = "AutoPlayPresenter";
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 646));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 647));
        this.f = new QUIManager();
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.ML_VIDEO_CHANNEL);
        builderDSL.LJFF(AFLambdaS391S0000000_33.get$arr$(196));
        builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(197));
        builderDSL.LJ(AFLambdaS391S0000000_33.get$arr$(198));
        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
        this.g = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
        this.j = true;
        this.f11342m = -1L;
        this.n = -1L;
        this.q = new InterfaceC20176913qO() { // from class: X.0ts7
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.b);
                sb.append(", onSurfaceDestroyed");
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                View view = (View) this.a.d.getValue();
                if (view != null) {
                    view.setVisibility(0);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }
        };
        this.r = new LifecycleEventObserver() { // from class: X.0ts8
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_START && !this.a.j) {
                    C21331418Td.LIZIZ("recoverVideoCover called cause needRecoverVideoCover");
                    View view = (View) this.a.d.getValue();
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    AutoPlayPresenter autoPlayPresenter = this.a;
                    if (!autoPlayPresenter.j && (aweme = autoPlayPresenter.getAweme()) != null) {
                        C1BCM.LJIJJLI(aweme, false);
                    }
                }
            }
        };
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        this.c = itemView;
        QUIManager qUIManager = this.f;
        DVideoContainerModule dVideoContainerModule = this.g;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dVideoContainerModule, context);
        ViewGroup viewGroup = (ViewGroup) this.e.getValue();
        if (viewGroup != null) {
            viewGroup.addView(this.f.rootView());
        }
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1230120i0V.class), new ALambdaS917S0100000_33(this, 430));
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(final Aweme aweme) {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FixedRatioFrameLayout fixedRatioFrameLayout;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        if (!Intrinsics.areEqual(aweme, this.i)) {
            this.n = -1L;
            this.f11342m = -1L;
            this.p = false;
            this.j = C1BCM.LJI(aweme);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("刷新数据后holder复用，恢复播放卡片，cardPlayable: ");
            sb.append(this.j);
            sb.append(",  ownFocus: ");
            sb.append(this.k);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        }
        getPageContext().getFragment().getLifecycle().addObserver(this.r);
        Pair<Integer, Integer> pairLIZLLL = AnonymousClass0976.LIZLLL(aweme);
        if (pairLIZLLL != null) {
            if (this.a.LJ()) {
                View view = this.c;
                if (view != null && (fixedRatioFrameLayout = (FixedRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c4__res_0x7f0a186b)) != null) {
                    fixedRatioFrameLayout.setWhRatio(pairLIZLLL.getFirst().intValue() / pairLIZLLL.getSecond().intValue());
                }
            } else {
                View view2 = this.c;
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c4__res_0x7f0a186b)) != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = pairLIZLLL.getSecond().intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                }
            }
        }
        QUIManager qUIManager = this.f;
        C1686270tsE c1686270tsE = new C1686270tsE();
        c1686270tsE.LIZ(aweme);
        qUIManager.bind(DVideoContainerModule.class, c1686270tsE);
        this.h = InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, AFLambdaS391S0000000_33.get$arr$(195));
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.f);
        if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LLIIJI(this.q);
        }
        C09DR c09drLIZ = LIZ();
        if (c09drLIZ != null) {
            c09drLIZ.LJLZ(new InterfaceC1689750txq() { // from class: X.0ts6
                @Override // X.InterfaceC1689750txq
                public final void LJIILL() {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJIJ() {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJJZZIII(boolean z) {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJLLJ(float f) {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJLLLLLL(float f, int i) {
                }

                @Override // X.InterfaceC1689750txq
                public final void O0(BarrageMaskData barrageMaskData) {
                }

                @Override // X.InterfaceC1689750txq
                public final void X0() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                    return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                }

                @Override // X.InterfaceC1689750txq
                public final void j1() {
                }

                @Override // X.InterfaceC1689750txq
                public final void jr(int i, long j) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                    OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                    OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(boolean z) {
                    OnUIPlayListener.CC.$default$onBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(boolean z) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                    OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPlayCompleted() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompleted(String str) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompleted(String str, int i) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                    OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPause(String str) {
                    OnUIPlayListener.CC.$default$onPlayPause(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPrepare(String str) {
                    OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPrepared(String str) {
                    OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(float f) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayRelease(String str) {
                    OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPlayStop() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPreRenderReady(String str) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                    OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreparePlay(String str) {
                    OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPrepared() {
                }

                @Override // X.InterfaceC1689750txq
                public final void onPreparing() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onReplay() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onResumePlay(String str) {
                    OnUIPlayListener.CC.$default$onResumePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                    OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPause() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.a.b);
                    sb2.append(", onPause");
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                    this.a.o = false;
                }

                @Override // X.InterfaceC1689750txq
                public final void onRenderFirstFrame() {
                    AutoPlayPresenter autoPlayPresenter = this.a;
                    autoPlayPresenter.p = true;
                    autoPlayPresenter.o = true;
                    autoPlayPresenter.n = System.currentTimeMillis() - this.a.f11342m;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.a.b);
                    sb2.append(", onRenderFirstFrame");
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                    View view3 = (View) this.a.d.getValue();
                    if (view3 != null) {
                        view3.setVisibility(4);
                    }
                    this.a.LIZIZ(aweme);
                    this.a.getPageContext().M70(new C1686110try(aweme), IDispatcher.EventType.NONE);
                }

                @Override // X.InterfaceC1689750txq
                public final void onResume() {
                    AutoPlayPresenter autoPlayPresenter = this.a;
                    if (!autoPlayPresenter.o && autoPlayPresenter.p) {
                        autoPlayPresenter.o = true;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.a.b);
                        sb2.append(", onResume Play");
                        C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                        View view3 = (View) this.a.d.getValue();
                        if (view3 != null) {
                            view3.setVisibility(4);
                        }
                        this.a.LIZIZ(aweme);
                    }
                    this.a.getPageContext().M70(new C1686110try(aweme), IDispatcher.EventType.NONE);
                }

                @Override // X.InterfaceC1689750txq
                public final void Ya(DPlayerState newState) {
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }

                @Override // X.InterfaceC1689750txq
                public final void LLILZ(long j, long j2) {
                    AutoPlayPresenter autoPlayPresenter = this.a;
                    if (!autoPlayPresenter.p && autoPlayPresenter.a.LJ()) {
                        AutoPlayPresenter autoPlayPresenter2 = this.a;
                        autoPlayPresenter2.p = true;
                        View view3 = (View) autoPlayPresenter2.d.getValue();
                        if (view3 != null) {
                            view3.setVisibility(4);
                        }
                    }
                    C1688510tvq.LIZLLL(j, aweme);
                }
            });
        }
        C09DR c09drLIZ2 = LIZ();
        if (c09drLIZ2 != null) {
            c09drLIZ2.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.07iJ
                @Override // X.InterfaceC1685070tqI
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LJ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayFinishEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayTimeEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> commonParams() {
                    return MapsKt__MapsKt.emptyMap();
                }
            });
        }
    }
}
