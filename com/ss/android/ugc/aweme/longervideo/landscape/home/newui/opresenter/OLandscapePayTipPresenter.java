package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C09DR;
import X.C1012303qo;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1695730u7U;
import X.C1972707hK;
import X.C869240Xwd;
import X.C882420Ycn;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import X.RunnableC2378309Dm;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.exp.PayTipPrefixShowDuration;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapePayTipPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.ab.RelatedPaymentNewUIExp;
import com.ss.android.ugc.aweme.mob.LVideoTipShowEvent;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.PayInfo;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class OLandscapePayTipPresenter extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public DuxTextView v;
    public int w;
    public final C869240Xwd x;
    public final RunnableC2378309Dm y;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C09DR player;
        super.onUnBind();
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(this.x);
        }
    }

    public final CharSequence LLLIILIL() {
        Aweme aweme;
        String string;
        String string2;
        boolean z;
        Aweme aweme2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Aweme aweme3;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew;
        PayInfo payInfo;
        LandscapeFeedItem landscapeFeedItem = this.u;
        Aweme aweme4 = null;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        float fLIZ = C1695730u7U.LIZ(aweme);
        IRelatedVideoService iRelatedVideoService = IRelatedVideoService.Companion.get();
        if (this.w != 1) {
            string = "";
        } else {
            this.w = 2;
            Context context = getQContext().context();
            Object[] objArr = new Object[1];
            LandscapeFeedItem landscapeFeedItem2 = this.u;
            if (landscapeFeedItem2 != null) {
                aweme4 = landscapeFeedItem2.getAweme();
            }
            objArr[0] = Integer.valueOf((C1695730u7U.LJJJ(aweme4) / 1000) / 60);
            string = context.getString(R.string.__res_0x7f11556f, objArr);
            Intrinsics.checkNotNull(string);
        }
        LandscapeFeedItem landscapeFeedItem3 = this.u;
        if (landscapeFeedItem3 == null || (aweme3 = landscapeFeedItem3.getAweme()) == null || (lVideoBriefStruct2 = aweme3.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) == null || (payInfo = episodeInfoStructNew.payInfo) == null || (string2 = payInfo.bottomText) == null) {
            string2 = "";
        }
        if (string2.length() <= 0) {
            if (fLIZ == 0.0f) {
                string2 = getQContext().context().getString(R.string.__res_0x7f11556e);
                Intrinsics.checkNotNull(string2);
            } else {
                LandscapeFeedItem landscapeFeedItem4 = this.u;
                if (landscapeFeedItem4 != null && (aweme2 = landscapeFeedItem4.getAweme()) != null && (lVideoBriefStruct = aweme2.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.seqsCount > 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Context context2 = getQContext().context();
                    String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZ)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    string2 = context2.getString(R.string.__res_0x7f11556c, str);
                    Intrinsics.checkNotNull(string2);
                } else {
                    Context context3 = getQContext().context();
                    String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZ)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    string2 = context3.getString(R.string.__res_0x7f11556d, str2);
                    Intrinsics.checkNotNull(string2);
                }
            }
        }
        CharSequence charSequenceLJJIJIIJI = iRelatedVideoService.LJJIJIIJI(string, string2, new OLandscapePayTipPresenter$getTipText$1$1(this));
        if (charSequenceLJJIJIIJI == null) {
            return "";
        }
        return charSequenceLJJIJIIJI;
    }

    public final void LLLILZ() {
        Integer numValueOf;
        String groupIdForMob;
        String authorUid;
        String strLJIIZILJ;
        String strLJIJJLI;
        Aweme aweme;
        String requestId;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        Aweme aweme6;
        Aweme aweme7;
        if (!Intrinsics.areEqual(LLJZIJLIL().P.getValue(), Boolean.TRUE)) {
            if (this.w == 1) {
                LVideoTipShowEvent lVideoTipShowEvent = new LVideoTipShowEvent();
                lVideoTipShowEvent.LJJI(LLJZ().g1);
                lVideoTipShowEvent.LJJIJ();
                lVideoTipShowEvent.LJJIJIIJIL(LLJZ().u1);
                LandscapeFeedItem landscapeFeedItem = this.u;
                Aweme aweme8 = null;
                if (landscapeFeedItem != null && (aweme7 = landscapeFeedItem.getAweme()) != null) {
                    numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme7));
                } else {
                    numValueOf = null;
                }
                lVideoTipShowEvent.LJJIII(numValueOf);
                LandscapeFeedItem landscapeFeedItem2 = this.u;
                if (landscapeFeedItem2 != null && (aweme6 = landscapeFeedItem2.getAweme()) != null) {
                    groupIdForMob = aweme6.getGroupIdForMob();
                } else {
                    groupIdForMob = null;
                }
                lVideoTipShowEvent.LJJII(groupIdForMob);
                LandscapeFeedItem landscapeFeedItem3 = this.u;
                if (landscapeFeedItem3 != null && (aweme5 = landscapeFeedItem3.getAweme()) != null) {
                    authorUid = aweme5.getAuthorUid();
                } else {
                    authorUid = null;
                }
                lVideoTipShowEvent.LJJ(authorUid);
                LandscapeFeedItem landscapeFeedItem4 = this.u;
                if (landscapeFeedItem4 != null && (aweme4 = landscapeFeedItem4.getAweme()) != null) {
                    strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme4);
                } else {
                    strLJIIZILJ = null;
                }
                lVideoTipShowEvent.LJIJJLI(strLJIIZILJ);
                LandscapeFeedItem landscapeFeedItem5 = this.u;
                if (landscapeFeedItem5 != null && (aweme3 = landscapeFeedItem5.getAweme()) != null) {
                    strLJIJJLI = C1695730u7U.LJIJJLI(aweme3);
                } else {
                    strLJIJJLI = null;
                }
                lVideoTipShowEvent.LJJIFFI(strLJIJJLI);
                LandscapeFeedItem landscapeFeedItem6 = this.u;
                if (landscapeFeedItem6 != null) {
                    aweme = landscapeFeedItem6.getAweme();
                } else {
                    aweme = null;
                }
                lVideoTipShowEvent.LJJIJIIJI(C1695730u7U.LJJIJLIJ(aweme));
                lVideoTipShowEvent.LJJIIJ("trail_toast");
                lVideoTipShowEvent.LJJIIZI(AccountProxyService.userService().isLogin());
                lVideoTipShowEvent.LJJIIJZLJL();
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                LandscapeFeedItem landscapeFeedItem7 = this.u;
                if (landscapeFeedItem7 != null && (aweme2 = landscapeFeedItem7.getAweme()) != null) {
                    requestId = aweme2.getRequestId();
                } else {
                    requestId = null;
                }
                lVideoTipShowEvent.LJJIIZ(c882420Ycn.LIZIZ(requestId));
                LandscapeFeedItem landscapeFeedItem8 = this.u;
                if (landscapeFeedItem8 != null) {
                    aweme8 = landscapeFeedItem8.getAweme();
                }
                if (C1695730u7U.LJJIII(aweme8)) {
                    lVideoTipShowEvent.LJIL("highlight_id", C1695730u7U.LJIIIIZZ(aweme8));
                    lVideoTipShowEvent.LJIL("highlight_item_id", C1695730u7U.LJIIIZ(aweme8));
                }
                lVideoTipShowEvent.post();
            }
            LLLIL(LLLIILIL());
            ThreadUtils.LIZJ(((Number) PayTipPrefixShowDuration.LIZ.getValue()).longValue(), this.y);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        if (z) {
            this.w = 1;
        } else {
            ThreadUtils.LIZ(this.y);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Xwd] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.09Dm] */
    public OLandscapePayTipPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = 1;
        this.x = new InterfaceC1689750txq() { // from class: X.0Xwd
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
            public final void onResume() {
                this.a.LLLILZ();
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
                this.a.LLLILZ();
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }
        };
        this.y = new Runnable() { // from class: X.09Dm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual(this.a.LLJZIJLIL().P.getValue(), Boolean.TRUE)) {
                    OLandscapePayTipPresenter oLandscapePayTipPresenter = this.a;
                    oLandscapePayTipPresenter.LLLIL(oLandscapePayTipPresenter.LLLIILIL());
                }
            }
        };
    }

    public final void LLLIL(CharSequence charSequence) {
        Boolean value = LLJZIJLIL().p2.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) || charSequence.length() == 0) {
            return;
        }
        if (Intrinsics.areEqual(LLJZIJLIL().L.getValue(), bool)) {
            LLJZIJLIL().f1298J.setValue(2);
        }
        DuxTextView duxTextView = this.v;
        if (duxTextView != null) {
            ViewExtensionsKt.LJIIJJI(duxTextView, true);
        }
        DuxTextView duxTextView2 = this.v;
        if (duxTextView2 != null) {
            duxTextView2.setText(charSequence);
        }
        LLJZIJLIL().M.postValue(5);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        Aweme aweme2;
        DuxTextView duxTextView;
        C09DR player;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme aweme3 = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            getQuery().gone();
            if (LLJZ().b2) {
                return;
            }
            Lazy lazy = RelatedPaymentNewUIExp.LIZ;
            LandscapeFeedItem landscapeFeedItem2 = this.u;
            if (landscapeFeedItem2 != null) {
                aweme = landscapeFeedItem2.getAweme();
            } else {
                aweme = null;
            }
            if (!RelatedPaymentNewUIExp.LIZ(aweme)) {
                return;
            }
            LandscapeFeedItem landscapeFeedItem3 = this.u;
            if (landscapeFeedItem3 != null) {
                aweme2 = landscapeFeedItem3.getAweme();
            } else {
                aweme2 = null;
            }
            if (!C1693090u3E.LJIIJ(aweme2)) {
                LandscapeFeedItem landscapeFeedItem4 = this.u;
                if (landscapeFeedItem4 != null) {
                    aweme3 = landscapeFeedItem4.getAweme();
                }
                if (C1693080u3D.LIZLLL(aweme3) && (view instanceof DuxTextView) && (duxTextView = (DuxTextView) view) != null) {
                    this.v = duxTextView;
                    TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.03qn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup.LayoutParams layoutParams = this.a.getView().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getView(), marginLayoutParams);
                        }
                    });
                    LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C1012303qo(new ALambdaS888S0100000_4(this, 345)));
                    InterfaceC1684230tow interfaceC1684230tow = this.h;
                    if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                        player.LJLZ(this.x);
                    }
                    LLJZIJLIL().M.observe(getQContext().lifecycleOwner(), new C1012303qo(new ALambdaS888S0100000_4(this, 344)));
                }
            }
        }
    }
}
