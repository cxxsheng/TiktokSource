package com.bytedance.android.livesdk.revenue.service.user;

import X.C01KG;
import X.C079X;
import X.C07A5;
import X.C07VH;
import X.C1430760nE7;
import X.C1485580oeX;
import X.C1487790oi6;
import X.C1487810oi8;
import X.C1526605rZ;
import X.C1640920sh5;
import X.C17PT;
import X.C17PV;
import X.C20963016tt;
import X.InterfaceC1460480o03;
import X.InterfaceC1485280oe3;
import X.InterfaceC1487800oi7;
import Y.AFunctionS463S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.VSUserProfileEvent;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdk.revenue.user.RevVcdAuthorizationSource;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RevUserServiceImpl implements C07VH, C17PT {
    public IUserService a;
    public InterfaceC1485280oe3 b;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17PT
    public final C20963016tt UT() {
        return new C20963016tt();
    }

    @Override // X.C17PT
    public final C1487810oi8 L91() {
        InterfaceC1460480o03 interfaceC1460480o03 = C1526605rZ.LIZ;
        if (interfaceC1460480o03 != null) {
            return new C1487810oi8(interfaceC1460480o03);
        }
        return null;
    }

    @Override // X.C17PT
    public final void V10() {
        RxBus.LIZJ().LIZ(new C01KG(0));
    }

    @Override // X.C17PT
    public final String getCurrentUserId() {
        return getCurrentUser().getIdString();
    }

    @Override // X.C17PT
    public final boolean isLogin() {
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.b;
        if (interfaceC1485280oe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
            interfaceC1485280oe3 = null;
        }
        return interfaceC1485280oe3.isLogin();
    }

    @Override // X.C17PT
    public final Flowable<C1485580oeX> currentUserStateChange() {
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.b;
        if (interfaceC1485280oe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
            interfaceC1485280oe3 = null;
        }
        Flowable<C1485580oeX> flowableCurrentUserStateChange = interfaceC1485280oe3.currentUserStateChange();
        Intrinsics.checkNotNullExpressionValue(flowableCurrentUserStateChange, "currentUserStateChange(...)");
        return flowableCurrentUserStateChange;
    }

    @Override // X.C17PT
    public final IBaseUser getCurrentUser() {
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.b;
        if (interfaceC1485280oe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
            interfaceC1485280oe3 = null;
        }
        IUser currentUser = interfaceC1485280oe3.getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        return currentUser;
    }

    @Override // X.C07VH
    public final void onStart() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IUserService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IUserService iUserService = (IUserService) iServiceLJIIJ;
        this.a = iUserService;
        this.b = iUserService.user();
    }

    @Override // X.C17PT
    public final Observable<C1640920sh5> cb1() {
        Observable<C1640920sh5> map = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(327), 52));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C17PT
    public final Observable<IFollowPair> followStateChanged() {
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.b;
        if (interfaceC1485280oe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
            interfaceC1485280oe3 = null;
        }
        Observable map = interfaceC1485280oe3.followStateChanged().map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(325), 52));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C17PT
    public final Observable<IBaseUser> observeCurrentUser() {
        IUserService iUserService = this.a;
        if (iUserService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userService");
            iUserService = null;
        }
        Observable map = iUserService.user().observeCurrentUser().map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(329), 52));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C17PT
    public final void yC0(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C07A5 c07a5LIZ = C079X.LIZ(dataCenter);
        if (c07a5LIZ != null) {
            c07a5LIZ.ST0();
        }
    }

    public static VcdAuthorizationSource LIZ(RevVcdAuthorizationSource revVcdAuthorizationSource) {
        int i = C17PV.LIZIZ[revVcdAuthorizationSource.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return VcdAuthorizationSource.LOTTERY_PARTICIPATE;
                }
                throw new NoWhenBranchMatchedException();
            }
            return VcdAuthorizationSource.LUCKY_BOX_RUSH;
        }
        return VcdAuthorizationSource.LUCKY_BOX_SEND;
    }

    @Override // X.C17PT
    public final Observable<Integer> DU(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return followStateChanged(uid).map(new AFunctionS463S0100000_30((Function1) AFLambdaS380S0000000_22.get$arr$(125), 52));
    }

    @Override // X.C17PT
    public final Single<C1430760nE7<IBaseUser, UserExtra>> LLILZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.b;
        if (interfaceC1485280oe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
            interfaceC1485280oe3 = null;
        }
        Single<C1430760nE7<IBaseUser, UserExtra>> singleLLILZ = interfaceC1485280oe3.LLILZ(userId);
        Intrinsics.checkNotNullExpressionValue(singleLLILZ, "queryUserWithId(...)");
        return singleLLILZ;
    }

    @Override // X.C17PT
    public final void l10(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        VSUserProfileEvent vSUserProfileEvent = new VSUserProfileEvent((User) user);
        vSUserProfileEvent.setClickUserPosition("gift_area");
        rxBusLIZJ.LIZ(vSUserProfileEvent);
    }

    @Override // X.C17PT
    public final void markAsOutOfDate(boolean z) {
        IUserService iUserService = this.a;
        if (iUserService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userService");
            iUserService = null;
        }
        iUserService.user().markAsOutOfDate(true);
    }

    @Override // X.C17PT
    public final Single<IBaseUser> Qd1(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Single map = LLILZ(userId).map(new AFunctionS463S0100000_30((Function1) AFLambdaS357S0000000_5.get$arr$(122), 52));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C17PT
    public final Single<C1430760nE7<IBaseUser, UserExtra>> sl0(Map<String, String> map) {
        HashMap<String, String> map2;
        Intrinsics.checkNotNullParameter(map, "map");
        InterfaceC1485280oe3 interfaceC1485280oe3 = null;
        if (!(map instanceof HashMap) || (map2 = (HashMap) map) == null) {
            map2 = new HashMap<>(map);
        }
        InterfaceC1485280oe3 interfaceC1485280oe32 = this.b;
        if (interfaceC1485280oe32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
        } else {
            interfaceC1485280oe3 = interfaceC1485280oe32;
        }
        Single<C1430760nE7<IBaseUser, UserExtra>> singleQueryUserWithParamsMap = interfaceC1485280oe3.queryUserWithParamsMap(map2);
        Intrinsics.checkNotNullExpressionValue(singleQueryUserWithParamsMap, "queryUserWithParamsMap(...)");
        return singleQueryUserWithParamsMap;
    }

    @Override // X.C17PT
    public final Observable UB(C1487790oi6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FollowParams.BuilderForKt builderForKt = new FollowParams.BuilderForKt();
        builderForKt.setUserId(params.LIZ);
        builderForKt.setRequestId(params.LIZIZ);
        builderForKt.setEnterLiveSource(params.LIZJ);
        builderForKt.setFromLabel(params.LIZLLL);
        builderForKt.setRoomId(params.LJ);
        builderForKt.setExtraParams(new HashMap<>(params.LJFF));
        builderForKt.setRoomLabels(params.LJI);
        FollowParams followParamsBuild = builderForKt.build();
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.b;
        if (interfaceC1485280oe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
            interfaceC1485280oe3 = null;
        }
        Observable<R> map = interfaceC1485280oe3.follow(followParamsBuild).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(330), 52));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C17PT
    public final Map<String, String> d20(RevLiveFollowScene scene) {
        LiveFollowScene liveFollowScene;
        Intrinsics.checkNotNullParameter(scene, "scene");
        switch (C17PV.LIZ[scene.ordinal()]) {
            case 1:
                liveFollowScene = LiveFollowScene.RED_ENVELOPE;
                break;
            case 2:
                liveFollowScene = LiveFollowScene.USER_INFO;
                break;
            case 3:
                liveFollowScene = LiveFollowScene.PROFILE_PUBLIC_SCREEN;
                break;
            case 4:
                liveFollowScene = LiveFollowScene.MULTI_ANCHOR_WINDOW;
                break;
            case 5:
                liveFollowScene = LiveFollowScene.PK_ANCHOR_WINDOW;
                break;
            case 6:
                liveFollowScene = LiveFollowScene.PK_BAN_USER_PANEL;
                break;
            case 7:
                liveFollowScene = LiveFollowScene.MULTI_ANCHOR_PANEL;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return LiveFollowExtraInfoHelper.getFollowExtraParamsMap(liveFollowScene);
    }

    @Override // X.C17PT
    public final Observable<IFollowPair> followStateChanged(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.b;
        if (interfaceC1485280oe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
            interfaceC1485280oe3 = null;
        }
        Observable map = interfaceC1485280oe3.followStateChanged(uid).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(326), 52));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    @Override // X.C17PT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean interceptOperation(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.hashCode()
            switch(r0) {
                case -1573383511: goto L97;
                case -1117124324: goto L8b;
                case -806191449: goto L80;
                case -105414287: goto L75;
                case 2099: goto L6a;
                case 3172656: goto L5f;
                case 98705061: goto L54;
                case 180524970: goto L49;
                case 231424868: goto L3e;
                case 570398262: goto L33;
                case 950398559: goto L28;
                case 960336884: goto L1d;
                default: goto Lc;
            }
        Lc:
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.COMMENT
        Le:
            X.0oe3 r0 = r2.b
            if (r0 != 0) goto L18
            java.lang.String r0 = "userCenter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L18:
            boolean r0 = r0.interceptOperation(r1)
            return r0
        L1d:
            java.lang.String r0 = "lucky_box"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.LUCKYBOX
            goto Le
        L28:
            java.lang.String r0 = "comment"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.COMMENT
            goto Le
        L33:
            java.lang.String r0 = "interact"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.INTERACT
            goto Le
        L3e:
            java.lang.String r0 = "recharge_guide"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.RECHARGE_GUIDE
            goto Le
        L49:
            java.lang.String r0 = "task_gift"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.TASK_GIFT
            goto Le
        L54:
            java.lang.String r0 = "guard"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.GUARD
            goto Le
        L5f:
            java.lang.String r0 = "gift"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.GIFT
            goto Le
        L6a:
            java.lang.String r0 = "AT"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.AT
            goto Le
        L75:
            java.lang.String r0 = "turntable"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.TURNTABLE
            goto Le
        L80:
            java.lang.String r0 = "recharge"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.RECHARGE
            goto Le
        L8b:
            java.lang.String r0 = "comment_guide"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.COMMENT_GUIDE
            goto Le
        L97:
            java.lang.String r0 = "start_live"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            com.bytedance.android.livesdk.user.LiveInteractFunction r1 = com.bytedance.android.livesdk.user.LiveInteractFunction.START_LIVE
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.revenue.service.user.RevUserServiceImpl.interceptOperation(java.lang.String):boolean");
    }

    @Override // X.C17PT
    public final boolean Sb1(FragmentActivity fragmentActivity, RevVcdAuthorizationSource source) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(source, "source");
        IUserService iUserService = this.a;
        if (iUserService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userService");
            iUserService = null;
        }
        return iUserService.showAuthorizeGuideDialogAfterSwitchToPortrait(fragmentActivity, LIZ(source));
    }

    @Override // X.C17PT
    public final Single<Boolean> U90(FragmentActivity fragmentActivity, RevVcdAuthorizationSource source) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(source, "source");
        IUserService iUserService = this.a;
        if (iUserService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userService");
            iUserService = null;
        }
        return iUserService.ensureVcdAuthorized(fragmentActivity, LIZ(source));
    }

    @Override // X.C17PT
    public final void gr0(String userId, Map params) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(params, "params");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent(userId);
        userProfileEvent.setReportType("user_gift");
        userProfileEvent.setClickUserPosition("gift_tray_head_portrait");
        HashMap<String, String> map = new HashMap<>();
        map.putAll(params);
        userProfileEvent.setExtraFollowParams(map);
        rxBusLIZJ.LIZ(userProfileEvent);
    }

    @Override // X.C17PT
    public final Observable<IBaseUser> rh1(Context context, InterfaceC1487800oi7 params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1485280oe3 interfaceC1485280oe3 = this.b;
        if (interfaceC1485280oe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userCenter");
            interfaceC1485280oe3 = null;
        }
        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
        builder.setMsg(params.getMessage());
        builder.setEnterFrom(params.getEnterFrom());
        builder.setSource(params.getSource());
        builder.setActionType(params.getActionType());
        builder.setFromType(params.getFromType());
        builder.setImageUrl(params.getImageUrl());
        if (params.getBundle() != Bundle.EMPTY) {
            builder.setBundle(params.getBundle());
        }
        Observable map = interfaceC1485280oe3.login(context, builder.build()).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(328), 52));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C17PT
    public final Observable<IFollowPair> Na0(String str, long j, Activity activity, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        UnFollowParams.BuilderForKt builderForKt = new UnFollowParams.BuilderForKt();
        builderForKt.setActivity(activity);
        builderForKt.setUserId(str);
        UnFollowParams.BuilderForKt builderForKt2 = builderForKt;
        builderForKt2.setExtraParams(new HashMap<>(extra));
        builderForKt2.setRoomId(j);
        Observable map = interfaceC1485280oe3User.unFollow(builderForKt2.build()).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(331), 52));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
