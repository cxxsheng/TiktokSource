package com.bytedance.ies.ugc.aweme.hangout.cache;

import X.AbstractC1632670sTm;
import X.C105Y;
import X.C1632680sTn;
import X.C1893990zHG;
import X.C1972707hK;
import X.C2227308hI;
import X.C422290GaO;
import X.C996940bwP;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutColdStartPlaceholderAB;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.image.experiment.ABHangoutHistoryCustomCache;
import io.reactivex.Observable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.LambdaObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS48S0000100_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class HangoutFeedHistoryManager {
    public static final HangoutFeedHistoryManager LIZ = new HangoutFeedHistoryManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(21));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(42));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(41));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(43));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(44));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(22));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(40));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(45));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(39));
    public static List<? extends Aweme> LJIIJ;

    /* loaded from: classes53.dex */
    public static final class DiskData {

        @SerializedName("response_list")
        public final List<HangoutFeedListResponse> responses;

        public final DiskData copy(List<HangoutFeedListResponse> list) {
            return new DiskData(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DiskData) && Intrinsics.areEqual(this.responses, ((DiskData) obj).responses);
        }

        public int hashCode() {
            List<HangoutFeedListResponse> list = this.responses;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DiskData(responses=");
            sb.append(this.responses);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<HangoutFeedListResponse> getResponses() {
            return this.responses;
        }

        public DiskData() {
            this(CollectionsKt__CollectionsKt.emptyList());
        }

        public DiskData(List<HangoutFeedListResponse> list) {
            this.responses = list;
        }
    }

    public static void LJ() {
        if (!((AtomicBoolean) LIZLLL.getValue()).get()) {
            return;
        }
        C1632680sTn c1632680sTn = new C1632680sTn();
        AbstractC1632670sTm abstractC1632670sTm = (AbstractC1632670sTm) ((AtomicReference) LJ.getValue()).getAndSet(c1632680sTn);
        if (abstractC1632670sTm != null) {
            abstractC1632670sTm.dispose();
        }
        Observable map = Observable.just(0).map(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(6), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        CommonUtilsKt.LJJIFFI(map).subscribe(c1632680sTn);
    }

    public static boolean LIZLLL(Uri uri) {
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        if (ABHangoutHistoryCustomCache.LIZ().getEnable()) {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("hangout_history_image_cache");
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestBuild, null);
        if (imageRequestBuild.getCacheChoice() == ImageRequest.CacheChoice.CUSTOM) {
            FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequestBuild.getCustomCacheName());
            if (fileCache != null) {
                return fileCache.hasKey(encodedCacheKey);
            }
            return false;
        }
        return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(encodedCacheKey);
    }

    public static boolean LIZ(List list) {
        List<Aweme> feedList;
        Aweme aweme;
        UrlModel urlModel;
        List<String> urlList;
        String str;
        HangoutFeedListResponse hangoutFeedListResponse = (HangoutFeedListResponse) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (hangoutFeedListResponse == null || (feedList = hangoutFeedListResponse.getFeedList()) == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(feedList, 0)) == null || (urlModel = C996940bwP.LIZIZ(aweme).LIZ) == null || (urlList = urlModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) == null || str.length() == 0) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("x-expires");
            if (queryParameter != null) {
                long j = Long.parseLong(queryParameter);
                long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) + 2;
                HangoutFeedHistoryManager hangoutFeedHistoryManager = LIZ;
                if (j > seconds) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkExpiresAvailable: notExpired, expiresTime=");
                    sb.append(j);
                    C105Y.LIZ(hangoutFeedHistoryManager, StringBuilderCache.release(sb));
                    return true;
                }
                Intrinsics.checkNotNull(uri);
                if (!LIZLLL(uri)) {
                    C105Y.LIZIZ(hangoutFeedHistoryManager, new ALambdaS48S0000100_37(j, 0));
                    return false;
                }
                C105Y.LIZIZ(hangoutFeedHistoryManager, new ALambdaS48S0000100_37(j, 1));
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.ca.han5", "chexp22ava", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam r7, kotlin.coroutines.Continuation<? super com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$1
            if (r0 == 0) goto L39
            r5 = r8
            com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$1 r5 = (com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L39
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L23
            if (r0 != r3) goto L3f
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            return r1
        L23:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$response$1 r1 = new com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$response$1
            r0 = 0
            r1.<init>(r7, r0)
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L22
            return r4
        L39:
            com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$1 r5 = new com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$1
            r5.<init>(r6, r8)
            goto L12
        L3f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager.LIZIZ(com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static HangoutFeedListResponse LIZJ(String str, boolean z) {
        Object objCreateFailure;
        String stringJustDisk;
        DiskData diskData;
        List<HangoutFeedListResponse> responses;
        ((AtomicBoolean) LIZJ.getValue()).compareAndSet(true, false);
        Object obj = null;
        try {
            stringJustDisk = HangoutUtilsKt.LIZ().getStringJustDisk("hangout_feed_history", null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.ca.han5", "gdfdis3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (stringJustDisk == null || stringJustDisk.length() == 0 || (diskData = (DiskData) ((Gson) LIZIZ.getValue()).fromJson(stringJustDisk, DiskData.class)) == null || (responses = diskData.getResponses()) == null || responses.isEmpty()) {
            return null;
        }
        if (z && !LIZ(responses)) {
            HangoutUtilsKt.LIZ().storeStringJustDisk("hangout_feed_history", "");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (HangoutFeedListResponse hangoutFeedListResponse : responses) {
            List<Aweme> feedList = hangoutFeedListResponse.getFeedList();
            if (feedList != null) {
                int i = 0;
                for (Object obj2 : feedList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj2;
                    String aid = aweme.getAid();
                    if (aid != null && aid.length() != 0) {
                        arrayList.add(aweme);
                        aweme.setHangoutClientExtra(new HangoutClientExtra(6, hangoutFeedListResponse.getLocalTime(), 28));
                        aweme.setRequestId(hangoutFeedListResponse.getRequestId());
                        if (!StringsKt__StringsKt.isBlank(hangoutFeedListResponse.getRequestId())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(aid);
                            sb.append("39");
                            RequestIdService.LJ().LIZJ(i, StringBuilderCache.release(sb), hangoutFeedListResponse.getRequestId());
                        }
                        C1972707hK.LIZ.LJII(hangoutFeedListResponse.getLogPb(), hangoutFeedListResponse.getRequestId());
                        if (((AtomicBoolean) LIZLLL.getValue()).get()) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(C996940bwP.LIZIZ(aweme).LIZ));
                            Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
                            C1893990zHG.LIZ(lightenImageRequestBuilderLoad, true);
                            lightenImageRequestBuilderLoad.callerId(str);
                            lightenImageRequestBuilderLoad.LJJJJZI = true;
                            lightenImageRequestBuilderLoad.loadBitmap(new C422290GaO() { // from class: X.14LQ
                                @Override // X.C422290GaO, com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th2) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("preloadCover onFailed: throwable=");
                                    sb2.append(th2);
                                    C105Y.LIZ(this, StringBuilderCache.release(sb2));
                                    if ((th2 instanceof CronetIOException) && ((CronetIOException) th2).getStatusCode() == 403) {
                                        HangoutFeedHistoryManager hangoutFeedHistoryManager = HangoutFeedHistoryManager.LIZ;
                                        if (((AtomicBoolean) HangoutFeedHistoryManager.LJIIIZ.getValue()).compareAndSet(true, false)) {
                                            C105Y.LIZ(this, "preloadCover onFailed: clearDisk by expired");
                                            HangoutUtilsKt.LIZ().storeStringJustDisk("hangout_feed_history", "");
                                        }
                                    }
                                }
                            });
                        }
                    }
                    i = i2;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ((AtomicBoolean) LIZJ.getValue()).compareAndSet(false, true);
        objCreateFailure = new HangoutFeedListResponse(arrayList, 0, null, null, 6, 0L);
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (HangoutFeedListResponse) obj;
    }

    public static void LJFF(RequestType requestType, HangoutFeedListResponse response) {
        List<Aweme> feedList;
        String aid;
        Intrinsics.checkNotNullParameter(response, "response");
        if (HangoutColdStartPlaceholderAB.LIZ.getType() == 1) {
            if (requestType == RequestType.REFRESH) {
                ((CopyOnWriteArrayList) LJFF.getValue()).clear();
                ((AtomicInteger) LJII.getValue()).getAndSet(0);
            }
            if (((AtomicInteger) LJII.getValue()).get() >= ((Number) LJI.getValue()).intValue() || (feedList = response.getFeedList()) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Aweme aweme : feedList) {
                Lazy lazy = LJII;
                if (((AtomicInteger) lazy.getValue()).get() >= ((Number) LJI.getValue()).intValue()) {
                    break;
                }
                if (aweme.getAwemeType() != 126 && (aid = aweme.getAid()) != null && aid.length() != 0 && aweme.getAwemeType() != 145 && !HangoutUtilsKt.LJIIIZ(aweme)) {
                    ((AtomicInteger) lazy.getValue()).addAndGet(1);
                    arrayList.add(aweme);
                    if (ABHangoutHistoryCustomCache.LIZ().getEnable()) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(C996940bwP.LIZIZ(aweme).LIZ));
                        lightenImageRequestBuilderLoad.callerId("homepage_hangout_placeholder_download");
                        C1893990zHG.LIZ(lightenImageRequestBuilderLoad, false);
                        lightenImageRequestBuilderLoad.loadBitmap(new C422290GaO() { // from class: X.14LR
                            @Override // X.C422290GaO, com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("downloadCover onFailed: throwable=");
                                sb.append(th);
                                C105Y.LIZ(this, StringBuilderCache.release(sb));
                            }
                        });
                    }
                }
            }
            ((CopyOnWriteArrayList) LJFF.getValue()).add(response.copy(arrayList, response.hasMore, response.logPb, null, response.sourceType, response.localTime));
            if (((AtomicInteger) LJII.getValue()).get() < ((Number) LJI.getValue()).intValue()) {
                return;
            }
            LambdaObserver lambdaObserver = new LambdaObserver(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(8), 6), new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(9), 6), Functions.LIZJ, Functions.LIZLLL);
            LambdaObserver lambdaObserver2 = (LambdaObserver) ((AtomicReference) LJIIIIZZ.getValue()).getAndSet(lambdaObserver);
            if (lambdaObserver2 != null) {
                lambdaObserver2.dispose();
            }
            ((AtomicBoolean) LJIIIZ.getValue()).compareAndSet(true, false);
            Observable map = Observable.just(0).map(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(7), 2));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            CommonUtilsKt.LJJIFFI(map).subscribe(lambdaObserver);
        }
    }
}
