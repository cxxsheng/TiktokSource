package com.ss.android.ugc.aweme.search.op.standard;

import X.C1170830gSs;
import X.C1178320gex;
import X.C1183640gnX;
import X.C1183650gnY;
import X.C1183670gna;
import X.C1183690gnc;
import X.C1183740gnh;
import X.C1183750gni;
import X.CallableC1185560gqd;
import X.InterfaceC1183780gnl;
import X.InterfaceC1183860gnt;
import X.InterfaceC899940ZCb;
import Y.AConsumerS113S0100000_26;
import Y.AContinuationS16S0200100_26;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.model.request.SearchCachalotExperienceListRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchCachalotLiveListRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchLiveListRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchLoadInnerLiveRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchMixFeedChunkListRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchMixFeedInnerRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchMixFeedListRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchUserProfileListRequest;
import com.ss.android.ugc.aweme.discover.net.SearchNetPriorityExperiment;
import com.ss.android.ugc.aweme.discover.net.SearchThreadPriorityExperiment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.network.NetworkApi;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.xiaomi.mipush.sdk.MiPushClient;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchNiceRequestTools {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MonitorParamKeys {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MonitorParamKeys[] $VALUES;
        public static final MonitorParamKeys COUNT;
        public static final MonitorParamKeys CURSOR;
        public static final MonitorParamKeys NICE_SEARCH_TYPE;
        public static final MonitorParamKeys OFFSET;
        public static final MonitorParamKeys SEARCH_SCENE;
        public static final MonitorParamKeys TOKEN;
        public final String monitorKeyName;

        public static EnumEntries<MonitorParamKeys> getEntries() {
            return $ENTRIES;
        }

        public final String getMonitorKeyName() {
            return this.monitorKeyName;
        }

        public static MonitorParamKeys[] values() {
            return (MonitorParamKeys[]) $VALUES.clone();
        }

        static {
            MonitorParamKeys monitorParamKeys = new MonitorParamKeys("OFFSET", 0, "offset");
            OFFSET = monitorParamKeys;
            MonitorParamKeys monitorParamKeys2 = new MonitorParamKeys("CURSOR", 1, "offset");
            CURSOR = monitorParamKeys2;
            MonitorParamKeys monitorParamKeys3 = new MonitorParamKeys("COUNT", 2, "count");
            COUNT = monitorParamKeys3;
            MonitorParamKeys monitorParamKeys4 = new MonitorParamKeys("NICE_SEARCH_TYPE", 3, "nice_search_type");
            NICE_SEARCH_TYPE = monitorParamKeys4;
            MonitorParamKeys monitorParamKeys5 = new MonitorParamKeys("SEARCH_SCENE", 4, "search_scene");
            SEARCH_SCENE = monitorParamKeys5;
            MonitorParamKeys monitorParamKeys6 = new MonitorParamKeys("TOKEN", 5, "token");
            TOKEN = monitorParamKeys6;
            MonitorParamKeys[] monitorParamKeysArr = {monitorParamKeys, monitorParamKeys2, monitorParamKeys3, monitorParamKeys4, monitorParamKeys5, monitorParamKeys6};
            $VALUES = monitorParamKeysArr;
            $ENTRIES = EnumEntriesKt.enumEntries(monitorParamKeysArr);
        }

        public static MonitorParamKeys valueOf(String str) {
            return (MonitorParamKeys) Enum.valueOf(MonitorParamKeys.class, str);
        }

        public MonitorParamKeys(String str, int i, String str2) {
            this.monitorKeyName = str2;
        }
    }

    @JvmStatic
    public static final Observable LIZLLL(SearchToken token, C1183670gna request) {
        Observable observableSearchMusicListObservable;
        Observable observableDoOnNext;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(request, "request");
        Map<String, String> map = LIZIZ(token, request, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (request instanceof SearchMixFeedChunkListRequest) {
            String str = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                observableSearchMusicListObservable = SearchApi.LIZ().searchMixFeedChunkListObservable(map);
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchMixFeedChunkListObservable", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e);
            }
        } else if (request instanceof SearchMixFeedListRequest) {
            String str2 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                observableSearchMusicListObservable = SearchApi.LIZ().searchMixFeedListObservable(map);
            } catch (ExecutionException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.api.SearchApi", "searchMixFeedListObservable", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e2);
            }
        } else if (request instanceof SearchMixFeedInnerRequest) {
            String str3 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                observableSearchMusicListObservable = SearchApi.LIZ().searchMixFeedInnerListObservable(map);
            } catch (ExecutionException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.api.SearchApi", "searchMixFeedInnerListObservable", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e3);
            }
        } else if (request instanceof C1183640gnX) {
            String str4 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                observableSearchMusicListObservable = SearchApi.LIZ().searchUserListObservable(map);
            } catch (ExecutionException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.api.SearchApi", "searchUserListObservable", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e4);
            }
        } else if (request instanceof SearchVideoListRequest) {
            String str5 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                observableSearchMusicListObservable = SearchApi.LIZ().searchVideoListObservable(map);
            } catch (ExecutionException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.d.api.SearchApi", "searchVideoListObservable", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e5);
            }
        } else {
            String str6 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                observableSearchMusicListObservable = SearchApi.LIZ().searchMusicListObservable(map);
            } catch (ExecutionException e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.d.api.SearchApi", "searchMusicListObservable", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e6);
            }
        }
        if (observableSearchMusicListObservable != null && (observableSubscribeOn = observableSearchMusicListObservable.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableDoOnNext = observableObserveOn.doOnNext(new AConsumerS113S0100000_26(new ALambdaS40S0100100_12(jCurrentTimeMillis, (long) map, (Map<String, String>) 23), 36));
        } else {
            observableDoOnNext = null;
        }
        if (!(observableDoOnNext instanceof Observable)) {
            return null;
        }
        return observableDoOnNext;
    }

    @JvmStatic
    public static final <T> T LIZJ(SearchServiceToken token, AbstractSearchRequest<T> request) throws IllegalArgumentException {
        T t2;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(request, "request");
        Map<String, String> map = LIZIZ(token, request, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (request instanceof SearchMixFeedChunkListRequest) {
            String str = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchMixFeedChunkListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchMixFeedChunkList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e);
            }
        } else if (request instanceof SearchMixFeedListRequest) {
            String str2 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchMixFeedListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.api.SearchApi", "searchMixFeedList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e2);
            }
        } else if (request instanceof SearchMixFeedInnerRequest) {
            String str3 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchMixFeedInnerListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.api.SearchApi", "searchMixFeedInnerList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e3);
            }
        } else if (request instanceof C1183640gnX) {
            String str4 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchUserListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.api.SearchApi", "seausli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e4);
            }
        } else if (request instanceof SearchVideoListRequest) {
            String str5 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchVideoListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.d.api.SearchApi", "seavili", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e5);
            }
        } else if (request instanceof C1183670gna) {
            String str6 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchMusicListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.d.api.SearchApi", "seamuli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e6);
            }
        } else if (request instanceof C1183650gnY) {
            String str7 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchChallengeListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.d.api.SearchApi", "searchChallengeList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e7);
            }
        } else if (request instanceof SearchLiveListRequest) {
            String str8 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchLiveListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e8) {
                CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.d.api.SearchApi", "searchLiveList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e8);
            }
        } else if (request instanceof SearchCachalotLiveListRequest) {
            String str9 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchLiveListNewFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e9) {
                CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.d.api.SearchApi", "searchLiveListNew", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e9);
            }
        } else if (request instanceof SearchLoadInnerLiveRequest) {
            String str10 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchLoadInnerLiveFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e10) {
                CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.d.api.SearchApi", "searchLoadInnerLive", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e10);
            }
        } else if (request instanceof SearchUserProfileListRequest) {
            String str11 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchUserProfileListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e11) {
                CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.d.api.SearchApi", "searchUserProfileList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e11);
            }
        } else if (request instanceof SearchCachalotExperienceListRequest) {
            String str12 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                t2 = (T) SearchApi.LIZ().searchExperienceListFuture(map).get();
                Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            } catch (ExecutionException e12) {
                CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.d.api.SearchApi", "searchExperienceList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e12);
            }
        } else {
            t2 = null;
        }
        LIZ(t2, jCurrentTimeMillis, map);
        if (t2 != null) {
            return t2;
        }
        return null;
    }

    public static void LIZ(final Object obj, long j, final Map map) {
        String str = C1170830gSs.LIZ;
        if (((Boolean) SearchThreadPriorityExperiment.LIZJ.getValue()).booleanValue()) {
            C1170830gSs.LJ("result");
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools$afterNiceSearch$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                Map<String, String> map2 = map;
                int size = 0;
                for (SearchNiceRequestTools.MonitorParamKeys monitorParamKeys : SearchNiceRequestTools.MonitorParamKeys.values()) {
                    String strName = monitorParamKeys.name();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strName.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String str2 = map2.get(lowerCase);
                    if (str2 != null) {
                        jSONObject.put(monitorParamKeys.getMonitorKeyName(), str2);
                    }
                }
                Object obj2 = obj;
                if (obj2 instanceof InterfaceC1183860gnt) {
                    SearchJson searchJson = SearchJson.LIZ;
                    Integer numValueOf = Integer.valueOf(((InterfaceC1183860gnt) obj2).getListCount());
                    searchJson.getClass();
                    SearchJson.LJFF(jSONObject, "list_count", numValueOf);
                    SearchJson.LJFF(jSONObject, "has_more", Integer.valueOf(((InterfaceC1183860gnt) obj).hasMore() ? 1 : 0));
                } else if (obj2 instanceof FeedModel) {
                    SearchJson searchJson2 = SearchJson.LIZ;
                    CopyOnWriteArrayList<BusinessDataItem> businessData = ((FeedModel) obj2).getBusinessData();
                    if (businessData != null) {
                        size = businessData.size();
                    }
                    Integer numValueOf2 = Integer.valueOf(size);
                    searchJson2.getClass();
                    SearchJson.LJFF(jSONObject, "list_count", numValueOf2);
                    SearchJson.LJFF(jSONObject, "has_more", Integer.valueOf(((FeedModel) obj).hasMore() ? 1 : 0));
                }
                SearchJson searchJson3 = SearchJson.LIZ;
                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                searchJson3.getClass();
                ApmAgent.monitorEvent("search_monitor", jSONObject, SearchJson.LJFF(null, "duration", lValueOf), null);
                SearchJson.LJFF(jSONObject, "duration", Long.valueOf(jCurrentTimeMillis));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_monitor", jSONObject, "com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools", "com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools$afterNiceSearch$1", "invoke", "()V", "0");
                return Unit.INSTANCE;
            }
        }, 31, null);
    }

    public static Map LIZIZ(SearchServiceToken searchServiceToken, AbstractSearchRequest abstractSearchRequest, InterfaceC899940ZCb interfaceC899940ZCb) throws IllegalArgumentException {
        String str;
        Activity activity;
        FragmentActivity fragmentActivity;
        boolean z;
        Map<String, String> mapRemove;
        WeakReference<Activity> weakReferenceQ;
        Map<String, String> mapLIZ = null;
        if (abstractSearchRequest instanceof SearchMixFeedChunkListRequest) {
            str = "SearchMixFeedChunkListRequest";
        } else if (abstractSearchRequest instanceof SearchMixFeedListRequest) {
            str = "SearchMixFeedListRequest";
        } else if (abstractSearchRequest instanceof C1183690gnc) {
            str = "SearchCachalotBuildListRequest";
        } else {
            str = null;
        }
        C1170830gSs.LIZIZ(str);
        SearchNetPriorityExperiment.LIZ();
        C1183740gnh c1183740gnh = C1183740gnh.LIZ;
        boolean z2 = true;
        if (searchServiceToken != null && !(searchServiceToken instanceof SearchToken)) {
            if (C1183740gnh.LIZJ) {
                synchronized (c1183740gnh) {
                    if (C1183740gnh.LIZJ) {
                        C1183740gnh.LIZJ = false;
                        ServiceManager.get();
                        Set setCom_ss_android_ugc_aweme_search_op_standard_SearchServiceToken$IProvider = MonsterSingleTon.com_ss_android_ugc_aweme_search_op_standard_SearchServiceToken$IProvider(true);
                        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_search_op_standard_SearchServiceToken$IProvider, "getServices(...)");
                        Iterator it = setCom_ss_android_ugc_aweme_search_op_standard_SearchServiceToken$IProvider.iterator();
                        while (it.hasNext()) {
                            SearchServiceToken searchServiceTokenLIZ = ((SearchServiceToken.IProvider) it.next()).LIZ();
                            if (searchServiceTokenLIZ != null) {
                                String str2 = searchServiceTokenLIZ.LIZ;
                                if (!SearchServiceToken.LIZIZ.contains(str2)) {
                                    C1183740gnh.LIZ(str2, "invalidate");
                                } else {
                                    Map<String, SearchServiceToken> map = C1183740gnh.LIZIZ;
                                    SearchServiceToken searchServiceToken2 = (SearchServiceToken) ((LinkedHashMap) map).get(str2);
                                    if (searchServiceToken2 == null) {
                                        map.put(str2, searchServiceTokenLIZ);
                                    } else if (!Intrinsics.areEqual(searchServiceToken2, searchServiceTokenLIZ)) {
                                        C1183740gnh.LIZ(str2, "duplicate");
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (!((LinkedHashMap) C1183740gnh.LIZIZ).containsValue(searchServiceToken)) {
                C1183740gnh.LIZ(searchServiceToken.LIZ, MiPushClient.COMMAND_UNREGISTER);
            }
        }
        if (Intrinsics.areEqual(searchServiceToken.LIZ, "search")) {
            abstractSearchRequest.LJJIJ("douyin_search");
        }
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        Task.callInBackground(CallableC1185560gqd.a);
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (weakReferenceQ = iSearchServiceLIZIZ.Q()) != null) {
            activity = weakReferenceQ.get();
        } else {
            activity = null;
        }
        if (activity instanceof SearchResultActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            C1178320gex c1178320gex = (C1178320gex) ViewModelProviders.of(fragmentActivity).get(C1178320gex.class);
            String strLJIIIIZZ = abstractSearchRequest.LJIIIIZZ();
            if (strLJIIIIZZ == null) {
                c1178320gex.getClass();
                mapRemove = null;
            } else {
                mapRemove = c1178320gex.a.remove(strLJIIIIZZ);
            }
            if (mapRemove != null) {
                SearchJson.LIZ.getClass();
                abstractSearchRequest.LJJIJIL(SearchJson.LJI(mapRemove));
            }
        }
        Map<String, String> mapLJJIJLIJ = abstractSearchRequest.LJJIJLIJ();
        mapLJJIJLIJ.put("token", searchServiceToken.LIZ);
        HashMap map2 = new HashMap();
        C1183750gni c1183750gni = abstractSearchRequest.LIZ;
        c1183750gni.getClass();
        HashMap map3 = new HashMap();
        for (Map.Entry<String, InterfaceC1183780gnl<?>> entry : c1183750gni.LIZIZ.entrySet()) {
            map3.put(entry.getKey(), entry.getValue().LIZ());
        }
        for (Map.Entry entry2 : map3.entrySet()) {
            map2.put(entry2.getKey(), String.valueOf(entry2.getValue()));
        }
        mapLJJIJLIJ.putAll(map2);
        if (abstractSearchRequest instanceof C1183690gnc) {
            C1183690gnc c1183690gnc = (C1183690gnc) abstractSearchRequest;
            Map<String, String> map4 = c1183690gnc.LJFF;
            if (map4 != null && !map4.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                mapLJJIJLIJ.putAll(c1183690gnc.LJFF);
            }
        }
        if (SearchAbstractPanelVlmExp.LIZ()) {
            mapLJJIJLIJ.put("vlm_config", ProfileManager.VERSION);
        }
        if (interfaceC899940ZCb != null) {
            mapLIZ = interfaceC899940ZCb.LIZ(abstractSearchRequest);
        }
        if (mapLIZ != null && !mapLIZ.isEmpty()) {
            z2 = false;
        }
        if (!z2) {
            mapLJJIJLIJ.putAll(mapLIZ);
        }
        return mapLJJIJLIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a7  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v12, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v14, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v16, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v18, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v20, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v22, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v24, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v26, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v29, types: [bolts.Task] */
    /* JADX WARN: Type inference failed for: r3v6, types: [bolts.Task] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final bolts.Task LJ(com.ss.android.ugc.aweme.search.op.standard.SearchToken r8, com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest r9, X.InterfaceC899940ZCb r10, kotlin.jvm.functions.Function1 r11) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools.LJ(com.ss.android.ugc.aweme.search.op.standard.SearchToken, com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest, X.0ZCb, kotlin.jvm.functions.Function1):bolts.Task");
    }

    public static Task LJI(String path, Map params, boolean z, Function1 callback, int i) {
        Task taskLIZIZ;
        if ((i & 16) != 0) {
            callback = AFLambdaS353S0000000_1.get$arr$(387);
        }
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1170830gSs.LIZIZ("SearchCachalotBuildListRequest");
        SearchNetPriorityExperiment.LIZ();
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        Task.callInBackground(CallableC1185560gqd.a);
        callback.invoke(params);
        if (z) {
            taskLIZIZ = NetworkApi.LIZ(path, params);
        } else {
            taskLIZIZ = NetworkApi.LIZIZ(path, params);
        }
        taskLIZIZ.continueWith(new AContinuationS16S0200100_26(jCurrentTimeMillis, params, null, 2));
        return taskLIZIZ;
    }
}
