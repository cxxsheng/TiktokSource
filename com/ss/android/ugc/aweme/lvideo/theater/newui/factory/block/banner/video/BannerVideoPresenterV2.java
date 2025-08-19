package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video;

import X.AbstractC869440Xwx;
import X.C09DR;
import X.C09DT;
import X.C09G0;
import X.C09HI;
import X.C09IL;
import X.C09J1;
import X.C09KI;
import X.C1689220twz;
import X.C1689230tx0;
import X.C1689250tx2;
import X.C1689270tx4;
import X.C1689470txO;
import X.C1689490txQ;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693280u3X;
import X.C1693430u3m;
import X.C1695330u6q;
import X.C1695730u7U;
import X.C1697760uAl;
import X.C1CZ5;
import X.C1CZH;
import X.C2379609Dz;
import X.C2394609Jt;
import X.C778570UZg;
import X.InterfaceC1684230tow;
import X.InterfaceC1684530tpQ;
import X.InterfaceC1685070tqI;
import X.InterfaceC1685090tqK;
import X.InterfaceC1689750txq;
import Y.AObjectS144S0100000_4;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerVideoPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerVideoPresenterV2$tryShowBlurView$1;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class BannerVideoPresenterV2 extends LVTBasePlayerPresenter<C2394609Jt> implements InterfaceC1689750txq, OnUIPlayListener {
    public final Fragment h;
    public final C09HI i;
    public final C1689230tx0 j;
    public final LVTPlayerViewModel k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public EntItemStruct f11146m;
    public Job n;
    public C1689250tx2 o;
    public final TransmitHandler p;
    public final Lazy q;
    public final AObjectS144S0100000_4 r;
    public final AObjectS170S0100000_33 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS144S0100000_4 f11147t;
    public final C09KI u;
    public float v;
    public Bitmap w;
    public InterfaceC1684530tpQ x;
    public final C1689220twz y;
    public final C1689270tx4 z;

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

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter
    public final TrackUtils.Module U() {
        return TrackUtils.Module.Banner;
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        b0();
    }

    @Override // X.InterfaceC1689750txq
    public final void onPrepared() {
        T();
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        c0();
    }

    public final void i0() {
        Job job = this.n;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.n = BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new BannerVideoPresenterV2$checkPlayStatusAndSwitch$1(this, null), 3, null);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        p0();
        this.i.onItemEvent(s0(this.f11146m), "completed");
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayStop() {
        d0();
    }

    public final void p0() {
        int status;
        C09DR player;
        DPlayerState playerState;
        C2394609Jt c2394609Jt = (C2394609Jt) V().LIZIZ();
        if (Intrinsics.areEqual(c2394609Jt.o.b.getValue(), Boolean.TRUE) && c2394609Jt.isSelected()) {
            c2394609Jt.playDone();
        }
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playerState = player.getPlayerState()) != null) {
            status = playerState.getStatus();
        } else {
            status = 0;
        }
        if (status < DPlayerState.STATE_PLAYING.getStatus() || status >= DPlayerState.STATE_COMPLETED.getStatus()) {
            LVTPlayerViewModel lVTPlayerViewModel = this.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("banner:");
            sb.append(s0(this.f11146m));
            lVTPlayerViewModel.dl1(StringBuilderCache.release(sb));
        }
    }

    public final void q0() {
        String aid;
        Aweme aweme;
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.x;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
        InterfaceC1685090tqK interfaceC1685090tqKK0 = k0(Boolean.TRUE);
        if (interfaceC1685090tqKK0 != null) {
            interfaceC1685090tqKK0.onHide();
        }
        MutableLiveData<Boolean> mutableLiveData = this.j.p;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        C09DT c09dt = (C09DT) this.q.getValue();
        if (c09dt != null) {
            c09dt.j = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("paymentContentHide: this hashcode=");
        sb.append(hashCode());
        sb.append(", aid=");
        EntItemStruct entItemStruct = this.f11146m;
        if (entItemStruct != null && (aweme = entItemStruct.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        Aweme aweme;
        IResolution[] iResolutionArrLIZ;
        String string;
        Aweme aweme2;
        IResolution currentResolution;
        String str;
        C09DR player;
        C09DR player2;
        C1689490txQ playInfo;
        C09DR player3;
        C1689490txQ playInfo2;
        IResolution currentResolution2;
        C09DR player4;
        C1689470txO videoInfo;
        a0();
        EntItemStruct entItemStruct = this.f11146m;
        if (entItemStruct != null && (aweme = entItemStruct.getAweme()) != null && aweme.isCopyRightLongVideo()) {
            IRelatedVideoService.Companion companion = IRelatedVideoService.Companion;
            IRelatedVideoService iRelatedVideoService = companion.get();
            InterfaceC1684230tow interfaceC1684230tow = this.a;
            String str2 = null;
            if (interfaceC1684230tow != null && (player4 = interfaceC1684230tow.getPlayer()) != null && (videoInfo = player4.getVideoInfo()) != null) {
                iResolutionArrLIZ = videoInfo.LIZ();
            } else {
                iResolutionArrLIZ = null;
            }
            IResolution lastSelectResolution = iRelatedVideoService.getLastSelectResolution(iResolutionArrLIZ);
            if (lastSelectResolution != null) {
                InterfaceC1684230tow interfaceC1684230tow2 = this.a;
                if (interfaceC1684230tow2 != null && (player3 = interfaceC1684230tow2.getPlayer()) != null && (playInfo2 = player3.getPlayInfo()) != null && (currentResolution2 = playInfo2.getCurrentResolution()) != null) {
                    string = currentResolution2.toString();
                } else {
                    string = null;
                }
                if (!TextUtils.equals(string, lastSelectResolution.toString())) {
                    IRelatedVideoService iRelatedVideoService2 = companion.get();
                    EntItemStruct entItemStruct2 = this.f11146m;
                    if (entItemStruct2 != null) {
                        aweme2 = entItemStruct2.getAweme();
                    } else {
                        aweme2 = null;
                    }
                    InterfaceC1684230tow interfaceC1684230tow3 = this.a;
                    if (interfaceC1684230tow3 != null && (player2 = interfaceC1684230tow3.getPlayer()) != null && (playInfo = player2.getPlayInfo()) != null) {
                        currentResolution = playInfo.getCurrentResolution();
                    } else {
                        currentResolution = null;
                    }
                    C09HI c09hi = this.i;
                    if (c09hi != null) {
                        str = c09hi.g;
                        str2 = c09hi.h;
                    } else {
                        str = null;
                    }
                    iRelatedVideoService2.logChangeResolutionByRecord(aweme2, currentResolution, lastSelectResolution, str, str2);
                    InterfaceC1684230tow interfaceC1684230tow4 = this.a;
                    if (interfaceC1684230tow4 != null && (player = interfaceC1684230tow4.getPlayer()) != null) {
                        player.LJIL(lastSelectResolution);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter, com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String aid;
        Aweme aweme;
        C09DR player;
        C09DR player2;
        C09DR player3;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
            player3.stop();
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
            player2.LLJIJIL(this);
        }
        C1689250tx2 c1689250tx2 = this.o;
        if (c1689250tx2 != null) {
            InterfaceC1684230tow interfaceC1684230tow3 = this.a;
            if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
                player.LLJIJIL(c1689250tx2);
            }
            c1689250tx2.LIZJ();
            this.o = null;
        }
        this.h.getLifecycle().removeObserver(this.u);
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.x;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetPaymentManager: this hashcode=");
        sb.append(hashCode());
        sb.append(", aid=");
        EntItemStruct entItemStruct = this.f11146m;
        if (entItemStruct != null && (aweme = entItemStruct.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        InterfaceC1685090tqK interfaceC1685090tqKK0 = k0(Boolean.FALSE);
        if (interfaceC1685090tqKK0 != null) {
            interfaceC1685090tqKK0.release();
        }
        this.w = null;
        this.v = -1.0f;
        this.x = null;
        super.onUnBind();
    }

    public final void stopPlay() {
        MutableLiveData<Boolean> mutableLiveData;
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player2;
        C1689470txO videoInfo;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str2;
        if (hasBind() && (interfaceC1684230tow = this.a) != null && (player2 = interfaceC1684230tow.getPlayer()) != null && (videoInfo = player2.getVideoInfo()) != null) {
            if (videoInfo.getDuration() - this.l < 1000) {
                LVTPlayerViewModel lVTPlayerViewModel = this.k;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("banner:");
                sb.append(s0(this.f11146m));
                lVTPlayerViewModel.dl1(StringBuilderCache.release(sb));
                this.i.onItemEvent(s0(this.f11146m), "completed");
            } else {
                LVTPlayerViewModel lVTPlayerViewModel2 = this.k;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("banner:");
                sb2.append(s0(this.f11146m));
                lVTPlayerViewModel2.bl1(this.l, StringBuilderCache.release(sb2));
                EntItemStruct entItemStruct = this.f11146m;
                if (entItemStruct != null && (aweme = entItemStruct.getAweme()) != null && (lVideoBriefStruct = entItemStruct.getLVideoBriefStruct()) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumId) != null && (lVideoBriefStruct2 = entItemStruct.getLVideoBriefStruct()) != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null && (str2 = episodeInfoStructNew.episodeId) != null) {
                    RelatedVideoServiceImpl.LIZ().LJJIJIIJIL(str, aweme, str2, this.l);
                }
            }
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
            player.stop();
        }
        LVTPlayerViewModel lVTPlayerViewModel3 = this.k;
        if (lVTPlayerViewModel3 != null && (mutableLiveData = lVTPlayerViewModel3.e) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    public final Map<String, Object> m0() {
        AlbumInfoStruct albumInfoStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String groupIdForMob;
        Aweme aweme;
        String strLJIJI;
        String seriesId;
        String authorUid;
        String str;
        String str2;
        String groupIdForMob2;
        Integer numValueOf;
        Long lValueOf;
        String str3;
        String string;
        String authorUid2;
        String str4;
        Integer numValueOf2;
        Aweme aweme2;
        String str5;
        EntertainmentProductStruct entertainmentProductStruct;
        Aweme aweme3;
        List<Integer> list;
        Integer num;
        Aweme aweme4;
        String str6;
        EntItemStruct entItemStruct = this.f11146m;
        if (entItemStruct == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        boolean zDl1 = this.i.dl1(s0(entItemStruct), "completed");
        LVideoBriefStruct lVideoBriefStruct = entItemStruct.getLVideoBriefStruct();
        if (lVideoBriefStruct != null) {
            albumInfoStruct = lVideoBriefStruct.albumInfo;
        } else {
            albumInfoStruct = null;
        }
        LVideoBriefStruct lVideoBriefStruct2 = entItemStruct.getLVideoBriefStruct();
        if (lVideoBriefStruct2 != null) {
            episodeInfoStructNew = lVideoBriefStruct2.episodeInfo;
        } else {
            episodeInfoStructNew = null;
        }
        Pair[] pairArr = new Pair[16];
        pairArr[0] = TuplesKt.to("enter_from", this.i.g);
        pairArr[1] = TuplesKt.to("previous_page", this.i.h);
        pairArr[2] = TuplesKt.to("spu_type", C09IL.LIZJ(entItemStruct).getMobMsg());
        pairArr[3] = TuplesKt.to("spu_id", C09IL.LIZ(entItemStruct));
        Aweme aweme5 = entItemStruct.getAweme();
        if (aweme5 != null) {
            groupIdForMob = aweme5.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        String str7 = "";
        if (groupIdForMob == null) {
            groupIdForMob = "";
        }
        pairArr[4] = TuplesKt.to("group_id", groupIdForMob);
        pairArr[5] = TuplesKt.to("module", "focusmap_banner");
        pairArr[6] = TuplesKt.to("rank", Integer.valueOf(this.j.j + 1));
        pairArr[7] = TuplesKt.to("payment_status", Integer.valueOf(C09G0.LJFF(entItemStruct)));
        pairArr[8] = TuplesKt.to("entrance", this.i.a);
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        EntItemStruct entItemStruct2 = this.f11146m;
        if (entItemStruct2 != null) {
            aweme = entItemStruct2.getAweme();
        } else {
            aweme = null;
        }
        pairArr[9] = TuplesKt.to("is_trailer", Integer.valueOf(c1697760uAl.LIZIZ(aweme) ? 1 : 0));
        pairArr[10] = TuplesKt.to("enter_from", "theater_banner");
        if (albumInfoStruct != null && (str6 = albumInfoStruct.albumId) != null) {
            str7 = str6;
        }
        pairArr[11] = TuplesKt.to("album_id", str7);
        Aweme aweme6 = entItemStruct.getAweme();
        if (aweme6 != null) {
            strLJIJI = C1695730u7U.LJIJI(aweme6);
        } else {
            strLJIJI = null;
        }
        pairArr[12] = TuplesKt.to("album_type", strLJIJI);
        Aweme aweme7 = entItemStruct.getAweme();
        if (aweme7 != null) {
            seriesId = aweme7.getSeriesId();
        } else {
            seriesId = null;
        }
        pairArr[13] = TuplesKt.to("playlet_id", seriesId);
        Aweme aweme8 = entItemStruct.getAweme();
        if (aweme8 != null) {
            authorUid = aweme8.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[14] = TuplesKt.to("author_id", authorUid);
        Aweme aweme9 = entItemStruct.getAweme();
        if (aweme9 != null) {
            str = aweme9.respFrom;
        } else {
            str = null;
        }
        pairArr[15] = TuplesKt.to("lvideo_play_action_type", str);
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C09IL.LIZJ(entItemStruct) == EntBannerItemType.LONG_VIDEO) {
            Pair[] pairArr2 = new Pair[12];
            if (this.j.h) {
                str2 = "carousel";
            } else {
                str2 = "change";
            }
            pairArr2[0] = TuplesKt.to("banner_style", str2);
            pairArr2[1] = TuplesKt.to("is_replay", Integer.valueOf(zDl1 ? 1 : 0));
            EntItemStruct entItemStruct3 = this.f11146m;
            if (entItemStruct3 != null && (aweme4 = entItemStruct3.getAweme()) != null) {
                groupIdForMob2 = aweme4.getGroupIdForMob();
            } else {
                groupIdForMob2 = null;
            }
            pairArr2[2] = TuplesKt.to("group_id", groupIdForMob2);
            if (albumInfoStruct != null) {
                numValueOf = Integer.valueOf(albumInfoStruct.groupSource);
            } else {
                numValueOf = null;
            }
            pairArr2[3] = TuplesKt.to("group_source", numValueOf);
            if (episodeInfoStructNew != null) {
                lValueOf = Long.valueOf(episodeInfoStructNew.episodeType);
            } else {
                lValueOf = null;
            }
            pairArr2[4] = TuplesKt.to("episode_type", lValueOf);
            if (albumInfoStruct != null) {
                str3 = albumInfoStruct.albumId;
            } else {
                str3 = null;
            }
            pairArr2[5] = TuplesKt.to("album_id", str3);
            if (albumInfoStruct != null && (list = albumInfoStruct.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                string = num.toString();
            } else {
                string = null;
            }
            pairArr2[6] = TuplesKt.to("album_type", string);
            EntItemStruct entItemStruct4 = this.f11146m;
            if (entItemStruct4 != null && (aweme3 = entItemStruct4.getAweme()) != null) {
                authorUid2 = aweme3.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            pairArr2[7] = TuplesKt.to("author_id", authorUid2);
            if (episodeInfoStructNew != null) {
                str4 = episodeInfoStructNew.episodeId;
            } else {
                str4 = null;
            }
            pairArr2[8] = TuplesKt.to("episode_id", str4);
            if (albumInfoStruct != null) {
                numValueOf2 = Integer.valueOf(albumInfoStruct.label);
            } else {
                numValueOf2 = null;
            }
            pairArr2[9] = TuplesKt.to("payment_type", Integer.valueOf(TrackUtils.LIZJ(numValueOf2)));
            EntItemStruct entItemStruct5 = this.f11146m;
            if (entItemStruct5 != null) {
                aweme2 = entItemStruct5.getAweme();
            } else {
                aweme2 = null;
            }
            if (c1697760uAl.LIZIZ(aweme2)) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            pairArr2[10] = TuplesKt.to("lv_payment_status", str5);
            if (albumInfoStruct != null) {
                entertainmentProductStruct = albumInfoStruct.productInfo;
            } else {
                entertainmentProductStruct = null;
            }
            pairArr2[11] = TuplesKt.to("free_type", C2379609Dz.LIZLLL(entertainmentProductStruct));
            mapMutableMapOf.putAll(MapsKt__MapsKt.mapOf(pairArr2));
        }
        return mapMutableMapOf;
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        if (z) {
            X();
        } else {
            Y();
        }
    }

    public final String s0(EntItemStruct entItemStruct) {
        String aid;
        if (entItemStruct != null) {
            Aweme aweme = entItemStruct.getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                return Integer.valueOf(entItemStruct.hashCode()).toString();
            }
            return aid;
        }
        return "";
    }

    public static boolean o0(BannerVideoPresenterV2 bannerVideoPresenterV2) {
        Aweme aweme;
        EntItemStruct entItemStruct = bannerVideoPresenterV2.f11146m;
        Aweme aweme2 = null;
        if (entItemStruct != null) {
            aweme = entItemStruct.getAweme();
        } else {
            aweme = null;
        }
        if (aweme != null && C1693080u3D.LJIIJ(aweme)) {
            return true;
        }
        if (C1693080u3D.LIZLLL(aweme)) {
            EntItemStruct entItemStruct2 = bannerVideoPresenterV2.f11146m;
            if (entItemStruct2 != null) {
                aweme2 = entItemStruct2.getAweme();
            }
            if (!C1693090u3E.LJIIJ(aweme2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final InterfaceC1685090tqK k0(Boolean bool) {
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        String aid;
        Aweme aweme;
        Aweme aweme2 = null;
        if (!o0(this)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append('_');
        sb.append(this.j.l);
        sb.append('_');
        sb.append(this.i.h);
        String strRelease = StringBuilderCache.release(sb);
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL != null) {
            EntItemStruct entItemStruct = this.f11146m;
            if (entItemStruct != null && (aweme = entItemStruct.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, strRelease);
            if (interfaceC1685090tqKLJI != null) {
                return interfaceC1685090tqKLJI;
            }
        } else {
            interfaceC1685090tqKLJI = null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            EntItemStruct entItemStruct2 = this.f11146m;
            if (entItemStruct2 != null) {
                aweme2 = entItemStruct2.getAweme();
            }
            return n0(aweme2);
        }
        return interfaceC1685090tqKLJI;
    }

    public final InterfaceC1685090tqK n0(Aweme aweme) {
        IPaymentService iPaymentServiceLJIILJJIL;
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL = null;
        if (aweme == null || !o0(this)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append('_');
        sb.append(this.j.l);
        sb.append('_');
        sb.append(this.i.h);
        String strRelease = StringBuilderCache.release(sb);
        C1689230tx0 c1689230tx0 = this.j;
        c1689230tx0.getClass();
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        c1689230tx0.f3648m = strRelease;
        C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme);
        if (c1695330u6qLIZLLL != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
            C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, strRelease);
            c1693280u3X.LIZJ = getQContext().context();
            c1693280u3X.LIZLLL = this.z;
            C778570UZg c778570UZg = C778570UZg.LIZIZ;
            C09HI c09hi = this.i;
            c1693280u3X.LJ = c778570UZg.LIZ(aweme, c09hi.g, c09hi.h, null, null, false);
            interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL.LJIILIIL(c1693280u3X.LIZ());
            if (interfaceC1685090tqKLJIILIIL != null) {
                interfaceC1685090tqKLJIILIIL.LIZLLL(this.y);
            }
        }
        return interfaceC1685090tqKLJIILIIL;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0tx2] */
    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter
    public final void Z(QModel qModel) {
        Aweme aweme;
        Aweme aweme2;
        C09DR player;
        C09DR player2;
        C09DR player3;
        Job job = this.n;
        PaymentStatusMonitorHelper paymentStatusMonitorHelperLJIIL = null;
        Activity activity = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
            player3.LJLZ(this);
        }
        if (!(qModel instanceof C09J1)) {
            return;
        }
        C09J1 c09j1 = (C09J1) qModel;
        this.f11146m = c09j1.getBlockItem();
        c09j1.getLogPbString();
        this.l = 0L;
        this.h.getLifecycle().addObserver(this.u);
        this.j.c.observe(this.h, this.r, false);
        this.j.b.observe(this.h, this.f11147t);
        this.j.k.observe(this.h, this.s);
        this.o = new AbstractC869440Xwx() { // from class: X.0tx2
            @Override // X.AbstractC869440Xwx
            public final Map<String, Object> LIZ() {
                return this.b.m0();
            }

            @Override // X.AbstractC869440Xwx
            public final Boolean LIZIZ() {
                C09DR player4;
                C1689490txQ playInfo;
                InterfaceC1684230tow interfaceC1684230tow2 = this.b.a;
                if (interfaceC1684230tow2 != null && (player4 = interfaceC1684230tow2.getPlayer()) != null && (playInfo = player4.getPlayInfo()) != null) {
                    return Boolean.valueOf(playInfo.isLoop());
                }
                return null;
            }
        };
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
            player2.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.0tx8
                @Override // X.InterfaceC1685070tqI
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZJ() {
                    return true;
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
                    return this.LIZ.m0();
                }
            });
        }
        InterfaceC1684230tow interfaceC1684230tow3 = this.a;
        if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
            C1689250tx2 c1689250tx2 = this.o;
            Intrinsics.checkNotNull(c1689250tx2);
            player.LJLZ(c1689250tx2);
        }
        EntItemStruct entItemStruct = this.f11146m;
        if (entItemStruct != null) {
            aweme = entItemStruct.getAweme();
        } else {
            aweme = null;
        }
        n0(aweme);
        EntItemStruct entItemStruct2 = this.f11146m;
        if (entItemStruct2 != null && (aweme2 = entItemStruct2.getAweme()) != null) {
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme2);
                String str = this.j.f3648m;
                C778570UZg c778570UZg = C778570UZg.LIZIZ;
                C09HI c09hi = this.i;
                Map mapLIZ = c778570UZg.LIZ(aweme2, c09hi.g, c09hi.h, null, null, false);
                Context context = getQContext().context();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
                paymentStatusMonitorHelperLJIIL = iPaymentServiceLJIILJJIL.LJIIL(activity, c1695330u6qLIZLLL, str, mapLIZ);
            }
            this.x = paymentStatusMonitorHelperLJIIL;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r0(java.lang.Boolean r26) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerVideoPresenterV2.r0(java.lang.Boolean):void");
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        DPlayerState playerState;
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState != DPlayerState.STATE_PLAYING) {
            return;
        }
        this.l = j;
        InterfaceC1685090tqK interfaceC1685090tqKK0 = k0(Boolean.TRUE);
        if (interfaceC1685090tqKK0 != null) {
            interfaceC1685090tqKK0.LJIIIZ(j / j2, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0twz] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0tx4] */
    public BannerVideoPresenterV2(Fragment fragment, C09HI trackVM, C1689230tx0 bannerVM, LVTPlayerViewModel playerVM) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(trackVM, "trackVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        this.h = fragment;
        this.i = trackVM;
        this.j = bannerVM;
        this.k = playerVM;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BannerVideoPresenterV2_<init>_mainHandler");
        this.p = transmitHandler;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 522));
        this.r = new AObjectS144S0100000_4(this, 211);
        this.s = new AObjectS170S0100000_33(this, 268);
        this.f11147t = new AObjectS144S0100000_4(this, 210);
        this.u = new C09KI(this);
        this.v = -1.0f;
        this.y = new C1CZ5() { // from class: X.0twz
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                Intrinsics.checkNotNullParameter(params, "params");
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
                this.a.j.p.setValue(Boolean.TRUE);
                C09DT c09dt = (C09DT) this.a.q.getValue();
                if (c09dt != null) {
                    c09dt.j = false;
                }
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
                EntItemStruct entItemStruct = this.a.f11146m;
                if (entItemStruct != null && (aweme = entItemStruct.getAweme()) != null) {
                    C1693430u3m.LIZIZ.LIZIZ(aweme, paymentData);
                }
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.j.o.setValue(Long.valueOf(params.LIZ));
                C09DT c09dt = (C09DT) this.a.q.getValue();
                if (c09dt != null) {
                    c09dt.j = false;
                }
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.j.n.setValue(Long.valueOf(params.LIZ));
                C09DT c09dt = (C09DT) this.a.q.getValue();
                if (c09dt != null) {
                    c09dt.j = false;
                }
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                BannerVideoPresenterV2 bannerVideoPresenterV2;
                Bitmap bitmap;
                Intrinsics.checkNotNullParameter(params, "params");
                if (this.a.v >= 0.0f && Math.abs(r1 - params.LIZJ) <= 0.001d && (bitmap = (bannerVideoPresenterV2 = this.a).w) != null) {
                    bannerVideoPresenterV2.j.r.setValue(new Pair<>(params, bitmap));
                } else {
                    BannerVideoPresenterV2 bannerVideoPresenterV22 = this.a;
                    bannerVideoPresenterV22.v = params.LIZJ;
                    bannerVideoPresenterV22.p.post(new BannerVideoPresenterV2$tryShowBlurView$1(bannerVideoPresenterV22, params, 2));
                }
                C09DT c09dt = (C09DT) this.a.q.getValue();
                if (c09dt != null) {
                    c09dt.j = true;
                }
            }
        };
        this.z = new C1CZH() { // from class: X.0tx4
            @Override // X.C1CZH
            public final void pause() {
                this.a.stopPlay();
            }

            @Override // X.C1CZH
            public final void play() {
                MutableLiveData<Boolean> mutableLiveData = this.a.k.e;
                if (mutableLiveData == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    this.a.r0(Boolean.TRUE);
                }
            }
        };
    }
}
