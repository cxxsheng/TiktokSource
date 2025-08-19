package com.ss.android.ugc.aweme.friend_video_share.route;

import X.C408101bY;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.agilelogger.ALog;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class FriendVideoShareFeedRouteAction implements IRouteAction {
    public static final C408101bY Companion = new Object() { // from class: X.01bY
    };

    private final void doNothing() {
    }

    @Override // com.bytedance.router.route.IRouteAction
    public /* bridge */ /* synthetic */ Object open(Context context, String str, Bundle bundle) {
        m848open(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    /* renamed from: open, reason: collision with other method in class */
    public void m848open(Context context, String str, Bundle bundle) {
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                doNothing();
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.friend_video_share.rou.FriendVideoShareFeedRouteAction", "op", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("FriendVideoShareFeedRouteAction", "open route failed, t=" + th);
        }
    }
}
