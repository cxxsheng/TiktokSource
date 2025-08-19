package com.bytedance.xbridge.cn.gen;

import X.AbstractC21317218Nr;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdHostService;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class xbridge2_Creator_luckycat_PreloadExcitationAd {
    public static IDLXBridgeMethod create() {
        return new AbstractC21317218Nr() { // from class: X.18Nw
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                final InterfaceC21317518Nu params = (InterfaceC21317518Nu) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("广告预加载开启");
                sb.append(params.getAdRit());
                StringBuilderCache.release(sb);
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = ActivityStack.getTopActivity();
                }
                if (currentActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "currentActivity is null", null, 4, null);
                    return;
                }
                if (!GoldBoosterDowngradeImpl.LIZ().isTaskPageRewardAdPreloadEnable()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "has not met experiment", null, 4, null);
                    return;
                }
                if (RewardedAdHostService.LJII().LJFF(params.getAdAliasPosition(), params.getAdRit())) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21317318Ns.class)), null, 2, null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("已有缓存，载不做预加载");
                    sb2.append(params.getAdRit());
                    StringBuilderCache.release(sb2);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handle:");
                sb3.append(params.toJSON());
                ALog.i("LuckycatPreloadExcitationAdMethod", StringBuilderCache.release(sb3));
                RewardedAdSdkService.LIZ().preloadRewardVideoAd(currentActivity, params.getAdAliasPosition(), params.getAdRit(), null, params.toJSON(), new InterfaceC21456618rJ() { // from class: X.18Nv
                    @Override // X.InterfaceC21456618rJ
                    public final void onSuccess() {
                        ALog.i("LuckycatPreloadExcitationAdMethod", "onSuccess");
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21317318Ns.class)), null, 2, null);
                        C21317718Nw c21317718Nw = this;
                        params.getAdRit();
                        c21317718Nw.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("preload_stage", TrackLoadSettingsAtom.TYPE);
                        eventMapBuilderNewBuilder.appendParam("is_load_success", 1);
                        eventMapBuilderNewBuilder.appendParam("ad_rit", params.getAdRit());
                        TrackerAttributionWrapper.LIZJ("excitation_task_preload_event", "com.ss.android.ugc.aweme.jsb.idl_xbridge.LuckycatPreloadExcitationAdMethod", "com.ss.android.ugc.aweme.jsb.idl_xbridge.LuckycatPreloadExcitationAdMethod$handle$2", "onSuccess", "()V", "0", eventMapBuilderNewBuilder.builder());
                    }

                    @Override // X.InterfaceC21456618rJ
                    public final void onError(int i, String str, JSONObject jSONObject) {
                        ALog.i("LuckycatPreloadExcitationAdMethod", "onError: msg" + str + ", code" + i + ", extra" + jSONObject);
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "msg" + str + ", code" + i + ", extra" + jSONObject, null, 4, null);
                        C21317718Nw c21317718Nw = this;
                        params.getAdRit();
                        c21317718Nw.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("preload_stage", TrackLoadSettingsAtom.TYPE);
                        eventMapBuilderNewBuilder.appendParam("is_load_success", 0);
                        eventMapBuilderNewBuilder.appendParam("open_fail_reason", str);
                        eventMapBuilderNewBuilder.appendParam("ad_rit", params.getAdRit());
                        TrackerAttributionWrapper.LIZJ("excitation_task_preload_event", "com.ss.android.ugc.aweme.jsb.idl_xbridge.LuckycatPreloadExcitationAdMethod", "com.ss.android.ugc.aweme.jsb.idl_xbridge.LuckycatPreloadExcitationAdMethod$handle$2", "onError", "(ILjava/lang/String;Lorg/json/JSONObject;)V", "0", eventMapBuilderNewBuilder.builder());
                    }
                }, true);
            }
        };
    }
}
