package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet;

import X.C166U;
import X.C1682500tm9;
import X.C2247261Cqn;
import X.InterfaceC2247341Cqv;
import Y.AConsumerS135S0100000_48;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.ProfileCardInfoApi;
import com.ss.android.ugc.aweme.im.service.model.ProfileCardInfoResponse;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMGreetUserProfileCardInfoProvider {
    public final User LIZ;
    public final String LIZIZ;
    public InterfaceC2247341Cqv LIZJ;
    public C2247261Cqn LIZLLL;
    public Boolean LJ;
    public volatile boolean LJFF;

    public final void LIZ() {
        String str;
        Observable<ProfileCardInfoResponse> observableSubscribeOn;
        Observable<ProfileCardInfoResponse> observableObserveOn;
        if (this.LIZLLL != null) {
            return;
        }
        if (this.LJFF) {
            C1682500tm9.LIZ("??lyd IMGreetUserProfileCardInfoProvider.load isRequesting");
            return;
        }
        Long lValueOf = null;
        this.LJ = null;
        if (Intrinsics.areEqual(this.LIZIZ, "homepage_familiar")) {
            str = "2";
        } else {
            Intrinsics.areEqual(this.LIZIZ, "homepage_hot");
            str = ProfileManager.VERSION;
        }
        ProfileCardInfoApi profileCardInfoApi = C166U.LIZ;
        String uid = this.LIZ.getUid();
        String secUid = this.LIZ.getSecUid();
        Long lValueOf2 = Long.valueOf(IMProxy.get().getConversationService().LJIILIIL(this.LIZ.getUid()));
        String strLJIJJ = IMProxy.get().getConversationService().LJIJJ(this.LIZ.getUid());
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.ProfileCardInfoFetcher$getProfileCardInfo$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        ProfileCardInfoApi profileCardInfoApi2 = C166U.LIZ;
        Intrinsics.checkNotNull(str2);
        if (uid != null) {
            lValueOf = Long.valueOf(Long.parseLong(uid));
        }
        Observable<ProfileCardInfoResponse> observableSubscribeOn2 = profileCardInfoApi2.getProfileCardInfo(str2, str, 3, lValueOf, secUid, lValueOf2, strLJIJJ).subscribeOn(Schedulers.io());
        this.LJFF = true;
        if (observableSubscribeOn2 != null && (observableSubscribeOn = observableSubscribeOn2.subscribeOn(ImThreadManager.LIZLLL())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 208), 33), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 209), 33));
        }
        C1682500tm9.LIZ("??lyd ProfileCardInfoFetcher.getProfileCardInfo call");
    }

    public IMGreetUserProfileCardInfoProvider(User user, String eventType) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = user;
        this.LIZIZ = eventType;
    }
}
