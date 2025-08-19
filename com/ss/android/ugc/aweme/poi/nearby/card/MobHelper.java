package com.ss.android.ugc.aweme.poi.nearby.card;

import X.C041T;
import X.C09E0;
import X.C1004110c7y;
import X.C20745815zx;
import X.C20745915zy;
import X.C207613165w;
import X.C2401111IsM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyNameValuePair;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.struct.PicCategory;
import com.ss.android.ugc.aweme.feed.struct.PoiCardType;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MobHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(824));

    public static List LIZJ(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        if (C041T.LIZ(str) && (str2 = (String) ((HashMap) LIZ.getValue()).get(str)) != null) {
            int[] iArrLJIIJ = C2401111IsM.LIZIZ.LLLLLILLIL().LJIIJ(str, str2);
            if (iArrLJIIJ.length >= 3) {
                arrayList.add(new NearbyNameValuePair("first_head_image_show", String.valueOf(iArrLJIIJ[0])));
                arrayList.add(new NearbyNameValuePair("head_images_show_num", String.valueOf(iArrLJIIJ[1])));
                arrayList.add(new NearbyNameValuePair("head_images_not_show_num", String.valueOf(iArrLJIIJ[2])));
                arrayList.add(new NearbyNameValuePair("card_type", String.valueOf(NearbyLifeCardType.LIFE_CARD_POI_DETAIL.getType())));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct r8) {
        /*
            r7 = 0
            if (r8 == 0) goto L57
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType[] r6 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType.values()
            int r5 = r6.length
            r4 = 0
            r2 = 0
        La:
            if (r2 >= r5) goto L20
            r3 = r6[r2]
            int r1 = r3.getType()
            int r0 = r8.getCardType()
            if (r1 != r0) goto L1e
            r0 = 1
        L19:
            if (r0 != 0) goto L21
            int r2 = r2 + 1
            goto La
        L1e:
            r0 = 0
            goto L19
        L20:
            r3 = r7
        L21:
            if (r3 == 0) goto L97
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType.NOTHING
            if (r3 == r0) goto L97
            java.lang.String r0 = r8.getCardJson()
            if (r0 == 0) goto L33
            int r0 = r0.length()
            if (r0 != 0) goto L34
        L33:
            r4 = 1
        L34:
            if (r4 != 0) goto L97
            java.util.Map r0 = r8.getCardDataMap()
            java.lang.Object r1 = r0.get(r3)
            java.io.Serializable r1 = (java.io.Serializable) r1
            if (r1 == 0) goto L58
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData
            if (r0 != 0) goto L47
            r1 = r7
        L47:
            com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData r1 = (com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData) r1
        L49:
            com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData r1 = (com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData) r1
            if (r1 == 0) goto L57
            com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r0 = r1.getSimplePoiInfo()
            if (r0 == 0) goto L57
            java.lang.String r7 = r0.getSortId()
        L57:
            return r7
        L58:
            com.google.gson.Gson r2 = X.C09E0.LIZ()     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = r8.getCardJson()     // Catch: java.lang.Throwable -> L77
            java.lang.Class<com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData> r0 = com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData.class
            java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L77
            java.io.Serializable r1 = (java.io.Serializable) r1     // Catch: java.lang.Throwable -> L77
            if (r1 == 0) goto L75
            java.util.Map r0 = r8.getCardDataMap()     // Catch: java.lang.Throwable -> L77
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> L77
        L71:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L77
            goto L8a
        L75:
            r1 = r7
            goto L71
        L77:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.nea.car.MobHelper"
            java.lang.String r2 = "getSortId"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L8a:
            kotlin.Result.m1869exceptionOrNullimpl(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L94
            r1 = r7
        L94:
            java.io.Serializable r1 = (java.io.Serializable) r1
            goto L49
        L97:
            r1 = r7
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.MobHelper.LIZLLL(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(NearbyLifeCardStruct nearbyLifeCardStruct) {
        String cityCode;
        Object obj;
        String poiId;
        String poiBackendType;
        String cardJson;
        Object objCreateFailure;
        if (nearbyLifeCardStruct != null) {
            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
            int length = nearbyLifeCardTypeArrValues.length;
            int i = 0;
            while (true) {
                cityCode = null;
                if (i >= length) {
                    break;
                }
                NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
                if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                    if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = nearbyLifeCardStruct.getCardJson()) == null || cardJson.length() == 0) {
                        break;
                    }
                    Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (!(obj2 instanceof NearbyPoiDetailCardData)) {
                            obj2 = null;
                        }
                        obj = (NearbyPoiDetailCardData) obj2;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyPoiDetailCardData.class);
                            if (objCreateFailure != null) {
                                nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.MobHelper", "mobCancelFavourite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        obj = (Serializable) objCreateFailure;
                    }
                } else {
                    i++;
                }
            }
            obj = null;
            NearbyPoiDetailCardData nearbyPoiDetailCardData = (NearbyPoiDetailCardData) obj;
            if (nearbyPoiDetailCardData != null) {
                C20745815zx c20745815zx = new C20745815zx();
                c20745815zx.LIZLLL = "homepage_fresh";
                SimplePoiInfoStruct simplePoiInfo = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo != null) {
                    poiId = simplePoiInfo.getPoiId();
                } else {
                    poiId = null;
                }
                c20745815zx.LJI = poiId;
                SimplePoiInfoStruct simplePoiInfo2 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo2 != null) {
                    poiBackendType = simplePoiInfo2.getPoiBackendType();
                } else {
                    poiBackendType = null;
                }
                c20745815zx.LJJIIZ = poiBackendType;
                SimplePoiInfoStruct simplePoiInfo3 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo3 != null) {
                    cityCode = simplePoiInfo3.getCityCode();
                }
                c20745815zx.LJJIJ = cityCode;
                c20745815zx.LJIILL = "click_poi_card_btn";
                c20745815zx.LJJJJI = "poi_card";
                PoiMobUtils.LJJIFFI(new C20745915zy(c20745815zx));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII(NearbyLifeCardStruct nearbyLifeCardStruct) {
        String cityCode;
        Object obj;
        String poiId;
        String poiBackendType;
        String cardJson;
        Object objCreateFailure;
        if (nearbyLifeCardStruct != null) {
            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
            int length = nearbyLifeCardTypeArrValues.length;
            int i = 0;
            while (true) {
                cityCode = null;
                if (i >= length) {
                    break;
                }
                NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
                if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                    if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = nearbyLifeCardStruct.getCardJson()) == null || cardJson.length() == 0) {
                        break;
                    }
                    Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (!(obj2 instanceof NearbyPoiDetailCardData)) {
                            obj2 = null;
                        }
                        obj = (NearbyPoiDetailCardData) obj2;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyPoiDetailCardData.class);
                            if (objCreateFailure != null) {
                                nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.MobHelper", "mobClickFavouriteHint", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        obj = (Serializable) objCreateFailure;
                    }
                } else {
                    i++;
                }
            }
            obj = null;
            NearbyPoiDetailCardData nearbyPoiDetailCardData = (NearbyPoiDetailCardData) obj;
            if (nearbyPoiDetailCardData != null) {
                C20745815zx c20745815zx = new C20745815zx();
                c20745815zx.LIZLLL = "homepage_fresh";
                SimplePoiInfoStruct simplePoiInfo = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo != null) {
                    poiId = simplePoiInfo.getPoiId();
                } else {
                    poiId = null;
                }
                c20745815zx.LJI = poiId;
                SimplePoiInfoStruct simplePoiInfo2 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo2 != null) {
                    poiBackendType = simplePoiInfo2.getPoiBackendType();
                } else {
                    poiBackendType = null;
                }
                c20745815zx.LJJIIZ = poiBackendType;
                SimplePoiInfoStruct simplePoiInfo3 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo3 != null) {
                    cityCode = simplePoiInfo3.getCityCode();
                }
                c20745815zx.LJJIJ = cityCode;
                c20745815zx.LJIILL = "poi_card";
                c20745815zx.LJJJJZ = LIZLLL(nearbyLifeCardStruct);
                c20745815zx.LJJJJLL = nearbyLifeCardStruct.getReqId();
                C20745915zy c20745915zy = new C20745915zy(c20745815zx);
                PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c20745915zy.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("poi_id", c20745915zy.LJI);
                eventMapBuilderNewBuilder.appendParam("enter_method", c20745915zy.LJIIJJI);
                eventMapBuilderNewBuilder.appendParam("sort_id", c20745915zy.LJJJJZI);
                eventMapBuilderNewBuilder.appendParam("life_card_channel_req_id", c20745915zy.LJJJJZ);
                C207613165w.LIZJ(c20745915zy, "click_favourite_hint", eventMapBuilderNewBuilder);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(NearbyLifeCardStruct nearbyLifeCardStruct) {
        String cityCode;
        Object obj;
        String poiId;
        String poiBackendType;
        String cardJson;
        Object objCreateFailure;
        if (nearbyLifeCardStruct != null) {
            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
            int length = nearbyLifeCardTypeArrValues.length;
            int i = 0;
            while (true) {
                cityCode = null;
                if (i >= length) {
                    break;
                }
                NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
                if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                    if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = nearbyLifeCardStruct.getCardJson()) == null || cardJson.length() == 0) {
                        break;
                    }
                    Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (!(obj2 instanceof NearbyPoiDetailCardData)) {
                            obj2 = null;
                        }
                        obj = (NearbyPoiDetailCardData) obj2;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyPoiDetailCardData.class);
                            if (objCreateFailure != null) {
                                nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.MobHelper", "mobFavourite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        obj = (Serializable) objCreateFailure;
                    }
                } else {
                    i++;
                }
            }
            obj = null;
            NearbyPoiDetailCardData nearbyPoiDetailCardData = (NearbyPoiDetailCardData) obj;
            if (nearbyPoiDetailCardData != null) {
                C20745815zx c20745815zx = new C20745815zx();
                c20745815zx.LIZLLL = "homepage_fresh";
                SimplePoiInfoStruct simplePoiInfo = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo != null) {
                    poiId = simplePoiInfo.getPoiId();
                } else {
                    poiId = null;
                }
                c20745815zx.LJI = poiId;
                SimplePoiInfoStruct simplePoiInfo2 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo2 != null) {
                    poiBackendType = simplePoiInfo2.getPoiBackendType();
                } else {
                    poiBackendType = null;
                }
                c20745815zx.LJJIIZ = poiBackendType;
                SimplePoiInfoStruct simplePoiInfo3 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo3 != null) {
                    cityCode = simplePoiInfo3.getCityCode();
                }
                c20745815zx.LJJIJ = cityCode;
                c20745815zx.LJIILL = "click_poi_card_btn";
                c20745815zx.LJJJJI = "poi_card";
                c20745815zx.LJJJJZ = LIZLLL(nearbyLifeCardStruct);
                c20745815zx.LJJJJLL = nearbyLifeCardStruct.getReqId();
                PoiMobUtils.LJJIII(new C20745915zy(c20745815zx));
            }
            C2401111IsM.LIZIZ.LJJLIIIJJI().LIZ(nearbyLifeCardStruct);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJJI(NearbyLifeCardStruct nearbyLifeCardStruct) {
        String cityCode;
        Object obj;
        String poiId;
        String poiBackendType;
        String cardJson;
        Object objCreateFailure;
        if (nearbyLifeCardStruct != null) {
            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
            int length = nearbyLifeCardTypeArrValues.length;
            int i = 0;
            while (true) {
                cityCode = null;
                if (i >= length) {
                    break;
                }
                NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
                if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                    if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = nearbyLifeCardStruct.getCardJson()) == null || cardJson.length() == 0) {
                        break;
                    }
                    Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (!(obj2 instanceof NearbyPoiDetailCardData)) {
                            obj2 = null;
                        }
                        obj = (NearbyPoiDetailCardData) obj2;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyPoiDetailCardData.class);
                            if (objCreateFailure != null) {
                                nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.MobHelper", "mobShowPersonalFavouriteInfo", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        obj = (Serializable) objCreateFailure;
                    }
                } else {
                    i++;
                }
            }
            obj = null;
            NearbyPoiDetailCardData nearbyPoiDetailCardData = (NearbyPoiDetailCardData) obj;
            if (nearbyPoiDetailCardData != null) {
                C20745815zx c20745815zx = new C20745815zx();
                c20745815zx.LIZLLL = "homepage_fresh";
                SimplePoiInfoStruct simplePoiInfo = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo != null) {
                    poiId = simplePoiInfo.getPoiId();
                } else {
                    poiId = null;
                }
                c20745815zx.LJI = poiId;
                SimplePoiInfoStruct simplePoiInfo2 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo2 != null) {
                    poiBackendType = simplePoiInfo2.getPoiBackendType();
                } else {
                    poiBackendType = null;
                }
                c20745815zx.LJJIIZ = poiBackendType;
                SimplePoiInfoStruct simplePoiInfo3 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo3 != null) {
                    cityCode = simplePoiInfo3.getCityCode();
                }
                c20745815zx.LJJIJ = cityCode;
                c20745815zx.LJIILL = "poi_card";
                C20745915zy c20745915zy = new C20745915zy(c20745815zx);
                PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c20745915zy.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("poi_id", c20745915zy.LJI);
                eventMapBuilderNewBuilder.appendParam("enter_method", c20745915zy.LJIIJJI);
                C207613165w.LIZJ(c20745915zy, "show_personal_favourite_info", eventMapBuilderNewBuilder);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct r8) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.MobHelper.LJIIJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct):void");
    }

    public static C1004110c7y LIZIZ(String str, String str2) {
        return new C1004110c7y(PoiCardType.POI_SINGLE_DETAIL_CARD, str, str2, PicCategory.PIC_POI);
    }

    public static C1004110c7y LIZ(String str, String str2) {
        PoiCardType poiCardType = PoiCardType.POI_SINGLE_DETAIL_CARD;
        if (str2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PicCategory.PIC_POI_HEADER);
            sb.append('_');
            sb.append(str2);
            str2 = StringBuilderCache.release(sb);
        }
        return new C1004110c7y(poiCardType, str, str2, PicCategory.PIC_POI_HEADER);
    }

    public static void LJIILIIL(String str, String str2) {
        if (str2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PicCategory.PIC_POI_HEADER);
            sb.append('_');
            sb.append(str2);
            str2 = StringBuilderCache.release(sb);
        }
        if (C041T.LIZ(str) && C041T.LIZ(str2)) {
            HashMap map = (HashMap) LIZ.getValue();
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            map.put(str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(NearbyLifeCardStruct nearbyLifeCardStruct, String dislikeReason) {
        String cityCode;
        Object obj;
        String poiId;
        String poiBackendType;
        String cardJson;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(dislikeReason, "dislikeReason");
        if (nearbyLifeCardStruct != null) {
            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
            int length = nearbyLifeCardTypeArrValues.length;
            int i = 0;
            while (true) {
                cityCode = null;
                if (i >= length) {
                    break;
                }
                NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
                if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                    if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = nearbyLifeCardStruct.getCardJson()) == null || cardJson.length() == 0) {
                        break;
                    }
                    Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (!(obj2 instanceof NearbyPoiDetailCardData)) {
                            obj2 = null;
                        }
                        obj = (NearbyPoiDetailCardData) obj2;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyPoiDetailCardData.class);
                            if (objCreateFailure != null) {
                                nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.MobHelper", "mobDislike", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        obj = (Serializable) objCreateFailure;
                    }
                } else {
                    i++;
                }
            }
            obj = null;
            NearbyPoiDetailCardData nearbyPoiDetailCardData = (NearbyPoiDetailCardData) obj;
            if (nearbyPoiDetailCardData != null) {
                C20745815zx c20745815zx = new C20745815zx();
                c20745815zx.LIZLLL = "homepage_fresh";
                c20745815zx.LJIILL = "long_press";
                c20745815zx.LJIJI = "poi_card";
                SimplePoiInfoStruct simplePoiInfo = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo != null) {
                    poiId = simplePoiInfo.getPoiId();
                } else {
                    poiId = null;
                }
                c20745815zx.LJI = poiId;
                SimplePoiInfoStruct simplePoiInfo2 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo2 != null) {
                    poiBackendType = simplePoiInfo2.getPoiBackendType();
                } else {
                    poiBackendType = null;
                }
                c20745815zx.LJJIIZ = poiBackendType;
                SimplePoiInfoStruct simplePoiInfo3 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo3 != null) {
                    cityCode = simplePoiInfo3.getCityCode();
                }
                c20745815zx.LJJIJ = cityCode;
                c20745815zx.LJJJJLI = dislikeReason;
                c20745815zx.LJJJJZ = LIZLLL(nearbyLifeCardStruct);
                c20745815zx.LJJJJLL = nearbyLifeCardStruct.getReqId();
                C20745915zy c20745915zy = new C20745915zy(c20745815zx);
                PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c20745915zy.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("enter_method", c20745915zy.LJIIJJI);
                eventMapBuilderNewBuilder.appendParam("content_type", c20745915zy.LJIILL);
                eventMapBuilderNewBuilder.appendParam("poi_id", c20745915zy.LJI);
                eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, c20745915zy.LJJJJLL);
                eventMapBuilderNewBuilder.appendParam("sort_id", c20745915zy.LJJJJZI);
                eventMapBuilderNewBuilder.appendParam("life_card_channel_req_id", c20745915zy.LJJJJZ);
                C207613165w.LIZJ(c20745915zy, "dislike", eventMapBuilderNewBuilder);
            }
            C2401111IsM.LIZIZ.LJJLIIIJJI().LIZIZ(nearbyLifeCardStruct);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.MobHelper.LJFF(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIL(NearbyLifeCardStruct nearbyLifeCardStruct, long j, boolean z) {
        String poiId;
        Object obj;
        String poiId2;
        String poiBackendType;
        String cityCode;
        String cardJson;
        Object objCreateFailure;
        if (nearbyLifeCardStruct != null) {
            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
            int length = nearbyLifeCardTypeArrValues.length;
            int i = 0;
            while (true) {
                poiId = null;
                if (i >= length) {
                    break;
                }
                NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
                if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                    if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = nearbyLifeCardStruct.getCardJson()) == null || cardJson.length() == 0) {
                        break;
                    }
                    Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (!(obj2 instanceof NearbyPoiDetailCardData)) {
                            obj2 = null;
                        }
                        obj = (NearbyPoiDetailCardData) obj2;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyPoiDetailCardData.class);
                            if (objCreateFailure != null) {
                                nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.MobHelper", "mobStayTime", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        obj = (Serializable) objCreateFailure;
                    }
                } else {
                    i++;
                }
            }
            obj = null;
            NearbyPoiDetailCardData nearbyPoiDetailCardData = (NearbyPoiDetailCardData) obj;
            if (nearbyPoiDetailCardData != null) {
                C20745815zx c20745815zx = new C20745815zx();
                c20745815zx.LIZLLL = "homepage_fresh";
                c20745815zx.LJIJJ = String.valueOf(j);
                SimplePoiInfoStruct simplePoiInfo = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo != null) {
                    poiId2 = simplePoiInfo.getPoiId();
                } else {
                    poiId2 = null;
                }
                c20745815zx.LJI = poiId2;
                SimplePoiInfoStruct simplePoiInfo2 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo2 != null) {
                    poiBackendType = simplePoiInfo2.getPoiBackendType();
                } else {
                    poiBackendType = null;
                }
                c20745815zx.LJJIIZ = poiBackendType;
                SimplePoiInfoStruct simplePoiInfo3 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo3 != null) {
                    cityCode = simplePoiInfo3.getCityCode();
                } else {
                    cityCode = null;
                }
                c20745815zx.LJJIJ = cityCode;
                c20745815zx.LJJIJLIJ = "poi_card";
                c20745815zx.LJJJJZ = LIZLLL(nearbyLifeCardStruct);
                c20745815zx.LJJJJLL = nearbyLifeCardStruct.getReqId();
                C20745915zy c20745915zy = new C20745915zy(c20745815zx);
                SimplePoiInfoStruct simplePoiInfo4 = nearbyPoiDetailCardData.getSimplePoiInfo();
                if (simplePoiInfo4 != null) {
                    poiId = simplePoiInfo4.getPoiId();
                }
                List listLIZJ = LIZJ(poiId);
                PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c20745915zy.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("duration", c20745915zy.LJIILLIIL);
                eventMapBuilderNewBuilder.appendParam("poi_id", c20745915zy.LJI);
                eventMapBuilderNewBuilder.appendParam("page_type", c20745915zy.LJJIL);
                eventMapBuilderNewBuilder.appendParam("sort_id", c20745915zy.LJJJJZI);
                eventMapBuilderNewBuilder.appendParam("life_card_channel_req_id", c20745915zy.LJJJJZ);
                Iterator it = ((ArrayList) listLIZJ).iterator();
                while (it.hasNext()) {
                    NearbyNameValuePair nearbyNameValuePair = (NearbyNameValuePair) it.next();
                    eventMapBuilderNewBuilder.appendParam(nearbyNameValuePair.getName(), nearbyNameValuePair.getValue());
                }
                C207613165w.LIZJ(c20745915zy, "stay_time", eventMapBuilderNewBuilder);
            }
            C2401111IsM.LIZIZ.LJJLIIIJJI().LIZLLL(nearbyLifeCardStruct, j, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct r10, int r11, java.util.List r12) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.MobHelper.LJI(com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct, int, java.util.List):void");
    }
}
