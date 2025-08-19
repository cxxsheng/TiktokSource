package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.playbox;

import X.C0LOC;
import X.C0XNL;
import X.C0Y11;
import X.C0Y12;
import X.C0Y13;
import X.C0Y14;
import X.C0Y16;
import X.C0Y1C;
import X.C0Y1L;
import X.C0Y3G;
import X.C0YVD;
import X.C0YWY;
import X.C0Z1W;
import X.C1299460joL;
import X.C13S7;
import X.C16EO;
import X.C2266291DgO;
import X.C860410XiO;
import X.C868640Xvf;
import X.C868690Xvk;
import X.InterfaceC868510XvS;
import X.InterfaceC872300Y3t;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import defpackage.v2;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchVideoPlayBox extends KeepSurfaceTextureView implements WeakHandler.IHandler, C0Y3G {
    public SearchVideoPlayBox g;
    public C0Y13 h;
    public C0YWY i;
    public final PlayStatusHelper j;
    public IPlayerManager k;
    public C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public WeakHandler f9456m;
    public Aweme n;
    public InterfaceC868510XvS o;
    public boolean p;
    public String q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f9457t;
    public final int[] u;
    public InterfaceC872300Y3t v;
    public boolean w;
    public boolean x;
    public String y;

    public String getContentSource() {
        return null;
    }

    public String getEventType() {
        return "general_search";
    }

    public String getFrom() {
        return "from_search_mix";
    }

    public String getUserId() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public OnUIPlayListener getWrapperedListener() {
        return null;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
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
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrameFromResume(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    public void setEventType(String str) {
    }

    public void setFollowPageType(String str) {
    }

    public void setPageType(int i) {
    }

    public Aweme getAweme() {
        return this.n;
    }

    public String getPreviousPage() {
        return this.s;
    }

    public String getTabName() {
        return this.y;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w = true;
        if (this.n == null) {
            return;
        }
        getShareInfo();
    }

    public final void LJIIL() {
        C0Y13 c0y13 = this.h;
        if (c0y13 != null) {
            C0Y12 c0y12 = (C0Y12) c0y13;
            c0y12.LIZ.p2();
            c0y12.LIZ.b.setVisibility(0);
        }
    }

    public boolean getEnterDetail() {
        if (getContext() instanceof FragmentActivity) {
            return C860410XiO.Yk1((FragmentActivity) getContext(), getEventType()).a;
        }
        return false;
    }

    public final void LJII() {
        if (this.n == null) {
            return;
        }
        IPlayerManager iPlayerManager = this.k;
        if (iPlayerManager != null && iPlayerManager.LJJII() != null && !TextUtils.equals(this.q, this.k.LJJII().getSourceId())) {
            return;
        }
        QmiHandler.removeMessages2(this.f9456m, 16);
        if (this.x || this.v.isActive()) {
            this.i.LJIIIIZZ();
        }
    }

    public Rect getLocation() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.g, this.u);
        Rect rect = this.f9457t;
        int[] iArr = this.u;
        int i = iArr[0];
        rect.set(i, iArr[1], this.g.getWidth() + i, this.u[1] + this.g.getHeight());
        return this.f9457t;
    }

    public IPlayerManager getPlayer() {
        IPlayerManager iPlayerManager;
        if (this.k == null) {
            p shareInfo = getShareInfo();
            if (shareInfo != null && (iPlayerManager = shareInfo.LJI) != null) {
                this.k = iPlayerManager;
            } else {
                if (C0Y14.LIZ == null) {
                    int i = C0YVD.LIZJ;
                    C0Y14.LIZ = C0LOC.LIZ.LIZ();
                }
                this.k = C0Y14.LIZ;
            }
        }
        return this.k;
    }

    public final void LJIIJJI() {
        Intent intent;
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJFF(getEventType(), getTabName(), getContentSource(), getPreviousPage());
            if ((getContext() instanceof Activity) && (intent = ((Activity) getContext()).getIntent()) != null && intent.getBooleanExtra("from_notification", false)) {
                String stringExtra = intent.getStringExtra("rule_id");
                if (!TextUtils.isEmpty(stringExtra)) {
                    VideoPlayEvent videoPlayEvent = new VideoPlayEvent(0);
                    videoPlayEvent.LJLJJLL = stringExtra;
                    videoPlayEvent.post();
                }
            }
        }
    }

    public p getShareInfo() {
        if (this.n == null) {
            return null;
        }
        p pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ(this.v.getIdentifier(), this.n.getAid()));
        if (pVarLIZJ == null) {
            String strLIZ = p.LIZ(this.v.getIdentifier(), this.n.getAid());
            if (this.x) {
                Aweme aweme = this.n;
                if (aweme == null) {
                    return null;
                }
                p pVar = new p(aweme, new C0Y1C(1), strLIZ);
                q.a.LIZ.LIZLLL(pVar, strLIZ);
                return pVar;
            }
            p pVar2 = new p(this.n, new C0Y1C(256), strLIZ);
            q.a.LIZ.LIZLLL(pVar2, strLIZ);
            return pVar2;
        }
        return pVarLIZJ;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
    public final void onDetachedFromWindow() {
        Aweme aweme;
        super.onDetachedFromWindow();
        this.w = false;
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJIIJ(getEventType());
        }
        if (this.n == null) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.f9456m, null);
        QmiHandler.removeMessages2(this.f9456m, 16);
        LJII();
        if (this.k != null && (aweme = this.n) != null) {
            C13S7.LJ(aweme);
        }
        if (this.x) {
            LJIIL();
            if (this.k != null) {
                this.i.LIZJ();
                this.i.LJIILJJIL(null);
                this.k = null;
            }
        }
    }

    public void setItemViewInteractListener(InterfaceC868510XvS interfaceC868510XvS) {
        this.o = interfaceC868510XvS;
    }

    public void setListMode(boolean z) {
        this.x = z;
    }

    public void setMute(boolean z) {
        this.p = z;
    }

    public void setPlayVideoObserver(C0Y11 c0y11) {
        this.l = c0y11;
    }

    public void setPreviousPage(String str) {
        this.s = str;
    }

    public void setTabName(String str) {
        this.y = str;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        if (!LJFF(str)) {
        }
    }

    @Subscribe
    public void onFollowFeedDetailEvent(C868690Xvk c868690Xvk) {
        if (getContext() == null) {
        } else {
            throw null;
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        if (!LJFF(mediaError.sourceId)) {
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        if (!LJFF(str)) {
            return;
        }
        this.j.LIZ = 1;
        this.q = str;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
    }

    public final boolean LJFF(String str) {
        Aweme aweme = this.n;
        if (aweme != null && TextUtils.equals(str, aweme.getAid())) {
            return true;
        }
        return false;
    }

    public void setEnterDetail(boolean z) {
        if (getContext() instanceof FragmentActivity) {
            C860410XiO.Yk1((FragmentActivity) getContext(), getEventType()).a = z;
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!LJFF(str)) {
            return;
        }
        FollowStatisticsServiceImpl.LJJI().LJIJJLI(this.n, getTabName(), getContentSource(), getEventType());
        C16EO.LJJIFFI(this.n);
        EventBusWrapper.post(new C868640Xvf());
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        int awemeType;
        if (!LJFF(playerEvent.LIZ)) {
            return;
        }
        this.j.LIZ = 2;
        Aweme aweme = this.n;
        String str = playerEvent.LIZ;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 0;
        }
        C2266291DgO.LIZIZ(str, 9, awemeType, this.n);
        EventBusWrapper.post(new C0Y16(this.n));
        SearchVideoPlayBox searchVideoPlayBox = this.g;
        if (searchVideoPlayBox != null) {
            searchVideoPlayBox.setKeepScreenOn(true);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.pla55.SearchVideoPlayBox", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_playbox_SearchVideoPlayBox_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        p shareInfo;
        if (!LJFF(str)) {
            return;
        }
        PlayStatusHelper playStatusHelper = this.j;
        if (playStatusHelper.LIZ != 3) {
            playStatusHelper.LIZ = 3;
        }
        p shareInfo2 = getShareInfo();
        if ((shareInfo2 == null || !shareInfo2.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) && (shareInfo = getShareInfo()) != null && this.k != null) {
            shareInfo.LJIIIZ(getEventType(), getTabName(), getContentSource());
        }
        if (this.r) {
            LJIIL();
        } else {
            this.r = true;
        }
        SearchVideoPlayBox searchVideoPlayBox = this.g;
        if (searchVideoPlayBox != null) {
            searchVideoPlayBox.setKeepScreenOn(false);
        }
        C0Y11 c0y11 = this.l;
        if (c0y11 != null) {
            c0y11.jb();
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        String id = playerFirstFrameEvent.getId();
        if (!LJFF(id)) {
            return;
        }
        C0Z1W.LIZ().setVideoId(id);
        C0Y13 c0y13 = this.h;
        if (c0y13 != null) {
            ((C0Y12) c0y13).LIZ.b.setVisibility(8);
        }
        LJIIJJI();
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJII();
        }
        if (TextUtils.equals(getEventType(), "homepage_follow") && (getContext() instanceof FragmentActivity)) {
            C1299460joL.Zk1((FragmentActivity) getContext()).al1();
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (!LJFF(str)) {
            return;
        }
        C0Y13 c0y13 = this.h;
        if (c0y13 != null) {
            ((C0Y12) c0y13).LIZ.b.setVisibility(8);
        }
        this.j.LIZ = 2;
        this.i.LJI();
        this.i.LIZLLL();
        LJIIJJI();
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJII();
        }
        SearchVideoPlayBox searchVideoPlayBox = this.g;
        if (searchVideoPlayBox != null) {
            searchVideoPlayBox.setKeepScreenOn(true);
        }
        this.q = str;
        C0Y11 c0y11 = this.l;
        if (c0y11 != null) {
            c0y11.IU(this.n);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Aweme aweme;
        if (message.what == 16) {
            Aweme aweme2 = (Aweme) message.obj;
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            if (!this.w || aweme2 == null || (aweme = this.n) == null || !TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
                return;
            }
            p shareInfo = getShareInfo();
            if (shareInfo != null) {
                shareInfo.LJ();
                if (shareInfo.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
                    return;
                }
                if (shareInfo.LIZIZ == 3) {
                    C0Y1L.LIZIZ().getClass();
                }
                if (C0Y1L.LIZIZ().LJ) {
                    C0Y1L.LIZIZ().LJ = false;
                }
            } else {
                this.j.LIZ = 4;
            }
            this.i.LJIILJJIL(getPlayer());
            this.i.LJIIJ();
            if (this.p) {
                this.i.LJII();
            } else {
                this.i.LJIILL();
            }
            C0Y11 c0y11 = this.l;
            if (c0y11 == null) {
                return;
            }
            c0y11.IU(this.n);
        }
    }

    public SearchVideoPlayBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new PlayStatusHelper();
        this.r = true;
        this.f9457t = new Rect();
        this.u = new int[2];
        this.x = true;
    }
}
