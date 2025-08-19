package com.bytedance.android.livesdk.user;

import X.C1430760nE7;
import X.C1485210odw;
import X.C1485580oeX;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostUser;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IMiddlewareUserCenter {
    boolean LIZ();

    Single<C1430760nE7<IBaseUser, UserExtra>> LIZIZ(Map<String, String> map, Map<String, String> map2);

    void LIZJ(IBaseUser iBaseUser, boolean z);

    void cache(IBaseUser iBaseUser);

    IBaseUser copyCurrentUser();

    Flowable<C1485580oeX> currentUserStateChange();

    Observable<? extends IFollowPair> follow(FollowParams followParams);

    Observable<? extends IFollowPair> followStateChanged();

    Observable<C1485210odw> followStateChanged(String str);

    Observable<? extends IFollowPair> followWithRobotVerify(FollowWithVerifyParams followWithVerifyParams);

    Observable<? extends IFollowPair> followWithSync(Context context, IRoom iRoom, FollowParams followParams);

    IMiddlewareUserCenter fromHostUser(IMiddlewareHostUser iMiddlewareHostUser);

    IBaseUser getCurrentUser();

    String getCurrentUserIdStr();

    String getSecUserId(String str);

    String getSessionKey();

    IUserAttr getUserUserAttr();

    boolean interceptOperation(LiveInteractFunction liveInteractFunction);

    boolean isAdmin();

    boolean isLogin();

    boolean isTalkRoomAdmin();

    Observable<IBaseUser> login(Context context, MiddlewareLoginParams middlewareLoginParams);

    void markAsOutOfDate(boolean z);

    Observable<? extends IBaseUser> observeCurrentUser();

    Observable<? extends UserAttr> observeCurrentUserAttr();

    Observable<? extends IBaseUser> observeUser(String str);

    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithIdExt(String str);

    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMap(HashMap<String, String> map);

    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMapExt(HashMap<String, String> map);

    void setRoomAttrsAdminFlag(int i);

    void showFollowDialog(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z);

    void showFollowDialog(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z, DialogInterface.OnCancelListener onCancelListener);

    void showFollowDialog(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6, DialogInterface.OnCancelListener onCancelListener);

    boolean supportAdminEditMicName();

    boolean supportAdminSetCPosition();

    Observable<? extends IFollowPair> unFollow(UnFollowParams unFollowParams);

    Observable<? extends IFollowPair> unFollowWithRobotVerify(UnFollowWithVerifyParams unFollowWithVerifyParams);

    Observable<? extends IFollowPair> unFollowWithSync(Context context, IRoom iRoom, UnFollowParams unFollowParams);

    Single<? extends IBaseUser> updateCurrentUser();

    void updateCurrentUserAttr(IUserAttr iUserAttr);

    void updateCurrentUserMuted(boolean z);

    void updateUserFollowStatus(IFollowPair iFollowPair);

    /* renamed from: com.bytedance.android.livesdk.user.IMiddlewareUserCenter$-CC, reason: invalid class name */
    /* loaded from: classes34.dex */
    public final /* synthetic */ class CC {
        public static <T extends FollowParams.Builder<T>> FollowParams.Builder<T> followParams() {
            return new FollowParams.Builder<>();
        }

        public static <T extends UnFollowParams.Builder<T>> UnFollowParams.Builder<T> unFollowParams() {
            return new UnFollowParams.Builder<>();
        }
    }
}
