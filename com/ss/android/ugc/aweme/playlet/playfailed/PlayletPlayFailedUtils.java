package com.ss.android.ugc.aweme.playlet.playfailed;

import X.C1680050tiC;
import X.C1691390u0U;
import X.C2318408vz;
import X.InterfaceC1678770tg8;
import Y.AConsumerS106S0100000_19;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.api.PaymentApi;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.EntVideoDetailStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS82S0201000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class PlayletPlayFailedUtils {
    public static final Map<String, Integer> LIZ = new LinkedHashMap();
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();
    public static final Map<String, Integer> LIZJ = new LinkedHashMap();
    public static final List<InterfaceC1678770tg8> LIZLLL = new ArrayList();
    public static Disposable LJ;
    public static Disposable LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class RightType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RightType[] $VALUES;
        public static final RightType LONG_TERM_RIGHT;
        public static final RightType NO_RIGHT;
        public static final RightType TEMPORARY_RIGHT;

        public static EnumEntries<RightType> getEntries() {
            return $ENTRIES;
        }

        public static RightType[] values() {
            return (RightType[]) $VALUES.clone();
        }

        static {
            RightType rightType = new RightType("NO_RIGHT", 0);
            NO_RIGHT = rightType;
            RightType rightType2 = new RightType("TEMPORARY_RIGHT", 1);
            TEMPORARY_RIGHT = rightType2;
            RightType rightType3 = new RightType("LONG_TERM_RIGHT", 2);
            LONG_TERM_RIGHT = rightType3;
            RightType[] rightTypeArr = {rightType, rightType2, rightType3};
            $VALUES = rightTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(rightTypeArr);
        }

        public static RightType valueOf(String str) {
            return (RightType) Enum.valueOf(RightType.class, str);
        }

        public RightType(String str, int i) {
        }
    }

    public static void LJI(String str) {
        ALog.i("PlayletPlayFailedUtils", str);
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme != null && aweme.isSeriesAweme()) {
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct != null && entertainmentProductStruct.isChargeVideoOrigin) {
                return true;
            }
            EntVideoDetailStruct entVideoDetailStruct = aweme.entVideoDetail;
            if (entVideoDetailStruct != null && entVideoDetailStruct.isEntEncryptVideo) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            r2 = 1
            r8 = 0
            if (r9 != 0) goto Lc
            com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils$RightType r1 = com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils.RightType.NO_RIGHT
        L6:
            com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils$RightType r0 = com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils.RightType.TEMPORARY_RIGHT
            if (r1 != r0) goto Lb
            r2 = 0
        Lb:
            return r2
        Lc:
            com.ss.ugc.aweme.ItemEntRightInfo r0 = r9.entRightInfo
            if (r0 == 0) goto L7d
            java.util.List<com.ss.ugc.aweme.ItemEntRightDetail> r0 = r0.entRights
            if (r0 == 0) goto L7d
            java.util.Iterator r7 = r0.iterator()
            r6 = 0
            r5 = 0
        L1a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r3 = r7.next()
            com.ss.ugc.aweme.ItemEntRightDetail r3 = (com.ss.ugc.aweme.ItemEntRightDetail) r3
            int r0 = r3.rightStatus
            if (r0 != r2) goto L1a
            r0 = 4
            java.lang.Integer[] r4 = new java.lang.Integer[r0]
            com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType r0 = com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType.IAA_PERSONAL_FREE
            int r0 = r0.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4[r8] = r0
            com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType r0 = com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType.IAP_PERSONAL_FREE
            int r0 = r0.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4[r2] = r0
            com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType r0 = com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType.NEW_IAA_FREE
            int r0 = r0.getValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 2
            r4[r0] = r1
            com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType r0 = com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType.SYNCHYSIS_IAAFREE
            int r0 = r0.getValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 3
            r4[r0] = r1
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r4)
            int r0 = r3.rightType
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L71
            r5 = 1
            goto L1a
        L71:
            r6 = 1
            goto L1a
        L73:
            if (r6 == 0) goto L78
            com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils$RightType r1 = com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils.RightType.LONG_TERM_RIGHT
            goto L6
        L78:
            if (r5 == 0) goto L7d
            com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils$RightType r1 = com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils.RightType.TEMPORARY_RIGHT
            goto L6
        L7d:
            com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils$RightType r1 = com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils.RightType.NO_RIGHT
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static boolean LIZLLL(Aweme aweme, String logFrom) {
        Video video;
        Intrinsics.checkNotNullParameter(logFrom, "logFrom");
        if (LIZIZ(aweme) && aweme != null && (video = aweme.getVideo()) != null) {
            Long lValueOf = Long.valueOf(video.cdnUrlExpired);
            if (lValueOf.longValue() > 0) {
                long jLongValue = lValueOf.longValue();
                Long lValueOf2 = Long.valueOf(aweme.getCreateTime());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(logFrom);
                sb.append('_');
                sb.append(aweme.getAid());
                return LIZJ(jLongValue, lValueOf2, StringBuilderCache.release(sb));
            }
        }
        return true;
    }

    public static void LJ(int i, List list) {
        Disposable disposableSubscribe;
        Observable<BatchDetailList> observableSubscribeOn;
        int size = list.size();
        if (size <= 0) {
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = size;
        int i2 = i + 10;
        if (i2 < size) {
            intRef.element = i2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRequestData: startIndex=");
        sb.append(i);
        sb.append(", endIndex=");
        sb.append(intRef.element);
        sb.append(", requestAids=");
        sb.append(list.subList(i, intRef.element));
        LJI(StringBuilderCache.release(sb));
        List listSubList = list.subList(i, intRef.element);
        PaymentApi.LIZ.getClass();
        Observable<BatchDetailList> observableObserveOn = C2318408vz.LIZ().queryMultiAweme(listSubList.toString()).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
            disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS82S0201000_33(intRef, (Ref.IntRef) size, (int) list, (List<String>) 15), 185));
        } else {
            disposableSubscribe = null;
        }
        LJ = disposableSubscribe;
    }

    public static void LJFF(int i, List list) {
        long jLongValue;
        int size = list.size();
        if (size <= 0) {
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = size;
        int i2 = i + 5;
        if (i2 < size) {
            intRef.element = i2;
        }
        StringBuilder sb = new StringBuilder("doRequestTemporaryData: startIndex=");
        sb.append(i);
        sb.append(", endIndex=");
        sb.append(intRef.element);
        sb.append(", requestAids=");
        List<Pair> listSubList = list.subList(i, intRef.element);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
        for (Pair pair : listSubList) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) pair.getFirst());
            sb2.append(": ");
            sb2.append(((Aweme) pair.getSecond()).getAid());
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList);
        LJI(sb.toString());
        for (Pair pair2 : list.subList(i, intRef.element)) {
            String str = (String) pair2.getFirst();
            Aweme aweme = (Aweme) pair2.getSecond();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("doRequestTemporarySingleData, eventType=");
            sb3.append(str);
            sb3.append(", aweme=");
            sb3.append(aweme.getAid());
            LJI(StringBuilderCache.release(sb3));
            if (NetworkStateManager.getInstance().LIZ()) {
                String seriesId = aweme.getSeriesId();
                Long lValueOf = Long.valueOf(aweme.getSeriesCurrentEpisode());
                if (lValueOf.longValue() >= 0) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
                PlayletDetailApi.Companion.LIZ(PlayletDetailApi.LIZ).getPlayletListAweme(seriesId, jLongValue - 1, 1, 2, "default", str, 1, jLongValue, 0, null, 0, null, 0L, 0, 0, null, null, null, null, null, null, null, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PlayletList>() { // from class: X.0tg7
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("doRequestTemporarySingleData, onError: ");
                        sb4.append(p0);
                        PlayletPlayFailedUtils.LJI(StringBuilderCache.release(sb4));
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(PlayletList playletList) {
                        Aweme aweme2;
                        PlayletList list2 = playletList;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        List<Aweme> list3 = list2.awemeList;
                        if (list3 != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            if (!PlayletPlayFailedRefreshSettings.LIZ().LIZIZ() || PlayletPlayFailedUtils.LIZLLL(aweme2, "after_feed_temporary_request_check")) {
                                arrayList2.add(aweme2);
                            }
                            Iterator it = ((ArrayList) PlayletPlayFailedUtils.LIZLLL).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1678770tg8) it.next()).LIZ(arrayList2);
                            }
                            AwemeService.LJIJI().LJIILJJIL(aweme2, aweme2.getAid());
                        }
                    }
                });
            }
        }
        if (intRef.element < size - 1) {
            Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS485S0200000_12(list, (List<? extends Pair<String, ? extends Aweme>>) intRef, (Ref.IntRef) 229), 185));
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.util.List] */
    public static void LJII(FeedParam feedParam, Map extra) {
        String methodName;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!((Boolean) PlayletPlayFailedRefreshSettings.LIZLLL.getValue()).booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshMultiData, called from ");
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        Intrinsics.checkNotNull(stackTrace);
        int length = stackTrace.length;
        int i = 0;
        while (true) {
            if (i < length) {
                String methodName2 = stackTrace[i].getMethodName();
                Intrinsics.checkNotNullExpressionValue(methodName2, "getMethodName(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) methodName2, (CharSequence) "refreshMultiData", false, 2, (Object) null)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int i2 = i + 1;
        if (i2 != 0 && i2 < stackTrace.length) {
            methodName = stackTrace[i2].getMethodName();
            Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
        } else {
            methodName = "Unknown";
        }
        sb.append(methodName);
        LJI(StringBuilderCache.release(sb));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        ArrayList arrayList = new ArrayList();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Iterator it = ((ArrayList) LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC1678770tg8 interfaceC1678770tg8 = (InterfaceC1678770tg8) it.next();
            C1680050tiC c1680050tiCLIZIZ = interfaceC1678770tg8.LIZIZ();
            ((List) objectRef.element).addAll(c1680050tiCLIZIZ.LIZ);
            Iterator<T> it2 = c1680050tiCLIZIZ.LIZIZ.iterator();
            while (it2.hasNext()) {
                arrayList.add(TuplesKt.to(interfaceC1678770tg8.getEnterFrom(), it2.next()));
            }
            if (Intrinsics.areEqual(interfaceC1678770tg8.getEnterFrom(), "others_homepage")) {
                booleanRef.element = true;
            }
        }
        objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.distinct((Iterable) objectRef.element));
        StringBuilder sb2 = new StringBuilder("refreshMultiData, targetAidList=");
        sb2.append(objectRef.element);
        sb2.append(", targetTemporaryAidList=");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Pair pair = (Pair) it3.next();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((String) pair.getFirst());
            sb3.append(": ");
            sb3.append(((Aweme) pair.getSecond()).getAid());
            arrayList2.add(StringBuilderCache.release(sb3));
        }
        sb2.append(arrayList2);
        LJI(sb2.toString());
        extra.put("target_aid_list", objectRef.element.toString());
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Pair pair2 = (Pair) it4.next();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((String) pair2.getFirst());
            sb4.append(": ");
            sb4.append(((Aweme) pair2.getSecond()).getAid());
            arrayList3.add(StringBuilderCache.release(sb4));
        }
        extra.put("target_temporary_aid_list", arrayList3.toString());
        if (PlayletPlayFailMonitorEnable.LIZ()) {
            C1691390u0U.LJFF(null, feedParam, extra, "897_load_feed_data", "monitorLoadFeedData", true);
        }
        if (((List) objectRef.element).size() > 0 || arrayList.size() > 0) {
            Disposable disposable = LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            LJFF = Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS235S0300000_12(objectRef, (Ref.ObjectRef<List<String>>) arrayList, (List<Pair<String, Aweme>>) booleanRef, (Ref.BooleanRef) 47), 185));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(long r16, java.lang.Long r18, java.lang.String r19) {
        /*
            java.lang.String r0 = "logFrom"
            r12 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.13Sv r0 = X.C01VX.LIZ()
            com.ss.android.ugc.aweme.simkit.ISimKitConfig r0 = r0.getConfig()
            com.ss.android.ugc.aweme.simkit.api.ICommonConfig r2 = r0.getCommonConfig()
            X.13Sv r0 = X.C01VX.LIZ()
            com.ss.android.ugc.aweme.simkit.ISimKitConfig r0 = r0.getConfig()
            com.ss.android.ugc.aweme.video.config.IPlayerExperiment r1 = r0.getSimPlayerExperiment()
            r0 = 1
            if (r2 == 0) goto Lbc
            if (r1 == 0) goto Lbc
            int r0 = r2.getDefaultCDNTimeoutTime()
            long r8 = (long) r0
            long r4 = r1.cdnUrlExpiredOffset()
            boolean r15 = r1.enableCdnUrlExpiredExperiment()
            long r2 = com.bytedance.android.livesdk.utils.TimeUtil.LIZJ()
            long r0 = java.lang.System.currentTimeMillis()
            r13 = 0
            r6 = r16
            int r10 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            r11 = 1000(0x3e8, float:1.401E-42)
            if (r10 <= 0) goto L9b
            if (r15 == 0) goto L9b
            long r8 = (long) r11
            long r13 = r2 / r8
            long r10 = r6 + r4
            kotlin.Lazy r8 = com.ss.android.ugc.aweme.exp.PlayletCdnExpiredSoonExp.LIZ
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            long r8 = (long) r8
            long r10 = r10 - r8
            int r8 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r8 < 0) goto Lba
        L5c:
            r9 = 1
        L5d:
            java.lang.StringBuilder r10 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r8 = "checkPlayAddrAvailable["
            r10.append(r8)
            r10.append(r12)
            java.lang.String r8 = "], isCdnExpired:"
            r10.append(r8)
            r10.append(r9)
            java.lang.String r8 = ", cdnUrlExpiredTime:"
            r10.append(r8)
            r10.append(r6)
            java.lang.String r6 = ", currentClientTime:"
            r10.append(r6)
            r10.append(r0)
            java.lang.String r0 = ", currentNtpTime:"
            r10.append(r0)
            r10.append(r2)
            java.lang.String r0 = ", cdnUrlExpiredOffset:"
            r10.append(r0)
            r10.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r10)
            LJI(r0)
            r0 = r9 ^ 1
            return r0
        L9b:
            if (r18 == 0) goto Lba
            r18.longValue()
            long r15 = r18.longValue()
            long r13 = r2 - r15
            kotlin.Lazy r10 = com.ss.android.ugc.aweme.exp.PlayletCdnExpiredSoonExp.LIZ
            java.lang.Object r10 = r10.getValue()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r10 = r10 * r11
            long r10 = (long) r10
            long r8 = r8 - r10
            int r10 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r10 < 0) goto Lba
            goto L5c
        Lba:
            r9 = 0
            goto L5d
        Lbc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils.LIZJ(long, java.lang.Long, java.lang.String):boolean");
    }
}
