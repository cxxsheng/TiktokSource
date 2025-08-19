package com.ss.android.ugc.aweme.ad.feed.detail;

import X.C03G6;
import X.C0LN9;
import X.C0LNZ;
import X.C13EO;
import X.C13G9;
import X.C13GK;
import X.C13GQ;
import X.C13GR;
import X.C13HI;
import X.C1680020ti9;
import X.C1690690tzM;
import X.C1702070uHi;
import X.C1919740zwn;
import X.C20022813Fv;
import X.InterfaceC938120aPX;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.api.TransformType;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_api.rerank.model.FeedStatus;
import com.bytedance.ies.ugc.aha.util.Json;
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
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeActionDataRecorder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdDataSyncExtKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletDataService;
import com.ss.android.ugc.aweme.playlet.service.PlayletDataService;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AdSettingInfo;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PlayletAdHandler implements C0LN9 {
    public int LIZIZ;
    public List<Aweme> LIZJ;
    public final Lazy LIZLLL;
    public long LJ;
    public long LJFF;
    public final C1702070uHi LJI;
    public int LJII;
    public final C13HI LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;
    public QPlayVM LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    @Override // X.C0LN9
    public final void LIZIZ(C0LNZ c0lnz) {
    }

    public final IPlayletAdInsertCacheService LIZJ() {
        return (IPlayletAdInsertCacheService) this.LJIIIZ.getValue();
    }

    public final void LJFF() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZLLL.getValue(), null);
        ((Handler) this.LIZLLL.getValue()).postDelayed(new Runnable() { // from class: X.13HK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.LJ(2);
                this.a.LJFF();
            }
        }, PlayletAdPitayaClientExp.LIZ().LIZLLL() * 1000);
    }

    @Override // X.C0LN9
    public final void close() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZLLL.getValue(), null);
        C13G9.LIZIZ.cancelAllRankTaskWithScene("playlet");
        ((PlayletApiHelper) this.LJI.LIZJ.getValue()).LIZ();
        IPlayletAdInsertCacheService iPlayletAdInsertCacheServiceLIZJ = LIZJ();
        if (iPlayletAdInsertCacheServiceLIZJ != null) {
            iPlayletAdInsertCacheServiceLIZJ.close(hashCode());
        }
        AdALogHelper.LIZIZ("PlayletAdHandler", "close: ");
    }

    public final void LJII(List<Aweme> list) {
        if (list != null) {
            for (Aweme aweme : list) {
                AdPlayletExtraInfo adPlayletExtraInfo = aweme.getAdPlayletExtraInfo();
                if (adPlayletExtraInfo == null) {
                    adPlayletExtraInfo = new AdPlayletExtraInfo(-1, -1, -1L, -1L, -1L, -1L, 0L, false, "", 0L, 0L);
                }
                adPlayletExtraInfo.setLastAdRequestTime(this.LJ);
                adPlayletExtraInfo.setLastAdRequestIndex(this.LJFF);
                adPlayletExtraInfo.setCeAdSource("commerce");
                aweme.setAdPlayletExtraInfo(adPlayletExtraInfo);
            }
        }
    }

    @Override // X.C0LN9
    public final void onPageSelected(int i) throws JSONException {
        Aweme aweme;
        Aweme aweme2;
        AdPlayletExtraInfo adPlayletExtraInfo;
        if (!this.LJIIJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected: position = ");
        sb.append(i);
        AdALogHelper.LIZIZ("PlayletAdHandler", StringBuilderCache.release(sb));
        this.LJIIL = false;
        this.LJIILIIL = false;
        this.LIZIZ = i;
        List<Aweme> list = this.LIZJ;
        if (list != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (adPlayletExtraInfo = aweme2.getAdPlayletExtraInfo()) != null) {
            adPlayletExtraInfo.setShowTime(System.currentTimeMillis());
        }
        IPlayletAdInsertCacheService iPlayletAdInsertCacheServiceLIZJ = LIZJ();
        if (iPlayletAdInsertCacheServiceLIZJ != null) {
            int iHashCode = hashCode();
            List<Aweme> list2 = this.LIZJ;
            if (list2 != null) {
                aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list2, this.LIZIZ);
            } else {
                aweme = null;
            }
            iPlayletAdInsertCacheServiceLIZJ.LIZJ(iHashCode, aweme);
        }
        LJ(1);
    }

    public final void LJI(final C1919740zwn c1919740zwn) {
        Aweme aweme;
        final boolean z;
        final Aweme aweme2;
        IPlayletAdInsertCacheService iPlayletAdInsertCacheServiceLIZJ;
        boolean z2;
        int iLIZ;
        boolean z3 = false;
        if (c1919740zwn != null && Intrinsics.areEqual(c1919740zwn.LIZ, Boolean.TRUE)) {
            final int i = this.LIZIZ;
            final int iIntValue = i + ((Number) PlayletAdInsertOffsetExp.LIZ.getValue()).intValue();
            List<Aweme> list = this.LIZJ;
            Map mapLJ = null;
            String eventType = null;
            if (list != null) {
                aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
            } else {
                aweme = null;
            }
            int size = -1;
            if (((Number) PlayletAdRequestIntervalExp.LIZ.getValue()).intValue() * 1000 > 0) {
                if (this.LJII != -1) {
                    LIZLLL(this, false, i, iIntValue, c1919740zwn, -10, 0, false, 96);
                    return;
                } else {
                    this.LJII = c1919740zwn.LIZLLL;
                    ((Handler) this.LIZLLL.getValue()).postDelayed(new Runnable() { // from class: X.13HL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJII = -1;
                        }
                    }, ((Number) r1.getValue()).intValue() * 1000);
                }
            }
            if (c1919740zwn.LIZLLL == 4) {
                z = true;
            } else {
                z = false;
                if (aweme != null && aweme.isAd()) {
                    LIZLLL(this, false, i, iIntValue, c1919740zwn, -6, 0, false, 96);
                    return;
                }
            }
            List<Aweme> list2 = this.LIZJ;
            if (list2 != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list2, iIntValue - 1)) != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("is_block", c1919740zwn.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("cur_pos", this.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("request_pos", i);
                eventMapBuilderNewBuilder.appendParam("insert_index", iIntValue);
                List<Aweme> list3 = this.LIZJ;
                if (list3 != null) {
                    size = list3.size();
                }
                eventMapBuilderNewBuilder.appendParam("aweme_list_count", size);
                eventMapBuilderNewBuilder.appendParam("trigger_type", c1919740zwn.LIZLLL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_request_ad", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler", "com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler", "mobRequestEvent", "(IILcom/ss/android/ugc/aweme/ad/feed/detail/RankResultData;)V", "0");
                if (!z && (iPlayletAdInsertCacheServiceLIZJ = LIZJ()) != null) {
                    int iHashCode = hashCode();
                    Integer num = c1919740zwn.LIZIZ;
                    if (num != null && num.intValue() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Aweme awemeLJFF = iPlayletAdInsertCacheServiceLIZJ.LJFF(iHashCode, z2);
                    if (awemeLJFF != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("adCacheService get result curIndex = ");
                        sb.append(i);
                        sb.append(": curPos = ");
                        sb.append(this.LIZIZ);
                        AdALogHelper.LIZIZ("PlayletAdHandler", StringBuilderCache.release(sb));
                        if (i != this.LIZIZ && !((Boolean) PlayletDiffInsertSettings.LIZ.getValue()).booleanValue()) {
                            iLIZ = -2;
                        } else {
                            iLIZ = this.LJI.LIZ(awemeLJFF, this.LIZJ, iIntValue, false);
                            if (iLIZ == 0) {
                                z3 = true;
                                this.LJ = System.currentTimeMillis();
                                this.LJFF = aweme2.getSeriesCurrentEpisode();
                                LJII(this.LIZJ);
                                IPlayletAdInsertCacheService iPlayletAdInsertCacheServiceLIZJ2 = LIZJ();
                                if (iPlayletAdInsertCacheServiceLIZJ2 != null) {
                                    iPlayletAdInsertCacheServiceLIZJ2.LJ(hashCode(), awemeLJFF);
                                }
                            }
                        }
                        LIZLLL(this, z3, i, iIntValue, c1919740zwn, iLIZ, 0, true, 32);
                        return;
                    }
                }
                C1702070uHi c1702070uHi = this.LJI;
                Integer num2 = c1919740zwn.LIZIZ;
                Function1<PlayletResponse, Unit> function1 = new Function1<PlayletResponse, Unit>() { // from class: com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler$tryInsertAd$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PlayletResponse playletResponse) {
                        int code;
                        ArrayList<Aweme> awemeList;
                        int iLIZ2;
                        ArrayList<Aweme> awemeList2;
                        Aweme aweme3;
                        int iIntValue2;
                        long seriesCurrentEpisode;
                        Integer numLIZ;
                        PlayletResponse playletResponse2 = playletResponse;
                        if (playletResponse2 != null) {
                            code = playletResponse2.getCode();
                        } else {
                            code = -99;
                        }
                        if (playletResponse2 != null) {
                            awemeList = playletResponse2.getAwemeList();
                        } else {
                            awemeList = null;
                        }
                        boolean z4 = false;
                        int iIntValue3 = -1;
                        if (awemeList != null && (awemeList2 = playletResponse2.getAwemeList()) != null && (aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList2)) != null) {
                            PlayletAdHandler playletAdHandler = this.this$0;
                            int i2 = i;
                            int i3 = iIntValue;
                            boolean z5 = z;
                            Aweme aweme4 = aweme2;
                            C1919740zwn c1919740zwn2 = c1919740zwn;
                            AdPlayletExtraInfo adPlayletExtraInfo = aweme3.getAdPlayletExtraInfo();
                            if (adPlayletExtraInfo == null) {
                                adPlayletExtraInfo = new AdPlayletExtraInfo(-1, -1, -1L, -1L, -1L, -1L, 0L, false, "", 0L, 0L);
                            }
                            Integer num3 = c1919740zwn2.LIZIZ;
                            if (num3 != null) {
                                iIntValue2 = num3.intValue();
                            } else {
                                iIntValue2 = -1;
                            }
                            adPlayletExtraInfo.setAdBlockType(iIntValue2);
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
                            if (awemeRawAdLIZIZ != null && (numLIZ = AwemeRawAdDataSyncExtKt.LIZ(awemeRawAdLIZIZ)) != null) {
                                iIntValue3 = numLIZ.intValue();
                            } else {
                                Integer num4 = c1919740zwn2.LIZJ;
                                if (num4 != null) {
                                    iIntValue3 = num4.intValue();
                                }
                            }
                            adPlayletExtraInfo.setForcePlayTime(iIntValue3);
                            adPlayletExtraInfo.setCeAdSource("commerce");
                            aweme3.setAdPlayletExtraInfo(adPlayletExtraInfo);
                            IPlayletAdInsertCacheService iPlayletAdInsertCacheServiceLIZJ3 = playletAdHandler.LIZJ();
                            if (iPlayletAdInsertCacheServiceLIZJ3 != null) {
                                iPlayletAdInsertCacheServiceLIZJ3.LIZIZ(aweme3);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("requestAd get result curIndex = ");
                            sb2.append(i2);
                            sb2.append(": curPos = ");
                            sb2.append(playletAdHandler.LIZIZ);
                            AdALogHelper.LIZIZ("PlayletAdHandler", StringBuilderCache.release(sb2));
                            if (i2 != playletAdHandler.LIZIZ && !((Boolean) PlayletDiffInsertSettings.LIZ.getValue()).booleanValue()) {
                                iLIZ2 = -2;
                            } else {
                                iLIZ2 = playletAdHandler.LJI.LIZ(aweme3, playletAdHandler.LIZJ, i3, z5);
                                if (iLIZ2 == 0) {
                                    z4 = true;
                                    playletAdHandler.LJ = System.currentTimeMillis();
                                    if (aweme4 != null) {
                                        seriesCurrentEpisode = aweme4.getSeriesCurrentEpisode();
                                    } else {
                                        seriesCurrentEpisode = -1;
                                    }
                                    playletAdHandler.LJFF = seriesCurrentEpisode;
                                    playletAdHandler.LJII(playletAdHandler.LIZJ);
                                    IPlayletAdInsertCacheService iPlayletAdInsertCacheServiceLIZJ4 = playletAdHandler.LIZJ();
                                    if (iPlayletAdInsertCacheServiceLIZJ4 != null) {
                                        iPlayletAdInsertCacheServiceLIZJ4.LJ(playletAdHandler.hashCode(), aweme3);
                                    }
                                }
                            }
                        } else {
                            iLIZ2 = -1;
                        }
                        PlayletAdHandler.LIZLLL(this.this$0, z4, i, iIntValue, c1919740zwn, iLIZ2, code, false, 64);
                        return Unit.INSTANCE;
                    }
                };
                c1702070uHi.getClass();
                IPlayletDataService iPlayletDataService = (IPlayletDataService) c1702070uHi.LIZLLL.getValue();
                if (iPlayletDataService != null) {
                    FragmentActivity fragmentActivity = c1702070uHi.LIZIZ;
                    FeedParam feedParam = c1702070uHi.LIZ;
                    if (feedParam != null) {
                        eventType = feedParam.getEventType();
                    }
                    mapLJ = iPlayletDataService.LJ(fragmentActivity, aweme2, eventType);
                }
                ((PlayletApiHelper) c1702070uHi.LIZJ.getValue()).LIZIZ(aweme2, num2, Json.INSTANCE.toJson(mapLJ), function1);
            }
        }
    }

    public final void LJ(final int i) throws JSONException {
        String str;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Float fValueOf;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        SeriesStatsStruct seriesStatsStruct;
        AdSettingInfo adSettingInfo;
        String str2;
        FeedStatus feedStatus;
        if (!this.LJIIJ) {
            return;
        }
        final C13HI c13hi = this.LJIIIIZZ;
        List<Aweme> list = this.LIZJ;
        int i2 = this.LIZIZ;
        c13hi.getClass();
        if (list != null && !c13hi.LIZJ && i2 >= 0 && i2 < list.size()) {
            if (list.get(i2).isAd()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startRankTask: ");
                sb.append(i2);
                sb.append(" is ad !! return");
                AdALogHelper.LIZJ("PlayletAdHandler", StringBuilderCache.release(sb));
                return;
            }
            Aweme aweme = list.get(i2);
            IPlayletDataService iPlayletDataServiceLJFF = PlayletDataService.LJFF();
            if (iPlayletDataServiceLJFF != null && iPlayletDataServiceLJFF.LIZ(c13hi.LIZ, aweme)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startRankTask:awemeList.size = ");
                sb2.append(list.size());
                sb2.append(" curPos = ");
                sb2.append(i2);
                sb2.append(" , triggerSource = ");
                sb2.append(i);
                AdALogHelper.LIZIZ("PlayletAdHandler", StringBuilderCache.release(sb2));
                int iMax = Math.max(0, i2 - 10);
                int iMin = Math.min(list.size(), i2 + 10);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                int i3 = 0;
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme2 = (Aweme) next;
                    if (iMax <= i3 && i3 <= iMin) {
                        String aid = aweme2.getAid();
                        if (aid != null) {
                            str = aid;
                        }
                        AdPlayletExtraInfo adPlayletExtraInfo = aweme2.getAdPlayletExtraInfo();
                        long showTime = 0;
                        if (adPlayletExtraInfo != null && adPlayletExtraInfo.getShowTime() > 0) {
                            if (i2 == i3) {
                                feedStatus = FeedStatus.CURRENT_SHOW;
                            } else {
                                feedStatus = FeedStatus.ALREADY_SHOW;
                            }
                        } else {
                            feedStatus = FeedStatus.NOT_SHOW;
                        }
                        JSONObject jSONObjectLJJJZ = AwemeActionDataRecorder.LIZ().LJJJZ(aweme2.getAid());
                        try {
                            AdPlayletExtraInfo adPlayletExtraInfo2 = aweme2.getAdPlayletExtraInfo();
                            if (adPlayletExtraInfo2 != null) {
                                showTime = adPlayletExtraInfo2.getShowTime();
                            }
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            jSONObjectLJJJZ.put("show_time", Math.abs(showTime));
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.de.pla146", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                            arrayList.add(new BaseRankModel(str, feedStatus, jSONObjectLJJJZ, "hidden", aweme2));
                            i3 = i4;
                        }
                        arrayList.add(new BaseRankModel(str, feedStatus, jSONObjectLJJJZ, "hidden", aweme2));
                    }
                    i3 = i4;
                }
                Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.dolphin_api.rerank.model.BaseRankModel<com.ss.android.ugc.aweme.feed.model.Aweme>>");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("cur_pos", i2);
                eventMapBuilderNewBuilder.appendParam("trigger_type", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_start_rank", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdDolphinHelper", "com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdDolphinHelper", "startRankTask", "(Ljava/lang/String;Ljava/util/List;II)V", "0");
                C13G9 c13g9 = C13G9.LIZIZ;
                Aweme aweme3 = list.get(i2);
                SeriesStructV2 seriesStructV2 = aweme3.seriesInfo;
                if (seriesStructV2 != null && (adSettingInfo = seriesStructV2.adSettingInfo) != null && (str2 = adSettingInfo.bizExtra) != null) {
                    str = str2;
                }
                JSONObject jSONObject = new JSONObject();
                AdPlayletExtraInfo adPlayletExtraInfo3 = aweme3.getAdPlayletExtraInfo();
                if (adPlayletExtraInfo3 != null) {
                    lValueOf = Long.valueOf(adPlayletExtraInfo3.getLastAdRequestIndex());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("last_req_series_idx", lValueOf);
                AdPlayletExtraInfo adPlayletExtraInfo4 = aweme3.getAdPlayletExtraInfo();
                if (adPlayletExtraInfo4 != null) {
                    lValueOf2 = Long.valueOf(adPlayletExtraInfo4.getLastAdRequestTime());
                } else {
                    lValueOf2 = null;
                }
                jSONObject.put("last_ad_req_time", lValueOf2);
                SeriesStructV2 seriesStructV22 = aweme3.seriesInfo;
                if (seriesStructV22 != null && (seriesStatsStruct = seriesStructV22.stats) != null) {
                    lValueOf3 = Long.valueOf(seriesStatsStruct.totalEpisode);
                } else {
                    lValueOf3 = null;
                }
                jSONObject.put("series_count", lValueOf3);
                jSONObject.put("current_series_idx", aweme3.getSeriesCurrentEpisode());
                C1690690tzM.LIZJ().getClass();
                ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                    fValueOf = Float.valueOf(videoInfoProvider.getSpeed());
                } else {
                    fValueOf = null;
                }
                jSONObject.put("current_speed_ratio", fValueOf);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                c13g9.startRankTask("playlet", new C13GR(i, str, null, 30, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 20), arrayList, new C13GQ<Aweme>() { // from class: X.13HG
                    @Override // X.C13GQ
                    public final void onFailed(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        c13hi.LIZIZ.invoke(new C1919740zwn(0));
                        c13hi.LIZJ = false;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("startRankTask: onFailed: ");
                        sb3.append(throwable);
                        AdALogHelper.LIZJ("PlayletAdHandler", StringBuilderCache.release(sb3));
                        EnsureManager.ensureNotReachHere(throwable);
                    }

                    @Override // X.C13GQ
                    public final void LIZ(C20022913Fw<Aweme> result) {
                        JSONObject jSONObjectOptJSONObject;
                        Intrinsics.checkNotNullParameter(result, "result");
                        JSONObject jSONObject2 = result.LIZIZ;
                        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("result_params")) != null) {
                            c13hi.LIZIZ.invoke(new C1919740zwn(Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("next_req_current_time", false)), Integer.valueOf(jSONObjectOptJSONObject.optInt("next_req_ad_type", -1)), Integer.valueOf(jSONObjectOptJSONObject.optInt("force_ad_play_time", -1)), i));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("startRankTask: onSuccess: result_params = ");
                            sb3.append(jSONObjectOptJSONObject);
                            AdALogHelper.LIZIZ("PlayletAdHandler", StringBuilderCache.release(sb3));
                        }
                        c13hi.LIZJ = false;
                    }
                });
                c13hi.LIZJ = true;
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startRankTask: ");
            sb3.append(i2);
            sb3.append(" is unlocked by network !! return");
            AdALogHelper.LIZJ("PlayletAdHandler", StringBuilderCache.release(sb3));
        }
    }

    @Override // X.C0LN9
    public final void LIZ(List<Aweme> list, boolean z) {
        if (!this.LJIIJ) {
            return;
        }
        this.LIZJ = list;
        LJII(list);
    }

    public PlayletAdHandler(Fragment fragment, FeedParam feedParam) {
        final boolean z;
        int iLIZLLL;
        C1680020ti9 c1680020ti9;
        C1680020ti9 c1680020ti92;
        IPlayletDataService iPlayletDataServiceLJFF;
        String previousPage;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = -1;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((PlayletAdHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlayletAdHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJ = -1L;
        this.LJFF = -1L;
        this.LJI = new C1702070uHi(fragment.getActivity(), feedParam);
        this.LJII = -1;
        this.LJIIIIZZ = new C13HI(fragment.getActivity(), new ALambdaS924S0100000_40(this, 23));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(117));
        this.LJIIJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerScene: scene = ");
        sb.append("playlet");
        AdALogHelper.LIZIZ("PlayletAdHandler-dp", StringBuilderCache.release(sb));
        C13G9 c13g9 = C13G9.LIZIZ;
        String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
        String strLIZJ = PlayletAdPitayaClientExp.LIZ().LIZJ();
        strLIZJ = strLIZJ == null ? "aweme_playlet_insert_ad_rerank" : strLIZJ;
        String strLIZ = PlayletAdPitayaClientExp.LIZ().LIZ();
        C20022813Fv c20022813Fv = new C20022813Fv(-1, strValueOf, strLIZJ, strLIZ != null ? strLIZ : "aweme_playlet_insert_ad_rerank", "", PlayletAdPitayaClientExp.LIZ().LIZIZ(), null, null, 448);
        c20022813Fv.LIZLLL = new C13GK<Aweme>() { // from class: X.13Gs
            @Override // X.C13GK
            public final List<C13G7<Aweme>> LIZIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C13GK
            public final void onEventV3(String str, JSONObject jSONObject) throws JSONException {
                C12ZV.LIZ(str, jSONObject);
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
                if (C20023713Ge.LIZ[transformType.ordinal()] != 1) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    if (originModel.isAd()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(originModel.getSeriesCurrentEpisode());
                        sb2.append("_ad");
                        objValueOf = StringBuilderCache.release(sb2);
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.de.PlayletAdDolphinHelper$createPlayletConfig$1$1", "fillDataWithOriginModel", "java/lang/Exception", ProfileManager.VERSION);
                }
                return jSONObject;
            }
        };
        c20022813Fv.LJ = new C13EO() { // from class: X.13EM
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
                String str = runTaskModel.LIZ;
                if (str == null) {
                    str = "";
                }
                core.runTask(str, new PTYTaskData(param), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdDolphinHelper$createPlayletConfig$1$2$runTask$1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z2, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                        JSONObject params;
                        Object objCreateFailure;
                        if (pTYError != null && pTYError.getCode() != 0) {
                            InterfaceC938120aPX interfaceC938120aPX = callback;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("PTY error ");
                            sb2.append(pTYError);
                            interfaceC938120aPX.onFailed(new Exception(StringBuilderCache.release(sb2)));
                            return;
                        }
                        JsonObject jsonObject = new JsonObject();
                        if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                            try {
                                jsonObject.add("rst", new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)));
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.de.PlayletAdDolphinHelper$createPlayletConfig$1$2$runTask$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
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
        c13g9.registerScene("playlet", c20022813Fv);
        LJFF();
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (iPlayletDataServiceLJFF = PlayletDataService.LJFF()) != null) {
            if (feedParam != null) {
                previousPage = feedParam.getPreviousPage();
            } else {
                previousPage = null;
            }
            NextLiveData nextLiveDataLIZJ = iPlayletDataServiceLJFF.LIZJ(activity, previousPage);
            if (nextLiveDataLIZJ != null) {
                nextLiveDataLIZJ.observe(activity, new C03G6(new ALambdaS924S0100000_40(this, 22)));
            }
        }
        int iIntValue = ((Number) PlayletAdRankProgressExp.LIZ.getValue()).intValue();
        final boolean z2 = false;
        if (iIntValue >= 0 && iIntValue < 101) {
            z = true;
        } else {
            z = false;
        }
        IPlayletAdInsertCacheService iPlayletAdInsertCacheServiceLIZJ = LIZJ();
        if (iPlayletAdInsertCacheServiceLIZJ != null) {
            iLIZLLL = iPlayletAdInsertCacheServiceLIZJ.LIZLLL();
            if (iLIZLLL >= 0 && iLIZLLL < 101) {
                z2 = true;
            }
        } else {
            iLIZLLL = -1;
        }
        if (!z && !z2) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
        this.LJIIJJI = qPlayVM;
        if (qPlayVM != null && (c1680020ti92 = qPlayVM.g) != null) {
            final int i = iLIZLLL;
            c1680020ti92.observe(fragment, new C03G6(new Function1<FeedPlayProgressParam, Unit>() { // from class: com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler$observePlayProgress$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(FeedPlayProgressParam feedPlayProgressParam) throws JSONException {
                    Aweme aweme;
                    Aweme aweme2;
                    int adBlockType;
                    FeedPlayProgressParam feedPlayProgressParam2 = feedPlayProgressParam;
                    if (z && !this.LJIIL && feedPlayProgressParam2.LJFF() >= ((Number) PlayletAdRankProgressExp.LIZ.getValue()).intValue()) {
                        PlayletAdHandler playletAdHandler = this;
                        playletAdHandler.LJIIL = true;
                        playletAdHandler.LJ(3);
                    }
                    if (z2 && !booleanRef.element && !this.LJIILIIL && feedPlayProgressParam2.LJFF() >= i) {
                        booleanRef.element = true;
                        PlayletAdHandler playletAdHandler2 = this;
                        List<Aweme> list = playletAdHandler2.LIZJ;
                        if (list != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, playletAdHandler2.LIZIZ)) != null) {
                            int iIntValue2 = this.LIZIZ + ((Number) PlayletAdInsertOffsetExp.LIZ.getValue()).intValue();
                            List<Aweme> list2 = this.LIZJ;
                            if (list2 == null || (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list2, iIntValue2)) == null || !aweme2.isAd()) {
                                booleanRef.element = false;
                            } else {
                                IPlayletAdInsertCacheService iPlayletAdInsertCacheServiceLIZJ2 = this.LIZJ();
                                if (iPlayletAdInsertCacheServiceLIZJ2 != null && iPlayletAdInsertCacheServiceLIZJ2.LIZ(this.hashCode(), aweme, aweme2)) {
                                    PlayletAdHandler playletAdHandler3 = this;
                                    playletAdHandler3.LJIILIIL = true;
                                    Boolean bool = Boolean.TRUE;
                                    AdPlayletExtraInfo adPlayletExtraInfo = aweme2.getAdPlayletExtraInfo();
                                    int forcePlayTime = -1;
                                    if (adPlayletExtraInfo != null) {
                                        adBlockType = adPlayletExtraInfo.getAdBlockType();
                                    } else {
                                        adBlockType = -1;
                                    }
                                    Integer numValueOf = Integer.valueOf(adBlockType);
                                    AdPlayletExtraInfo adPlayletExtraInfo2 = aweme2.getAdPlayletExtraInfo();
                                    if (adPlayletExtraInfo2 != null) {
                                        forcePlayTime = adPlayletExtraInfo2.getForcePlayTime();
                                    }
                                    playletAdHandler3.LJI(new C1919740zwn(bool, numValueOf, Integer.valueOf(forcePlayTime), 4));
                                }
                            }
                        } else {
                            booleanRef.element = false;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        QPlayVM qPlayVM2 = this.LJIIJJI;
        if (qPlayVM2 == null || (c1680020ti9 = qPlayVM2.e) == null) {
            return;
        }
        c1680020ti9.observe(fragment, new C03G6(new ALambdaS917S0100000_33(booleanRef, 129)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    public static void LIZLLL(PlayletAdHandler playletAdHandler, boolean z, int i, int i2, C1919740zwn c1919740zwn, int i3, int i4, boolean z2, int i5) {
        int size;
        if ((i5 & 32) != 0) {
            i4 = -99;
        }
        ?? r11 = z2;
        if ((i5 & 64) != 0) {
            r11 = 0;
        }
        playletAdHandler.getClass();
        ?? NewBuilder = EventMapBuilder.newBuilder();
        NewBuilder.appendParam("cur_pos", playletAdHandler.LIZIZ);
        NewBuilder.appendParam("success", z ? 1 : 0);
        NewBuilder.appendParam("request_pos", i);
        NewBuilder.appendParam("insert_index", i2);
        List<Aweme> list = playletAdHandler.LIZJ;
        if (list != null) {
            size = list.size();
        } else {
            size = -1;
        }
        NewBuilder.appendParam("aweme_list_count", size);
        NewBuilder.appendParam("trigger_type", c1919740zwn.LIZLLL);
        NewBuilder.appendParam("failed_reason", i3);
        NewBuilder.appendParam("error_code", i4);
        NewBuilder.appendParam("is_cache", r11);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_insert_result", NewBuilder.builder(), "com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler", "com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler", "mobInsertEvent", "(ZIILcom/ss/android/ugc/aweme/ad/feed/detail/RankResultData;IIZ)V", "0");
    }
}
