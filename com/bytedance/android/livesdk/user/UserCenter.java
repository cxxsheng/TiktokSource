package com.bytedance.android.livesdk.user;

import O.O;
import X.AbstractC212611182c;
import X.C08CE;
import X.C0BVD;
import X.C0C07;
import X.C1139804Rd;
import X.C1408560meJ;
import X.C1430760nE7;
import X.C1484470ock;
import X.C1485210odw;
import X.C1485240odz;
import X.C1485360oeB;
import X.C1485440oeJ;
import X.C1485480oeN;
import X.C1485580oeX;
import X.C1486070ofK;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1783506ru;
import X.C1783606rv;
import X.C2359291HGy;
import X.C270180Abd;
import X.C624702Pa;
import X.C636350Oqs;
import X.C651402Zh;
import X.C694602gf;
import X.C923850a2W;
import X.C930600aDP;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1485280oe3;
import X.InterfaceC1485590oeY;
import X.InterfaceC20609615dz;
import Y.ACListenerS547S0100000_20;
import Y.AConsumerS0S1201200_30;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS187S0000000_30;
import Y.AFunctionS235S0000000_30;
import Y.AOSubscribeS197S0300000_30;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostUser;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.config.LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE;
import com.bytedance.android.livesdk.config.LIVE_USERCENTER_MONITOR_HOSTUSER;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.event.FollowStateChangeEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class UserCenter implements InterfaceC1485280oe3 {
    public final IHostUser LIZJ;
    public UserApi LIZLLL;
    public FollowApi LJ;
    public UserAttr LJFF;
    public C930600aDP LJI;
    public PublishSubject<IBaseUser> LJIIJJI;
    public IUser LIZ = new ShadowUser();
    public final C651402Zh LIZIZ = new C651402Zh();
    public final PublishProcessor<C1485580oeX> LJII = new PublishProcessor<>();
    public final PublishSubject<IUser> LJIIIIZZ = PublishSubject.create();
    public final PublishSubject<C1485210odw> LJIIIZ = PublishSubject.create();
    public final PublishSubject<UserAttr> LJIIJ = PublishSubject.create();
    public final C1485480oeN LJIIL = new InterfaceC20609615dz() { // from class: X.0oeN
        @Override // X.InterfaceC20609615dz
        public final void LIZ(Throwable th) {
            this.LIZ.LJIIL(th);
        }

        @Override // X.InterfaceC20609615dz
        public final void LIZIZ(User user) throws Throwable {
            this.LIZ.LJIILIIL(user);
        }
    };

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Flowable<C1485580oeX> currentUserStateChange() {
        return this.LJII;
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<C1485210odw> followStateChanged() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final IBaseUser getCurrentUser() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final IUserAttr getUserUserAttr() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1485280oe3
    public final C930600aDP m6() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final IBaseUser copyCurrentUser() {
        return User.from(this.LIZ);
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final IUser getCurrentUser() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final String getCurrentUserIdStr() {
        return this.LIZ.getIdString();
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final String getSessionKey() {
        return this.LIZJ.getSessionKey();
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final boolean LIZ() {
        if (this.LIZ instanceof User) {
            return true;
        }
        return false;
    }

    public IUser LJIIIZ() {
        IHostUser iHostUser = this.LIZJ;
        if (iHostUser == null) {
            return null;
        }
        return iHostUser.getCurUser();
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public boolean isLogin() {
        return UserIdCompat.CC.isValidUid(this.LIZ.getIdString());
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<IUser> observeCurrentUser() {
        return this.LJIIIIZZ.filter(new Predicate() { // from class: X.0oeK
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                UserCenter userCenter = this.a;
                IBaseUserBase iBaseUserBase = (IBaseUserBase) obj;
                if (iBaseUserBase != null) {
                    if (userCenter.LIZJ != null && UserIdCompat.CC.compareEqual(iBaseUserBase.getIdString(), userCenter.LJIIIZ().getIdString())) {
                        return true;
                    }
                    return false;
                }
                userCenter.getClass();
                return false;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<UserAttr> observeCurrentUserAttr() {
        return this.LJIIJ.filter(new Predicate() { // from class: X.0oeS
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return obj != null;
            }
        });
    }

    public final UserApi LJIIIIZZ() {
        if (this.LIZLLL == null) {
            C1713006gX.LIZLLL().getClass();
            this.LIZLLL = (UserApi) LiveClient.get().getService(UserApi.class);
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final boolean isAdmin() {
        UserAttr userAttr;
        if (!isLogin() || (userAttr = this.LJFF) == null) {
            return false;
        }
        return userAttr.isAdmin();
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final boolean isTalkRoomAdmin() {
        boolean z;
        if (LiveFlavorUtils.isDouyin) {
            C1783506ru.d.getClass();
            boolean zLIZ = C1783606rv.LIZ();
            if ((!zLIZ && !LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE.INSTANCE.getValue().booleanValue()) || !isLogin()) {
                return false;
            }
            int linkMode = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode();
            if (linkMode != 32 ? !(linkMode != 8 ? !C270180Abd.LIZ(linkMode, 2) ? !C270180Abd.LIZ(linkMode, 32) || (!C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ) : !C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ : !C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ) : !(!C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ)) {
                z = true;
            } else {
                z = false;
            }
            boolean zLIZIZ = C1783606rv.LIZIZ(LiveRoomPermission.LJIIJJI);
            if (!z) {
                return false;
            }
            if ((!zLIZ || zLIZIZ) && isAdmin()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final boolean supportAdminEditMicName() {
        boolean z;
        if (!LiveFlavorUtils.isDouyin) {
            return false;
        }
        C1783506ru.d.getClass();
        boolean zLIZ = C1783606rv.LIZ();
        if ((!zLIZ && !LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE.INSTANCE.getValue().booleanValue()) || !isLogin()) {
            return false;
        }
        int linkMode = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode();
        if (linkMode != 32 ? !(linkMode != 8 ? !C270180Abd.LIZ(linkMode, 2) ? !C270180Abd.LIZ(linkMode, 32) || (!C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ) : !C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ : !C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ) : !(!C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ)) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZIZ = C1783606rv.LIZIZ(LiveRoomPermission.LJIL);
        if (!isAdmin() || !z) {
            return false;
        }
        if (zLIZ && !zLIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final boolean supportAdminSetCPosition() {
        boolean z;
        if (!LiveFlavorUtils.isDouyin) {
            return false;
        }
        C1783506ru.d.getClass();
        boolean zLIZ = C1783606rv.LIZ();
        if ((!zLIZ && !LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE.INSTANCE.getValue().booleanValue()) || !isLogin()) {
            return false;
        }
        int linkMode = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode();
        if (linkMode != 32 ? !(linkMode != 8 ? !C270180Abd.LIZ(linkMode, 2) ? !C270180Abd.LIZ(linkMode, 32) || (!C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ) : !C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ : !C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ) : !(!C0C07.LLJJJIL.LIZ().booleanValue() && !zLIZ)) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZIZ = C1783606rv.LIZIZ(LiveRoomPermission.LJIJJLI);
        if (!isAdmin() || !z) {
            return false;
        }
        if (zLIZ && !zLIZIZ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public Single<IUser> updateCurrentUser() {
        String str;
        if (this.LIZJ == null) {
            return Single.error(new Exception("userService is null"));
        }
        IUser iUserLJIIIZ = LJIIIZ();
        if (iUserLJIIIZ == null) {
            return Single.error(new RuntimeException("userService.getCurUser() is null"));
        }
        String idString = iUserLJIIIZ.getIdString();
        if (LiveFlavorUtils.isDouyin) {
            str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.user.UserCenter.3
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second;
        } else {
            str = "";
        }
        UserApi userApiLJIIIIZZ = LJIIIIZZ();
        if (userApiLJIIIIZZ == null && C1408560meJ.LIZ.getValue().booleanValue()) {
            return Single.error(new RuntimeException("TTLiveSdk init not ready"));
        }
        return userApiLJIIIIZZ.queryUserFlex(idString, idString, 2L, getSecUserId(idString), str).subscribeOn(Schedulers.io()).map(new AFunctionS235S0000000_30(1)).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new AConsumerS117S0100000_30(this, 558)).doOnError(new C694602gf());
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void markAsOutOfDate(boolean z) {
        this.LIZJ.markAsOutOfDate(z);
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMapExt(HashMap<String, String> map) {
        return queryUserWithParamsMap(map);
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void setRoomAttrsAdminFlag(int i) {
        this.LIZJ.setRoomAttrsAdminFlag(i);
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<C1485210odw> unFollow(UnFollowParams unFollowParams) {
        return LJIIJ(unFollowParams);
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<C1485210odw> unFollowWithRobotVerify(UnFollowWithVerifyParams unFollowWithVerifyParams) {
        return LJIIJ(unFollowWithVerifyParams);
    }

    public void LJIILJJIL(Throwable th) {
        C1484470ock c1484470ockLIZ = C08CE.LIZ("live_login");
        if (c1484470ockLIZ != null) {
            c1484470ockLIZ.LIZLLL(th);
            c1484470ockLIZ.LIZ(false);
        }
    }

    @Override // X.InterfaceC1485280oe3
    public final Single<C1430760nE7<IBaseUser, UserExtra>> LLILZ(String str) {
        return LLILZIL(str, getSecUserId(String.valueOf(str)));
    }

    @Override // X.InterfaceC1485280oe3
    public final void LLILZLL(UserAttr userAttr) {
        this.LJFF = userAttr;
        this.LIZ.setUserAttr(userAttr);
        this.LJIIJ.onNext(userAttr);
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void cache(IBaseUser iBaseUser) {
        if (iBaseUser != null) {
            this.LIZIZ.put(iBaseUser.getIdString(), iBaseUser);
        }
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<C1485210odw> followStateChanged(final String str) {
        return this.LJIIIZ.filter(new Predicate() { // from class: X.0oe2
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return UserIdCompat.CC.compareEqual(((C1485210odw) obj).getUserIdString(), str);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public IMiddlewareUserCenter fromHostUser(IMiddlewareHostUser iMiddlewareHostUser) {
        return new UserCenter((IHostUser) ModelUtilsKt.LIZ(IHostUser.class, iMiddlewareHostUser));
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final boolean interceptOperation(LiveInteractFunction liveInteractFunction) {
        return this.LIZJ.interceptOperation(liveInteractFunction.getFunc());
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<IUser> observeUser(final String str) {
        return this.LJIIIIZZ.filter(new Predicate() { // from class: X.0oeP
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                String str2 = str;
                IBaseUserBase iBaseUserBase = (IBaseUserBase) obj;
                if (iBaseUserBase != null && UserIdCompat.CC.compareEqual(iBaseUserBase.getIdString(), str2)) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithIdExt(String str) {
        String strValidUidOrVal = UserIdCompat.CC.validUidOrVal(str, "0");
        return LLILZIL(strValidUidOrVal, getSecUserId(strValidUidOrVal));
    }

    public static Room LJI(long j) {
        if (RoomContext.wo1(j, null) == null || RoomContext.wo1(j, null).getRoom() == null) {
            return null;
        }
        return RoomContext.wo1(j, null).getRoom().getValue();
    }

    public static FragmentActivity LJII(Context context) {
        if (context == null || (context instanceof Application)) {
            return null;
        }
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LJII(((ContextWrapper) context).getBaseContext());
    }

    public void LJIIL(Throwable th) {
        PublishSubject<IBaseUser> publishSubject = this.LJIIJJI;
        if (publishSubject != null) {
            publishSubject.onError(th);
            this.LJIIJJI = null;
        }
        LiveLoginEvent liveLoginEvent = new LiveLoginEvent();
        liveLoginEvent.success = false;
        RxBus.LIZJ().LIZ(liveLoginEvent);
    }

    @Override // X.InterfaceC1485280oe3
    public final void LLIZLLLIL(C1485210odw c1485210odw) {
        IBaseUser iBaseUser = (IBaseUser) this.LIZIZ.get(c1485210odw.getUserIdString());
        if (iBaseUser != null) {
            iBaseUser.setFollowStatus(c1485210odw.getFollowStatus());
        }
        C1485440oeJ.LIZ(c1485210odw, "notifyFollowStatus kmp User Follow By updateUserFollowStatus FollowPair");
        this.LJIIIZ.onNext(c1485210odw);
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final String getSecUserId(String str) {
        IBaseUserBase iBaseUserBase = (IBaseUserBase) this.LIZIZ.get(str);
        if (iBaseUserBase != null) {
            return iBaseUserBase.getSecUid();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void updateCurrentUserAttr(IUserAttr iUserAttr) {
        UserAttr userAttr = (UserAttr) ModelUtilsKt.LIZ(UserAttr.class, iUserAttr);
        this.LJFF = userAttr;
        this.LIZ.setUserAttr(userAttr);
        this.LJIIJ.onNext(this.LJFF);
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void updateCurrentUserMuted(boolean z) {
        if (this.LJFF == null) {
            this.LJFF = new UserAttr();
        }
        this.LJFF.setMuted(z);
        this.LJIIJ.onNext(this.LJFF);
    }

    public static Pair LJFF(long j) {
        String secUid = null;
        Pair pair = new Pair("0", null);
        Room roomLJI = LJI(j);
        if (roomLJI != null) {
            String ownerUserIdString = roomLJI.getOwnerUserIdString();
            if (roomLJI.getOwner() != null) {
                secUid = roomLJI.getOwner().getSecUid();
            }
            return new Pair(ownerUserIdString, secUid);
        }
        return pair;
    }

    public final <T extends AbsParams> Observable<C1485210odw> LJIIJ(T t2) {
        UnFollowParams unFollowParams = (UnFollowParams) t2;
        if (new SSettingKey<Boolean>() { // from class: X.0Oov
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return LJIIJJI(0, t2.LIZ, unFollowParams.roomId, t2.secUserId, t2.extraParams, unFollowParams.LIZIZ);
        }
        return Observable.create(new AOSubscribeS197S0300000_30(this, unFollowParams, t2, 2));
    }

    public final void LJIILLIIL(IUser iUser) {
        if (iUser != null) {
            this.LIZ = iUser;
            this.LJII.onNext(new C1485580oeX(IBaseUser.Status.Update, iUser));
            this.LIZIZ.put(iUser.getIdString(), iUser);
            this.LJIIIIZZ.onNext(iUser);
            return;
        }
        this.LIZ = new ShadowUser();
    }

    @Override // X.InterfaceC1485280oe3
    public final Observable<C1485210odw> LLIZ(FollowParams followParams) {
        HashMap<String, String> map = followParams.extraParams;
        if (map == null) {
            map = new HashMap<>();
        }
        if (!map.containsKey("from_label")) {
            map.put("from_label", followParams.fromLabel);
        }
        if (!map.containsKey("sync_to_host")) {
            map.put("sync_to_host", "0");
        }
        return LIZLLL(1, followParams.LIZ, followParams.roomId, followParams.secUserId, map, followParams.LIZIZ);
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<C1485210odw> follow(FollowParams followParams) {
        if (C636350Oqs.LIZ()) {
            return LJIIJJI(1, followParams.LIZ, followParams.roomId, followParams.secUserId, followParams.extraParams, followParams.LIZIZ);
        }
        return LJ(1, followParams.LIZ, followParams.secUserId, followParams.roomId, followParams.LIZIZ);
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<C1485210odw> followWithRobotVerify(FollowWithVerifyParams followWithVerifyParams) {
        if (C636350Oqs.LIZ()) {
            return LJIIJJI(1, followWithVerifyParams.LIZ, followWithVerifyParams.roomId, followWithVerifyParams.secUserId, ((FollowParams) followWithVerifyParams).extraParams, followWithVerifyParams.LIZIZ);
        }
        return LJ(1, followWithVerifyParams.LIZ, followWithVerifyParams.secUserId, followWithVerifyParams.roomId, followWithVerifyParams.LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void updateUserFollowStatus(IFollowPair iFollowPair) {
        IBaseUser iBaseUser = (IBaseUser) this.LIZIZ.get(iFollowPair.getUserIdString());
        if (iBaseUser != null) {
            iBaseUser.setFollowStatus(iFollowPair.getFollowStatus());
        }
        C1485440oeJ.LIZ(iFollowPair, "notifyFollowStatus kmp User Follow By updateUserFollowStatus IFollowPair");
        this.LJIIIZ.onNext(ModelUtilsKt.LIZ(C1485210odw.class, iFollowPair));
    }

    public void LJIILIIL(final User user) throws Throwable {
        String idString;
        C1484470ock c1484470ockLIZ = C08CE.LIZ("live_login");
        if (c1484470ockLIZ != null) {
            IUser iUser = this.LIZ;
            Map<String, String> map = c1484470ockLIZ.LIZ;
            if (iUser == null || (idString = iUser.getIdString()) == null) {
                idString = "";
            }
            map.put("old_uid", idString);
        }
        if (this.LJIIJJI != null) {
            IUser iUser2 = (IUser) ModelUtilsKt.LIZ(IUser.class, user);
            this.LIZ = iUser2;
            if (c1484470ockLIZ != null) {
                c1484470ockLIZ.LIZIZ(iUser2);
            }
            updateCurrentUser().subscribe(new SingleObserver<IUser>() { // from class: X.0oeI
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    this.b.LJIILJJIL(th);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(IUser iUser3) {
                    this.b.LJIILL(iUser3, user);
                }
            });
            return;
        }
        if (c1484470ockLIZ == null) {
            return;
        }
        c1484470ockLIZ.LIZLLL(new Exception("loginUpdateEvent is null"));
        c1484470ockLIZ.LIZ(false);
    }

    @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMap(HashMap<String, String> map) {
        UserApi userApiLJIIIIZZ = LJIIIIZZ();
        if (userApiLJIIIIZZ == null && C1408560meJ.LIZ.getValue().booleanValue()) {
            return Single.error(new RuntimeException("TTLiveSdk init not ready"));
        }
        return userApiLJIIIIZZ.queryUserFlex(map).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS117S0100000_30(this, 559)).doOnError(new AConsumerS187S0000000_30(6)).observeOn(AndroidSchedulers.mainThread());
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0oeN] */
    public UserCenter(IHostUser iHostUser) throws Throwable {
        if (iHostUser == null) {
            if (LIVE_USERCENTER_MONITOR_HOSTUSER.INSTANCE.getValue().booleanValue()) {
                try {
                    ALogger.e("UserAccountChangeMonitor", O.C("hostUser is null, did = ", DeviceRegisterManager.getDeviceId()));
                    C1484470ock c1484470ockLIZ = C08CE.LIZ("host_user_null");
                    if (c1484470ockLIZ != null) {
                        c1484470ockLIZ.LIZ(false);
                    }
                    SafetyGuard.ensureNotReachHere("UserAccountChangeMonitor: hostUser is null");
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.us.uti.use97", "mohosusisnu", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        this.LIZJ = iHostUser;
        IUser iUserLJIIIZ = LJIIIZ();
        LJIILLIIL(iUserLJIIIZ);
        final C1484470ock c1484470ockLIZ2 = C08CE.LIZ("init");
        if (c1484470ockLIZ2 != null) {
            c1484470ockLIZ2.LIZIZ(iUserLJIIIZ);
        }
        iHostUser.registerCurrentUserUpdateListener(new C1485360oeB(this));
        iHostUser.registerFollowStatusListener(new InterfaceC1485590oeY() { // from class: X.0oeF
            @Override // X.InterfaceC1485590oeY
            public final void LIZ(C1485210odw c1485210odw) {
                UserCenter userCenter = this.LIZ;
                userCenter.getClass();
                C1485440oeJ.LIZ(c1485210odw, "notifyFollowStatus kmp User Follow By registerFollowStatusListener");
                userCenter.LJIIIZ.onNext(ModelUtilsKt.LIZ(C1485210odw.class, c1485210odw));
                RxBus.LIZJ().LIZ(new FollowStateChangeEvent((IFollowPair) ModelUtilsKt.LIZ(C1485210odw.class, c1485210odw)));
            }
        });
        if (LJIIIZ() != null && UserIdCompat.CC.isValidUid(LJIIIZ().getIdString())) {
            updateCurrentUser().subscribe(new LiveEmptyObserver<IUser>() { // from class: X.0ocl
                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.SingleObserver
                public final void onSuccess(Object obj) {
                    IUser iUser = (IUser) obj;
                    C1484470ock c1484470ock = c1484470ockLIZ2;
                    if (c1484470ock != null) {
                        c1484470ock.LIZJ(iUser);
                        c1484470ockLIZ2.LIZ(true);
                    }
                }

                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onError(Throwable th) {
                    super.onError(th);
                    C1484470ock c1484470ock = c1484470ockLIZ2;
                    if (c1484470ock != null) {
                        c1484470ock.LIZLLL(th);
                        c1484470ockLIZ2.LIZ(true);
                    }
                }
            });
        } else {
            if (c1484470ockLIZ2 == null) {
                return;
            }
            c1484470ockLIZ2.LIZ(true);
        }
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void LIZJ(IBaseUser iBaseUser, boolean z) {
        if (iBaseUser instanceof IUser) {
            if (z) {
                this.LJIIIIZZ.onNext(iBaseUser);
            }
            this.LIZ = (IUser) iBaseUser;
        }
    }

    public void LJIIZILJ(FragmentActivity fragmentActivity, MiddlewareLoginParams middlewareLoginParams) {
        this.LIZJ.login(fragmentActivity, this.LJIIL, middlewareLoginParams.getMsg(), middlewareLoginParams.getImageUrl(), middlewareLoginParams.getFromType(), middlewareLoginParams.getSource(), middlewareLoginParams.getEnterFrom(), middlewareLoginParams.getEnterMethod(), middlewareLoginParams.getActionType(), middlewareLoginParams.getBundle());
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Single<C1430760nE7<IBaseUser, UserExtra>> LIZIZ(Map<String, String> map, Map<String, String> map2) {
        UserApi userApiLJIIIIZZ = LJIIIIZZ();
        if (userApiLJIIIIZZ == null && C1408560meJ.LIZ.getValue().booleanValue()) {
            return Single.error(new RuntimeException("TTLiveSdk init not ready"));
        }
        return userApiLJIIIIZZ.queryUserWithHeaders(map, map2).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS117S0100000_30(this, 561)).doOnError(new AConsumerS187S0000000_30(7)).observeOn(AndroidSchedulers.mainThread());
    }

    public void LJIILL(IUser iUser, IBaseUser iBaseUser) {
        C1484470ock c1484470ockLIZ = C08CE.LIZ("live_login");
        PublishSubject<IBaseUser> publishSubject = this.LJIIJJI;
        if (publishSubject != null) {
            publishSubject.onNext(iUser);
            this.LJIIJJI.onComplete();
            this.LJIIJJI = null;
        }
        LiveLoginEvent liveLoginEvent = new LiveLoginEvent();
        liveLoginEvent.success = true;
        liveLoginEvent.LIZ = (IBaseUser) ModelUtilsKt.LIZ(IUser.class, iBaseUser);
        RxBus.LIZJ().LIZ(liveLoginEvent);
        this.LJII.onNext(new C1485580oeX(IBaseUser.Status.Login, (IBaseUser) ModelUtilsKt.LIZ(IUser.class, iBaseUser)));
        LJIILLIIL(iUser);
        if (c1484470ockLIZ != null) {
            c1484470ockLIZ.LIZJ(iUser);
            c1484470ockLIZ.LIZ(false);
        }
    }

    @Override // X.InterfaceC1485280oe3
    public final Single<C1430760nE7<IBaseUser, UserExtra>> LLILZIL(String str, String str2) {
        UserApi userApiLJIIIIZZ = LJIIIIZZ();
        if (userApiLJIIIIZZ == null && C1408560meJ.LIZ.getValue().booleanValue()) {
            return Single.error(new RuntimeException("TTLiveSdk init not ready"));
        }
        return userApiLJIIIIZZ.queryUserFlex(str, str, 2L, str2, 0).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS117S0100000_30(this, 560)).doOnError(new C694602gf()).observeOn(AndroidSchedulers.mainThread());
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<IBaseUser> login(Context context, MiddlewareLoginParams middlewareLoginParams) {
        if (context.getResources().getConfiguration().orientation == 2) {
            C2359291HGy.LJII = "0";
            MiddlewareLiveLogger.LJ = "0";
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZ("ttlive_room_exit", "user login cause to hide interaction");
            if (VideoContext.getVideoContext(context) != null) {
                VideoContext.getVideoContext(context).exitFullScreen();
            }
            RxBus.LIZJ().LIZ(new C1139804Rd(1, "login"));
        }
        FragmentActivity fragmentActivityLJII = LJII(context);
        if (fragmentActivityLJII != null) {
            if (this.LIZJ == null && new SSettingKey<Boolean>() { // from class: X.0On8
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                ALogger.e("UserCenter", "userService is null");
                return Observable.error(new Exception("userService is null"));
            }
            LJIIZILJ(fragmentActivityLJII, middlewareLoginParams);
            PublishSubject<IBaseUser> publishSubjectCreate = PublishSubject.create();
            this.LJIIJJI = publishSubjectCreate;
            return publishSubjectCreate.observeOn(AndroidSchedulers.mainThread());
        }
        throw new IllegalArgumentException("Argument \"context\" cannot be transformed to FragmentActivity in UserCenter.login() method. ");
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<? extends IFollowPair> followWithSync(Context context, IRoom iRoom, FollowParams followParams) {
        return follow(followParams);
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Observable<? extends IFollowPair> unFollowWithSync(Context context, IRoom iRoom, UnFollowParams unFollowParams) {
        return LJIIJ(unFollowParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Observable LJ(int i, String str, String str2, long j, boolean z) {
        HashMap map = new HashMap();
        Pair pairLJFF = LJFF(j);
        if (UserIdCompat.CC.isValidUid((String) pairLJFF.first)) {
            map.put("anchor_id", pairLJFF.first);
            map.put("anchor_open_id", pairLJFF.first);
        }
        Object obj = pairLJFF.second;
        if (obj != null) {
            map.put("sec_anchor_id", obj);
        }
        return LIZLLL(i, str, j, str2, map, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<X.C1485210odw> LJIIJJI(int r7, java.lang.String r8, long r9, java.lang.String r11, java.util.HashMap<java.lang.String, java.lang.String> r12, boolean r13) {
        /*
            r6 = this;
            if (r12 != 0) goto L7
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
        L7:
            android.util.Pair r2 = LJFF(r9)
            java.lang.Object r0 = r2.first
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = com.bytedance.android.live.base.model.user.UserIdCompat.CC.isValidUid(r0)
            if (r0 == 0) goto L23
            java.lang.Object r1 = r2.first
            java.lang.String r0 = "anchor_id"
            r12.put(r0, r1)
            java.lang.Object r1 = r2.first
            java.lang.String r0 = "anchor_open_id"
            r12.put(r0, r1)
        L23:
            java.lang.Object r1 = r2.second
            if (r1 == 0) goto L2c
            java.lang.String r0 = "sec_anchor_id"
            r12.put(r0, r1)
        L2c:
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = LJI(r9)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r1 = r0.getCurrentScene()
            java.lang.String r0 = "report_from_pre"
            boolean r0 = r12.containsKey(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = "report_from_label"
            boolean r0 = r12.containsKey(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = "report_from_action"
            boolean r0 = r12.containsKey(r0)
            if (r0 != 0) goto L5f
        L54:
            if (r5 != 0) goto L64
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.LIVE_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
        L5f:
            io.reactivex.Observable r0 = r6.LIZLLL(r7, r8, r9, r11, r12, r13)
            return r0
        L64:
            r0 = 1
            if (r1 == r0) goto Le3
            r0 = 2
            if (r1 == r0) goto Ld8
            r0 = 5
            if (r1 == r0) goto Lce
            r0 = 7
            if (r1 == r0) goto Ld8
            r0 = 8
            if (r1 == r0) goto Lce
            r0 = 9
            if (r1 == r0) goto Lc4
            r0 = 11
            if (r1 == r0) goto Lc4
            r0 = 12
            if (r1 == r0) goto Lce
            boolean r0 = r5.isOfficialChannelRoom
            if (r0 == 0) goto L8e
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.OFFICIAL_ROOM_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
            goto L5f
        L8e:
            long r3 = r5.getLiveRoomMode()
            com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode.Media
            long r1 = r0.getValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto La6
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.MEDIA_ROOM_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
            goto L5f
        La6:
            boolean r0 = r5.isVsLive()
            if (r0 != 0) goto Lba
            boolean r0 = r5.isReplay
            if (r0 != 0) goto Lba
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.LIVE_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
            goto L5f
        Lba:
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.VS_ROOM_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
            goto L5f
        Lc4:
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.KTV_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
            goto L5f
        Lce:
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.TALK_ROOM_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
            goto L5f
        Ld8:
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.MULTI_USER_ROOM_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
            goto L5f
        Le3:
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.PK_DEFAULT
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r12.putAll(r0)
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.user.UserCenter.LJIIJJI(int, java.lang.String, long, java.lang.String, java.util.HashMap, boolean):io.reactivex.Observable");
    }

    public final Observable<C1485210odw> LIZLLL(int i, final String str, long j, final String str2, HashMap<String, String> map, final boolean z) {
        String secUserId;
        int i2;
        Observable<C941030aUE<C1485240odz>> observableUnfollow;
        final HashMap map2 = new HashMap(map);
        map.remove("web_page_source");
        if (TextUtils.isEmpty(str2)) {
            secUserId = getSecUserId(str);
        } else {
            secUserId = str2;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int value = ((IInteractService) ServiceManager.getService(IInteractService.class)).tryGetTargetUserType(this.LIZ.getIdString()).getValue();
        int value2 = ((IInteractService) ServiceManager.getService(IInteractService.class)).tryGetTargetUserType(str).getValue();
        if (this.LJ == null) {
            C1713006gX.LIZLLL().getClass();
            this.LJ = (FollowApi) LiveClient.get().getService(FollowApi.class);
        }
        FollowApi followApi = this.LJ;
        if (followApi == null && C1408560meJ.LIZ.getValue().booleanValue()) {
            return Observable.error(new RuntimeException("TTLiveSdk init not ready"));
        }
        if (i == 1) {
            observableUnfollow = followApi.follow(i, str, str, j, this.LIZ.getSecUid(), secUserId, value, value2, map);
            i2 = 1;
        } else {
            i2 = 1;
            observableUnfollow = followApi.unfollow(i, this.LIZ.getSecUid(), str, str, secUserId, j, map);
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Object[] objArr = new Object[i2];
        objArr[0] = ((C1631590sS2) observableUnfollow.compose(new C945080aal()).map(new Function(str, map2, z, str2) { // from class: X.0odx
            public final /* synthetic */ HashMap a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.c = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                HashMap map3 = this.a;
                String str3 = this.b;
                String str4 = this.c;
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                map3.put("log_id", c1430760nE7.logId);
                int i3 = ((C1485240odz) c1430760nE7.data).LIZ;
                C1485210odw c1485210odw = new C1485210odw();
                if (i3 == 1) {
                    c1485210odw.LJFF = 1;
                } else if (i3 == 2) {
                    c1485210odw.LJFF = 2;
                } else {
                    c1485210odw.LJFF = 0;
                }
                String strUserId = UserIdCompat.CC.userId(str3, String.valueOf(str3));
                c1485210odw.LIZIZ = strUserId;
                c1485210odw.LIZ = UserIdCompat.CC.toAwemeUserId(strUserId);
                c1485210odw.LJ = str4;
                return c1485210odw;
            }
        }).as(new C923850a2W())).LIZ;
        Observable<C1485210odw> observable = (Observable) C624702Pa.LIZ(C624702Pa.LIZJ("io.reactivex.internal.operators.observable.ObservablePublish", "create", objArr), "refCount", new Object[0]);
        observable.subscribe(new AConsumerS0S1201200_30(i, j, jUptimeMillis, this, str, map2, 0), new AConsumerS0S1201200_30(i, j, jUptimeMillis, this, str, map2, 1));
        return observable;
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void showFollowDialog(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z) {
        showFollowDialog(str, onClickListener, context, str2, str3, str4, z, false, "", "", null);
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void showFollowDialog(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        showFollowDialog(str, onClickListener, context, str2, str3, str4, z, false, "", "", onCancelListener);
    }

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final void showFollowDialog(String str, final DialogInterface.OnClickListener onClickListener, Context context, final String str2, final String str3, final String str4, boolean z, final boolean z2, final String str5, final String str6, final DialogInterface.OnCancelListener onCancelListener) {
        if (context == null) {
            return;
        }
        if (z) {
            HashMap map = new HashMap();
            map.put("follow_source", str2);
            map.put("source", str3);
            map.put("enter_from", str3);
            map.put("user_id", str4);
            if (z2) {
                map.put("event_type", "show");
                map.put("event_belong", UGCMonitor.TYPE_VIDEO);
                map.put("event_module", "toast");
                if (!StringUtils.isEmpty(str5)) {
                    map.put("event_page", str5);
                }
                if (!StringUtils.isEmpty(str6)) {
                    map.put("enter_from", str6);
                }
            }
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LJI().logV3("unfollow_popup", map);
        }
        C0BVD.LIZ().getClass();
        LiveDialog.Builder builderLIZIZ = C0BVD.LIZIZ(context);
        builderLIZIZ.LJFF(R.string.__res_0x7f11a3ee);
        builderLIZIZ.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS547S0100000_20(onCancelListener, 1));
        builderLIZIZ.LIZIZ(0, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.06cf
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                String str7 = str2;
                String str8 = str4;
                String str9 = str3;
                boolean z3 = z2;
                String str10 = str5;
                String str11 = str6;
                DialogInterface.OnClickListener onClickListener2 = onClickListener;
                try {
                    new JSONObject().put("source", str7);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.us.use109", "lam9foldia17", "org/json/JSONException", ProfileManager.VERSION);
                }
                HashMap map2 = new HashMap();
                map2.put("follow_source", str7);
                map2.put("user_id", String.valueOf(str8));
                map2.put("enter_from", str9);
                map2.put("source", str9);
                if (z3) {
                    map2.put("event_type", "click");
                    map2.put("event_belong", UGCMonitor.TYPE_VIDEO);
                    map2.put("event_module", "toast");
                    if (!StringUtils.isEmpty(str10)) {
                        map2.put("event_page", str10);
                    }
                    if (!StringUtils.isEmpty(str11)) {
                        map2.put("enter_from", str11);
                    }
                }
                ((C1486070ofK) TTLiveSDKContext.getHostService()).LJI().logV3("unfollow_popup_confirm", map2);
                if (onClickListener2 != null) {
                    onClickListener2.onClick(dialogInterface, i);
                }
                dialogInterface.dismiss();
            }
        });
        builderLIZIZ.LIZ.LJII = new DialogInterface.OnCancelListener() { // from class: X.0oeM
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                UserCenter userCenter = this.a;
                DialogInterface.OnCancelListener onCancelListener2 = onCancelListener;
                userCenter.getClass();
                if (onCancelListener2 != null && new SSettingKey<Boolean>() { // from class: X.0oeQ
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    onCancelListener2.onCancel(dialogInterface);
                }
            }
        };
        builderLIZIZ.LJII();
    }
}
