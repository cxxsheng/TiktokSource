package com.bytedance.bdp.app.miniapp.business.screen;

import X.InterfaceC484640Isl;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.screen.UserScreenServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.screen.UserScreenService;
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
        ((MiniAppStatusService) context.getService(MiniAppStatusService.class)).registerActivityAttachListener(new InterfaceC484640Isl() { // from class: X.0J1Z
            @Override // X.InterfaceC484640Isl
            public final void onActivityAttach(final Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                final UserScreenServiceImpl userScreenServiceImpl = this.LIZ;
                BdpPool.runOnMain(new Runnable() { // from class: X.0J1a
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

    @Override // com.bytedance.bdp.appbase.screen.UserScreenService
    public void operateUserScreenAbility(final boolean z, final boolean z2) {
        final Activity currentActivity = getAppContext().getCurrentActivity();
        BdpPool.runOnMain(new Runnable() { // from class: X.0J1b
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
