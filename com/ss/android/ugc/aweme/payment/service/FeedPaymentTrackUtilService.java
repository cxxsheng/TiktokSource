package com.ss.android.ugc.aweme.payment.service;

import X.C1693080u3D;
import X.C1694940u6D;
import X.C1695330u6q;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType;
import com.ss.android.ugc.aweme.payment.trackevent.CeSaleType;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedPaymentTrackUtilService implements IFeedPaymentTrackUtilService {
    public static volatile FeedPaymentTrackUtilService LIZ;

    public static FeedPaymentTrackUtilService LJJIIJZLJL() {
        if (LIZ == null) {
            synchronized (FeedPaymentTrackUtilService.class) {
                if (LIZ == null) {
                    LIZ = new FeedPaymentTrackUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LIZLLL(String str) {
        return FeedPaymentTrackUtil.Companion.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJ(Aweme aweme) {
        return FeedPaymentTrackUtil.Companion.LJIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJII(String str) {
        return FeedPaymentTrackUtil.Companion.LJIIJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final CampaignAdExtra LJIIJJI(String str) {
        return FeedPaymentTrackUtil.Companion.LJIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIIL(Aweme aweme) {
        return FeedPaymentTrackUtil.Companion.LJIIZILJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIILL(Aweme aweme) {
        return FeedPaymentTrackUtil.Companion.LJIILL(aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIILLIIL(Aweme aweme) {
        return FeedPaymentTrackUtil.Companion.LJIILLIIL(aweme, false);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIJI(FeedParam feedParam) {
        return FeedPaymentTrackUtil.Companion.LIZ(feedParam);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJJIII(Aweme aweme) {
        return FeedPaymentTrackUtil.Companion.LJIILLIIL(aweme, true);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIJ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return FeedPaymentTrackUtil.Companion.LJIIJ(feedParam);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJJII(C1695330u6q c1695330u6q) {
        String str;
        if (c1695330u6q == null || (str = c1695330u6q.LJ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final CampaignAdExtra LIZIZ(FeedParam feedParam) {
        if (feedParam == null) {
            return null;
        }
        return FeedPaymentTrackUtil.Companion.LJIIL(feedParam.getLogExtra().get("log_extra"));
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJJI(Object obj) {
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ = null;
        if ((obj instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) obj) != null) {
            feedParamLJJ = videoItemParams.LJJ();
        }
        return FeedPaymentTrackUtil.Companion.LIZ(feedParamLJJ);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIJJLI(String str) {
        HashMap map = new HashMap();
        if (str != null && str.length() > 0) {
            AhaUtil.Companion.getClass();
            JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(str);
            if (jSONObjectString2JSONObject != null) {
                FeedPaymentTrackUtil.Companion.LJIJJLI("ad_id", "playlet_origin_ad_id", jSONObjectString2JSONObject, map);
                FeedPaymentTrackUtil.Companion.LJIJJLI("req_id", "native_playlet_trigger_reqid", jSONObjectString2JSONObject, map);
                FeedPaymentTrackUtil.Companion.LJIJJLI("creative_id", "native_playlet_trigger_cid", jSONObjectString2JSONObject, map);
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(com.ss.ugc.aweme.SeriesStructV2 r12) {
        /*
            r11 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1 = 1
            if (r12 == 0) goto L4a
            boolean r0 = X.C1694940u6D.LJIIIIZZ(r12)
            if (r0 != r1) goto L19
            com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType.IAP
            java.lang.String r0 = r0.getValue()
            r2.add(r0)
            if (r12 == 0) goto L4a
        L19:
            boolean r0 = X.C1694940u6D.LJFF(r12)
            if (r0 != r1) goto L2a
            com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType.IAA
            java.lang.String r0 = r0.getValue()
            r2.add(r0)
            if (r12 == 0) goto L4a
        L2a:
            boolean r0 = X.C1694940u6D.LJIIJ(r12)
            if (r0 != r1) goto L3b
            com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType.SERIES_VIP
            java.lang.String r0 = r0.getValue()
            r2.add(r0)
            if (r12 == 0) goto L4a
        L3b:
            boolean r0 = X.C1694940u6D.LJIIIZ(r12)
            if (r0 != r1) goto L4a
            com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType.PLAY_AHEAD
            java.lang.String r0 = r0.getValue()
            r2.add(r0)
        L4a:
            int r0 = r2.size()
            if (r0 != 0) goto L59
            com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType.FREE
            java.lang.String r0 = r0.getValue()
            r2.add(r0)
        L59:
            java.lang.String r3 = "_"
            r4 = 0
            r6 = 0
            r9 = 62
            r5 = r4
            r7 = r4
            r8 = r4
            r10 = r4
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.FeedPaymentTrackUtilService.LIZ(com.ss.ugc.aweme.SeriesStructV2):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final HashMap<String, String> LJFF(String queryParam) {
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        HashMap<String, String> map = new HashMap<>();
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) queryParam, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 1) {
                map.put(listSplit$default.get(0), listSplit$default.get(1));
            }
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final HashMap<String, String> LJI(String queryParam) {
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        try {
            return (HashMap) new Gson().fromJson(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.trim(queryParam, '\"'), "\\\"", "\"", false, 4, (Object) null), new TypeToken<HashMap<String, String>>() { // from class: X.08B1
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.tra9.fee31", "pacuspfj", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("parseCustomParamsFromJson ", "parse error customparams");
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIIIZ(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (!C1693080u3D.LJIIZILJ(aweme) && !C1693080u3D.LJIILLIIL(aweme)) {
            if (C1693080u3D.LJIIJJI(aweme)) {
                ArrayList arrayList = new ArrayList();
                if (C1693080u3D.LIZLLL(aweme)) {
                    arrayList.add(CeSaleType.IAP.getValue());
                }
                if (C1693080u3D.LJIIJ(aweme)) {
                    arrayList.add(CeSaleType.IAA.getValue());
                }
                if (arrayList.size() == 0) {
                    arrayList.add(CeSaleType.FREE.getValue());
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null);
            }
            if (C1693080u3D.LIZLLL(aweme)) {
                return CeSaleType.IAP.getValue();
            }
            return "null";
        }
        ArrayList arrayList2 = new ArrayList();
        if (C1693080u3D.LIZLLL(aweme)) {
            arrayList2.add(CeSaleType.IAP.getValue());
        }
        if (aweme.adChargeConfig != null) {
            arrayList2.add(CeSaleType.IAA.getValue());
        }
        if (C1693080u3D.LJIILL(aweme)) {
            arrayList2.add(CeSaleType.SERIES_VIP.getValue());
        }
        if (C1693080u3D.LJIILJJIL(aweme)) {
            arrayList2.add(CeSaleType.PLAY_AHEAD.getValue());
        }
        if (arrayList2.size() == 0) {
            arrayList2.add(CeSaleType.FREE.getValue());
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "_", null, null, 0, null, null, 62, null);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJJIIJ(Aweme aweme) {
        MixChargeStruct mixChargeStruct;
        if (aweme != null) {
            if (C1693080u3D.LJIIZILJ(aweme)) {
                ArrayList arrayList = new ArrayList();
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && C1694940u6D.LJIIIIZZ(seriesStructV2)) {
                    arrayList.add(CeContentSaleType.IAP.getValue());
                }
                SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
                if (seriesStructV22 != null && C1694940u6D.LJFF(seriesStructV22)) {
                    arrayList.add(CeContentSaleType.IAA.getValue());
                }
                SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
                if (seriesStructV23 != null && C1694940u6D.LJIIJ(seriesStructV23)) {
                    arrayList.add(CeContentSaleType.SERIES_VIP.getValue());
                }
                SeriesStructV2 seriesStructV24 = aweme.seriesInfo;
                if (seriesStructV24 != null && C1694940u6D.LJIIIZ(seriesStructV24)) {
                    arrayList.add(CeContentSaleType.PLAY_AHEAD.getValue());
                }
                if (arrayList.size() == 0) {
                    arrayList.add(CeContentSaleType.FREE.getValue());
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null);
            }
            if (C1693080u3D.LJIILLIIL(aweme)) {
                ArrayList arrayList2 = new ArrayList();
                MixStruct mixInfo = aweme.getMixInfo();
                if (mixInfo != null && mixInfo.isIaa == 1) {
                    arrayList2.add(CeContentSaleType.IAA.getValue());
                }
                MixStruct mixInfo2 = aweme.getMixInfo();
                if (mixInfo2 != null && (mixChargeStruct = mixInfo2.chargeInfo) != null && mixChargeStruct.chargeType != 0) {
                    arrayList2.add(CeContentSaleType.IAP.getValue());
                }
                if (arrayList2.size() == 0) {
                    arrayList2.add(CeContentSaleType.FREE.getValue());
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "_", null, null, 0, null, null, 62, null);
            }
            if (C1693080u3D.LJIIJJI(aweme)) {
                ArrayList arrayList3 = new ArrayList();
                if (C1693080u3D.LJIIJ(aweme)) {
                    arrayList3.add(CeContentSaleType.IAA.getValue());
                }
                if (C1693080u3D.LIZLLL(aweme)) {
                    arrayList3.add(CeContentSaleType.IAP.getValue());
                }
                if (arrayList3.size() == 0) {
                    arrayList3.add(CeContentSaleType.FREE.getValue());
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList3, "_", null, null, 0, null, null, 62, null);
            }
            return "null";
        }
        return "null";
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJJIFFI(FeedParam feedParam, String str) {
        return FeedPaymentTrackUtil.Companion.LIZJ(feedParam, str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIIIIZZ(FeedParam feedParam, String str) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return FeedPaymentTrackUtil.Companion.LJIILIIL(feedParam, str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final void LJIIZILJ(Aweme aweme, HashMap<String, String> targetMap) {
        Intrinsics.checkNotNullParameter(targetMap, "targetMap");
        FeedPaymentTrackUtil.Companion.LJIIIIZZ(aweme, targetMap);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final void LJIL(Aweme aweme, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FeedPaymentTrackUtil.Companion.LJIIIZ(aweme, params);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5) {
        /*
            r3 = this;
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if (r4 == 0) goto L70
            boolean r0 = X.C1693090u3E.LJIIL(r4)
            if (r0 == 0) goto L32
            if (r5 == 0) goto L17
            java.lang.String r0 = "playlet"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L32
        L17:
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.IAP2IAA
            java.lang.String r1 = r0.getValue()
        L1d:
            java.lang.String r0 = "ce_sale_type"
            r2.put(r0, r1)
            r1 = 0
            java.util.Map r0 = com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LJIILL(r4, r1)
            r2.putAll(r0)
            java.util.Map r0 = X.C1692950u30.LIZ(r4, r1)
            r2.putAll(r0)
            return r2
        L32:
            boolean r0 = X.C1693080u3D.LIZLLL(r4)
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils r0 = com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils.INSTANCE
            boolean r0 = r0.isPaymentDisable(r4)
            if (r0 != 0) goto L47
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.IAP
            java.lang.String r1 = r0.getValue()
            goto L1d
        L47:
            boolean r0 = X.C1692470u2E.LJ(r4)
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.IAA
            java.lang.String r1 = r0.getValue()
            goto L1d
        L54:
            r1 = 1
            if (r4 == 0) goto L70
            boolean r0 = r4.isSeriesAweme()
            if (r0 == r1) goto L69
            boolean r0 = r4.isMixAweme()
            if (r0 == r1) goto L69
            boolean r0 = r4.isCopyRightLongVideo()
            if (r0 != r1) goto L70
        L69:
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.FREE
            java.lang.String r1 = r0.getValue()
            goto L1d
        L70:
            java.lang.String r1 = ""
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.FeedPaymentTrackUtilService.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.util.Map");
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJJ(String str, String str2, String str3) {
        return FeedPaymentTrackUtil.Companion.LIZLLL(str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final HashMap LJIILIIL(Aweme aweme, FeedParam feedParam, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return FeedPaymentTrackUtil.Companion.LJJ(aweme, feedParam, z);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final void LJIILJJIL(FeedParam feedParam, HashMap<String, String> targetMap, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(targetMap, "targetMap");
        FeedPaymentTrackUtil.Companion.LJI(feedParam, targetMap, aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIJJ(Context context, String str, String str2, Aweme aweme, Object obj, TicketEntrance ticketEntrance, String str3) {
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        return FeedPaymentTrackUtil.Companion.LJIILJJIL(context, str, str2, aweme, obj, ticketEntrance, str3);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final JSONObject LIZJ(Boolean bool, String str, String str2, String str3, String enterType, Long l, Long l2, boolean z, String str4, String str5) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        return FeedPaymentTrackUtil.Companion.LJ(bool, str, str2, str3, enterType, l, l2, z, str4, str5);
    }
}
