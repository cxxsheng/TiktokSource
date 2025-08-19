package com.ss.android.ugc.aweme.commercialize.pitaya.controller;

import X.C1007470cDO;
import X.C146D;
import X.C1674810tZk;
import X.C192P;
import X.C19B6;
import X.C19BC;
import X.C19BE;
import Y.AObserverS272S0100000_44;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.AdSoftAnchorChange;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS71S1300000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AnchorChangeModelController implements C19B6 {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public boolean LIZJ;
    public AnchorAnimation LIZLLL;
    public FeedItemFragmentVM LJ;
    public AdFeedPlayerVM LJFF;
    public final Integer LJI;
    public final Long LJII;
    public C19BE LJIIIIZZ;
    public C146D LJIIIZ;
    public Aweme LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public final AObserverS272S0100000_44 LJIILIIL;

    public AnchorChangeModelController() {
        Long lValueOf;
        Lazy lazy = AdSoftAnchorChange.LIZIZ;
        this.LJI = ((C19BC) lazy.getValue()).LIZJ();
        if (((C19BC) lazy.getValue()).LIZIZ() != null) {
            lValueOf = Long.valueOf(r0.intValue());
        } else {
            lValueOf = null;
        }
        this.LJII = lValueOf;
        this.LJIIJJI = -1L;
        this.LJIIL = -1L;
        this.LJIILIIL = new AObserverS272S0100000_44(this, 6);
    }

    public final C1007470cDO LIZIZ() {
        Integer numValueOf;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        C1007470cDO c1007470cDO = new C1007470cDO();
        c1007470cDO.LIZIZ(this.LJIIL, "origin_double_line_time");
        long jCoerceAtLeast = 0;
        if (this.LJIIJJI > 0) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - this.LJIIJJI, 0L);
        }
        c1007470cDO.LIZIZ(jCoerceAtLeast, "anchor_show_time");
        Aweme aweme = this.LJIIJ;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
        } else {
            numValueOf = null;
        }
        c1007470cDO.LIZJ(numValueOf, "anchor_type");
        return c1007470cDO;
    }

    @Override // X.C19B6
    public final void clear() {
        QArchLiveData<Boolean> qArchLiveData;
        AdALogHelper.LIZIZ("AnchorModelController", "clear: ");
        FeedItemFragmentVM feedItemFragmentVM = this.LJ;
        if (feedItemFragmentVM != null && (qArchLiveData = feedItemFragmentVM.C3) != null) {
            qArchLiveData.removeObserver(this.LJIILIIL);
        }
        C19BE c19be = this.LJIIIIZZ;
        if (c19be != null) {
            QmiHandler.removeCallbacksAndMessages2(c19be.LJ, null);
            c19be.LIZLLL.quitSafely();
        }
        this.LJIIIIZZ = null;
        this.LIZIZ = false;
        this.LIZ = false;
        this.LIZJ = false;
    }

    @Override // X.C19B6
    public final void LIZ(final C146D provider, final Aweme aweme, final String modelName, final Function1 result) throws JSONException {
        CommonAnchorStruct commonAnchorStruct;
        long j;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAnimation anchorAnimation;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(result, "result");
        if (AwemeAdRankUtilsKt.LIZIZ(aweme) && (commonAnchorStruct = aweme.commonAnchor) != null && commonAnchorStruct.basicInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPredict:");
            sb.append(modelName);
            sb.append(" ,  hasChangeDoubleLine = ");
            sb.append(this.LIZ);
            sb.append(" , needChangeDoubleLineFromBind = ");
            sb.append(this.LIZJ);
            AdALogHelper.LIZIZ("AnchorModelController", StringBuilderCache.release(sb));
            if (!this.LIZ && !this.LIZJ) {
                this.LJIIJ = aweme;
                this.LJIIIZ = provider;
                CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct = commonAnchorStruct2.basicInfo) != null && (anchorAnimation = commonAnchorBasicInfoStruct.animation) != null) {
                    j = anchorAnimation.delay;
                } else {
                    j = -1;
                }
                this.LJIIL = j;
                LIZJ(aweme, modelName, result, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController$startPredict$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("bind 触发预测 可以修改anchor ");
                        sb2.append(this.this$0.LIZIZ);
                        sb2.append(": 转双：");
                        sb2.append(zBooleanValue);
                        sb2.append(",  maxCount = ");
                        sb2.append(this.this$0.LJI);
                        sb2.append(" , interval = ");
                        sb2.append(this.this$0.LJII);
                        sb2.append(" , worker = ");
                        sb2.append(this.this$0.LJIIIIZZ);
                        AdALogHelper.LIZIZ("AnchorModelController", StringBuilderCache.release(sb2));
                        if (this.this$0.LIZIZ) {
                            AnchorChangeModelController anchorChangeModelController = this.this$0;
                            C146D c146d = provider;
                            anchorChangeModelController.getClass();
                            MapModeKtxKt.runOnUiThread(anchorChangeModelController, 0L, new ALambdaS569S0200000_44(c146d, anchorChangeModelController, 30));
                            if (zBooleanValue) {
                                this.this$0.LIZJ = true;
                            } else {
                                AnchorChangeModelController anchorChangeModelController2 = this.this$0;
                                anchorChangeModelController2.LIZJ = false;
                                Aweme aweme2 = aweme;
                                String str = modelName;
                                Function1<C192P, Unit> function1 = result;
                                if (anchorChangeModelController2.LJI != null && anchorChangeModelController2.LJII != null && anchorChangeModelController2.LJIIIIZZ == null) {
                                    anchorChangeModelController2.LJIIIIZZ = new C19BE(new ALambdaS71S1300000_44(anchorChangeModelController2, (AnchorChangeModelController) aweme2, (Aweme) str, (String) function1, (Function1<? super C192P, Unit>) 1), anchorChangeModelController2.LJI.intValue(), anchorChangeModelController2.LJII.longValue());
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            result.invoke(null);
            return;
        }
        result.invoke(null);
    }

    public final void LIZJ(Aweme aweme, String str, final Function1<? super C192P, Unit> function1, final Function1<? super Boolean, Unit> function12) throws JSONException {
        long jLongValue;
        int adSourceType;
        String type;
        C1674810tZk c1674810tZkZk1;
        String logExtra;
        Long creativeId;
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("item_id", aweme.getAid());
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            long j = 0;
            if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                jLongValue = creativeId.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.put("creative_id", jLongValue);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            int videoLength = 0;
            if (awemeRawAdLIZIZ2 != null) {
                adSourceType = awemeRawAdLIZIZ2.getAdSourceType();
            } else {
                adSourceType = 0;
            }
            jSONObject.put("source_type", adSourceType);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            String str2 = "";
            if (awemeRawAdLIZIZ3 == null || (type = awemeRawAdLIZIZ3.getType()) == null) {
                type = "";
            }
            jSONObject.put("type", type);
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null && (logExtra = awemeRawAdLIZIZ4.getLogExtra()) != null) {
                str2 = logExtra;
            }
            jSONObject.put("log_extra", str2);
            Video video = aweme.getVideo();
            if (video != null) {
                videoLength = video.getVideoLength();
            }
            jSONObject.put("videoLength", videoLength);
            AdFeedPlayerVM adFeedPlayerVM = this.LJFF;
            if (adFeedPlayerVM != null && (c1674810tZkZk1 = adFeedPlayerVM.Zk1(aweme.getAid())) != null) {
                j = c1674810tZkZk1.LIZJ;
            }
            jSONObject.put("cur_progress", j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.con2.AnchorChangeModelController", "createPTYTaskData", "org/json/JSONException", ProfileManager.VERSION);
        }
        core.runTask(str, new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController$startPredictTask$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                boolean zOptBoolean;
                JSONObject params;
                JSONObject params2;
                AdALogHelper.LIZIZ("AnchorModelController", "success = " + z + "  ,outputDataPTY = " + pTYTaskData + "   ,packageInfo = " + pTYPackageInfo);
                function1.invoke(new C192P(z, pTYTaskData));
                AnchorChangeModelController anchorChangeModelController = this;
                boolean zOptBoolean2 = false;
                if (pTYTaskData != null && (params2 = pTYTaskData.getParams()) != null) {
                    zOptBoolean = params2.optBoolean("need_modify_anchor", false);
                } else {
                    zOptBoolean = false;
                }
                anchorChangeModelController.LIZIZ = zOptBoolean;
                if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                    zOptBoolean2 = params.optBoolean("need_change_double", false);
                }
                function12.invoke(Boolean.valueOf(zOptBoolean2));
                C1007470cDO c1007470cDOLIZIZ = this.LIZIZ();
                c1007470cDOLIZIZ.LIZJ(Boolean.valueOf(zOptBoolean2), "success_change_double_line");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("soft_ad_anchor_client_ai_show_result", c1007470cDOLIZIZ.LIZ, "com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController", "com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController$startPredictTask$1", "onResult", "(ZLcom/bytedance/pitaya/api/bean/PTYError;Lcom/bytedance/pitaya/api/bean/PTYTaskData;Lcom/bytedance/pitaya/api/bean/PTYPackageInfo;)V", "0");
            }
        });
        TrackerAttributionWrapper.mobClickHelperOnEventV3("soft_ad_anchor_client_ai_request", LIZIZ().LIZ, "com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController", "com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController", "startPredictTask", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "0");
    }
}
