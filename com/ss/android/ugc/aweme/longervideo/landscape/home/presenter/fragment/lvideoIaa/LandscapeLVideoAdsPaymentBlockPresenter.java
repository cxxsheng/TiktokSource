package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa;

import X.C09DR;
import X.C0Y5O;
import X.C1366190lXy;
import X.C1670160tSF;
import X.C1684710tpi;
import X.C1689490txQ;
import X.C1693280u3X;
import X.C1693430u3m;
import X.C1694220u53;
import X.C1694230u54;
import X.C1694520u5X;
import X.C1695330u6q;
import X.C1CZ5;
import X.C1CZH;
import X.C2337208z1;
import X.C778570UZg;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1685090tqK;
import X.InterfaceC1689750txq;
import Y.ACListenerS45S0200000_33;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS6S0203000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class LandscapeLVideoAdsPaymentBlockPresenter extends LandscapeFragmentBasePresenter implements C1CZ5, C1CZH {
    public volatile boolean A;
    public InterfaceC1685090tqK B;
    public boolean C;
    public boolean D;
    public final C0Y5O E;
    public boolean F;
    public final Lazy u;
    public final Lazy v;
    public LandscapeFeedItem w;
    public DuxTextView x;
    public ImageView y;
    public View z;

    @Override // X.C1CZ5
    public final void LJIJI() {
    }

    @Override // X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public final LandscapeActivityVM LLLIL() {
        return (LandscapeActivityVM) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, X.InterfaceC1689750txq
    public final void onPause() {
        this.k = false;
        LLLIZZ("onPause");
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, X.InterfaceC1689750txq
    public final void onResume() {
        this.k = true;
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onShow();
        }
    }

    @Override // X.C1CZH
    public final void pause() {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        super.LLJJL();
        LLLIZZ("onPageSelected");
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJIL(this.y);
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.B;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        LLLIZZ("onPageUnSelected");
        this.A = false;
        LLLJIL();
        this.F = false;
        this.D = true;
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
    }

    public final Map<String, String> LLLIILIL() {
        CePaidEntrance cePaidEntrance;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_double_list", "0");
        linkedHashMap.put("ce_button_status", CeButtonStatus.EMPHASIZE.getValue());
        if (this.F) {
            cePaidEntrance = CePaidEntrance.AGAIN_TRY_END_BUTTON;
        } else {
            cePaidEntrance = CePaidEntrance.TRY_END_BUTTON;
        }
        linkedHashMap.put("ce_paid_entrance", cePaidEntrance.getValue());
        return linkedHashMap;
    }

    public final String LLLILZ() {
        String aid;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdsLVideo aid:");
        LandscapeFeedItem landscapeFeedItem = this.w;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" LandscapeLVideoAdsPaymentBlockPresenter");
        return StringBuilderCache.release(sb);
    }

    public final void LLLJIL() {
        if (Intrinsics.areEqual(LLJZIJLIL().x2.getValue(), Boolean.TRUE)) {
            LLLIZZ("tryHideBtn");
            getQuery().gone();
            MutableLiveData<Boolean> mutableLiveData = LLJZIJLIL().x2;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.setValue(bool);
            LLLIL().H0.setValue(bool);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C09DR player;
        super.onUnBind();
        LLLIZZ("onUnBind");
        InterfaceC1685090tqK interfaceC1685090tqK = this.B;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.B;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.LJJII(this);
        }
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(this.E);
        }
        InterfaceC1685090tqK interfaceC1685090tqK3 = this.B;
        if (interfaceC1685090tqK3 != null) {
            interfaceC1685090tqK3.release();
        }
        this.C = true;
    }

    @Override // X.C1CZH
    public final void play() {
        DPlayerState playerState;
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        C09DR player2;
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
            playerState = player2.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState != DPlayerState.STATE_PLAYING && (interfaceC1684230tow = this.h) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.resume();
        }
    }

    public final void LLLILZJ() {
        DPlayerState playerState;
        Integer num;
        Aweme aweme;
        Integer num2;
        C09DR player;
        C1689490txQ playInfo;
        NextLiveData<C1366190lXy> nextLiveData;
        C09DR player2;
        C1689490txQ playInfo2;
        Aweme aweme2;
        C09DR player3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCurrentPosition: isFirstShow=");
        sb.append(this.C);
        sb.append(", currentState=");
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        Long lValueOf = null;
        if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player3.getPlayerState();
        } else {
            playerState = null;
        }
        sb.append(playerState);
        LLLIZZ(StringBuilderCache.release(sb));
        if (!this.C) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initCurrentPosition: duration=");
        LandscapeFeedItem landscapeFeedItem = this.w;
        if (landscapeFeedItem != null && (aweme2 = landscapeFeedItem.getAweme()) != null) {
            num = aweme2.duration;
        } else {
            num = null;
        }
        sb2.append(num);
        sb2.append(", paymentBusinessManager=");
        sb2.append(this.B);
        LLLIZZ(StringBuilderCache.release(sb2));
        LandscapeFeedItem landscapeFeedItem2 = this.w;
        if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null && (num2 = aweme.duration) != null) {
            int iIntValue = num2.intValue();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initCurrentPosition: currentPosition=");
            InterfaceC1684230tow interfaceC1684230tow2 = this.h;
            if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null && (playInfo2 = player2.getPlayInfo()) != null) {
                lValueOf = Long.valueOf(playInfo2.getCurrentPosition());
            }
            sb3.append(lValueOf);
            LLLIZZ(StringBuilderCache.release(sb3));
            InterfaceC1684230tow interfaceC1684230tow3 = this.h;
            if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
                long currentPosition = playInfo.getCurrentPosition();
                float f = (currentPosition * 1.0f) / iIntValue;
                InterfaceC1685090tqK interfaceC1685090tqK = this.B;
                if (interfaceC1685090tqK != null) {
                    interfaceC1685090tqK.LJIIIZ(f, currentPosition);
                }
                int i = (int) currentPosition;
                LLJZIJLIL().b.postValue(Integer.valueOf(i));
                C2337208z1 c2337208z1 = (C2337208z1) this.v.getValue();
                if (c2337208z1 != null && (nextLiveData = c2337208z1.d) != null) {
                    C1366190lXy c1366190lXy = new C1366190lXy();
                    c1366190lXy.LIZ = i;
                    nextLiveData.postValue(c1366190lXy);
                }
            } else {
                return;
            }
        }
        this.C = false;
    }

    @Override // X.C1CZ5
    public final void LJJ(C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJI(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJJLZIJ(C964790b6Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        View view = this.z;
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
    }

    @Override // X.C1CZ5
    public final void LJI(Long l) {
        LLLIZZ("onAdAwardTiming");
        LLLJIL();
    }

    @Override // X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLLJ("onAdAwardTiming");
        LLLJIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Y5O] */
    public LandscapeLVideoAdsPaymentBlockPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 425));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, LivePhotoEditExperiments.DEFAULT));
        this.C = true;
        this.D = true;
        this.E = new InterfaceC1689750txq() { // from class: X.0Y5O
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

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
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

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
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

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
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
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
                LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayerStateChange: isFirstShow=");
                sb.append(this.a.C);
                sb.append(", newState=");
                sb.append(newState);
                landscapeLVideoAdsPaymentBlockPresenter.LLLIZZ(StringBuilderCache.release(sb));
                this.a.LLLILZJ();
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
                InterfaceC1685090tqK interfaceC1685090tqK = this.a.B;
                if (interfaceC1685090tqK != null) {
                    interfaceC1685090tqK.LJIIIZ(j / j2, j);
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
                Aweme aweme;
                Integer num;
                Aweme aweme2;
                Integer num2;
                LandscapeFeedItem landscapeFeedItem = this.a.w;
                if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (num = aweme.duration) != null) {
                    LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter = this.a;
                    long jIntValue = (long) ((num.intValue() * f) / 100.0f);
                    LandscapeFeedItem landscapeFeedItem2 = landscapeLVideoAdsPaymentBlockPresenter.w;
                    if (landscapeFeedItem2 != null && (aweme2 = landscapeFeedItem2.getAweme()) != null && (num2 = aweme2.duration) != null) {
                        num2.intValue();
                    }
                    InterfaceC1685090tqK interfaceC1685090tqK = landscapeLVideoAdsPaymentBlockPresenter.B;
                    if (interfaceC1685090tqK != null) {
                        interfaceC1685090tqK.LJIIIZ(f, jIntValue);
                    }
                }
                LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter2 = this.a;
                landscapeLVideoAdsPaymentBlockPresenter2.getClass();
                MapModeKtxKt.runOnUiThread(landscapeLVideoAdsPaymentBlockPresenter2, 0L, new ALambdaS852S0100000_21(landscapeLVideoAdsPaymentBlockPresenter2, 777));
            }
        };
    }

    @Override // X.C1CZ5
    public final void LJIILJJIL(C1695330u6q paymentData) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" updateOriginData: ");
        sb.append(paymentData);
        LLLIZZ(StringBuilderCache.release(sb));
        LandscapeFeedItem landscapeFeedItem = this.w;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            C1693430u3m.LIZIZ.LIZIZ(aweme, paymentData);
        }
    }

    public final void LLLIZZ(String str) {
        String strLLLILZ = LLLILZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LandscapeLVideoAdsPaymentBlockPresenter.class.getSimpleName());
        sb.append(' ');
        sb.append(str);
        ALog.i(strLLLILZ, StringBuilderCache.release(sb));
    }

    public final void LLLJ(String str) {
        String strLLLILZ = LLLILZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LandscapeLVideoAdsPaymentBlockPresenter.class.getSimpleName());
        sb.append(' ');
        sb.append(str);
        ALog.v(strLLLILZ, StringBuilderCache.release(sb));
    }

    @Override // X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        C09DR player;
        Aweme aweme2;
        VideoMuteStruct videoMuteStatus;
        Aweme aweme3;
        Aweme aweme4;
        VideoMuteStruct videoMuteStatus2;
        C09DR player2;
        Intrinsics.checkNotNullParameter(params, "params");
        LLLJ("onPreviewing");
        LLLJIL();
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
            player2.resume();
        }
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        if (landscapeFeedItem2 != null && (aweme4 = landscapeFeedItem2.getAweme()) != null && (videoMuteStatus2 = aweme4.getVideoMuteStatus()) != null && !videoMuteStatus2.isMute()) {
            return;
        }
        LandscapeFeedItem landscapeFeedItem3 = this.l;
        if ((landscapeFeedItem3 == null || (aweme3 = landscapeFeedItem3.getAweme()) == null || aweme3.getVideoMuteStatus() == null) && (landscapeFeedItem = this.l) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aweme.setVideoMuteStatus(new VideoMuteStruct());
        }
        LandscapeFeedItem landscapeFeedItem4 = this.l;
        if (landscapeFeedItem4 != null && (aweme2 = landscapeFeedItem4.getAweme()) != null && (videoMuteStatus = aweme2.getVideoMuteStatus()) != null) {
            videoMuteStatus.setMute(false);
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 == null || (player = interfaceC1684230tow2.getPlayer()) == null) {
            return;
        }
        player.unMute();
    }

    @Override // X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        boolean z;
        DPlayerState playerState;
        C09DR player;
        C09DR player2;
        C09DR player3;
        String str;
        String eventType;
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBlockShow blocktype:");
        sb.append(params.LIZ);
        sb.append(" progress:");
        sb.append(params.LIZJ);
        LLLIZZ(StringBuilderCache.release(sb));
        if (params.LIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
        Boolean value = LLJZIJLIL().x2.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            LLLIZZ("tryShowEndBlockView");
            if (params.LIZ == 2 && (landscapeFeedItem = this.w) != null && (aweme = landscapeFeedItem.getAweme()) != null && (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) != null) {
                str = String.format("再看%s次解锁全集", Arrays.copyOf(new Object[]{Long.valueOf(lVideoAdChargeInfo.remainedAdCount)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = "免费解锁时长";
            }
            DuxTextView duxTextView = this.x;
            if (duxTextView != null) {
                duxTextView.setText(str);
            }
            getQuery().visible();
            LLJZIJLIL().x2.setValue(bool);
            if (!this.A) {
                this.A = true;
            }
            LandscapeFeedItem landscapeFeedItem2 = this.w;
            if (landscapeFeedItem2 != null && landscapeFeedItem2.getAweme() != null) {
                Map<String, String> mapLLLIILIL = LLLIILIL();
                InterfaceC1685090tqK interfaceC1685090tqK = this.B;
                if (interfaceC1685090tqK != null) {
                    LandscapeFeedItem landscapeFeedItem3 = this.w;
                    if (landscapeFeedItem3 == null || (eventType = landscapeFeedItem3.getEventType()) == null) {
                        eventType = "";
                    }
                    interfaceC1685090tqK.LJIJ(eventType, "ce_iaacontent_button_show", mapLLLIILIL);
                }
            }
            LLLIL().H0.setValue(bool);
        }
        LLLJL(params, 2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBlockShow 0 ");
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        DPlayerState playerState2 = null;
        if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player3.getPlayerState();
        } else {
            playerState = null;
        }
        sb2.append(playerState);
        LLLIZZ(StringBuilderCache.release(sb2));
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
            player2.pause();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onBlockShow 1 ");
        InterfaceC1684230tow interfaceC1684230tow3 = this.h;
        if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
            playerState2 = player.getPlayerState();
        }
        sb3.append(playerState2);
        LLLIZZ(StringBuilderCache.release(sb3));
    }

    public final void LLLJL(final C1684710tpi c1684710tpi, final int i) {
        if (this.D) {
            ImageView imageView = this.y;
            if (imageView != null) {
                imageView.setBackground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
            }
            this.D = false;
        }
        ImageView imageView2 = this.y;
        if (imageView2 != null) {
            ViewExtensionsKt.LJIIIIZZ(imageView2);
        }
        ImageView imageView3 = this.y;
        if (imageView3 != null) {
            TimonTransmit.android_view_View_post(imageView3, new Runnable() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter$tryShowEndBlurView$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height;
                    View renderView;
                    InterfaceC1684120tol interfaceC1684120tolLIZJ;
                    InterfaceC1684120tol interfaceC1684120tolLIZJ2;
                    View renderView2;
                    InterfaceC1684120tol interfaceC1684120tolLIZJ3;
                    View renderView3;
                    this.a.LLLIZZ("tryShowEndBlurView");
                    InterfaceC1684230tow interfaceC1684230tow = this.a.h;
                    int width = 0;
                    if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ3 = interfaceC1684230tow.LIZJ()) != null && (renderView3 = interfaceC1684120tolLIZJ3.getRenderView()) != null) {
                        height = renderView3.getHeight();
                    } else {
                        height = 0;
                    }
                    InterfaceC1684230tow interfaceC1684230tow2 = this.a.h;
                    if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230tow2.LIZJ()) != null && (renderView2 = interfaceC1684120tolLIZJ2.getRenderView()) != null) {
                        width = renderView2.getWidth();
                    }
                    LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter = this.a;
                    c1684710tpi.getClass();
                    landscapeLVideoAdsPaymentBlockPresenter.getClass();
                    InterfaceC1684230tow interfaceC1684230tow3 = this.a.h;
                    if (interfaceC1684230tow3 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow3.LIZJ()) != null) {
                        renderView = interfaceC1684120tolLIZJ.getRenderView();
                    } else {
                        renderView = null;
                    }
                    FeedVideoSnapshotUtils.LIZ(renderView, "lvideo_iaa_feed", "lvideo_iaa_block", false, Integer.valueOf(width), Integer.valueOf(height), new ALambdaS6S0203000_33(this.a, i, width, height, c1684710tpi, 0));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        InterfaceC1685090tqK interfaceC1685090tqK;
        LandscapeFeedItem landscapeFeedItem2;
        Aweme aweme2;
        String aid;
        Aweme aweme3;
        C09DR player;
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().gone();
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.w = landscapeFeedItem;
            LLLIZZ("init");
            TextView textView = (TextView) getQuery().find(R.id.s6r).viewNullable();
            if (textView != null) {
                textView.setText(getQContext().context().getString(R.string.__res_0x7f115571));
            }
            this.y = (ImageView) getQuery().find(R.id.y8).viewNullable();
            DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.s6m).viewNullable();
            if (duxTextView != null) {
                duxTextView.setText("免费解锁时长");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS45S0200000_33(duxTextView, this, 6));
            } else {
                duxTextView = null;
            }
            this.x = duxTextView;
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.LJLZ(this.E);
            }
            C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
            LandscapeFeedItem landscapeFeedItem3 = this.w;
            if (landscapeFeedItem3 != null) {
                aweme = landscapeFeedItem3.getAweme();
            } else {
                aweme = null;
            }
            if (c1694520u5X.LJIIL(aweme)) {
                IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL != null) {
                    LandscapeFeedItem landscapeFeedItem4 = this.w;
                    if (landscapeFeedItem4 != null && (aweme3 = landscapeFeedItem4.getAweme()) != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(LLJZ().p1);
                    sb.append("_land");
                    interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, StringBuilderCache.release(sb));
                } else {
                    interfaceC1685090tqKLJI = null;
                }
                this.B = interfaceC1685090tqKLJI;
                if (interfaceC1685090tqKLJI == null && (landscapeFeedItem2 = this.w) != null && (aweme2 = landscapeFeedItem2.getAweme()) != null) {
                    C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme2);
                    if (c1695330u6qLIZLLL != null) {
                        IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
                        if (iPaymentServiceLJIILJJIL2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(LLJZ().p1);
                            sb2.append("_land");
                            C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, StringBuilderCache.release(sb2));
                            c1693280u3X.LIZJ = getQContext().context();
                            c1693280u3X.LJ = C778570UZg.LIZIZ.LIZ(aweme2, LLJZ().g1, LLJZ().k4, LLJZ().P3, LLJZ().G2, true);
                            c1693280u3X.LIZLLL = this;
                            interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL2.LJIILIIL(c1693280u3X.LIZ());
                        }
                        this.B = interfaceC1685090tqKLJIILIIL;
                    }
                    InterfaceC1685090tqK interfaceC1685090tqK2 = this.B;
                    if (interfaceC1685090tqK2 != null) {
                        interfaceC1685090tqK2.LJIIJJI();
                    }
                }
                if (this.b && (interfaceC1685090tqK = this.B) != null) {
                    interfaceC1685090tqK.onShow();
                }
            }
            InterfaceC1685090tqK interfaceC1685090tqK3 = this.B;
            if (interfaceC1685090tqK3 != null) {
                interfaceC1685090tqK3.LIZLLL(this);
            }
            InterfaceC1685090tqK interfaceC1685090tqK4 = this.B;
            if (interfaceC1685090tqK4 != null) {
                interfaceC1685090tqK4.LJJIFFI(this);
            }
            LLLIZZ("init, start init current position");
            LLLILZJ();
        }
    }
}
