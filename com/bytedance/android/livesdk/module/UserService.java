package com.bytedance.android.livesdk.module;

import X.AbstractC212611182c;
import X.C04QB;
import X.C0BZN;
import X.C0E5W;
import X.C1139804Rd;
import X.C1486070ofK;
import X.C1534205sn;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C289910BHu;
import X.C294390BZa;
import X.C297010Bdo;
import X.C307070Bu2;
import X.C936910aNa;
import X.C957840avL;
import X.C957850avM;
import X.InterfaceC1481580oY5;
import X.InterfaceC1485280oe3;
import X.InterfaceC295540BbR;
import X.InterfaceC808780VhJ;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.base.utils.AbstractUser;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.AuthorizeResultWithSource;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostUser;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.authorize.AuthorizeGuideService;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.ClickSourceLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.user.UnFollowWithVerifyParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public class UserService implements IUserService {
    public UserService() {
        ServiceManager.registerService(IMiddlewareUserService.class, this);
    }

    @Override // com.bytedance.android.live.user.IMiddlewareUserService
    public InterfaceC1485280oe3 user() {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService == null || (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) == null) {
            return new InterfaceC1485280oe3() { // from class: X.0oe4
                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final boolean LIZ() {
                    return false;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void LIZJ(IBaseUser user, boolean z) {
                    Intrinsics.checkNotNullParameter(user, "user");
                }

                @Override // X.InterfaceC1485280oe3
                public final void LLILZLL(UserAttr userAttr) {
                }

                @Override // X.InterfaceC1485280oe3
                public final void LLIZLLLIL(C1485210odw c1485210odw) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void cache(IBaseUser iBaseUser) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final IMiddlewareUserCenter fromHostUser(IMiddlewareHostUser iMiddlewareHostUser) {
                    return this;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final String getCurrentUserIdStr() {
                    return "";
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final String getSecUserId(String userId) {
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    return "";
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final String getSessionKey() {
                    return "";
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final boolean interceptOperation(LiveInteractFunction liveInteractFunction) {
                    return false;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final boolean isAdmin() {
                    return false;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final boolean isLogin() {
                    return false;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final boolean isTalkRoomAdmin() {
                    return false;
                }

                @Override // X.InterfaceC1485280oe3
                public final C930600aDP m6() {
                    return null;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void markAsOutOfDate(boolean z) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMapExt(HashMap<String, String> map) {
                    return null;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void setRoomAttrsAdminFlag(int i) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void showFollowDialog(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void showFollowDialog(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z, DialogInterface.OnCancelListener onCancelListener) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void showFollowDialog(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6, DialogInterface.OnCancelListener onCancelListener) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final boolean supportAdminEditMicName() {
                    return false;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final boolean supportAdminSetCPosition() {
                    return false;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void updateCurrentUserAttr(IUserAttr iUserAttr) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void updateCurrentUserMuted(boolean z) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final void updateUserFollowStatus(IFollowPair iFollowPair) {
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final IBaseUser copyCurrentUser() {
                    AbstractUser mockInst = AbstractUser.mockInst;
                    Intrinsics.checkNotNullExpressionValue(mockInst, "mockInst");
                    return mockInst;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final IUserAttr getUserUserAttr() {
                    return new UserAttr();
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Flowable<C1485580oeX> currentUserStateChange() {
                    int i = Flowable.a;
                    C1632020sSj c1632020sSj = C1632020sSj.b;
                    Intrinsics.checkNotNullExpressionValue(c1632020sSj, "empty(...)");
                    return c1632020sSj;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<C1485210odw> followStateChanged() {
                    Observable<C1485210odw> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final IUser getCurrentUser() {
                    AbstractUser mockInst = AbstractUser.mockInst;
                    Intrinsics.checkNotNullExpressionValue(mockInst, "mockInst");
                    return mockInst;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<IUser> observeCurrentUser() {
                    Observable<IUser> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<UserAttr> observeCurrentUserAttr() {
                    Observable<UserAttr> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Single<IUser> updateCurrentUser() {
                    Single<IUser> singleNever = Single.never();
                    Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
                    return singleNever;
                }

                @Override // X.InterfaceC1485280oe3
                public final Single<C1430760nE7<IBaseUser, UserExtra>> LLILZ(String id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    Single<C1430760nE7<IBaseUser, UserExtra>> singleNever = Single.never();
                    Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
                    return singleNever;
                }

                @Override // X.InterfaceC1485280oe3
                public final Observable<C1485210odw> LLIZ(FollowParams followParams) {
                    Observable<C1485210odw> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<C1485210odw> follow(FollowParams followParams) {
                    Observable<C1485210odw> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<C1485210odw> followWithRobotVerify(FollowWithVerifyParams followWithVerifyParams) {
                    Observable<C1485210odw> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<IUser> observeUser(String userId) {
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    Observable<IUser> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithIdExt(String str) {
                    Single<C1430760nE7<IBaseUser, UserExtra>> singleNever = Single.never();
                    Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
                    return singleNever;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMap(HashMap<String, String> map) {
                    Single<C1430760nE7<IBaseUser, UserExtra>> singleNever = Single.never();
                    Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
                    return singleNever;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<C1485210odw> unFollow(UnFollowParams unFollowParams) {
                    Observable<C1485210odw> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<C1485210odw> unFollowWithRobotVerify(UnFollowWithVerifyParams unFollowWithVerifyParams) {
                    Observable<C1485210odw> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<C1485210odw> followStateChanged(String str) {
                    Observable<C1485210odw> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Single<C1430760nE7<IBaseUser, UserExtra>> LIZIZ(Map<String, String> map, Map<String, String> map2) {
                    Single<C1430760nE7<IBaseUser, UserExtra>> singleNever = Single.never();
                    Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
                    return singleNever;
                }

                @Override // X.InterfaceC1485280oe3
                public final Single<C1430760nE7<IBaseUser, UserExtra>> LLILZIL(String id, String str) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    Single<C1430760nE7<IBaseUser, UserExtra>> singleNever = Single.never();
                    Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
                    return singleNever;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<IBaseUser> login(Context context, MiddlewareLoginParams middlewareLoginParams) {
                    Observable<IBaseUser> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<? extends IFollowPair> followWithSync(Context context, IRoom iRoom, FollowParams followParams) {
                    Observable<? extends IFollowPair> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }

                @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
                public final Observable<? extends IFollowPair> unFollowWithSync(Context context, IRoom iRoom, UnFollowParams unFollowParams) {
                    Observable<? extends IFollowPair> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }
            };
        }
        return interfaceC1485280oe3LJIIIIZZ;
    }

    @Override // com.bytedance.android.live.user.IUserService, com.bytedance.android.live.user.IMiddlewareUserService
    public Single<AuthorizeResultWithSource> resumeShowAuthorizeGuideDialogAfterSwitchedToPortrait(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return AuthorizeGuideService.LIZIZ(fragmentActivity);
    }

    @Override // com.bytedance.android.live.user.IUserServiceForSaas
    public long getAuthToastTimeWithID(String str) {
        String str2;
        if (str == null || (str2 = LivePluginProperties.LJIIZILJ.LIZ().get(str)) == null) {
            return 0L;
        }
        return Long.parseLong(str2);
    }

    @Override // com.bytedance.android.live.user.IUserServiceForSaas
    public void showAuthOrDailyToast(boolean z) {
        String currentUserIdStr;
        if (user().isLogin() && (currentUserIdStr = user().getCurrentUserIdStr()) != null && currentUserIdStr.length() != 0) {
            PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LJIIZILJ;
            HashMap<String, String> mapLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
            HashMap<String, String> map = mapLIZ;
            IUser currentUser = user().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
            long authToastTimeWithID = getAuthToastTimeWithID(currentUser.getIdString());
            C1606010rmm.LIZIZ.LJIILL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lastTimeForVideo:");
            sb.append(-1L);
            sb.append(" lastTimeForLive:");
            sb.append(authToastTimeWithID);
            ALogger.d("AuthToast", StringBuilderCache.release(sb));
            if (!TimeUtils.isToday(Math.max(authToastTimeWithID, -1L))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showAuthToast :id: ");
                sb2.append(currentUser.getUserId());
                sb2.append("  isDailyToast:");
                sb2.append(z);
                ALogger.d("AuthToast", StringBuilderCache.release(sb2));
                map.put(currentUser.getIdString(), String.valueOf(System.currentTimeMillis()));
                C289910BHu.LJ(pluginProperty, map);
                showAuthToast(currentUser, z);
            }
        }
    }

    private final String getSecUid(UserProfileEvent userProfileEvent, String str) {
        String str2 = userProfileEvent.secUserId;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            return userProfileEvent.secUserId;
        }
        return user().getSecUserId(str);
    }

    @Override // com.bytedance.android.live.user.IUserService, com.bytedance.android.live.user.IMiddlewareUserService
    public Single<Boolean> ensureVcdAuthorized(FragmentActivity fragmentActivity, VcdAuthorizationSource source) {
        User owner;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!LiveFlavorUtils.isDouyin) {
            Single<Boolean> singleJust = Single.just(Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            return singleJust;
        }
        String str = C1534205sn.LIZ;
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null && (owner = currentRoom.getOwner()) != null && owner.isVcdAdversaryContentAuthorized()) {
            if (AuthorizeGuideService.LIZIZ != null) {
                Single<Boolean> singleJust2 = Single.just(Boolean.FALSE);
                Intrinsics.checkNotNullExpressionValue(singleJust2, "just(...)");
                return singleJust2;
            }
            if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().isVcdAdversaryContentAuthorized() && source != VcdAuthorizationSource.LINK_IN_ROOM) {
                Single<Boolean> singleJust3 = Single.just(Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(singleJust3, "just(...)");
                return singleJust3;
            }
            return AuthorizeGuideService.LIZJ(AuthorizeGuideService.LIZ(source), fragmentActivity);
        }
        Single<Boolean> singleJust4 = Single.just(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(singleJust4, "just(...)");
        return singleJust4;
    }

    @Override // com.bytedance.android.live.user.IUserService, com.bytedance.android.live.user.IMiddlewareUserService
    public boolean showAuthorizeGuideDialogAfterSwitchToPortrait(FragmentActivity fragmentActivity, VcdAuthorizationSource source) {
        Room currentRoom;
        User owner;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!OrientationUtils.LJIIIIZZ(fragmentActivity) || !LiveFlavorUtils.isDouyin || (currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom()) == null || (owner = currentRoom.getOwner()) == null || !owner.isVcdAdversaryContentAuthorized() || AuthorizeGuideService.LIZIZ != null || (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().isVcdAdversaryContentAuthorized() && source != VcdAuthorizationSource.LINK_IN_ROOM)) {
            return false;
        }
        AuthorizeGuideService.LIZ(source);
        C2359291HGy.LJII = "0";
        MiddlewareLiveLogger.LJ = "0";
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ("ttlive_room_exit", "showAuthorizeGuide cause to hide interaction");
        RxBus.LIZJ().LIZ(new C1139804Rd(1));
        return true;
    }

    private final void showAuthToast(IBaseUser iBaseUser, boolean z) {
        String nickName;
        String value;
        if (iBaseUser == null || (nickName = iBaseUser.getNickName()) == null) {
            return;
        }
        if (nickName.length() > 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(nickName.charAt(0));
            sb.append('*');
            sb.append(nickName.charAt(nickName.length() - 1));
            nickName = StringBuilderCache.release(sb);
        } else if (nickName.length() == 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(nickName.charAt(0));
            sb2.append('*');
            nickName = StringBuilderCache.release(sb2);
        } else if (nickName.length() != 1) {
            nickName = "*";
        }
        if (z) {
            value = LiveConfigSettingKeys.LIVE_AUTH_TIP_FORMAT_V2.getValue();
        } else {
            value = LiveConfigSettingKeys.LIVE_AUTH_TIP_FORMAT.getValue();
        }
        if (!TextUtils.isEmpty(value)) {
            Intrinsics.checkNotNull(value);
            if (StringsKt__StringsKt.contains$default((CharSequence) value, (CharSequence) "%s", false, 2, (Object) null)) {
                String str = String.format(value, Arrays.copyOf(new Object[]{nickName}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                ToastUtil.centerToast(str);
            }
        }
    }

    private final Uri getUri(Uri uri, String str, String str2) {
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str3 : uri.getQueryParameterNames()) {
            if (Intrinsics.areEqual("url", str3)) {
                builderClearQuery.appendQueryParameter(str3, str);
            } else if (Intrinsics.areEqual("fallback_url", str3)) {
                builderClearQuery.appendQueryParameter(str3, str2);
            } else {
                builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    @Override // com.bytedance.android.live.user.IUserService, com.bytedance.android.live.user.IMiddlewareUserService
    public void showVcdContentGrant(FragmentActivity context, String content, String source, final InterfaceC808780VhJ callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).showVcdContentGrant(context, content, source, new InterfaceC808780VhJ() { // from class: X.0oY4
            @Override // X.InterfaceC808780VhJ
            public final void LIZ() {
                callback.LIZ();
            }

            @Override // X.InterfaceC808780VhJ
            public final void LIZIZ() {
                callback.LIZIZ();
            }

            @Override // X.InterfaceC808780VhJ
            public final void onAuthorized() {
                IUser currentUser = this.LIZ.user().getCurrentUser();
                currentUser.setVcdAdversaryAuthorizeState(true, currentUser.isVcdAdversaryRelationAuthorized());
                callback.onAuthorized();
            }
        });
    }

    @Override // com.bytedance.android.live.user.IUserService, com.bytedance.android.live.user.IMiddlewareUserService
    public void showVcdRelationshipGrant(FragmentActivity context, String content, String source, final InterfaceC808780VhJ callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).showVcdRelationshipGrant(context, content, source, new InterfaceC808780VhJ() { // from class: X.0oY3
            @Override // X.InterfaceC808780VhJ
            public final void LIZ() {
                callback.LIZ();
            }

            @Override // X.InterfaceC808780VhJ
            public final void LIZIZ() {
                callback.LIZIZ();
            }

            @Override // X.InterfaceC808780VhJ
            public final void onAuthorized() {
                IUser currentUser = this.LIZ.user().getCurrentUser();
                currentUser.setVcdAdversaryAuthorizeState(currentUser.isVcdAdversaryContentAuthorized(), true);
                callback.onAuthorized();
            }
        });
    }

    private final String getFallbackScheme(String str, String str2, String str3, UserProfileEvent userProfileEvent) {
        String str4;
        if (!TextUtils.isEmpty(str)) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("sec_user_id", str2).appendQueryParameter("user_id", str3).appendQueryParameter("interact_log_label", userProfileEvent.interactLogLabel).appendQueryParameter("event_module", userProfileEvent.mEventModule).appendQueryParameter("source", userProfileEvent.mSource).appendQueryParameter("click_user_position", userProfileEvent.mClickUserPosition).appendQueryParameter("report_source", userProfileEvent.mReportSource).appendQueryParameter("report_type_for_log", userProfileEvent.mReportTypeForLog).appendQueryParameter("commont_report_model", GsonProtectorUtils.toJson(C0E5W.LIZJ, userProfileEvent.mCommentReportModel));
            if (userProfileEvent.getShowSendGift()) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            String string = builderAppendQueryParameter.appendQueryParameter("send_gift", str4).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public final DialogFragment showLynxProfileDialog(Context context, IRoom iRoom, String enterLiveSource, UserProfileEvent event, int i, DataCenter dataCenter) {
        C957850avM value;
        String strLIZJ;
        String idString;
        String path;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(enterLiveSource, "enterLiveSource");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (context != null && iRoom != null && (value = C957840avL.LIZ.getValue()) != null && value.LIZ()) {
            if (OrientationUtils.LJ(i)) {
                strLIZJ = value.LIZIZ();
            } else {
                strLIZJ = value.LIZJ();
            }
            IBaseUser iBaseUser = event.user;
            if (iBaseUser == null) {
                idString = event.getUserIdStr();
            } else {
                idString = iBaseUser.getIdString();
            }
            try {
                Uri uri = Uri.parse(strLIZJ);
                String queryParameter = uri.getQueryParameter("url");
                String queryParameter2 = uri.getQueryParameter("fallback_url");
                Intrinsics.checkNotNull(idString);
                String secUid = getSecUid(event, idString);
                String fallbackScheme = getFallbackScheme(queryParameter2, secUid, idString, event);
                Uri uri2 = Uri.parse(queryParameter);
                path = uri2.getPath();
                Intrinsics.checkNotNull(path);
                try {
                    Intrinsics.checkNotNull(uri2);
                    String strValueOf = String.valueOf(getUriBuilder(uri2, secUid, idString, iRoom, event, enterLiveSource, dataCenter));
                    Intrinsics.checkNotNull(uri);
                    Uri uri3 = getUri(uri, strValueOf, fallbackScheme);
                    IWebDialogBuilder margin = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildLynxDialog(strValueOf, fallbackScheme, null).setHeight(UriUtils.optInteger(uri3, "height", 400)).setWidth(UriUtils.optInteger(uri3, "width", (int) C1621630sBy.LJJIJ(C1621630sBy.LJJI()))).setMargin(UriUtils.optInteger(uri3, "margin", 0));
                    if (UriUtils.optInteger(uri3, "landscape_custom_height", 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    IWebDialogBuilder gravity = margin.setLandScapeCustomHeight(z).setGravity(80);
                    if (UriUtils.optInteger(uri3, "pull_down_close", 0) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    IWebDialogBuilder lynxThreadStrategy = gravity.setPullDownClose(z2).setLynxThreadStrategy(UriUtils.optInteger(uri3, "lynx_thread", 0));
                    if (UriUtils.optInteger(uri3, "show_dim", 1) == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    return lynxThreadStrategy.setShowDim(z3).build();
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.mod.UserService", "showLynxProfileDialog", "java/lang/Exception", ProfileManager.VERSION);
                    C936910aNa.LJII("ttlive_lynx_fallback", 1, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "profile"), TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path)));
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                path = "";
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.user.IUserService
    public HybridDialog showLynxProfileDialogNew(Context context, Room room, String enterLiveSource, UserProfileEvent event, int i, DataCenter dataCenter) {
        String strLIZJ;
        String idString;
        Uri uri;
        String secUid;
        String fallbackScheme;
        Uri uri2;
        String path;
        IBrowserService iBrowserService;
        String str;
        String str2;
        String str3;
        Uri uriBuild;
        Intrinsics.checkNotNullParameter(enterLiveSource, "enterLiveSource");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        HybridDialog hybridDialog = null;
        if (context == null || room == null) {
            return null;
        }
        C957850avM value = C957840avL.LIZ.getValue();
        if (value != null && value.LIZ()) {
            if (OrientationUtils.LJ(i)) {
                strLIZJ = value.LIZIZ();
            } else {
                strLIZJ = value.LIZJ();
            }
            IBaseUser iBaseUser = event.user;
            if (iBaseUser == null) {
                idString = event.getUserIdStr();
            } else {
                idString = iBaseUser.getIdString();
            }
            String str4 = "";
            try {
                uri = Uri.parse(strLIZJ);
                String queryParameter = uri.getQueryParameter("url");
                String queryParameter2 = uri.getQueryParameter("fallback_url");
                Intrinsics.checkNotNull(idString);
                secUid = getSecUid(event, idString);
                fallbackScheme = getFallbackScheme(queryParameter2, secUid, idString, event);
                uri2 = Uri.parse(queryParameter);
                path = uri2.getPath();
                Intrinsics.checkNotNull(path);
                try {
                    Intrinsics.checkNotNull(uri2);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e2) {
                e = e2;
                hybridDialog = null;
            }
            try {
                String strValueOf = String.valueOf(getUriBuilder(uri2, secUid, idString, room, event, enterLiveSource, dataCenter));
                Intrinsics.checkNotNull(uri);
                Uri uri3 = getUri(uri, strValueOf, fallbackScheme);
                String renderUrlByH5Service = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getRenderUrlByH5Service(strValueOf);
                iBrowserService = (IBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                Uri.Builder builderAppendQueryParameter = AnnieHelper.createLynxSchemeBuilderByUrl(renderUrlByH5Service).appendQueryParameter("type", "popup").appendQueryParameter("height", String.valueOf(UriUtils.optInteger(uri3, "height", 400))).appendQueryParameter("width", String.valueOf(UriUtils.optInteger(uri3, "width", (int) C1621630sBy.LJJIJ(C1621630sBy.LJJI())))).appendQueryParameter("margin", String.valueOf(UriUtils.optInteger(uri3, "margin", 0)));
                String str5 = "0";
                if (UriUtils.optInteger(uri3, "landscape_custom_height", 0) != 1) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("landscape_custom_height", str).appendQueryParameter("gravity", "bottom");
                if (UriUtils.optInteger(uri3, "pull_down_close", 0) != 1) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("pull_down_close", str2);
                if (UriUtils.optInteger(uri3, "lynx_thread", 0) != 1) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("lynx_thread", str3);
                if (UriUtils.optInteger(uri3, "show_dim", 1) == 1) {
                    str5 = ProfileManager.VERSION;
                }
                uriBuild = builderAppendQueryParameter4.appendQueryParameter("show_dim", str5).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                hybridDialog = null;
            } catch (Exception e3) {
                e = e3;
                hybridDialog = null;
                str4 = path;
                CatcherTrace.reportThrowable(e, "c.b.a.li.mod.UserService", "showLynxProfileDialogNew", "java/lang/Exception", ProfileManager.VERSION);
                C936910aNa.LJII("ttlive_lynx_fallback", 1, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "profile"), TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str4)));
                return hybridDialog;
            }
            try {
                return iBrowserService.showHybridDialog(context, uriBuild, null);
            } catch (Exception e4) {
                e = e4;
                str4 = path;
                CatcherTrace.reportThrowable(e, "c.b.a.li.mod.UserService", "showLynxProfileDialogNew", "java/lang/Exception", ProfileManager.VERSION);
                C936910aNa.LJII("ttlive_lynx_fallback", 1, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "profile"), TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str4)));
                return hybridDialog;
            }
        }
        return hybridDialog;
    }

    @Override // com.bytedance.android.live.user.IUserService
    public DialogFragment showLynxProfileDialog(Context context, Room room, String enterLiveSource, UserProfileEvent event, int i, DataCenter dataCenter) {
        C957850avM value;
        String strLIZJ;
        String idString;
        String path;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(enterLiveSource, "enterLiveSource");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (context != null && room != null && (value = C957840avL.LIZ.getValue()) != null && value.LIZ()) {
            if (OrientationUtils.LJ(i)) {
                strLIZJ = value.LIZIZ();
            } else {
                strLIZJ = value.LIZJ();
            }
            IBaseUser iBaseUser = event.user;
            if (iBaseUser == null) {
                idString = event.getUserIdStr();
            } else {
                idString = iBaseUser.getIdString();
            }
            try {
                Uri uri = Uri.parse(strLIZJ);
                String queryParameter = uri.getQueryParameter("url");
                String queryParameter2 = uri.getQueryParameter("fallback_url");
                Intrinsics.checkNotNull(idString);
                String secUid = getSecUid(event, idString);
                String fallbackScheme = getFallbackScheme(queryParameter2, secUid, idString, event);
                Uri uri2 = Uri.parse(queryParameter);
                path = uri2.getPath();
                Intrinsics.checkNotNull(path);
                try {
                    Intrinsics.checkNotNull(uri2);
                    String strValueOf = String.valueOf(getUriBuilder(uri2, secUid, idString, room, event, enterLiveSource, dataCenter));
                    Intrinsics.checkNotNull(uri);
                    Uri uri3 = getUri(uri, strValueOf, fallbackScheme);
                    IWebDialogBuilder margin = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildLynxDialog(strValueOf, fallbackScheme, null).setHeight(UriUtils.optInteger(uri3, "height", 400)).setWidth(UriUtils.optInteger(uri3, "width", (int) C1621630sBy.LJJIJ(C1621630sBy.LJJI()))).setMargin(UriUtils.optInteger(uri3, "margin", 0));
                    if (UriUtils.optInteger(uri3, "landscape_custom_height", 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    IWebDialogBuilder gravity = margin.setLandScapeCustomHeight(z).setGravity(80);
                    if (UriUtils.optInteger(uri3, "pull_down_close", 0) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    IWebDialogBuilder lynxThreadStrategy = gravity.setPullDownClose(z2).setLynxThreadStrategy(UriUtils.optInteger(uri3, "lynx_thread", 0));
                    if (UriUtils.optInteger(uri3, "show_dim", 1) == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    return lynxThreadStrategy.setShowDim(z3).build();
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.mod.UserService", "showLynxProfileDialog", "java/lang/Exception", ProfileManager.VERSION);
                    C936910aNa.LJII("ttlive_lynx_fallback", 1, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "profile"), TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path)));
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                path = "";
            }
        }
        return null;
    }

    private final Uri.Builder getUriBuilder(Uri uri, String str, String str2, IRoom iRoom, UserProfileEvent userProfileEvent, String str3, DataCenter dataCenter) {
        String idString;
        String str4;
        String str5;
        int i;
        int i2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter;
        String str6;
        Uri.Builder builderAppendQueryParameter = uri.buildUpon().appendQueryParameter("sec_target_uid", str).appendQueryParameter("target_uid", str2);
        IBaseUser owner = iRoom.getOwner();
        if (owner == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("anchor_id", idString).appendQueryParameter("sec_anchor_id", user().getSecUserId(iRoom.getAnchorId())).appendQueryParameter("current_room_id", String.valueOf(iRoom.getId())).appendQueryParameter("interact_log_label", userProfileEvent.interactLogLabel).appendQueryParameter("enter_live_source", str3).appendQueryParameter("report_type", userProfileEvent.mReportTypeForLog).appendQueryParameter("guest_user_id", ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJZ());
        String str7 = userProfileEvent.mSource;
        if (str7 != null) {
            builderAppendQueryParameter2.appendQueryParameter("from_source", str7);
            if (C2359291HGy.LIZLLL().getFilter(ClickSourceLog.class) != null && C2359291HGy.LIZLLL().getFilter(ClickSourceLog.class).getMap() != null) {
                C2359291HGy.LIZLLL().getFilter(ClickSourceLog.class).put("click_user_position", userProfileEvent.mSource);
            }
        }
        String str8 = userProfileEvent.mReportSource;
        if (str8 != null) {
            builderAppendQueryParameter2.appendQueryParameter("report_source", str8);
        }
        String str9 = userProfileEvent.mReportTypeForLog;
        if (str9 != null) {
            builderAppendQueryParameter2.appendQueryParameter("report_type", str9);
        }
        String strLIZJ = UtilsKt.LIZJ(GsonProtectorUtils.toJsonTree(GsonHelper.get(), userProfileEvent.mCommentReportModel));
        if (!TextUtils.isEmpty(strLIZJ)) {
            builderAppendQueryParameter2.appendQueryParameter("comment_report_model", strLIZJ);
        }
        User user = new User();
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        user.setIdStr(str2);
        String str10 = "2";
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIIIZ(user.getIdString(), zBooleanValue)) {
            str4 = ProfileManager.VERSION;
        } else if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIILJJIL(user, zBooleanValue)) {
            str4 = "2";
        } else {
            str4 = "0";
        }
        builderAppendQueryParameter2.appendQueryParameter("video_talk_online_user_type", str4);
        if (!((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LIZ(str2)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        builderAppendQueryParameter2.appendQueryParameter("user_in_multi_anchor_link", str5);
        InterfaceC1481580oY5 interfaceC1481580oY5 = (InterfaceC1481580oY5) dataCenter.get("data_commerce_flash_info", (String) null);
        if (interfaceC1481580oY5 != null && interfaceC1481580oY5.hasAuth() && interfaceC1481580oY5.isOpen()) {
            i = !LivePluginProperties.LIVE_EC_FLASH_RED_DOT_CLICK_EVER.LIZ().booleanValue() ? 1 : 0;
            i2 = 1;
        } else {
            i = 0;
            i2 = 0;
        }
        builderAppendQueryParameter2.appendQueryParameter("ec_direct_splash", String.valueOf(i2));
        builderAppendQueryParameter2.appendQueryParameter("ec_direct_dot", String.valueOf(i));
        if (((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIL(zBooleanValue, user)) {
            str6 = ProfileManager.VERSION;
        } else {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService().getClass();
            if (zBooleanValue) {
                InterfaceC295540BbR.S3.getClass();
                InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
                if (interfaceC295540BbRLIZ != null) {
                    linkUserCenter = interfaceC295540BbRLIZ.getLinkUserCenter();
                    if (linkUserCenter == null && !Lists.isEmpty(linkUserCenter.LIZ())) {
                        for (T t2 : linkUserCenter.LIZ()) {
                            if (t2 != null && t2.getUser() != null && t2.getUser().getIdString().equals(user.getIdString())) {
                                str6 = "2";
                                break;
                            }
                        }
                    }
                }
                str6 = "0";
            } else {
                C0BZN.R3.getClass();
                C0BZN c0bznLIZ = C294390BZa.LIZ();
                if (c0bznLIZ != null) {
                    linkUserCenter = c0bznLIZ.getLinkUserCenter();
                    if (linkUserCenter == null) {
                    }
                }
                str6 = "0";
            }
        }
        builderAppendQueryParameter2.appendQueryParameter("interact_user_type", str6);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().W(str2)) {
            str10 = ProfileManager.VERSION;
        } else if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().Y(user)) {
            str10 = "0";
        }
        builderAppendQueryParameter2.appendQueryParameter("audio_talk_type", str10);
        builderAppendQueryParameter2.appendQueryParameter("send_gift", String.valueOf(userProfileEvent.showSendGift ? 1 : 0));
        return builderAppendQueryParameter2;
    }
}
