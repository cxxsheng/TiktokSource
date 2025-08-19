package com.ss.android.ugc.aweme.share.improve.im;

import X.C1027220cjF;
import X.InterfaceC1028550clO;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShoppingImFetchBulletDataCallback implements IImFetchBulletDataCallback {
    public final String TAG = "ECShare_ShoppingImFetchBulletDataCallback";

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback
    public void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) throws JSONException {
        JSONObject json;
        String string;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        LiveSharePackage liveSharePackage;
        Bundle extras;
        String string2;
        JSONObject jsonObject;
        String strOptString;
        String requestId;
        Bundle extras2;
        String string3;
        JSONObject jsonObject2;
        String strOptString2;
        LiveSharePackage liveSharePackage2;
        ShareParams shareParams;
        JSONObject json2;
        ShareParams shareParams2;
        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        boolean z = unreadySharePackage instanceof LiveSharePackage;
        if (!z && !(unreadySharePackage instanceof AwemeSharePackage)) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        LiveSharePackage liveSharePackage3 = null;
        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        if (z) {
            InterfaceC1028550clO shareBeforeShareService = C1027220cjF.LIZIZ().getShareBeforeShareService();
            Bundle bundle = new Bundle();
            bundle.putInt("request_page", 6);
            LiveSharePackage liveSharePackage4 = (LiveSharePackage) unreadySharePackage;
            if (liveSharePackage4 != null && (shareParams2 = liveSharePackage4.a) != null) {
                string = Long.valueOf(shareParams2.getRoomId()).toString();
            } else {
                string = null;
            }
            bundle.putString("item_id", string);
            BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 20, false);
            if (bcmChainByFinder != null && (json2 = bcmChainByFinder.toJSON()) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json2);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            bundle.putString("bcm_chain", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            bundle.putInt("item_type", 3);
            JSONObject jSONObject = new JSONObject();
            try {
                if (unreadySharePackage instanceof LiveSharePackage) {
                    liveSharePackage = (LiveSharePackage) unreadySharePackage;
                } else {
                    liveSharePackage = null;
                }
                String str = "";
                if (liveSharePackage == null || (extras = liveSharePackage.getExtras()) == null || (string2 = extras.getString("ecom_share_track_params")) == null || !StringUtilKt.isNotNullOrEmpty(string2) || (jsonObject = JsonUtilKt.toJsonObject(string2)) == null || (strOptString = jsonObject.optString("share_previous_page")) == null) {
                    strOptString = "";
                }
                jSONObject.put("enter_from", strOptString);
                if ((unreadySharePackage instanceof LiveSharePackage) && (liveSharePackage2 = (LiveSharePackage) unreadySharePackage) != null && (shareParams = liveSharePackage2.a) != null) {
                    requestId = shareParams.getRequestId();
                } else {
                    requestId = null;
                }
                jSONObject.put("from_request_id", requestId);
                if (unreadySharePackage instanceof LiveSharePackage) {
                    liveSharePackage3 = (LiveSharePackage) unreadySharePackage;
                }
                if (liveSharePackage3 != null && (extras2 = liveSharePackage3.getExtras()) != null && (string3 = extras2.getString("ecom_share_track_params")) != null && StringUtilKt.isNotNullOrEmpty(string3) && (jsonObject2 = JsonUtilKt.toJsonObject(string3)) != null && (strOptString2 = jsonObject2.optString("share_action_type")) != null) {
                    str = strOptString2;
                }
                jSONObject.put("share_action_type", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.i.sho61", "odnot1rea2", "java/lang/Exception", ProfileManager.VERSION);
            }
            bundle.putString(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            shareBeforeShareService.LIZ("live", bundle, unreadySharePackage, new ALambdaS925S0100000_41(onDataReady, 105));
            return;
        }
        if (unreadySharePackage instanceof AwemeSharePackage) {
            InterfaceC1028550clO shareBeforeShareService2 = C1027220cjF.LIZIZ().getShareBeforeShareService();
            Bundle bundle2 = new Bundle();
            bundle2.putString(Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
            bundle2.putInt("request_page", 5);
            bundle2.putString("item_id", unreadySharePackage.getExtras().getString("aweme_id"));
            bundle2.putInt("item_type", 1);
            BcmRawChain bcmChainByFinder2 = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 20, false);
            if (bcmChainByFinder2 != null && (json = bcmChainByFinder2.toJSON()) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
            }
            bundle2.putString("bcm_chain", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("enter_from", unreadySharePackage.getExtras().getString("enter_from"));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha.imp.i.sho61", "odnot1rea2", "org/json/JSONException", ProfileManager.VERSION);
            }
            bundle2.putString(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            shareBeforeShareService2.LIZ(UGCMonitor.TYPE_VIDEO, bundle2, unreadySharePackage, new ALambdaS925S0100000_41(onDataReady, 106));
        }
    }
}
