package com.bytedance.xbridge.cn.gen;

import X.AbstractC516970K9c;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailFeedParam;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeDataExtension;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailFeedMobExtension;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class xbridge3_Creator_ugc_routeToTrendsDetailFeed {
    public static IDLXBridgeMethod create() {
        return new AbstractC516970K9c() { // from class: X.0kjj
            public static final HashSet<String> d = SetsKt__SetsKt.hashSetOf("shoot_enter_from", "shoot_enter_method");

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object obj;
                String str;
                Long lValueOf;
                InterfaceC516990K9e params = (InterfaceC516990K9e) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = ActivityStack.getTopActivity();
                }
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null, no available activity", null, 4, null);
                    ALog.w("SlidesDetailActivityMethodIDL", "activity is null, no available activity");
                    return;
                }
                try {
                    Map<? extends String, ? extends Object> map = (Map) GsonUtil.getGson().fromJson(params.getRequestParams(), new TypeToken<Map<String, ? extends String>>() { // from class: X.088A
                    }.getType());
                    try {
                        Map<? extends String, ? extends String> map2 = (Map) GsonUtil.getGson().fromJson(params.getPenetrateParams(), new TypeToken<Map<String, ? extends String>>() { // from class: X.0889
                        }.getType());
                        Intrinsics.checkNotNull(map);
                        String enterFrom = params.getEnterFrom();
                        String str2 = (String) map.get("original_item");
                        TrendsDetailFeedParam trendsDetailFeedParam = new TrendsDetailFeedParam();
                        trendsDetailFeedParam.setAid(str2);
                        trendsDetailFeedParam.setFromGroupId(str2);
                        trendsDetailFeedParam.setTrendsFeed(true);
                        trendsDetailFeedParam.setEnterFrom(enterFrom);
                        HashMap<String, String> extra = trendsDetailFeedParam.extra;
                        Intrinsics.checkNotNullExpressionValue(extra, "extra");
                        extra.put("enter_from", enterFrom);
                        HashMap<String, String> logExtra = trendsDetailFeedParam.logExtra;
                        Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
                        logExtra.put("enter_from", enterFrom);
                        HashMap<String, Object> map3 = new HashMap<>();
                        trendsDetailFeedParam.setQueryMap(map3);
                        map3.putAll(map);
                        Object obj2 = map.get("ug_id");
                        Object obj3 = map.get("ugid");
                        if (obj2 == null && obj3 != null) {
                            map3.put("ug_id", "ugid");
                        }
                        if (map2 != null) {
                            String str3 = (String) map2.get("trends_id");
                            if (str3 != null) {
                                lValueOf = Long.valueOf(Long.parseLong(str3));
                            } else {
                                lValueOf = null;
                            }
                            trendsDetailFeedParam.setTrendsId(lValueOf);
                            HashMap<String, String> extra2 = trendsDetailFeedParam.extra;
                            Intrinsics.checkNotNullExpressionValue(extra2, "extra");
                            extra2.putAll(map2);
                            HashMap<String, String> logExtra2 = trendsDetailFeedParam.logExtra;
                            Intrinsics.checkNotNullExpressionValue(logExtra2, "logExtra");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<? extends String, ? extends String> entry : map2.entrySet()) {
                                if (!d.contains(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            logExtra2.putAll(linkedHashMap);
                        }
                        HashMap<String, String> logExtra3 = trendsDetailFeedParam.logExtra;
                        Intrinsics.checkNotNullExpressionValue(logExtra3, "logExtra");
                        if (map2 != null) {
                            obj = map2.get("collect_status");
                        } else {
                            obj = null;
                        }
                        if (Intrinsics.areEqual(obj, "true")) {
                            str = "collected";
                        } else {
                            str = "not_collect";
                        }
                        logExtra3.put("collect_status", str);
                        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(ownerActivity);
                        detailFeedRouterBuildRoute.feedParam(trendsDetailFeedParam);
                        detailFeedRouterBuildRoute.dataExtension(TrendsDetailAwemeDataExtension.class, null);
                        detailFeedRouterBuildRoute.mobExtension(TrendsDetailFeedMobExtension.class);
                        detailFeedRouterBuildRoute.open();
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC516960K9b.class);
                        ((InterfaceC516960K9b) xBaseModelCreateXModel).setCode(1);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.js.ugc4", "h", "java/lang/Exception", ProfileManager.VERSION);
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "failed to decode data", null, 4, null);
                        ALog.w("SlidesDetailActivityMethodIDL", "failed to decode penetrateParams", e);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tre.js.ugc4", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "failed to decode data", null, 4, null);
                    ALog.w("SlidesDetailActivityMethodIDL", "failed to decode requestParams", e2);
                }
            }
        };
    }
}
