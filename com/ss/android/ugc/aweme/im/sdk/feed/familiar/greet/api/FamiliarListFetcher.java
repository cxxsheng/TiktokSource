package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api;

import X.C1501230p3m;
import X.C1682500tm9;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C568800MCl;
import Y.AConsumerS123S0100000_36;
import Y.AFunctionS468S0100000_36;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FamiliarListFetcher {
    public static volatile boolean LIZ;
    public static List<String> LIZIZ;

    public static void LIZ() {
        Boolean boolValueOf;
        Observable<ImFamiliarUserList> observableSubscribeOn;
        Observable<ImFamiliarUserList> observableObserveOn;
        Observable<R> map;
        Observable observableObserveOn2;
        if (!C568800MCl.LJ()) {
            C1682500tm9.LIZ("??lyd fetchFamiliarList !isLogin");
            return;
        }
        if (!C1754270vdu.LJFF().LIZJ()) {
            C1682500tm9.LIZ("??lyd fetchFamiliarList experiment not open");
            return;
        }
        if (LIZ) {
            C1682500tm9.LIZ("??lyd fetchFamiliarList isRequesting");
            return;
        }
        Long lValueOf = Long.valueOf(C1754050vdY.LJ().LIZ.getLong("key_familiar_feed_im_user_profile_data_date", 0L));
        List<String> listLJJIJ = C1754050vdY.LJ().LJJIJ();
        if (listLJJIJ == null) {
            listLJJIJ = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??lyd needFetchUserList in24Hours:");
        Intrinsics.checkNotNull(lValueOf);
        sb.append(DateUtils.LJFF(lValueOf.longValue()));
        sb.append(" familiarList?.isEmpty():");
        if (listLJJIJ != null) {
            boolValueOf = Boolean.valueOf(listLJJIJ.isEmpty());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        if (!DateUtils.LJFF(lValueOf.longValue()) || (listLJJIJ != null && listLJJIJ.isEmpty())) {
            LIZ = true;
            ProfileCardFamiliarListApi profileCardFamiliarListApi = C1501230p3m.LIZ;
            String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.ProfileCardFamiliarListFetcher$getFamiliarList$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second;
            ProfileCardFamiliarListApi profileCardFamiliarListApi2 = C1501230p3m.LIZ;
            Intrinsics.checkNotNull(str);
            Observable<ImFamiliarUserList> observableSubscribeOn2 = profileCardFamiliarListApi2.getFamiliarList(str, 0, 0, 33, "", 0, PlatformAbility.LIZIZ.getContact().LIZIZ(), 0, 1, false, false, null).subscribeOn(Schedulers.io());
            if (observableSubscribeOn2 != null && (observableSubscribeOn = observableSubscribeOn2.subscribeOn(ImThreadManager.LIZLLL())) != null && (observableObserveOn = observableSubscribeOn.observeOn(ImThreadManager.LIZLLL())) != null && (map = observableObserveOn.map(new AFunctionS468S0100000_36(AFLambdaS362S0000000_9.get$arr$(142), 2))) != 0 && (observableObserveOn2 = map.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn2.subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(91), 46), new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(92), 46));
            }
            C1682500tm9.LIZ("??lyd fetchFamiliarList done");
            return;
        }
        C1682500tm9.LIZ("??lyd fetchFamiliarList has fetched data");
    }
}
