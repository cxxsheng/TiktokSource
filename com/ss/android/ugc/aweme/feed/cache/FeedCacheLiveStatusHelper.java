package com.ss.android.ugc.aweme.feed.cache;

import X.C0G0D;
import X.InterfaceC787010UnI;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS39S0301000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public final class FeedCacheLiveStatusHelper {
    public static final FeedCacheLiveStatusHelper LIZ = new FeedCacheLiveStatusHelper();
    public static final BehaviorSubject<Pair<UserLiveStatus, String>> LIZIZ;
    public static final Lazy LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    public static int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    static {
        BehaviorSubject<Pair<UserLiveStatus, String>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        LIZIZ = behaviorSubjectCreate;
        LIZJ = LazyKt__LazyJVMKt.lazy((FeedCacheLiveStatusHelper$updateLiveStatus$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheLiveStatusHelper$updateLiveStatus$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_load_cache_update_live_status", 31744, 0));
            }
        });
        LJ = true;
    }

    public static BehaviorSubject LIZIZ(InterfaceC787010UnI interfaceC787010UnI, Aweme aweme) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Boolean boolValueOf = null;
        if (interfaceC787010UnI == null || LIZ() == 0) {
            return null;
        }
        User author = aweme.getAuthor();
        if (author != null) {
            LIZ.getClass();
            if (LIZ() == 1 || LIZ() == 2 || (LIZ() == 3 && author.isLive())) {
                String str = ProfileManager.VERSION;
                Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = -1L;
                try {
                    String uid = author.getUid();
                    if (uid != null) {
                        lValueOf = Long.valueOf(Long.parseLong(uid));
                    } else {
                        lValueOf = null;
                    }
                    longRef.element = C0G0D.LJII(lValueOf);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.fee220", "reflivsta", "java/lang/Exception", ProfileManager.VERSION);
                }
                int iLJ = interfaceC787010UnI.LJ(aweme, "homepage_hot");
                String strValueOf = String.valueOf(longRef.element);
                String strValueOf2 = String.valueOf(iLJ);
                LiveStateApi liveStateApiLJI = interfaceC787010UnI.LJI();
                String strValueOf3 = String.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(aweme));
                String strValueOf4 = String.valueOf(LiveAdSupportService.LJIJ().LJIIL(aweme));
                String requestId = aweme.getRequestId();
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    boolValueOf = Boolean.valueOf(author2.isLive());
                }
                if (!C0G0D.LIZLLL(boolValueOf)) {
                    str = "0";
                }
                liveStateApiLJI.checkUserLiveStatus(strValueOf, strValueOf2, strValueOf3, strValueOf4, requestId, str, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheLiveStatusHelper$refreshLiveStatus$1$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                }).second, "", "").map(new AFunctionS452S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(324), 15)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS39S0301000_19(iLJ, longRef, author, interfaceC787010UnI, 1), 126), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(325), 126));
                return LIZIZ;
            }
        }
        BehaviorSubject<Pair<UserLiveStatus, String>> behaviorSubject = LIZIZ;
        behaviorSubject.onError(new Exception("No need to refresh"));
        return behaviorSubject;
    }
}
