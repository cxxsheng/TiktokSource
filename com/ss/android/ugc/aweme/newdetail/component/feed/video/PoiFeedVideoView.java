package com.ss.android.ugc.aweme.newdetail.component.feed.video;

import X.C041T;
import X.C0LOC;
import X.C0XNL;
import X.C0Y1C;
import X.C0Y1L;
import X.C0YC6;
import X.C0YVD;
import X.C0YWY;
import X.C0Z1W;
import X.C13S7;
import X.C1683800toF;
import X.C16EO;
import X.C1914620zoX;
import X.C1975207hj;
import X.C21629519e6;
import X.C868640Xvf;
import X.InterfaceC20176913qO;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class PoiFeedVideoView extends FrameLayout implements OnUIPlayListener, View.OnAttachStateChangeListener {
    public CommonHorizonView A;
    public int B;
    public Aweme a;
    public Map<String, String> b;
    public boolean c;
    public boolean d;
    public String e;
    public Function1<? super Aweme, Unit> f;
    public Function1<? super Aweme, Unit> g;
    public Function3<? super View, ? super Integer, ? super Integer, Unit> h;
    public Function3<? super View, ? super Integer, ? super Integer, Unit> i;
    public Function5<? super TextureView, ? super Integer, ? super Integer, ? super Float, ? super Integer, Unit> j;
    public Function0<Unit> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final KeepSurfaceTextureView f11437m;
    public final FrameLayout n;
    public final ImageView o;
    public final RemoteImageView p;
    public final ViewGroup q;
    public final ImageView r;
    public final RotateAnimation s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f11438t;
    public final ImageView u;
    public boolean v;
    public C0YWY w;
    public IPlayerManager x;
    public final PlayStatusHelper y;
    public boolean z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiFeedVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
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
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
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

    public final Aweme getAweme() {
        return this.a;
    }

    public final Function1<Aweme, Unit> getClickAwemeListener() {
        return this.f;
    }

    public final boolean getHasRecordPlayTimeEvent() {
        return this.z;
    }

    public final String getIdentifier() {
        return this.e;
    }

    public final Function0<Unit> getOnCoverFinalSet() {
        return this.k;
    }

    public final Function1<Aweme, Unit> getOnPlayVideo() {
        return this.g;
    }

    public final boolean getShowImgIcon() {
        return this.l;
    }

    public final int getUgcSceneType() {
        return this.B;
    }

    public final Function3<View, Integer, Integer, Unit> getUpdateCoverLayoutParams() {
        return this.i;
    }

    public final Function3<View, Integer, Integer, Unit> getUpdateLayoutParams() {
        return this.h;
    }

    public final Function5<TextureView, Integer, Integer, Float, Integer, Unit> getUpdateTextureViewSize() {
        return this.j;
    }

    public final Map<String, String> getVideoPlayMobParams() {
        return this.b;
    }

    private final IPlayerManager getPlayer() {
        IPlayerManager iPlayerManagerLIZ;
        if (this.x == null) {
            p shareInfo = getShareInfo();
            if (shareInfo == null || (iPlayerManagerLIZ = shareInfo.LJI) == null) {
                int i = C0YVD.LIZJ;
                iPlayerManagerLIZ = C0LOC.LIZ.LIZ();
            }
            this.x = iPlayerManagerLIZ;
        }
        return this.x;
    }

    public final void LJI() {
        p shareInfo;
        LJII();
        if (this.a != null && (shareInfo = getShareInfo()) != null) {
            shareInfo.LIZIZ = 0;
        }
    }

    public void LJII() {
        int i;
        if (this.a == null) {
            return;
        }
        C0YWY c0ywy = this.w;
        if (c0ywy != null) {
            c0ywy.LJIIIIZZ();
        }
        CommonHorizonView commonHorizonView = this.A;
        if (commonHorizonView != null) {
            Aweme aweme = this.a;
            if (aweme != null) {
                i = aweme.photosCurPos;
            } else {
                i = 0;
            }
            commonHorizonView.setCurrentPosition(i, false, 0L);
            commonHorizonView.pauseLoop();
        }
        LJIILLIIL();
    }

    public final boolean LJIIJJI() {
        int i;
        C0YWY c0ywy = this.w;
        if (c0ywy != null) {
            c0ywy.LJIILJJIL(getPlayer());
        }
        C0YWY c0ywy2 = this.w;
        if (c0ywy2 != null) {
            c0ywy2.LJIIJ();
        }
        CommonHorizonView commonHorizonView = this.A;
        if (commonHorizonView != null) {
            Aweme aweme = this.a;
            if (aweme != null) {
                i = aweme.photosCurPos;
            } else {
                i = 0;
            }
            commonHorizonView.setCurrentPosition(i, false, 0L, false, false);
            IPlayController.DefaultImpls.startLoop$default(commonHorizonView, false, 1, null);
        }
        return true;
    }

    public final void LJIILIIL() {
        Aweme aweme;
        Video video;
        UrlModel originCover;
        this.p.setVisibility(0);
        Aweme aweme2 = this.a;
        if (aweme2 == null || aweme2.getVideo() == null || (aweme = this.a) == null || (video = aweme.getVideo()) == null || (originCover = video.getOriginCover()) == null) {
            return;
        }
        RemoteImageView remoteImageView = this.p;
        FrescoHelper.LJ(remoteImageView, originCover, remoteImageView.getWidth(), this.p.getHeight(), null, new ControllerListener<ImageInfo>() { // from class: X.13zP
            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                Function0<Unit> onCoverFinalSet = this.LIZ.getOnCoverFinalSet();
                if (onCoverFinalSet != null) {
                    onCoverFinalSet.invoke();
                }
            }
        });
    }

    public final void LJIILLIIL() {
        String aid;
        if (this.y.LIZ == 3) {
            return;
        }
        if (this.a != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showPausedUI: aid=");
            Aweme aweme = this.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            StringBuilderCache.release(sb);
        }
        LJJLJLI(1);
        this.y.LIZ = 3;
    }

    public final void LJIIZILJ() {
        p shareInfo = getShareInfo();
        if (shareInfo != null && this.x != null) {
            shareInfo.LJIIIZ("", null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Stop Calc. Follow. ShareInfo{");
            sb.append(shareInfo.hashCode());
            sb.append("}; hasRecord = true");
            StringBuilderCache.release(sb);
        }
        this.z = true;
    }

    public final p getShareInfo() {
        Aweme aweme = this.a;
        if (aweme != null) {
            p pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ(this.e, aweme.getAid()));
            if (pVarLIZJ != null) {
                return pVarLIZJ;
            }
        }
        Aweme aweme2 = this.a;
        if (aweme2 == null) {
            return null;
        }
        String str = this.e;
        Intrinsics.checkNotNull(aweme2);
        String strLIZ = p.LIZ(str, aweme2.getAid());
        Aweme aweme3 = this.a;
        Intrinsics.checkNotNull(aweme3);
        p pVar = new p(aweme3, new C0Y1C(1), strLIZ);
        q.a.LIZ.LIZLLL(pVar, strLIZ);
        return pVar;
    }

    public final void LIZIZ() {
        long j;
        if (this.a == null) {
            return;
        }
        FollowStatisticsServiceImpl.LJJI().LJIJJ(this.a, "");
        C0Y1L.LIZIZ().LIZLLL(getPlayer());
        p shareInfo = getShareInfo();
        C0Y1L c0y1lLIZIZ = C0Y1L.LIZIZ();
        if (shareInfo != null) {
            j = shareInfo.LIZLLL;
        } else {
            j = 0;
        }
        c0y1lLIZIZ.LIZJ = j;
        if (shareInfo != null) {
            shareInfo.LJI = null;
            C0YWY c0ywy = this.w;
            if (c0ywy != null) {
                c0ywy.LIZJ();
            }
            C0YWY c0ywy2 = this.w;
            if (c0ywy2 != null) {
                c0ywy2.LJIILJJIL(null);
            }
            this.x = null;
        }
        Function1<? super Aweme, Unit> function1 = this.f;
        if (function1 != null) {
            function1.invoke(this.a);
        }
    }

    public final void LJIIL() {
        Intent intent;
        String aid;
        String authorUid;
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            if (!shareInfo.LJ) {
                shareInfo.LJ = true;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", "poi_page");
                Aweme aweme = this.a;
                String str = "";
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                linkedHashMap.put("group_id", aid);
                Aweme aweme2 = this.a;
                if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                    str = authorUid;
                }
                linkedHashMap.put("author_id", str);
                linkedHashMap.put("enter_method", "auto");
                Map<String, String> map = this.b;
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                VideoPlayEvent videoPlayEvent = new VideoPlayEvent();
                videoPlayEvent.appendExtraParams(linkedHashMap);
                videoPlayEvent.post();
            }
            Context context = getContext();
            if ((context instanceof Activity) && (intent = ((Activity) context).getIntent()) != null && intent.getBooleanExtra("from_notification", false)) {
                String stringExtra = intent.getStringExtra("rule_id");
                if (C041T.LIZ(stringExtra)) {
                    VideoPlayEvent videoPlayEvent2 = new VideoPlayEvent(0);
                    videoPlayEvent2.LJLJJLL = stringExtra;
                    videoPlayEvent2.post();
                }
            }
        }
        this.z = false;
    }

    public final void setAweme(Aweme aweme) {
        this.a = aweme;
    }

    public final void setClickAwemeListener(Function1<? super Aweme, Unit> function1) {
        this.f = function1;
    }

    public final void setHasRecordPlayTimeEvent(boolean z) {
        this.z = z;
    }

    public final void setNeedMuted(boolean z) {
        this.c = z;
    }

    public final void setNeedShowStatusIcon(boolean z) {
        this.d = z;
    }

    public final void setOnCoverFinalSet(Function0<Unit> function0) {
        this.k = function0;
    }

    public final void setOnPlayVideo(Function1<? super Aweme, Unit> function1) {
        this.g = function1;
    }

    public final void setShowImgIcon(boolean z) {
        this.l = z;
    }

    public final void setUgcSceneType(int i) {
        this.B = i;
    }

    public final void setUpdateCoverLayoutParams(Function3<? super View, ? super Integer, ? super Integer, Unit> function3) {
        this.i = function3;
    }

    public final void setUpdateLayoutParams(Function3<? super View, ? super Integer, ? super Integer, Unit> function3) {
        this.h = function3;
    }

    public final void setUpdateTextureViewSize(Function5<? super TextureView, ? super Integer, ? super Integer, ? super Float, ? super Integer, Unit> function5) {
        this.j = function5;
    }

    public final void setVideoPlayMobParams(Map<String, String> map) {
        this.b = map;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        LJ(str);
    }

    public final void setIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.v = true;
        getShareInfo();
    }

    public final boolean LJ(String str) {
        Aweme aweme = this.a;
        if (aweme != null) {
            if (str == null) {
                str = "";
            }
            if (Intrinsics.areEqual(str, aweme.getAid())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJFF(Aweme aweme) {
        if (this.c || (aweme != null && C1683800toF.LIZ(aweme))) {
            C0YWY c0ywy = this.w;
            if (c0ywy != null) {
                c0ywy.LJII();
                return;
            }
            return;
        }
        C0YWY c0ywy2 = this.w;
        if (c0ywy2 == null) {
            return;
        }
        c0ywy2.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        String str;
        if (mediaError != null) {
            str = mediaError.sourceId;
        } else {
            str = null;
        }
        if (!LJ(str)) {
            return;
        }
        LJJLJLI(1);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        if (!LJ(str)) {
            return;
        }
        LJJLJLI(2);
        this.y.LIZ = 1;
    }

    public final void LJIILJJIL(boolean z) {
        if (z) {
            ImageView imageView = this.r;
            if (imageView != null && imageView.getVisibility() != 0) {
                ImageView imageView2 = this.r;
                if (imageView2 != null) {
                    imageView2.startAnimation(this.s);
                }
                ImageView imageView3 = this.r;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView4 = this.r;
        if (imageView4 == null || imageView4.getVisibility() == 8) {
            return;
        }
        ImageView imageView5 = this.r;
        if (imageView5 != null) {
            imageView5.clearAnimation();
        }
        ImageView imageView6 = this.r;
        if (imageView6 == null) {
            return;
        }
        imageView6.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        int i;
        String aid;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        LJJLJLI(i);
        if (this.a != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBuffering: sourceId=");
            Aweme aweme = this.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", start=");
            sb.append(z);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPausePlay(String str) {
        if (!LJ(str)) {
            return;
        }
        LJIILLIIL();
        p shareInfo = getShareInfo();
        if ((shareInfo != null && shareInfo.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) || C1975207hj.LIZ(this.a)) {
            return;
        }
        LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!LJ(str)) {
            return;
        }
        FollowStatisticsServiceImpl.LJJI().LJIJJLI(this.a, null, null, "");
        C16EO.LJJIFFI(this.a);
        EventBusWrapper.post(new C868640Xvf());
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        String id;
        if (playerFirstFrameEvent != null) {
            id = playerFirstFrameEvent.getId();
        } else {
            id = null;
        }
        if (!LJ(id)) {
            return;
        }
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJ = false;
        }
        C0Z1W.LIZ().setVideoId(id);
        this.p.setVisibility(8);
        LJIIL();
        p shareInfo2 = getShareInfo();
        if (shareInfo2 != null) {
            shareInfo2.LJII();
        }
        C0YC6.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (!LJ(str)) {
            return;
        }
        this.p.setVisibility(8);
        LJJLJLI(0);
        this.y.LIZ = 2;
        LJIIL();
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJII();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.vi.PoiFeedVideoView", "com_ss_android_ugc_aweme_newdetail_component_feed_video_PoiFeedVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJLJLI(int i) {
        if (!this.d) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ImageView imageView = this.f11438t;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        LJIILJJIL(false);
                        ImageView imageView2 = this.u;
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ImageView imageView3 = this.f11438t;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                ImageView imageView4 = this.u;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                LJIILJJIL(true);
                return;
            }
            LJIILJJIL(false);
            ImageView imageView5 = this.u;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            ImageView imageView6 = this.f11438t;
            if (imageView6 == null) {
                return;
            }
            imageView6.setVisibility(0);
            return;
        }
        ImageView imageView7 = this.f11438t;
        if (imageView7 != null) {
            imageView7.setVisibility(8);
        }
        LJIILJJIL(false);
        ImageView imageView8 = this.u;
        if (imageView8 == null) {
            return;
        }
        imageView8.setVisibility(0);
    }

    public final void LIZJ(View view) {
        Aweme aweme;
        Video video;
        Video video2;
        Intrinsics.checkNotNullParameter(view, "view");
        C0YWY c0ywy = this.w;
        String aid = null;
        if (c0ywy != null && c0ywy.LJI == null && c0ywy != null) {
            c0ywy.LJIILJJIL(getPlayer());
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        Aweme aweme2 = this.a;
        if (aweme2 != null && aweme2.getVideo() != null) {
            int i = this.y.LIZ;
            if (i != 2 && i != 1) {
                if ((i == 3 || i == 0) && (aweme = this.a) != null && (video = aweme.getVideo()) != null && video.getProperPlayAddr() != null) {
                    FollowStatisticsServiceImpl.LJJI().LJIIJJI(this.a);
                    Aweme aweme3 = this.a;
                    if (aweme3 != null && (video2 = aweme3.getVideo()) != null) {
                        Aweme aweme4 = this.a;
                        if (aweme4 != null) {
                            aid = aweme4.getAid();
                        }
                        video2.setRationAndSourceId(aid);
                    }
                    C0YWY c0ywy2 = this.w;
                    if (c0ywy2 != null) {
                        c0ywy2.LJIILJJIL(getPlayer());
                    }
                    C0YWY c0ywy3 = this.w;
                    if (c0ywy3 != null) {
                        c0ywy3.LJIIJ();
                    }
                    LJFF(this.a);
                    Function1<? super Aweme, Unit> function1 = this.g;
                    if (function1 != null) {
                        function1.invoke(this.a);
                    }
                    p shareInfo = getShareInfo();
                    if (shareInfo != null) {
                        shareInfo.LIZIZ = 4;
                        return;
                    }
                    return;
                }
                return;
            }
            FollowStatisticsServiceImpl.LJJI().LJIILLIIL(this.a, "");
            LJII();
            p shareInfo2 = getShareInfo();
            if (shareInfo2 == null) {
                return;
            }
            shareInfo2.LIZIZ = 3;
        }
    }

    public final void LJIIJ(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            LJJLJLI(3);
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        if (!this.v || this.a == null) {
            return;
        }
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJ();
            if (shareInfo.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
                return;
            }
            if (shareInfo.LIZIZ == 3 && !C0Y1L.LIZIZ().LJ) {
                LJIIJJI();
                LJFF(this.a);
                LJII();
                LJJLJLI(1);
                this.y.LIZ = 3;
                return;
            }
            if (C0Y1L.LIZIZ().LJ) {
                C0Y1L.LIZIZ().LJ = false;
            }
        } else {
            this.y.LIZ = 4;
        }
        LJIIJJI();
        LJFF(this.a);
        Function1<? super Aweme, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(this.a);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(v, "v");
        this.v = false;
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJIIJ("");
        }
        LJII();
        if (this.x != null && (aweme2 = this.a) != null) {
            C13S7.LJ(aweme2);
        }
        LJIILIIL();
        IPlayerManager iPlayerManager = this.x;
        if (iPlayerManager != null) {
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(iPlayerManager);
            C0YWY c0ywy = this.w;
            if (c0ywy != null) {
                c0ywy.LIZJ();
            }
            C0YWY c0ywy2 = this.w;
            if (c0ywy2 != null) {
                c0ywy2.LJIILJJIL(null);
            }
            this.x = null;
        }
        if (C1975207hj.LIZ(this.a)) {
            LJIIZILJ();
        }
        if (this.z && (aweme = this.a) != null) {
            q qVar = q.a.LIZ;
            String str = this.e;
            Intrinsics.checkNotNull(aweme);
            qVar.LJ(p.LIZ(str, aweme.getAid()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removePlayShareInfo ");
            String str2 = this.e;
            Aweme aweme3 = this.a;
            Intrinsics.checkNotNull(aweme3);
            sb.append(p.LIZ(str2, aweme3.getAid()));
            sb.append("; ");
            sb.append(Log.getStackTraceString(new Throwable()));
            StringBuilderCache.release(sb);
        }
    }

    public final void LIZ(Aweme aweme) {
        boolean z;
        FragmentActivity fragmentActivity;
        int i;
        int width;
        int height;
        Video video;
        Video video2;
        int width2;
        int height2;
        Video video3;
        Video video4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind data aweme is null = ");
        if (aweme == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        this.a = aweme;
        Function3<? super View, ? super Integer, ? super Integer, Unit> function3 = this.h;
        if (function3 != null) {
            if (aweme != null && (video4 = aweme.getVideo()) != null) {
                width2 = video4.getWidth();
            } else {
                width2 = 0;
            }
            Integer numValueOf = Integer.valueOf(width2);
            if (aweme != null && (video3 = aweme.getVideo()) != null) {
                height2 = video3.getHeight();
            } else {
                height2 = 0;
            }
            function3.invoke(this, numValueOf, Integer.valueOf(height2));
        }
        Function3<? super View, ? super Integer, ? super Integer, Unit> function32 = this.i;
        if (function32 != null) {
            RemoteImageView remoteImageView = this.p;
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                width = video2.getWidth();
            } else {
                width = 0;
            }
            Integer numValueOf2 = Integer.valueOf(width);
            if (aweme != null && (video = aweme.getVideo()) != null) {
                height = video.getHeight();
            } else {
                height = 0;
            }
            function32.invoke(remoteImageView, numValueOf2, Integer.valueOf(height));
        }
        LJIILIIL();
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJJIIJ = VideoSurfaceHolderImpl.LJJIIJ(this.f11437m);
        Intrinsics.checkNotNullExpressionValue(videoSurfaceHolderImplLJJIIJ, "wrap(...)");
        this.w = new C0YWY(this.f11437m, this);
        videoSurfaceHolderImplLJJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.13zO
            public final int a;
            public final float b;

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                this.c.LJIILIIL();
                EventBusWrapper.unregister(this);
            }

            {
                int height3;
                float width3;
                Video video5;
                Video video6;
                Aweme aweme2 = this.c.getAweme();
                if (aweme2 != null && (video6 = aweme2.getVideo()) != null) {
                    height3 = video6.getHeight();
                } else {
                    height3 = 0;
                }
                this.a = height3;
                Aweme aweme3 = this.c.getAweme();
                if (aweme3 != null && (video5 = aweme3.getVideo()) != null) {
                    width3 = video5.getWidth();
                } else {
                    width3 = 1.0f;
                }
                this.b = width3;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i2, int i3) {
                Function5<TextureView, Integer, Integer, Float, Integer, Unit> updateTextureViewSize;
                Aweme aweme2 = this.c.a;
                if (aweme2 != null && aweme2.getVideo() != null && i2 > 0 && i3 > 0 && this.b > 0.0f && this.a > 0 && (updateTextureViewSize = this.c.getUpdateTextureViewSize()) != null) {
                    updateTextureViewSize.invoke(this.c.f11437m, Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf(this.b), Integer.valueOf(this.a));
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i2, int i3) {
                Aweme aweme2 = this.c.a;
                if (aweme2 != null && aweme2.getVideo() != null) {
                    if (i2 > 0 && i3 > 0 && this.b > 0.0f && this.a > 0) {
                        Function5<TextureView, Integer, Integer, Float, Integer, Unit> updateTextureViewSize = this.c.getUpdateTextureViewSize();
                        if (updateTextureViewSize != null) {
                            updateTextureViewSize.invoke(this.c.f11437m, Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf(this.b), Integer.valueOf(this.a));
                        }
                    } else {
                        return;
                    }
                }
                EventBusWrapper.register(this);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                onSurfaceAvailable(i2, i3);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                onSurfaceTextureSizeChanged(i2, i3);
            }
        });
        if (C21629519e6.LJJJIL(this.a)) {
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            ImageView imageView = this.o;
            if (imageView != null) {
                if (this.l) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
            FrameLayout frameLayout2 = this.n;
            if (frameLayout2 != null && frameLayout2.getChildCount() < 1) {
                Activity activity = ViewUtils.getActivity(getContext());
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
                builder.enableLoopPlay(true);
                builder.showInnerProgressBar(false);
                builder.dragEnabled(false);
                builder.stopByDrag(false);
                builder.autoPlay(true);
                builder.outDragEnabled(false);
                builder.pinchEnabled(false);
                builder.showStickerTag(false);
                CommonHorizonConfig commonHorizonConfigBuild = builder.build();
                CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
                commonHorizonParams.LIZIZ = fragmentActivity;
                commonHorizonParams.setLifecycleOwner(fragmentActivity);
                commonHorizonParams.setEventType("poi_page");
                commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(202));
                commonHorizonParams.setConfig(commonHorizonConfigBuild);
                CommonHorizonView commonHorizonView = new CommonHorizonView(frameLayout2, commonHorizonParams);
                commonHorizonView.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0tW1
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i2, float f, int i3) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i2) {
                        Aweme aweme2 = this.a.getAweme();
                        if (aweme2 != null) {
                            aweme2.photosCurPos = i2;
                        }
                    }
                });
                this.A = commonHorizonView;
            }
        } else {
            CommonHorizonView commonHorizonView2 = this.A;
            if (commonHorizonView2 != null) {
                commonHorizonView2.unbind();
            }
            FrameLayout frameLayout3 = this.n;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            ImageView imageView2 = this.o;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        if (C21629519e6.LJJJIL(this.a)) {
            CommonHorizonModel commonHorizonModel = new CommonHorizonModel(this.a, null, 6);
            CommonHorizonView commonHorizonView3 = this.A;
            if (commonHorizonView3 != null) {
                commonHorizonView3.bind(commonHorizonModel);
            }
        }
        C0YWY c0ywy = this.w;
        if (c0ywy != null) {
            c0ywy.LJIILIIL(this.a);
        }
        C0YWY c0ywy2 = this.w;
        if (c0ywy2 != null) {
            c0ywy2.LJII = "";
        }
        this.y.LIZ = 0;
        p shareInfo = getShareInfo();
        if (shareInfo != null) {
            shareInfo.LIZIZ = 0;
        }
        if (ViewCompat.isAttachedToWindow(this)) {
            onViewAttachedToWindow(this);
        } else {
            onViewDetachedFromWindow(this);
        }
        if (this.d) {
            LJIILJJIL(false);
            ImageView imageView3 = this.u;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = this.f11438t;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFeedVideoView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.e = "";
        this.l = true;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(1000L);
        this.s = rotateAnimation;
        this.y = new PlayStatusHelper();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d28f5, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ff_res_0x7f0aac3f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f11437m = (KeepSurfaceTextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lk0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.q = viewGroup;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kf__res_0x7f0a4712);
        this.r = imageView;
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_play);
        this.f11438t = imageView2;
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.naa);
        this.u = imageView3;
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tt1);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tt2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS16S0200000_2(viewGroup, this, 1234));
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0200000_2(imageView2, this, 1235));
        }
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS16S0200000_2(imageView3, this, 1236));
        }
        addOnAttachStateChangeListener(this);
        if (this.B != UgcSceneType.SPU_UGC_LIST.getValue() || C1914620zoX.LIZ()) {
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f0829fe);
            }
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f0829fd);
            }
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0829fc);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d1b).setPadding(0, 0, 0, 0);
        }
    }

    public /* synthetic */ PoiFeedVideoView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
