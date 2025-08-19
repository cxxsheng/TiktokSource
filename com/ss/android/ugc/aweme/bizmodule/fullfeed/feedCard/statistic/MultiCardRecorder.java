package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic;

import X.AbstractC1004460c8X;
import X.AbstractC1004470c8Y;
import X.C09E0;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedMultiPoiDetailCardConfigExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MultiCardRecorder extends AbstractC1004460c8X<ConsumeRecord> {
    public static final MultiCardRecorder LIZJ = new MultiCardRecorder();

    @Override // X.AbstractC1004460c8X
    public final String LJI() {
        return "key_multi_card_consume_records";
    }

    public static final class ConsumeRecord extends AbstractC1004470c8Y {
        public int clickedMore;
        public String poiCardId = "";
        public Set<String> showedPoiSet = new LinkedHashSet();

        public final int getClickedMore() {
            return this.clickedMore;
        }

        @Override // X.AbstractC1004470c8Y
        public String getId() {
            return this.poiCardId;
        }

        public final String getPoiCardId() {
            return this.poiCardId;
        }

        public final Set<String> getShowedPoiSet() {
            return this.showedPoiSet;
        }

        @Override // X.AbstractC1004470c8Y
        public String format() {
            String strJoin = TextUtils.join("|", this.showedPoiSet);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("3");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(strJoin);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.poiCardId);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(getShowTimeStamp());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(getClickedCard());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(getSkipped());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(getStayTime());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(getDisliked());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(getCollected());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(getClickedCSpu());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.clickedMore);
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
            return strRelease;
        }

        public final void setClickedMore(int i) {
            this.clickedMore = i;
        }

        public final void setPoiCardId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.poiCardId = str;
        }

        public final void setShowedPoiSet(Set<String> set) {
            Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.showedPoiSet = set;
        }
    }

    @Override // X.AbstractC1004460c8X
    public final AbstractC1004470c8Y LJIIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConsumeRecord consumeRecord = new ConsumeRecord();
        consumeRecord.setPoiCardId(id);
        return consumeRecord;
    }

    @Override // X.AbstractC1004460c8X
    public final List<ConsumeRecord> LJIIJJI(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            return (List) GsonUtil.getGson().fromJson(json, new TypeToken<ArrayList<ConsumeRecord>>() { // from class: X.0c8Z
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.sta4.mul30", "paj", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0094  */
    @Override // X.AbstractC1004460c8X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct r9) {
        /*
            r8 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType[] r7 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType.values()
            int r6 = r7.length
            r4 = 0
            r2 = 0
        Lc:
            r5 = 0
            if (r2 >= r6) goto L23
            r3 = r7[r2]
            int r1 = r3.getType()
            int r0 = r9.getCardType()
            if (r1 != r0) goto L21
            r0 = 1
        L1c:
            if (r0 != 0) goto L24
            int r2 = r2 + 1
            goto Lc
        L21:
            r0 = 0
            goto L1c
        L23:
            r3 = r5
        L24:
            if (r3 == 0) goto L94
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType.NOTHING
            if (r3 == r0) goto L94
            java.lang.String r0 = r9.getCardJson()
            if (r0 == 0) goto L36
            int r0 = r0.length()
            if (r0 != 0) goto L37
        L36:
            r4 = 1
        L37:
            if (r4 != 0) goto L94
            java.util.Map r0 = r9.getCardDataMap()
            java.lang.Object r1 = r0.get(r3)
            java.io.Serializable r1 = (java.io.Serializable) r1
            if (r1 == 0) goto L55
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard
            if (r0 != 0) goto L4a
            r1 = r5
        L4a:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard r1 = (com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard) r1
        L4c:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard r1 = (com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard) r1
            if (r1 == 0) goto L54
            java.lang.String r5 = r1.getPoiCardId()
        L54:
            return r5
        L55:
            com.google.gson.Gson r2 = X.C09E0.LIZ()     // Catch: java.lang.Throwable -> L74
            java.lang.String r1 = r9.getCardJson()     // Catch: java.lang.Throwable -> L74
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard> r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard.class
            java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L74
            java.io.Serializable r1 = (java.io.Serializable) r1     // Catch: java.lang.Throwable -> L74
            if (r1 == 0) goto L72
            java.util.Map r0 = r9.getCardDataMap()     // Catch: java.lang.Throwable -> L74
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> L74
        L6e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L74
            goto L87
        L72:
            r1 = r5
            goto L6e
        L74:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bi.fu.fee3.sta4.mul30"
            java.lang.String r0 = "greck"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L87:
            kotlin.Result.m1869exceptionOrNullimpl(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L91
            r1 = r5
        L91:
            java.io.Serializable r1 = (java.io.Serializable) r1
            goto L4c
        L94:
            r1 = r5
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.MultiCardRecorder.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct):java.lang.String");
    }

    @Override // X.AbstractC1004460c8X
    public final boolean LJIIIZ(long j, boolean z) {
        if (j < NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LIZLLL() && !z) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL(int i, NearbyLifeCardStruct data) {
        Object obj;
        List<SimplePoiInfoStruct> simplePoiInfos;
        String poiId;
        String cardJson;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(data, "data");
        ConsumeRecord consumeRecordLJIIL = LJIIL(data);
        if (consumeRecordLJIIL == null) {
            return;
        }
        consumeRecordLJIIL.setShowTimeStamp(System.currentTimeMillis());
        consumeRecordLJIIL.getShowedPoiSet().clear();
        NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
        int length = nearbyLifeCardTypeArrValues.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            obj = null;
            if (i3 >= length) {
                break;
            }
            NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i3];
            if (nearbyLifeCardType.getType() == data.getCardType()) {
                if (nearbyLifeCardType != NearbyLifeCardType.NOTHING && (cardJson = data.getCardJson()) != null && cardJson.length() != 0) {
                    Object obj2 = (Serializable) data.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (obj2 instanceof NearbyMultiPoiDetailCard) {
                            obj = obj2;
                        }
                        obj = (NearbyMultiPoiDetailCard) obj;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(data.getCardJson(), NearbyMultiPoiDetailCard.class);
                            if (objCreateFailure != null) {
                                data.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.sta4.mul30", "os", "java/lang/Throwable", ProfileManager.VERSION);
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
                i3++;
            }
        }
        NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = (NearbyMultiPoiDetailCard) obj;
        if (nearbyMultiPoiDetailCard != null && (simplePoiInfos = nearbyMultiPoiDetailCard.getSimplePoiInfos()) != null) {
            for (Object obj3 : simplePoiInfos) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SimplePoiInfoStruct simplePoiInfoStruct = (SimplePoiInfoStruct) obj3;
                if (i2 < i && simplePoiInfoStruct != null && (poiId = simplePoiInfoStruct.getPoiId()) != null) {
                    consumeRecordLJIIL.getShowedPoiSet().add(poiId);
                }
                i2 = i4;
            }
        }
        LJIILIIL();
    }
}
