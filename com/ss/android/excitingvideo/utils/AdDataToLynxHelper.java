package com.ss.android.excitingvideo.utils;

import X.AbstractC21454518qy;
import X.C21433118nW;
import android.text.TextUtils;
import com.bytedance.android.ad.rewarded.lynx.LynxTemplateLoadData;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.IRewardOneMoreFragmentListener;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdDataToLynxHelper {
    public static void putOHRStatus(JSONObject jSONObject) throws JSONException {
        Integer numLJFF;
        AbstractC21454518qy abstractC21454518qy = (AbstractC21454518qy) BDAServiceManager.getService(AbstractC21454518qy.class);
        if (abstractC21454518qy == null || jSONObject == null || (numLJFF = abstractC21454518qy.LJFF()) == null) {
            return;
        }
        int iIntValue = numLJFF.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                jSONObject.put("ohr_status", 1);
                return;
            }
            return;
        }
        jSONObject.put("ohr_status", 0);
    }

    public static void putMpExtraParams(JSONObject jSONObject, Map<String, Object> map) throws JSONException {
        JSONObject extraJsonObject = ToolUtils.getExtraJsonObject(map);
        if (extraJsonObject != null) {
            jSONObject.put("extra_info", extraJsonObject);
        }
    }

    public static void putCoinExtra(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject2 != null && jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("inspire_ad_info")) != null) {
            ExtensionsKt.putAll(jSONObjectOptJSONObject2, jSONObject2);
        }
    }

    public static void putRewardExtra(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 != null) {
            try {
                jSONObject.put("reward_extra", jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.AdDataToLynxHelper", "putRewardExtra", "org/json/JSONException", ProfileManager.VERSION);
                RewardLogUtils.debug("putRewardExtra " + e);
            }
        }
    }

    public static JSONObject getAdDataToLynx(VideoAd videoAd, IRewardOneMoreFragmentListener iRewardOneMoreFragmentListener, LynxTemplateLoadData lynxTemplateLoadData) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        if (videoAd == null) {
            return null;
        }
        if (videoAd.isUseLynxDataOnly()) {
            return new JSONObject();
        }
        JSONObject adData = videoAd.getAdData();
        ExcitingAdParamsModel adParamsModel = videoAd.getAdParamsModel();
        if (adParamsModel != null) {
            try {
                String coinExtraStr = adParamsModel.getCoinExtraStr();
                if (!TextUtils.isEmpty(coinExtraStr)) {
                    jSONObject = new JSONObject(coinExtraStr);
                } else {
                    jSONObject = null;
                }
                String rewardExtra = adParamsModel.getRewardExtra();
                if (!TextUtils.isEmpty(rewardExtra)) {
                    if (rewardExtra.equals(coinExtraStr)) {
                        jSONObject2 = jSONObject;
                    } else {
                        jSONObject2 = new JSONObject(rewardExtra);
                    }
                }
                putCoinExtra(adData, jSONObject);
                putRewardExtra(adData, jSONObject2);
                putMpExtraParams(adData, adParamsModel.getMpParamsDataMap());
                if (adParamsModel.getBannerType() != -1) {
                    adData.put("banner_type", adParamsModel.getBannerType());
                }
                adData.put("reward_info", adParamsModel.getRewardInfo());
                ExtensionsKt.putAll(adData, jSONObject);
                if (!TextUtils.isEmpty(adParamsModel.getTaskParams()) && FlavorUtils.isToutiao()) {
                    adData.put("preload_ad", 1);
                }
                adData.put("ad_from", adParamsModel.getAdFrom());
                adData.put("creator_id", adParamsModel.getCreatorId());
                adData.put("rit_identity", adParamsModel.getRitIdentity());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.AdDataToLynxHelper", "getAdDataToLynx", "org/json/JSONException", ProfileManager.VERSION);
                return adData;
            }
        }
        putOHRStatus(adData);
        adData.put("sdk_version", "3.8.3");
        if (iRewardOneMoreFragmentListener != null && iRewardOneMoreFragmentListener.getRewardOnceMoreAdParams() != null) {
            C21433118nW rewardOnceMoreAdParams = iRewardOneMoreFragmentListener.getRewardOnceMoreAdParams();
            adData.put("reward_one_more", rewardOnceMoreAdParams.LJ);
            adData.put("reward_one_more_count", rewardOnceMoreAdParams.LIZLLL - 1);
        } else {
            adData.put("reward_one_more", 1);
        }
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class);
        if (iAppContextDepend != null) {
            adData.put(Constants.EXTRA_KEY_APP_VERSION, iAppContextDepend.getVersionName());
        }
        if (lynxTemplateLoadData != null) {
            adData.put("container_id", lynxTemplateLoadData.LIZLLL);
            adData.put("render_mode", lynxTemplateLoadData.LIZIZ.getDesc());
            adData.put("inspire_time_max", lynxTemplateLoadData.LIZJ);
        }
        adData.put("ad_count", videoAd.getAdCount());
        adData.put("ad_index", videoAd.getAdIndex());
        return adData;
    }
}
