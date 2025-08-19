package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.video;

import X.C01VX;
import X.C0LOC;
import X.C0OD8;
import X.C0YVD;
import X.C1301750js2;
import X.C20183213rP;
import X.C20185213rj;
import X.C20185313rk;
import X.C202511145q;
import X.C410170Fvw;
import X.C594360NCt;
import Y.AFunctionS472S0100000_40;
import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoPlayerPoolManager;
import com.bytedance.android.shopping.api.video.IECVideoViewHelper;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.utils.VideoHorizontalTypeKt;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECPlayerPoolManager;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECSimVideoPlayer;
import com.ss.android.ugc.aweme.commerce.sdk.videosession.VideoPlayView;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECHostVideo implements IECVideoHostService {
    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final IECVideoPlayerPoolManager getECVideoPlayerPoolManager() {
        return ECPlayerPoolManager.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void setAutoAudioFocusEnable(boolean z) {
        C01VX.LIZ().setAutoAudioFocus(z);
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final IECVideoPlayer getECVideoPlayer(SimPlayerStrategyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new ECSimVideoPlayer(config);
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final IECVideoViewHelper getECVideoViewHelper(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return new C0OD8(container);
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void resumeVideo(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C20185213rj.LIZ.getClass();
        C20185213rj.LIZ(sessionId);
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final int getAwemeVideoScaleType(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Aweme awemeLIZJ = C410170Fvw.LIZJ(awemeId);
        if (awemeLIZJ != null) {
            return VideoHorizontalTypeKt.LIZ(awemeLIZJ);
        }
        return 0;
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final Long getDuration(String videoId) {
        Video video;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Aweme awemeLIZIZ = C410170Fvw.LIZIZ(videoId);
        if (awemeLIZIZ != null && (video = awemeLIZIZ.getVideo()) != null) {
            return Long.valueOf(video.getDuration());
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void pauseVideo(String sessionId) {
        VideoPlayView videoPlayView;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C20185213rj.LIZ.getClass();
        C20185313rk c20185313rk = C20185213rj.LIZIZ.get(sessionId);
        if (c20185313rk != null && (videoPlayView = c20185313rk.LIZLLL) != null) {
            videoPlayView.LIZIZ();
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final boolean hasVideoDataInCache(String id) {
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        if (TextUtils.isEmpty(id) || (awemeLIZIZ = C410170Fvw.LIZIZ(id)) == null || awemeLIZIZ.getVideo() == null) {
            return false;
        }
        if (awemeLIZIZ.getAwemeType() != 0 && awemeLIZIZ.getAwemeType() != 53) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void endVideo(String sessionId) {
        VideoPlayView videoPlayView;
        IPlayerManager iPlayerManager;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C20185213rj.LIZ.getClass();
        HashMap<String, C20185313rk> map = C20185213rj.LIZIZ;
        C20185313rk c20185313rk = map.get(sessionId);
        if (c20185313rk != null && (videoPlayView = c20185313rk.LIZLLL) != null) {
            videoPlayView.LIZIZ();
            C20183213rP c20183213rP = videoPlayView.c;
            if (c20183213rP != null && (iPlayerManager = c20183213rP.LIZLLL) != null && iPlayerManager.LJIL(c20183213rP.LIZ) && 1 != 0) {
                iPlayerManager.setOnUIPlayListener(null);
            }
            C20183213rP c20183213rP2 = videoPlayView.c;
            if (c20183213rP2 != null) {
                IPlayerManager iPlayerManager2 = c20183213rP2.LIZLLL;
                if (iPlayerManager2 != null) {
                    iPlayerManager2.release();
                }
                int i = C0YVD.LIZJ;
                C0LOC.LIZ.LIZIZ(c20183213rP2.LIZLLL);
            }
        }
        map.remove(sessionId);
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final Observable<Boolean> getVideoDataToCacheByIds(List<String> idList) {
        Intrinsics.checkNotNullParameter(idList, "idList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : idList) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str) && C410170Fvw.LIZIZ(str) == null) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            C594360NCt.LIZ.getClass();
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
            VideoApi.LIZ.getClass();
            Observable<BatchDetailList> observableObserveOn = C1301750js2.LIZIZ.getVideosDetail(strJoinToString$default).subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            Observable map = observableObserveOn.map(new AFunctionS472S0100000_40((ECHostVideo$getVideoDataToCacheByIds$2$1) new Function1<BatchDetailList, Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.video.ECHostVideo$getVideoDataToCacheByIds$2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(BatchDetailList batchDetailList) {
                    boolean z;
                    BatchDetailList it = batchDetailList;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Aweme> items = it.getItems();
                    if (items != null) {
                        Iterator<T> it2 = items.iterator();
                        while (it2.hasNext()) {
                            C410170Fvw.LIZ((Aweme) it2.next());
                        }
                    }
                    List<Aweme> items2 = it.getItems();
                    if (items2 != null && !items2.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return Boolean.valueOf(!z);
                }
            }, 6));
            if (map != null) {
                return map;
            }
        }
        Observable<Boolean> observableJust = Observable.just(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void cacheAweme(String str, String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (str == null || C410170Fvw.LIZ.get(awemeId) != null) {
            return;
        }
        C410170Fvw.LIZ((Aweme) GsonProtectorUtils.fromJson(new Gson(), str, Aweme.class));
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void changeAwemeSource(String sessionId, String awemeId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Aweme awemeLIZJ = C410170Fvw.LIZJ(awemeId);
        if (awemeLIZJ != null) {
            C20185213rj.LIZ.getClass();
            C20185313rk c20185313rk = C20185213rj.LIZIZ.get(sessionId);
            if (c20185313rk != null) {
                c20185313rk.LIZ(awemeLIZJ);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void muteVideo(String sessionsId, boolean z) {
        VideoPlayView videoPlayView;
        C20183213rP c20183213rP;
        IPlayerManager iPlayerManager;
        VideoPlayView videoPlayView2;
        C20183213rP c20183213rP2;
        IPlayerManager iPlayerManager2;
        Intrinsics.checkNotNullParameter(sessionsId, "sessionsId");
        C20185213rj.LIZ.getClass();
        if (z) {
            C20185313rk c20185313rk = C20185213rj.LIZIZ.get(sessionsId);
            if (c20185313rk != null && (videoPlayView2 = c20185313rk.LIZLLL) != null && (c20183213rP2 = videoPlayView2.c) != null && (iPlayerManager2 = c20183213rP2.LIZLLL) != null) {
                iPlayerManager2.LJFF();
                return;
            }
            return;
        }
        C20185313rk c20185313rk2 = C20185213rj.LIZIZ.get(sessionsId);
        if (c20185313rk2 == null || (videoPlayView = c20185313rk2.LIZLLL) == null || (c20183213rP = videoPlayView.c) == null || (iPlayerManager = c20183213rP.LIZLLL) == null) {
            return;
        }
        iPlayerManager.LJLJLJ();
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void detachVideo(String sessionId, ViewGroup viewGroup) {
        ViewParent parent;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        C20185213rj.LIZ.getClass();
        C20185313rk c20185313rk = C20185213rj.LIZIZ.get(sessionId);
        if (c20185313rk != null) {
            VideoPlayView videoPlayView = c20185313rk.LIZLLL;
            ViewParent parent2 = null;
            if (videoPlayView != null) {
                parent = videoPlayView.getParent();
            } else {
                parent = null;
            }
            if (Intrinsics.areEqual(viewGroup, parent)) {
                VideoPlayView videoPlayView2 = c20185313rk.LIZLLL;
                if (videoPlayView2 != null) {
                    videoPlayView2.LIZIZ();
                }
                VideoPlayView videoPlayView3 = c20185313rk.LIZLLL;
                if (videoPlayView3 != null) {
                    parent2 = videoPlayView3.getParent();
                }
                if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void replayAwemeSource(String sessionId, String awemeId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Aweme awemeLIZJ = C410170Fvw.LIZJ(awemeId);
        if (awemeLIZJ != null) {
            C20185213rj.LIZ.getClass();
            C20185313rk c20185313rk = C20185213rj.LIZIZ.get(sessionId);
            if (c20185313rk != null) {
                VideoPlayView videoPlayView = c20185313rk.LIZLLL;
                if (videoPlayView != null && videoPlayView.getParent() != null) {
                    Function0<Unit> function0 = c20185313rk.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    VideoPlayView videoPlayView2 = c20185313rk.LIZLLL;
                    if (videoPlayView2 != null) {
                        videoPlayView2.LJFF(awemeLIZJ);
                        videoPlayView2.LIZJ();
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("texture view is not attached yet");
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void checkAndInsureVideoSurface(Context context, String awemeId, String sessionId) {
        KeepSurfaceTextureView textureView;
        IPlayerManager playerManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C20185213rj.LIZ.getClass();
        C20185313rk c20185313rkLIZIZ = C20185213rj.LIZIZ(sessionId);
        Surface surface = null;
        if (c20185313rkLIZIZ != null) {
            VideoPlayView videoPlayView = c20185313rkLIZIZ.LIZLLL;
            if (videoPlayView != null) {
                textureView = videoPlayView.getTextureView();
            } else {
                textureView = null;
                if (c20185313rkLIZIZ == null) {
                    return;
                }
            }
            VideoPlayView videoPlayView2 = c20185313rkLIZIZ.LIZLLL;
            if (videoPlayView2 != null && (playerManager = videoPlayView2.getPlayerManager()) != null) {
                if (textureView != null) {
                    surface = textureView.getSurface();
                }
                playerManager.setSurface(surface);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void enterDetail(Context context, String awemeId, String sessionId, String searchParams, String str, ViewGroup viewGroup, LifecycleOwner lifecycleOwner, final Function0<Unit> exitCallback) {
        final KeepSurfaceTextureView textureView;
        final IPlayerManager playerManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(exitCallback, "exitCallback");
        Aweme awemeLIZJ = C410170Fvw.LIZJ(awemeId);
        if (awemeLIZJ == null) {
            return;
        }
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        detailFeedParam.setAid(awemeId);
        if (str != null) {
            detailFeedParam.setTracker(str);
        }
        VideoViewLocation videoViewLocation = new VideoViewLocation();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr);
        videoViewLocation.x = iArr[0];
        videoViewLocation.y = iArr[1];
        videoViewLocation.width = viewGroup.getWidth();
        videoViewLocation.height = viewGroup.getHeight();
        videoViewLocation.aid = awemeId;
        videoViewLocation.oneOff = false;
        videoViewLocation.token = System.currentTimeMillis();
        VideoViewLocation.aweme = C410170Fvw.LIZJ(awemeId);
        videoViewLocation.transitionDuration = CameraPositionSearchWaitTime.DEFAULT;
        C20185213rj.LIZ.getClass();
        C20185313rk c20185313rkLIZIZ = C20185213rj.LIZIZ(sessionId);
        if (c20185313rkLIZIZ != null) {
            VideoPlayView videoPlayView = c20185313rkLIZIZ.LIZLLL;
            if (videoPlayView != null) {
                textureView = videoPlayView.getTextureView();
            } else {
                textureView = null;
                if (c20185313rkLIZIZ == null) {
                    return;
                }
            }
            VideoPlayView videoPlayView2 = c20185313rkLIZIZ.LIZLLL;
            if (videoPlayView2 != null && (playerManager = videoPlayView2.getPlayerManager()) != null) {
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.animConfig(new C202511145q(videoViewLocation, playerManager));
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute.listener(new IDetailFeedListener() { // from class: X.0XzQ
                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void onExit() {
                        IDetailFeedListener.DefaultImpls.onExit(this);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void LJLIIL(Aweme aweme) {
                        IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void O1(DetailDataEvent detailDataEvent) {
                        IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void LJIIJ(Aweme aweme) {
                        Surface surface;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        IPlayerManager iPlayerManager = playerManager;
                        KeepSurfaceTextureView keepSurfaceTextureView = textureView;
                        if (keepSurfaceTextureView != null) {
                            surface = keepSurfaceTextureView.getSurface();
                        } else {
                            surface = null;
                        }
                        iPlayerManager.setSurface(surface);
                        playerManager.resumePlay();
                        exitCallback.invoke();
                    }
                }, null);
                detailFeedRouterBuildRoute.continuePlay(playerManager, -1L);
                detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, CollectionsKt__CollectionsJVMKt.listOf(awemeLIZJ));
                detailFeedRouterBuildRoute.withParam("search_params", searchParams);
                detailFeedRouterBuildRoute.withParam("direct_transmit_search_params", ProfileManager.VERSION);
                detailFeedRouterBuildRoute.open();
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    public final void enterDetailWithAwemeList(Context context, List<String> awemeIds, String sessionId, String searchParams, String str, ViewGroup viewGroup, LifecycleOwner lifecycleOwner, String str2, final Function1<? super String, Unit> exitCallback) {
        final KeepSurfaceTextureView textureView;
        final IPlayerManager playerManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeIds, "awemeIds");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(exitCallback, "exitCallback");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = awemeIds.iterator();
        while (it.hasNext()) {
            Aweme awemeLIZJ = C410170Fvw.LIZJ((String) it.next());
            if (awemeLIZJ != null) {
                arrayList.add(awemeLIZJ);
            }
        }
        String str3 = (String) CollectionsKt___CollectionsKt.first((List) awemeIds);
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        detailFeedParam.setAid(str3);
        if (str != null) {
            detailFeedParam.setTracker(str);
        }
        detailFeedParam.setSourceBtmToken(str2);
        VideoViewLocation videoViewLocation = new VideoViewLocation();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr);
        videoViewLocation.x = iArr[0];
        videoViewLocation.y = iArr[1];
        videoViewLocation.width = viewGroup.getWidth();
        videoViewLocation.height = viewGroup.getHeight();
        videoViewLocation.aid = str3;
        videoViewLocation.oneOff = false;
        videoViewLocation.token = System.currentTimeMillis();
        VideoViewLocation.aweme = C410170Fvw.LIZJ(str3);
        videoViewLocation.transitionDuration = CameraPositionSearchWaitTime.DEFAULT;
        C20185213rj.LIZ.getClass();
        C20185313rk c20185313rkLIZIZ = C20185213rj.LIZIZ(sessionId);
        if (c20185313rkLIZIZ != null) {
            VideoPlayView videoPlayView = c20185313rkLIZIZ.LIZLLL;
            if (videoPlayView != null) {
                textureView = videoPlayView.getTextureView();
            } else {
                textureView = null;
                if (c20185313rkLIZIZ == null) {
                    return;
                }
            }
            VideoPlayView videoPlayView2 = c20185313rkLIZIZ.LIZLLL;
            if (videoPlayView2 != null && (playerManager = videoPlayView2.getPlayerManager()) != null) {
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.animConfig(new C202511145q(videoViewLocation, playerManager));
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute.listener(new IDetailFeedListener() { // from class: X.0XzP
                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void onExit() {
                        IDetailFeedListener.DefaultImpls.onExit(this);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void LJLIIL(Aweme aweme) {
                        IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void O1(DetailDataEvent detailDataEvent) {
                        IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void LJIIJ(Aweme aweme) {
                        Surface surface;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        IPlayerManager iPlayerManager = playerManager;
                        KeepSurfaceTextureView keepSurfaceTextureView = textureView;
                        if (keepSurfaceTextureView != null) {
                            surface = keepSurfaceTextureView.getSurface();
                        } else {
                            surface = null;
                        }
                        iPlayerManager.setSurface(surface);
                        playerManager.resumePlay();
                        Function1<String, Unit> function1 = exitCallback;
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        function1.invoke(aid);
                    }
                }, null);
                detailFeedRouterBuildRoute.continuePlay(playerManager, -1L);
                detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, arrayList);
                detailFeedRouterBuildRoute.withParam("search_params", searchParams);
                detailFeedRouterBuildRoute.withParam("direct_transmit_search_params", ProfileManager.VERSION);
                detailFeedRouterBuildRoute.withParam("source_btm_token", str2);
                detailFeedRouterBuildRoute.open();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    @Override // com.bytedance.android.shopping.api.host.IECVideoHostService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean playVideo(android.content.Context r16, java.lang.String r17, java.lang.String r18, android.view.ViewGroup r19, boolean r20, boolean r21, boolean r22, final kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r23, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, com.bytedance.android.shopping.api.video.AVScene r25) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.video.ECHostVideo.playVideo(android.content.Context, java.lang.String, java.lang.String, android.view.ViewGroup, boolean, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, com.bytedance.android.shopping.api.video.AVScene):boolean");
    }
}
