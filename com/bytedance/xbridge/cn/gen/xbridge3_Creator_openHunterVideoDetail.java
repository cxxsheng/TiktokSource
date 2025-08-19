package com.bytedance.xbridge.cn.gen;

import X.AbstractC19816212Yj;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouterServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IDetailFeedRouterService;
import com.ss.android.ugc.aweme.feed.service.VideoViewLocationForCommonFeed;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes36.dex */
public class xbridge3_Creator_openHunterVideoDetail {
    public static IDLXBridgeMethod create() {
        return new AbstractC19816212Yj() { // from class: X.13rr
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                View engineView;
                VideoViewLocationForCommonFeed videoViewLocationForCommonFeed;
                Aweme aweme;
                String multiStreamData;
                String multiStreamData2;
                StreamUrl streamUrl;
                StreamUrl streamUrl2;
                IDetailFeedRouterService iDetailFeedRouterServiceLIZ;
                Aweme aweme2;
                Aweme aweme3;
                LynxView lynxView;
                InterfaceC19816112Yi params = (InterfaceC19816112Yi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                View engineView2 = bridgeContext.getEngineView();
                String aid = null;
                if ((!(engineView2 instanceof LynxView) || (lynxView = (LynxView) engineView2) == null || (engineView = lynxView.findViewByIdSelector(params.getComponentId())) == null) && (engineView = bridgeContext.getEngineView()) == null) {
                    return;
                }
                Context context = engineView.getContext();
                HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
                String cacheKey = params.getCacheKey();
                hunterDataManager.getClass();
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                C1682780tmb c1682780tmb = HunterDataManager.LIZ;
                c1682780tmb.getClass();
                List<? extends Aweme> list = (List) ((HashMap) c1682780tmb.LIZ).get(cacheKey);
                if (!Intrinsics.areEqual(params.getAnimation(), "push")) {
                    if (list != null && (aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, params.getAwemeIndex().intValue())) != null) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(engineView, iArr);
                        videoViewLocationForCommonFeed = new VideoViewLocationForCommonFeed();
                        videoViewLocationForCommonFeed.setX(iArr[0]);
                        videoViewLocationForCommonFeed.setY(iArr[1]);
                        videoViewLocationForCommonFeed.setWidth(engineView.getWidth());
                        videoViewLocationForCommonFeed.setHeight(engineView.getHeight());
                        videoViewLocationForCommonFeed.setAid(aweme3.getAid());
                        videoViewLocationForCommonFeed.setOneOff(true);
                        VideoViewLocationForCommonFeed.Companion.setAweme(aweme3);
                        videoViewLocationForCommonFeed.setToken(System.currentTimeMillis());
                    } else {
                        videoViewLocationForCommonFeed = new VideoViewLocationForCommonFeed();
                    }
                } else {
                    videoViewLocationForCommonFeed = null;
                }
                if (Intrinsics.areEqual(params.getHunterType(), UGCMonitor.TYPE_VIDEO)) {
                    ISimPlayer iSimPlayerLIZLLL = HunterDataManager.LIZLLL(params.getAwemeIndex().intValue(), params.getCacheKey());
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDetailFeedRouterService.class, false);
                    if (serviceFromMap != null) {
                        iDetailFeedRouterServiceLIZ = (IDetailFeedRouterService) serviceFromMap;
                    } else {
                        iDetailFeedRouterServiceLIZ = DetailFeedRouterServiceImpl.LIZ();
                    }
                    Intrinsics.checkNotNull(context);
                    Bundle bundle = new Bundle();
                    if (list != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, params.getAwemeIndex().intValue())) != null) {
                        aid = aweme2.getAid();
                    }
                    bundle.putString("id", aid);
                    bundle.putString("refer", "hunter_video");
                    bundle.putString("video_from", "hunter_video");
                    iDetailFeedRouterServiceLIZ.openDetailFeedRouter(context, iSimPlayerLIZLLL, list, videoViewLocationForCommonFeed, bundle);
                    return;
                }
                if (!Intrinsics.areEqual(params.getHunterType(), "live") || list == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, params.getAwemeIndex().intValue())) == null) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ != null && (streamUrl2 = roomLIZ.getStreamUrl()) != null) {
                    multiStreamData = streamUrl2.getMultiStreamData();
                } else {
                    multiStreamData = null;
                }
                bundle2.putString("live.intent.extra.PULL_STREAM_DATA", multiStreamData);
                Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ2 != null && (streamUrl = roomLIZ2.getStreamUrl()) != null) {
                    multiStreamData2 = streamUrl.getMultiStreamData();
                } else {
                    multiStreamData2 = null;
                }
                bundle2.putString("live.intent.extra.PULL_SHARE_URL", multiStreamData2);
                bundle2.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", "origin");
                bundle2.putString("animationType", "alpha");
                Room roomLIZ3 = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ3 != null) {
                    bundle2.putLong("live.intent.extra.ROOM_ID", roomLIZ3.getRoomId());
                }
                bundle2.putBoolean("extra_smooth_leave", true);
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU = C620150ODy.LIZ;
                Intrinsics.checkNotNull(context);
                C923160a1P c923160a1P = new C923160a1P(context, aweme);
                AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                abstractC922680a0d.LJ = "familiar";
                abstractC922680a0d.LJFF = "click";
                c923160a1P.LIZLLL = engineView;
                c923160a1P.LIZIZ.LJII = bundle2;
                c937470aOU.LIZJ(c923160a1P);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC19816312Yk.class)), null, 2, null);
            }
        };
    }
}
