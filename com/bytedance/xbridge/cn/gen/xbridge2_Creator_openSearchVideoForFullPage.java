package com.bytedance.xbridge.cn.gen;

import X.AbstractC1219550hjS;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouterServiceImpl;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IDetailFeedRouterService;
import com.ss.android.ugc.aweme.feed.service.VideoViewLocationForCommonFeed;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class xbridge2_Creator_openSearchVideoForFullPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1219550hjS() { // from class: X.0hjW
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                EventBusWrapper.unregister(this);
            }

            {
                EventBusWrapper.register(this);
            }

            @Subscribe
            public final void onEvent(C1215880hdX event) throws JSONException {
                Intrinsics.checkNotNullParameter(event, "event");
                String key = event.LIZ;
                Intrinsics.checkNotNullParameter(key, "key");
                InterfaceC1219600hjX interfaceC1219600hjX = C0Y9V.LIZIZ.get(key);
                if (interfaceC1219600hjX != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("play_state", event.LIZIZ);
                    jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
                    jSONObject2.put("current_item_id", event.LIZLLL);
                    jSONObject.put("data", jSONObject2);
                    jSONObject.put("eventName", "video_state_change");
                    interfaceC1219600hjX.sendEvent("notification", jSONObject);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                ISimPlayer player;
                List<Aweme> items;
                Aweme aweme;
                VideoViewLocationForCommonFeed videoViewLocationForCommonFeed;
                IDetailFeedRouterService iDetailFeedRouterServiceLIZ;
                String aid;
                InterfaceC1219580hjV params = (InterfaceC1219580hjV) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                BatchDetailList batchDetailListLIZ = C0Y9V.LIZ(params.getCacheKey());
                String key = params.getCacheKey();
                Intrinsics.checkNotNullParameter(key, "key");
                WeakHashMap<String, InterfaceC1219600hjX> weakHashMap = C0Y9V.LIZIZ;
                InterfaceC1219600hjX interfaceC1219600hjX = weakHashMap.get(key);
                if (interfaceC1219600hjX != null) {
                    player = interfaceC1219600hjX.getPlayer();
                } else {
                    player = null;
                }
                Context contextLIZ = C1185370gqK.LIZ(getContextProviderFactory());
                if (contextLIZ == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
                    return;
                }
                if (batchDetailListLIZ != null && (items = batchDetailListLIZ.getItems()) != null && !items.isEmpty()) {
                    List<Aweme> items2 = batchDetailListLIZ.getItems();
                    if (items2 != null) {
                        aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items2, params.getAwemeIndex().intValue());
                    } else {
                        aweme = null;
                    }
                    String key2 = params.getCacheKey();
                    Intrinsics.checkNotNullParameter(key2, "key");
                    InterfaceC1219600hjX interfaceC1219600hjX2 = weakHashMap.get(key2);
                    Intrinsics.checkNotNull(interfaceC1219600hjX2, "null cannot be cast to non-null type android.view.View");
                    View view = (View) interfaceC1219600hjX2;
                    if (aweme == null) {
                        videoViewLocationForCommonFeed = new VideoViewLocationForCommonFeed();
                    } else {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        videoViewLocationForCommonFeed = new VideoViewLocationForCommonFeed();
                        videoViewLocationForCommonFeed.setX(iArr[0]);
                        videoViewLocationForCommonFeed.setY(iArr[1]);
                        videoViewLocationForCommonFeed.setWidth(view.getWidth());
                        videoViewLocationForCommonFeed.setHeight(view.getHeight());
                        videoViewLocationForCommonFeed.setAid(aweme.getAid());
                        videoViewLocationForCommonFeed.setOneOff(true);
                        VideoViewLocationForCommonFeed.Companion.setAweme(aweme);
                        videoViewLocationForCommonFeed.setToken(System.currentTimeMillis());
                    }
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDetailFeedRouterService.class, false);
                    if (serviceFromMap != null) {
                        iDetailFeedRouterServiceLIZ = (IDetailFeedRouterService) serviceFromMap;
                    } else {
                        iDetailFeedRouterServiceLIZ = DetailFeedRouterServiceImpl.LIZ();
                    }
                    List<Aweme> items3 = batchDetailListLIZ.getItems();
                    Bundle bundle = new Bundle();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    bundle.putString("id", aid);
                    bundle.putString("enter_from", params.getEnterFrom());
                    bundle.putString("react_session_id", params.getCacheKey());
                    iDetailFeedRouterServiceLIZ.openDetailFeedRouter(contextLIZ, player, items3, videoViewLocationForCommonFeed, bundle);
                    interfaceC1219600hjX2.setPlayer(null);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1219560hjT.class)), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "cache data is empty", null, 4, null);
            }
        };
    }
}
