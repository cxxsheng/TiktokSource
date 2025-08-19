package com.minigame.merge.miniapp.business.subscribe.feed;

import X.C0JD9;
import X.C0JDC;
import X.C472780IZd;
import X.C484670Iso;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedStatusModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.subscribe.feed.SubscribeFeedDialog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS17S1500000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubscribeFeedServiceImpl extends SubscribeFeedService {
    public final Lazy a;
    public volatile SubscribeFeedModel b;
    public volatile SubscribeFeedDialog curSubscribeFeedDialog;
    public volatile SubscribeFeedTemplateModel exitSubscribeFeedTemplate;
    public volatile Boolean isExitUserSubscribed;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    public Boolean getUserSubscribeStatus() {
        return this.isExitUserSubscribed;
    }

    public final C0JD9 LIZJ() {
        return (C0JD9) this.a.getValue();
    }

    public final void updateExitSubscribeTemplate() {
        SubscribeFeedModel subscribeFeedModel;
        int iIntValue;
        if (this.exitSubscribeFeedTemplate != null || !Intrinsics.areEqual(this.isExitUserSubscribed, Boolean.FALSE) || (subscribeFeedModel = this.b) == null) {
            return;
        }
        C0JD9 c0jd9LIZJ = LIZJ();
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        List<String> contentIds = subscribeFeedModel.getContentIds();
        if (contentIds == null) {
            contentIds = CollectionsKt__CollectionsKt.emptyList();
        }
        Integer scene = subscribeFeedModel.getScene();
        if (scene != null) {
            iIntValue = scene.intValue();
        } else {
            iIntValue = 0;
        }
        Chain<NetResult<SubscribeFeedTemplateModel>> subscribeFeedTemplate = c0jd9LIZJ.getSubscribeFeedTemplate(appId, contentIds, iIntValue);
        subscribeFeedTemplate.runOnIO();
        subscribeFeedTemplate.map(new ALambdaS948S0100000_11(this, 358)).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeFeedServiceImpl(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 374));
    }

    public final void notifyUserSubscribeFeedStatusChange(boolean z) {
        MiniGameEventBridge miniGameEventBridge = MiniGameEventBridge.INSTANCE;
        String appId = getAppContext().getAppInfo().getAppId();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_subscribed", z);
        miniGameEventBridge.dispatchEvent(appId, "on_subscribe_feed_status_change", bundle);
    }

    public final void preloadSnapshotCover(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).prefetchImage(getAppContext().getCurrentActivity(), new BdpLoadImageOptions(str));
    }

    public final boolean LIZIZ(Function1<? super Integer, Unit> function1) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_HOST_VISIBLE.toString());
        if (jSONObjectLIZLLL == null) {
            jSONObjectLIZLLL = new JSONObject();
        }
        if (jSONObjectLIZLLL.optInt("feedGame") == 1) {
            if (!((PermissionService) getAppContext().getService(PermissionService.class)).hasWhiteListApiPermission("feedGame")) {
                function1.invoke(4);
                return false;
            }
            if (((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJFF) {
                return true;
            }
            function1.invoke(5);
            return false;
        }
        function1.invoke(3);
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    public void getSubscribeFeedInfo(Function1<? super SubscribeFeedSettingInfoModel, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!LIZIZ(AFLambdaS362S0000000_9.get$arr$(47))) {
            return;
        }
        C0JD9 c0jd9LIZJ = LIZJ();
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        Chain<NetResult<SubscribeFeedSettingInfoModel>> subscribeFeedSettingInfo = c0jd9LIZJ.getSubscribeFeedSettingInfo(appId);
        subscribeFeedSettingInfo.runOnIO();
        Chain<N> map = subscribeFeedSettingInfo.map(AFLambdaS424S0000000_11.get$arr$(139));
        map.runOnMain();
        map.map(new ALambdaS948S0100000_11((Function1) callback, 356)).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    public void preloadExitSubscribeDialog(JSONObject playCardInfo) {
        Intrinsics.checkNotNullParameter(playCardInfo, "playCardInfo");
        if (this.exitSubscribeFeedTemplate != null || playCardInfo.optInt("feed_game_channel") == 2) {
            return;
        }
        try {
            this.isExitUserSubscribed = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(playCardInfo, "is_subscribed"));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.bu.sub.f.sub25", "preexisub1di", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.b = new SubscribeFeedModel(BdpRequestHelper.optListString(playCardInfo, "content_ids"), Integer.valueOf(playCardInfo.optInt("game_scene")), null, null);
        updateExitSubscribeTemplate();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    public void showExitSubscribeDialog(C0JDC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Intrinsics.areEqual(this.isExitUserSubscribed, Boolean.FALSE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showExitSubscribeDialog failed, isExitUserSubscribed=");
            sb.append(this.isExitUserSubscribed);
            BdpLogger.d("SubscribeFeedCardService", StringBuilderCache.release(sb));
            callback.onDialogShowResult(12, "user not unsubscribed");
            return;
        }
        SubscribeFeedModel subscribeFeedModel = this.b;
        SubscribeFeedTemplateModel subscribeFeedTemplateModel = this.exitSubscribeFeedTemplate;
        if (subscribeFeedModel != null && subscribeFeedTemplateModel != null) {
            BdpPool.runOnMain(new ALambdaS131S0400000_11(this, callback, subscribeFeedModel, subscribeFeedTemplateModel, 7));
        } else {
            callback.onDialogShowResult(13, "has no template data");
            BdpLogger.d("SubscribeFeedCardService", "showExitSubscribeDialog failed, model or template is null");
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    public void requestSubscribeFeed(SubscribeFeedModel subscribeModel, Function2<? super Integer, ? super String, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(subscribeModel, "subscribeModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZLLL(subscribeModel, callback, true);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    public void requestUnsubscribeFeed(SubscribeFeedModel subscribeModel, Function2<? super Integer, ? super String, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(subscribeModel, "subscribeModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZLLL(subscribeModel, callback, false);
    }

    public final void LIZLLL(SubscribeFeedModel subscribeFeedModel, final Function2<? super Integer, ? super String, Unit> function2, boolean z) throws JSONException {
        C0JD9 c0jd9LIZJ = LIZJ();
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        Integer scene = subscribeFeedModel.getScene();
        Boolean allScene = subscribeFeedModel.getAllScene();
        Boolean subAll = Boolean.TRUE;
        if (!Intrinsics.areEqual(allScene, subAll)) {
            subAll = subscribeFeedModel.getSubAll();
        }
        Chain<NetResult<Unit>> chainRequestSubscribeFeed = c0jd9LIZJ.requestSubscribeFeed(z, appId, scene, subAll);
        chainRequestSubscribeFeed.runOnIO();
        Chain<N> map = chainRequestSubscribeFeed.map(new ALambdaS163S0110000_11(this, z, 4));
        map.runOnMain();
        map.map(new Function2<Flow, Pair<? extends Integer, ? extends String>, Unit>() { // from class: com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl$requestSubscribeOrUnsubscribeFeed$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Pair<? extends Integer, ? extends String> pair) {
                Flow map2 = flow;
                Pair<? extends Integer, ? extends String> it = pair;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                int iIntValue = it.getFirst().intValue();
                function2.invoke(Integer.valueOf(iIntValue), it.getSecond());
                return Unit.INSTANCE;
            }
        }).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    public void getSubscribeFeedStatus(String str, SubscribeFeedModel subscribeModel, final Function3<? super Boolean, ? super Integer, ? super String, Unit> callback) {
        Chain<NetResult<SubscribeFeedStatusModel>> subscribeFeedStatus;
        Intrinsics.checkNotNullParameter(subscribeModel, "subscribeModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!LIZIZ(new Function1<Integer, Unit>() { // from class: com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl.getSubscribeFeedStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                callback.invoke(Boolean.FALSE, Integer.valueOf(num.intValue()), "");
                return Unit.INSTANCE;
            }
        })) {
            return;
        }
        int iIntValue = 0;
        if (!LIZ(str, subscribeModel, false, new Function2<Integer, String, Unit>() { // from class: com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl.getSubscribeFeedStatus.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2) {
                int iIntValue2 = num.intValue();
                String msg = str2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                callback.invoke(Boolean.FALSE, Integer.valueOf(iIntValue2), msg);
                return Unit.INSTANCE;
            }
        })) {
            return;
        }
        String str2 = "";
        if (Intrinsics.areEqual(subscribeModel.getAllScene(), Boolean.TRUE)) {
            C0JD9 c0jd9LIZJ = LIZJ();
            String appId = getAppContext().getAppInfo().getAppId();
            if (appId != null) {
                str2 = appId;
            }
            subscribeFeedStatus = c0jd9LIZJ.getSubscribeFeedAllSceneStatus(str2);
        } else {
            C0JD9 c0jd9LIZJ2 = LIZJ();
            String appId2 = getAppContext().getAppInfo().getAppId();
            if (appId2 != null) {
                str2 = appId2;
            }
            Integer scene = subscribeModel.getScene();
            if (scene != null) {
                iIntValue = scene.intValue();
            }
            subscribeFeedStatus = c0jd9LIZJ2.getSubscribeFeedStatus(str2, iIntValue);
        }
        subscribeFeedStatus.runOnIO();
        subscribeFeedStatus.map(new ALambdaS587S0200000_11(this, (SubscribeFeedServiceImpl) callback, (Function3<? super Boolean, ? super Integer, ? super String, Unit>) 158)).start();
    }

    public static boolean LIZ(String str, SubscribeFeedModel subscribeFeedModel, boolean z, Function2 function2) {
        List<String> contentIds;
        if (!Intrinsics.areEqual(str, "play")) {
            function2.invoke(6, "");
            return false;
        }
        if (Intrinsics.areEqual(subscribeFeedModel.getAllScene(), Boolean.TRUE)) {
            return true;
        }
        if (subscribeFeedModel.getScene() != null && subscribeFeedModel.getScene().intValue() > 0 && (!z || ((contentIds = subscribeFeedModel.getContentIds()) != null && !contentIds.isEmpty()))) {
            return true;
        }
        function2.invoke(7, "");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bd, code lost:
    
        if (r0.size() < 3) goto L30;
     */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showCpSubscribeFeedDialog(android.app.Activity r18, X.C0JDC r19, java.lang.String r20, com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel r21) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl.showCpSubscribeFeedDialog(android.app.Activity, X.0JDC, java.lang.String, com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel):void");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService
    public void showInternalSubscribeFeedDialog(Activity activity, C0JDC callback, String startType, SubscribeFeedModel subscribeModel, SubscribeFeedTemplateModel template) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(startType, "startType");
        Intrinsics.checkNotNullParameter(subscribeModel, "subscribeModel");
        Intrinsics.checkNotNullParameter(template, "template");
        showSubscribeFeedDialog(activity, callback, startType, subscribeModel, template);
    }

    public final void showSubscribeFeedDialog(Activity activity, C0JDC c0jdc, String str, SubscribeFeedModel subscribeFeedModel, SubscribeFeedTemplateModel subscribeFeedTemplateModel) {
        if (this.curSubscribeFeedDialog != null) {
            BdpLogger.i("SubscribeFeedDialog", "current dialog is showing");
            c0jdc.onDialogShowResult(11, "");
        } else {
            BdpPool.runOnAsyncIfMain(new ALambdaS17S1500000_11(this, str, subscribeFeedModel, subscribeFeedTemplateModel, c0jdc, activity, 0));
        }
    }
}
