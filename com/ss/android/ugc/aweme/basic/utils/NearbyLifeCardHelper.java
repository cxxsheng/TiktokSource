package com.ss.android.ugc.aweme.basic.utils;

import X.C09E0;
import X.C1003920c7f;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyPoiCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.model.nearby.UiStyleBgAB;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.dcard.DCardLayerType;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.DCardAsyncInsertIntent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.PoiDcardLayer;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS73S0201000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyLifeCardHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static NearbyMultiPoiDetailCard LIZIZ(NearbyLifeCardStruct nearbyLifeCardStruct) {
        String cardJson;
        Object objCreateFailure;
        Object obj = null;
        if (nearbyLifeCardStruct == null) {
            return null;
        }
        NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
        int length = nearbyLifeCardTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
            if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                if (nearbyLifeCardType != NearbyLifeCardType.NOTHING && (cardJson = nearbyLifeCardStruct.getCardJson()) != null && cardJson.length() != 0) {
                    Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (obj2 instanceof NearbyMultiPoiDetailCard) {
                            obj = obj2;
                        }
                        obj = (NearbyMultiPoiDetailCard) obj;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyMultiPoiDetailCard.class);
                            if (objCreateFailure != null) {
                                nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ut.nea35", "gneamulpoidetcard", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj = objCreateFailure;
                        }
                        obj = (Serializable) obj;
                    }
                }
            } else {
                i++;
            }
        }
        return (NearbyMultiPoiDetailCard) obj;
    }

    public static Aweme LIZ(Aweme aweme, NearbyLifeCardStruct nearbyLifeCardStruct, NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard) throws JSONException {
        String lynxUrl;
        SimplePoiInfoStruct simplePoiInfoStruct;
        Aweme aweme2 = new Aweme();
        aweme2.setAid(aweme.getAid());
        aweme2.setAwemeType(140);
        Integer numValueOf = Integer.valueOf(DCardLayerType.LYNX_LAYER.getType());
        List<SimplePoiInfoStruct> simplePoiInfos = nearbyMultiPoiDetailCard.getSimplePoiInfos();
        if (simplePoiInfos == null || (simplePoiInfoStruct = (SimplePoiInfoStruct) CollectionsKt___CollectionsKt.firstOrNull((List) simplePoiInfos)) == null || (lynxUrl = simplePoiInfoStruct.getLynxUrl()) == null) {
            lynxUrl = "";
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new PoiDcardLayer(numValueOf, lynxUrl, null));
        JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(nearbyLifeCardStruct);
        jSONObject.remove("cardDataMap");
        jSONObject.put("card_detail", FormatExtensionKtKt.toJSONObject(nearbyMultiPoiDetailCard));
        jSONObject.put("insert_time", nearbyLifeCardStruct.getCardInsertTime());
        aweme2.poiDcardStruct = new PoiDcardStruct("MultiPoiDetail_dc", listListOf, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, null, null, null);
        Music music = new Music();
        music.setPlayUrl(nearbyLifeCardStruct.getMusicUrl());
        aweme2.setMusic(music);
        aweme2.setNearbyLifeCardStruct(nearbyLifeCardStruct);
        return aweme2;
    }

    public static void LIZJ(FeedItemList itemList, int i, int i2, Aweme newAweme, NearbyLifeCardStruct cardStruct, int i3) {
        boolean z;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(newAweme, "newAweme");
        Intrinsics.checkNotNullParameter(cardStruct, "cardStruct");
        NearbyMultiPoiDetailCard nearbyMultiPoiDetailCardLIZIZ = LIZIZ(cardStruct);
        if (nearbyMultiPoiDetailCardLIZIZ == null) {
            return;
        }
        boolean z2 = false;
        if (nearbyMultiPoiDetailCardLIZIZ.getUiStyleBgAB() == UiStyleBgAB.AB_CARD_LYNX_WITH_NATIVE.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (nearbyMultiPoiDetailCardLIZIZ.getUiStyleBgAB() == UiStyleBgAB.AB_CARD_LYNX_WITHOUT_NATIVE.getValue()) {
            z2 = true;
        }
        String str = "";
        if (z) {
            DCardServiceImpl.LJIJ().LJFF(new DCardAsyncInsertIntent("homepage_fresh", LIZ(newAweme, cardStruct, nearbyMultiPoiDetailCardLIZIZ), i2, newAweme, AFLambdaS381S0000000_23.get$arr$(114), 16));
            Integer numValueOf = Integer.valueOf(i + i3 + 1);
            Map<String, Integer> map = C1003920c7f.LJIILIIL;
            String aid = newAweme.getAid();
            if (aid != null) {
                str = aid;
            }
            map.put(str, numValueOf);
            C1003920c7f.LJIIL++;
            NearbyPoiCardMobHelper.LIZ(cardStruct);
            return;
        }
        if (z2) {
            DCardServiceImpl.LJIJ().LJFF(new DCardAsyncInsertIntent("homepage_fresh", LIZ(newAweme, cardStruct, nearbyMultiPoiDetailCardLIZIZ), i2, (Aweme) null, new ALambdaS73S0201000_23(i3, newAweme, cardStruct, 0), 24));
            return;
        }
        List<Aweme> items = itemList.getItems();
        if (items != null) {
            items.add(i, newAweme);
        }
        Integer numValueOf2 = Integer.valueOf(i + i3 + 1);
        Map<String, Integer> map2 = C1003920c7f.LJIILIIL;
        String aid2 = newAweme.getAid();
        if (aid2 != null) {
            str = aid2;
        }
        map2.put(str, numValueOf2);
        C1003920c7f.LJIIL++;
        NearbyPoiCardMobHelper.LIZ(cardStruct);
    }
}
