package kotlin.jvm.internal;

import X.C13QU;
import X.C1667150tNO;
import X.C19927612rH;
import X.C20101313eC;
import X.C2228471C3u;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.dns.BdpDnsManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.groot.log.QuestionnaireAILogger;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.model.QuestionnaireInfo;
import com.ss.android.ugc.aweme.im.incentive.IMIncentiveShareIconPresenter;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeApiCacheManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.playerkit.cache.DebugWrapper;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.ugc.aweme.QuestionnaireStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ALambdaS216S1100000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS216S1100000_40(String str, DVideoPreloadManager dVideoPreloadManager, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = dVideoPreloadManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJLIIIJLJLI(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJIIJ(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJIILIIL(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJIIIZ(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJIIIIZZ(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJIILJJIL(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJ(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJLI(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJIIZ(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        SnapShotPlayer.LIZ((FeedItemList) aLambdaS216S1100000_40.l1, aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJJIL(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJIIJZLJL(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        return ((DebugWrapper) aLambdaS216S1100000_40.l1).LIZIZ.LJFF(aLambdaS216S1100000_40.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        return ((DebugWrapper) aLambdaS216S1100000_40.l1).LIZIZ.LIZIZ(aLambdaS216S1100000_40.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        SnapShotPlayer.LIZ((FeedItemList) aLambdaS216S1100000_40.l1, aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        JSONObject jSONObject = (JSONObject) aLambdaS216S1100000_40.l1;
        String str = aLambdaS216S1100000_40.s0;
        try {
            if (jSONObject.optBoolean("enable_location_stub", false)) {
                jSONObject.remove("enable_location_stub");
                AddressSDK addressSDK = AddressSDK.LIZ;
                jSONObject.put("enable_location", AddressSDK.LJIILL());
            }
            ECEventService.INSTANCE.logV3(str, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.AddressEventReporter$sendEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("makeCurrentScene ,sceneId = ");
        sb.append(aLambdaS216S1100000_40.s0);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJJJLI(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        AwemeStatistics statistics;
        DuxTextView duxTextViewLJJJJIZL = ((IMIncentiveShareIconPresenter) aLambdaS216S1100000_40.l1).LJJJJIZL();
        if (duxTextViewLJJJJIZL != null) {
            String string = aLambdaS216S1100000_40.s0;
            if (string == null && ((videoItemParams = ((IMIncentiveShareIconPresenter) aLambdaS216S1100000_40.l1).g) == null || (aweme = videoItemParams.getAweme()) == null || (statistics = aweme.getStatistics()) == null || (string = Long.valueOf(statistics.getShareCount()).toString()) == null)) {
                string = "";
            }
            duxTextViewLJJJJIZL.setText(string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroyScene ,sceneId = ");
        sb.append(aLambdaS216S1100000_40.s0);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        ((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJJJJL(aLambdaS216S1100000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        DVideoPreloadManager dVideoPreloadManager = (DVideoPreloadManager) aLambdaS216S1100000_40.l1;
        if (dVideoPreloadManager.LJ) {
            if (dVideoPreloadManager.LIZ.booleanValue()) {
                ICacheManager.LIZ.getClass();
                return Long.valueOf(C13QU.LIZ().LJFF(aLambdaS216S1100000_40.s0).LIZIZ());
            }
            return Long.valueOf(((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJIJIIJI(aLambdaS216S1100000_40.s0));
        }
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        DVideoPreloadManager dVideoPreloadManager = (DVideoPreloadManager) aLambdaS216S1100000_40.l1;
        if (dVideoPreloadManager.LJ) {
            if (dVideoPreloadManager.LIZ.booleanValue()) {
                ICacheManager.LIZ.getClass();
                return Long.valueOf(C13QU.LIZ().LJFF(aLambdaS216S1100000_40.s0).LIZJ());
            }
            return Long.valueOf(((DVideoPreloadManager) aLambdaS216S1100000_40.l1).LIZLLL.LJJIZ(aLambdaS216S1100000_40.s0));
        }
        return -1L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        JSONObject jSONObjectOrNull;
        String taskId;
        String schema;
        String feData;
        String version;
        int popUpMinProgress;
        int popUpMaxProgress;
        String backgroundUrl;
        String extra;
        QuestionnaireInfo questionnaireInfoLJJLJ = ((QuestionCache) aLambdaS216S1100000_40.l1).LJJLJ();
        String strOptString = null;
        if (questionnaireInfoLJJLJ != null && (extra = questionnaireInfoLJJLJ.getExtra()) != null) {
            jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(extra);
        } else {
            jSONObjectOrNull = null;
        }
        QuestionnaireStruct questionnaireStruct = new QuestionnaireStruct();
        QuestionCache questionCache = (QuestionCache) aLambdaS216S1100000_40.l1;
        QuestionnaireInfo questionnaireInfoLJJLJ2 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ2 != null) {
            taskId = questionnaireInfoLJJLJ2.getTaskId();
        } else {
            taskId = null;
        }
        questionnaireStruct.taskId = taskId;
        QuestionnaireInfo questionnaireInfoLJJLJ3 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ3 != null) {
            schema = questionnaireInfoLJJLJ3.getSchema();
        } else {
            schema = null;
        }
        questionnaireStruct.schema = schema;
        QuestionnaireInfo questionnaireInfoLJJLJ4 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ4 != null) {
            feData = questionnaireInfoLJJLJ4.getFeData();
        } else {
            feData = null;
        }
        questionnaireStruct.feData = feData;
        QuestionnaireInfo questionnaireInfoLJJLJ5 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ5 != null) {
            version = questionnaireInfoLJJLJ5.getVersion();
        } else {
            version = null;
        }
        questionnaireStruct.version = version;
        QuestionnaireInfo questionnaireInfoLJJLJ6 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ6 != null) {
            popUpMinProgress = questionnaireInfoLJJLJ6.getPopUpMinProgress();
        } else {
            popUpMinProgress = 0;
        }
        questionnaireStruct.popUpMinProgress = popUpMinProgress;
        QuestionnaireInfo questionnaireInfoLJJLJ7 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ7 != null) {
            popUpMaxProgress = questionnaireInfoLJJLJ7.getPopUpMaxProgress();
        } else {
            popUpMaxProgress = 100;
        }
        questionnaireStruct.popUpMaxProgress = popUpMaxProgress;
        QuestionnaireInfo questionnaireInfoLJJLJ8 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ8 != null && (backgroundUrl = questionnaireInfoLJJLJ8.getBackgroundUrl()) != null) {
            strOptString = backgroundUrl;
        } else if (jSONObjectOrNull != null) {
            strOptString = jSONObjectOrNull.optString("background_url");
        }
        questionnaireStruct.backgroundUrl = strOptString;
        Lazy lazy = QuestionnaireAILogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[old] send inner questionnaire insert event: aweme_id = ");
        sb.append(aLambdaS216S1100000_40.s0);
        QuestionnaireAILogger.LIZIZ("homepage_mediumvideo", StringBuilderCache.release(sb));
        EventBusWrapper.post(new C1667150tNO(aLambdaS216S1100000_40.s0, questionnaireStruct, ((QuestionCache) aLambdaS216S1100000_40.l1).LJJLIIJ()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        NoticeApiCacheManager noticeApiCacheManager = (NoticeApiCacheManager) aLambdaS216S1100000_40.l1;
        Set<Integer> set = noticeApiCacheManager.LIZIZ;
        String str = aLambdaS216S1100000_40.s0;
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            String stringJustDisk = noticeApiCacheManager.LIZ.getStringJustDisk(NoticeApiCacheManager.LIZIZ(iIntValue), "");
            Intrinsics.checkNotNull(stringJustDisk);
            int i = 0;
            if (stringJustDisk.length() > 0) {
                try {
                    NoticeResponse noticeResponse = (NoticeResponse) GsonProtectorUtils.fromJson(GsonUtil.getGson(), stringJustDisk, NoticeResponse.class);
                    List<BaseNotice> list = noticeResponse.items;
                    if (list != null) {
                        Iterator<BaseNotice> it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (!Intrinsics.areEqual(it2.next().getNid(), str)) {
                                i++;
                            } else if (i != -1) {
                                noticeResponse.total--;
                                List<BaseNotice> list2 = noticeResponse.items;
                                if (list2 != null) {
                                    list2.remove(i);
                                }
                                String json = GsonUtil.toJson(noticeResponse);
                                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                                noticeApiCacheManager.LIZ(iIntValue, json);
                            }
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.api.ut.NoticeApiCacheManager$removeItemFromCache$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS216S1100000_40 aLambdaS216S1100000_40) {
        ?? arrayList;
        ?? EmptyList;
        C19927612rH c19927612rHLIZ;
        BdpLogger.i("BdpHttpDns", "preResolve", (List) aLambdaS216S1100000_40.l1);
        List list = (List) aLambdaS216S1100000_40.l1;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (BdpDnsManager.LIZIZ.get(obj) == null) {
                arrayList2.add(obj);
            }
        }
        String appId = aLambdaS216S1100000_40.s0;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (arrayList2.isEmpty()) {
            arrayList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            arrayList = new ArrayList();
            for (List list2 : CollectionsKt___CollectionsKt.chunked(arrayList2, 6)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://dig.bdurl.net/q?host=");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                sb.append("&source=micro_app");
                JSONObject jSONObjectLIZIZ = C2228471C3u.LIZIZ(appId, StringBuilderCache.release(sb));
                if (jSONObjectLIZIZ == null) {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    try {
                        String strOptString = jSONObjectLIZIZ.optString("cip");
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObjectLIZIZ.optJSONArray("dns");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                            EmptyList = new ArrayList();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null && (c19927612rHLIZ = C2228471C3u.LIZ(strOptString, jSONObjectOptJSONObject)) != null) {
                                    EmptyList.add(c19927612rHLIZ);
                                }
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.n.dn.htt1", "padnrec13", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("HttpDnsHelper", "parseDnsRecords", e);
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                }
                arrayList.addAll(EmptyList);
            }
        }
        for (C19927612rH c19927612rH : arrayList) {
            BdpLogger.i("BdpHttpDns", "preResolve result", c19927612rH);
            if (!c19927612rH.LJ.isEmpty()) {
                BdpDnsManager.LIZIZ.put(c19927612rH.LIZ, c19927612rH);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS216S1100000_40(IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMIncentiveShareIconPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS216S1100000_40(NoticeApiCacheManager noticeApiCacheManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = noticeApiCacheManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS216S1100000_40(DVideoPreloadManager dVideoPreloadManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = dVideoPreloadManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS216S1100000_40(QuestionCache questionCache, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = questionCache;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS216S1100000_40(JSONObject jSONObject, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONObject;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS216S1100000_40(FeedItemList feedItemList, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedItemList;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS216S1100000_40(List list, List<String> list2, String str) {
        super(0);
        this.$t = str;
        this.l1 = list;
        this.s0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS216S1100000_40(DebugWrapper debugWrapper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = debugWrapper;
        this.s0 = str;
    }
}
