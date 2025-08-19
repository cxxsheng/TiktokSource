package com.bytedance.ies.ugc.aweme.hunter.component.photo;

import X.C09DR;
import X.C0XNL;
import X.C1295704vQ;
import X.C1656820t6j;
import X.C1682780tmb;
import X.C1683020tmz;
import X.C1689470txO;
import X.C1972707hK;
import X.C872460Y4j;
import X.C945470abO;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1685070tqI;
import X.InterfaceC1689750txq;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.hunter.component.LynxVideoState;
import com.bytedance.ies.ugc.aweme.hunter.component.photo.HunterPhotoAlbumView;
import com.bytedance.ies.ugc.aweme.photos.mob.PlayFinishObserveParam;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class HunterPhotoAlbumView extends FrameLayout implements InterfaceC1689750txq {
    public final String a;
    public final QUIManager b;
    public C09DR c;
    public final RemoteImageView d;
    public Aweme e;
    public String f;
    public int g;
    public boolean h;
    public int i;
    public double j;
    public boolean k;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public String f7719m;
    public final Set<String> n;
    public HashMap<String, Object> o;
    public ViewGroup p;
    public Function0<Unit> q;
    public CommonHorizonView r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public CommonHorizonConfig f7720t;
    public int u;
    public ISimPlayer v;

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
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

    public final void setSessionId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
    }

    public final String getLynxViewHashCode() {
        return this.a;
    }

    public final Aweme getMAweme() {
        return this.e;
    }

    public final int getMAwemeIndex() {
        return this.g;
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getMEventChangeListener() {
        return this.l;
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
        LJ("error", new HashMap());
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        LJ("pause", new HashMap());
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        LJ("ended", new HashMap());
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        this.b.rootView().setVisibility(4);
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        if (this.d.getVisibility() != 8) {
            this.d.setVisibility(8);
        }
        LJ("firstframe", new HashMap());
    }

    public final void LIZ() {
        Aweme aweme = this.e;
        if (aweme != null) {
            this.b.bind(DVideoContainerModule.class, new C945470abO(aweme));
            CommonHorizonView commonHorizonView = this.r;
            if (commonHorizonView != null) {
                commonHorizonView.bind(new CommonHorizonModel(aweme, null, 6));
            }
            LJ("ready", new HashMap());
        }
    }

    public final LynxVideoState LIZIZ() {
        DPlayerState playerState;
        C09DR c09dr = this.c;
        if (c09dr != null && (playerState = c09dr.getPlayerState()) != null) {
            if (playerState != DPlayerState.STATE_PAUSED && playerState != DPlayerState.STATE_RELEASED && playerState != DPlayerState.STATE_COMPLETED) {
                if (playerState == DPlayerState.STATE_PLAYING) {
                    return LynxVideoState.PLAYING;
                }
                return LynxVideoState.READY;
            }
            return LynxVideoState.STOP;
        }
        return LynxVideoState.READY;
    }

    public final void LIZJ() {
        C09DR player;
        if (this.s) {
            ISimPlayer iSimPlayer = this.v;
            if (iSimPlayer != null) {
                HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
                String str = this.f;
                int i = this.g;
                hunterDataManager.getClass();
                HunterDataManager.LJ(str, i, iSimPlayer);
                return;
            }
            return;
        }
        this.s = true;
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.HUNTER_PHOTO_ALBUM);
        builderDSL.LJFF(new ALambdaS917S0100000_33(this, 57));
        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
        DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
        QUIManager qUIManager = this.b;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dVideoContainerModule, context);
        View viewRootView = this.b.rootView();
        viewRootView.setTag("hunter_photo_texture_view");
        addView(viewRootView, -1, -1);
        this.b.rootView().setVisibility(4);
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.b);
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.LJLZ(this);
            player.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.0tmY
                @Override // X.InterfaceC1685070tqI
                public final boolean LIZ() {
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
                    return this.LIZ.getMobCommonParams();
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZIZ() {
                    return !PhotosService.LIZIZ.LJJIZ();
                }
            });
        } else {
            player = null;
        }
        this.c = player;
    }

    public final Map<String, Object> getMobCommonParams() {
        int size;
        String uid;
        Aweme aweme = this.e;
        if (aweme != null) {
            HashMap<String, Object> map = this.o;
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            map.put("group_id", aid);
            User author = aweme.getAuthor();
            if (author != null && (uid = author.getUid()) != null) {
                str = uid;
            }
            map.put("author_id", str);
            map.put("aweme_type", Integer.valueOf(aweme.getAwemeType()));
            map.put("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            List<ImageUrlStruct> list = aweme.images;
            int length = 0;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            map.put("pic_cnt", Integer.valueOf(size));
            String desc = aweme.getDesc();
            if (desc != null) {
                length = desc.length();
            }
            map.put("text_length", Integer.valueOf(length));
        }
        return this.o;
    }

    public final void LJJLIIIJLJLI() {
        DPlayerState playerState;
        String strName;
        DPlayerState playerState2;
        DPlayerState playerState3;
        Aweme aweme = this.e;
        if (aweme != null) {
            C09DR c09dr = this.c;
            String strName2 = null;
            if (c09dr == null || (playerState = c09dr.getPlayerState()) == null) {
                return;
            }
            switch (C1683020tmz.LIZ[playerState.ordinal()]) {
                case 1:
                case 2:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("play media call resume, before which state is ");
                    C09DR c09dr2 = this.c;
                    if (c09dr2 != null && (playerState3 = c09dr2.getPlayerState()) != null) {
                        strName = playerState3.name();
                    } else {
                        strName = null;
                    }
                    sb.append(strName);
                    StringBuilderCache.release(sb);
                    C09DR c09dr3 = this.c;
                    if (c09dr3 != null) {
                        c09dr3.resume();
                    }
                    CommonHorizonView commonHorizonView = this.r;
                    if (commonHorizonView != null) {
                        commonHorizonView.restartLoop();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("play media call resume, after which state is ");
                    C09DR c09dr4 = this.c;
                    if (c09dr4 != null && (playerState2 = c09dr4.getPlayerState()) != null) {
                        strName2 = playerState2.name();
                    }
                    sb2.append(strName2);
                    StringBuilderCache.release(sb2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    C09DR c09dr5 = this.c;
                    if (c09dr5 != null) {
                        c09dr5.LJJLJ(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS917S0100000_33(this, 59)));
                    }
                    CommonHorizonView commonHorizonView2 = this.r;
                    if (commonHorizonView2 != null) {
                        commonHorizonView2.startLoop(true);
                        break;
                    }
                    break;
            }
        }
    }

    public final void setInitTime(int i) {
        this.i = i;
    }

    public final void setLoop(boolean z) {
        this.h = z;
    }

    public final void setMAweme(Aweme aweme) {
        this.e = aweme;
    }

    public final void setMAwemeIndex(int i) {
        this.g = i;
    }

    public final void setMEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.l = function2;
    }

    public final void setRate(double d) {
        this.j = d;
    }

    public final void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.o = logExtra;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        if (z) {
            LJ("bufferingchange", new HashMap());
        }
    }

    public final void setEdgeTouchable(boolean z) {
        CommonHorizonConfig commonHorizonConfig = this.f7720t;
        if (commonHorizonConfig != null) {
            commonHorizonConfig.LJIIIZ = z;
            CommonHorizonView commonHorizonView = this.r;
            if (commonHorizonView != null) {
                commonHorizonView.setConfig(commonHorizonConfig);
            }
        }
    }

    public final void setFastPlay(boolean z) {
        float f;
        if (z) {
            f = 2.0f;
        } else {
            f = 1.0f;
        }
        CommonHorizonView commonHorizonView = this.r;
        if (commonHorizonView != null) {
            commonHorizonView.updateSpeed(f);
        }
    }

    public final void setTouchable(boolean z) {
        CommonHorizonConfig commonHorizonConfig = this.f7720t;
        if (commonHorizonConfig != null) {
            commonHorizonConfig.LJIIIIZZ = z;
            CommonHorizonView commonHorizonView = this.r;
            if (commonHorizonView != null) {
                commonHorizonView.setConfig(commonHorizonConfig);
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (C1683020tmz.LIZ[newState.ordinal()] == 1) {
            LJ("play", new HashMap());
        }
    }

    public final void setAwemeIndex(int i) {
        this.g = i;
        if (this.f.length() > 0) {
            LIZJ();
            HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
            String str = this.f;
            int i2 = this.g;
            hunterDataManager.getClass();
            this.e = HunterDataManager.LIZJ(i2, str);
            LIZ();
        }
    }

    public final void setMuted(boolean z) {
        this.k = z;
        if (z) {
            C09DR c09dr = this.c;
            if (c09dr != null) {
                c09dr.mute();
                return;
            }
            return;
        }
        C09DR c09dr2 = this.c;
        if (c09dr2 == null) {
            return;
        }
        c09dr2.unMute();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.com3.pho.HunterPhotoAlbumView", "com_bytedance_ies_ugc_aweme_hunter_component_photo_HunterPhotoAlbumView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.f = cacheKey;
        if (this.g >= 0) {
            LIZJ();
            HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
            String str = this.f;
            int i = this.g;
            hunterDataManager.getClass();
            this.e = HunterDataManager.LIZJ(i, str);
            LIZ();
        }
    }

    public final void LJ(String str, Map<String, ? extends Object> map) {
        if ((!TextUtils.equals(this.f7719m, str)) || this.n.contains(str)) {
            this.f7719m = str;
            Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.l;
            if (function2 != null) {
                function2.invoke(str, map);
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        LJ("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("current", Integer.valueOf((int) j)), TuplesKt.to("total", Integer.valueOf((int) j2))));
    }

    public final void LJI(long j, boolean z) {
        C1689470txO videoInfo;
        C09DR c09dr;
        DPlayerState playerState;
        C09DR c09dr2 = this.c;
        if (c09dr2 != null && (videoInfo = c09dr2.getVideoInfo()) != null) {
            float duration = (j / videoInfo.getDuration()) * 100;
            C09DR c09dr3 = this.c;
            if (c09dr3 != null) {
                c09dr3.seek(duration);
            }
            if (z && (c09dr = this.c) != null && (playerState = c09dr.getPlayerState()) != null) {
                int i = C1683020tmz.LIZ[playerState.ordinal()];
                if (i != 2) {
                    if (i == 3) {
                        LJJLIIIJLJLI();
                    }
                } else {
                    C09DR c09dr4 = this.c;
                    if (c09dr4 == null) {
                        return;
                    }
                    c09dr4.resume();
                }
            }
        }
    }

    public final void LJII(String str, String objectFit) {
        ImageView.ScaleType scaleType;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        if (str != null && str.length() != 0) {
            RemoteImageView remoteImageView = this.d;
            if (Intrinsics.areEqual(objectFit, "contain")) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            } else if (Intrinsics.areEqual(objectFit, "cover")) {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            } else {
                scaleType = ImageView.ScaleType.FIT_XY;
            }
            remoteImageView.setScaleType(scaleType);
            this.d.setImageURI(str);
            FrescoHelper.bindImage(this.d, str);
            if (this.d.getVisibility() != 0) {
                this.d.setVisibility(0);
                return;
            }
            return;
        }
        if (this.d.getVisibility() == 8) {
            return;
        }
        this.d.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HunterPhotoAlbumView(Context context, String lynxViewHashCode) throws Throwable {
        FragmentActivity fragmentActivity;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxViewHashCode, "lynxViewHashCode");
        this.a = lynxViewHashCode;
        this.b = new QUIManager();
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.d = remoteImageView;
        this.f = "";
        this.g = -1;
        this.j = 166.66666666666666d;
        this.n = SetsKt__SetsKt.setOf((Object[]) new String[]{"timeupdate", "change"});
        this.o = new HashMap<>();
        this.u = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d161e, this, true);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yk4);
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.HUNTER);
        builder.autoPlay(true);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.playMobType(PlayMobType.DRIVEN);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(28));
        this.f7720t = commonHorizonConfigBuild;
        Activity activity = ViewUtils.getActivity(getContext());
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        HunterDataManager.INSTANCE.getClass();
        C1682780tmb c1682780tmb = HunterDataManager.LIZ;
        c1682780tmb.getClass();
        Fragment fragment = (Fragment) ((HashMap) c1682780tmb.LIZJ).get(lynxViewHashCode);
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
            commonHorizonParams.LIZIZ = fragmentActivity;
            commonHorizonParams.setEventType("hunter-album");
            commonHorizonParams.setLifecycleOwner(fragmentActivity);
            commonHorizonParams.setFragment(fragment);
            CommonHorizonConfig commonHorizonConfig = this.f7720t;
            if (commonHorizonConfig != null) {
                commonHorizonParams.setConfig(commonHorizonConfig);
            }
            this.r = new CommonHorizonView(viewGroup, commonHorizonParams);
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
            this.q = fragmentActivityLIZIZ != null ? PhotosService.LIZIZ.LJJLIIIJLJLI(new PlayFinishObserveParam(fragmentActivityLIZIZ, fragmentActivityLIZIZ, new ALambdaS917S0100000_33(this, 58), null, new ALambdaS864S0100000_33(this, 73), true)) : null;
            CommonHorizonView commonHorizonView = this.r;
            if (commonHorizonView != null) {
                commonHorizonView.addProgressCallback(new IProgressCallback() { // from class: X.0tmX
                    @Override // com.bytedance.android.horizon.progress.IProgressCallback
                    public final void onPlayCompleted(int i) {
                        List<ImageUrlStruct> list;
                        Aweme mAweme = this.a.getMAweme();
                        if (mAweme != null && (list = mAweme.images) != null && i == list.size() - 1) {
                            this.a.LJ("albumended", new HashMap());
                        }
                    }

                    @Override // com.bytedance.android.horizon.progress.IProgressCallback
                    public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
                        long jLJIIJ = PhotosService.LIZIZ.LJIIJ(this.a.getMAweme());
                        float f3 = (f / 100) * jLJIIJ;
                        HunterPhotoAlbumView hunterPhotoAlbumView = this.a;
                        if (hunterPhotoAlbumView.u != i) {
                            hunterPhotoAlbumView.LJ("change", MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", Integer.valueOf(i))));
                            this.a.u = i;
                        }
                        this.a.LJ("albumtimeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("current", Integer.valueOf((int) f3)), TuplesKt.to("total", Long.valueOf(jLJIIJ)), TuplesKt.to("index", Integer.valueOf(i))));
                    }
                });
            }
            CommonHorizonView commonHorizonView2 = this.r;
            if (commonHorizonView2 != null) {
                commonHorizonView2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0tmZ
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        if (i != 0) {
                            if (i == 1) {
                                this.a.LJ("dragStart", new HashMap());
                                return;
                            }
                            return;
                        }
                        this.a.LJ("dragEnd", new HashMap());
                    }
                });
            }
            CommonHorizonView commonHorizonView3 = this.r;
            if (commonHorizonView3 != null) {
                commonHorizonView3.setIHorizonProgressEnable(new C1656820t6j());
            }
        }
        addView(remoteImageView, -1, -1);
    }
}
