package com.bytedance.ttcjpaysdk.code.skm.api;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.CJSkmEnterParams;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.CodeVerifyData;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.PluginReadyInfo;
import com.bytedance.ttcjpaysdk.code.skm.api.callback.PayeeSaveCodeImgCallback;
import com.bytedance.ttcjpaysdk.code.skm.api.callback.PayeeVoiceBroadcastAbility;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.ICJSkmHostService;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface CJSkmService extends ICJService {
    void afterPluginInstalled(PluginReadyInfo pluginReadyInfo);

    JSONObject getCacheExtra();

    void getDownloadPayeeCodeImg(PayeeSaveCodeImgCallback payeeSaveCodeImgCallback);

    ICJSkmExperimentApi getExperimentApi();

    Map<String, ICJSkmHostService.PushMsgListener> getPushMsgListeners();

    RouteInterceptor getRouteInterceptor();

    PayeeVoiceBroadcastAbility getVoiceBroadcastAbility();

    void receiveQrCodeScanImg(Bitmap bitmap, List<? extends PointF> list, JSONObject jSONObject);

    void registerPushMsgListener();

    void savePayeeCodeToAlbum(Context context, PayeeSaveCodeImgCallback payeeSaveCodeImgCallback);

    void startSkmPayeeActivity(Activity activity, CJSkmEnterParams cJSkmEnterParams);

    void startSkmPayerActivity(Activity activity, CJSkmEnterParams cJSkmEnterParams);

    boolean verifyCodeSync(Context context, CodeVerifyData codeVerifyData);
}
