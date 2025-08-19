package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below;

import X.C09DR;
import X.C1682190tle;
import X.C1682210tlg;
import X.C20071213Yl;
import X.C2312108uy;
import X.C2335908yo;
import X.C2337008yz;
import X.C2337208z1;
import X.C23646098f;
import X.C841580Wt7;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import X.InterfaceC20072113Yu;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitlePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.SubTitle;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.SubtitleItem;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class LandscapeSubtitlePresenter extends LandscapeFragmentBasePresenter {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public C1682190tle D;
    public DuxTextView u;
    public boolean v;
    public boolean w;
    public Disposable x;
    public long y;
    public C841580Wt7 z;

    public final boolean LLLILZ(Aweme aweme) {
        ClaInfo claInfo;
        List<SubtitleItem> list;
        if (aweme == null || (claInfo = aweme.claInfo) == null || (list = claInfo.list) == null || !(!list.isEmpty())) {
            return false;
        }
        return true;
    }

    public final void LLLILZJ(boolean z) {
        DuxTextView duxTextView = this.u;
        if (duxTextView != null) {
            if (z && !TextUtils.isEmpty(duxTextView.getText())) {
                duxTextView.setVisibility(0);
            } else {
                duxTextView.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeSubtitlePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.y = -1L;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 387));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 386));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 491));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        Aweme aweme;
        if (z) {
            if (C23646098f.LIZ()) {
                LandscapeFeedItem landscapeFeedItem = this.l;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                if (LLLILZ(aweme)) {
                    LLLIZZ(true, false);
                    return;
                }
                return;
            }
            return;
        }
        Disposable disposable = this.x;
        if (disposable == null) {
            return;
        }
        disposable.dispose();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tle] */
    public final void LLLIL(boolean z) {
        C09DR player;
        C09DR player2;
        if (z) {
            if (this.D == null) {
                this.D = new InterfaceC20072113Yu() { // from class: X.0tle
                    @Override // X.InterfaceC20072113Yu
                    public final void onSubInfo(String info) {
                        float speed;
                        C09DR player3;
                        Intrinsics.checkNotNullParameter(info, "info");
                        LandscapeSubtitlePresenter landscapeSubtitlePresenter = this.LIZ;
                        landscapeSubtitlePresenter.getClass();
                        try {
                            JSONObject jSONObject = new JSONObject(info);
                            long jOptLong = jSONObject.optLong("pts", 0L);
                            long jOptLong2 = jSONObject.optLong("duration", 0L);
                            if (jOptLong2 != 0 && jOptLong != landscapeSubtitlePresenter.y) {
                                landscapeSubtitlePresenter.y = jOptLong;
                                String strOptString = jSONObject.optString("info");
                                if (TextUtils.isEmpty(strOptString)) {
                                    landscapeSubtitlePresenter.LLLILZJ(false);
                                    return;
                                }
                                InterfaceC1684230tow interfaceC1684230tow = landscapeSubtitlePresenter.h;
                                if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
                                    speed = player3.getSpeed();
                                } else {
                                    speed = 1.0f;
                                }
                                C841580Wt7 c841580Wt7 = landscapeSubtitlePresenter.z;
                                if (c841580Wt7 != null) {
                                    Intrinsics.checkNotNull(strOptString);
                                    c841580Wt7.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 540, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (long) (jOptLong2 / speed), strOptString);
                                }
                                if (!landscapeSubtitlePresenter.v && !landscapeSubtitlePresenter.w) {
                                    landscapeSubtitlePresenter.LLLILZJ(true);
                                }
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.below.LandscapeSubtitlePresenter", "onSubtitleInfo", "org/json/JSONException", ProfileManager.VERSION);
                            landscapeSubtitlePresenter.LLLILZJ(false);
                        }
                    }
                };
            }
            C20071213Yl c20071213Yl = new C20071213Yl(new C1682210tlg(17, new SubTitle(null, this.D, 0L)));
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
                player2.execCommand(c20071213Yl);
                return;
            }
            return;
        }
        C20071213Yl c20071213Yl2 = new C20071213Yl(new C1682210tlg(2, null));
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 == null || (player = interfaceC1684230tow2.getPlayer()) == null) {
            return;
        }
        player.execCommand(c20071213Yl2);
    }

    public final void LLLIILIL(SubTitle.SubTitleInfo subTitleInfo, long j) {
        C20071213Yl c20071213Yl;
        C09DR player;
        if (subTitleInfo != null) {
            c20071213Yl = new C20071213Yl(new C1682210tlg(12, new SubTitle(new SubTitle.C0340SubTitle(CollectionsKt__CollectionsKt.mutableListOf(subTitleInfo)), null, j)));
        } else {
            c20071213Yl = new C20071213Yl(new C1682210tlg(8, new SubTitle(null, null, j)));
        }
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.execCommand(c20071213Yl);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        NextLiveData<C2337008yz> nextLiveData;
        C09DR player;
        Intrinsics.checkNotNullParameter(view, "view");
        DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.p75).viewNullable();
        this.u = duxTextView;
        if (duxTextView != null) {
            this.z = new C841580Wt7(duxTextView);
        }
        LLLILZJ(false);
        ((C2312108uy) this.A.getValue()).C3.observe(getQContext().lifecycleOwner(), new C2335908yo(new ALambdaS905S0100000_21(this, 140)));
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ(new InterfaceC1689750txq() { // from class: X.0Y0V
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
                public final void onRenderFirstFrame() {
                    Aweme aweme;
                    if (C23646098f.LIZ()) {
                        LandscapeSubtitlePresenter landscapeSubtitlePresenter = this.a;
                        LandscapeFeedItem landscapeFeedItem = landscapeSubtitlePresenter.l;
                        if (landscapeFeedItem != null) {
                            aweme = landscapeFeedItem.getAweme();
                        } else {
                            aweme = null;
                        }
                        if (landscapeSubtitlePresenter.LLLILZ(aweme)) {
                            this.a.LLLIZZ(true, false);
                            return;
                        }
                    }
                    this.a.LLLIZZ(false, false);
                }

                @Override // X.InterfaceC1689750txq
                public final void Ya(DPlayerState newState) {
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }
            });
        }
        ((C2312108uy) this.A.getValue()).v1.observe(getQContext().lifecycleOwner(), new C2335908yo(new ALambdaS888S0100000_4(this, 408)));
        ((LandscapeActivityVM) this.B.getValue()).V0.observe(getQContext().lifecycleOwner(), new C2335908yo(new ALambdaS917S0100000_33(this, 344)), true);
        C2337208z1 c2337208z1 = (C2337208z1) this.C.getValue();
        if (c2337208z1 != null && (nextLiveData = c2337208z1.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C2335908yo(new ALambdaS917S0100000_33(this, 345)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIZZ(boolean r9, boolean r10) {
        /*
            r8 = this;
            r4 = 0
            if (r9 == 0) goto Lb4
            int r6 = X.C23646098f.LIZIZ()
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r8.l
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.getAweme()
            if (r5 == 0) goto L55
            r0 = -1
            if (r6 != r0) goto L1e
            com.ss.ugc.aweme.ClaInfo r0 = r5.claInfo
            if (r0 == 0) goto Lb1
            com.ss.ugc.aweme.OriginalLanguageInfo r0 = r0.originalLanguageInfo
            if (r0 == 0) goto Lb1
            int r6 = r0.languageId
        L1e:
            com.ss.ugc.aweme.ClaInfo r0 = r5.claInfo
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L65
            java.util.List<com.ss.ugc.aweme.SubtitleItem> r0 = r0.list
            if (r0 == 0) goto L65
            java.util.Iterator r7 = r0.iterator()
        L2c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r7.next()
            r0 = r1
            com.ss.ugc.aweme.SubtitleItem r0 = (com.ss.ugc.aweme.SubtitleItem) r0
            int r0 = r0.languageId
            if (r0 != r6) goto L2c
        L3d:
            com.ss.ugc.aweme.SubtitleItem r1 = (com.ss.ugc.aweme.SubtitleItem) r1
            if (r1 == 0) goto L65
            long r0 = r1.subId
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto L65
            if (r10 != 0) goto L4e
            r8.LLLIL(r2)
        L4e:
            long r0 = r0.longValue()
            r8.LLLIILIL(r3, r0)
        L55:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r8.getQContext()
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r0.getUiManager()
            java.lang.Class<com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitleModule> r0 = com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitleModule.class
            r1.setVisibility(r0, r4)
            return
        L63:
            r1 = r3
            goto L3d
        L65:
            com.ss.ugc.aweme.ClaInfo r0 = r5.claInfo
            if (r0 == 0) goto Lab
            com.ss.ugc.aweme.OriginalLanguageInfo r0 = r0.originalLanguageInfo
            if (r0 == 0) goto Lab
            boolean r0 = r0.canTranslateRealtime
            if (r0 != r2) goto Lab
            r8.LLLILZJ(r2)
            java.lang.String r1 = r5.getAid()
            if (r1 == 0) goto L55
            X.0tTi r0 = com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationApi r0 = X.C1671070tTi.LIZ()
            io.reactivex.Observable r1 = r0.realTimeTranslate(r1, r6)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS82S0201000_33 r2 = new kotlin.jvm.internal.ALambdaS82S0201000_33
            r0 = 4
            r2.<init>(r8, r6, r5, r0)
            Y.AConsumerS120S0100000_33 r1 = new Y.AConsumerS120S0100000_33
            r0 = 48
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            r8.x = r0
            goto L55
        Lab:
            if (r10 == 0) goto L55
            r8.LLLIL(r4)
            goto L55
        Lb1:
            r6 = 0
            goto L1e
        Lb4:
            r8.LLLIL(r4)
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r8.getQContext()
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r2 = r0.getUiManager()
            java.lang.Class<com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitleModule> r1 = com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitleModule.class
            r0 = 8
            r2.setVisibility(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitlePresenter.LLLIZZ(boolean, boolean):void");
    }
}
