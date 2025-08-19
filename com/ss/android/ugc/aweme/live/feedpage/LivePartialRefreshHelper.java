package com.ss.android.ugc.aweme.live.feedpage;

import X.C01AT;
import X.C0G0D;
import X.C1293420jeb;
import X.InterfaceC1659530tB6;
import Y.AConsumerS100S0100000_13;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.api.LivePartialRefreshApi;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class LivePartialRefreshHelper {
    public Disposable LIZ;

    public static void LIZ(Map map) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LivePartialRefreshHelper$reportLog$1(map, null), 3, null);
    }

    public final void LIZIZ(final InterfaceC1659530tB6 feedContext, final HashSet<String> consumedLiveSet) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(consumedLiveSet, "consumedLiveSet");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && !iHostBusiness.isEnablePersonalRecommend()) {
            return;
        }
        final List<Aweme> listV3 = feedContext.feedDataContext().v3();
        if (C01AT.LIZ > 0 && listV3 != null && !listV3.isEmpty()) {
            int currentPosition = feedContext.feedDataContext().getCurrentPosition();
            int i = currentPosition + 1;
            int size = listV3.size();
            while (true) {
                int i2 = currentPosition;
                currentPosition = i;
                if (i < size) {
                    Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i);
                    if (aweme != null && aweme.isLive() && !CollectionsKt___CollectionsKt.contains(consumedLiveSet, aweme.getAid())) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = i2;
                    break;
                }
            }
            if (i >= listV3.size()) {
                return;
            }
            final ArrayList arrayList = new ArrayList();
            int size2 = listV3.size();
            for (int i3 = i; i3 < size2; i3++) {
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i3);
                if (aweme2 != null && aweme2.isLive() && !aweme2.isAd()) {
                    String aid = aweme2.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    arrayList.add(aid);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            final String str = "hot_update";
            final int i4 = i;
            this.LIZ = C1293420jeb.LIZIZ(null, CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), 0, "hot_update", null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<FeedItemList, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LivePartialRefreshHelper$sendLivePartialRefreshRequest$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(FeedItemList feedItemList) throws JSONException {
                    List<Aweme> items;
                    int i5;
                    int i6;
                    int i7;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL;
                    LiveStateManagerV2 liveStateManagerV2LLLIILIL;
                    FeedItemList feedItemList2 = feedItemList;
                    List<Aweme> listV32 = feedContext.feedDataContext().v3();
                    if (feedItemList2 != null && (items = feedItemList2.getItems()) != null && !items.isEmpty() && listV32 != null && !listV32.isEmpty()) {
                        LivePartialRefreshApi livePartialRefreshApi = C1293420jeb.LIZ;
                        C1293420jeb.LIZLLL(feedItemList2);
                        List listLIZIZ = C0G0D.LIZIZ(feedItemList2.getItems());
                        feedItemList2.size();
                        int currentPosition2 = feedContext.feedDataContext().getCurrentPosition();
                        int i8 = currentPosition2 + 1;
                        int size3 = listV3.size();
                        while (true) {
                            if (i8 < size3) {
                                Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i8);
                                if (aweme3 != null && aweme3.isLive() && !CollectionsKt___CollectionsKt.contains(consumedLiveSet, aweme3.getAid())) {
                                    break;
                                }
                                currentPosition2 = i8;
                                i8++;
                            } else {
                                i8 = currentPosition2;
                                break;
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it = listLIZIZ.iterator();
                        while (it.hasNext()) {
                            Aweme aweme4 = (Aweme) it.next();
                            if (CollectionsKt___CollectionsKt.contains(consumedLiveSet, aweme4.getAid())) {
                                it.remove();
                            } else {
                                String aid2 = aweme4.getAid();
                                if (aid2 == null) {
                                    aid2 = "";
                                }
                                arrayList4.add(aid2);
                            }
                        }
                        int size4 = listLIZIZ.size();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        if (i8 == i4) {
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int size5 = listV32.size();
                            for (int i9 = i8; i9 < size5; i9++) {
                                Aweme aweme5 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV32, i9);
                                if (aweme5 != null && aweme5.isLive() && !aweme5.isAd()) {
                                    arrayList9.add(new Pair(Integer.valueOf(i9), aweme5));
                                    arrayList10.add(aweme5);
                                }
                            }
                            if (size4 < arrayList10.size()) {
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList10);
                                Iterator it2 = mutableList.iterator();
                                while (it2.hasNext()) {
                                    if (CollectionsKt___CollectionsKt.contains(arrayList4, ((Aweme) it2.next()).getAid())) {
                                        it2.remove();
                                    }
                                }
                                listLIZIZ.addAll(mutableList);
                            }
                            int size6 = listLIZIZ.size();
                            int size7 = arrayList9.size();
                            int i10 = 0;
                            i5 = 0;
                            for (int i11 = 0; i11 < size7; i11++) {
                                i10++;
                                if (i11 >= size6) {
                                    break;
                                }
                                Aweme aweme6 = (Aweme) listLIZIZ.get(i11);
                                if (aweme6.isLive() && listV32.get(((Number) ((Pair) arrayList9.get(i11)).getFirst()).intValue()).isLive() && !Intrinsics.areEqual(listV32.get(((Number) ((Pair) arrayList9.get(i11)).getFirst()).intValue()).getAid(), aweme6.getAid())) {
                                    String aid3 = listV32.get(((Number) ((Pair) arrayList9.get(i11)).getFirst()).intValue()).getAid();
                                    if (aid3 == null) {
                                        aid3 = "";
                                    }
                                    String requestId = listV32.get(((Number) ((Pair) arrayList9.get(i11)).getFirst()).intValue()).getRequestId();
                                    if (requestId == null) {
                                        requestId = "";
                                    }
                                    String aid4 = aweme6.getAid();
                                    if (aid4 == null) {
                                        aid4 = "";
                                    }
                                    String requestId2 = aweme6.getRequestId();
                                    if (requestId2 == null) {
                                        requestId2 = "";
                                    }
                                    LivePartialRefreshApi livePartialRefreshApi2 = C1293420jeb.LIZ;
                                    C1293420jeb.LIZ(aweme6, listV32.get(((Number) ((Pair) arrayList9.get(i11)).getFirst()).intValue()), str);
                                    IFeedDataContext iFeedDataContextFeedDataContext = feedContext.feedDataContext();
                                    Intrinsics.checkNotNull(aweme6);
                                    ReplaceResult replaceResultLJIILJJIL = iFeedDataContextFeedDataContext.LJIILJJIL("live", aweme6, ((Number) ((Pair) arrayList9.get(i11)).getFirst()).intValue());
                                    if (replaceResultLJIILJJIL != null && replaceResultLJIILJJIL.LIZ == 0) {
                                        i5++;
                                        arrayList5.add(aid3);
                                        arrayList7.add(requestId);
                                        arrayList6.add(aid4);
                                        arrayList8.add(requestId2);
                                        String aid5 = ((Aweme) ((Pair) arrayList9.get(i11)).getSecond()).getAid();
                                        if (aid5 == null) {
                                            aid5 = "";
                                        }
                                        arrayList2.add(aid5);
                                        String aid6 = aweme6.getAid();
                                        if (aid6 == null) {
                                            aid6 = "";
                                        }
                                        arrayList3.add(aid6);
                                    } else {
                                        String aid7 = aweme6.getAid();
                                        if (aid7 == null) {
                                            aid7 = "";
                                        }
                                        arrayList2.add(aid7);
                                        String aid8 = ((Aweme) ((Pair) arrayList9.get(i11)).getSecond()).getAid();
                                        if (aid8 == null) {
                                            aid8 = "";
                                        }
                                        arrayList3.add(aid8);
                                    }
                                } else {
                                    String aid9 = aweme6.getAid();
                                    if (aid9 == null) {
                                        aid9 = "";
                                    }
                                    arrayList2.add(aid9);
                                    String aid10 = ((Aweme) ((Pair) arrayList9.get(i11)).getSecond()).getAid();
                                    if (aid10 == null) {
                                        aid10 = "";
                                    }
                                    arrayList3.add(aid10);
                                }
                            }
                            if (i10 < size6) {
                                while (i10 < size6) {
                                    String aid11 = ((Aweme) listLIZIZ.get(i10)).getAid();
                                    if (aid11 == null) {
                                        aid11 = "";
                                    }
                                    arrayList2.add(aid11);
                                    i10++;
                                }
                            }
                        } else {
                            Iterator it3 = listLIZIZ.iterator();
                            while (it3.hasNext()) {
                                String aid12 = ((Aweme) it3.next()).getAid();
                                if (aid12 == null) {
                                    aid12 = "";
                                }
                                arrayList2.add(aid12);
                            }
                            Iterator<T> it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(it4.next());
                            }
                            i5 = 0;
                        }
                        Set setSubtract = CollectionsKt___CollectionsKt.subtract(arrayList2, arrayList3);
                        if ((!setSubtract.isEmpty()) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (liveStateManagerV2LLLIILIL = iLiveOuterServiceLLLLLLIL.LLLIILIL()) != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("channel_id", 0);
                            jSONObject.put("req_from", "aweme_video_feed");
                            jSONObject.put("gen_time", feedItemList2.getExtra().LIZJ() / 1000);
                            liveStateManagerV2LLLIILIL.LJIIL(CollectionsKt___CollectionsKt.joinToString$default(setSubtract, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                        if (i5 > 0) {
                            i6 = -1;
                        } else if (i8 != i4) {
                            i6 = 1;
                        } else {
                            i6 = 2;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("exempt_impression_count", arrayList.size());
                        eventMapBuilderNewBuilder.appendParam("return_count", arrayList4.size());
                        eventMapBuilderNewBuilder.appendParam("replace_count", i5);
                        if (i5 > 0) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        eventMapBuilderNewBuilder.appendParam("replace_success", i7);
                        eventMapBuilderNewBuilder.appendParam("refresh_fail_reason", i6);
                        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "hot_refresh_interval");
                        eventMapBuilderNewBuilder.appendParam("room_ids_before", CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        eventMapBuilderNewBuilder.appendParam("request_ids_before", CollectionsKt___CollectionsKt.joinToString$default(arrayList7, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        eventMapBuilderNewBuilder.appendParam("room_ids_after", CollectionsKt___CollectionsKt.joinToString$default(arrayList6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        eventMapBuilderNewBuilder.appendParam("request_ids_after", CollectionsKt___CollectionsKt.joinToString$default(arrayList8, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        LivePartialRefreshHelper livePartialRefreshHelper = this;
                        Intrinsics.checkNotNull(mapBuilder);
                        livePartialRefreshHelper.getClass();
                        LivePartialRefreshHelper.LIZ(mapBuilder);
                    } else {
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("exempt_impression_count", arrayList.size());
                        eventMapBuilderNewBuilder2.appendParam("return_count", 0);
                        eventMapBuilderNewBuilder2.appendParam("replace_count", 0);
                        eventMapBuilderNewBuilder2.appendParam("replace_success", 0);
                        eventMapBuilderNewBuilder2.appendParam("refresh_fail_reason", 3);
                        eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, "hot_refresh_interval");
                        eventMapBuilderNewBuilder2.appendParam("room_ids_before", "");
                        eventMapBuilderNewBuilder2.appendParam("request_ids_before", "");
                        eventMapBuilderNewBuilder2.appendParam("room_ids_after", "");
                        eventMapBuilderNewBuilder2.appendParam("request_ids_after", "");
                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                        LivePartialRefreshHelper livePartialRefreshHelper2 = this;
                        Intrinsics.checkNotNull(mapBuilder2);
                        livePartialRefreshHelper2.getClass();
                        LivePartialRefreshHelper.LIZ(mapBuilder2);
                    }
                    return Unit.INSTANCE;
                }
            }, 85), new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13((List) arrayList, (List<String>) this, (LivePartialRefreshHelper) 113), 85));
        }
    }
}
