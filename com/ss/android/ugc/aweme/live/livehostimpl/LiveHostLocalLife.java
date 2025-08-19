package com.ss.android.ugc.aweme.live.livehostimpl;

import X.InterfaceC1618650s7A;
import X.InterfaceC1618660s7B;
import X.InterfaceC2340831GdK;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveHostLocalLife implements IHostLiveLocalLife {
    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void callInjectMessage() {
        PoiLiveServiceDelegate.LJIL().callInjectMessage();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void initRoomController() {
        PoiLiveServiceDelegate.LJIL().initRoomController();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public List<Object> getFullCouponInfo() {
        return PoiLiveServiceDelegate.LJIL().getFullCouponInfo();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public List<Object> getInvalidCouponInfo() {
        return PoiLiveServiceDelegate.LJIL().LJIIJ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public boolean getLiveLifeIconButtonOptEnable() {
        return PoiLiveServiceDelegate.LJIL().getLiveLifeIconButtonOptEnable();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public List<IBackendHandler> getRoomBackendHandlers() {
        return PoiLiveServiceDelegate.LJIL().LJIILL();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public boolean isLifeCart() {
        return PoiLiveServiceDelegate.LJIL().isLifeCart();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public boolean isLiveLifeMemoryLeakExperimentHit() {
        return PoiLiveServiceDelegate.LJIL().isLiveLifeMemoryLeakExperimentHit();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public JSONObject fetchSessionInfo(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return PoiLiveServiceDelegate.LJIL().fetchSessionInfo(sessionId);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public JsonObject getPageBtmInfo(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return PoiLiveServiceDelegate.LJIL().getPageBtmInfo(view);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void openLiveLifeGrouponPage(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiLiveServiceDelegate.LJIL().openLiveLifeGrouponPage(params);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void setLifeCartShown(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        PoiLiveServiceDelegate.LJIL().setLifeCartShown(uniqueKey);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public DialogFragment getLiveGoodsShelvesDialogFragment(String uniqueKey, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return PoiLiveServiceDelegate.LJIL().getLiveGoodsShelvesDialogFragment(uniqueKey, bundle);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void log(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        PoiLiveServiceDelegate.LJIL().log(eventName, map);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void notifyWatchedRoomCount(String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        NearbyServiceImpl.LIZIZ().LLLLLJLJLL(i, enterFrom);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public boolean startIconAnimation(String uniqueKey, long j) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return PoiLiveServiceDelegate.LJIL().startIconAnimation(uniqueKey, j);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public boolean updateSessionInfo(String sessionId, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return PoiLiveServiceDelegate.LJIL().updateSessionInfo(sessionId, map);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void openUrlByBullet(Context context, String scheme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        BulletService.createIBulletServicebyMonsterPlugin(false).open(context, scheme);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void setBcmParams(View view, Map<String, ? extends Object> bcm) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bcm, "bcm");
        PoiLiveServiceDelegate.LJIL().setBcmParams(view, bcm);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public JsonObject getBcmChain(View view, int i, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        return PoiLiveServiceDelegate.LJIL().getBcmChain(view, i, z);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public int registerLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        return PoiLiveServiceDelegate.LJIL().registerLiveLifeMsgCenter(str, jsonObject, jsEventDelegate);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public int unRegisterLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        return PoiLiveServiceDelegate.LJIL().unRegisterLiveLifeMsgCenter(str, jsonObject, jsEventDelegate);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public String createBtmSourceToken(View view, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return PoiLiveServiceDelegate.LJIL().createBtmSourceToken(view, sourceBtm, map);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public InterfaceC1618660s7B getLiveGoodsDetailDialogFragment(String url, boolean z, String uniqueKey) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return PoiLiveServiceDelegate.LJIL().getLiveGoodsDetailDialogFragment(url, z, uniqueKey);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public boolean handleEnterAction(String uniqueKey, Context context, String str) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(context, "context");
        return PoiLiveServiceDelegate.LJIL().handleEnterAction(uniqueKey, context, str);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void sendLog(String uniqueKey, String event, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(event, "event");
        PoiLiveServiceDelegate.LJIL().sendLog(uniqueKey, event, map);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void setEnterModuleName(String uniqueKey, String moduleName, String actionParams) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        PoiLiveServiceDelegate.LJIL().setEnterModuleName(uniqueKey, moduleName, actionParams);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void setLiveActivity(FragmentActivity activity, String uniqueKey, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        PoiLiveServiceDelegate.LJIL().setLiveActivity(activity, uniqueKey, z);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public String createBtmSourceToken(Activity activity, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return PoiLiveServiceDelegate.LJIL().createBtmSourceToken(activity, sourceBtm, map);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public JsonObject postMsg(String str, JsonObject jsonObject, JsonObject jsonObject2, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        return PoiLiveServiceDelegate.LJIL().postMsg(str, jsonObject, jsonObject2, jsEventDelegate);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public InterfaceC1618650s7A getGroupPurchaseAnchorView(Context context, Bundle bundle, String uniqueKey, Object obj) {
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        IPoiLiveService iPoiLiveServiceLJIL = PoiLiveServiceDelegate.LJIL();
        if (obj instanceof ILivePreviewBusinessBridge) {
            iLivePreviewBusinessBridge = (ILivePreviewBusinessBridge) obj;
        } else {
            iLivePreviewBusinessBridge = null;
        }
        return iPoiLiveServiceLJIL.LJIILIIL(context, bundle, uniqueKey, iLivePreviewBusinessBridge);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public boolean registerBtmPage(View view, String btm, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        return PoiLiveServiceDelegate.LJIL().registerBtmPage(view, btm, str, map);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void getLifeComponentInfo(String str, long j, InterfaceC2340831GdK interfaceC2340831GdK, String uniqueKey, String extraData) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        PoiLiveServiceDelegate.LJIL().LIZLLL(str, j, null, interfaceC2340831GdK, uniqueKey, extraData);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void addDebugData(String uniqueKey, String type, String name, String str, Object obj) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(uniqueKey, type, name, str, obj);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void openMiniApp(String uniqueKey, Context context, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        PoiLiveServiceDelegate.LJIL().openMiniApp(uniqueKey, context, str, str2, str3, str4);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void sendPoiLog(String eventName, Map<String, String> params, String str, Boolean bool, Boolean bool2, Integer num) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        PoiLiveServiceDelegate.LJIL().sendPoiLog(eventName, params, str, bool, bool2, num);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void jumpByPreviewCardInfo(String uniqueKey, String str, String str2, String eventFrom, Map<String, String> map, String clickFrom, String str3) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        PoiLiveServiceDelegate.LJIL().jumpByPreviewCardInfo(uniqueKey, str, str2, eventFrom, map, clickFrom, str3);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveLocalLife
    public void doExtremeShelfPreload(String uniqueKey, FragmentActivity activity, long j, String anchorId, String enterFromMerge, String enterMethod, String actionType, String enterLocalLifeParams) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterLocalLifeParams, "enterLocalLifeParams");
        PoiLiveServiceDelegate.LJIL().doExtremeShelfPreload(uniqueKey, activity, j, anchorId, enterFromMerge, enterMethod, actionType, enterLocalLifeParams);
    }
}
