package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1022650cbs;
import X.C773730UGq;
import X.C797402xF;
import X.C805602yZ;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC999670c0o;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.PartialRefreshConfig;
import com.ss.android.ugc.aweme.experiment.ReplaceDeDuplicateExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlePartialRefreshHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class HandlePartialRefreshHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C773730UGq Companion = new Object() { // from class: X.0UGq
    };
    public int numberOfReplacementVideos;
    public int numberOfVideosRetained;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    public final int getNumberOfReplacementVideos() {
        return this.numberOfReplacementVideos;
    }

    public final int getNumberOfVideosRetained() {
        return this.numberOfVideosRetained;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final void logData(FeedItemList feedItemList) {
        List<Aweme> items;
        if (feedItemList != null && feedItemList.size() > 0 && (items = feedItemList.getItems()) != null) {
            int i = 0;
            for (Object obj : items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((Aweme) obj).getDesc();
                i = i2;
            }
        }
    }

    private final ArrayList<Aweme> deDuplicatedItems(ArrayList<Aweme> arrayList) {
        AwemeRawAd awemeRawAdLIZIZ;
        boolean zLIZ = ReplaceDeDuplicateExperiment.LIZ();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<Aweme> it = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            String aid = it.next().getAid();
            if (aid != null) {
                str = aid;
            }
            arrayList2.add(str);
        }
        HashSet<String> hashSet = new HashSet<>(arrayList2);
        if (!zLIZ) {
            if (hashSet.size() != arrayList.size()) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<Aweme> it2 = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Aweme next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Aweme aweme = next;
                    if (!hashSet.remove(aweme.getAid()) && (!aweme.isAd() || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isEnableFilterSameVideo()))) {
                        String aid2 = aweme.getAid();
                        if (aid2 == null) {
                            aid2 = "";
                        }
                        arrayList3.add(aid2);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("duplicateAwemeIds : ");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_replace_trace", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("status", "deDuplicated_items"), TuplesKt.to("message", StringBuilderCache.release(sb))), "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlePartialRefreshHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlePartialRefreshHandler", "deDuplicatedItems", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "0");
            }
            return arrayList;
        }
        if (hashSet.size() == arrayList.size()) {
            return arrayList;
        }
        return deDuplication(arrayList, hashSet);
    }

    private final ArrayList<Aweme> deDuplication(ArrayList<Aweme> arrayList, HashSet<String> hashSet) {
        AwemeRawAd awemeRawAdLIZIZ;
        ArrayList<Aweme> arrayList2 = new ArrayList<>();
        Iterator<Aweme> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Aweme next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Aweme aweme = next;
            if (TypeIntrinsics.asMutableCollection(hashSet).remove(aweme.getAid()) || (aweme.isAd() && ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isEnableFilterSameVideo()))) {
                arrayList2.add(aweme);
            }
        }
        return arrayList2;
    }

    public final boolean feedPredicate(Aweme aweme, String str) {
        Map<String, C797402xF> mapLIZIZ;
        C797402xF c797402xF;
        List<String> listLIZ;
        C805602yZ c805602yZ = PartialRefreshConfig.LIZ;
        C805602yZ c805602yZ2 = (C805602yZ) PartialRefreshConfig.LIZIZ.getValue();
        if (c805602yZ2.LIZ() != 0 && (mapLIZIZ = c805602yZ2.LIZIZ()) != null && mapLIZIZ.get(str) != null) {
            Map<String, C797402xF> mapLIZIZ2 = c805602yZ2.LIZIZ();
            if (mapLIZIZ2 != null && (c797402xF = mapLIZIZ2.get(str)) != null && (listLIZ = c797402xF.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != -1265074474) {
                        if (iHashCode != 3107) {
                            if (iHashCode != 3322092) {
                                if (iHashCode == 112202875 && lowerCase.equals(UGCMonitor.TYPE_VIDEO) && aweme.isNormalVideo()) {
                                    return false;
                                }
                            } else if (lowerCase.equals("live") && aweme.isLive()) {
                                return false;
                            }
                        } else if (lowerCase.equals("ad") && aweme.isAd()) {
                            return false;
                        }
                    } else if (lowerCase.equals("special_card") && aweme.getAwemeType() == 145) {
                        return false;
                    }
                }
            }
            return true;
        }
        return !aweme.isAd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        final C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
        FeedItemList data = c1020630cYcLIZIZ.getData();
        int listQueryType = c1020630cYcLIZIZ.getListQueryType();
        C1022650cbs c1022650cbsLJJJJZ = c1020630cYcLIZIZ.LJJJJZ();
        if (listQueryType == 6 && feedItemList != 0 && feedItemList.getItems() != null && data != null && data.getItems() != null && c1022650cbsLJJJJZ != null) {
            logData(data);
            logData(feedItemList);
            int size = data.size();
            int i = c1022650cbsLJJJJZ.LIZ;
            int i2 = c1020630cYcLIZIZ.j;
            if (i2 < 0) {
                c1020630cYcLIZIZ.mData = feedItemList;
            } else if (i2 + i < size - 1) {
                List<Aweme> items = feedItemList.getItems();
                Intrinsics.checkNotNull(items);
                replaceItemsWithFilter(items, i + c1020630cYcLIZIZ.j + 1, new Predicate() { // from class: X.0cYe
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(Object obj) {
                        Aweme it = (Aweme) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        HandlePartialRefreshHandler handlePartialRefreshHandler = this;
                        String str = c1020630cYcLIZIZ.k;
                        if (str == null) {
                            str = "";
                        }
                        return handlePartialRefreshHandler.feedPredicate(it, str);
                    }
                }, new InterfaceC999670c0o() { // from class: X.0cYd
                    @Override // X.InterfaceC999670c0o
                    public final void LIZ(Exception exc, String str) {
                    }

                    @Override // X.InterfaceC999670c0o
                    public final void onSuccess(List<? extends Aweme> currentItemList) {
                        Intrinsics.checkNotNullParameter(currentItemList, "currentItemList");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C1020630cYc c1020630cYc = c1020630cYcLIZIZ;
                        HandlePartialRefreshHandler handlePartialRefreshHandler = this;
                        String str = c1020630cYc.k;
                        if (str == null) {
                            str = "";
                        }
                        linkedHashMap.put("replace_scene", str);
                        linkedHashMap.put("number_of_replacement_videos", String.valueOf(handlePartialRefreshHandler.getNumberOfReplacementVideos()));
                        linkedHashMap.put("number_of_videos_retained", String.valueOf(handlePartialRefreshHandler.getNumberOfVideosRetained() + c1020630cYc.j));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_hot_replace_unused_videos", linkedHashMap, "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlePartialRefreshHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlePartialRefreshHandler$handle$3", "onSuccess", "(Ljava/util/List;)V", "0");
                    }
                }, c1020630cYcLIZIZ.getItems());
            } else {
                List<Aweme> items2 = data.getItems();
                Intrinsics.checkNotNull(items2);
                List<Aweme> items3 = feedItemList.getItems();
                Intrinsics.checkNotNull(items3);
                Boxing.boxBoolean(items2.addAll(items3));
            }
            logData(data);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    private final void traceReplaceItems(String str, String str2, List<? extends Aweme> list, int i) {
        int size;
        String strJoinToString$default;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", str);
            jSONObject.put("message", str2);
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            jSONObject.put("item_count", size);
            jSONObject.put("item_count_diff", i);
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Aweme) it.next()).getAid());
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            jSONObject.put("cur_item_list", strJoinToString$default);
            TrackerAttributionWrapper.LJ("aweme_replace_trace", "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlePartialRefreshHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlePartialRefreshHandler", "traceReplaceItems", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "0", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.msg.han6", "tra1repite", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private final void replaceItemsWithFilter(List<? extends Aweme> list, int i, Predicate<Aweme> predicate, InterfaceC999670c0o interfaceC999670c0o, List<Aweme> list2) {
        boolean z;
        int i2 = 0;
        try {
            this.numberOfReplacementVideos = 0;
            this.numberOfVideosRetained = 0;
            if (list == null || list.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (interfaceC999670c0o != null) {
                    interfaceC999670c0o.LIZ(null, "empty list");
                    return;
                }
                return;
            }
            Intrinsics.checkNotNull(list2);
            ArrayList<Aweme> arrayList = new ArrayList<>(list2);
            if (arrayList.isEmpty()) {
                if (interfaceC999670c0o != null) {
                    interfaceC999670c0o.LIZ(null, "current item list is empty");
                    return;
                }
                return;
            }
            int size = arrayList.size();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("beginIndex : ");
            sb.append(i);
            sb.append(" , currentItems size : ");
            sb.append(arrayList.size());
            sb.append(' ');
            traceReplaceItems("start_replace", StringBuilderCache.release(sb), arrayList, 0);
            if (i >= 0 && i < arrayList.size()) {
                int size2 = arrayList.size();
                while (i < size2 && i2 < list.size()) {
                    Aweme aweme = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
                    if (predicate.test(aweme)) {
                        arrayList.set(i, list.get(i2));
                        this.numberOfReplacementVideos++;
                        i++;
                        i2++;
                    } else {
                        i++;
                        this.numberOfVideosRetained++;
                    }
                }
                if (i < size) {
                    this.numberOfVideosRetained += size - i;
                }
                list2.clear();
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("currentItems size : ");
                    sb2.append(arrayList.size());
                    sb2.append(" , setting : ");
                    sb2.append(ReplaceDeDuplicateExperiment.LIZ());
                    traceReplaceItems("before_deduplicate", StringBuilderCache.release(sb2), arrayList, arrayList.size() - size);
                    int size3 = arrayList.size();
                    arrayList = deDuplicatedItems(arrayList);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("currentItems size : ");
                    sb3.append(arrayList.size());
                    sb3.append(' ');
                    traceReplaceItems("after_deduplicate", StringBuilderCache.release(sb3), arrayList, arrayList.size() - size3);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.msg.han6", "repitewfil", "java/lang/Throwable", ProfileManager.VERSION);
                }
                list2.addAll(arrayList);
                if (interfaceC999670c0o != null) {
                    interfaceC999670c0o.onSuccess(arrayList);
                    return;
                }
                return;
            }
            if (interfaceC999670c0o != null) {
                interfaceC999670c0o.LIZ(null, "invalid indexes");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.msg.han6", "repitewfil", "java/lang/Exception", ProfileManager.VERSION);
            if (interfaceC999670c0o != null) {
                interfaceC999670c0o.LIZ(e, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            }
        }
    }
}
