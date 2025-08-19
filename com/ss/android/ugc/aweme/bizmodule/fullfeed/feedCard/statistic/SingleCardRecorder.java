package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic;

import X.AbstractC1004460c8X;
import X.AbstractC1004470c8Y;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedPoiDetailCardSetting;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SingleCardRecorder extends AbstractC1004460c8X<ConsumeRecord> {
    public static final SingleCardRecorder LIZJ = new SingleCardRecorder();

    @Override // X.AbstractC1004460c8X
    public final String LJI() {
        return "key_single_card_consume_records";
    }

    public static final class ConsumeRecord extends AbstractC1004470c8Y {
        public String poiId = "";

        @Override // X.AbstractC1004470c8Y
        public String getId() {
            return this.poiId;
        }

        public final String getPoiId() {
            return this.poiId;
        }

        @Override // X.AbstractC1004470c8Y
        public String format() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("2");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.poiId);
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
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
            return strRelease;
        }

        public final void setPoiId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.poiId = str;
        }
    }

    @Override // X.AbstractC1004460c8X
    public final AbstractC1004470c8Y LJIIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConsumeRecord consumeRecord = new ConsumeRecord();
        consumeRecord.setPoiId(id);
        return consumeRecord;
    }

    @Override // X.AbstractC1004460c8X, X.InterfaceC1489620ol3
    public final void LIZJ(NearbyLifeCardStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ConsumeRecord consumeRecordLJIIL = LJIIL(data);
        if (consumeRecordLJIIL == null) {
            return;
        }
        consumeRecordLJIIL.setShowTimeStamp(System.currentTimeMillis());
        LJIILIIL();
    }

    @Override // X.AbstractC1004460c8X
    public final List<ConsumeRecord> LJIIJJI(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            return (List) GsonUtil.getGson().fromJson(json, new TypeToken<ArrayList<ConsumeRecord>>() { // from class: X.0c8a
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.sta4.sin17", "paj", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a  */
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
            if (r3 == 0) goto L9a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType.NOTHING
            if (r3 == r0) goto L9a
            java.lang.String r0 = r9.getCardJson()
            if (r0 == 0) goto L36
            int r0 = r0.length()
            if (r0 != 0) goto L37
        L36:
            r4 = 1
        L37:
            if (r4 != 0) goto L9a
            java.util.Map r0 = r9.getCardDataMap()
            java.lang.Object r1 = r0.get(r3)
            java.io.Serializable r1 = (java.io.Serializable) r1
            if (r1 == 0) goto L5b
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData
            if (r0 != 0) goto L4a
            r1 = r5
        L4a:
            com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData r1 = (com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData) r1
        L4c:
            com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData r1 = (com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData) r1
            if (r1 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r0 = r1.getSimplePoiInfo()
            if (r0 == 0) goto L5a
            java.lang.String r5 = r0.getPoiId()
        L5a:
            return r5
        L5b:
            com.google.gson.Gson r2 = X.C09E0.LIZ()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r1 = r9.getCardJson()     // Catch: java.lang.Throwable -> L7a
            java.lang.Class<com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData> r0 = com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData.class
            java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L7a
            java.io.Serializable r1 = (java.io.Serializable) r1     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L78
            java.util.Map r0 = r9.getCardDataMap()     // Catch: java.lang.Throwable -> L7a
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> L7a
        L74:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L7a
            goto L8d
        L78:
            r1 = r5
            goto L74
        L7a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bi.fu.fee3.sta4.sin17"
            java.lang.String r0 = "greck"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L8d:
            kotlin.Result.m1869exceptionOrNullimpl(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L97
            r1 = r5
        L97:
            java.io.Serializable r1 = (java.io.Serializable) r1
            goto L4c
        L9a:
            r1 = r5
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.SingleCardRecorder.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct):java.lang.String");
    }

    @Override // X.AbstractC1004460c8X
    public final boolean LJIIIZ(long j, boolean z) {
        if (j < NearbyFeedPoiDetailCardSetting.LIZ().LIZLLL() && !z) {
            return true;
        }
        return false;
    }
}
