package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share;

import X.C1027220cjF;
import X.C20653615l5;
import X.C20658215lp;
import X.C20658515ls;
import X.C20658615lt;
import X.C20660215m9;
import X.C20662915ma;
import X.C20663015mb;
import X.C20663115mc;
import X.C20663315me;
import X.C20665315my;
import X.C601320NbT;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.share.GoodV3WindowSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.share.GoodWindowSharePackage;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS183S0400000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ECHostShare implements IECShareHostService {
    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final boolean isShareEnable() {
        return true;
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void clearShareAnchorV3Good() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void shareGoodWindowComplete() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onEvent(ShareCompleteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0FPL] */
    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void getFirstFriendHeadImage(final Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMProxy.get().getContactService().LJJJJI(new IImContactService.ILoadCallback() { // from class: X.0FPL
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                callback.invoke(Boolean.FALSE, "");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                Object orNull;
                Intrinsics.checkNotNullParameter(list, "list");
                String str = "";
                if (list.size() > 0) {
                    Function2<Boolean, String, Unit> function2 = callback;
                    Boolean bool = Boolean.TRUE;
                    List<String> urlList = list.get(0).getDisplayAvatar().getUrlList();
                    if (urlList != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != 0) {
                        str = orNull;
                    }
                    function2.invoke(bool, str);
                    return;
                }
                callback.invoke(Boolean.FALSE, "");
            }
        });
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void openJsbPanel(JSONObject jsbParams, IECSendJsEventCallBack callback) throws JSONException {
        Intrinsics.checkNotNullParameter(jsbParams, "jsbParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20660215m9.LIZ(jsbParams, callback);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void beginMetric(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        C1027220cjF.LIZIZ().getECShareMonitorService().beginMetric(monitorName, name);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void createDurationMonitor(String monitorName, String eventName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1027220cjF.LIZIZ().getECShareMonitorService().createDurationMonitor(monitorName, eventName);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void endMetric(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        C1027220cjF.LIZIZ().getECShareMonitorService().endMetric(monitorName, name);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void endMetricWhenNetError(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        C1027220cjF.LIZIZ().getECShareMonitorService().endMetricWhenNetError(monitorName, name);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void reportECShareClick(Object obj, String str, String str2) {
        C1027220cjF.LIZIZ().getShareService().reportECShareClick(obj, str, str2);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void openGoodsJSBPanel(JSONObject jsbParams, IECSendJsEventCallBack callback, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(jsbParams, "jsbParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(view, "view");
        AnchorV3GoodSharePackage.b.getClass();
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (activityLIZIZ != null) {
            Bundle bundle = new Bundle();
            bundle.putString(MiPushMessage.KEY_TITLE, JSONObjectProtectorUtils.getString(jsbParams, MiPushMessage.KEY_TITLE));
            bundle.putString("goods_image", jsbParams.optString("goodsImage"));
            bundle.putString("source_page", jsbParams.optString("sourcePage", ""));
            C20663115mc.LIZJ(bundle, "product_id", jsbParams.optString("productId"));
            C20663115mc.LIZJ(bundle, "promotion_id", jsbParams.optString("promotionId"));
            C20663115mc.LIZJ(bundle, "shop_id", jsbParams.optString("shopId"));
            C20663115mc.LIZJ(bundle, "share_action_type", jsbParams.optString("shareActionType"));
            C20663115mc.LIZJ(bundle, "promotion_source", jsbParams.optString("promotionSource"));
            bundle.putInt("channel_type", jsbParams.optInt("channelType", 0));
            C20663115mc.LIZJ(bundle, "channel_id", jsbParams.optString("channelId"));
            C20663115mc.LIZJ(bundle, "item_id", jsbParams.optString("itemId"));
            C20663115mc.LIZJ(bundle, "room_id", jsbParams.optString("roomId"));
            C20663115mc.LIZJ(bundle, "marketing_channel", jsbParams.optString("marketingChannel"));
            C20663115mc.LIZJ(bundle, "room_id", jsbParams.optString("roomId"));
            C20663115mc.LIZJ(bundle, "enter_method", jsbParams.optString("enterMethod"));
            C20663115mc.LIZJ(bundle, "meta_param", jsbParams.optString("metaParams"));
            C20663115mc.LIZJ(bundle, "button_location", jsbParams.optString("buttonLocation"));
            C20663115mc.LIZJ(bundle, "author_id", jsbParams.optString("authorId"));
            C20663115mc.LIZJ(bundle, "sec_author_id", jsbParams.optString("secAuthorId"));
            C20663115mc.LIZJ(bundle, "share_extra_info", jsbParams.optString("shareExtraInfo"));
            C20663115mc.LIZJ(bundle, "action_list", jsbParams.optString("actionList"));
            C20663115mc.LIZJ(bundle, "channel_list", jsbParams.optString("channelList"));
            C20663115mc.LIZJ(bundle, "bcm_chain", jsbParams.optString("bcmChain"));
            bundle.putString(Scene.SCENE_SERVICE, "product_detail");
            C20663315me.LIZ(bundle);
            if (C20653615l5.LJ()) {
                C20662915ma.LJ(bundle, activityLIZIZ, view, null);
            } else {
                C20662915ma.LIZLLL(bundle, activityLIZIZ, view, null);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void reportAnchorV4ShareClick(Object obj, String str, String str2, Boolean bool) {
        C1027220cjF.LIZIZ().getShareService().reportAnchorV4ShareClick(obj, str, str2, bool);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void shareAnchorV3Good(Bundle bundle, Activity activity, View view, Function0<Unit> function0) throws JSONException {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        new WeakReference(activity);
        new WeakReference(view);
        AnchorV3GoodSharePackage.b.getClass();
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (activityLIZIZ != null) {
            String string = bundle.getString("detail_url", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (string.length() == 0) {
                DmtToast.makePositiveToast(activityLIZIZ, R.string.__res_0x7f1118cb).show();
            } else {
                bundle.putString(Scene.SCENE_SERVICE, "product_detail");
                C20663315me.LIZ(bundle);
                if (C20653615l5.LJ()) {
                    C20662915ma.LJ(bundle, activityLIZIZ, view, function0);
                } else {
                    C20662915ma.LIZLLL(bundle, activityLIZIZ, view, function0);
                }
            }
        }
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void getGoodQrScreenShotBitmap(Context context, Bundle requestBundle, Bitmap screenshotBitmap, Function3<? super Boolean, ? super String, ? super Bundle, Unit> callback) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestBundle, "requestBundle");
        Intrinsics.checkNotNullParameter(screenshotBitmap, "screenshotBitmap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = requestBundle.getInt("request_page", 0);
        int i2 = requestBundle.getInt("item_type", 0);
        String string = requestBundle.getString("item_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = requestBundle.getString("before_share_extra", "");
        if (string2 == null || (jSONObject = C20665315my.LIZIZ(string2)) == null) {
            jSONObject = new JSONObject();
        }
        String string3 = requestBundle.getString("channel_id", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = requestBundle.getString("channel_type", "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = requestBundle.getString("detail_url", "");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = requestBundle.getString("marketing_channel", "");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String string7 = requestBundle.getString("schema", "");
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = requestBundle.getString("bcm_chain", "");
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        C20658515ls.LIZ(new C20658615lt(i, i2, string, string6, string7, string3, string4, jSONObject, string5, string8), requestBundle, new ALambdaS183S0400000_42(context, (Context) screenshotBitmap, (Bitmap) requestBundle, (Bundle) callback, (Function3<? super Boolean, ? super String, ? super Bundle, Unit>) 4));
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void reportECShareSuccess(String str, String shareItemType, String shareType, String shareObject, String str2) {
        Intrinsics.checkNotNullParameter(shareItemType, "shareItemType");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(str, shareItemType, shareType, shareObject, str2, null);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void shareGoodWindow(Activity activity, View view, String uid, String secUid, ECUrlModel eCUrlModel, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        new WeakReference(activity);
        new WeakReference(view);
        GoodWindowSharePackage.a.getClass();
        C20658215lp.LIZIZ(activity, view, uid, secUid, eCUrlModel, str);
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void openShopSharePanel(boolean z, boolean z2, Activity activity, View view, String shopId, String secShopId, ECUrlModel eCUrlModel, String str, String str2, String str3, ECShopShareQrCodeInfo eCShopShareQrCodeInfo, C601320NbT c601320NbT) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        new WeakReference(activity);
        new WeakReference(view);
        GoodV3WindowSharePackage.a.getClass();
        C20663015mb.LIZJ(z, z2, activity, view, shopId, secShopId, eCUrlModel, str, str2, str3, eCShopShareQrCodeInfo, c601320NbT);
        EventBusWrapper.register(this);
    }
}
