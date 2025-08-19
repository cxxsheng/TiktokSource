package com.ss.android.ugc.aweme.ad.feed.detail;

import X.C13EO;
import X.C13G9;
import X.C13GK;
import X.C13GQ;
import X.C13GR;
import X.C13HJ;
import X.C1697780uAn;
import X.C19903112nK;
import X.C20022813Fv;
import X.InterfaceC938120aPX;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.api.TransformType;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_api.rerank.model.FeedStatus;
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
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeActionDataRecorder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.smart.IPlayletInsertAdPredictService;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class CommercializePredictService implements IPlayletInsertAdPredictService {
    public static volatile CommercializePredictService LIZJ;
    public boolean LIZ;
    public boolean LIZIZ;

    public static CommercializePredictService LIZIZ() {
        if (LIZJ == null) {
            synchronized (CommercializePredictService.class) {
                if (LIZJ == null) {
                    LIZJ = new CommercializePredictService();
                }
            }
        }
        return LIZJ;
    }

    public static C20022813Fv LIZJ() {
        String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
        String strLIZJ = PlayletAdPitayaClientExp.LIZ().LIZJ();
        String str = "aweme_playlet_insert_ad_rerank";
        if (strLIZJ == null) {
            strLIZJ = "aweme_playlet_insert_ad_rerank";
        }
        String strLIZ = PlayletAdPitayaClientExp.LIZ().LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        C20022813Fv c20022813Fv = new C20022813Fv(-1, strValueOf, strLIZJ, str, "", PlayletAdPitayaClientExp.LIZ().LIZIZ(), null, null, 448);
        c20022813Fv.LIZLLL = new C13GK<Aweme>() { // from class: X.13Gr
            @Override // X.C13GK
            public final List<C13G7<Aweme>> LIZIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C13GK
            public final void onEventV3(String str2, JSONObject jSONObject) throws JSONException {
                C12ZV.LIZ(str2, jSONObject);
            }

            @Override // X.C13GK
            public final JSONObject LIZ(TransformType transformType, Object obj) throws JSONException {
                Object objValueOf;
                Integer numValueOf;
                Long lValueOf;
                Aweme originModel = (Aweme) obj;
                Intrinsics.checkNotNullParameter(transformType, "transformType");
                Intrinsics.checkNotNullParameter(originModel, "originModel");
                Integer numValueOf2 = null;
                if (C20023613Gd.LIZ[transformType.ordinal()] != 1) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    if (originModel.isAd()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(originModel.getSeriesCurrentEpisode());
                        sb.append("_ad");
                        objValueOf = StringBuilderCache.release(sb);
                    } else {
                        objValueOf = Long.valueOf(originModel.getSeriesCurrentEpisode());
                    }
                    jSONObject.put("dolphin_id", objValueOf);
                    Video video = originModel.getVideo();
                    if (video != null) {
                        numValueOf = Integer.valueOf(video.getDuration());
                    } else {
                        numValueOf = null;
                    }
                    jSONObject.put("video_duration", numValueOf);
                    PlayProgressStruct playProgressStruct = originModel.playProgress;
                    if (playProgressStruct != null) {
                        lValueOf = Long.valueOf(playProgressStruct.playProgress);
                    } else {
                        lValueOf = null;
                    }
                    jSONObject.put("finish_video_duration", lValueOf);
                    jSONObject.put("series_idx", originModel.getSeriesCurrentEpisode());
                    jSONObject.put("is_ad", originModel.isAd());
                    if (originModel.isAd()) {
                        AdPlayletExtraInfo adPlayletExtraInfo = originModel.getAdPlayletExtraInfo();
                        if (adPlayletExtraInfo != null) {
                            numValueOf2 = Integer.valueOf(adPlayletExtraInfo.getForcePlayTime());
                        }
                        jSONObject.put("forcing_time", numValueOf2);
                        return jSONObject;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.de.CommercializePredictService$createPlayletConfig$1$1", "fillDataWithOriginModel", "java/lang/Exception", ProfileManager.VERSION);
                }
                return jSONObject;
            }
        };
        c20022813Fv.LJ = new C13EO() { // from class: X.13EL
            @Override // X.C13EO
            public final void LIZJ(C13G5 taskParams, C13G8 callback) {
                Intrinsics.checkNotNullParameter(taskParams, "taskParams");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // X.C13EO
            public final void LIZ(String appId, String business, C13EP messageHandler) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(business, "business");
                Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
            }

            @Override // X.C13EO
            public final void LIZLLL(String appId, String business, C13EK c13ek) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(business, "business");
            }

            @Override // X.C13EO
            public final void LIZIZ(C13EQ runTaskModel, JSONObject param, final C13GF callback) {
                Intrinsics.checkNotNullParameter(runTaskModel, "runTaskModel");
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                String str2 = runTaskModel.LIZ;
                if (str2 == null) {
                    str2 = "";
                }
                core.runTask(str2, new PTYTaskData(param), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.ad.feed.detail.CommercializePredictService$createPlayletConfig$1$2$runTask$1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                        JSONObject params;
                        Object objCreateFailure;
                        if (pTYError != null && pTYError.getCode() != 0) {
                            InterfaceC938120aPX interfaceC938120aPX = callback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PTY error ");
                            sb.append(pTYError);
                            interfaceC938120aPX.onFailed(new Exception(StringBuilderCache.release(sb)));
                            return;
                        }
                        JsonObject jsonObject = new JsonObject();
                        if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                            try {
                                jsonObject.add("rst", new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)));
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.de.CommercializePredictService$createPlayletConfig$1$2$runTask$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1865boximpl(objCreateFailure);
                        }
                        if (pTYError != null) {
                            jsonObject.addProperty("err_info", pTYError.toString());
                        }
                        callback.LIZ(jsonObject);
                    }
                });
            }
        };
        return c20022813Fv;
    }

    public static List LIZLLL(int i, List list) throws JSONException {
        boolean z;
        BaseRankModel baseRankModel;
        long showTime;
        FeedStatus feedStatus;
        if (list == null) {
            return null;
        }
        int iMax = Math.max(0, i - 10);
        int iMin = Math.min(list.size(), i + 10);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = (Aweme) obj;
            if (iMax <= i2 && i2 <= iMin) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                AdPlayletExtraInfo adPlayletExtraInfo = aweme.getAdPlayletExtraInfo();
                long showTime2 = 0;
                if (adPlayletExtraInfo != null) {
                    showTime = adPlayletExtraInfo.getShowTime();
                } else {
                    showTime = 0;
                }
                if (showTime > 0) {
                    if (i == i2) {
                        feedStatus = FeedStatus.CURRENT_SHOW;
                    } else {
                        feedStatus = FeedStatus.ALREADY_SHOW;
                    }
                } else {
                    feedStatus = FeedStatus.NOT_SHOW;
                }
                JSONObject jSONObjectLJJJZ = AwemeActionDataRecorder.LIZ().LJJJZ(aweme.getAid());
                try {
                    AdPlayletExtraInfo adPlayletExtraInfo2 = aweme.getAdPlayletExtraInfo();
                    if (adPlayletExtraInfo2 != null) {
                        showTime2 = adPlayletExtraInfo2.getShowTime();
                    }
                    jSONObjectLJJJZ.put("show_time", Math.abs(showTime2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.de.CommercializePredictService", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                }
                baseRankModel = new BaseRankModel(aid, feedStatus, jSONObjectLJJJZ, "hidden", aweme);
            } else {
                baseRankModel = null;
            }
            if (baseRankModel != null) {
                arrayList.add(baseRankModel);
            }
            i2 = i3;
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.smart.IPlayletInsertAdPredictService
    public final Object LIZ(C19903112nK c19903112nK, Continuation<? super C1697780uAn> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        try {
            if (!this.LIZIZ) {
                C13G9.LIZIZ.registerScene("playlet", LIZJ());
                this.LIZIZ = true;
            }
            if (this.LIZ) {
                C1697780uAn c1697780uAn = new C1697780uAn(-1, -1, false);
                Result.m1866constructorimpl(c1697780uAn);
                cancellableContinuationImpl.resumeWith(c1697780uAn);
            } else {
                this.LIZ = true;
                C13G9 c13g9 = C13G9.LIZIZ;
                C13GR c13gr = new C13GR(3, C13HJ.LIZIZ(c19903112nK), null, 30, null, C13HJ.LIZ(c19903112nK), 20);
                List listLIZLLL = LIZLLL(c19903112nK.LIZIZ, c19903112nK.LIZJ);
                Intrinsics.checkNotNull(listLIZLLL, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.dolphin_api.rerank.model.BaseRankModel<com.ss.android.ugc.aweme.feed.model.Aweme>>");
                c13g9.startRankTask("playlet", c13gr, listLIZLLL, new C13GQ<Aweme>() { // from class: X.13HF
                    @Override // X.C13GQ
                    public final void onFailed(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        CancellableContinuation<C1697780uAn> cancellableContinuation = cancellableContinuationImpl;
                        C1697780uAn c1697780uAn2 = new C1697780uAn(-1, -1, false);
                        Result.m1866constructorimpl(c1697780uAn2);
                        cancellableContinuation.resumeWith(c1697780uAn2);
                        this.LIZ = false;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("startRankTask: onFailed: ");
                        sb.append(throwable);
                        AdALogHelper.LIZJ("PlayletAdHandler", StringBuilderCache.release(sb));
                        EnsureManager.ensureNotReachHere(throwable);
                    }

                    @Override // X.C13GQ
                    public final void LIZ(C20022913Fw<Aweme> result) {
                        JSONObject jSONObjectOptJSONObject;
                        Intrinsics.checkNotNullParameter(result, "result");
                        JSONObject jSONObject = result.LIZIZ;
                        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("result_params")) != null) {
                            CancellableContinuation<C1697780uAn> cancellableContinuation = cancellableContinuationImpl;
                            C1697780uAn c1697780uAn2 = new C1697780uAn(jSONObjectOptJSONObject.optInt("next_req_ad_type", -1), jSONObjectOptJSONObject.optInt("force_ad_play_time", -1), jSONObjectOptJSONObject.optBoolean("next_req_current_time", false));
                            Result.m1866constructorimpl(c1697780uAn2);
                            cancellableContinuation.resumeWith(c1697780uAn2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("startRankTask: onSuccess: result_params = ");
                            sb.append(jSONObjectOptJSONObject);
                            AdALogHelper.LIZIZ("PlayletAdHandler", StringBuilderCache.release(sb));
                        }
                        this.LIZ = false;
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.de.CommercializePredictService", "startPredict", "java/lang/Exception", ProfileManager.VERSION);
            C1697780uAn c1697780uAn2 = new C1697780uAn(-1, -1, false);
            Result.m1866constructorimpl(c1697780uAn2);
            cancellableContinuationImpl.resumeWith(c1697780uAn2);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
