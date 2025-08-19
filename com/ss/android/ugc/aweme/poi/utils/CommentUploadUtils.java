package com.ss.android.ugc.aweme.poi.utils;

import X.C033Z;
import X.C0KOP;
import X.C1748690vUu;
import X.C428260Gk1;
import X.C520400KMh;
import X.C520480KMp;
import X.C520610KNc;
import X.C520620KNd;
import X.C520640KNf;
import X.C520870KOc;
import X.C520900KOf;
import X.C531750KmY;
import Y.ACallableS109S0200000_12;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.os.Build;
import android.util.SparseArray;
import androidx.exifinterface.media.ExifInterface;
import bolts.Continuation;
import bolts.Task;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.Coordinate;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentFlowOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.bridge.helper.MaterialState;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0111001_38;
import kotlin.jvm.internal.ALambdaS1S3100100_12;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class CommentUploadUtils {
    public static final Map<String, WeakReference<BDVideoUploader>> LIZ = new LinkedHashMap();
    public static VideoToken LIZIZ;

    public static double[] LIZJ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100053, exifInterface)) {
            return exifInterface.getLatLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100053, exifInterface, objArr)) {
            return exifInterface.getLatLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[D");
        extraInfo.setHashTokenValue(896175512);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, "double[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (double[]) resultPreInvoke.getReturnValue();
        }
        double[] latLong = exifInterface.getLatLong();
        heliosApiHook.postInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, latLong, extraInfo, true);
        return latLong;
    }

    public static void LJIILLIIL() {
        C520640KNf c520640KNfLJFF = C520610KNc.LJFF();
        if ((c520640KNfLJFF != null && c520640KNfLJFF.LIZ() == 1) || LIZIZ(LIZIZ)) {
            return;
        }
        LJIIIIZZ(AFLambdaS365S0000000_12.get$arr$(602), AFLambdaS365S0000000_12.get$arr$(603));
    }

    public static Float LJIILL(Number number) {
        Object objCreateFailure;
        Object obj = null;
        if (number == null) {
            return null;
        }
        try {
            objCreateFailure = Float.valueOf(number.floatValue());
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.com34", "numtfl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (!kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Float) obj;
    }

    public static void LJIJJLI(BDVideoUploader uploader) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        C0KOP c0kopLJI = C520610KNc.LJI();
        if (c0kopLJI != null) {
            if (c0kopLJI.LIZIZ() == 1) {
                return;
            }
            iLIZLLL = c0kopLJI.LIZLLL();
            if (iLIZLLL > 0) {
            }
            if (c0kopLJI == null && c0kopLJI.LIZIZ() == 1) {
                uploader.setEnableBigFile(0);
                return;
            }
        }
        iLIZLLL = 1;
        uploader.setSocketNum(iLIZLLL);
        if (c0kopLJI == null) {
        }
    }

    public static boolean LIZIZ(VideoToken videoToken) {
        String expiredTime;
        SimpleDateFormat simpleDateFormat;
        int iLIZJ;
        if (videoToken != null && (expiredTime = videoToken.getExpiredTime()) != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.getDefault());
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
            }
            C520640KNf c520640KNfLJFF = C520610KNc.LJFF();
            if (c520640KNfLJFF != null) {
                iLIZJ = c520640KNfLJFF.LIZJ();
            } else {
                iLIZJ = 10;
            }
            int i = iLIZJ * 60000;
            try {
                Date date = simpleDateFormat.parse(expiredTime);
                if (date == null) {
                    return false;
                }
                return new Date(System.currentTimeMillis() + i).before(date);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.com34", "chtokval", "java/lang/Throwable", ProfileManager.VERSION);
                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return false;
    }

    public static Pair LJII(String str) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object obj = null;
        if (str == null || !SettingServiceImpl.LIZ().isExifPermissionSwitchOn()) {
            return null;
        }
        try {
            ExifInterface exifInterfaceLJIIIIZZ = FileAdapterUtils.LJIIIIZZ(str);
            if (exifInterfaceLJIIIIZZ != null) {
                objCreateFailure = LIZJ(exifInterfaceLJIIIIZZ);
            } else {
                objCreateFailure = null;
            }
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.com34", "gimexi3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        double[] dArr = (double[]) objCreateFailure;
        if (dArr == null) {
            return null;
        }
        double[] dArrWgs84ToGcj02 = Coordinate.INSTANCE.wgs84ToGcj02(ArraysKt___ArraysKt.last(dArr), ArraysKt___ArraysKt.first(dArr));
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.setMaximumFractionDigits(6);
        numberInstance.setMinimumFractionDigits(6);
        try {
            String str2 = numberInstance.format(ArraysKt___ArraysKt.first(dArrWgs84ToGcj02));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            Double dValueOf = Double.valueOf(Double.parseDouble(str2));
            String str3 = numberInstance.format(ArraysKt___ArraysKt.last(dArrWgs84ToGcj02));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            objCreateFailure2 = new Pair(dValueOf, Double.valueOf(Double.parseDouble(str3)));
            kotlin.Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ut.com34", "gimexi3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            kotlin.Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!kotlin.Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        return (Pair) obj;
    }

    public static void LIZ(String videoId, BDVideoUploader uploader) {
        BDVideoUploader bDVideoUploader;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Map<String, WeakReference<BDVideoUploader>> map = LIZ;
        Reference reference = (Reference) ((LinkedHashMap) map).get(videoId);
        if (reference != null && (bDVideoUploader = (BDVideoUploader) reference.get()) != null) {
            bDVideoUploader.cancelUpload();
        }
        map.put(videoId, new WeakReference<>(uploader));
    }

    public static void LJIIIIZZ(Function1 onNext, final Function1 onError) {
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        ((UploadVideoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(UploadVideoApi.class)).getUploadVideoToken(ProfileManager.VERSION).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(601), 31)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(onNext, (Function1<? super Long, Unit>) 715), 83), new AConsumerS99S0100000_12((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils$getUploadVideoToken$disposable$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onError;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 83));
    }

    public static void LJIIIZ(long j, String str, String source) {
        String filePath = str;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(source, "source");
        long fileSize = IOUtils.getFileSize(filePath);
        String strSubstringAfterLast = StringsKt__StringsKt.substringAfterLast(filePath, ".", "");
        if (strSubstringAfterLast.length() != 0) {
            filePath = strSubstringAfterLast;
        }
        Map extParams = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("material_source", source));
        Intrinsics.checkNotNullParameter(extParams, "extParams");
        C520870KOc.LIZJ(MaterialState.SELECTED, 1, j, 0, fileSize, filePath, null, extParams);
    }

    public static void LJIIJ(long j, String filePath, String source) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(source, "source");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new CommentUploadUtils$mobVideoSelected$1(filePath, source, j, null), 3, null);
    }

    public static void LJIIZILJ(String str, String str2, String str3, String str4) {
        Event event = new Event("poiFileUploadFail", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("id", str), TuplesKt.to("container_id", str3)));
        event.setContainerID(str3);
        C520400KMh.LJIIIZ(event, str2, str4);
        EventCenter.enqueueEvent(event);
    }

    public static void LIZLLL(VideoToken videoToken, BDVideoUploader uploader, String videoId, String filePath) {
        Intrinsics.checkNotNullParameter(videoToken, "videoToken");
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        uploader.setUploadDomain("vod.bytedanceapi.com");
        uploader.setTopAccessKey(videoToken.getAccessKeyID());
        uploader.setTopSecretKey(videoToken.getSecretKeyID());
        uploader.setTopSessionToken(videoToken.getSessionToken());
        uploader.setSpaceName(videoToken.getSpaceName());
        LJIJJLI(uploader);
        C531750KmY.LIZ.getClass();
        uploader.setPathName(C531750KmY.LIZJ(filePath));
        LIZ(videoId, uploader);
    }

    public static void LJIJI(List videoList, final String containerId, final Map extraData, final Function2 callback) {
        final String str;
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        VideoToken videoToken = LIZIZ;
        if (videoToken == null || !LIZIZ(videoToken)) {
            videoToken = null;
        }
        Iterator it = videoList.iterator();
        while (it.hasNext()) {
            C520480KMp c520480KMp = (C520480KMp) it.next();
            final String str2 = c520480KMp.LIZIZ;
            if (str2 != null && (str = c520480KMp.LIZ) != null) {
                C520640KNf c520640KNfLJFF = C520610KNc.LJFF();
                if ((c520640KNfLJFF != null && c520640KNfLJFF.LIZ() == 1) || videoToken == null) {
                    LJIIIIZZ(new Function1<VideoToken, Unit>() { // from class: com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils$uploadVideo$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(VideoToken videoToken2) {
                            VideoToken videoToken3 = videoToken2;
                            Intrinsics.checkNotNullParameter(videoToken3, "videoToken");
                            CommentUploadUtils.LJ(videoToken3, str, str2, containerId, jCurrentTimeMillis, extraData, callback);
                            return Unit.INSTANCE;
                        }
                    }, new ALambdaS888S0100000_4(callback, (Function2<? super Aweme, ? super Map<String, String>, Unit>) 643));
                } else {
                    LJ(videoToken, str, str2, containerId, jCurrentTimeMillis, extraData, callback);
                    return;
                }
            }
        }
    }

    public static void LJIIJJI(LifeVideoResponse lifeVideoResponse, long j, String str, String str2, int i) {
        int i2;
        LifeRateVideoStruct playInfo;
        String videoId;
        if (lifeVideoResponse != null && (playInfo = lifeVideoResponse.getPlayInfo()) != null && (videoId = playInfo.getVideoId()) != null && videoId.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new CommentUploadUtils$mobVideoUpload$1(str, i2 ^ 1, j, lifeVideoResponse, i, str2, null), 3, null);
    }

    public static void LJIILIIL(int i, String eventName, String id, String containerId, Map extraData) {
        C033Z c033zLJIIJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd != null && (c033zLJIIJ = c520620KNd.LJIIJ()) != null && c033zLJIIJ.LIZ() == 1) {
            Event event = new Event(eventName, System.currentTimeMillis(), null);
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("id", id);
            pairArr[1] = TuplesKt.to("progress", Integer.valueOf(i));
            pairArr[2] = TuplesKt.to("container_id", containerId);
            Object obj = extraData.get("with_compress");
            if (obj == null) {
                obj = 0;
            }
            pairArr[3] = TuplesKt.to("with_compress", obj);
            event.setMapParams(MapsKt__MapsKt.mutableMapOf(pairArr));
            event.setContainerID(containerId);
            EventCenter.enqueueEvent(event);
        }
    }

    public static void LJIJ(List list, String str, boolean z, Function1 function1, int i) {
        final Function1 function12 = function1;
        final boolean z2 = z;
        final String containerId = str;
        if ((i & 2) != 0) {
            containerId = "";
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            function12 = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        int i2 = 0;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C520480KMp c520480KMp = (C520480KMp) it.next();
                final boolean zAreEqual = Intrinsics.areEqual(c520480KMp.LJ, "shoot");
                final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c520480KMp);
                int size = listListOf.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add("");
                }
                final ArrayList arrayList2 = new ArrayList(arrayList);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final C520900KOf c520900KOf = new C520900KOf(i2);
                c520900KOf.LIZ = new Function2<Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils$uploadSingleImage$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                        long fileSize;
                        String str2;
                        boolean z3;
                        String uri;
                        AvatarUri avatarUri;
                        AvatarUri avatarUri2;
                        String uri2;
                        String uri3;
                        String uri4;
                        String uri5;
                        AvatarUri avatarUri3;
                        Pair pairLJII;
                        AvatarUri avatarUri4;
                        AvatarUri avatarUri5;
                        int iIntValue = num.intValue();
                        int iIntValue2 = num2.intValue();
                        SparseArray<AvatarUri> sparseArray = c520900KOf.LIZJ;
                        if (iIntValue2 == 0) {
                            C520480KMp c520480KMp2 = listListOf.get(iIntValue);
                            Event event = new Event("poiFileUploadSuccess", System.currentTimeMillis(), null);
                            Pair[] pairArr = new Pair[4];
                            String str3 = c520480KMp2.LIZ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            pairArr[0] = TuplesKt.to("id", str3);
                            if (sparseArray == null || (avatarUri5 = sparseArray.get(iIntValue)) == null || (uri3 = avatarUri5.getUri()) == null) {
                                uri3 = "";
                            }
                            pairArr[1] = TuplesKt.to("uri", uri3);
                            if (sparseArray == null || (avatarUri4 = sparseArray.get(iIntValue)) == null || (uri4 = avatarUri4.getUri()) == null) {
                                uri4 = "";
                            }
                            pairArr[2] = TuplesKt.to("raw_uri", uri4);
                            pairArr[3] = TuplesKt.to("container_id", containerId);
                            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                            boolean z4 = z2;
                            List<C520480KMp> list2 = listListOf;
                            if (z4 && (pairLJII = CommentUploadUtils.LJII(list2.get(iIntValue).LIZIZ)) != null) {
                                mapMutableMapOf.put("longitude", pairLJII.getFirst());
                                mapMutableMapOf.put("latitude", pairLJII.getSecond());
                                c520480KMp2.LJIIIZ = (Double) pairLJII.getFirst();
                                c520480KMp2.LJIIIIZZ = (Double) pairLJII.getSecond();
                            }
                            event.setMapParams(mapMutableMapOf);
                            if (sparseArray != null && (avatarUri3 = sparseArray.get(iIntValue)) != null) {
                                uri5 = avatarUri3.getUri();
                            } else {
                                uri5 = null;
                            }
                            c520480KMp2.LJI = uri5;
                            if (zAreEqual) {
                                PoiImageUploadHelper.LIZIZ(new ALambdaS235S0300000_12((Function1) function12, (Function1<? super C520480KMp, Unit>) c520480KMp2, (C520480KMp) new Event("poiLocationInfo", System.currentTimeMillis(), null), (Event) 57));
                            } else {
                                Function1<C520480KMp, Unit> function13 = function12;
                                if (function13 != null) {
                                    function13.invoke(c520480KMp2);
                                }
                            }
                            event.setContainerID(containerId);
                            String str4 = listListOf.get(iIntValue).LIZIZ;
                            if (str4 == null) {
                                str4 = "";
                            }
                            C520400KMh.LJIIJ(event, str4);
                            EventCenter.enqueueEvent(event);
                        } else {
                            Event event2 = new Event("poiFileUploadFail", System.currentTimeMillis(), null);
                            List<C520480KMp> list3 = listListOf;
                            String str5 = containerId;
                            Pair[] pairArr2 = new Pair[2];
                            String str6 = list3.get(iIntValue).LIZ;
                            if (str6 == null) {
                                str6 = "";
                            }
                            pairArr2[0] = TuplesKt.to("id", str6);
                            pairArr2[1] = TuplesKt.to("container_id", str5);
                            event2.setMapParams(MapsKt__MapsKt.mapOf(pairArr2));
                            event2.setContainerID("");
                            String str7 = list3.get(iIntValue).LIZIZ;
                            if (str7 == null) {
                                str7 = "";
                            }
                            C520400KMh.LJIIIZ(event2, str7, String.valueOf(iIntValue2));
                            EventCenter.enqueueEvent(event2);
                        }
                        if (iIntValue >= 0 && iIntValue < arrayList2.size()) {
                            fileSize = IOUtils.getFileSize(arrayList2.get(iIntValue));
                        } else {
                            fileSize = 0;
                        }
                        if (iIntValue < 0 || iIntValue >= listListOf.size() || (str2 = listListOf.get(iIntValue).LIZIZ) == null) {
                            str2 = "";
                        }
                        if (sparseArray != null && (avatarUri2 = sparseArray.get(iIntValue)) != null && (uri2 = avatarUri2.getUri()) != null && uri2.length() != 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        int i4 = ObjectExtKt.toInt(!z3);
                        long j = jCurrentTimeMillis;
                        if (sparseArray != null && (avatarUri = sparseArray.get(iIntValue)) != null) {
                            uri = avatarUri.getUri();
                        } else {
                            uri = null;
                        }
                        C520870KOc.LIZJ(MaterialState.UPLOAD, i4, j, iIntValue2, fileSize, uri, StringsKt__StringsKt.substringAfterLast(str2, ".", ""), MapsKt__MapsKt.emptyMap());
                        ArrayList<String> arrayList3 = arrayList2;
                        try {
                            C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
                            if (c520620KNd != null && c520620KNd.LJIIIZ() == 1) {
                                new BdFile(arrayList3.get(iIntValue)).delete();
                            }
                            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.CommentUploadUtils$uploadSingleImage$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        return Unit.INSTANCE;
                    }
                };
                try {
                    final int i4 = 0;
                    for (Object obj : listListOf) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Task taskCallInBackground = Task.callInBackground(new ACallableS109S0200000_12((C520480KMp) obj, c520900KOf, 19));
                        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
                        Intrinsics.checkNotNullExpressionValue(taskCallInBackground.continueWith(new Continuation() { // from class: X.02gD
                            @Override // bolts.Continuation
                            public final TContinuationResult then(Task<Pair<? extends String, ? extends double[]>> task) {
                                String first;
                                Intrinsics.checkNotNull(task);
                                Pair<? extends String, ? extends double[]> result = task.getResult();
                                if (result == null || (first = result.getFirst()) == null) {
                                    first = "";
                                }
                                try {
                                    kotlin.Result.m1866constructorimpl((String) arrayList2.set(i4, first));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.CommentUploadUtils$uploadSingleImage$lambda$9$lambda$8$$inlined$continueWithUi$1", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                                    kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                                c520900KOf.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(first));
                                return (TContinuationResult) Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR), "continueWith(...)");
                        i4 = i5;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.com34", "upsinim", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.d("CommentUploadUtils", String.valueOf(e.getMessage()));
                }
                i2 = 0;
            }
        }
    }

    public static Creation LJI(final String str, final boolean z, final ArrayList arrayList, final Map map, final int i, final float f, final Float f2) {
        return CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils$getCreation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Creation creation) {
                CameraShootMode cameraShootMode;
                String label;
                AlbumComposer albumComposerAlbum;
                Creation creation2 = creation;
                Intrinsics.checkNotNullParameter(creation2, "$this$creation");
                String str2 = str;
                boolean z2 = z;
                C428260Gk1 c428260Gk1LIZLLL = C520610KNc.LIZLLL();
                if (c428260Gk1LIZLLL != null && c428260Gk1LIZLLL.LIZIZ() == 0 && PoiCommentFlowOptExperiment.LIZ()) {
                    if (!Intrinsics.areEqual(str2, "images") && Intrinsics.areEqual(str2, "shoot")) {
                        label = CameraShootMode.SHOOT_MODE_PHOTO.getLabel();
                    } else {
                        label = CameraShootMode.SHOOT_MODE_CREATION_ALBUM.getLabel();
                    }
                } else {
                    if (z2) {
                        cameraShootMode = CameraShootMode.SHOOT_MODE_PHOTO;
                    } else {
                        cameraShootMode = CameraShootMode.SHOOT_MODE_QUICK;
                    }
                    label = cameraShootMode.getLabel();
                }
                creation2.setCamera(CreationDslKt.camera(new ALambdaS60S1000000_9(label, 15)));
                ArrayList<String> arrayList2 = arrayList;
                C428260Gk1 c428260Gk1LIZLLL2 = C520610KNc.LIZLLL();
                if (c428260Gk1LIZLLL2 != null && c428260Gk1LIZLLL2.LIZ() == 0 && PoiCommentFlowOptExperiment.LIZ()) {
                    albumComposerAlbum = CreationDslKt.album(new ALambdaS893S0100000_9(arrayList2, (ArrayList<String>) 276));
                } else if (C1748690vUu.LIZIZ(arrayList2)) {
                    albumComposerAlbum = CreationDslKt.album(new ALambdaS893S0100000_9(arrayList2, (ArrayList<String>) 277));
                } else {
                    albumComposerAlbum = null;
                }
                creation2.setAlbum(albumComposerAlbum);
                creation2.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9(map, (Map<String, String>) 278)));
                creation2.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS1S0111001_38(i, f, f2, z, 2)));
                creation2.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS22S2000000_12("poiAlbumFlowControlNextService", "POICommentEditorCompileAndClosePageFlowControl", 18)));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(VideoToken videoToken, String videoId, String filePath, String containerId, long j, Map extraData, Function2 callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(videoToken, "videoToken");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            objCreateFailure = new BDVideoUploader();
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.com34", "doviup", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        BDVideoUploader bDVideoUploader = (BDVideoUploader) objCreateFailure;
        if (bDVideoUploader == null) {
            callback.invoke(Boolean.FALSE, null);
            return;
        }
        LIZLLL(videoToken, bDVideoUploader, videoId, filePath);
        bDVideoUploader.setListener(LJFF(j, null, bDVideoUploader, videoId, filePath, containerId, extraData, callback));
        bDVideoUploader.start();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils$generateBDVideoUploaderListener$2] */
    public static CommentUploadUtils$generateBDVideoUploaderListener$2 LJFF(final long j, final C520480KMp c520480KMp, final BDVideoUploader uploader, final String videoId, final String filePath, final String containerId, final Map extraData, final Function2 callback) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new BDVideoUploaderListener() { // from class: com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils$generateBDVideoUploaderListener$2
            public long LIZ = -1;

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final /* bridge */ /* synthetic */ String getStringFromExtern(int i) {
                return null;
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onLog(int i, int i2, String info) {
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onUploadVideoStage(int i, long j2) {
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final int videoUploadCheckNetState(int i, int i2) {
                return 0;
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onNotify(int i, long j2, BDVideoInfo info) {
                String str;
                Intrinsics.checkNotNullParameter(info, "info");
                C520480KMp c520480KMp2 = c520480KMp;
                if (c520480KMp2 == null || (str = c520480KMp2.LIZIZ) == null) {
                    str = filePath;
                }
                if (i == 0) {
                    UploadVideoApi uploadVideoApi = (UploadVideoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(UploadVideoApi.class);
                    String mVideoId = info.mVideoId;
                    Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
                    uploadVideoApi.getVideoDetail(mVideoId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS1S3100100_12(j, (long) str, videoId, (String) callback, (Function2<? super Boolean, ? super LifeVideoResponse, Unit>) containerId, (String) 0), 83), new AConsumerS99S0100000_12((Function1) new ALambdaS1S3100100_12(j, (long) str, videoId, containerId, (String) callback, (Function2<? super Boolean, ? super LifeVideoResponse, Unit>) 1), 83));
                    uploader.close();
                    return;
                }
                if (i == 2) {
                    CommentUploadUtils.LJIIJJI(null, j, str, videoId, 0);
                    CommentUploadUtils.LJIIZILJ(videoId, str, containerId, "video upload fail");
                    uploader.close();
                } else {
                    if (i == 1) {
                        long j3 = info.mProgress;
                        if (j3 == this.LIZ) {
                            return;
                        }
                        this.LIZ = j3;
                        CommentUploadUtils.LJIILIIL((int) j3, "poiFileUploadProgress", videoId, containerId, extraData);
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    CommentUploadUtils.LJIIJJI(null, j, str, videoId, -999);
                    CommentUploadUtils.LIZ.remove(videoId);
                }
            }
        };
    }
}
