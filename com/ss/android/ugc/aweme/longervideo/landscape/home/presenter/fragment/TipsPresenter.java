package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import X.AnonymousClass1454;
import X.C09DR;
import X.C1012803qt;
import X.C2297808sf;
import X.C2311108uo;
import X.C2315108vS;
import X.C23529093s;
import X.C871370Y0e;
import X.C872460Y4j;
import X.C979103lS;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import X.RunnableC1012603qr;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS141S0100000_1;
import Y.AObjectS144S0100000_4;
import Y.AObjectS66S0200000_4;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.TipsPresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.TipsPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.format.viewmodel.LVideoFormatViewModel;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class TipsPresenter extends LandscapeFragmentBasePresenter {
    public C2311108uo A;
    public String B;
    public final Lazy C;
    public final C871370Y0e D;
    public final AObjectS144S0100000_4 E;
    public int u;
    public DuxTextView v;
    public int w;
    public final int x;
    public String y;
    public DuxTextView z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.u = Integer.MIN_VALUE;
        this.w = UserPublishActiveness.INVALID_VALUE;
    }

    public final void LLLIL() {
        LLJZIJLIL().f1298J.setValue(2);
        this.w = UserPublishActiveness.INVALID_VALUE;
    }

    public final boolean LLLIILIL() {
        Aweme aweme;
        if (LLJZ().tl1()) {
            LandscapeFeedItem landscapeFeedItem = this.l;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            if (C2315108vS.LJFF(aweme) && LLL().bl1(this.l) != null && !LLL().e) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        if (!z) {
            LLJZIJLIL().f1298J.setValue(2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Y0e] */
    public TipsPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = Integer.MIN_VALUE;
        this.w = UserPublishActiveness.INVALID_VALUE;
        this.x = 6;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 419));
        this.D = new InterfaceC1689750txq() { // from class: X.0Y0e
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
            public final void LLILZ(long j, long j2) {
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
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
                TipsPresenter tipsPresenter = this.a;
                if (tipsPresenter.w < tipsPresenter.x) {
                    if (Intrinsics.areEqual(tipsPresenter.LLJZIJLIL().L.getValue(), Boolean.TRUE) && tipsPresenter.u > 10) {
                        return;
                    }
                    tipsPresenter.LLJZIJLIL().f1298J.postValue(4);
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                if (Intrinsics.areEqual(C20186113rs.LIZ(iResolution), this.a.y)) {
                    TipsPresenter tipsPresenter = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("已成功切换至 ");
                    sb.append(this.a.y);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease == null) {
                        tipsPresenter.getClass();
                    } else if (Intrinsics.areEqual(tipsPresenter.LLJZIJLIL().L.getValue(), Boolean.TRUE) && tipsPresenter.u <= 30) {
                        ((LinkedList) tipsPresenter.LLJZIJLIL().G3).offer(new Pair(strRelease, 30));
                    } else {
                        TipsPresenter.LLLILZ(tipsPresenter, strRelease, 30, false, null, 0, false, 60);
                    }
                    this.a.y = null;
                }
            }
        };
        this.E = new AObjectS144S0100000_4(this, 157);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public void LLLFZ(View view, QModel qModel) {
        MutableLiveData<Boolean> mutableLiveData;
        C09DR player;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n8__res_0x7f0a5f03);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.v = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TipsPresenter2 tipsPresenter2 = (TipsPresenter2) this;
        TimonTransmit.android_view_View_post(tipsPresenter2.getView(), new RunnableC1012603qr(tipsPresenter2));
        this.z = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n8_);
        InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(getQContext());
        if (interfaceC1684230towLIZ != null && (player = interfaceC1684230towLIZ.getPlayer()) != null) {
            player.LJLZ(this.D);
        }
        LLJLLL().d.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 163), false);
        LLJZIJLIL().g1.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, 507)));
        C23529093s c23529093s = (C23529093s) this.C.getValue();
        if (c23529093s != null && (mutableLiveData = c23529093s.f1310t) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, 508)));
        }
        LLJLLL().H.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, 509)));
        LLJZIJLIL().N.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
        LinkedList linkedList = (LinkedList) LLJZIJLIL().G3;
        linkedList.clear();
        LLJZIJLIL().L.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS477S0200000_4(this, (TipsPresenter) linkedList, (Queue<Pair<CharSequence, Integer>>) 80)));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        LLJZIJLIL().b.observe(getQContext().lifecycleOwner(), new AObjectS66S0200000_4(this, booleanRef, 17));
        LLJLLL().b.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, 512)));
        LLJZIJLIL().C2.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
        LLJZIJLIL().G2.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, BuildConfig.VERSION_CODE)));
        C979103lS.LIZ(LLJZIJLIL().H2, getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 162));
        LLJZIJLIL().f1299O.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, 505)));
        LLJLLL().M.observe(getQContext().lifecycleOwner(), new C1012803qt(new ALambdaS888S0100000_4(this, 506)));
        LLJLLL().v.observe(getQContext().lifecycleOwner(), new AObjectS141S0100000_1(this, 56));
    }

    public static void LLLILZ(TipsPresenter tipsPresenter, CharSequence charSequence, int i, boolean z, C2311108uo c2311108uo, int i2, boolean z2, int i3) {
        Aweme aweme;
        int i4;
        MutableLiveData<Boolean> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        int i5 = i2;
        C2311108uo c2311108uo2 = c2311108uo;
        if ((i3 & 4) != 0) {
            z = true;
        }
        DuxTextView duxTextView = null;
        if ((i3 & 8) != 0) {
            c2311108uo2 = null;
        }
        if ((i3 & 16) != 0) {
            i5 = 0;
        }
        if ((i3 & 32) != 0) {
            z2 = false;
        }
        if (charSequence == null) {
            tipsPresenter.getClass();
            return;
        }
        Boolean value = tipsPresenter.LLJZIJLIL().P.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(tipsPresenter.LLJZIJLIL().p2.getValue(), bool) || Intrinsics.areEqual(tipsPresenter.LLJZIJLIL().u2.getValue(), bool)) {
            return;
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        String str = tipsPresenter.LLJZ().y1;
        LandscapeFeedItem landscapeFeedItem = tipsPresenter.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        if (anonymousClass1454.LJIILL(aweme, str)) {
            return;
        }
        LVideoFormatViewModel lVideoFormatViewModelLIZ = LVideoFormatViewModel.Companion.LIZ(tipsPresenter.getFragment());
        if (lVideoFormatViewModelLIZ != null && (qLiveData = lVideoFormatViewModelLIZ.b) != null && Intrinsics.areEqual(qLiveData.getValue(), bool)) {
            return;
        }
        C23529093s c23529093s = (C23529093s) tipsPresenter.C.getValue();
        if (c23529093s != null && (mutableLiveData = c23529093s.f1310t) != null && Intrinsics.areEqual(mutableLiveData.getValue(), bool)) {
            return;
        }
        if (Intrinsics.areEqual(tipsPresenter.LLJZIJLIL().L.getValue(), bool) && tipsPresenter.u > i) {
            return;
        }
        tipsPresenter.u = i;
        String str2 = "";
        if (c2311108uo2 != null) {
            DuxTextView duxTextView2 = tipsPresenter.z;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            if (!Intrinsics.areEqual(tipsPresenter.LLJLLL().B.getValue(), bool)) {
                str2 = c2311108uo2.LIZ;
            }
            tipsPresenter.B = str2;
            DuxTextView duxTextView3 = tipsPresenter.z;
            if (duxTextView3 != null) {
                duxTextView3.setText(str2);
            }
            tipsPresenter.LLJLLL().B.observe(tipsPresenter.getQContext().lifecycleOwner(), tipsPresenter.E);
            DuxTextView duxTextView4 = tipsPresenter.z;
            if (duxTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS16S0200000_2(duxTextView4, c2311108uo2, 766));
            }
            final DuxTextView duxTextView5 = tipsPresenter.z;
            if (duxTextView5 != null) {
                final int i6 = C2297808sf.LIZJ;
                TimonTransmit.android_view_View_post(duxTextView5, new Runnable() { // from class: X.0Lwg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(duxTextView5, rect);
                        rect.top -= i6;
                        rect.bottom += i6;
                        rect.left -= i6;
                        rect.right += i6;
                        TouchDelegate touchDelegate = new TouchDelegate(rect, duxTextView5);
                        if (View.class.isInstance(duxTextView5.getParent())) {
                            Object parent = duxTextView5.getParent();
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                            ((View) parent).setTouchDelegate(touchDelegate);
                        }
                    }
                });
            }
            View view = tipsPresenter.getView();
            int i7 = C2297808sf.LIZJ;
            float f = 6;
            view.setPadding(i7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            tipsPresenter.getView().setBackgroundResource(R.drawable.__res_0x7f084469);
        } else {
            tipsPresenter.B = "";
            DuxTextView duxTextView6 = tipsPresenter.z;
            if (duxTextView6 != null) {
                duxTextView6.setVisibility(8);
            }
            if (z2) {
                View view2 = tipsPresenter.getView();
                int i8 = C2297808sf.LIZJ;
                float f2 = 6;
                view2.setPadding(i8, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i8, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                tipsPresenter.getView().setBackgroundResource(R.drawable.__res_0x7f084469);
            } else {
                tipsPresenter.getView().setBackground(null);
            }
        }
        DuxTextView duxTextView7 = tipsPresenter.v;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipView");
            duxTextView7 = null;
        }
        duxTextView7.setCompoundDrawablesWithIntrinsicBounds(i5, 0, 0, 0);
        DuxTextView duxTextView8 = tipsPresenter.v;
        if (duxTextView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipView");
        } else {
            duxTextView = duxTextView8;
        }
        duxTextView.setText(charSequence);
        MutableLiveData<Integer> mutableLiveData2 = tipsPresenter.LLJZIJLIL().f1298J;
        if (z) {
            i4 = 3;
        } else {
            i4 = 4;
        }
        mutableLiveData2.postValue(Integer.valueOf(i4));
    }
}
