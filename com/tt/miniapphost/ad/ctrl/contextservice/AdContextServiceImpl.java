package com.tt.miniapphost.ad.ctrl.contextservice;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.media.VideoService;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.callback.JumpAdCallback;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.DrawAdManager;
import com.tt.miniapp.ad.model.AdModel;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AdContextServiceImpl extends AdContextService {
    public volatile AdInfoData adInfo;
    public JSONArray cacheAdModelArray;
    public List<AdModel> cacheAdModelList;
    public DrawAdManager drawAdManager;
    public Boolean drawAdPreload;
    public int mVideoAdPlayCount;
    public int mVideoAdPlayFinishCount;

    private String notNullString(String str) {
        if (str == null) {
            return null;
        }
        return str;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public int getVideoAdPlayCount() {
        return this.mVideoAdPlayCount;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public int getVideoAdPlayFinishCount() {
        return this.mVideoAdPlayFinishCount;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public boolean canJumpAd() {
        return super.canJumpAd();
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public int getAndResetIsPreload() {
        int i = this.isPreload;
        this.isPreload = 0;
        return i;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public void increaseVideoAdPlayCount() {
        this.mVideoAdPlayCount++;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public void initAdCount() {
        this.mVideoAdPlayCount = 0;
        this.mVideoAdPlayFinishCount = 0;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public boolean jumpAd() {
        return super.jumpAd();
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public void recordAdShowForRevisitGuide() {
        ((RevisitGuideService) getAppContext().getService(RevisitGuideService.class)).recordAdShow();
    }

    public void resetAdInfo() {
        this.adInfo = null;
        this.responseCode = 0;
        this.responseMessage = "";
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public int getAdTag() {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.getAdTag();
        }
        return 0;
    }

    public String getAid() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public String getGroupId() {
        return ((DiversionTool) getAppContext().getService(DiversionTool.class)).getGroupId();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        resetAdInfo();
        DrawAdManager drawAdManager = this.drawAdManager;
        if (drawAdManager != null) {
            drawAdManager.removeIsRequest(getAppContext().getAppInfo().getAppId());
        }
    }

    private boolean drawAdPreloadEnable() {
        if (this.drawAdPreload == null) {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("draw_ad_preload");
            if (settingJson != null) {
                this.drawAdPreload = Boolean.valueOf(settingJson.optBoolean("open", false));
            } else {
                this.drawAdPreload = Boolean.FALSE;
            }
        }
        return this.drawAdPreload.booleanValue();
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public JSONObject getRitRelationMap() {
        JSONObject jSONObject = new JSONObject();
        try {
            MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
            if (metaInfo != null) {
                return new JSONObject(metaInfo.getRitRelationArray());
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ct.con8.adc5", "gritrel1ma", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public List<AdModel> getAdList() {
        JSONArray adArray;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && (adArray = metaInfo.getAdArray()) != null && adArray != this.cacheAdModelArray) {
            ArrayList arrayList = new ArrayList();
            try {
                int length = adArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(AdModel.parseAd(JSONArrayProtectorUtils.getJSONObject(adArray, i)));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ct.con8.adc5", "gadli", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("AdContextService", "parse ad config fail", e);
            }
            this.cacheAdModelList = arrayList;
            this.cacheAdModelArray = adArray;
        }
        return this.cacheAdModelList;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public Object getPreloadDrawAdInfo(boolean z) {
        AdInfoData adInfoData = this.adInfo;
        if (z) {
            resetAdInfo();
        }
        return adInfoData;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public void increaseVideoAdPlayFinishCount(int i) {
        this.mVideoAdPlayFinishCount += i;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public boolean jumpAdV2(String str) {
        return super.jumpAdV2(str);
    }

    public AdContextServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.cacheAdModelList = new ArrayList();
        this.mVideoAdPlayCount = 0;
        this.mVideoAdPlayFinishCount = 0;
        this.drawAdManager = ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).createDrawAdManager(new DrawAdManager.Callback() { // from class: com.tt.miniapphost.ad.ctrl.contextservice.AdContextServiceImpl.2
            @Override // com.tt.miniapp.ad.manager.DrawAdManager.Callback
            public void onDrawAdStateChange(String str, int i, String str2, String str3) {
            }

            @Override // com.tt.miniapp.ad.context.AdContext
            public BdpAppContext getAppContext() {
                return AdContextServiceImpl.this.getAppContext();
            }
        }, -1);
    }

    public boolean isAdUnitIdAllowedInLive(String str) {
        List<AdModel> adList = getAdList();
        if (adList != null) {
            for (AdModel adModel : adList) {
                if (adModel != null && str.equals(adModel.adid)) {
                    return adModel.isAllowedInLive;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public String getFirstValidAdUnitId(AdType adType) {
        List<AdModel> adList;
        if (((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), adType) && (adList = getAdList()) != null && !adList.isEmpty()) {
            int size = adList.size();
            for (int i = 0; i < size; i++) {
                AdModel adModel = adList.get(i);
                if (adModel != null && TextUtils.equals(adType.getStrType(), adModel.type) && adModel.status == 1) {
                    return adModel.adid;
                }
            }
        }
        return null;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public Map<String, Object> getMpParamsDataMap(String str) {
        IAppInfo appInfo = getAppContext().getAppInfo();
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        HashMap map = new HashMap();
        map.put("ad_unit_id", notNullString(str));
        map.put("aid", notNullString(getAid()));
        map.put("launch_from", notNullString(appInfo.getLaunchFrom()));
        map.put("micro_scene", notNullString(appInfo.getScene()));
        map.put("micro_location", notNullString(MiniAppSchemaParseHelper.INSTANCE.getLocation(schemeInfo)));
        map.put("applet_is_preview", Boolean.valueOf(appInfo.isLocalTest()));
        map.put("mp_id", appInfo.getAppId());
        map.put("mp_type", appInfo.getTechType());
        if (schemeInfo != null) {
            JSONObject bdpLog = schemeInfo.getBdpLog();
            if (bdpLog != null) {
                map.put("author_id", bdpLog.opt("author_id"));
                map.put("enter_from_merge", bdpLog.opt("enter_from_merge"));
                map.put("enter_position", bdpLog.opt("enter_position"));
                map.put("entrance_form", bdpLog.opt("entrance_form"));
            }
            map.put("schema", schemeInfo.toSchema());
        }
        return map;
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public void canJumpAdV2(String str, JumpAdCallback jumpAdCallback) throws InterruptedException {
        super.canJumpAdV2(str, jumpAdCallback);
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public void preloadDrawAd(BdpAppContext bdpAppContext, AdCallback adCallback) {
        AdEventServiceImpl.drawAdPreloadStart(bdpAppContext);
        boolean zDrawAdPreloadEnable = drawAdPreloadEnable();
        if (this.adInfo != null) {
            AdEventServiceImpl.drawAdPreloadEndSuccess(bdpAppContext, Boolean.valueOf(zDrawAdPreloadEnable), this.adInfo.type.getValue(), 1, this.isPreload);
            adCallback.onSuccess();
        } else {
            DrawAdManager drawAdManager = this.drawAdManager;
            if (drawAdManager != null) {
                drawAdManager.requestDrawAd(bdpAppContext, true, new AnonymousClass1(zDrawAdPreloadEnable, bdpAppContext, adCallback));
            } else {
                adCallback.onContextException();
                AdEventServiceImpl.drawAdPreloadEndFail(bdpAppContext, "none", 1, "manager is null", 0, 0);
            }
        }
    }

    /* renamed from: com.tt.miniapphost.ad.ctrl.contextservice.AdContextServiceImpl$1, reason: invalid class name */
    public class AnonymousClass1 implements DrawAdManager.DrawAdRequestCallback {
        public final /* synthetic */ AdCallback val$adCallback;
        public final /* synthetic */ BdpAppContext val$context;
        public final /* synthetic */ boolean val$drawAdPreloadEnable;

        @Override // com.tt.miniapp.ad.manager.DrawAdManager.DrawAdRequestCallback
        public void onSuccess(boolean z, Object obj) {
            boolean z2;
            if (AdContextServiceImpl.this.adInfo == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (obj instanceof AdInfoData) {
                AdContextServiceImpl.this.adInfo = (AdInfoData) obj;
            }
            if (AdContextServiceImpl.this.adInfo != null) {
                final String value = AdContextServiceImpl.this.adInfo.type.getValue();
                if (z2 && MicroAppDrawAdView.AdType.VIDEO.getValue().equals(value) && this.val$drawAdPreloadEnable && !TextUtils.isEmpty(AdContextServiceImpl.this.adInfo.playAddr)) {
                    AdEventServiceImpl.drawAdVideoPreloadStart(this.val$context);
                    VideoService videoService = (VideoService) AdContextServiceImpl.this.getAppContext().getService(VideoService.class);
                    String str = AdContextServiceImpl.this.adInfo.playAddr;
                    final BdpAppContext bdpAppContext = this.val$context;
                    videoService.createPreloadVideoTask(819200L, str, null, null, null, null, null, null, null, new Function1() { // from class: X.0JID
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return this.a.lambda$onSuccess$0(bdpAppContext, value, (Integer) obj2);
                        }
                    }, new Function2() { // from class: X.0JIC
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return this.a.lambda$onSuccess$1(bdpAppContext, value, (Integer) obj2, (Exception) obj3);
                        }
                    });
                } else {
                    AdEventServiceImpl.drawAdPreloadEndSuccess(this.val$context, Boolean.valueOf(this.val$drawAdPreloadEnable), value, 1, AdContextServiceImpl.this.isPreload);
                }
                this.val$adCallback.onSuccess();
                return;
            }
            this.val$adCallback.onFailure(3, "adInfo == null", 1, "F");
            AdEventServiceImpl.drawAdPreloadEndFail(this.val$context, "none", 3, "adInfo == null", 0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onSuccess$0(BdpAppContext bdpAppContext, String str, Integer num) {
            BdpLogger.i("AdContextService", "createPreloadVideoTask successed");
            AdEventServiceImpl.drawAdVideoPreloadEndSuccess(bdpAppContext);
            AdContextServiceImpl.this.isPreload = 1;
            AdEventServiceImpl.drawAdPreloadEndSuccess(bdpAppContext, Boolean.TRUE, str, 0, AdContextServiceImpl.this.isPreload);
            return null;
        }

        @Override // com.tt.miniapp.ad.manager.DrawAdManager.DrawAdRequestCallback
        public void onFailure(int i, String str, String str2) {
            AdContextServiceImpl adContextServiceImpl = AdContextServiceImpl.this;
            adContextServiceImpl.responseCode = i;
            adContextServiceImpl.responseMessage = str;
            this.val$adCallback.onFailure(i, str, i, str2);
            AdEventServiceImpl.drawAdPreloadEndFail(this.val$context, "none", i, str, 0, 0);
        }

        public AnonymousClass1(boolean z, BdpAppContext bdpAppContext, AdCallback adCallback) {
            this.val$drawAdPreloadEnable = z;
            this.val$context = bdpAppContext;
            this.val$adCallback = adCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onSuccess$1(BdpAppContext bdpAppContext, String str, Integer num, Exception exc) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createPreloadVideoTask failed:");
            sb.append(exc.getMessage());
            BdpLogger.e("AdContextService", StringBuilderCache.release(sb));
            AdEventServiceImpl.drawAdVideoPreloadEndFail(bdpAppContext, 1, exc.getMessage());
            AdContextServiceImpl.this.isPreload = 0;
            AdEventServiceImpl.drawAdPreloadEndSuccess(bdpAppContext, Boolean.TRUE, str, 0, AdContextServiceImpl.this.isPreload);
            return null;
        }
    }

    @Override // com.tt.miniapp.ad.context.AdContextService
    public AdResultModel checkAdUnitId(String str, AdType adType) {
        if (!((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), adType)) {
            return new AdResultModel(1006, "The scene does not support advertising", 5, "D");
        }
        if (inDisableAdType(adType)) {
            return new AdResultModel(1009, "user is anchor and recording screen", 5, "D");
        }
        String strType = adType.getStrType();
        if (TextUtils.isEmpty(str)) {
            return new AdResultModel(1001, "The adUnitId is empty", 2, "D");
        }
        if (AdType.APP_FEED.getStrType().equals(strType)) {
            strType = AdType.APP_BANNER.getStrType();
        }
        List<AdModel> adList = getAdList();
        int size = adList.size();
        for (int i = 0; i < size; i++) {
            AdModel adModel = adList.get(i);
            if (adModel != null && TextUtils.equals(str, adModel.adid) && TextUtils.equals(strType, adModel.type)) {
                int i2 = adModel.status;
                if (i2 == 0) {
                    return new AdResultModel(1008, "The adUnitId is closed", 2, "D");
                }
                if (i2 == 1) {
                    return new AdResultModel(adModel);
                }
                if (i2 == -1) {
                    return new AdResultModel(1007, "The adUnitId is prohibit", 2, "D");
                }
            }
        }
        return new AdResultModel(1002, "The adUnitId is invalid", 2, "D");
    }
}
