package com.ss.android.ugc.aweme.poi.bridge.helper;

import X.C041T;
import X.C0KNM;
import X.C0KNN;
import X.C0KNO;
import X.C0KPX;
import X.C15MR;
import X.C502830Jh0;
import X.C520400KMh;
import X.C520490KMq;
import X.C520900KOf;
import Y.ACallableS0S1110000_12;
import Y.AContinuationS183S0300000_12;
import bolts.Task;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper;
import com.ss.android.ugc.aweme.services.external.poi.content.XBridgeBeanPoiGetPresetData;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS1S1410000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class PoiImageUploadHelper {
    public static long LIZ;
    public static Double LIZIZ;
    public static Double LIZJ;

    public static void LIZIZ(Function1 function1) {
        double dDoubleValue;
        if (System.currentTimeMillis() - LIZ <= 180000 && C15MR.LIZ(LIZIZ, LIZJ)) {
            double[] dArr = new double[2];
            Double d = LIZIZ;
            double dDoubleValue2 = 0.0d;
            if (d != null) {
                dDoubleValue = d.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            dArr[0] = dDoubleValue;
            Double d2 = LIZJ;
            if (d2 != null) {
                dDoubleValue2 = d2.doubleValue();
            }
            dArr[1] = dDoubleValue2;
            function1.invoke(dArr);
            return;
        }
        LIZJ(function1);
    }

    public static void LIZJ(final Function1 function1) {
        if (System.currentTimeMillis() - LIZ <= 180000 && C15MR.LIZ(LIZIZ, LIZJ)) {
            return;
        }
        LIZ = System.currentTimeMillis();
        LIZIZ = null;
        LIZJ = null;
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-poi_locate_rate_credibility_location");
        tokenCertWith.auth("wwac");
        instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.0KOl
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                LocationCallback.DefaultImpls.onLocationError(this, locationException);
                Function1<double[], Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                Double dValueOf;
                Double dValueOf2;
                double dDoubleValue;
                if (locationResult != null) {
                    dValueOf = Double.valueOf(locationResult.getLatitude());
                    dValueOf2 = Double.valueOf(locationResult.getLongitude());
                } else {
                    dValueOf = null;
                    dValueOf2 = null;
                }
                if (C15MR.LIZ(dValueOf, dValueOf2)) {
                    NumberFormat numberInstance = NumberFormat.getNumberInstance();
                    numberInstance.setMaximumFractionDigits(6);
                    numberInstance.setMinimumFractionDigits(6);
                    try {
                        String str = numberInstance.format(dValueOf);
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        PoiImageUploadHelper.LIZIZ = Double.valueOf(Double.parseDouble(str));
                        String str2 = numberInstance.format(dValueOf2);
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        PoiImageUploadHelper.LIZJ = Double.valueOf(Double.parseDouble(str2));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.PoiImageUploadHelper$tryToLocate$1", "onLocationSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    Function1<double[], Unit> function12 = function1;
                    if (function12 != null) {
                        double[] dArr = new double[2];
                        Double d = PoiImageUploadHelper.LIZIZ;
                        double dDoubleValue2 = 0.0d;
                        if (d != null) {
                            dDoubleValue = d.doubleValue();
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        dArr[0] = dDoubleValue;
                        Double d2 = PoiImageUploadHelper.LIZJ;
                        if (d2 != null) {
                            dDoubleValue2 = d2.doubleValue();
                        }
                        dArr[1] = dDoubleValue2;
                        function12.invoke(dArr);
                        return;
                    }
                    return;
                }
                Function1<double[], Unit> function13 = function1;
                if (function13 != null) {
                    function13.invoke(null);
                }
            }
        });
    }

    public static void LJ(AVPublishInfo aVPublishInfo, String str, List imageItems) {
        String str2;
        Intrinsics.checkNotNullParameter(imageItems, "imageItems");
        if (((ArrayList) imageItems).isEmpty()) {
            return;
        }
        LIZJ(null);
        Ref.IntRef intRef = new Ref.IntRef();
        Iterator it = imageItems.iterator();
        while (it.hasNext()) {
            XBridgeBeanPoiGetPresetData xBridgeBeanPoiGetPresetData = (XBridgeBeanPoiGetPresetData) it.next();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            String imagePath = xBridgeBeanPoiGetPresetData.getImagePath();
            if (imagePath == null) {
                imagePath = "";
            }
            String originFilePath = xBridgeBeanPoiGetPresetData.getOriginFilePath();
            if (originFilePath == null) {
                originFilePath = "";
            }
            LIZLLL(str2, imagePath, originFilePath, null, aVPublishInfo, xBridgeBeanPoiGetPresetData.isFromShoot(), xBridgeBeanPoiGetPresetData.getLatitude(), xBridgeBeanPoiGetPresetData.getLongitude(), new ALambdaS132S0400000_12(intRef, (Ref.IntRef) imageItems, (List<XBridgeBeanPoiGetPresetData>) null, (Function1<? super Integer, Unit>) aVPublishInfo, (AVPublishInfo) 15));
        }
    }

    public static void LJFF(List imageEditResult, XContextProviderFactory xContextProviderFactory, AVPublishInfo aVPublishInfo, Function1 uploadFinish) {
        Intrinsics.checkNotNullParameter(imageEditResult, "imageEditResult");
        Intrinsics.checkNotNullParameter(uploadFinish, "uploadFinish");
        if (imageEditResult.isEmpty()) {
            uploadFinish.invoke(0);
            return;
        }
        LIZJ(null);
        Ref.IntRef intRef = new Ref.IntRef();
        String strLIZ = C0KPX.LIZ(xContextProviderFactory);
        if (strLIZ == null) {
            strLIZ = "";
        }
        Iterator it = imageEditResult.iterator();
        while (it.hasNext()) {
            C0KNM c0knm = (C0KNM) it.next();
            String str = c0knm.LIZ;
            if (str == null) {
                str = "";
            }
            String str2 = c0knm.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            List<C0KNO> list = c0knm.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C0KNO) obj).LIZ == 11) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C0KNO) it2.next()).LIZIZ);
            }
            LIZLLL(strLIZ, str, str2, arrayList2, aVPublishInfo, c0knm.LJIIIIZZ, null, null, new ALambdaS132S0400000_12(intRef, (Ref.IntRef) imageEditResult, (List<XBridgeBeanPoiGetPresetData>) uploadFinish, (Function1<? super Integer, Unit>) aVPublishInfo, (AVPublishInfo) 16));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C0KNN c0knn, String str, AVPublishInfo aVPublishInfo, boolean z, Function0 function0) {
        Object objCreateFailure;
        String str2;
        double dDoubleValue;
        List<C520490KMq> imageList;
        Object next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUploadImageFinished isFromShoot: ");
        sb.append(z);
        sb.append(", rawUri: ");
        sb.append(c0knn.LIZJ);
        sb.append(", uri: ");
        sb.append(c0knn.LIZIZ);
        sb.append(", latLong: [");
        sb.append(c0knn.LIZLLL);
        sb.append(", ");
        sb.append(c0knn.LJ);
        sb.append(']');
        ALog.i("PoiRateImg", StringBuilderCache.release(sb));
        C520490KMq c520490KMq = null;
        if (aVPublishInfo != null && (imageList = aVPublishInfo.getImageList()) != null) {
            Iterator<T> it = imageList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C520490KMq) next).LIZJ, c0knn.LJI)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C520490KMq c520490KMq2 = (C520490KMq) next;
            if (c520490KMq2 != null) {
                c520490KMq2.LJI = c0knn.LIZIZ;
                c520490KMq2.LJII = c0knn.LIZJ;
                c520490KMq2.LJIIIIZZ = c0knn.LJFF;
                c520490KMq2.LJIIIZ = z;
                if (C15MR.LIZ(c0knn.LIZLLL, c0knn.LJ)) {
                    c520490KMq2.LJIIJ = c0knn.LIZLLL;
                    c520490KMq2.LJIIJJI = c0knn.LJ;
                }
            }
        }
        String str3 = "";
        if (C041T.LIZ(c0knn.LIZIZ)) {
            if (aVPublishInfo != null) {
                try {
                    List<C520490KMq> imageList2 = aVPublishInfo.getImageList();
                    if (imageList2 != null) {
                        Iterator<T> it2 = imageList2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((C520490KMq) next2).LIZJ, c0knn.LJI)) {
                                c520490KMq = next2;
                                break;
                            }
                        }
                        c520490KMq = c520490KMq;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi234", "senres", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            Event event = new Event("poiFileUploadSuccess", System.currentTimeMillis(), null);
            Pair[] pairArr = new Pair[5];
            if ((c520490KMq == null || (str2 = c520490KMq.LIZIZ) == null) && (str2 = c0knn.LIZ) == null) {
                str2 = "";
            }
            pairArr[0] = TuplesKt.to("id", str2);
            String str4 = c0knn.LIZIZ;
            if (str4 == null) {
                str4 = "";
            }
            pairArr[1] = TuplesKt.to("uri", str4);
            String str5 = c0knn.LIZJ;
            if (str5 == null) {
                str5 = "";
            }
            pairArr[2] = TuplesKt.to("raw_uri", str5);
            List<String> listEmptyList = c0knn.LJFF;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            pairArr[3] = TuplesKt.to("custom_stickers_uri", listEmptyList);
            pairArr[4] = TuplesKt.to("container_id", str);
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (C15MR.LIZ(c0knn.LIZLLL, c0knn.LJ)) {
                Double d = c0knn.LIZLLL;
                double dDoubleValue2 = 0.0d;
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                mapMutableMapOf.put("latitude", Double.valueOf(dDoubleValue));
                Double d2 = c0knn.LJ;
                if (d2 != null) {
                    dDoubleValue2 = d2.doubleValue();
                }
                mapMutableMapOf.put("longitude", Double.valueOf(dDoubleValue2));
            }
            event.setMapParams(mapMutableMapOf);
            event.setContainerID(str);
            String str6 = c0knn.LIZ;
            if (str6 != null) {
                str3 = str6;
            }
            C520400KMh.LJIIJ(event, str3);
            EventCenter.enqueueEvent(event);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
            }
            Result.m1865boximpl(objCreateFailure);
        } else {
            Event event2 = new Event("poiFileUploadFail", System.currentTimeMillis(), null);
            Pair[] pairArr2 = new Pair[2];
            String str7 = c0knn.LIZ;
            if (str7 == null) {
                str7 = "";
            }
            pairArr2[0] = TuplesKt.to("id", str7);
            pairArr2[1] = TuplesKt.to("container_id", str);
            event2.setMapParams(MapsKt__MapsKt.mapOf(pairArr2));
            event2.setContainerID(str);
            String str8 = c0knn.LIZ;
            if (str8 != null) {
                str3 = str8;
            }
            C520400KMh.LJIIIZ(event2, str3, "null");
            EventCenter.enqueueEvent(event2);
            C502830Jh0.LIZ(aVPublishInfo, c0knn.LIZ, null);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static void LIZLLL(String str, String str2, final String str3, List list, AVPublishInfo aVPublishInfo, final boolean z, Double d, Double d2, Function0 function0) {
        int size;
        int size2;
        final ALambdaS1S1410000_12 aLambdaS1S1410000_12 = new ALambdaS1S1410000_12(d, d2, (Double) str, (String) aVPublishInfo, (AVPublishInfo) z, (boolean) function0, (Function0<Unit>) 2);
        final int i = 0;
        if (list != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        final ArrayList arrayList = new ArrayList(size + 2);
        arrayList.add(str2);
        arrayList.add(str3);
        if (list != null) {
            arrayList.addAll(list);
        }
        final C0KNN c0knn = new C0KNN();
        c0knn.LIZ = str2;
        c0knn.LJI = str2;
        if (list != null) {
            size2 = ((ArrayList) list).size();
        } else {
            size2 = 0;
        }
        c0knn.LJFF = new ArrayList(size2);
        final Ref.IntRef intRef = new Ref.IntRef();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C520900KOf c520900KOf = new C520900KOf(0);
        final int i2 = 1;
        c520900KOf.LIZ = new Function2<Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper$uploadImage$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:84:0x0190  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x01c4  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x01d2  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r28, java.lang.Integer r29) {
                /*
                    Method dump skipped, instructions count: 506
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper$uploadImage$1$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        Task taskCallInBackground = Task.callInBackground(new ACallableS0S1110000_12(c520900KOf, str3, z, 1));
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground.continueWith(new AContinuationS183S0300000_12(c520900KOf, arrayList, c0knn, 0), Task.UI_THREAD_EXECUTOR), "continueWith(...)");
    }
}
