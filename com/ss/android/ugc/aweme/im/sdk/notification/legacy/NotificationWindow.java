package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.C0IED;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C2245331Cng;
import X.C2245971Coi;
import X.CountDownTimerC2246101Cov;
import android.app.Activity;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDismissReason;
import com.ss.android.ugc.aweme.notice.api.LiveInnerPushManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "已经废弃，后续自行接入https://bytedance.feishu.cn/docs/doccneZtBeaLmPrb3HV5BkHDR0g#")
/* loaded from: classes44.dex */
public final class NotificationWindow implements IBannerWindow {
    public boolean a;
    public C2245331Cng b;
    public NotificationContent c;
    public final CountDownTimerC2246101Cov d = new CountDownTimer() { // from class: X.1Cov
        public AsyncContext _async_context;

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                IBannerWindow.DefaultImpls.dismiss$default(this.LIZ, null, false, null, 7, null);
                this.LIZ.LIZ();
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        {
            super(5000L, 50L);
        }
    };

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final void addBannerView(Activity activity, View view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final void cancelTimer() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final long getLeftShowTime() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final void removeBannerView(ViewGroup viewGroup) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final void restartTimer() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final boolean isShowing() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final boolean isLivePush() {
        NotificationContent notificationContent = this.c;
        if (notificationContent == null || notificationContent.getType() != 4) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        IIMMainProxy proxy;
        NotificationContent notificationContent = this.c;
        if (notificationContent != null && notificationContent.getType() == 4 && (proxy = C1754270vdu.LIZ().getProxy()) != null && proxy.getLiveProxy() != null) {
            LiveInnerPushManager.LIZ.getClass();
            LiveInnerPushManager.LIZ().addUnclickedCount();
        }
    }

    public final void LIZJ() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        Window window;
        if (this.b != null) {
            Activity activityLJ = C1740710vI2.LJ();
            if (activityLJ != null && (window = activityLJ.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.b);
            }
            this.a = false;
            this.b = null;
        }
    }

    public final void LIZIZ(String str) {
        C2245971Coi.LJIIIIZZ(this.c, str, null, true);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final void show(BannerInfo content) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        Window window;
        Intrinsics.checkNotNullParameter(content, "content");
        ImFastReplyFragment.Companion.getClass();
        if (ImFastReplyFragment.isReplyShowing || !(content instanceof NotificationContent)) {
            return;
        }
        this.c = (NotificationContent) content;
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && (window = activityLJ.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        } else {
            viewGroup = null;
        }
        cancel();
        CountDownTimerC2246101Cov countDownTimerC2246101Cov = this.d;
        if (countDownTimerC2246101Cov != null) {
            CallbackContextCarrier.captureAndSet(countDownTimerC2246101Cov);
        }
        countDownTimerC2246101Cov.start();
        if (this.a) {
            C2245331Cng c2245331Cng = this.b;
            if (c2245331Cng != null) {
                NotificationContent notificationContent = this.c;
                Intrinsics.checkNotNull(notificationContent);
                c2245331Cng.showBannerContent(notificationContent);
            }
        } else {
            this.a = true;
            C2245331Cng c2245331Cng2 = new C2245331Cng();
            NotificationContent notificationContent2 = this.c;
            Intrinsics.checkNotNull(notificationContent2);
            c2245331Cng2.showBannerContent(notificationContent2);
            BaseBannerView.showAnimation$default(c2245331Cng2, null, null, 3, null);
            c2245331Cng2.setActionListener(new ALambdaS932S0100000_48(this, 225));
            this.b = c2245331Cng2;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 48;
            layoutParams.topMargin = C0IED.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
            if (viewGroup != null) {
                viewGroup.addView(this.b, layoutParams);
            }
        }
        LIZIZ("show");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public final void dismiss(InnerPushDismissReason reason, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.a) {
            return;
        }
        C2245331Cng c2245331Cng = this.b;
        if (c2245331Cng != null) {
            BaseBannerView.hideAnimation$default(c2245331Cng, false, new ALambdaS573S0200000_48(this, (NotificationWindow) function0, (Function0<Unit>) 36), 1, null);
        }
        cancel();
    }
}
