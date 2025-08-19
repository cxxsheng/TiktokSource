package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedDataExtImpl;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.VideoViewLocationForCommonFeed;
import com.ss.android.ugc.aweme.lvideo.theater.newui.feed.TheaterFeedActivity;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import defpackage.z0;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes36.dex */
public class xbridge3_Creator_openPlatform_openEntertainmentVideoDetail {
    public static IDLXBridgeMethod create() {
        return new z0() { // from class: X.13rl
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                View engineView;
                InterfaceC20185713ro interfaceC20185713ro;
                ISimPlayer player;
                VideoViewLocationForCommonFeed videoViewLocationForCommonFeed;
                String str;
                String string;
                String str2;
                Gson gson;
                LynxView lynxView;
                InterfaceC20185513rm params = (InterfaceC20185513rm) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                View engineView2 = bridgeContext.getEngineView();
                String string2 = null;
                if ((!(engineView2 instanceof LynxView) || (lynxView = (LynxView) engineView2) == null || (engineView = lynxView.findViewByIdSelector(params.getComponentId())) == null) && (engineView = bridgeContext.getEngineView()) == null) {
                    return;
                }
                Context context = engineView.getContext();
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(params.getTargetawemeId());
                if (awemeById == null) {
                    C2386609Gr c2386609GrLJIILL = RelatedVideoServiceImpl.LIZ().LJIILL(params.getTargetawemeId());
                    if (c2386609GrLJIILL != null) {
                        awemeById = c2386609GrLJIILL.LIZ;
                    } else {
                        awemeById = null;
                    }
                }
                if (engineView instanceof InterfaceC20185713ro) {
                    interfaceC20185713ro = (InterfaceC20185713ro) engineView;
                } else {
                    Object parent = engineView.getParent();
                    if (parent instanceof View) {
                        View view = (View) parent;
                        while (view != 0) {
                            if (view instanceof InterfaceC20185713ro) {
                                interfaceC20185713ro = (InterfaceC20185713ro) view;
                                break;
                            }
                            Object parent2 = view.getParent();
                            if (!(parent2 instanceof View)) {
                                break;
                            } else {
                                view = (View) parent2;
                            }
                        }
                        interfaceC20185713ro = null;
                    } else {
                        interfaceC20185713ro = null;
                    }
                }
                if (!Intrinsics.areEqual(params.getAnimation(), "push") && awemeById != null) {
                    if (C1693080u3D.LIZLLL(awemeById) && !C1693080u3D.LJ(awemeById)) {
                        videoViewLocationForCommonFeed = null;
                    } else {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(engineView, iArr);
                        videoViewLocationForCommonFeed = new VideoViewLocationForCommonFeed();
                        videoViewLocationForCommonFeed.setX(iArr[0]);
                        videoViewLocationForCommonFeed.setY(iArr[1]);
                        videoViewLocationForCommonFeed.setWidth(engineView.getWidth());
                        videoViewLocationForCommonFeed.setHeight(engineView.getHeight());
                        videoViewLocationForCommonFeed.setAid(awemeById.getAid());
                        videoViewLocationForCommonFeed.setOneOff(true);
                        VideoViewLocationForCommonFeed.Companion.setAweme(awemeById);
                        videoViewLocationForCommonFeed.setToken(System.currentTimeMillis());
                    }
                    if (interfaceC20185713ro != null) {
                        player = interfaceC20185713ro.getPlayer();
                    } else {
                        player = null;
                    }
                } else {
                    player = null;
                    videoViewLocationForCommonFeed = null;
                }
                if (!Intrinsics.areEqual(params.getDetailType(), UGCMonitor.TYPE_VIDEO) && !Intrinsics.areEqual(params.getDetailType(), "entertainment")) {
                    if (!Intrinsics.areEqual(params.getDetailType(), "live") && !Intrinsics.areEqual(params.getDetailType(), "playback")) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -10, "detailType不合法", null, 4, null);
                        return;
                    } else if (interfaceC20185713ro != null) {
                        interfaceC20185713ro.LIZ();
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC20185613rn.class)), null, 2, null);
                        return;
                    } else {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -11, "没有找到文娱播放容器", null, 4, null);
                        return;
                    }
                }
                if (interfaceC20185713ro != null) {
                    interfaceC20185713ro.LIZ();
                }
                String str3 = "";
                if (player == null) {
                    String targetawemeId = params.getTargetawemeId();
                    if (targetawemeId == null) {
                        targetawemeId = "";
                    }
                    String targetawemeId2 = params.getTargetawemeId();
                    if (targetawemeId2 == null) {
                        targetawemeId2 = "";
                    }
                    C1351640lAV c1351640lAV = C1351650lAW.LIZ;
                    c1351640lAV.getClass();
                    Map<String, ISimPlayer> map = c1351640lAV.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(targetawemeId);
                    sb.append('_');
                    sb.append(targetawemeId2);
                    String strRelease = StringBuilderCache.release(sb);
                    HashMap map2 = (HashMap) map;
                    Object objCreatePlayer = map2.get(strRelease);
                    if (objCreatePlayer == null) {
                        objCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
                        map2.put(strRelease, objCreatePlayer);
                    }
                    player = (ISimPlayer) objCreatePlayer;
                }
                Intrinsics.checkNotNull(context);
                Bundle bundle = new Bundle();
                bundle.putString("id", params.getTargetawemeId());
                bundle.putString("aweme_id", params.getTargetawemeId());
                bundle.putString("album_id", params.getTargetAlbumId());
                Number targetCursor = params.getTargetCursor();
                if (targetCursor != null) {
                    string2 = targetCursor.toString();
                }
                bundle.putString("episode_cursor", string2);
                bundle.putString("refer", "hunter_video");
                bundle.putString("video_from", "hunter_video");
                if (Intrinsics.areEqual(params.getLoadmore(), Boolean.TRUE)) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                bundle.putString("forbid_load_more", str);
                bundle.putString("open_selection_panel", params.getOpenSelectionPanel());
                String animation = params.getAnimation();
                if (animation == null) {
                    animation = "";
                }
                bundle.putString("animation", animation);
                bundle.putString("entertainment_feed_type", params.getFeedType());
                String enterMethod = params.getEnterMethod();
                if (enterMethod == null) {
                    enterMethod = "";
                }
                bundle.putString("enter_method", enterMethod);
                String previousPage = params.getPreviousPage();
                if (previousPage == null) {
                    previousPage = "";
                }
                bundle.putString("previous_page", previousPage);
                Number enterScene = params.getEnterScene();
                if (enterScene == null || (string = enterScene.toString()) == null) {
                    string = "";
                }
                bundle.putString("enter_scene", string);
                Map<String, Object> logExtra = params.getLogExtra();
                if (logExtra != null) {
                    for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                        String string3 = entry.getValue().toString();
                        if (Intrinsics.areEqual(entry.getKey(), "search_params")) {
                            try {
                                gson = C1444660naX.LIZIZ;
                            } catch (Exception e) {
                                str2 = str3;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pl.js.OpenPlatformOpenEntertainmentVideoDetailMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("search params error: ");
                                sb2.append(e.getMessage());
                                ALog.i("openEntertainmentVideoDetail", StringBuilderCache.release(sb2));
                            }
                            if (gson == null || (string3 = gson.toJson(entry.getValue())) == null) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                                str3 = string3;
                            }
                        } else {
                            str2 = str3;
                            str3 = string3;
                        }
                        bundle.putString(entry.getKey(), str3);
                        str3 = str2;
                    }
                }
                Intrinsics.checkNotNullParameter(context, "context");
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                if (player != null) {
                    C1690670tzK c1690670tzKLIZIZ = C1690690tzM.LIZIZ(player);
                    detailFeedRouterBuildRoute.continuePlay(c1690670tzKLIZIZ, -1L);
                    if (videoViewLocationForCommonFeed != null) {
                        VideoViewLocation videoViewLocation = new VideoViewLocation();
                        videoViewLocation.x = videoViewLocationForCommonFeed.getX();
                        videoViewLocation.y = videoViewLocationForCommonFeed.getY();
                        videoViewLocation.width = videoViewLocationForCommonFeed.getWidth();
                        videoViewLocation.height = videoViewLocationForCommonFeed.getHeight();
                        videoViewLocation.aid = videoViewLocationForCommonFeed.getAid();
                        videoViewLocation.oneOff = videoViewLocationForCommonFeed.getOneOff();
                        videoViewLocation.transitionDuration = videoViewLocationForCommonFeed.getTransitionDuration();
                        videoViewLocation.token = videoViewLocationForCommonFeed.getToken();
                        VideoViewLocationForCommonFeed.Companion.getClass();
                        VideoViewLocation.aweme = VideoViewLocationForCommonFeed.aweme;
                        detailFeedRouterBuildRoute.animConfig(new C202510145p(videoViewLocation, c1690670tzKLIZIZ));
                    }
                }
                detailFeedRouterBuildRoute.withParam(bundle);
                if (Intrinsics.areEqual(params.getDetailType(), UGCMonitor.TYPE_VIDEO)) {
                    VideoViewLocationForCommonFeed.Companion.getClass();
                    Aweme aweme = VideoViewLocationForCommonFeed.aweme;
                    if (aweme != null) {
                        detailFeedRouterBuildRoute.dataExtension(DetailFeedDataExtImpl.class, CollectionsKt__CollectionsJVMKt.listOf(aweme));
                    }
                    detailFeedRouterBuildRoute.open();
                } else {
                    detailFeedRouterBuildRoute.open(TheaterFeedActivity.class);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC20185613rn.class)), null, 2, null);
            }
        };
    }
}
