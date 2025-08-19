package com.ss.android.ugc.aweme.goldbooster.api;

import O.O;
import X.C1139710feg;
import X.C1142340fiv;
import X.C1142430fj4;
import X.C1143210fkK;
import X.C1160410gC4;
import X.C1290210jZQ;
import X.C963110b3q;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionCompatibleHelper;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.experiment.IncentivePopupExperiment;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupContainer;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupUIStruct;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class IncentiveFeedPopupManager {
    public static C963110b3q LIZ;
    public static final IncentiveFeedPopupApi LIZIZ = (IncentiveFeedPopupApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(GoldBoosterKtxKt.LIZ).addConverterFactory(new C1290210jZQ()).build().create(IncentiveFeedPopupApi.class);

    public static void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFrom ");
        sb.append("launch");
        C1160410gC4.LIZJ("FeedPopupManager", StringBuilderCache.release(sb));
        LIZIZ.getIncentivePopup(0, "launch", 0, 0, TokenUnionCompatibleHelper.getInstance().getActToken()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(368), 53), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(369), 53));
    }

    public static C1143210fkK LIZLLL(PopupStruct popupStruct) {
        boolean zIsOutSideCancel;
        PopupContainer container;
        String lynxSchema = popupStruct.getLynxSchema();
        PopupUIStruct uiInfo = popupStruct.getUiInfo();
        if (uiInfo != null && (container = uiInfo.getContainer()) != null) {
            zIsOutSideCancel = container.isOutSideCancel();
        } else {
            zIsOutSideCancel = false;
        }
        return new C1143210fkK("", 0, null, null, null, null, null, null, null, null, null, null, true, zIsOutSideCancel, null, false, false, lynxSchema, 0L, 0L, popupStruct, null, 0.0d);
    }

    public static PopupModel LJ(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (PopupModel) new Gson().fromJson(str, PopupModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.api.IncentiveFeedPopupManager", "parsePopupModel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Observable LIZJ(Integer num) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get luck draw data enter from  ");
        sb.append("launch");
        sb.append(" isAuto ");
        sb.append(true);
        sb.append(' ');
        C1160410gC4.LIZJ("FeedPopupManager", StringBuilderCache.release(sb));
        if (IncentivePopupExperiment.LIZ()) {
            Observable observableDoOnNext = LIZIZ.getIncentivePopup(null, "launch", num, 1, TokenUnionCompatibleHelper.getInstance().getActToken()).map(new AFunctionS458S0100000_25(AFLambdaS383S0000000_25.get$arr$(372), 6)).doOnNext(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(373), 53));
            Intrinsics.checkNotNull(observableDoOnNext);
            return observableDoOnNext;
        }
        if (num != null && num.intValue() == 1) {
            boolean z = C1142340fiv.LIZ;
            if (C1142340fiv.LIZ && Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
                i = 1;
            } else {
                i = 0;
            }
            C1142340fiv.LIZ = false;
            ILuckDrawRequest iLuckDrawRequest = C1142340fiv.LIZIZ;
            String launchMethod = GoldBoosterDowngradeImpl.LIZ().getLaunchMethod();
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new LuckDrawRequest$getRequestTag$buildBDNetworkTag$1(true)).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            return iLuckDrawRequest.getLuckDraw("launch", launchMethod, i, 1, (String) second);
        }
        return C1142340fiv.LIZ("launch", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupApi] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Map] */
    public static void LJFF(String str) {
        ?? EmptyMap;
        if (IncentivePopupExperiment.LIZ() && str != null && str.length() != 0) {
            if (StringsKt__StringsKt.isBlank(str)) {
                EmptyMap = MapsKt__MapsKt.emptyMap();
            } else {
                try {
                    Uri uri = Uri.parse(str);
                    EmptyMap = new LinkedHashMap();
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                    for (String str2 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str2);
                        if (queryParameter != null && (!StringsKt__StringsKt.isBlank(queryParameter))) {
                            EmptyMap.put(str2, queryParameter);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.api.IncentiveFeedPopupManager", "parseQueryParams", "java/lang/Exception", ProfileManager.VERSION);
                    C1160410gC4.LIZIZ("QueryParser", O.C("Failed to parse URL: ", str));
                    EmptyMap = MapsKt__MapsKt.emptyMap();
                }
            }
            LIZIZ.postIncentivePopup(EmptyMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(374), 53), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(338), 53));
        }
    }

    public static Observable LIZIZ(String str, String str2) {
        C1139710feg c1139710feg;
        Object next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getActivityPopup data  enter from ");
        sb.append(str);
        sb.append(" request tag ");
        sb.append(str2);
        C1160410gC4.LIZJ("FeedPopupManager", StringBuilderCache.release(sb));
        if (IncentivePopupExperiment.LIZ()) {
            if (Intrinsics.areEqual(str, "launch") || (Intrinsics.areEqual(str, "first_launch") && LIZ != null)) {
                C963110b3q c963110b3q = LIZ;
                C1143210fkK c1143210fkKLIZLLL = null;
                if (c963110b3q != null) {
                    List<PopupStruct> listLIZ = c963110b3q.LIZ();
                    if (listLIZ != null) {
                        Iterator<T> it = listLIZ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                int type = ((PopupStruct) next).getType();
                                if (type == 0 || type == 1 || type == 2) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        PopupStruct popupStruct = (PopupStruct) next;
                        if (popupStruct != null) {
                            c1143210fkKLIZLLL = LIZLLL(popupStruct);
                        }
                    }
                    c1139710feg = new C1139710feg(0, "Success", c1143210fkKLIZLLL);
                } else {
                    c1139710feg = new C1139710feg(-1, "Cold start data not available", null);
                }
                Observable observableJust = Observable.just(c1139710feg);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
            Observable observableDoOnNext = LIZIZ.getIncentivePopup(null, str, null, 0, TokenUnionCompatibleHelper.getInstance().getActToken()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS458S0100000_25(AFLambdaS383S0000000_25.get$arr$(370), 6)).doOnNext(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(371), 53));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            return observableDoOnNext;
        }
        Observable<C1139710feg<C1143210fkK>> observableDoOnNext2 = C1142430fj4.LIZ.getActivityPopup(LuckyCatConfigManager.getInstance().getUrlRequestVersion(), str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(367), 175));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext2, "doOnNext(...)");
        return observableDoOnNext2;
    }
}
