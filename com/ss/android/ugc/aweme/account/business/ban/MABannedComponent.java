package com.ss.android.ugc.aweme.account.business.ban;

import X.C039G;
import X.C0O4K;
import X.C0UFP;
import X.C0VMC;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes13.dex */
public final class MABannedComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MABannedComponent";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserBannedEvent(C0UFP c0ufp) {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        FragmentActivity context = getActivity();
        Integer num = -1;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C0VMC.LIZ) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis > BannedDialogActivity.k + BannedDialogActivity.j) {
                BannedDialogActivity.k = jUptimeMillis;
                Intent intent = new Intent(context, (Class<?>) BannedDialogActivity.class);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                if (num != null) {
                    num.intValue();
                    intent.putExtra("banned_code", num.intValue());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBus.getDefault().register(this);
        } else if (i == 102) {
            EventBus.getDefault().unregister(this);
        }
    }
}
