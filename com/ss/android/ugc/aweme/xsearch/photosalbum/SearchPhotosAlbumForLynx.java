package com.ss.android.ugc.aweme.xsearch.photosalbum;

import X.C0XNL;
import X.C0Y11;
import X.C0Y38;
import X.C0Y3F;
import X.C0Y3H;
import X.C0Y46;
import X.C0Y4F;
import X.C0Y4L;
import X.C0Y8R;
import X.C0Y8S;
import X.C0Y9P;
import X.C0Y9X;
import X.C0YC6;
import X.C0YD0;
import X.C0YSS;
import X.C0YWY;
import X.C0YYD;
import X.C1181120gjT;
import X.C1220080hkJ;
import X.C1660070tBy;
import X.C2291071EfG;
import X.C869640XxH;
import X.C872320Y3v;
import X.C876030YIc;
import X.C878160YQh;
import X.C882290Yca;
import X.C883320YeF;
import X.InterfaceC1971307h6;
import X.InterfaceC20093313cu;
import X.InterfaceC872040Y2t;
import X.InterfaceC872110Y3a;
import X.InterfaceC872170Y3g;
import X.InterfaceC872300Y3t;
import X.InterfaceC872350Y3y;
import X.InterfaceC873680Y9b;
import X.InterfaceC889180Ynh;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.experiment.SearchAlbumLynxCardMuteFix;
import com.ss.android.ugc.aweme.base.experiment.SearchSlidesVideoPlayFinishFix;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.exp.StaggerAutoPlayLynxBugFix;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAlbumBindCoverNew;
import com.ss.android.ugc.aweme.search.api.spv.model.ScaleType;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.settings.SearchLynxAlbumBtmEnableSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchPhotosAlbumForLynx extends SearchPatchDataCardForLynx implements C0Y8S, C0Y3F, InterfaceC873680Y9b, InterfaceC889180Ynh {
    public float A;
    public boolean B;
    public int C;
    public boolean D;
    public C0Y4L E;
    public final C0Y46 F;
    public ViewGroup d;
    public SearchSlidesPhotosAlbum e;
    public C1660070tBy f;
    public InterfaceC872040Y2t g;
    public SearchVideoDataProvider h;
    public C0Y38 i;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> j;
    public final Set<String> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f13728m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public C0Y4F s;

    /* renamed from: t, reason: collision with root package name */
    public int f13729t;
    public boolean u;
    public ScaleType v;
    public HorizonScaleType w;
    public final MutableLiveData<MusicProgressParams> x;
    public boolean y;
    public float z;

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLI() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.C0Y3F
    public final boolean S3() {
        return true;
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
    @Deprecated(message = "")
    public final void onBuffering(boolean z) {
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
    @Deprecated(message = "")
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

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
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
    @Deprecated(message = "")
    public final void onPlayProgressChange(float f) {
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
    public final void onPlaying(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
    }

    @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrameFromResume(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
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

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void releaseMedia() {
    }

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this.g;
    }

    public final SearchVideoDataProvider getDataProvider() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public int getLynxSessionId() {
        return this.f13728m;
    }

    public final MutableLiveData<MusicProgressParams> getMProgressLiveData() {
        return this.x;
    }

    public final SearchSlidesPhotosAlbum getSearchSlidesPhotosAlbum() {
        return this.e;
    }

    public final C1660070tBy getSearchSlidesPhotosAlbumNew() {
        return this.f;
    }

    public final ViewGroup getSlidesPhotosContainer() {
        return this.d;
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-album", null);
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return getMScrollStateObserver();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIJJLI();
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.C0Y8T
    public final int sessionId() {
        return getLynxSessionId();
    }

    private final Integer getIndex() {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.B;
        }
        return null;
    }

    private final C0YWY getMPlayVideoHelper() {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.g;
        }
        return null;
    }

    private final ScrollStateObserver getMScrollStateObserver() {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.n;
        }
        return null;
    }

    public final void LJJII() {
        InterfaceC872110Y3a interfaceC872110Y3a;
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null && (interfaceC872110Y3a = searchVideoDataProvider.o) != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        Object obj = this.g;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public Integer getAwemeIndex() {
        C0Y4F c0y4f = this.s;
        if (c0y4f != null) {
            return Integer.valueOf(c0y4f.LIZIZ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public InterfaceC872350Y3y<Aweme> getDataObserver() {
        InterfaceC872040Y2t interfaceC872040Y2t = this.g;
        if (interfaceC872040Y2t instanceof InterfaceC872350Y3y) {
            Intrinsics.checkNotNull(interfaceC872040Y2t, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.CompleteDataObserver<com.ss.android.ugc.aweme.feed.model.Aweme>");
            return (InterfaceC872350Y3y) interfaceC872040Y2t;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public View getItemView() {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.b;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public Aweme getMAweme() {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.d;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public a0 getMScrollStateManager() {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.f12094m;
        }
        return null;
    }

    public final void LJIJJLI() {
        int iHashCode;
        InterfaceC872040Y2t interfaceC872040Y2t = this.g;
        if (interfaceC872040Y2t != null) {
            SearchMediaCenter.LIZ.LJIJ(interfaceC872040Y2t);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" unregister ");
        ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
        if (mScrollStateObserver != null) {
            iHashCode = mScrollStateObserver.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        StringBuilderCache.release(sb);
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJJ(getMScrollStateObserver());
        }
    }

    public final void LJJ() {
        if (!(getItemView() instanceof ViewGroup)) {
            return;
        }
        View itemView = getItemView();
        Intrinsics.checkNotNull(itemView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ofj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    public final void LJJIIJ() {
        InterfaceC872110Y3a interfaceC872110Y3a;
        p pVarLIZJ;
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null && (pVarLIZJ = searchVideoDataProvider.LIZJ()) != null && pVarLIZJ.LIZIZ == 3) {
            pVarLIZJ.LIZIZ = 0;
        }
        SearchVideoDataProvider searchVideoDataProvider2 = this.h;
        if (searchVideoDataProvider2 != null && (interfaceC872110Y3a = searchVideoDataProvider2.o) != null) {
            interfaceC872110Y3a.LJLJLLL(50L);
        }
        C0Y8R.LIZIZ(this);
    }

    public final void LJJIIZ() throws Throwable {
        if (!(getItemView() instanceof ViewGroup)) {
            return;
        }
        View itemView = getItemView();
        Intrinsics.checkNotNull(itemView, "null cannot be cast to non-null type android.view.ViewGroup");
        final ViewGroup viewGroup = (ViewGroup) itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ofj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            return;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d11a1, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return;
        }
        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.03Xa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                layoutParams.width = viewGroup.getWidth();
                layoutParams.height = viewGroup.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        long currentPosition;
        if (this.y) {
            float f = 1000;
            long j = (long) (this.z * f);
            InterfaceC872040Y2t interfaceC872040Y2t = this.g;
            if (interfaceC872040Y2t != null) {
                currentPosition = interfaceC872040Y2t.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            if (j > currentPosition) {
                LJJIIJZLJL((int) (this.z * f), true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String aid;
        ItemMobParam itemMobParam;
        super.onAttachedToWindow();
        C0Y8R.LIZ(this, new Runnable() { // from class: X.0Y4I
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ();
            }
        });
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        Aweme mAweme = getMAweme();
        if (mAweme == null || (aid = mAweme.getAid()) == null) {
            aid = "";
        }
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            itemMobParam = searchVideoDataProvider.x;
        } else {
            itemMobParam = null;
        }
        concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
    }

    public final void LJIIZILJ() {
        a0 a0Var;
        C0Y11 c0y11;
        int iHashCode;
        C0Y11 c0y112;
        C0Y11 c0y113;
        InterfaceC872300Y3t interfaceC872300Y3t;
        if (!this.n) {
            return;
        }
        C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
        String strLIZIZ = null;
        if (c0yssLIZ != null) {
            a0Var = c0yssLIZ.LIZ;
        } else {
            a0Var = null;
        }
        setMScrollStateManager(a0Var);
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            if (c0yssLIZ != null) {
                interfaceC872300Y3t = c0yssLIZ.LIZIZ;
            } else {
                interfaceC872300Y3t = null;
            }
            searchVideoDataProvider.LJ(interfaceC872300Y3t);
        }
        SearchVideoDataProvider searchVideoDataProvider2 = this.h;
        if (searchVideoDataProvider2 != null) {
            c0y11 = searchVideoDataProvider2.k;
        } else {
            c0y11 = null;
        }
        if (c0y11 instanceof C872320Y3v) {
            if (searchVideoDataProvider2 != null) {
                c0y112 = searchVideoDataProvider2.k;
            } else {
                c0y112 = null;
            }
            Intrinsics.checkNotNull(c0y112, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.components.dynamic.SearchLynxPlayObserver");
            C872320Y3v c872320Y3v = (C872320Y3v) c0y112;
            if (c0yssLIZ != null) {
                c0y113 = c0yssLIZ.LIZJ;
            } else {
                c0y113 = null;
            }
            c872320Y3v.b = c0y113;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (c0yd0LIZIZ != null) {
            SearchVideoDataProvider searchVideoDataProvider3 = this.h;
            if (searchVideoDataProvider3 != null) {
                strLIZIZ = searchVideoDataProvider3.LIZIZ();
            }
            c0yd0LIZIZ.LIZJ = strLIZIZ;
        }
        if (this.g != null) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            InterfaceC872040Y2t interfaceC872040Y2t = this.g;
            Intrinsics.checkNotNull(interfaceC872040Y2t);
            searchMediaCenter.LJIILJJIL(interfaceC872040Y2t);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" register ");
        ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
        if (mScrollStateObserver != null) {
            iHashCode = mScrollStateObserver.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        StringBuilderCache.release(sb);
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJI(getMScrollStateObserver());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r6 = r7.getMScrollStateObserver()
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver
            r5 = 0
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver r6 = (com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver) r6
            if (r6 == 0) goto L24
            boolean r0 = r6.q
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            java.lang.String r3 = "PhotosAlbumForLynx"
            if (r0 == 0) goto L26
            java.lang.String r0 = "[photoContinuousPlaySetting] skip"
            X.C1181120gjT.LIZLLL(r3, r0)
            return
        L23:
            r6 = r5
        L24:
            r4 = r5
            goto L13
        L26:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[photoContinuousPlaySetting] mScrollStateObserver:"
            r2.append(r0)
            com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r0 = r7.getMScrollStateObserver()
            r1 = 0
            if (r0 == 0) goto L81
            int r0 = r0.hashCode()
        L3a:
            r2.append(r0)
            java.lang.String r0 = " obs:"
            r2.append(r0)
            if (r6 == 0) goto L4c
            int r0 = r6.hashCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L4c:
            r2.append(r5)
            java.lang.String r0 = " disableAutoPlayStart:"
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C1181120gjT.LIZ(r3, r0)
            boolean r0 = r7.y
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum r0 = r7.e
            if (r0 == 0) goto L69
            r0.LJIIJJI(r1)
        L69:
            X.0tBy r0 = r7.f
            if (r0 == 0) goto L70
            r0.LJIILJJIL(r1)
        L70:
            return
        L71:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum r0 = r7.e
            r1 = 1
            if (r0 == 0) goto L79
            r0.LJIIJJI(r1)
        L79:
            X.0tBy r0 = r7.f
            if (r0 == 0) goto L70
            r0.LJIILJJIL(r1)
            return
        L81:
            r0 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx.LJJIII():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx.LJIJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx.LJIJJ():void");
    }

    public final void setDataProvider(SearchVideoDataProvider searchVideoDataProvider) {
        this.h = searchVideoDataProvider;
    }

    public void setDragEnable(boolean z) {
        this.o = z;
    }

    public void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.j = function2;
    }

    public void setInitalIndex(int i) {
        this.C = i;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public void setLynxSessionId(int i) {
        this.f13728m = i;
    }

    public final void setPlayClipDuration(float f) {
        this.A = f;
    }

    public void setRate(int i) {
        this.r = i;
    }

    public final void setSlidesPhotosContainer(ViewGroup viewGroup) {
        this.d = viewGroup;
    }

    public final void setStartPlayTime(float f) {
        this.z = f;
    }

    public void setStopByDragEnable(boolean z) {
        this.p = z;
    }

    private final void setIndex(Integer num) {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.B = num;
        }
    }

    private final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.n = scrollStateObserver;
        }
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public void setAutoPlay(boolean z) {
        this.n = z;
        if (!z) {
            LJIJJLI();
        }
    }

    public final void setIsPlayClip(boolean z) {
        this.y = z;
        LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public void setMAweme(Aweme aweme) {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.d = aweme;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public void setMScrollStateManager(a0 a0Var) {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.f12094m = a0Var;
        }
    }

    public void setRepeat(boolean z) {
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.i = z;
        }
    }

    @Override // X.C0Y8T
    public final void LJII(int i) {
        if (getLynxSessionId() == i) {
            setLynxSessionId(-1);
        }
    }

    public final boolean LJIL(String str) {
        if (!CollectionsKt___CollectionsKt.contains(this.k, str) && TextUtils.equals(this.l, str)) {
            return false;
        }
        return true;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        LJJI("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("error", String.valueOf(mediaError))));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        InterfaceC872170Y3g interfaceC872170Y3g;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                mAweme.getAid();
            }
            interfaceC872170Y3g.onPlayPause();
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.e;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIIIZZ();
        }
        C1660070tBy c1660070tBy = this.f;
        if (c1660070tBy != null) {
            c1660070tBy.LJIIIZ();
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        String str;
        InterfaceC872170Y3g interfaceC872170Y3g;
        ItemMobParam itemMobParam;
        if (playerFirstFrameEvent != null) {
            playerFirstFrameEvent.getId();
        }
        IFamiliarRepetitionService iFamiliarRepetitionServiceRepetitionService = FamiliarTabService.INSTANCE.repetitionService();
        Aweme mAweme = getMAweme();
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        String aid = null;
        if (searchVideoDataProvider != null && (itemMobParam = searchVideoDataProvider.x) != null) {
            str = itemMobParam.LJII;
        } else {
            str = null;
        }
        iFamiliarRepetitionServiceRepetitionService.setAwemeRead(mAweme, str);
        C0YC6.LIZ();
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null) {
                aid = mAweme2.getAid();
            }
            interfaceC872170Y3g.onRenderFirstFrame(aid);
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        InterfaceC872170Y3g interfaceC872170Y3g;
        String aid;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            interfaceC872170Y3g.LIZ(aid);
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.e;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIJ();
        }
        C1660070tBy c1660070tBy = this.f;
        if (c1660070tBy != null) {
            c1660070tBy.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.pho37.SearchPhotosAlbumForLynx", "com_ss_android_ugc_aweme_xsearch_photosalbum_SearchPhotosAlbumForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void recallVideo(C869640XxH event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            LJJI("recallvideo", new HashMap());
        }
    }

    public void setBtmInfo(SearchBtmInfo btmInfo) {
        Fragment containerFragment;
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        C0Y4L c0y4l = new C0Y4L();
        this.E = c0y4l;
        c0y4l.LIZIZ(btmInfo);
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            C0Y4L c0y4l2 = this.E;
            searchVideoDataProvider.H = c0y4l2;
            if (c0y4l2 != null) {
                c0y4l2.LIZ = searchVideoDataProvider.b;
                InterfaceC872300Y3t interfaceC872300Y3t = searchVideoDataProvider.l;
                if (interfaceC872300Y3t != null) {
                    containerFragment = interfaceC872300Y3t.getContainerFragment();
                } else {
                    containerFragment = null;
                }
                c0y4l2.LIZIZ = containerFragment;
            }
        }
    }

    public void setMuted(boolean z) {
        boolean z2;
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.LJII(z);
        }
        if (((Boolean) SearchAlbumLynxCardMuteFix.LIZ.getValue()).booleanValue()) {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.e;
            boolean z3 = false;
            if (searchSlidesPhotosAlbum != null) {
                SearchVideoDataProvider searchVideoDataProvider2 = this.h;
                if (searchVideoDataProvider2 != null) {
                    z2 = searchVideoDataProvider2.j;
                } else {
                    z2 = false;
                }
                SlidesPhotosView slidesPhotosView = searchSlidesPhotosAlbum.LIZLLL;
                if (slidesPhotosView != null) {
                    slidesPhotosView.setVideoMute(z2);
                }
            }
            C1660070tBy c1660070tBy = this.f;
            if (c1660070tBy != null) {
                SearchVideoDataProvider searchVideoDataProvider3 = this.h;
                if (searchVideoDataProvider3 != null) {
                    z3 = searchVideoDataProvider3.j;
                }
                CommonHorizonView commonHorizonView = c1660070tBy.LIZLLL;
                if (commonHorizonView != null) {
                    commonHorizonView.setVideoMute(z3);
                }
            }
        }
    }

    public void setObjectFit(String objectFit) {
        ScaleType scaleType;
        HorizonScaleType horizonScaleType;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        if (Intrinsics.areEqual(objectFit, "fill") || Intrinsics.areEqual(objectFit, "")) {
            scaleType = ScaleType.CENTER_CROP;
        } else {
            scaleType = ScaleType.FIT_CENTER;
        }
        this.v = scaleType;
        if (Intrinsics.areEqual(objectFit, "fill") || Intrinsics.areEqual(objectFit, "")) {
            horizonScaleType = HorizonScaleType.CENTER_CROP;
        } else {
            horizonScaleType = HorizonScaleType.FIT_CENTER;
        }
        this.w = horizonScaleType;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public final void LJIIJJI(Aweme aweme) throws Throwable {
        InterfaceC872040Y2t interfaceC872040Y2t = this.g;
        if (interfaceC872040Y2t != null) {
            interfaceC872040Y2t.bind(aweme);
        }
        if (((Number) SearchAlbumBindCoverNew.LIZ.getValue()).intValue() == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Y4A
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() throws Throwable {
                    if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
                        this.a.LJIJJ();
                    } else {
                        this.a.LJIJI();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
            return;
        }
        if ((getWidth() == 0 || getHeight() == 0) && (getLayoutParams() == null || getLayoutParams().width == 0 || getLayoutParams().height == 0)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Y4B
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() throws Throwable {
                    if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
                        this.a.LJIJJ();
                    } else {
                        this.a.LJIJI();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        } else if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            LJIJJ();
        } else {
            LJIJI();
        }
    }

    @Override // X.C0Y3F
    public final void LJJLJLI(int i) {
        int i2;
        SearchVideoDataProvider searchVideoDataProvider;
        IPlayerManager iPlayerManager;
        SearchVideoDataProvider searchVideoDataProvider2;
        IPlayerManager iPlayerManager2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        LJJI("pause", new HashMap());
                        return;
                    }
                    return;
                }
                LJJI("loading", new HashMap());
                return;
            }
            if (LJIL("pause") && this.r > 0 && (searchVideoDataProvider2 = this.h) != null && (iPlayerManager2 = searchVideoDataProvider2.r) != null) {
                iPlayerManager2.stopSamplePlayProgress();
            }
            LJJI("pause", new HashMap());
            return;
        }
        if (LJIL("play") && (i2 = this.r) > 0 && (searchVideoDataProvider = this.h) != null && (iPlayerManager = searchVideoDataProvider.r) != null) {
            iPlayerManager.LIZIZ(i2);
        }
        LJJI("play", new HashMap());
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        long j;
        SlidesPhotosView slidesPhotosView;
        IPlayerManager iPlayerManager;
        int i;
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        String aid = null;
        if (searchVideoDataProvider != null && (iPlayerManager = searchVideoDataProvider.r) != null && Long.valueOf(iPlayerManager.getDuration()) != null && (i = this.f13729t) > 0) {
            LJJIIJZLJL(i, this.u);
        }
        Object[] objArr = new Object[2];
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        }
        objArr[0] = aid;
        if (playerEvent != null) {
            j = playerEvent.LIZJ;
        } else {
            j = 0;
        }
        objArr[1] = Long.valueOf(j);
        Intrinsics.checkNotNullExpressionValue(String.format("onRenderReady: preload, sourceId=%s, duration=%d", Arrays.copyOf(objArr, 2)), "format(...)");
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.e;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIL(false);
        }
        C1660070tBy c1660070tBy = this.f;
        if (c1660070tBy != null) {
            c1660070tBy.LJIILLIIL(false);
        }
        if (SearchSlidesVideoPlayFinishFix.LIZ()) {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = this.e;
            if (searchSlidesPhotosAlbum2 != null && (slidesPhotosView = searchSlidesPhotosAlbum2.LIZLLL) != null) {
                slidesPhotosView.startPlayMob(true);
            }
            C1660070tBy c1660070tBy2 = this.f;
            if (c1660070tBy2 != null) {
                c1660070tBy2.LJIIJ();
            }
        }
    }

    public void setAwemeIndex(C0Y4F awemeIndex) {
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        String strLIZIZ;
        String aid;
        C0Y38 c0y38;
        Intrinsics.checkNotNullParameter(awemeIndex, "awemeIndex");
        this.s = awemeIndex;
        Aweme mAweme = getMAweme();
        boolean z = true;
        if (mAweme != null && (aid = mAweme.getAid()) != null && (c0y38 = this.i) != null && !c0y38.e) {
            c0y38.onPlayCompletedFirstTime(aid);
        }
        C0Y38 c0y382 = this.i;
        if (c0y382 != null) {
            c0y382.e = false;
        }
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.A = awemeIndex.LIZ;
        }
        setIndex(Integer.valueOf(awemeIndex.LIZIZ));
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (c0yd0LIZIZ == null) {
            z = false;
        }
        this.D = z;
        if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null && awemeIndex.LIZIZ < awemeList.size()) {
            Aweme aweme = awemeList.get(awemeIndex.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
            bind(aweme);
            SearchVideoDataProvider searchVideoDataProvider2 = this.h;
            if (searchVideoDataProvider2 != null) {
                strLIZIZ = searchVideoDataProvider2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            c0yd0LIZIZ.LIZJ = strLIZIZ;
        }
    }

    public void setPlaybackRate(float f) {
        CommonHorizonView commonHorizonView;
        SlidesPhotosView slidesPhotosView;
        CommonHorizonView commonHorizonView2;
        SlidesPhotosView slidesPhotosView2;
        IPlayerManager iPlayerManager;
        C0YWY mPlayVideoHelper = getMPlayVideoHelper();
        if (mPlayVideoHelper != null && (iPlayerManager = mPlayVideoHelper.LJI) != null) {
            iPlayerManager.setSpeed(f);
        }
        if (f > 1.0f) {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.e;
            if (searchSlidesPhotosAlbum != null && (slidesPhotosView2 = searchSlidesPhotosAlbum.LIZLLL) != null) {
                slidesPhotosView2.updateSpeed(3.0f);
                slidesPhotosView2.startLoop(false, false);
            }
            C1660070tBy c1660070tBy = this.f;
            if (c1660070tBy != null && (commonHorizonView2 = c1660070tBy.LIZLLL) != null) {
                commonHorizonView2.updateSpeed(3.0f);
                IPlayController.DefaultImpls.startLoop$default(commonHorizonView2, false, 1, null);
                return;
            }
            return;
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = this.e;
        if (searchSlidesPhotosAlbum2 != null && (slidesPhotosView = searchSlidesPhotosAlbum2.LIZLLL) != null) {
            slidesPhotosView.updateSpeed(1.0f);
            slidesPhotosView.startLoop(false, false);
        }
        C1660070tBy c1660070tBy2 = this.f;
        if (c1660070tBy2 == null || (commonHorizonView = c1660070tBy2.LIZLLL) == null) {
            return;
        }
        commonHorizonView.updateSpeed(1.0f);
        IPlayController.DefaultImpls.startLoop$default(commonHorizonView, false, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Y46] */
    public SearchPhotosAlbumForLynx(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = SetsKt__SetsKt.setOf((Object[]) new String[]{"timeupdate", "albumtimeupdate"});
        this.f13728m = -1;
        this.n = true;
        this.r = -1;
        this.f13729t = -1;
        this.v = ScaleType.AUTO_MODE;
        this.w = HorizonScaleType.AUTO_MODE;
        this.x = new MutableLiveData<>();
        this.B = true;
        this.C = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3250, this, true);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yk4);
        InterfaceC872040Y2t interfaceC872040Y2t = (InterfaceC872040Y2t) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ff_res_0x7f0aac3f);
        this.g = interfaceC872040Y2t;
        if (interfaceC872040Y2t != null) {
            interfaceC872040Y2t.hf("search_album_lynx");
        }
        InterfaceC872040Y2t interfaceC872040Y2t2 = this.g;
        SearchVideoDataProvider dataProvider = interfaceC872040Y2t2 != null ? interfaceC872040Y2t2.getDataProvider() : null;
        this.h = dataProvider;
        if (dataProvider != null) {
            dataProvider.LJFF(this);
        }
        C0Y38 c0y38 = new C0Y38(this.h);
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.LIZ(this, c0y38);
        }
        this.i = c0y38;
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y4E
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                C0Y46 c0y46 = this.a.F;
                feedRecallHelper.getClass();
                FeedRecallHelper.LJII(c0y46);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                C0Y46 c0y46 = this.a.F;
                feedRecallHelper.getClass();
                FeedRecallHelper.LJIIIZ(c0y46);
            }
        });
        getMPlayVideoHelper();
        SearchVideoDataProvider searchVideoDataProvider2 = this.h;
        if (searchVideoDataProvider2 != null) {
            ItemMobParam.LJLIL.getClass();
            searchVideoDataProvider2.x = new ItemMobParam();
        }
        setMScrollStateObserver(C0Y9P.LIZ(new ALambdaS905S0100000_21(this, 251)));
        SearchVideoDataProvider searchVideoDataProvider3 = this.h;
        if (searchVideoDataProvider3 != null) {
            searchVideoDataProvider3.k = new C872320Y3v(this.g);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Y49
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
                    C0M4G.LIZ(fragmentActivity).g.observe(fragmentActivity, new AObjectS159S0100000_21(this.a, 357));
                }
            }
        });
        this.F = new InterfaceC1971307h6() { // from class: X.0Y46
            @Override // X.InterfaceC1971307h6
            public final void LLLLLJLJLL(Set<String> aidSet) throws Throwable {
                String aid;
                Intrinsics.checkNotNullParameter(aidSet, "aidSet");
                SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = this.a;
                searchPhotosAlbumForLynx.getClass();
                if (!CollectionUtils.isEmpty(aidSet)) {
                    Aweme mAweme = searchPhotosAlbumForLynx.getMAweme();
                    if (mAweme != null) {
                        aid = mAweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(aidSet, aid)) {
                        InterfaceC872040Y2t interfaceC872040Y2t3 = searchPhotosAlbumForLynx.g;
                        if (interfaceC872040Y2t3 != null) {
                            interfaceC872040Y2t3.LJIIIZ();
                        }
                        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = searchPhotosAlbumForLynx.e;
                        if (searchSlidesPhotosAlbum != null) {
                            searchSlidesPhotosAlbum.LJIILIIL();
                        }
                        C1660070tBy c1660070tBy = searchPhotosAlbumForLynx.f;
                        if (c1660070tBy != null) {
                            c1660070tBy.LJIIZILJ();
                        }
                        searchPhotosAlbumForLynx.LJJIIZ();
                        Aweme mAweme2 = searchPhotosAlbumForLynx.getMAweme();
                        if (mAweme2 != null) {
                            mAweme2.setSearchRecalled(true);
                        }
                        searchPhotosAlbumForLynx.LJJI("recallvideo", new HashMap());
                    }
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.LJIILJJIL(r6)
            if (r0 == 0) goto Lc
            return
        Lc:
            X.0Y2t r0 = r5.g
            if (r0 == 0) goto L13
            r0.LJIIIZ()
        L13:
            com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r0 = r5.getMScrollStateObserver()
            if (r0 == 0) goto L1c
            r0.LJIIIZ()
        L1c:
            X.0YQh r0 = X.C878160YQh.LIZ
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.ref.WeakReference<com.ss.android.ugc.aweme.search.mob.ItemMobParam>> r4 = X.C878160YQh.LJJJJ
            java.lang.String r2 = r6.getAid()
            if (r2 != 0) goto L2b
            java.lang.String r2 = ""
        L2b:
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r5.h
            r3 = 0
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r0.x
        L34:
            r1.<init>(r0)
            r4.put(r2, r1)
            r5.setMAweme(r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getMAweme()
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData r0 = r0.getSearchLogData()
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getMAweme()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData r2 = r0.getSearchLogData()
            if (r2 == 0) goto L93
        L55:
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r5.h
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r0.x
            if (r0 == 0) goto Lae
            java.lang.String r1 = r0.LJJIIZI
        L5f:
            java.lang.String r0 = "token_type"
            r2.LJ(r0, r1)
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r5.h
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r0.x
            if (r0 == 0) goto Lac
            java.lang.String r1 = r0.LJJ
        L6e:
            java.lang.String r0 = "list_result_type"
            r2.LJ(r0, r1)
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r5.h
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r0.x
            if (r0 == 0) goto Laa
            kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String> r0 = r0.LJIL
            if (r0 == 0) goto Laa
            java.lang.Object r1 = r0.invoke(r6)
        L83:
            java.lang.String r0 = "search_result_id"
            r2.LJ(r0, r1)
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r5.h
            if (r0 == 0) goto L8e
            java.lang.String r3 = r0.z
        L8e:
            java.lang.String r0 = "list_item_id"
            r2.LJ(r0, r3)
        L93:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getMAweme()
            if (r0 == 0) goto L9c
            r0.setSearchLogData(r2)
        L9c:
            r5.LJIIJJI(r6)
            X.0Y4H r2 = new X.0Y4H
            r2.<init>()
            r0 = 100
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZJ(r0, r2)
            return
        Laa:
            r1 = r3
            goto L83
        Lac:
            r1 = r3
            goto L6e
        Lae:
            r1 = r3
            goto L5f
        Lb0:
            r2 = r3
            goto L93
        Lb2:
            com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData r2 = new com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData
            r2.<init>()
            goto L55
        Lb8:
            r0 = r3
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx.LJIILLIIL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        InterfaceC872170Y3g interfaceC872170Y3g;
        String aid;
        LJJI("ended", new HashMap());
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            interfaceC872170Y3g.LIZJ(aid);
        }
        if (this.y) {
            LJJII();
            LJJIIJZLJL((int) (this.z * 1000), false);
            C1660070tBy searchSlidesPhotosAlbumNew = getSearchSlidesPhotosAlbumNew();
            if (searchSlidesPhotosAlbumNew != null) {
                searchSlidesPhotosAlbumNew.LJIIJJI(0);
            }
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = getSearchSlidesPhotosAlbum();
            if (searchSlidesPhotosAlbum != null) {
                searchSlidesPhotosAlbum.LJIIIZ(0);
            }
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = getSearchSlidesPhotosAlbum();
            if (searchSlidesPhotosAlbum2 != null) {
                searchSlidesPhotosAlbum2.LJIIIIZZ();
            }
            C1660070tBy searchSlidesPhotosAlbumNew2 = getSearchSlidesPhotosAlbumNew();
            if (searchSlidesPhotosAlbumNew2 != null) {
                searchSlidesPhotosAlbumNew2.LJIIIZ();
            }
            this.B = false;
            EventBusWrapper.post(new C883320YeF(4, "SearchPhotosAlbumForLynx", 0));
            return;
        }
        if (!((Boolean) StaggerAutoPlayLynxBugFix.LIZ.getValue()).booleanValue()) {
            return;
        }
        EventBusWrapper.post(new C883320YeF(4, "SearchPhotosAlbumForLynx", 0));
    }

    public final void setDisableAutoPlayStart(boolean z) {
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver;
        Integer numValueOf;
        Integer numValueOf2;
        ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
        Integer numValueOf3 = null;
        if (mScrollStateObserver instanceof SearchAutoPlayScrollStateObserver) {
            searchAutoPlayScrollStateObserver = (SearchAutoPlayScrollStateObserver) mScrollStateObserver;
        } else {
            searchAutoPlayScrollStateObserver = null;
        }
        String strLIZ = C0YYD.LIZ(getMAweme());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setDisableAutoPlayStart] disableAutoPlayStart:");
        sb.append(z);
        sb.append(" obs:");
        if (searchAutoPlayScrollStateObserver != null) {
            numValueOf = Integer.valueOf(searchAutoPlayScrollStateObserver.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" mScrollStateObserver:");
        ScrollStateObserver mScrollStateObserver2 = getMScrollStateObserver();
        if (mScrollStateObserver2 != null) {
            numValueOf2 = Integer.valueOf(mScrollStateObserver2.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" searchSlidesPhotosAlbumNew:");
        C1660070tBy c1660070tBy = this.f;
        if (c1660070tBy != null) {
            numValueOf3 = Integer.valueOf(c1660070tBy.hashCode());
        }
        sb.append(numValueOf3);
        sb.append(' ');
        sb.append(strLIZ);
        C1181120gjT.LIZ("PhotosAlbumForLynx", StringBuilderCache.release(sb));
        if (searchAutoPlayScrollStateObserver != null) {
            searchAutoPlayScrollStateObserver.q = z;
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.e;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIJJI(false);
        }
        C1660070tBy c1660070tBy2 = this.f;
        if (c1660070tBy2 != null) {
            c1660070tBy2.LJIILJJIL(false);
        }
    }

    public void setLogExtra(HashMap<String, Object> logExtra) {
        String str;
        ItemMobParam itemMobParam;
        SearchVideoDataProvider searchVideoDataProvider;
        ItemMobParam itemMobParam2;
        ItemMobParam itemMobParam3;
        ItemMobParam itemMobParam4;
        SearchVideoDataProvider searchVideoDataProvider2;
        ItemMobParam itemMobParam5;
        final String str2;
        ItemMobParam itemMobParam6;
        ItemMobParam itemMobParam7;
        Map<String, ? extends Object> map;
        ItemMobParam itemMobParam8;
        ItemMobParam itemMobParam9;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap map2 = new HashMap();
        Iterator<Map.Entry<String, Object>> it = logExtra.entrySet().iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Object> next = it.next();
            if (next.getValue() != null) {
                if (next.getValue() instanceof JavaOnlyMap) {
                    map2.put(next.getKey(), GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), next.getValue()));
                } else {
                    map2.put(next.getKey(), String.valueOf(next.getValue()));
                    if (Intrinsics.areEqual("enter_from", next.getKey())) {
                        SearchVideoDataProvider searchVideoDataProvider3 = this.h;
                        if (searchVideoDataProvider3 != null && (itemMobParam9 = searchVideoDataProvider3.x) != null) {
                            String str3 = (String) map2.get("enter_from");
                            if (str3 != null) {
                                str = str3;
                            }
                            itemMobParam9.LJII = str;
                        }
                        map2.remove("enter_from");
                    }
                }
            }
        }
        String desc = null;
        if (SearchLynxAlbumBtmEnableSettings.isOpen() && map2.keySet().contains("btm") && (str2 = (String) map2.get("btm")) != null) {
            SearchVideoDataProvider searchVideoDataProvider4 = this.h;
            if (searchVideoDataProvider4 != null && (itemMobParam8 = searchVideoDataProvider4.x) != null) {
                itemMobParam8.LJJLJLI = str2;
            }
            map2.remove("btm");
            SearchVideoDataProvider searchVideoDataProvider5 = this.h;
            if (searchVideoDataProvider5 == null || (itemMobParam7 = searchVideoDataProvider5.x) == null || (map = itemMobParam7.LJJLJ) == null || map.isEmpty()) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    SearchVideoDataProvider dataProvider = getDataProvider();
                    if (dataProvider != null && (itemMobParam6 = dataProvider.x) != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((View) this);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        itemMobParam6.LJJLJ = btmSDK.createReportParams(str2, pageFinderVia);
                    }
                } else {
                    addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0XmG
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                            ItemMobParam itemMobParam10;
                            this.removeOnAttachStateChangeListener(this);
                            SearchVideoDataProvider dataProvider2 = this.getDataProvider();
                            if (dataProvider2 != null && (itemMobParam10 = dataProvider2.x) != null) {
                                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                                String str4 = str2;
                                PageFinder pageFinderVia2 = PageFinder.via((View) this);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                                itemMobParam10.LJJLJ = btmSDK2.createReportParams(str4, pageFinderVia2);
                            }
                        }
                    });
                }
            }
        }
        if (map2.keySet().contains("request_id") && (searchVideoDataProvider2 = this.h) != null && (itemMobParam5 = searchVideoDataProvider2.x) != null) {
            String str4 = (String) map2.get("request_id");
            if (str4 == null) {
                str4 = "";
            }
            itemMobParam5.LJIILJJIL = str4;
        }
        StringBuilder sb = StringBuilderCache.get();
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            desc = mAweme.getDesc();
        }
        sb.append(desc);
        sb.append(" setLogExtra: ");
        sb.append(map2);
        StringBuilderCache.release(sb);
        if (map2.keySet().contains("search_result_id")) {
            SearchVideoDataProvider searchVideoDataProvider6 = this.h;
            if (searchVideoDataProvider6 != null) {
                String str5 = (String) map2.get("search_result_id");
                if (str5 == null) {
                    str5 = "";
                }
                searchVideoDataProvider6.LJIIIZ(str5);
            }
            map2.remove("search_result_id");
        }
        if (map2.keySet().contains("list_item_id")) {
            SearchVideoDataProvider searchVideoDataProvider7 = this.h;
            if (searchVideoDataProvider7 != null) {
                String str6 = (String) map2.get("list_item_id");
                if (str6 == null) {
                    str6 = "";
                }
                searchVideoDataProvider7.LJI(str6);
            }
            map2.remove("list_item_id");
        }
        if (map2.keySet().contains("list_result_type")) {
            SearchVideoDataProvider searchVideoDataProvider8 = this.h;
            if (searchVideoDataProvider8 != null && (itemMobParam4 = searchVideoDataProvider8.x) != null) {
                String str7 = (String) map2.get("list_result_type");
                if (str7 == null) {
                    str7 = "";
                }
                itemMobParam4.LJJ = str7;
            }
            map2.remove("list_result_type");
        }
        if (map2.keySet().contains("search_params")) {
            SearchVideoDataProvider searchVideoDataProvider9 = this.h;
            if (searchVideoDataProvider9 != null && (itemMobParam3 = searchVideoDataProvider9.x) != null) {
                String str8 = (String) map2.get("search_params");
                if (str8 == null) {
                    str8 = "";
                }
                itemMobParam3.LJIILIIL = str8;
            }
            map2.remove("search_params");
        }
        if (map2.keySet().contains("token_type") && (searchVideoDataProvider = this.h) != null && (itemMobParam2 = searchVideoDataProvider.x) != null) {
            String str9 = (String) map2.get("token_type");
            if (str9 != null) {
                str = str9;
            }
            itemMobParam2.LJJIIZI = str;
        }
        SearchVideoDataProvider searchVideoDataProvider10 = this.h;
        if (searchVideoDataProvider10 != null && (itemMobParam = searchVideoDataProvider10.x) != null) {
            itemMobParam.LJJIIJZLJL = map2;
        }
    }

    public void setSessionId(int i) {
        final String str;
        ItemMobParam itemMobParam;
        SearchVideoDataProvider searchVideoDataProvider;
        ItemMobParam itemMobParam2;
        ItemMobParam itemMobParam3;
        Map<String, ? extends Object> map;
        String str2;
        String str3;
        ItemMobParam itemMobParam4;
        String str4;
        ItemMobParam itemMobParam5;
        ItemMobParam itemMobParam6;
        String str5;
        ItemMobParam itemMobParam7;
        InterfaceC872110Y3a interfaceC872110Y3a;
        List<Aweme> awemeList;
        String strLIZIZ;
        C0Y9X c0y9x;
        int iIntValue;
        ItemMobParam itemMobParam8;
        setLynxSessionId(i);
        SearchVideoDataProvider searchVideoDataProvider2 = this.h;
        if (searchVideoDataProvider2 != null) {
            searchVideoDataProvider2.LJIIJ(i);
        }
        SearchVideoDataProvider searchVideoDataProvider3 = this.h;
        Map<String, String> map2 = null;
        if (searchVideoDataProvider3 != null && (itemMobParam8 = searchVideoDataProvider3.x) != null) {
            str = itemMobParam8.LJJLJLI;
        } else {
            str = null;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (!this.D) {
            if (c0yd0LIZIZ != null) {
                DynamicPatch dynamicPatch = c0yd0LIZIZ.LIZ;
                if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                    Integer index = getIndex();
                    if (index != null && (iIntValue = index.intValue()) < awemeList.size()) {
                        Aweme aweme = awemeList.get(iIntValue);
                        Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
                        bind(aweme);
                    }
                    SearchVideoDataProvider searchVideoDataProvider4 = this.h;
                    if (searchVideoDataProvider4 != null) {
                        strLIZIZ = searchVideoDataProvider4.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    c0yd0LIZIZ.LIZJ = strLIZIZ;
                    ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
                    if ((mScrollStateObserver instanceof C0Y9X) && (c0y9x = (C0Y9X) mScrollStateObserver) != null) {
                        c0y9x.j = !C882290Yca.LIZJ(c0yd0LIZIZ);
                    }
                }
                c0yd0LIZIZ.LJ = new WeakReference<>(this);
            }
        } else if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
        InterfaceC872040Y2t interfaceC872040Y2t = this.g;
        if (interfaceC872040Y2t != null && c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(interfaceC872040Y2t));
        }
        SearchVideoDataProvider searchVideoDataProvider5 = this.h;
        if (searchVideoDataProvider5 != null && (interfaceC872110Y3a = searchVideoDataProvider5.o) != null) {
            if (c0yd0LIZIZ != null) {
                c0yd0LIZIZ.LJI = new WeakReference<>(interfaceC872110Y3a);
                itemMobParam = c0yd0LIZIZ.LIZLLL;
            }
            itemMobParam = null;
        } else if (c0yd0LIZIZ != null) {
            itemMobParam = c0yd0LIZIZ.LIZLLL;
        } else {
            itemMobParam = null;
        }
        SearchVideoDataProvider searchVideoDataProvider6 = this.h;
        if (searchVideoDataProvider6 != null && (itemMobParam7 = searchVideoDataProvider6.x) != null) {
            map2 = itemMobParam7.LJJIIJZLJL;
        }
        if (itemMobParam != null) {
            if (map2 != null) {
                itemMobParam.LJJIIJZLJL = map2;
            }
            SearchVideoDataProvider searchVideoDataProvider7 = this.h;
            if (searchVideoDataProvider7 != null && (itemMobParam6 = searchVideoDataProvider7.x) != null && (str5 = itemMobParam6.LJII) != null) {
                itemMobParam.LJII = str5;
            }
            SearchVideoDataProvider searchVideoDataProvider8 = this.h;
            if (searchVideoDataProvider8 != null) {
                ItemMobParam itemMobParam9 = searchVideoDataProvider8.x;
                String str6 = "";
                if (itemMobParam9 == null || (str2 = itemMobParam9.LJJ) == null) {
                    str2 = "";
                }
                itemMobParam.LJJ = str2;
                SearchVideoDataProvider searchVideoDataProvider9 = this.h;
                if (searchVideoDataProvider9 == null || (itemMobParam5 = searchVideoDataProvider9.x) == null || (str3 = itemMobParam5.LJIILIIL) == null) {
                    str3 = "";
                }
                itemMobParam.LJIILIIL = str3;
                itemMobParam.LJJIFFI = new ALambdaS905S0100000_21(this, 252);
                itemMobParam.LJIL = new ALambdaS905S0100000_21(this, 253);
                SearchVideoDataProvider searchVideoDataProvider10 = this.h;
                if (searchVideoDataProvider10 != null && (itemMobParam4 = searchVideoDataProvider10.x) != null && (str4 = itemMobParam4.LJJIIZI) != null) {
                    str6 = str4;
                }
                itemMobParam.LJJIIZI = str6;
                searchVideoDataProvider8.x = itemMobParam;
            }
            if (SearchLynxAlbumBtmEnableSettings.isOpen() && (((searchVideoDataProvider = this.h) == null || (itemMobParam3 = searchVideoDataProvider.x) == null || (map = itemMobParam3.LJJLJ) == null || map.isEmpty()) && str != null)) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    SearchVideoDataProvider dataProvider = getDataProvider();
                    if (dataProvider != null && (itemMobParam2 = dataProvider.x) != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((View) this);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        itemMobParam2.LJJLJ = btmSDK.createReportParams(str, pageFinderVia);
                    }
                } else {
                    addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0XmH
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                            ItemMobParam itemMobParam10;
                            this.removeOnAttachStateChangeListener(this);
                            SearchVideoDataProvider dataProvider2 = this.getDataProvider();
                            if (dataProvider2 != null && (itemMobParam10 = dataProvider2.x) != null) {
                                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                                String str7 = str;
                                PageFinder pageFinderVia2 = PageFinder.via((View) this);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                                itemMobParam10.LJJLJ = btmSDK2.createReportParams(str7, pageFinderVia2);
                            }
                        }
                    });
                }
            }
        }
        C0Y4F c0y4f = this.s;
        if (c0y4f != null) {
            setAwemeIndex(c0y4f);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        EventBusWrapper.unregister(this);
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        EventBusWrapper.register(this);
    }

    public final void LJJI(String str, Map<String, ? extends Object> map) {
        if (LJIL(str)) {
            this.k.contains(str);
            this.l = str;
            Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.j;
            if (function2 != null) {
                function2.invoke(str, map);
            }
        }
    }

    public final void LJJIIJZLJL(int i, boolean z) {
        IPlayerManager iPlayerManager;
        Long lValueOf;
        SearchVideoDataProvider searchVideoDataProvider = this.h;
        if (searchVideoDataProvider != null && searchVideoDataProvider.r != null) {
            if (searchVideoDataProvider != null && (iPlayerManager = searchVideoDataProvider.r) != null && (lValueOf = Long.valueOf(iPlayerManager.getDuration())) != null) {
                long jLongValue = lValueOf.longValue();
                C0YWY mPlayVideoHelper = getMPlayVideoHelper();
                if (mPlayVideoHelper != null) {
                    mPlayVideoHelper.LJIIL((float) ((i * 100.0d) / jLongValue));
                }
                this.f13729t = -1;
            }
            if (z) {
                LJJIIJ();
                return;
            } else {
                LJJII();
                return;
            }
        }
        this.f13729t = i;
        this.u = z;
        LJJIIJ();
    }

    @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        long currentPosition;
        IPlayerManager iPlayerManager;
        LJJI("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Long.valueOf(j)), TuplesKt.to("duration", Long.valueOf(j2))));
        this.x.setValue(new MusicProgressParams(str, j, j2));
        if (this.y) {
            SearchVideoDataProvider searchVideoDataProvider = this.h;
            if (searchVideoDataProvider != null && (iPlayerManager = searchVideoDataProvider.r) != null) {
                currentPosition = iPlayerManager.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            float f = 1000;
            if (currentPosition > (this.z + this.A) * f) {
                LJJII();
                LJJIIJZLJL((int) (this.z * f), false);
                C1660070tBy searchSlidesPhotosAlbumNew = getSearchSlidesPhotosAlbumNew();
                if (searchSlidesPhotosAlbumNew != null) {
                    searchSlidesPhotosAlbumNew.LJIIJJI(0);
                }
                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = getSearchSlidesPhotosAlbum();
                if (searchSlidesPhotosAlbum != null) {
                    searchSlidesPhotosAlbum.LJIIIZ(0);
                }
                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = getSearchSlidesPhotosAlbum();
                if (searchSlidesPhotosAlbum2 != null) {
                    searchSlidesPhotosAlbum2.LJIIIIZZ();
                }
                C1660070tBy searchSlidesPhotosAlbumNew2 = getSearchSlidesPhotosAlbumNew();
                if (searchSlidesPhotosAlbumNew2 != null) {
                    searchSlidesPhotosAlbumNew2.LJIIIZ();
                }
                this.B = false;
                EventBusWrapper.post(new C883320YeF(4, "SearchPhotosAlbumForLynx", 0));
            }
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }
}
