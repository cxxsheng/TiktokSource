package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C08D7;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1848800y6N;
import X.C1849720y7r;
import X.C1851530yAm;
import X.C1866710yZG;
import X.InterfaceC1851280yAN;
import X.InterfaceC1851540yAn;
import Y.ACallableS399S0100000_12;
import Y.ACallableS423S0100000_36;
import Y.AFunctionS468S0100000_36;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ABIMSkyLightBirthdayModifyShow;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImTopWindowOptimizeBirthdaySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.OnlineUserRecommendPresenter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.message2.onlinelist.OnlineListMonitor;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class OnlineUserRecommendPresenter implements InterfaceC1851280yAN {
    public final Function0<Boolean> LIZ;
    public InterfaceC1851540yAn LIZIZ;
    public boolean LIZJ;
    public final C1851530yAm LIZLLL;

    @Override // X.InterfaceC1851280yAN
    public final void LIZ() {
        this.LIZLLL.getClass();
    }

    public OnlineUserRecommendPresenter(Function0<Boolean> needWatchLiveTogether) {
        Intrinsics.checkNotNullParameter(needWatchLiveTogether, "needWatchLiveTogether");
        this.LIZ = needWatchLiveTogether;
        this.LIZLLL = new C1851530yAm(this);
    }

    @Override // X.InterfaceC1851280yAN
    public final void LIZIZ(InterfaceC1851540yAn view) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZIZ = view;
        LIZJ("init-bindView");
        C1848800y6N.LLF("init-bindView", true);
    }

    @Override // X.InterfaceC1851280yAN
    public final void LIZJ(final String source) throws Throwable {
        final boolean z;
        Single singleFromObservable;
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        OnlineListMonitor.LIZIZ = System.currentTimeMillis();
        OnlineListMonitor.LIZ = C1866710yZG.LIZLLL();
        ABImTopWindowOptimizeBirthdaySetting.LIZ.getClass();
        if (((Boolean) ABImTopWindowOptimizeBirthdaySetting.LIZIZ.getValue()).booleanValue()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(System.currentTimeMillis()));
            int i = calendar.get(5);
            IMKevaConfig.Companion.getClass();
            if (i == C1750190vXK.LIZ().getTopWindowLastShowBirthdayDay()) {
                if (ABIMSkyLightBirthdayModifyShow.LIZ()) {
                    if (C1750190vXK.LIZ().getTopOnlineHasBirthday() != -1) {
                    }
                } else {
                    IMLog.i("birthday first today showed");
                }
                z = false;
            } else {
                C1750190vXK.LIZ().setTopWindowLastShowBirthdayDay(i);
                IMLog.i("birthday first today not Show");
            }
            z = true;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLJJJJLL = C1754050vdY.LJ().LJJJJLL();
            Intrinsics.checkNotNullExpressionValue(lLJJJJLL, "getTopWindowBirthdayShowTime(...)");
            if (jCurrentTimeMillis - lLJJJJLL.longValue() > 86400000) {
                z = true;
            } else {
                z = false;
            }
        }
        final boolean zLJIIIIZZ = C1849720y7r.LJIIIIZZ();
        PlatformAbility.LIZIZ.getMoment().LJIIJJI();
        if ((C08D7.LIZ & 8) == 8) {
            singleFromObservable = Observable.just("").flatMap(new AFunctionS468S0100000_36(new Function1<String, ObservableSource<? extends RecommendUserResponse>>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.OnlineUserRecommendPresenter$getRecommendOnlineUserList$singleRequest$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ ObservableSource<? extends RecommendUserResponse> invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return this.this$0.LIZLLL(z, zLJIIIIZZ);
                }
            }, 3)).firstOrError();
            Intrinsics.checkNotNull(singleFromObservable);
        } else {
            singleFromObservable = Single.fromObservable(LIZLLL(z, zLJIIIIZZ));
            Intrinsics.checkNotNull(singleFromObservable);
        }
        singleFromObservable.subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<RecommendUserResponse>() { // from class: X.0yAj
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                OnlineListMonitor.LIZ(0, source);
                OnlineUserRecommendPresenter onlineUserRecommendPresenter = this.a;
                onlineUserRecommendPresenter.getClass();
                onlineUserRecommendPresenter.LIZJ = false;
                CrashlyticsWrapper.logException(e);
                InterfaceC1851540yAn interfaceC1851540yAn = onlineUserRecommendPresenter.LIZIZ;
                if (interfaceC1851540yAn != null) {
                    interfaceC1851540yAn.onListRequestError();
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(RecommendUserResponse recommendUserResponse) {
                ArrayList arrayList;
                RecommendUserResponse t2 = recommendUserResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                OnlineListMonitor.LIZJ = jCurrentTimeMillis2;
                InterfaceC559030LpS interfaceC559030LpS = OnlineListMonitor.LIZ;
                if (interfaceC559030LpS != null) {
                    interfaceC559030LpS.LJIJJLI(jCurrentTimeMillis2 - OnlineListMonitor.LIZIZ, "request_duration");
                }
                ImTask.callInBackground("BirthdayWishesCardManger_saveTodayBirthday", new ACallableS399S0100000_12(t2, 20));
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getMoment().LJJJLIIL(t2);
                C1851530yAm c1851530yAm = this.a.LIZLLL;
                String source2 = source;
                c1851530yAm.getClass();
                Intrinsics.checkNotNullParameter(source2, "source");
                if (platformAbility.getProfile().LIZ()) {
                    List<RecommendFriendsInfo> friends = t2.getFriends();
                    if (friends != null) {
                        arrayList = new ArrayList();
                        for (Object obj : friends) {
                            Object obj2 = (RecommendFriendsInfo) obj;
                            if (obj2 instanceof IMUser) {
                                IMUser.Companion companion = IMUser.Companion;
                                String uid = ((IMUser) obj2).getUid();
                                companion.getClass();
                                if (IMUser.Companion.LIZJ(uid)) {
                                }
                            }
                            arrayList.add(obj);
                        }
                    } else {
                        arrayList = null;
                    }
                    t2.LJJZ(arrayList);
                }
                OnlineUserRecommendPresenter onlineUserRecommendPresenter = c1851530yAm.LIZ;
                onlineUserRecommendPresenter.getClass();
                if (PlatformAbility.LIZIZ.getPerfOpt().LJIJJ()) {
                    ImTask.callInBackground("OnlineUserRecommendPresenter_cacheTopWindowInfoAsync", new ACallableS423S0100000_36(t2, 18));
                } else {
                    C1853530yE0.LJI(t2.getFriends());
                    C1853530yE0.LJFF(t2);
                    C1754050vdY.LJ().LIZ.storeLong("key_top_window_friend_list_cache_time", System.currentTimeMillis());
                    IMLog iMLog = IMLog.LIZ;
                }
                onlineUserRecommendPresenter.LIZJ = false;
                InterfaceC1851540yAn interfaceC1851540yAn = onlineUserRecommendPresenter.LIZIZ;
                if (interfaceC1851540yAn != null) {
                    interfaceC1851540yAn.onListRequestSuccess(t2, source2);
                }
                if (t2.getUpdateActiveTimeStamp() > 0) {
                    UserActiveStatusManager.LJIIL = t2.getUpdateActiveTimeStamp() * 1000;
                }
                C1849720y7r.LJIIJJI(t2.getNotShowUser(), "OnlineUserRecommendPresenter", null);
                if (ABIMSkyLightBirthdayModifyShow.LIZ()) {
                    ImTask.callInBackground("saveBirthdayInfo", new ACallableS399S0100000_12(t2, 29));
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse> LIZLLL(boolean r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.OnlineUserRecommendPresenter.LIZLLL(boolean, boolean):io.reactivex.Observable");
    }
}
