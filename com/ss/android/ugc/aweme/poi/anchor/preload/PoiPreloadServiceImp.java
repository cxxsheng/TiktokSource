package com.ss.android.ugc.aweme.poi.anchor.preload;

import X.C1903680zWt;
import X.C20033313Jw;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.poi.bean.LiveLifePitayaPreloadInfo;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer;
import com.ss.android.ugc.aweme.poi.settings.PoiAnchorPreloadAb;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PoiPreloadServiceImp implements IPoiPreloadServer {
    public static volatile PoiPreloadServiceImp LIZ;

    public static PoiPreloadServiceImp LJII() {
        if (LIZ == null) {
            synchronized (PoiPreloadServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new PoiPreloadServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer
    public final LiveData<LiveLifePitayaPreloadInfo> LIZJ() {
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        return C20033313Jw.LIZJ;
    }

    public static IPoiPreloadServer LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiPreloadServer.class, false);
        if (serviceFromMap != null) {
            return (IPoiPreloadServer) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer
    public final void LJFF() {
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        if (!PoiAnchorPreloadAb.LIZJ()) {
            ALog.d("PoiPreloadManager", "pitaya 开关关闭 不注册");
            return;
        }
        ALog.d("PoiPreloadManager", "开始注册生服锚点pitaya事件");
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.poi.anchor.preload.PoiPreloadManager$registerPoiEvent$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerApplogRunEventCallback("poi_preload_galileo", new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.poi.anchor.preload.PoiPreloadManager$registerPoiEvent$1.1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                        JSONObject params;
                        String version;
                        try {
                            Gson gson = C20033313Jw.LIZIZ;
                            JSONObject params2 = null;
                            if (pTYTaskData != null) {
                                params = pTYTaskData.getParams();
                            } else {
                                params = null;
                            }
                            LiveLifePitayaPreloadInfo liveLifePitayaPreloadInfo = (LiveLifePitayaPreloadInfo) gson.fromJson(String.valueOf(params), LiveLifePitayaPreloadInfo.class);
                            if (liveLifePitayaPreloadInfo != null) {
                                liveLifePitayaPreloadInfo.setSource("pitaya");
                                if (pTYPackageInfo == null) {
                                    version = null;
                                } else {
                                    version = pTYPackageInfo.getVersion();
                                }
                                liveLifePitayaPreloadInfo.setVersion(version);
                                if (PoiAnchorPreloadAb.LIZLLL().LIZLLL()) {
                                    ThreadUtilsKt.runOnMainThread(new ALambdaS871S0100000_40(liveLifePitayaPreloadInfo, 236));
                                } else {
                                    C20033313Jw.LIZJ.postValue(liveLifePitayaPreloadInfo);
                                }
                                ThreadUtilsKt.runOnMainThread(new ALambdaS871S0100000_40(liveLifePitayaPreloadInfo, 237));
                            }
                            StringBuilder sb = new StringBuilder("pitaya 结果 ");
                            if (pTYTaskData != null) {
                                params2 = pTYTaskData.getParams();
                            }
                            sb.append(params2);
                            ALog.d("PoiPreloadManager", sb.toString());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.pre1.PoiPreloadManager$registerPoiEvent$1$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    }
                });
            }
        });
        int i = C1903680zWt.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer
    public final void LIZLLL(Aweme aweme, LiveLifePitayaPreloadInfo liveLifePitayaPreloadInfo) {
        int delayTime;
        C20033313Jw.LJFF = aweme;
        C20033313Jw.LJI = liveLifePitayaPreloadInfo;
        if (liveLifePitayaPreloadInfo != null) {
            delayTime = liveLifePitayaPreloadInfo.getDelayTime();
        } else {
            delayTime = C20033313Jw.LIZLLL;
        }
        C20033313Jw.LJII = delayTime;
        C20033313Jw.LJIIIIZZ = false;
        C20033313Jw.LJIIIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer
    public final boolean LJ(Aweme aweme, String str) {
        if (!PoiAnchorPreloadAb.LJ(aweme, str) && !PoiAnchorPreloadAb.LIZ(aweme, str)) {
            return false;
        }
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        return C20033313Jw.LJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer
    public final void LIZIZ(final Aweme aweme, final String str) {
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        if (aweme != null && PoiAnchorPreloadAb.LIZ(aweme, str)) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ALog.d("PoiPreloadManager", "runLocalLifeTask start");
            final String strLJI = PoiAnchorPreloadAb.LIZLLL().LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.poi.anchor.preload.PoiPreloadManager$runLocalLifeTask$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    int duration;
                    String productType;
                    PoiExtJsonStruct poiExtJsonStruct;
                    PoiBackendType poiBackendType;
                    int iIntValue;
                    String str2;
                    IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                    String str3 = strLJI;
                    JSONObject jSONObject = new JSONObject();
                    Aweme aweme2 = aweme;
                    String str4 = str;
                    try {
                        String aid = aweme2.getAid();
                        if (aid == null) {
                            aid = "0";
                        }
                        jSONObject.put("aweme_id", aid);
                        jSONObject.put("aweme_type", aweme2.getAwemeType());
                        String desc = aweme2.getDesc();
                        if (desc == null) {
                            desc = "";
                        }
                        jSONObject.put("desc", desc);
                        jSONObject.put("enter_from", str4);
                        FeedEventCardInfo feedEventCardInfo = aweme2.feedEventCardInfo;
                        if (feedEventCardInfo != null && (str2 = feedEventCardInfo.businessId) != null) {
                            jSONObject.put("feed_event_card_business_id", str2);
                        }
                        String str5 = aweme2.itemPitayaParam;
                        if (str5 != null) {
                            jSONObject.put("item_pitaya_param", new JSONObject(str5));
                        }
                        Video video = aweme2.getVideo();
                        if (video != null) {
                            duration = video.getDuration();
                        } else {
                            duration = 0;
                        }
                        jSONObject.put("duration", duration);
                        AnchorInfo anchorInfo = aweme2.getAnchorInfo();
                        if (anchorInfo != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            Integer type = anchorInfo.getType();
                            if (type != null) {
                                iIntValue = type.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            jSONObject2.put("type", iIntValue);
                            jSONObject2.put(MiPushMessage.KEY_EXTRA, anchorInfo.getExtra());
                            jSONObject2.put("title_tag", anchorInfo.getTitleTag());
                            jSONObject2.put("log_extra", anchorInfo.getLogExtra());
                            jSONObject.put("anchor_info", jSONObject2);
                        }
                        String str6 = aweme2.extraInfo;
                        if (str6 != null) {
                            jSONObject.put("extra_info", str6);
                        }
                        jSONObject.put("is_life_item", aweme2.isLifeItem);
                        PoiStruct poiStruct = aweme2.getPoiStruct();
                        if (poiStruct != null && (poiBackendType = poiStruct.poiBackendType) != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("code", poiBackendType.getCode());
                            jSONObject3.put("name", poiBackendType.getName());
                            jSONObject.put("poi_backend_type", jSONObject3);
                        }
                        PoiStruct poiStruct2 = aweme2.getPoiStruct();
                        if (poiStruct2 != null && (poiExtJsonStruct = poiStruct2.poiJsonStruct) != null) {
                            productType = poiExtJsonStruct.getProductType();
                        } else {
                            productType = null;
                        }
                        jSONObject.put("product_type", productType);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.pre1.PoiPreloadManager$runLocalLifeTask$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
                    PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
                    final String str7 = str;
                    final Aweme aweme3 = aweme;
                    final long j = jCurrentTimeMillis;
                    core.runTask(str3, pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.poi.anchor.preload.PoiPreloadManager$runLocalLifeTask$1.2
                        @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                        public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                            JSONObject params;
                            String version;
                            try {
                                C20033313Jw c20033313Jw2 = C20033313Jw.LIZ;
                                Gson gson = C20033313Jw.LIZIZ;
                                JSONObject params2 = null;
                                if (pTYTaskData2 != null) {
                                    params = pTYTaskData2.getParams();
                                } else {
                                    params = null;
                                }
                                LiveLifePitayaPreloadInfo liveLifePitayaPreloadInfo = (LiveLifePitayaPreloadInfo) gson.fromJson(String.valueOf(params), LiveLifePitayaPreloadInfo.class);
                                if (liveLifePitayaPreloadInfo != null) {
                                    liveLifePitayaPreloadInfo.setSource("smart");
                                    if (pTYPackageInfo == null) {
                                        version = null;
                                    } else {
                                        version = pTYPackageInfo.getVersion();
                                    }
                                    liveLifePitayaPreloadInfo.setVersion(version);
                                    if (PoiAnchorPreloadAb.LIZ(aweme3, str7)) {
                                        ThreadUtilsKt.runOnMainThread(new ALambdaS871S0100000_40(liveLifePitayaPreloadInfo, 238));
                                    } else {
                                        C20033313Jw.LIZJ.postValue(liveLifePitayaPreloadInfo);
                                    }
                                    ThreadUtilsKt.runOnMainThread(new ALambdaS871S0100000_40(liveLifePitayaPreloadInfo, 239));
                                }
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("local life  pitaya 执行耗时 ");
                                sb.append(jCurrentTimeMillis2 - j);
                                ALog.d("PoiPreloadManager", StringBuilderCache.release(sb));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("local life  pitaya 结果 ");
                                if (pTYTaskData2 != null) {
                                    params2 = pTYTaskData2.getParams();
                                }
                                sb2.append(params2);
                                ALog.d("PoiPreloadManager", StringBuilderCache.release(sb2));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.an.pre1.PoiPreloadManager$runLocalLifeTask$1$2", "ores", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e2);
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer
    public final void LIZ(Aweme aweme, String str) {
        String aid;
        String str2;
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        if (PoiAnchorPreloadAb.LIZLLL().LIZLLL()) {
            C20033313Jw.LJ.storeBoolean("life_poi_pitaya_result_key_for_smart", false);
        }
        if (PoiAnchorPreloadAb.LIZ(aweme, str)) {
            C20033313Jw.LJ.storeBoolean("life_poi_local_life_pitaya_result_key_for_smart", true);
        }
        if (aweme != null) {
            String aid2 = aweme.getAid();
            Aweme aweme2 = C20033313Jw.LJFF;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid) && (str2 = C20033313Jw.LJIIIZ) != null) {
                int i = C1903680zWt.LIZ;
                C1903680zWt.LIZ(str2);
            }
        }
    }
}
