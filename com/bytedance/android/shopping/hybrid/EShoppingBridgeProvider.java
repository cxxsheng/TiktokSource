package com.bytedance.android.shopping.hybrid;

import X.C0D7D;
import X.C0D7F;
import X.C0DT9;
import X.C0DTD;
import X.C0DTJ;
import X.C0DV1;
import X.C0KS7;
import X.C0KSB;
import X.C0KSC;
import X.C20589015af;
import X.C338140D7h;
import X.C338250D7s;
import X.C343460DRt;
import X.C603650NfE;
import X.InterfaceC343440DRr;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.AddressSDKLog;
import com.bytedance.android.ec.core.hybrid.ECBridgeProviderInjector;
import com.bytedance.android.ec.core.utils.UrlBuilder;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.im.IECIMService;
import com.bytedance.android.ec.host.api.media.IUploadMediaFileAbility;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.api.address.AddressUpdateDialogConfig;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.android.shopping.hybrid.bridges.ECGalleryMethod;
import com.bytedance.android.shopping.hybrid.bridges.ECGetScreenShot;
import com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod;
import com.bytedance.android.shopping.hybrid.bridges.ECSaveQRCodeMethod;
import com.bytedance.android.shopping.hybrid.bridges.ShowTaskBannerMethod;
import com.bytedance.android.shopping.store.tabkit.bridge.TabKitBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class EShoppingBridgeProvider implements IECBridgeProviderFactory, InterfaceC343440DRr {
    public static final EShoppingBridgeProvider LIZ = new EShoppingBridgeProvider();

    @Override // X.InterfaceC343440DRr
    public final void LIZ() {
        ECBridgeProviderInjector.Companion.getINSTANCE().injectExternalBridges(this);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getBulletBridgeProvider() {
        return AFLambdaS303S0000000_7.get$arr$(399);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getHostBridgeProvider() {
        return AFLambdaS303S0000000_7.get$arr$(400);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getLiveBridgeProvider() {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ECBaseBridgeMethod[]{new ECGalleryMethod(), new C0KS7(), new C603650NfE(), new C0KSC(), new ShowTaskBannerMethod(), new ECBaseBridgeMethod() { // from class: X.0DTA
            public final String a = "shareShop";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("uid", "");
                String strOptString2 = params.optString("sec_uid", "");
                String strOptString3 = params.optString("nickname", "");
                String strOptString4 = params.optString("avatar_medium", "");
                if (strOptString != null && strOptString2 != null && strOptString3 != null && strOptString4 != null) {
                    ECUrlModel eCUrlModel = new ECUrlModel();
                    eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strOptString4));
                    Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                    if (currentActivity != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                        C343870DTi.LIZIZ.shareGoodWindow(currentActivity, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, strOptString, strOptString2, eCUrlModel, strOptString3);
                        return;
                    }
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 0);
                iReturn.onRawSuccess(jSONObject);
            }
        }, new C0D7D(), new C0D7F(), new C0DTD(), new C0KSB(), new ECBaseBridgeMethod() { // from class: X.0DUz
            public IUploadMediaFileAbility b;
            public final C344290DUy a = new IECSendJsEventCallBack() { // from class: X.0DUy
                @Override // com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack
                public final void sendJsEvent(String name, JSONObject params) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(params, "params");
                    sendEvent(name, params);
                }
            };
            public final String c = "ecUploadMediaFile";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.c;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IUploadMediaFileAbility iECUploadMediaFileAbility = ECBaseHostService.INSTANCE.getIECUploadMediaFileAbility(this.a);
                this.b = iECUploadMediaFileAbility;
                if (iECUploadMediaFileAbility != null) {
                    iECUploadMediaFileAbility.upload(params, iReturn);
                }
            }
        }, new C0DV1(), new C0DTJ(), new C338250D7s(), new C338140D7h(), new ECSaveQRCodeMethod(), new ECBaseBridgeMethod() { // from class: X.0Db5
            public final String a = "ecomOpenPublish";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                IECIMService iECIMService;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("videoUrl");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = params.optString("posterUrl");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                int iOptInt = params.optInt("width");
                int iOptInt2 = params.optInt("height");
                String strOptString3 = params.optString("videoId", params.optString("vid"));
                boolean zAreEqual = Intrinsics.areEqual(params.optString("role"), "sender");
                Context context = getContext();
                if (context != null) {
                    IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                    if (iECHostService != null && (iECIMService = iECHostService.getIECIMService()) != null) {
                        Intrinsics.checkNotNull(strOptString3);
                        iECIMService.launchVideoPlayActivity(context, strOptString, iOptInt, iOptInt2, strOptString2, strOptString3, zAreEqual ? 1 : 0);
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("code", 1);
                        jSONObject2.put("data", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.eco55", "sensures", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    iReturn.onRawSuccess(jSONObject2);
                    return;
                }
                iReturn.onFailed(0, "Context获取为空");
            }
        }, new ECOpenVideoEditorMethod(), new C20589015af(), new ECBaseBridgeMethod() { // from class: X.0DTN
            public String a = "";

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "open_short_video";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                if (params.has("current_item_id") && params.has("item_ids") && params.has("react_id") && 1 != 0 && params != null) {
                    this.a = params.optString("react_id");
                    String strOptString = params.optString("current_item_id");
                    JSONArray jSONArrayOptJSONArray = params.optJSONArray("item_ids");
                    String strOptString2 = params.optString("enter_from");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://aweme/detaillist/");
                    sb.append(strOptString);
                    UrlBuilder urlBuilder = new UrlBuilder(StringBuilderCache.release(sb));
                    urlBuilder.addParam("react_session_id", this.a);
                    int length = jSONArrayOptJSONArray.length();
                    if (length > 0) {
                        IntRange intRangeUntil = RangesKt___RangesKt.until(0, length);
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                        Iterator<Integer> it = intRangeUntil.iterator();
                        while (it.hasNext()) {
                            arrayList.add(jSONArrayOptJSONArray.get(((IntIterator) it).nextInt()));
                        }
                        urlBuilder.addParam("ids", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    }
                    if (params.has("current_time")) {
                        urlBuilder.addParam("video_current_position", (int) (params.optDouble("current_time") * 1000.0f));
                    }
                    if (strOptString2 != null) {
                        urlBuilder.addParam("enter_from", strOptString2);
                    }
                    if (params.has("tracker_data")) {
                        urlBuilder.addParam("tracker_data", params.optString("tracker_data"));
                    }
                    params.has(Scene.SCENE_SERVICE);
                    urlBuilder.addParam(Scene.SCENE_SERVICE, params.optString(Scene.SCENE_SERVICE));
                    urlBuilder.addParam("video_from", "commerce_general");
                    urlBuilder.addParam("from_group_id", params.optString("from_group_id"));
                    urlBuilder.addParam("carrier_type", params.optString("carrier_type"));
                    urlBuilder.addParam("refer_commodity_id", params.optString("refer_commodity_id"));
                    urlBuilder.addParam("data_type", params.optString("data_type"));
                    urlBuilder.addParam("previous_page", params.optString("previous_page"));
                    urlBuilder.addParam("enter_method", params.optString("enter_method"));
                    Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                    if (applicationContext != null) {
                        ECRouterService.INSTANCE.openSchema(applicationContext, urlBuilder.toString());
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                iReturn.onRawSuccess(jSONObject);
            }
        }, new C0DT9(), new ECGetScreenShot(), new ECBaseBridgeMethod() { // from class: X.0DTB
            public final String a = "ecGetAddress";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                int iOptInt = params.optInt("address_type", -1);
                String strOptString = params.optString("btm", "");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                iReturn.onSuccess(AddressSDK.LIZ.LJIIIIZZ(iOptInt, getECBaseBridgeExtraParams().getHybridView(), strOptString, "jsb").toJSONObject(!params.optBoolean("need_detail", false), null, null));
            }
        }, new ECBaseBridgeMethod() { // from class: X.14XF
            public final String a = "ecSetAddress";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, final ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("address");
                AddressSDK addressSDK = AddressSDK.LIZ;
                boolean zOptBoolean = params.optBoolean("is_session");
                AddressSDK.LIZ.LJIJI(jSONObjectOptJSONObject, params.optInt("source_type"), zOptBoolean, new IResultCallback() { // from class: X.14XG
                    @Override // com.bytedance.android.shopping.api.address.IResultCallback
                    public final void onSuccess(JSONObject jSONObject) {
                        iReturn.onSuccess(null);
                    }

                    @Override // com.bytedance.android.shopping.api.address.IResultCallback
                    public final void onFailed(int i, String str) {
                        iReturn.onFailed(i, str);
                    }
                }, null);
            }
        }, new ECBaseBridgeMethod() { // from class: X.1GbG
            public final String a = "ecUpdateAddress";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, final ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String action = params.optString("action");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("address");
                AddressSDK addressSDK = AddressSDK.LIZ;
                Intrinsics.checkNotNull(action);
                IResultCallback iResultCallback = new IResultCallback() { // from class: X.1GbK
                    @Override // com.bytedance.android.shopping.api.address.IResultCallback
                    public final void onSuccess(JSONObject jSONObject) {
                        iReturn.onSuccess(jSONObject);
                    }

                    @Override // com.bytedance.android.shopping.api.address.IResultCallback
                    public final void onFailed(int i, String str) {
                        iReturn.onFailed(i, str);
                    }
                };
                Intrinsics.checkNotNullParameter(action, "action");
                if (!AddressSDK.LJ) {
                    iResultCallback.onFailed(0, "未命中实验");
                    return;
                }
                if (jSONObjectOptJSONObject != null) {
                    String strLIZIZ = C2339531GbE.LIZIZ(jSONObjectOptJSONObject);
                    Integer numLJ = C2339531GbE.LJ(jSONObjectOptJSONObject);
                    if (strLIZIZ != null && numLJ != null) {
                        if (!Intrinsics.areEqual(action, "update") && !Intrinsics.areEqual(action, "select")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("传入的 action(");
                            sb.append(action);
                            sb.append(") 不合法");
                            iResultCallback.onFailed(0, StringBuilderCache.release(sb));
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateAddress address=");
                        sb2.append(C2339531GbE.LIZJ(jSONObjectOptJSONObject));
                        sb2.append(" action=");
                        sb2.append(action);
                        AddressSDKLog.LIZ(StringBuilderCache.release(sb2), false);
                        AddressSDK.LJIIZILJ(jSONObjectOptJSONObject, 0, iResultCallback, true, 2);
                        return;
                    }
                }
                iResultCallback.onFailed(0, "传入的 address 不合法");
            }
        }, new ECBaseBridgeMethod() { // from class: X.1GbH
            public final String a = "ecGetAddressUpdateDialogConfig";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                AddressSDK addressSDK = AddressSDK.LIZ;
                C2339441Gb5 c2339441Gb5 = AddressSDK.LIZIZ;
                iReturn.onSuccess(ECHybridGsonUtilKt.toJSONObject(new AddressUpdateDialogConfig(c2339441Gb5.LJ, c2339441Gb5.LJI.LJ().LIZLLL())));
            }
        }, new ECBaseBridgeMethod() { // from class: X.0DTC
            public final String a = "ecShowAddressUpdateDialog";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("btm");
                AddressSDK addressSDK = AddressSDK.LIZ;
                AddressSDK.LJIJJLI(strOptString);
                iReturn.onSuccess(null);
            }
        }, new C343460DRt()}));
        linkedList.addAll(TabKitBridge.LJFF);
        return new ALambdaS838S0100000_7(linkedList, (LinkedList<ECBaseBridgeMethod>) 594);
    }
}
