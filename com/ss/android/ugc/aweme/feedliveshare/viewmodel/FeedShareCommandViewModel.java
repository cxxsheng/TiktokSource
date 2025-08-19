package com.ss.android.ugc.aweme.feedliveshare.viewmodel;

import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.C10LR;
import X.C10LS;
import X.C10W6;
import X.C147C;
import X.C147P;
import X.C147S;
import X.C148Q;
import X.C19273010Ll;
import X.C414230G5y;
import X.InterfaceC1095090eUi;
import Y.AConsumerS127S0100000_40;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.IFeedLiveShareApi;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareCommandParams;
import com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.IFeedShareCommandViewModel;
import com.ss.android.ugc.aweme.feedliveshare.experiment.XrFixCoPlayEnterFromEventExp;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareCommandResponse;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS4S2301000_40;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedShareCommandViewModel extends ViewModel implements IFeedShareCommandViewModel {
    public final C148Q a;
    public final CompositeDisposable b;
    public C10LS c;
    public FeedShareCommandParams d;
    public final MutableLiveData<Pair<Integer, FeedShareCommandParams>> e;
    public final List<InterfaceC1095090eUi> f;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.dispose();
    }

    public final boolean fl1() {
        String secUid;
        String uid;
        User userLIZJ = C10W6.LIZJ();
        String favoriteUserId = null;
        if (userLIZJ != null) {
            secUid = userLIZJ.getSecUid();
        } else {
            secUid = null;
        }
        if (el1(secUid)) {
            if (userLIZJ != null) {
                uid = userLIZJ.getUid();
            } else {
                uid = null;
            }
            FeedShareCommandParams feedShareCommandParams = this.d;
            if (feedShareCommandParams != null) {
                favoriteUserId = feedShareCommandParams.getFavoriteUserId();
            }
            if (TextUtils.equals(uid, favoriteUserId)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String getTabName() {
        int feedType = this.d.getFeedType();
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.FAVORITE.ordinal()) {
            return "like";
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.PUBLISH.ordinal()) {
            return "output";
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.LIVE.ordinal()) {
            return "live";
        }
        return "";
    }

    public final boolean gl1() {
        String secUid;
        String uid;
        User userLIZJ = C10W6.LIZJ();
        String profileUserId = null;
        if (userLIZJ != null) {
            secUid = userLIZJ.getSecUid();
        } else {
            secUid = null;
        }
        if (el1(secUid)) {
            if (userLIZJ != null) {
                uid = userLIZJ.getUid();
            } else {
                uid = null;
            }
            FeedShareCommandParams feedShareCommandParams = this.d;
            if (feedShareCommandParams != null) {
                profileUserId = feedShareCommandParams.getProfileUserId();
            }
            if (TextUtils.equals(uid, profileUserId)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int cl1() {
        int feedType = this.d.getFeedType();
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.PUBLISH.ordinal()) {
            if (gl1()) {
                return 1;
            }
            return 3;
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.LIVE.ordinal()) {
            return 8;
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.FAVORITE.ordinal()) {
            if (fl1()) {
                return 2;
            }
            return 4;
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.CHALLENGE_LIST.ordinal()) {
            return 5;
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.MEDIA_LIST.ordinal()) {
            return 6;
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.SEARCH_LIST.ordinal()) {
            return 7;
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO.ordinal()) {
            return 9;
        }
        return 0;
    }

    public final String getEnterFrom() {
        if (XrFixCoPlayEnterFromEventExp.LIZ()) {
            return "co_play_watch";
        }
        int feedType = this.d.getFeedType();
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.RECOMMEND.ordinal()) {
            return "homepage_hot";
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.PUBLISH.ordinal()) {
            if (gl1()) {
                return "personal_homepage";
            }
            return "others_homepage";
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.FAVORITE.ordinal()) {
            if (fl1()) {
                return "personal_homepage";
            }
            return "others_homepage";
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.CHALLENGE_LIST.ordinal()) {
            return "challenge";
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.MEDIA_LIST.ordinal()) {
            return "compilation_detail";
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.SEARCH_LIST.ordinal()) {
            return "general_search";
        }
        if (feedType == AwemeListPanelParams.ShareFeedStreamType.LIVE.ordinal()) {
            return "live";
        }
        return "";
    }

    public final boolean el1(String str) {
        String hostSecUserId;
        FeedShareCommandParams feedShareCommandParams = this.d;
        if (feedShareCommandParams != null) {
            hostSecUserId = feedShareCommandParams.getHostSecUserId();
        } else {
            hostSecUserId = null;
        }
        return TextUtils.equals(str, hostSecUserId);
    }

    public final void Zk1(Pair<Integer, FeedShareCommandParams> pair) {
        this.e.postValue(pair);
        Iterator<InterfaceC1095090eUi> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().LIZ(pair);
        }
    }

    public FeedShareCommandViewModel(C148Q feedShareOperatorManagerOwner) {
        Intrinsics.checkNotNullParameter(feedShareOperatorManagerOwner, "feedShareOperatorManagerOwner");
        this.a = feedShareOperatorManagerOwner;
        this.b = new CompositeDisposable();
        C10LS c10ls = new C10LS();
        c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.RECOMMEND);
        this.c = c10ls;
        this.d = new FeedShareCommandParams();
        this.e = new MutableLiveData<>();
        this.f = new ArrayList();
    }

    public static void hl1(int i) {
        Msg msg;
        C147S c147s = AnonymousClass1477.e;
        if (c147s != null) {
            msg = (Msg) c147s.LIZ(Msg.class);
            if (msg != null) {
                msg.setCmd(-5);
                msg.setData(Integer.valueOf(i));
            }
        } else {
            msg = null;
        }
        C147C c147c = AnonymousClass1477.f;
        if (c147c != null) {
            c147c.LIZIZ(3, msg);
        }
    }

    public final void Yk1(C10LS c10ls) {
        String roomId;
        if (c10ls == null) {
            return;
        }
        this.c = c10ls;
        FeedShareCommandParams feedShareCommandParams = this.d;
        int iOrdinal = c10ls.LIZ.ordinal();
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            roomId = anonymousClass1478.getRoomId();
        } else {
            roomId = null;
        }
        FeedShareCommandParams feedShareCommandParamsBuildCommonFeedTypeChangedParams = feedShareCommandParams.buildCommonFeedTypeChangedParams(iOrdinal, roomId);
        int i = C10LR.LIZ[c10ls.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        feedShareCommandParamsBuildCommonFeedTypeChangedParams.setMixId(c10ls.LJIIIIZZ);
                    }
                } else {
                    feedShareCommandParamsBuildCommonFeedTypeChangedParams.setChallengeId(c10ls.LJII);
                }
            } else {
                feedShareCommandParamsBuildCommonFeedTypeChangedParams.setFavoriteUserId(c10ls.LJI);
            }
        } else {
            feedShareCommandParamsBuildCommonFeedTypeChangedParams.setProfileUserId(c10ls.LJFF);
        }
        il1(this, 1, feedShareCommandParamsBuildCommonFeedTypeChangedParams, false, false, false, null, 60);
    }

    public final AwemeListPanelParams.ShareFeedStatus bl1(String str) {
        if (el1(str)) {
            FeedVoipShareServiceImpl feedVoipShareServiceImpl = FeedVoipShareServiceImpl.LIZ;
            if (!FeedVoipShareServiceImpl.LJIJJLI() && !FeedVoipShareServiceImpl.LJIL()) {
                return AwemeListPanelParams.ShareFeedStatus.GAMING;
            }
            int feedType = this.d.getFeedType();
            if (feedType == AwemeListPanelParams.ShareFeedStreamType.PUBLISH.ordinal()) {
                return AwemeListPanelParams.ShareFeedStatus.SHARING_PUBLISH;
            }
            if (feedType == AwemeListPanelParams.ShareFeedStreamType.FAVORITE.ordinal()) {
                return AwemeListPanelParams.ShareFeedStatus.SHARING_FAVORITE;
            }
            if (feedType == AwemeListPanelParams.ShareFeedStreamType.CHALLENGE_LIST.ordinal()) {
                return AwemeListPanelParams.ShareFeedStatus.SHARING_CHALLENGE_LIST;
            }
            if (feedType == AwemeListPanelParams.ShareFeedStreamType.MEDIA_LIST.ordinal()) {
                return AwemeListPanelParams.ShareFeedStatus.SHARING_MEDIA_LIST;
            }
            if (feedType == AwemeListPanelParams.ShareFeedStreamType.SEARCH_LIST.ordinal()) {
                return AwemeListPanelParams.ShareFeedStatus.SHARING_SEARCH_LIST;
            }
            if (feedType == AwemeListPanelParams.ShareFeedStreamType.LIVE.ordinal()) {
                return AwemeListPanelParams.ShareFeedStatus.SHARING_LIVE_LIST;
            }
            if (feedType == AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO.ordinal()) {
                return AwemeListPanelParams.ShareFeedStatus.SHARING_LONG_VIDEO;
            }
            return AwemeListPanelParams.ShareFeedStatus.SHARING_RECOMMEND;
        }
        return AwemeListPanelParams.ShareFeedStatus.WATCHING;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String dl1(boolean r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareCommandParams r0 = r5.d
            int r4 = r0.getFeedType()
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams$ShareFeedStreamType r0 = com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams.ShareFeedStreamType.RECOMMEND
            int r0 = r0.ordinal()
            java.lang.String r3 = "self"
            if (r4 == r0) goto L42
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams$ShareFeedStreamType r0 = com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams.ShareFeedStreamType.LIVE
            int r0 = r0.ordinal()
            if (r4 == r0) goto L42
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams$ShareFeedStreamType r0 = com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams.ShareFeedStreamType.PUBLISH
            int r0 = r0.ordinal()
            java.lang.String r2 = "friends"
            java.lang.String r1 = "others"
            if (r4 != r0) goto L2d
            boolean r0 = r5.gl1()
            if (r0 != 0) goto L42
            if (r6 == 0) goto L3e
            return r2
        L2d:
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams$ShareFeedStreamType r0 = com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams.ShareFeedStreamType.FAVORITE
            int r0 = r0.ordinal()
            if (r4 != r0) goto L3f
            boolean r0 = r5.fl1()
            if (r0 != 0) goto L42
            if (r6 == 0) goto L3e
            return r2
        L3e:
            return r1
        L3f:
            java.lang.String r3 = ""
            return r3
        L42:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel.dl1(boolean):java.lang.String");
    }

    public final void al1(FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo, String str, final Function1<? super Aweme, Unit> callback) {
        String string;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Long aweme_id = feedShareAwemeSimpleInfo.getAweme_id();
        if (aweme_id != null && (string = aweme_id.toString()) != null && string.length() != 0) {
            String json = GsonUtil.toJson(CollectionsKt__CollectionsKt.arrayListOf(feedShareAwemeSimpleInfo));
            IFeedLiveShareApi iFeedLiveShareApi = C414230G5y.LIZ;
            json.toString();
            this.b.add(C414230G5y.LIZ(json, str, "FeedShareCom:fetchAwemeDetailBatch").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS135S1100000_9((Function1) callback, (Function1<? super Aweme, Unit>) string, (String) 7), 52), new AConsumerS127S0100000_40((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel$fetchAwemeDetailBatch$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    callback.invoke(null);
                    return Unit.INSTANCE;
                }
            }, 52)));
        }
    }

    public final void jl1(C10LS c10ls, boolean z, Function1<Object, Unit> function1) {
        String roomId;
        String roomId2;
        if (c10ls == null) {
            return;
        }
        this.c = c10ls;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && (roomId = anonymousClass1478.getRoomId()) != null) {
            this.d.setRoomId(roomId);
            FeedShareCommandParams feedShareCommandParams = this.d;
            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
            Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
            int iOrdinal = c10ls.LIZ.ordinal();
            AnonymousClass1478 anonymousClass14782 = AnonymousClass1477.f4144t;
            if (anonymousClass14782 != null) {
                roomId2 = anonymousClass14782.getRoomId();
            } else {
                roomId2 = null;
            }
            FeedShareCommandParams feedShareCommandParamsBuildCommonRoomTypeChangedParams = feedShareCommandParams.buildCommonRoomTypeChangedParams(curSecUserId, iOrdinal, roomId2);
            int i = C10LR.LIZ[c10ls.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            feedShareCommandParamsBuildCommonRoomTypeChangedParams.setMixId(c10ls.LJIIIIZZ);
                        }
                    } else {
                        feedShareCommandParamsBuildCommonRoomTypeChangedParams.setChallengeId(c10ls.LJII);
                    }
                } else {
                    feedShareCommandParamsBuildCommonRoomTypeChangedParams.setFavoriteUserId(c10ls.LJI);
                }
            } else {
                feedShareCommandParamsBuildCommonRoomTypeChangedParams.setProfileUserId(c10ls.LJFF);
            }
            il1(this, 1, feedShareCommandParamsBuildCommonRoomTypeChangedParams, false, z, false, function1, 20);
        }
    }

    public static void kl1(FeedShareCommandViewModel feedShareCommandViewModel, boolean z, Function0 callback, int i) {
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            callback = AFLambdaS338S0000000_40.get$arr$(482);
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        il1(feedShareCommandViewModel, 3, feedShareCommandViewModel.d, false, false, z2, new ALambdaS896S0100000_12(callback, (Function0<Unit>) 348), 8);
    }

    public static void il1(FeedShareCommandViewModel feedShareCommandViewModel, int i, FeedShareCommandParams feedShareCommandParams, boolean z, boolean z2, boolean z3, Function1 function1, int i2) {
        String str;
        String str2;
        Single<FeedShareCommandResponse> singleSendFeedShareApplyCommand;
        Function1 function12 = function1;
        boolean z4 = false;
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) == 0) {
            z4 = z3;
        }
        if ((i2 & 32) != 0) {
            function12 = null;
        }
        feedShareCommandViewModel.getClass();
        if (feedShareCommandParams.getRoomId() != null) {
            if (i != 1) {
                str = "";
            } else if (z2) {
                str = "cold_apply";
            } else {
                str = "change_apply";
            }
            if (feedShareCommandViewModel.el1(AccountProxyService.userService().getCurSecUserId())) {
                str2 = "host";
            } else {
                str2 = "guest";
            }
            if (!TextUtils.isEmpty(str)) {
                C19273010Ll.LIZJ(str, feedShareCommandParams.getRoomId(), str2, "");
            }
            if (!C147P.c) {
                C147P.d = SystemClock.elapsedRealtime();
            }
            IFeedLiveShareApi iFeedLiveShareApi = C414230G5y.LIZ;
            String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), feedShareCommandParams);
            Boolean boolValueOf = Boolean.valueOf(z4);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        singleSendFeedShareApplyCommand = Single.error((Callable<? extends Throwable>) new Callable() { // from class: X.01S9
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return new RuntimeException("command is illegal");
                            }
                        });
                        Intrinsics.checkNotNull(singleSendFeedShareApplyCommand);
                    } else {
                        singleSendFeedShareApplyCommand = C414230G5y.LIZ.sendFeedShareStopCommand(json, boolValueOf);
                    }
                } else {
                    singleSendFeedShareApplyCommand = C414230G5y.LIZ.sendFeedShareSyncCommand(json);
                }
            } else {
                singleSendFeedShareApplyCommand = C414230G5y.LIZ.sendFeedShareApplyCommand(json);
            }
            Disposable disposableSubscribe = singleSendFeedShareApplyCommand.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS4S2301000_40(i, (int) str, (String) feedShareCommandViewModel, (FeedShareCommandViewModel) feedShareCommandParams, (FeedShareCommandParams) str2, (String) function12, (Function1<Object, Unit>) 0), 52), new AConsumerS127S0100000_40((Function1) new ALambdaS4S2301000_40(i, (int) str, (String) feedShareCommandViewModel, (FeedShareCommandViewModel) function12, (Function1<Object, Unit>) feedShareCommandParams, (FeedShareCommandParams) str2, (String) 1), 52));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            if (!z) {
                feedShareCommandViewModel.b.add(disposableSubscribe);
            }
        }
    }
}
