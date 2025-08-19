package com.tt.miniapp.component.awemeuser;

import X.C1765930vwi;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzJournalCacheDatabase;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.awemeuser.AwemeUserCardEvents;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS31S2200000_47;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class AwemeUserCardController {
    public static final Companion Companion = new Companion();
    public final MiniAppContext appContext;
    public AwemeUserCardView awemeUserCardView;
    public boolean followState;
    public String secUid;
    public String uid;

    public static final class Companion {
    }

    public final void getFollowState(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.uid.length() == 0 && this.secUid.length() == 0) {
            BdpLogger.e("AwemeUserCardController", "getFollowState uid is null");
            callback.invoke(Boolean.valueOf(this.followState));
        } else {
            ((AwemeService) this.appContext.getService(AwemeService.class)).queryAwemeUserInfo(null, this.uid, "", new ALambdaS519S0200000_47(this, (AwemeUserCardController) callback, (Function1<? super Boolean, Unit>) 29), AFLambdaS333S0000000_35.get$arr$(263), AFLambdaS393S0000000_35.get$arr$(78));
        }
    }

    public final void unfollow(final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.i("AwemeUserCardController", "unfollow");
        String str = this.uid;
        if (str == null) {
            BdpLogger.e("AwemeUserCardController", "unfollow failed, uid is null");
            AwemeUserCardView.CardEventSubscriber eventSubscriber = this.awemeUserCardView.getEventSubscriber();
            String str2 = String.format("unfollow aweme user failed，%s", Arrays.copyOf(new Object[]{"uid is null"}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            eventSubscriber.onEvent(new AwemeUserCardEvents.OnErrorEvent(17, str2, "U"));
            callback.invoke(Boolean.FALSE);
            return;
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).followAwemeAccountWithOutJump(str, "", 0, 329, -1, null, 329, null, new BdpAwemeService.FollowStatusListener() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserCardController.unfollow.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.FollowStatusListener
            public final void onFollow(int i) {
                boolean z;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unfollow, status: ");
                sb.append(i);
                sb.append(", unfollowResult: ");
                sb.append(z);
                BdpLogger.i("AwemeUserCardController", StringBuilderCache.release(sb));
                if (z) {
                    AwemeUserCardController.this.awemeUserCardView.onUnfollowSucceed();
                    callback.invoke(Boolean.TRUE);
                    return;
                }
                callback.invoke(Boolean.FALSE);
                AwemeUserCardView.CardEventSubscriber eventSubscriber2 = AwemeUserCardController.this.awemeUserCardView.getEventSubscriber();
                String str3 = String.format("unfollow aweme user failed，%s", Arrays.copyOf(new Object[]{"state is still followed"}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                eventSubscriber2.onEvent(new AwemeUserCardEvents.OnErrorEvent(17, str3, "F"));
            }
        }, this.appContext.getAppInfo().getAppId());
    }

    public final void follow(final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String str = this.uid;
        if (str != null && str.length() != 0) {
            if (((AwemeService) this.appContext.getService(AwemeService.class)).hasLogin()) {
                followWhenLogin(str, callback);
                return;
            }
            FragmentActivity currentNotFinishedActivity = this.appContext.getCurrentNotFinishedActivity();
            if (currentNotFinishedActivity == null) {
                this.awemeUserCardView.onFollowFailed();
                this.awemeUserCardView.getEventSubscriber().onEvent(new AwemeUserCardEvents.OnErrorEvent(11, "the current activity does not exist when logging in", "F"));
                callback.invoke(Boolean.FALSE);
                return;
            }
            ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).login(currentNotFinishedActivity, null, new BdpLoginCallback() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserCardController.follow.1
                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public void onSuccess(BdpUserInfo bdpUserInfo) {
                    AwemeUserCardController.this.followWhenLogin(str, callback);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public void onCancel(String str2, String str3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("followWhenLogin login cancel, ");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(str3);
                    BdpLogger.w("AwemeUserCardController", StringBuilderCache.release(sb));
                    AwemeUserCardController.this.awemeUserCardView.getEventSubscriber().onEvent(new AwemeUserCardEvents.OnErrorEvent(13, "login canceled when logging in", "U"));
                    AwemeUserCardController.this.awemeUserCardView.onFollowFailed();
                    callback.invoke(Boolean.FALSE);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public void onFail(String str2, String str3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("followWhenLogin login fail, ");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(str3);
                    BdpLogger.e("AwemeUserCardController", StringBuilderCache.release(sb));
                    AwemeUserCardView.CardEventSubscriber eventSubscriber = AwemeUserCardController.this.awemeUserCardView.getEventSubscriber();
                    String str4 = String.format("login failed when logging in (code = %s, msg = %s)", Arrays.copyOf(new Object[]{str2, str3}, 2));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    eventSubscriber.onEvent(new AwemeUserCardEvents.OnErrorEvent(12, str4, "F"));
                    AwemeUserCardController.this.awemeUserCardView.onFollowFailed();
                    callback.invoke(Boolean.FALSE);
                }
            }, this.appContext.getAppInfo().getAppId());
            return;
        }
        BdpLogger.e("AwemeUserCardController", "follow uid is null");
        AwemeUserCardView.CardEventSubscriber eventSubscriber = this.awemeUserCardView.getEventSubscriber();
        String str2 = String.format("follow aweme user failed，%s", Arrays.copyOf(new Object[]{"follow uid is null"}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        eventSubscriber.onEvent(new AwemeUserCardEvents.OnErrorEvent(16, str2, "U"));
        this.awemeUserCardView.onFollowFailed();
        callback.invoke(Boolean.FALSE);
    }

    public final void openUserProfile(FollowAwemeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.i("AwemeUserCardController", "openUserProfile");
        FragmentActivity currentNotFinishedActivity = this.appContext.getCurrentNotFinishedActivity();
        String str = this.uid;
        if (currentNotFinishedActivity == null) {
            BdpLogger.e("AwemeUserCardController", "openUserProfile failed, activity is null");
            AwemeUserCardView.CardEventSubscriber eventSubscriber = this.awemeUserCardView.getEventSubscriber();
            String str2 = String.format("open user profile failed, %s", Arrays.copyOf(new Object[]{"activity is null"}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            eventSubscriber.onEvent(new AwemeUserCardEvents.OnErrorEvent(18, str2, "F"));
            return;
        }
        if (StringsKt__StringsKt.isBlank(str)) {
            BdpLogger.e("AwemeUserCardController", "openUserProfile failed, uid is null");
            AwemeUserCardView.CardEventSubscriber eventSubscriber2 = this.awemeUserCardView.getEventSubscriber();
            String str3 = String.format("open user profile failed, %s", Arrays.copyOf(new Object[]{"uid is null"}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            eventSubscriber2.onEvent(new AwemeUserCardEvents.OnErrorEvent(18, str3, "U"));
            return;
        }
        ((AwemeService) this.appContext.getService(AwemeService.class)).openAwemeUserProfile(currentNotFinishedActivity, str, "", this.appContext.getAppInfo().getAppId(), true, callback);
    }

    private final void fetchUserData(String str, String str2) {
        ((AwemeService) this.appContext.getService(AwemeService.class)).queryAwemeUserInfo(null, str, str2, new ALambdaS931S0100000_47(this, 115), new ALambdaS878S0100000_47(this, 290), new ALambdaS931S0100000_47(this, 116));
    }

    public final void followWhenLogin(String str, final Function1<? super Boolean, Unit> function1) {
        BdpLogger.i("AwemeUserCardController", "followWhenLogin");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).followAwemeAccountWithOutJump(str, "", 1, 329, -1, null, 329, null, new BdpAwemeService.FollowStatusListener() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserCardController.followWhenLogin.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.FollowStatusListener
            public final void onFollow(int i) {
                boolean z;
                if (i != 1 && i != 2) {
                    z = false;
                } else {
                    z = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("followWhenLogin, status: ");
                sb.append(i);
                sb.append(", followResult: ");
                sb.append(z);
                BdpLogger.i("AwemeUserCardController", StringBuilderCache.release(sb));
                if (z) {
                    AwemeUserCardController.this.awemeUserCardView.onFollowSucceed(1);
                    function1.invoke(Boolean.TRUE);
                    return;
                }
                AwemeUserCardController.this.awemeUserCardView.onFollowFailed();
                AwemeUserCardView.CardEventSubscriber eventSubscriber = AwemeUserCardController.this.awemeUserCardView.getEventSubscriber();
                String str2 = String.format("follow aweme user failed，%s", Arrays.copyOf(new Object[]{"state is still unfollowed"}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                eventSubscriber.onEvent(new AwemeUserCardEvents.OnErrorEvent(16, str2, "F"));
                function1.invoke(Boolean.FALSE);
            }
        }, this.appContext.getAppInfo().getAppId());
    }

    public final void updateUserIfNeeded(String newUid, String newSecUid, Function1<? super Boolean, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(newUid, "newUid");
        Intrinsics.checkNotNullParameter(newSecUid, "newSecUid");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (((!StringsKt__StringsKt.isBlank(newUid)) && !Intrinsics.areEqual(newUid, this.uid)) || ((!StringsKt__StringsKt.isBlank(newSecUid)) && !Intrinsics.areEqual(newSecUid, this.secUid))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update user, uid:");
            sb.append(newUid);
            sb.append(", secUid: ");
            sb.append(newSecUid);
            BdpLogger.i("AwemeUserCardController", StringBuilderCache.release(sb));
            ((AwemeService) this.appContext.getService(AwemeService.class)).queryAwemeUserInfo(null, newUid, newSecUid, new ALambdaS31S2200000_47(this, (AwemeUserCardController) newUid, newSecUid, (String) onComplete, (Function1<? super Boolean, Unit>) 2), new ALambdaS866S0100000_35(onComplete, (Function1<? super PzJournalCacheDatabase, Unit>) 408), new ALambdaS919S0100000_35(onComplete, (Function1<? super C1765930vwi, Unit>) 224));
            return;
        }
        onComplete.invoke(Boolean.FALSE);
    }

    public AwemeUserCardController(String uid, String secUid, MiniAppContext appContext, AwemeUserCardView awemeUserCardView) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(awemeUserCardView, "awemeUserCardView");
        this.uid = uid;
        this.secUid = secUid;
        this.appContext = appContext;
        this.awemeUserCardView = awemeUserCardView;
        fetchUserData(uid, secUid);
    }
}
