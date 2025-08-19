package com.bytedance.user.engagement.hw.search.donate.service.impl;

import X.C440780HAb;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463210HzI;
import X.C463490Hzk;
import X.C463520Hzn;
import X.C463540Hzp;
import X.C463560Hzr;
import X.C463580Hzt;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.hw.search.BdIndexData;
import com.bytedance.user.engagement.hw.search.DonationBatch;
import com.bytedance.user.engagement.hw.search.donate.model.DonationType;
import com.bytedance.user.engagement.hw.search.donate.model.ServerCommandType;
import com.huawei.nb.searchmanager.client.connect.ServiceConnectCallback;
import com.huawei.searchabilitymanager.client.SearchClientUtils;
import com.huawei.searchabilitymanager.client.SearchServiceAbility;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class HwFusionSearchServiceImpl {
    public static final HwFusionSearchServiceImpl LIZ = new HwFusionSearchServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(115));

    public static SearchServiceAbility LJ() {
        return (SearchServiceAbility) LIZIZ.getValue();
    }

    public final boolean LJFF() {
        try {
            C463080Hz5.LIZ("HwFusionSearchServiceImpl", "[isSupportHwSearch]");
            LJ();
            C463210HzI c463210HzI = C463110Hz8.LIZIZ;
            Intrinsics.checkNotNull(c463210HzI);
            return SearchClientUtils.isSupportHwSearchService(c463210HzI.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.hw.sea.don.se.im.hwf", "issuphwsea", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("HwFusionSearchServiceImpl", "isSupportHwSearch is false because exception ", th);
            return false;
        }
    }

    public final void LIZ(final Function3<? super Integer, ? super String, ? super Long, Unit> function3) {
        if (!LJFF()) {
            function3.invoke(1, "device_not_support", -1L);
            return;
        }
        if (LJ().hasConnected()) {
            function3.invoke(0, "success", -1L);
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LJ().connect(new ServiceConnectCallback() { // from class: com.bytedance.user.engagement.hw.search.donate.service.impl.HwFusionSearchServiceImpl$connectWithHw$1
            @Override // com.huawei.nb.searchmanager.client.connect.ServiceConnectCallback
            public final void onConnect() {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HwFusionSearchServiceImpl$connectWithHw$1$onConnect$1(atomicBoolean, jCurrentTimeMillis, function3, null), 2, null);
            }

            @Override // com.huawei.nb.searchmanager.client.connect.ServiceConnectCallback
            public final void onDisconnect() {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HwFusionSearchServiceImpl$connectWithHw$1$onDisconnect$1(atomicBoolean, jCurrentTimeMillis, function3, null), 2, null);
            }
        });
        C440780HAb.LIZIZ().LIZJ(new Runnable() { // from class: X.0Hzo
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AtomicBoolean hasCallback = atomicBoolean;
                long j = jCurrentTimeMillis;
                Function3 callback = function3;
                Intrinsics.checkNotNullParameter(hasCallback, "$hasCallback");
                Intrinsics.checkNotNullParameter(callback, "$callback");
                if (hasCallback.compareAndSet(false, true)) {
                    C463080Hz5.LIZ("HwFusionSearchServiceImpl", "[onConnectHwTimeOut]hasCallback is false");
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                    C463420Hzd.a.LJJI(3, jCurrentTimeMillis2, "time_out");
                    callback.invoke(3, "time_out", Long.valueOf(jCurrentTimeMillis2));
                    return;
                }
                C463080Hz5.LIZ("HwFusionSearchServiceImpl", "[onConnectHwTimeOut]hasCallback is true");
            }
        }, 15000L);
    }

    public final void LIZIZ(final DonationBatch donationBatch, final String requestSource, final Function1<? super C463520Hzn, Unit> callback) {
        Intrinsics.checkNotNullParameter(donationBatch, "donationBatch");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C463580Hzt.LJ(donationBatch)) {
            callback.invoke(new C463520Hzn(true, C463580Hzt.LIZ(donationBatch), "cur batch from server is empty", "", 0, 0, 0, true, System.currentTimeMillis()));
        } else {
            LIZ(new Function3<Integer, String, Long, Unit>() { // from class: com.bytedance.user.engagement.hw.search.donate.service.impl.HwFusionSearchServiceImpl$donation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Long l) throws JSONException, ParseException {
                    int i;
                    boolean zBooleanValue;
                    int i2;
                    int iIntValue = num.intValue();
                    String msg = str;
                    l.longValue();
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (iIntValue == 0) {
                        Function1<C463520Hzn, Unit> function1 = callback;
                        DonationBatch donationBatch2 = donationBatch;
                        String str2 = requestSource;
                        HwFusionSearchServiceImpl hwFusionSearchServiceImpl = HwFusionSearchServiceImpl.LIZ;
                        int iInitDonationEnv = HwFusionSearchServiceImpl.LJ().initDonationEnv("application");
                        if (iInitDonationEnv <= 0) {
                            function1.invoke(new C463520Hzn(false, C463580Hzt.LIZ(donationBatch2), Intrinsics.stringPlus("initDonationEnv failed,result is ", Integer.valueOf(iInitDonationEnv)), "", 0, 0, 0, false, System.currentTimeMillis()));
                        } else {
                            Intrinsics.checkNotNullParameter(donationBatch2, "<this>");
                            Boolean bool = donationBatch2.delete_all;
                            if (bool == null) {
                                zBooleanValue = false;
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                            if (zBooleanValue) {
                                C463080Hz5.LIZ("HwFusionSearchServiceImpl", "delete_all is true,delete all data");
                                boolean zDeleteAll = HwFusionSearchServiceImpl.LJ().deleteAll();
                                C463080Hz5.LIZ("HwFusionSearchServiceImpl", Intrinsics.stringPlus("delete all data result is ", Boolean.valueOf(zDeleteAll)));
                                if (zDeleteAll) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                            } else {
                                i2 = 0;
                            }
                            DonationType donationType = DonationType.Delete;
                            List<BdIndexData> list = donationBatch2.delete;
                            Intrinsics.checkNotNullExpressionValue(list, "donationBatch.delete");
                            String str3 = donationBatch2.extra;
                            Intrinsics.checkNotNullExpressionValue(str3, "donationBatch.extra");
                            C463540Hzp c463540HzpLIZJ = HwFusionSearchServiceImpl.LIZJ(str2, donationType, list, str3, new HwFusionSearchServiceImpl$donation$doOnConnect$deleteResult$1(HwFusionSearchServiceImpl.LJ()));
                            DonationType donationType2 = DonationType.Update;
                            List<BdIndexData> list2 = donationBatch2.update;
                            Intrinsics.checkNotNullExpressionValue(list2, "donationBatch.update");
                            String str4 = donationBatch2.extra;
                            Intrinsics.checkNotNullExpressionValue(str4, "donationBatch.extra");
                            C463540Hzp c463540HzpLIZJ2 = HwFusionSearchServiceImpl.LIZJ(str2, donationType2, list2, str4, new HwFusionSearchServiceImpl$donation$doOnConnect$updateResult$1(HwFusionSearchServiceImpl.LJ()));
                            DonationType donationType3 = DonationType.Insert;
                            List<BdIndexData> list3 = donationBatch2.insert;
                            Intrinsics.checkNotNullExpressionValue(list3, "donationBatch.insert");
                            String str5 = donationBatch2.extra;
                            Intrinsics.checkNotNullExpressionValue(str5, "donationBatch.extra");
                            C463540Hzp c463540HzpLIZJ3 = HwFusionSearchServiceImpl.LIZJ(str2, donationType3, list3, str5, new HwFusionSearchServiceImpl$donation$doOnConnect$insertResult$1(HwFusionSearchServiceImpl.LJ()));
                            function1.invoke(new C463520Hzn(true, CollectionsKt__CollectionsKt.mutableListOf(c463540HzpLIZJ3, c463540HzpLIZJ2, c463540HzpLIZJ), "", "", c463540HzpLIZJ.LIZJ() + c463540HzpLIZJ2.LIZJ() + c463540HzpLIZJ3.LIZJ(), c463540HzpLIZJ.LIZ() + c463540HzpLIZJ2.LIZ() + c463540HzpLIZJ3.LIZ(), i2, false, System.currentTimeMillis()));
                        }
                    } else {
                        C463490Hzk c463490Hzk = C463490Hzk.a;
                        DonationBatch donationBatch3 = donationBatch;
                        String donationSource = requestSource;
                        c463490Hzk.getClass();
                        Intrinsics.checkNotNullParameter(donationBatch3, "donationBatch");
                        Intrinsics.checkNotNullParameter(donationSource, "donationSource");
                        Intrinsics.checkNotNullExpressionValue(donationBatch3.delete, "donationBatch.delete");
                        if (!r5.isEmpty()) {
                            DonationType donationType4 = DonationType.Delete;
                            List<BdIndexData> list4 = donationBatch3.delete;
                            Intrinsics.checkNotNullExpressionValue(list4, "donationBatch.delete");
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                            Iterator<T> it = list4.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((BdIndexData) it.next()).unique_identifier);
                            }
                            String str6 = donationBatch3.extra;
                            Intrinsics.checkNotNullExpressionValue(str6, "donationBatch.extra");
                            c463490Hzk.LJJ(iIntValue, msg, donationType4, arrayList, str6, donationSource);
                        }
                        Intrinsics.checkNotNullExpressionValue(donationBatch3.update, "donationBatch.update");
                        if (!r5.isEmpty()) {
                            DonationType donationType5 = DonationType.Update;
                            List<BdIndexData> list5 = donationBatch3.update;
                            Intrinsics.checkNotNullExpressionValue(list5, "donationBatch.update");
                            i = 10;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                            Iterator<T> it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((BdIndexData) it2.next()).unique_identifier);
                            }
                            String str7 = donationBatch3.extra;
                            Intrinsics.checkNotNullExpressionValue(str7, "donationBatch.extra");
                            c463490Hzk.LJJ(iIntValue, msg, donationType5, arrayList2, str7, donationSource);
                        } else {
                            i = 10;
                        }
                        Intrinsics.checkNotNullExpressionValue(donationBatch3.insert, "donationBatch.insert");
                        if (!r4.isEmpty()) {
                            DonationType donationType6 = DonationType.Insert;
                            List<BdIndexData> list6 = donationBatch3.insert;
                            Intrinsics.checkNotNullExpressionValue(list6, "donationBatch.insert");
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, i));
                            Iterator<T> it3 = list6.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(((BdIndexData) it3.next()).unique_identifier);
                            }
                            String str8 = donationBatch3.extra;
                            Intrinsics.checkNotNullExpressionValue(str8, "donationBatch.extra");
                            c463490Hzk.LJJ(iIntValue, msg, donationType6, arrayList3, str8, donationSource);
                        }
                        callback.invoke(new C463520Hzn(false, C463580Hzt.LIZ(donationBatch), msg, "", 0, C463580Hzt.LJFF(donationBatch), 0, false, System.currentTimeMillis()));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LIZLLL(ServerCommandType commandType, final String uniqueIdentifier, final String extra) throws JSONException {
        final DonationType donationType;
        Intrinsics.checkNotNullParameter(commandType, "commandType");
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[executeServerCommand]commandType:");
        sb.append(commandType);
        sb.append(", uniqueIdentifier:");
        sb.append(uniqueIdentifier);
        C463080Hz5.LIZ("HwFusionSearchServiceImpl", StringBuilderCache.release(sb));
        if (commandType == ServerCommandType.DeleteAll || (commandType == ServerCommandType.DeleteItem && !TextUtils.isEmpty(uniqueIdentifier))) {
            int i = C463560Hzr.LIZ[commandType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                } else {
                    donationType = DonationType.Delete;
                }
            } else {
                donationType = DonationType.DeleteAll;
            }
            LIZ(new Function3<Integer, String, Long, Unit>() { // from class: com.bytedance.user.engagement.hw.search.donate.service.impl.HwFusionSearchServiceImpl$executeServerCommand$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Long l) throws JSONException {
                    boolean z;
                    int i2;
                    boolean zDeleteAll;
                    int i3;
                    int iIntValue = num.intValue();
                    String msg = str;
                    l.longValue();
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (iIntValue == 0) {
                        DonationType donationType2 = donationType;
                        String str2 = extra;
                        String str3 = uniqueIdentifier;
                        HwFusionSearchServiceImpl hwFusionSearchServiceImpl = HwFusionSearchServiceImpl.LIZ;
                        DonationType donationType3 = DonationType.DeleteAll;
                        HwFusionSearchServiceImpl hwFusionSearchServiceImpl2 = HwFusionSearchServiceImpl.LIZ;
                        String strDeleteById = "exeser1com36ocon60";
                        String strStringPlus = "success";
                        if (donationType2 == donationType3) {
                            C463080Hz5.LIZ("HwFusionSearchServiceImpl", "[executeServerCommand]delete all");
                            try {
                                zDeleteAll = HwFusionSearchServiceImpl.LJ().deleteAll();
                                if (!zDeleteAll) {
                                    strStringPlus = "hw_error";
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.us.eng1.hw.sea.don.se.im.hwf", "exeser1com36ocon60", "java/lang/Throwable", ProfileManager.VERSION);
                                strStringPlus = Intrinsics.stringPlus("error when invoke hw api:", th.getLocalizedMessage());
                                zDeleteAll = false;
                            }
                            C463080Hz5.LIZ("HwFusionSearchServiceImpl", Intrinsics.stringPlus("[executeServerCommand]delete all result:", Boolean.valueOf(zDeleteAll)));
                            C463490Hzk c463490Hzk = C463490Hzk.a;
                            if (zDeleteAll) {
                                i3 = 0;
                            } else {
                                i3 = 5;
                            }
                            c463490Hzk.LJJ(i3, strStringPlus, donationType2, CollectionsKt__CollectionsKt.emptyList(), str2, "server_command");
                        } else if (donationType2 == DonationType.Delete) {
                            C463080Hz5.LIZ("HwFusionSearchServiceImpl", Intrinsics.stringPlus("[executeServerCommand]delete index data of ", str3));
                            try {
                                strDeleteById = HwFusionSearchServiceImpl.LJ().deleteById(str3);
                                z = strDeleteById;
                                if (strDeleteById == 0) {
                                    strStringPlus = "hw_error";
                                    z = strDeleteById;
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.us.eng1.hw.sea.don.se.im.hwf", strDeleteById, "java/lang/Throwable", ProfileManager.VERSION);
                                strStringPlus = Intrinsics.stringPlus("error when invoke hw api:", th2.getLocalizedMessage());
                                z = false;
                            }
                            C463080Hz5.LIZ("HwFusionSearchServiceImpl", "[executeServerCommand]delete " + str3 + " result:" + z);
                            C463490Hzk c463490Hzk2 = C463490Hzk.a;
                            if (z) {
                                i2 = 0;
                            } else {
                                i2 = 5;
                            }
                            c463490Hzk2.LJJ(i2, strStringPlus, donationType2, CollectionsKt__CollectionsKt.mutableListOf(str3), str2, "server_command");
                        }
                    } else {
                        C463490Hzk.a.LJJ(iIntValue, msg, donationType, CollectionsKt__CollectionsKt.mutableListOf(uniqueIdentifier), extra, "server_command");
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        C463080Hz5.LJ("HwFusionSearchServiceImpl", "[executeServerCommand]commandType or uniqueIdentifier invalid,do nothing");
        C463490Hzk c463490Hzk = C463490Hzk.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unknown server command,commandType:");
        sb2.append(commandType);
        sb2.append(" uniqueIdentifier:");
        sb2.append(uniqueIdentifier);
        c463490Hzk.LJJ(6, StringBuilderCache.release(sb2), DonationType.Unknown, CollectionsKt__CollectionsKt.mutableListOf(uniqueIdentifier), extra, "server_command");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v85, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C463540Hzp LIZJ(java.lang.String r25, com.bytedance.user.engagement.hw.search.donate.model.DonationType r26, java.util.List r27, java.lang.String r28, kotlin.jvm.functions.Function1 r29) throws org.json.JSONException, java.text.ParseException {
        /*
            Method dump skipped, instructions count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.user.engagement.hw.search.donate.service.impl.HwFusionSearchServiceImpl.LIZJ(java.lang.String, com.bytedance.user.engagement.hw.search.donate.model.DonationType, java.util.List, java.lang.String, kotlin.jvm.functions.Function1):X.0Hzp");
    }
}
