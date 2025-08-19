package com.ss.android.ugc.aweme.socialnotice.utils;

import X.AbstractC1861480yQp;
import X.AbstractC205074156f;
import X.AnonymousClass0356;
import X.AnonymousClass1561;
import X.AnonymousClass1580;
import X.AnonymousClass1581;
import X.C018M;
import X.C0G0G;
import X.C1279720jIV;
import X.C1295010jhA;
import X.C14LD;
import X.C157B;
import X.C157G;
import X.C157P;
import X.C157S;
import X.C158P;
import X.C158Z;
import X.C19514211Gf;
import X.C20461914vG;
import X.C205071156c;
import X.C205080156l;
import X.C205089156u;
import X.C205105157k;
import X.C205116157v;
import X.C205133158m;
import X.C205139158s;
import X.C205160159n;
import X.C802302y2;
import X.C8284035j;
import X.InterfaceC205114157t;
import Y.AConsumerS128S0100000_41;
import Y.AContinuationS0S2001000_41;
import android.content.SharedPreferences;
import android.os.Message;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralNoticeUpdateType;
import com.ss.android.ugc.aweme.socialnotice.count.NoticeCountClearManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeSmartPreloadExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueManager;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import com.ss.android.ugc.aweme.socialnotice.monitor.NoticeLatencyMonitor;
import com.ss.android.ugc.aweme.socialnotice.session.config.NoticeConfigApi;
import com.ss.android.ugc.aweme.socialnotice.session.config.SocialNoticeConfigModel;
import com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class SocialNoticeHandler extends AbstractC205074156f {
    public static final Set<String> LJFF;
    public static final ConcurrentHashMap<Integer, Set<String>> LJI;
    public boolean LIZJ;
    public int LIZLLL;
    public final int LJ;

    @Override // X.InterfaceC205077156i
    public final String LLJLLIL() {
        return "social";
    }

    public SocialNoticeHandler() {
        int i;
        if (C1295010jhA.LIZ()) {
            i = 2;
        } else {
            i = 1;
        }
        this.LJ = i;
    }

    static {
        new C157P();
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        LJFF = setSynchronizedSet;
        LJI = new ConcurrentHashMap<>();
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLJZ() {
        if (!C205160159n.LIZLLL() && IMFlavorServiceImpl.LIZLLL().LIZ()) {
            LIZJ(NoticeConstantsHelper.LJII());
            LIZJ(NoticeConstantsHelper.LJI());
            if (C205133158m.LIZ()) {
                LIZJ(NoticeConstantsHelper.LIZIZ());
            }
        }
    }

    public final void LJ(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = this.LIZLLL + 1;
        this.LIZLLL = i;
        if (this.LJ == i) {
            EventBusWrapper.postSticky(new C19514211Gf(NoticeManager.LJFF()));
        }
    }

    @Override // X.InterfaceC205077156i
    public final void LLJLLL(int i) {
        SharedPreferences.Editor editorEdit;
        if (i != 2 && i != 3) {
            return;
        }
        SharedPreferences sharedPreferences = C1279720jIV.LIZ;
        if (sharedPreferences != null) {
            editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.clear();
            }
        } else {
            editorEdit = null;
        }
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static void LIZJ(int i) {
        AbstractC1861480yQp abstractC1861480yQpLJJIIJ;
        if (i == NoticeConstantsHelper.LJII()) {
            abstractC1861480yQpLJJIIJ = C205139158s.LIZIZ.LIZLLL(i, null, null);
        } else if (i == NoticeConstantsHelper.LIZIZ()) {
            if (!C205133158m.LIZ()) {
                return;
            } else {
                abstractC1861480yQpLJJIIJ = C205139158s.LIZIZ.LJJIJIIJIL(i);
            }
        } else if (i == NoticeConstantsHelper.LJI()) {
            abstractC1861480yQpLJJIIJ = C205139158s.LIZIZ.LJJIIJ(i);
        } else {
            return;
        }
        if (abstractC1861480yQpLJJIIJ == null || !C205139158s.LIZIZ.LIZIZ().LJIIL(abstractC1861480yQpLJJIIJ.a)) {
            return;
        }
        IMProxy.get().getNoticeService().LJI(abstractC1861480yQpLJJIIJ);
    }

    @Override // X.InterfaceC205077156i
    public final void LLLIIII(C157B countMessage) throws JSONException {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        NoticeLatencyMonitor.LIZ.getClass();
        NoticeLatencyMonitor.LIZLLL(countMessage);
        JSONObject jSONObject = new JSONObject();
        List<NoticeCount> list = countMessage.LJIJ;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (NoticeConstantsHelper.LIZJ().contains(Integer.valueOf(((NoticeCount) obj).getGroup()))) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                NoticeCount noticeCount = (NoticeCount) it.next();
                arrayList.add(new C802302y2(noticeCount.getGroup(), noticeCount.getCount(), noticeCount.getInteractiveShowType()));
            }
        } else {
            arrayList = null;
        }
        try {
            jSONObject.put("need_back_up", countMessage.LJIILLIIL);
            if (arrayList != null) {
                jSONObject.put("count_info", arrayList);
            }
            jSONObject.put("enable_interactive_group_update_optimise", true);
            jSONObject.put("enable_notice_count_optimise", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.soc12", "lint9grrec3loncon12ms", "org/json/JSONException", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("interactive_group_received_long_connection_msg", jSONObject, "com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler", "com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler", "logInteractiveGroupReceivedLongConnectionMsg", "(Lcom/ss/android/ugc/aweme/notice/api/bean/NoticeCountMessage;)V", "0");
        IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("backUp", Boolean.valueOf(countMessage.LJIILLIIL)), TuplesKt.to("countInfoList", arrayList));
        delegate.getClass();
        IMLog2Delegate.LIZ("interactive_group_update need back up", mapMapOf);
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLIL(Message msg) throws JSONException {
        NoticeList noticeList;
        List<NoticeCount> items;
        final String imprId;
        List<NoticeCount> items2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            LJ(msg);
            return;
        }
        if ((obj instanceof NoticeList) && (noticeList = (NoticeList) obj) != null && (items = noticeList.getItems()) != null && !items.isEmpty()) {
            List<C205116157v> groupList = noticeList.getGroupList();
            if (groupList != null && (items2 = noticeList.getItems()) != null) {
                List listLIZJ = NoticeConstantsHelper.LIZJ();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(groupList, 10));
                Iterator<T> it = groupList.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C205116157v) it.next()).LIZ()));
                }
                ArrayList arrayList2 = new ArrayList();
                for (NoticeCount noticeCount : items2) {
                    if (arrayList.contains(Integer.valueOf(noticeCount.getGroup()))) {
                        arrayList2.add(new C802302y2(noticeCount.getGroup(), noticeCount.getCount(), noticeCount.getInteractiveShowType()));
                    }
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("pre_value", listLIZJ);
                    jSONObject.put("new_value", arrayList);
                    jSONObject.put("count_info", arrayList2);
                    jSONObject.put("enable_interactive_group_update_optimise", true);
                    jSONObject.put("enable_notice_count_optimise", true);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("interactive_group_update", jSONObject, "com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler", "com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler", "logInteractiveGroupUpdate", "(Ljava/util/List;Lcom/ss/android/ugc/aweme/notice/api/bean/NoticeList;)V", "0");
                    CrashlyticsWrapper.log(4, "Interactive_group", "interactive_group_update " + jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.soc12", "lint9gru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            Lazy lazy = InteractiveGroupValueManager.LIZ;
            InteractiveGroupValueManager.LIZLLL(groupList, AFLambdaS339S0000000_41.get$arr$(643));
            ArrayList arrayList3 = new ArrayList();
            for (NoticeCount noticeCount2 : items) {
                if (noticeCount2 != null && C158Z.LIZIZ.LLJZIJLIL(noticeCount2)) {
                    arrayList3.add(noticeCount2);
                }
            }
            final int i = msg.what;
            if (arrayList3.size() > 0) {
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -1;
                Iterator it2 = arrayList3.iterator();
                boolean z = false;
                while (true) {
                    imprId = "";
                    if (!it2.hasNext()) {
                        break;
                    }
                    NoticeCount noticeCount3 = (NoticeCount) it2.next();
                    if (!z && C205139158s.LIZIZ.LJIIZILJ(noticeCount3.getGroup())) {
                        z = true;
                    }
                    if (noticeCount3.getGroup() == 53) {
                        if (noticeList.getLogPb() != null) {
                            LogPbBean logPb = noticeList.getLogPb();
                            Intrinsics.checkNotNull(logPb);
                            imprId = logPb.getImprId();
                            Intrinsics.checkNotNull(imprId);
                        }
                        intRef.element = LIZLLL(noticeCount3, imprId);
                    }
                }
                NoticeCountClearManager.LJFF(noticeList);
                if (z && i == 1 && C018M.LIZ == 1) {
                    EventBusWrapper.post(new AnonymousClass1580());
                }
                InterfaceC205114157t interfaceC205114157tLJI = C205139158s.LIZIZ.LJI();
                if (NoticeSmartPreloadExp.LIZ() && (i == 1 || i == 5)) {
                    interfaceC205114157tLJI.LJIIIZ();
                }
                if (noticeList.getLogPb() != null) {
                    LogPbBean logPb2 = noticeList.getLogPb();
                    Intrinsics.checkNotNull(logPb2);
                    imprId = logPb2.getImprId();
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                Runnable runnable = new Runnable() { // from class: X.157U
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SocialNoticeHandler socialNoticeHandler = this.a;
                        int i2 = intRef.element;
                        String strLIZLLL = NoticeManager.LIZLLL(i);
                        String str = imprId;
                        socialNoticeHandler.getClass();
                        Task.call(new Callable() { // from class: X.157V
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Lazy lazy2 = NoticeManager.LIZ;
                                int noticeUnReadCount = NoticeManager.LIZJ().getNoticeUnReadCount("SocialNoticeHandler#mobNoticeDataFromSocket");
                                if (noticeUnReadCount <= 0) {
                                    if (NoticeManager.LIZJ().hasNewDotNotification()) {
                                        noticeUnReadCount = 0;
                                    } else {
                                        noticeUnReadCount = -1;
                                    }
                                }
                                return Integer.valueOf(noticeUnReadCount);
                            }
                        }, ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS0S2001000_41(strLIZLLL, i2, str, 1), Task.UI_THREAD_EXECUTOR);
                    }
                };
                if (!callScope.getHasMatched()) {
                    runnable.run();
                }
                callScope.getCallResult();
                return;
            }
            return;
        }
        LJ(msg);
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLFFI(C157B countMessage) throws JSONException {
        long jLongValue;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        if (!LIZIZ(countMessage.LJII(), countMessage)) {
            return;
        }
        List arrayList = countMessage.LJIJ;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.isEmpty()) {
            C158Z c158z = C158Z.LIZIZ;
            if (c158z.LIZJ() && c158z.LJII(countMessage)) {
                Iterable arrayList2 = countMessage.LJIL;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                int i = countMessage.LJJ;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (true ^ ((C20461914vG) obj).LJIIJ()) {
                        arrayList3.add(obj);
                    }
                }
                if (C205160159n.LIZLLL()) {
                    IMLog2.INSTANCE.getDelegate().getClass();
                    IMLog2Delegate.LIZ("officialNoticeMessageList no need to process detail", null);
                    EventBusWrapper.post(new C205089156u(arrayList));
                    return;
                }
                boolean zIsEmpty = arrayList3.isEmpty();
                if (zIsEmpty) {
                    IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("officialNoticeMessageList  ,listIsNullOrEmpty:");
                    sb.append(zIsEmpty);
                    String strRelease = StringBuilderCache.release(sb);
                    delegate.getClass();
                    IMLog2Delegate.LIZ(strRelease, null);
                    return;
                }
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(NoticeConstantsHelper.LJI()));
                listMutableListOf.add(Integer.valueOf(NoticeConstantsHelper.LJII()));
                if (C205133158m.LIZ()) {
                    listMutableListOf.add(Integer.valueOf(NoticeConstantsHelper.LIZIZ()));
                }
                if (i != 0) {
                    EventBusWrapper.post(new AnonymousClass1581());
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    C20461914vG c20461914vG = (C20461914vG) it.next();
                    List<Integer> listLIZLLL = c20461914vG.LIZLLL();
                    if (listLIZLLL != null) {
                        String strLJFF = c20461914vG.LJFF();
                        Iterator it2 = listMutableListOf.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                int iIntValue = ((Number) it2.next()).intValue();
                                if (listLIZLLL.contains(Integer.valueOf(iIntValue))) {
                                    if (strLJFF != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF)) != null) {
                                        jLongValue = longOrNull.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    Pair pair = TuplesKt.to(strLJFF, new C0G0G(jLongValue, 0, Integer.valueOf(iIntValue)));
                                    if (pair != null) {
                                        arrayList4.add(pair);
                                    }
                                }
                            }
                        }
                    }
                }
                Map map = MapsKt__MapsKt.toMap(arrayList4);
                List<C0G0G> noticeIdList = CollectionsKt___CollectionsKt.toList(map.values());
                if (noticeIdList != null && !noticeIdList.isEmpty()) {
                    IMLog2Delegate delegate2 = IMLog2.INSTANCE.getDelegate();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start to get detail api :");
                    sb2.append(map);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    delegate2.getClass();
                    IMLog2Delegate.LIZ(strRelease2, null);
                    Intrinsics.checkNotNullParameter(noticeIdList, "noticeIdList");
                    JSONObject jSONObject = new JSONObject();
                    try {
                        ArrayList arrayList5 = new ArrayList();
                        Iterator<T> it3 = noticeIdList.iterator();
                        while (it3.hasNext()) {
                            Integer num = ((C0G0G) it3.next()).LIZJ;
                            if (num != null) {
                                arrayList5.add(num);
                            }
                        }
                        jSONObject.put("notice_id_list", arrayList5);
                        jSONObject.put("enable_interactive_group_update_optimise", true);
                        jSONObject.put("enable_notice_count_optimise", true);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.soc12", "lint9grredet", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("interactive_group_request_detail", jSONObject, "com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler", "com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler", "logInteractiveGroupRequestDetail", "(Ljava/util/List;)V", "0");
                    IMLog2.INSTANCE.getDelegate().getClass();
                    IMLog2Delegate.LIZ("notice detail id list " + noticeIdList, null);
                    C158Z.LIZIZ.LJJIJIIJI(noticeIdList).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS514S0200000_41(map, (Map<String, C0G0G>) this, (SocialNoticeHandler) 11), 57), new AConsumerS128S0100000_41((Function1) AFLambdaS354S0000000_2.get$arr$(168), 57));
                    return;
                }
                IMLog2Delegate delegate3 = IMLog2.INSTANCE.getDelegate();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("officialNoticeMessageList no group match,raw data :");
                sb3.append(arrayList3);
                String strRelease3 = StringBuilderCache.release(sb3);
                delegate3.getClass();
                IMLog2Delegate.LIZ(strRelease3, null);
            }
        }
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final int LLLFF(NoticeCount noticeCount, String logId) {
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (noticeCount.getGroup() == 53) {
            return LIZLLL(noticeCount, logId);
        }
        super.LLLFF(noticeCount, logId);
        return -1;
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final boolean LLLI(int i, AnonymousClass1561 anonymousClass1561) {
        if (anonymousClass1561 != null) {
            if (anonymousClass1561.LJ() != AnonymousClass0356.LIZ && anonymousClass1561.LJFF() == 1) {
                return true;
            }
            return false;
        }
        if (i == NoticeConstantsHelper.LJII() || i == NoticeConstantsHelper.LJI() || i == NoticeConstantsHelper.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLFZ(List list, boolean z) {
        if (list != null) {
            if (!AppContextManager.INSTANCE.isDouyinLite() && C205160159n.LIZLLL()) {
                AFLambdaS399S0000000_41 filter = AFLambdaS399S0000000_41.get$arr$(94);
                Intrinsics.checkNotNullParameter(filter, "filter");
                Iterator it = list.iterator();
                if (it != null) {
                    while (it.hasNext()) {
                        if (((Boolean) filter.invoke(it.next())).booleanValue()) {
                            it.remove();
                        }
                    }
                }
            }
            C205139158s.LIZIZ.LJIJJLI().LIZIZ(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, android.util.Pair] */
    public static int LIZLLL(NoticeCount noticeCount, String str) {
        C205105157k c205105157kLIZIZ;
        Set<String> setLIZ;
        android.util.Pair pair;
        int size;
        int group;
        C157S c157sLJJIJL;
        if (C8284035j.LIZ() && (c157sLJJIJL = C158Z.LIZIZ.LJJIJL((group = noticeCount.getGroup()))) != null && group == 53) {
            ConcurrentHashSet concurrentHashSetLIZIZ = c157sLJJIJL.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(concurrentHashSetLIZIZ, "getReducedNewMomentFamiliarTabAwemeIds(...)");
            Set<String> set = LJFF;
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt___CollectionsKt.intersect(concurrentHashSetLIZIZ, set));
            set.removeAll(mutableSet);
            ConcurrentHashSet concurrentHashSetLIZIZ2 = c157sLJJIJL.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(concurrentHashSetLIZIZ2, "getReducedNewMomentFamiliarTabAwemeIds(...)");
            mutableSet.addAll(CollectionsKt___CollectionsKt.intersect(concurrentHashSetLIZIZ2, CollectionsKt___CollectionsKt.toSet(FamiliarTabService.INSTANCE.repetitionService().LJIILL(false, false))));
            Iterator it = mutableSet.iterator();
            while (it.hasNext()) {
                c157sLJJIJL.LIZJ((String) it.next());
            }
            mutableSet.size();
        }
        C14LD extra = noticeCount.getExtra();
        if (extra != null && (c205105157kLIZIZ = extra.LIZIZ()) != null && (setLIZ = c205105157kLIZIZ.LIZ()) != null && !setLIZ.isEmpty()) {
            if (StoryExpService.INSTANCE.isNewStoryListEnable()) {
                pair = new android.util.Pair(Integer.valueOf(noticeCount.getCount()), Boolean.TRUE);
            } else {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    int group2 = noticeCount.getGroup();
                    C157S c157sLJJIJL2 = C158Z.LIZIZ.LJJIJL(group2);
                    if (c157sLJJIJL2 != null && group2 == 53) {
                        ConcurrentHashSet concurrentHashSetLIZ = c157sLJJIJL2.LIZ();
                        Intrinsics.checkNotNullExpressionValue(concurrentHashSetLIZ, "getReducedFamiliarTabAwemeIds(...)");
                        Set<String> set2 = LJFF;
                        Set mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt___CollectionsKt.intersect(concurrentHashSetLIZ, set2));
                        set2.removeAll(mutableSet2);
                        ConcurrentHashSet concurrentHashSetLIZ2 = c157sLJJIJL2.LIZ();
                        Intrinsics.checkNotNullExpressionValue(concurrentHashSetLIZ2, "getReducedFamiliarTabAwemeIds(...)");
                        mutableSet2.addAll(CollectionsKt___CollectionsKt.intersect(concurrentHashSetLIZ2, CollectionsKt___CollectionsKt.toSet(FamiliarTabService.INSTANCE.repetitionService().LJIILL(false, false))));
                        Iterator it2 = mutableSet2.iterator();
                        while (it2.hasNext()) {
                            c157sLJJIJL2.LIZLLL.remove(it2.next());
                        }
                        size = mutableSet2.size();
                    } else {
                        size = 0;
                    }
                    int iMax = Math.max(noticeCount.getCount() - size, 0);
                    if (size != 0) {
                        FamiliarTabService.INSTANCE.getFamiliarTabStatics().LJ(53, iMax, str);
                    }
                    callResult.value = new android.util.Pair(Integer.valueOf(iMax), Boolean.TRUE);
                }
                pair = (android.util.Pair) callScope.getCallResult().value;
            }
            if (((Boolean) pair.second).booleanValue()) {
                Object first = pair.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                return ((Number) first).intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLL(AnonymousClass1561 multiNoticeResult, String str) {
        String str2;
        Integer numLJIILIIL;
        Intrinsics.checkNotNullParameter(multiNoticeResult, "multiNoticeResult");
        int iLJ = multiNoticeResult.LJ();
        C205080156l c205080156lLIZ = AbstractC205074156f.LIZ(multiNoticeResult);
        NoticeConfigApi noticeConfigApi = SocialNoticeConfigModel.LIZ;
        GeneralNoticeUpdateType action = c205080156lLIZ.LIZ;
        Intrinsics.checkNotNullParameter(action, "action");
        C205139158s c205139158s = C205139158s.LIZIZ;
        if (c205139158s.LIZIZ().LJIJJ() && ((action == GeneralNoticeUpdateType.NON_UPDATE || action == GeneralNoticeUpdateType.UPDATE) && CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(NoticeConstantsHelper.LJII()), Integer.valueOf(NoticeConstantsHelper.LJI())).contains(Integer.valueOf(multiNoticeResult.LJ())))) {
            Pair[] pairArr = new Pair[2];
            Integer numValueOf = Integer.valueOf(NoticeConstantsHelper.LJII());
            if (c205139158s.LIZIZ().LIZIZ()) {
                str2 = "fans_interaction";
            } else {
                str2 = "interactive_session";
            }
            pairArr[0] = TuplesKt.to(numValueOf, str2);
            pairArr[1] = TuplesKt.to(Integer.valueOf(NoticeConstantsHelper.LJI()), "fans_session");
            final String str3 = (String) MapsKt__MapsKt.mapOf(pairArr).get(Integer.valueOf(multiNoticeResult.LJ()));
            if (str3 != null && (numLJIILIIL = multiNoticeResult.LJIILIIL()) != null) {
                final int iIntValue = numLJIILIIL.intValue();
                int iLJ2 = multiNoticeResult.LJ();
                Keva keva = (Keva) SocialNoticeConfigModel.LIZIZ.getValue();
                Integer numValueOf2 = Integer.valueOf(iLJ2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AccountProxyService.userService().getCurSecUserId());
                sb.append('_');
                sb.append(numValueOf2);
                keva.storeInt(StringBuilderCache.release(sb), iIntValue);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SocialNoticeConfigModel_updateEntrancePriority");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0L0K
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NoticeConfigApi noticeConfigApi2 = SocialNoticeConfigModel.LIZ;
                        SocialNoticeConfigModel.LIZIZ(iIntValue, str3);
                    }
                }, 300L);
            }
        }
        int i = C205071156c.LIZ[c205080156lLIZ.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                C158Z.LIZIZ.LJIJ(iLJ);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        InteractiveGroupValueStore.LIZ.getClass();
        if (InteractiveGroupValueStore.LIZIZ(iLJ)) {
            this.LIZJ = true;
            return;
        }
        BaseNotice baseNotice = c205080156lLIZ.LIZIZ;
        if (baseNotice == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iLJ);
            sb2.append(" has no data, can not convert session!");
            CrashlyticsWrapper.log(4, "social_notice", StringBuilderCache.release(sb2));
            return;
        }
        LLLIILIL(baseNotice, iLJ, multiNoticeResult, null, str);
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLIIIL(int i, List list, boolean z) {
        if (this.LIZJ) {
            EventBusWrapper.post(new C157G());
        }
        if (!IMFlavorServiceImpl.LIZLLL().LIZ()) {
            IMProxy.get().getNoticeService().LIZ("interactive_session");
            IMProxy.get().getNoticeService().LIZ("fans_session");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(int r6, java.util.List r7, java.util.List r8) {
        /*
            r5 = 0
            r4 = 1
            if (r7 == 0) goto L4f
            java.util.Iterator r1 = r7.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r3 = r1.next()
            r0 = r3
            X.156k r0 = (X.C205079156k) r0
            int r0 = r0.LIZ()
            if (r0 != r6) goto L8
        L1b:
            if (r8 == 0) goto L4b
            java.util.Iterator r2 = r8.iterator()
        L21:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.1561 r0 = (X.AnonymousClass1561) r0
            int r0 = r0.LJ()
            if (r0 != r6) goto L21
            r5 = r1
        L35:
            X.1561 r5 = (X.AnonymousClass1561) r5
            if (r5 == 0) goto L4b
            java.util.List r0 = r5.LJIIL()
            if (r0 == 0) goto L4b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4b
            r0 = 0
        L46:
            if (r3 == 0) goto L51
            if (r0 == 0) goto L51
            return r4
        L4b:
            r0 = 1
            goto L46
        L4d:
            r3 = r5
            goto L1b
        L4f:
            r3 = r5
            goto L1b
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler.LJFF(int, java.util.List, java.util.List):boolean");
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLII(int i, List list, List list2) {
        if (LJFF(NoticeConstantsHelper.LJI(), list, list2)) {
            int iLJI = NoticeConstantsHelper.LJI();
            C1279720jIV.LIZ(String.valueOf(iLJI), "");
            LIZJ(iLJI);
        }
        if (LJFF(NoticeConstantsHelper.LJII(), list, list2)) {
            int iLJII = NoticeConstantsHelper.LJII();
            C1279720jIV.LIZ(String.valueOf(iLJII), "");
            LIZJ(iLJII);
        }
        if (LJFF(NoticeConstantsHelper.LIZIZ(), list, list2) && C205133158m.LIZ()) {
            int iLIZIZ = NoticeConstantsHelper.LIZIZ();
            C1279720jIV.LIZ(String.valueOf(iLIZIZ), "");
            LIZJ(iLIZIZ);
        }
        this.LIZJ = false;
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLIIL(Message msg, NoticeList noticeList, List<NoticeCount> noticeCountList) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        Intrinsics.checkNotNullParameter(noticeCountList, "noticeCountList");
        if ((!noticeCountList.isEmpty()) && msg.what == 8 && C205160159n.LIZLLL() && C158Z.LIZIZ.LIZJ()) {
            EventBusWrapper.post(new C205089156u(noticeCountList));
        }
        List<NoticeCount> items = noticeList.getItems();
        if (items != null) {
            for (NoticeCount noticeCount : items) {
                if (noticeCount != null && noticeCount.getGroup() == 53) {
                    BaseResponse.ServerTimeExtra serverTimeExtra = noticeList.extra;
                    if (serverTimeExtra != null) {
                        FamiliarTabService.INSTANCE.dotService().LJFF(serverTimeExtra.logid);
                    }
                    if (noticeCount.getExtra() != null) {
                        C14LD extra = noticeCount.getExtra();
                        Intrinsics.checkNotNull(extra);
                        if (extra.LIZIZ() != null) {
                            C158P c158pDotService = FamiliarTabService.INSTANCE.dotService();
                            C14LD extra2 = noticeCount.getExtra();
                            Intrinsics.checkNotNull(extra2);
                            C205105157k c205105157kLIZIZ = extra2.LIZIZ();
                            Intrinsics.checkNotNull(c205105157kLIZIZ);
                            c158pDotService.LJIIJJI(c205105157kLIZIZ.LIZLLL());
                        }
                    }
                }
            }
        }
        LJ(msg);
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final boolean LLLIILIL(BaseNotice notice, int i, AnonymousClass1561 anonymousClass1561, Integer num, String str) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        return C157P.LIZ(notice, i, anonymousClass1561, num, str);
    }
}
