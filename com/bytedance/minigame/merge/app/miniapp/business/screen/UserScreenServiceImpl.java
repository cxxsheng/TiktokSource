package com.bytedance.minigame.merge.app.miniapp.business.screen;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.listener.ActivityAttachListener;
import com.bytedance.minigame.merge.appbase.screen.UserScreenService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UserScreenServiceImpl extends UserScreenService {
    public boolean enableRecord;
    public boolean enableRecordFromDeveloper;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        updateScreenAbility(getAppContext().getCurrentActivity(), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserScreenServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.enableRecord = true;
        this.enableRecordFromDeveloper = true;
        ((MiniAppStatusService) context.getService(MiniAppStatusService.class)).registerActivityAttachListener(new ActivityAttachListener() { // from class: com.bytedance.minigame.merge.app.miniapp.business.screen.UserScreenServiceImpl.1
            @Override // com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.listener.ActivityAttachListener
            public void onActivityAttach(final Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                final UserScreenServiceImpl userScreenServiceImpl = UserScreenServiceImpl.this;
                BdpPool.runOnMain(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.screen.UserScreenServiceImpl$1$onActivityAttach$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UserScreenServiceImpl userScreenServiceImpl2 = userScreenServiceImpl;
                        userScreenServiceImpl2.updateScreenAbility(activity, userScreenServiceImpl2.enableRecord);
                    }
                });
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.screen.UserScreenService
    public void operateUserScreenAbility(final boolean z, final boolean z2) {
        final Activity currentActivity = getAppContext().getCurrentActivity();
        BdpPool.runOnMain(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.screen.UserScreenServiceImpl.operateUserScreenAbility.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z2) {
                    this.enableRecordFromDeveloper = z;
                } else if (!this.enableRecordFromDeveloper && z) {
                    return;
                }
                this.updateScreenAbility(currentActivity, z);
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME && this.enableRecordFromDeveloper && !this.enableRecord) {
            operateUserScreenAbility(true, false);
        }
    }

    public final void updateScreenAbility(Activity activity, boolean z) {
        if (activity != null) {
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 8192);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), 8192);
            }
        }
        this.enableRecord = z;
    }
}
