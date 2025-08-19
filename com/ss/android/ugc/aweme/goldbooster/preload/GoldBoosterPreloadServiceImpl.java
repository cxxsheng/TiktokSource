package com.ss.android.ugc.aweme.goldbooster.preload;

import X.C010Y;
import X.C1139710feg;
import X.C5651022c;
import X.C5652022d;
import android.content.Context;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.SignInPopupPreloadExperiment;
import com.ss.android.ugc.aweme.goldbooster.preload.GoldBoosterPreloadServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.preload.PreloadRequest;
import com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class GoldBoosterPreloadServiceImpl implements IGoldBoosterPreloadService {
    public static volatile GoldBoosterPreloadServiceImpl LIZIZ;
    public boolean LIZ;

    public static GoldBoosterPreloadServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (GoldBoosterPreloadServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GoldBoosterPreloadServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final void LJ() {
        boolean z = C5651022c.LIZ;
        Task.callInBackground(new Callable() { // from class: X.022W
            @Override // java.util.concurrent.Callable
            public final Object call() {
                long jLIZ = C1114080ezL.LIZ() / 1000;
                String curUserId = AccountProxyService.userService().getCurUserId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task_page_last_enter_times_");
                sb.append(curUserId);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("task_page_enter_times_today_");
                sb2.append(curUserId);
                String strRelease2 = StringBuilderCache.release(sb2);
                Keva keva = C5651022c.LIZLLL;
                if (DateUtils.LJI(jLIZ, keva.getLong(strRelease, 0L))) {
                    keva.storeInt(strRelease2, keva.getInt(strRelease2, 0) + 1);
                } else {
                    keva.storeInt(strRelease2, 1);
                }
                keva.storeLong(strRelease, jLIZ);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final int LIZIZ() {
        boolean z = C5651022c.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_enter_times_today_");
        sb.append(curUserId);
        return C5651022c.LIZLLL.getInt(StringBuilderCache.release(sb), 0);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final void LIZLLL(final List<C5652022d> list) {
        Task.callInBackground(new Callable() { // from class: X.022e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List<C5652022d> list2;
                boolean z = C5651022c.LIZ;
                List<C5652022d> list3 = list;
                C5651022c.LIZJ = list3;
                if (list3 != null && (!list3.isEmpty()) && (list2 = C5651022c.LIZJ) != null) {
                    for (C5652022d c5652022d : list2) {
                        String strLIZIZ = c5652022d.LIZIZ();
                        String strLIZJ = c5652022d.LIZJ();
                        if (strLIZIZ != null && strLIZJ != null) {
                            String curUserId = AccountProxyService.userService().getCurUserId();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("schema_");
                            sb.append(strLIZIZ);
                            sb.append('_');
                            sb.append(curUserId);
                            C5651022c.LIZLLL.storeString(StringBuilderCache.release(sb), strLIZJ);
                        }
                        Integer numLIZLLL = c5652022d.LIZLLL();
                        if (numLIZLLL != null && numLIZLLL.intValue() == 0) {
                            boolean z2 = C5651022c.LIZ;
                            final String strLIZIZ2 = c5652022d.LIZIZ();
                            final Long lLIZ = c5652022d.LIZ();
                            if (strLIZIZ2 != null) {
                                long jLIZ = C1114080ezL.LIZ() / 1000;
                                long jLIZ2 = C5651022c.LIZ(strLIZIZ2);
                                String strLIZIZ3 = C5651022c.LIZIZ(strLIZIZ2);
                                if (jLIZ < jLIZ2 && strLIZIZ3 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("need not prefetch, currentTime:");
                                    sb2.append(jLIZ);
                                    sb2.append(" expireTime:");
                                    sb2.append(lLIZ);
                                    ALog.i("GoldBoosterPreloadManager", StringBuilderCache.release(sb2));
                                } else {
                                    try {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("start prefetch: ");
                                        sb3.append(strLIZIZ2);
                                        ALog.i("GoldBoosterPreloadManager", StringBuilderCache.release(sb3));
                                        PreloadRequest preloadRequest = C1039803vF.LIZ;
                                        Observable<C1139710feg<Object>> observableSubscribeOn = C1039803vF.LIZ.getRequestDetail(strLIZIZ2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
                                        final Function1<C1139710feg<Object>, Unit> function1 = new Function1<C1139710feg<Object>, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.preload.GoldBoosterPreloadManager$tryPrefetch$disposable$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(C1139710feg<Object> c1139710feg) {
                                                C1139710feg<Object> c1139710feg2 = c1139710feg;
                                                if (c1139710feg2.LIZLLL() && c1139710feg2.LIZ() != null) {
                                                    String json = GsonProtectorUtils.toJson(C5651022c.LJ, c1139710feg2.LIZ());
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("requestInfo: ");
                                                    sb4.append(json);
                                                    ALog.i("GoldBoosterPreloadManager", StringBuilderCache.release(sb4));
                                                    boolean z3 = C5651022c.LIZ;
                                                    String str = strLIZIZ2;
                                                    if (str != null && json != null) {
                                                        String curUserId2 = AccountProxyService.userService().getCurUserId();
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("request_info_");
                                                        sb5.append(str);
                                                        sb5.append('_');
                                                        sb5.append(curUserId2);
                                                        C5651022c.LIZLLL.storeString(StringBuilderCache.release(sb5), json);
                                                    }
                                                    String str2 = strLIZIZ2;
                                                    Long l = lLIZ;
                                                    if (str2 != null && l != null) {
                                                        String curUserId3 = AccountProxyService.userService().getCurUserId();
                                                        StringBuilder sb6 = StringBuilderCache.get();
                                                        sb6.append("expire_time_");
                                                        sb6.append(str2);
                                                        sb6.append('_');
                                                        sb6.append(curUserId3);
                                                        C5651022c.LIZLLL.storeLong(StringBuilderCache.release(sb6), l.longValue());
                                                    }
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        Consumer<? super C1139710feg<Object>> consumer = new Consumer(function1) { // from class: X.022i
                                            public final /* synthetic */ Function1 a;

                                            {
                                                Intrinsics.checkNotNullParameter(function1, "function");
                                                this.a = function1;
                                            }

                                            @Override // io.reactivex.functions.Consumer
                                            public final /* synthetic */ void accept(Object obj) {
                                                this.a.invoke(obj);
                                            }
                                        };
                                        final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.preload.GoldBoosterPreloadManager$tryPrefetch$disposable$2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                                boolean z3 = C5651022c.LIZ;
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("getRequestDetail error, prefetchUrl:");
                                                sb4.append(strLIZIZ2);
                                                sb4.append(", error:");
                                                sb4.append(th.getMessage());
                                                ALog.e("GoldBoosterPreloadManager", StringBuilderCache.release(sb4));
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        observableSubscribeOn.subscribe(consumer, new Consumer(function12) { // from class: X.022i
                                            public final /* synthetic */ Function1 a;

                                            {
                                                Intrinsics.checkNotNullParameter(function12, "function");
                                                this.a = function12;
                                            }

                                            @Override // io.reactivex.functions.Consumer
                                            public final /* synthetic */ void accept(Object obj) {
                                                this.a.invoke(obj);
                                            }
                                        });
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.pre1.gol9", "trpre3", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("prefetch error:");
                                        sb4.append(e.getMessage());
                                        ALog.e("GoldBoosterPreloadManager", StringBuilderCache.release(sb4));
                                    }
                                }
                            }
                        }
                    }
                }
                C5651022c.LJFF();
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final String LIZ(String originSchema, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        List<String> listLIZ = C010Y.LIZ().LIZ();
        String jSONString = null;
        if (listLIZ == null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            listLIZ = CollectionsKt__CollectionsKt.mutableListOf("coin_pendant_view");
            ?? r1 = Unit.INSTANCE;
            callResult.value = r1;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = r1;
                listLIZ = null;
            }
            callScope.getCallResult();
        }
        List<String> listLIZIZ = C010Y.LIZ().LIZIZ();
        if (listLIZIZ == null) {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult2 = callScope2.getCallResult();
            listLIZIZ = CollectionsKt__CollectionsKt.mutableListOf("sslocal://polaris/proxy?ug_activity_id=aweme_gold&scene_key=main");
            ?? r12 = Unit.INSTANCE;
            callResult2.value = r12;
            callScope2.setHasMatched(true);
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = r12;
                listLIZIZ = null;
            }
            callScope2.getCallResult();
        }
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            z = false;
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) originSchema, (CharSequence) it.next(), false, 2, (Object) null)) {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFromList: ");
        if (listLIZ != null) {
            jSONString = FormatExtensionKtKt.toJSONString(listLIZ);
        }
        sb.append(jSONString);
        sb.append(", enterFrom:");
        sb.append(str);
        sb.append(" isValid:");
        sb.append(z);
        ALog.i("GoldBoosterPreloadService", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("originSchema: ");
        sb2.append(originSchema);
        ALog.i("GoldBoosterPreloadService", StringBuilderCache.release(sb2));
        if (str != null && listLIZ != null && listLIZ.contains(str) && ((Boolean) SignInPopupPreloadExperiment.LIZ.getValue()).booleanValue() && z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(originSchema);
            sb3.append("&preload_popup=sign_in");
            String strRelease = StringBuilderCache.release(sb3);
            ALog.i("GoldBoosterPreloadService", "appendParams: success");
            return strRelease;
        }
        return originSchema;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final void LIZJ(final Context context, Uri uri, String enterFrom) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (context == null) {
            ALog.i("GoldBoosterPreloadService", "openSignInPopup fail, context is null");
            return;
        }
        if (this.LIZ) {
            ALog.i("GoldBoosterPreloadService", "sign popup isShowing");
            return;
        }
        if (uri != null) {
            queryParameter = uri.getQueryParameter("preload_popup");
        } else {
            queryParameter = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSignInPopup, enterFrom:");
        sb.append(enterFrom);
        sb.append(", preloadPopup:");
        sb.append(queryParameter);
        sb.append(" originUri: ");
        sb.append(uri);
        ALog.i("GoldBoosterPreloadService", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(queryParameter, "sign_in")) {
            Task.callInBackground(new Callable() { // from class: X.022Z
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C5651022c.LIZJ();
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("schema_");
                    sb2.append("/aweme/ug/incentive/luckyapi/v1/awemeug/sign_in_ug/sign_in_detail/");
                    sb2.append('_');
                    sb2.append(curUserId);
                    String json = null;
                    String string = C5651022c.LIZLLL.getString(StringBuilderCache.release(sb2), null);
                    try {
                        long jLIZ = C1114080ezL.LIZ() / 1000;
                        C5651022c.LIZJ();
                        String strLIZIZ = C5651022c.LIZIZ("/aweme/ug/incentive/luckyapi/v1/awemeug/sign_in_ug/sign_in_detail/");
                        C5651022c.LIZJ();
                        json = C5651022c.LJ.toJson(new C417901d8(Long.valueOf(jLIZ), Long.valueOf(C5651022c.LIZ("/aweme/ug/incentive/luckyapi/v1/awemeug/sign_in_ug/sign_in_detail/")), strLIZIZ));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.pre1.gol9", "gsig2popfed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if ((C1114080ezL.LIZ() / 1000 >= C5651022c.LJ("kAWELiteIncentivePopupFEPreloadKey") || !Intrinsics.areEqual(C5651022c.LIZLLL("kAWELiteIncentivePopupFEPreloadKey"), Boolean.TRUE)) && string != null) {
                        ALog.i("GoldBoosterPreloadService", "real openSignInPopup");
                        InterfaceC5649022a.LIZ.getClass();
                        InterfaceC5649022a interfaceC5649022aLIZ = C1140360ffj.LIZ();
                        if (interfaceC5649022aLIZ != null) {
                            Context context2 = context;
                            final GoldBoosterPreloadServiceImpl goldBoosterPreloadServiceImpl = this;
                            interfaceC5649022aLIZ.LIZ("sign_in", context2, string, json, null, null, new InterfaceC1152290fyy() { // from class: X.022Y
                                @Override // X.InterfaceC1152290fyy
                                public final void onClose() {
                                    ALog.i("GoldBoosterPreloadService", "sign in popup onClose");
                                    goldBoosterPreloadServiceImpl.LIZ = false;
                                }

                                @Override // X.InterfaceC1152290fyy
                                public final void onLoadSuccess() {
                                    ALog.i("GoldBoosterPreloadService", "sign in popup onLoadSuccess");
                                }

                                @Override // X.InterfaceC1152290fyy
                                public final void onOpen() {
                                    ALog.i("GoldBoosterPreloadService", "sign in popup onOpen");
                                    goldBoosterPreloadServiceImpl.LIZ = true;
                                }

                                @Override // X.InterfaceC1152290fyy
                                public final void onLoadFailed(Throwable throwable) {
                                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                                    ALog.i("GoldBoosterPreloadService", "sign in popup onLoadFailed");
                                }
                            }, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
