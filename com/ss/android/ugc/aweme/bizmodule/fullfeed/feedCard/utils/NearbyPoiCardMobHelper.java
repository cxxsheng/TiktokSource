package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils;

import X.C09E0;
import X.C1002310c54;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyNameValuePair;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPoiCardMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static final class CardRejectedInfo implements Serializable {

        @SerializedName("card_type")
        public final Integer cardType;

        @SerializedName("code")
        public final int code;

        @SerializedName("msg")
        public final String msg;

        public static /* synthetic */ void getCode$annotations() {
        }

        public final CardRejectedInfo copy(int i, Integer num, String str) {
            return new CardRejectedInfo(i, num, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CardRejectedInfo)) {
                return false;
            }
            CardRejectedInfo cardRejectedInfo = (CardRejectedInfo) obj;
            return this.code == cardRejectedInfo.code && Intrinsics.areEqual(this.cardType, cardRejectedInfo.cardType) && Intrinsics.areEqual(this.msg, cardRejectedInfo.msg);
        }

        public int hashCode() {
            int i = this.code * 31;
            Integer num = this.cardType;
            int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.msg;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CardRejectedInfo(code=");
            sb.append(this.code);
            sb.append(", cardType=");
            sb.append(this.cardType);
            sb.append(", msg=");
            sb.append(this.msg);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getCardType() {
            return this.cardType;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMsg() {
            return this.msg;
        }

        public CardRejectedInfo(int i) {
            this(i, null, null);
        }

        public CardRejectedInfo(int i, Integer num) {
            this(i, num, null);
        }

        public CardRejectedInfo(int i, Integer num, String str) {
            this.code = i;
            this.cardType = num;
            this.msg = str;
        }
    }

    @JvmStatic
    public static final void LIZIZ(CardRejectedInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", String.valueOf(info.getCode()));
        Integer cardType = info.getCardType();
        if (cardType != null) {
            linkedHashMap.put("card_type", String.valueOf(cardType.intValue()));
        }
        String msg = info.getMsg();
        if (msg != null) {
            linkedHashMap.put("msg", msg);
        }
        C1002310c54.LIZJ("nearby_reject_life_card", linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(NearbyLifeCardStruct nearbyLifeCardStruct) {
        Integer numValueOf;
        List<NearbyNameValuePair> mutableList;
        String cardJson;
        Object objCreateFailure;
        Object obj = null;
        if (nearbyLifeCardStruct != null) {
            numValueOf = Integer.valueOf(nearbyLifeCardStruct.getCardType());
        } else {
            numValueOf = null;
        }
        int type = NearbyLifeCardType.LIFE_CARD_MULTI_POI_DETAIL.getType();
        if (numValueOf != null && numValueOf.intValue() == type) {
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
                            if (!(obj2 instanceof NearbyMultiPoiDetailCard)) {
                                obj2 = null;
                            }
                            obj = (NearbyMultiPoiDetailCard) obj2;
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
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.ut.nea29", "mcarins", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            obj = (Serializable) objCreateFailure;
                        }
                    }
                } else {
                    i++;
                }
            }
            NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = (NearbyMultiPoiDetailCard) obj;
            if (nearbyMultiPoiDetailCard != null) {
                HashMap map = new HashMap();
                map.put("enter_from", "homepage_fresh");
                StringBuilder sb = StringBuilderCache.get();
                String firstTitle = nearbyMultiPoiDetailCard.getFirstTitle();
                String str = "";
                if (firstTitle == null) {
                    firstTitle = "";
                }
                sb.append(firstTitle);
                String secondTitle = nearbyMultiPoiDetailCard.getSecondTitle();
                if (secondTitle == null) {
                    secondTitle = "";
                }
                sb.append(secondTitle);
                map.put("card_main_title", StringBuilderCache.release(sb));
                String subtitle = nearbyMultiPoiDetailCard.getSubtitle();
                if (subtitle == null) {
                    subtitle = "";
                }
                map.put("card_sub_title", subtitle);
                String poiCardId = nearbyMultiPoiDetailCard.getPoiCardId();
                if (poiCardId == null) {
                    poiCardId = "";
                }
                map.put("poi_card_id", poiCardId);
                String reqId = nearbyLifeCardStruct.getReqId();
                if (reqId != null) {
                    str = reqId;
                }
                map.put("life_card_channel_req_id", str);
                map.put("card_index_in_one_req", String.valueOf(nearbyLifeCardStruct.getInsertIndex()));
                map.put("card_type", numValueOf.toString());
                List<NearbyNameValuePair> reports = nearbyLifeCardStruct.getReports();
                if (reports != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) reports)) != null) {
                    for (NearbyNameValuePair nearbyNameValuePair : mutableList) {
                        String name = nearbyNameValuePair.getName();
                        if (name != null) {
                            map.put(name, nearbyNameValuePair.getValue());
                        }
                    }
                }
                C1002310c54.LIZJ("feed_poi_card_insert", map);
            }
        }
        int type2 = NearbyLifeCardType.LIFE_CARD_POI_DETAIL.getType();
        if (numValueOf != null && numValueOf.intValue() == type2) {
            PoiServiceImpl.LLJJJJLIIL().LLJJIJIIJIL(nearbyLifeCardStruct);
        }
    }
}
