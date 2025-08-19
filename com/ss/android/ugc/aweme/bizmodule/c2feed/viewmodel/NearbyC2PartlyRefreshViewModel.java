package com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel;

import X.C021S;
import X.C03WC;
import X.C441401gv;
import X.C976360bPD;
import X.C977720bRP;
import X.C977740bRR;
import X.C977750bRS;
import X.C977820bRZ;
import X.C979050bTY;
import X.C979100bTd;
import X.InterfaceC977860bRd;
import Y.AConsumerS110S0100000_23;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedPartyRefreshParams;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.NearbyHomepageApi;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.PartlyRefreshRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedUpdateInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedUpdateItemStruct;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2PartlyRefreshResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.GrouponDualRoomInfoStruct;
import com.ss.ugc.aweme.GrouponProductInfo;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2PartlyRefreshViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public boolean d;
    public final NearbyHomepageApi a = (NearbyHomepageApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(NearbyHomepageApi.class);
    public final CompositeDisposable b = new CompositeDisposable();
    public final HashMap<Integer, InterfaceC977860bRd> c = new HashMap<>();
    public int e = FeedTab.RECOMMEND.getTabId();
    public final Map<Integer, FeedPartyRefreshParams> f = new LinkedHashMap();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.dispose();
    }

    public final boolean Yk1(Fragment fragment) {
        if (!this.d) {
            return false;
        }
        C979050bTY c979050bTYLIZ = C976360bPD.LIZ(fragment);
        if (c979050bTYLIZ != null) {
            C977750bRS c977750bRS = new C977750bRS();
            c977750bRS.LJIIJJI = new FeedPartyRefreshParams("draw_coupon", 0, null, null, null);
            C977820bRZ c977820bRZYk1 = c979050bTYLIZ.Yk1(new C977740bRR(c977750bRS));
            C979100bTd c979100bTd = c977820bRZYk1.LIZ;
            if (c979100bTd != null) {
                c979100bTd.LIZ(c977820bRZYk1.LIZIZ);
            }
        }
        return true;
    }

    public final void Zk1(final PartlyRefreshRequestParams partlyRefreshRequestParams, final int i) {
        if (partlyRefreshRequestParams != null && i >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" triggerEvent: ");
            sb.append(partlyRefreshRequestParams.getTriggerEvent());
            sb.append(" tabId:");
            sb.append(i);
            CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", StringBuilderCache.release(sb));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C03WC.LIZ(this.a.partlyRefresh(partlyRefreshRequestParams.toFieldMap()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new Function1<NearbyC2PartlyRefreshResponse, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel$feedPartlyRefresh$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(NearbyC2PartlyRefreshResponse nearbyC2PartlyRefreshResponse) throws JSONException {
                    String cardData;
                    String cardData2;
                    NearbyC2DynamicCard dynamicInfo;
                    String priceInfoS;
                    Aweme aweme;
                    GrouponDualRoomInfoStruct grouponDualRoomInfoStruct;
                    GrouponProductInfo productInfo;
                    String priceInfoS2;
                    Aweme awemeInfo;
                    GrouponDualRoomInfoStruct grouponDualRoomInfoStruct2;
                    GrouponProductInfo productInfo2;
                    Aweme awemeInfo2;
                    GrouponDualRoomInfoStruct grouponDualRoomInfoStruct3;
                    GrouponProductInfo productInfo3;
                    FeedUpdateItemStruct feedItemUpdateStruct;
                    NearbyC2PartlyRefreshResponse nearbyC2PartlyRefreshResponse2 = nearbyC2PartlyRefreshResponse;
                    C441401gv.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, partlyRefreshRequestParams.getTriggerEvent(), null, true);
                    NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModel = this;
                    int i2 = i;
                    Intrinsics.checkNotNull(nearbyC2PartlyRefreshResponse2);
                    final InterfaceC977860bRd interfaceC977860bRd = nearbyC2PartlyRefreshViewModel.c.get(Integer.valueOf(i2));
                    if (interfaceC977860bRd == null) {
                        C977720bRP c977720bRP = new C977720bRP();
                        c977720bRP.LIZIZ("result", "0", NearbyMonitorParameterType.METRIC);
                        c977720bRP.LIZIZ(MiPushCommandMessage.KEY_REASON, "provider is null", NearbyMonitorParameterType.METRIC);
                        c977720bRP.report();
                    } else if (interfaceC977860bRd.LJJIJIIJIL()) {
                        interfaceC977860bRd.LJJIII();
                        interfaceC977860bRd.LJIJ(nearbyC2PartlyRefreshResponse2);
                    } else {
                        final List<NearbyC2CardData> listLJIIL = interfaceC977860bRd.LJIIL();
                        HashMap map = new HashMap();
                        List<FeedUpdateInfo> listLJJLIIIJLLLLLLLZ = nearbyC2PartlyRefreshResponse2.LJJLIIIJLLLLLLLZ();
                        if (listLJJLIIIJLLLLLLLZ != null) {
                            for (FeedUpdateInfo feedUpdateInfo : listLJJLIIIJLLLLLLLZ) {
                                String cardId = feedUpdateInfo.getCardId();
                                if (cardId != null && (feedItemUpdateStruct = feedUpdateInfo.getFeedItemUpdateStruct()) != null) {
                                    map.put(cardId, feedItemUpdateStruct);
                                }
                            }
                        }
                        for (NearbyC2CardData nearbyC2CardData : listLJIIL) {
                            if (map.containsKey(nearbyC2CardData.getUniqueId())) {
                                FeedUpdateItemStruct feedUpdateItemStruct = (FeedUpdateItemStruct) map.get(nearbyC2CardData.getUniqueId());
                                if (nearbyC2CardData.getNearbyC2DynamicCard() != null) {
                                    NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
                                    if (nearbyC2DynamicCard != null) {
                                        cardData = nearbyC2DynamicCard.getCardData();
                                    } else {
                                        cardData = null;
                                    }
                                    if (feedUpdateItemStruct != null && (dynamicInfo = feedUpdateItemStruct.getDynamicInfo()) != null) {
                                        cardData2 = dynamicInfo.getCardData();
                                    } else {
                                        cardData2 = null;
                                    }
                                    try {
                                        JSONObject jSONObject = new JSONObject(cardData);
                                        JSONObject jSONObject2 = new JSONObject(cardData2);
                                        if (!jSONObject2.isNull("data")) {
                                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                                            if (jSONObjectOptJSONObject != null) {
                                                C021S.LIZLLL(jSONObjectOptJSONObject, jSONObjectOptJSONObject2, true);
                                            }
                                            jSONObject.put("data", jSONObjectOptJSONObject);
                                        }
                                        NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
                                        if (nearbyC2DynamicCard2 != null) {
                                            nearbyC2DynamicCard2.setCardData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                        }
                                        nearbyC2CardData.setForceUpdate(true);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.vie1.nea88", "hlycarmer", "java/lang/Exception", ProfileManager.VERSION);
                                        CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", e.toString());
                                    }
                                } else {
                                    if (feedUpdateItemStruct != null && (awemeInfo2 = feedUpdateItemStruct.getAwemeInfo()) != null && (grouponDualRoomInfoStruct3 = awemeInfo2.grouponDualRoomInfoStruct) != null && (productInfo3 = grouponDualRoomInfoStruct3.getProductInfo()) != null) {
                                        priceInfoS = productInfo3.getPriceInfoS();
                                    } else {
                                        priceInfoS = null;
                                    }
                                    if (!TextUtils.isEmpty(priceInfoS) && (aweme = nearbyC2CardData.getAweme()) != null && (grouponDualRoomInfoStruct = aweme.grouponDualRoomInfoStruct) != null && (productInfo = grouponDualRoomInfoStruct.getProductInfo()) != null) {
                                        if (feedUpdateItemStruct != null && (awemeInfo = feedUpdateItemStruct.getAwemeInfo()) != null && (grouponDualRoomInfoStruct2 = awemeInfo.grouponDualRoomInfoStruct) != null && (productInfo2 = grouponDualRoomInfoStruct2.getProductInfo()) != null) {
                                            priceInfoS2 = productInfo2.getPriceInfoS();
                                        } else {
                                            priceInfoS2 = null;
                                        }
                                        productInfo.setPriceInfoS(priceInfoS2);
                                    }
                                }
                            }
                        }
                        C977720bRP c977720bRP2 = new C977720bRP();
                        c977720bRP2.LIZIZ("result", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                        ArrayList arrayList = new ArrayList(map.size());
                        Iterator it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Map.Entry) it.next()).getKey());
                        }
                        c977720bRP2.LIZIZ("feed_update_list", arrayList.toString(), NearbyMonitorParameterType.METRIC);
                        c977720bRP2.report();
                        Intrinsics.checkNotNull(AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0bRc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC977860bRd.LJJJIL();
                            }
                        }));
                    }
                    return Unit.INSTANCE;
                }
            }, 29), new AConsumerS110S0100000_23((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel$feedPartlyRefresh$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                    Throwable th2 = th;
                    C441401gv.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, partlyRefreshRequestParams.getTriggerEvent(), th2.getMessage(), false);
                    CrashlyticsWrapper.log(th2.toString());
                    return Unit.INSTANCE;
                }
            }, 29)), this.b);
            return;
        }
        CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", "requestParams is error");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final PartlyRefreshRequestParams al1(FeedPartyRefreshParams feedPartyRefreshParams, int i) {
        String triggerEvent;
        List<String> feedUpdateIdList;
        boolean zLJJIJIIJIL;
        ?? r8;
        String strLJIILJJIL;
        List<String> feedUpdateReqList;
        this.f.remove(Integer.valueOf(i));
        if (feedPartyRefreshParams != null) {
            triggerEvent = feedPartyRefreshParams.getTriggerEvent();
            feedUpdateIdList = feedPartyRefreshParams.getFeedUpdateIdList();
        } else {
            triggerEvent = null;
            feedUpdateIdList = null;
        }
        InterfaceC977860bRd interfaceC977860bRd = this.c.get(Integer.valueOf(i));
        int i2 = 0;
        if (interfaceC977860bRd != null) {
            zLJJIJIIJIL = interfaceC977860bRd.LJJIJIIJIL();
        } else {
            zLJJIJIIJIL = false;
        }
        if (TextUtils.equals(triggerEvent, "draw_coupon")) {
            r8 = 0;
        } else {
            r8 = zLJJIJIIJIL;
        }
        if (feedPartyRefreshParams != null && (feedUpdateReqList = feedPartyRefreshParams.getFeedUpdateReqList()) != null && (!feedUpdateReqList.isEmpty())) {
            List<String> feedUpdateReqList2 = feedPartyRefreshParams.getFeedUpdateReqList();
            StringBuilder sb = new StringBuilder("[");
            if (feedUpdateReqList2 != null) {
                for (Object obj : feedUpdateReqList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb.append(C021S.LJIIIIZZ(obj));
                    if (i2 != feedUpdateReqList2.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    i2 = i3;
                }
            }
            sb.append("]");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new PartlyRefreshRequestParams(triggerEvent, string, Integer.valueOf((int) r8), zLJJIJIIJIL);
        }
        InterfaceC977860bRd interfaceC977860bRd2 = this.c.get(Integer.valueOf(i));
        if (interfaceC977860bRd2 == null || (strLJIILJJIL = interfaceC977860bRd2.LJIILJJIL(feedUpdateIdList)) == null) {
            strLJIILJJIL = "";
        }
        if (strLJIILJJIL.length() == 0) {
            CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", " feedUpdateReqList is null");
            C977720bRP c977720bRP = new C977720bRP();
            c977720bRP.LIZIZ("result", "0", NearbyMonitorParameterType.METRIC);
            c977720bRP.LIZIZ(MiPushCommandMessage.KEY_REASON, "requestList is Null", NearbyMonitorParameterType.METRIC);
            c977720bRP.report();
            return null;
        }
        return new PartlyRefreshRequestParams(triggerEvent, strLJIILJJIL, Integer.valueOf((int) r8), zLJJIJIIJIL);
    }
}
