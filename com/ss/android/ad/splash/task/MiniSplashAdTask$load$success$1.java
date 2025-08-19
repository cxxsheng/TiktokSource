package com.ss.android.ad.splash.task;

import X.C0ZRH;
import X.C1571770qtY;
import X.C18YD;
import X.C18Z0;
import X.C18Z1;
import X.C18Z3;
import X.C18Z4;
import X.C18Z5;
import X.C21344218Yb;
import Y.ARunnableS40S0400000_44;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes40.dex */
public final class MiniSplashAdTask$load$success$1 extends Lambda implements Function2<Integer, List<? extends C18YD>, Unit> {
    public final /* synthetic */ C18Z4 $splashAdLoadCallback;
    public final /* synthetic */ C18Z3 $splashAdViewLifecycle;
    public final /* synthetic */ C18Z1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniSplashAdTask$load$success$1(C18Z4 c18z4, C18Z1 c18z1, C18Z3 c18z3) {
        super(2);
        this.$splashAdLoadCallback = c18z4;
        this.this$0 = c18z1;
        this.$splashAdViewLifecycle = c18z3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, List<? extends C18YD> list) {
        int iIntValue = num.intValue();
        List<? extends C18YD> splashAdList = list;
        Intrinsics.checkNotNullParameter(splashAdList, "splashAdList");
        this.$splashAdLoadCallback.onResponse(iIntValue);
        this.this$0.getClass();
        IAdThreadExecutorDepend iAdThreadExecutorDepend = (IAdThreadExecutorDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdThreadExecutorDepend.class, null, 2, null);
        if (!splashAdList.isEmpty()) {
            if (iAdThreadExecutorDepend != null) {
                iAdThreadExecutorDepend.LIZ().post(new ARunnableS40S0400000_44(this.this$0, splashAdList, this.$splashAdViewLifecycle, this.$splashAdLoadCallback, 0));
            } else {
                SplashAdLogger.REQUEST.e("MiniSplashAdTask#load", "threadExecutor is null");
                this.$splashAdLoadCallback.onLoadFail(1);
            }
        } else {
            this.$splashAdLoadCallback.onLoadFail(2);
        }
        return Unit.INSTANCE;
    }

    public static void lambda$semisugar$invoke$lambda$1$0(C18Z1 this$0, List splashAdList, C18Z3 splashAdViewLifecycle, C18Z4 splashAdLoadCallback) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(splashAdList, "$splashAdList");
        Intrinsics.checkNotNullParameter(splashAdViewLifecycle, "$splashAdViewLifecycle");
        Intrinsics.checkNotNullParameter(splashAdLoadCallback, "$splashAdLoadCallback");
        C18Z0 c18z0 = new C18Z0(this$0.LIZ);
        if (!splashAdList.isEmpty()) {
            C18YD splashAd = (C18YD) splashAdList.get(0);
            C18Z5 depend = this$0.LIZIZ;
            Intrinsics.checkNotNullParameter(splashAd, "splashAd");
            Intrinsics.checkNotNullParameter(depend, "depend");
            c18z0.a = splashAd;
            c18z0.b = splashAdViewLifecycle;
            if (splashAd.LJJJJL()) {
                C0ZRH c0zrh = new C0ZRH(c18z0.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0zrh, new RelativeLayout.LayoutParams(-1, -1));
                c18z0.addView(c0zrh);
                C21344218Yb c21344218Yb = new C21344218Yb(c0zrh, c18z0);
                c18z0.c = c21344218Yb;
                c21344218Yb.LIZJ(splashAd);
            } else {
                C18Z3 c18z3 = c18z0.b;
                if (c18z3 != null) {
                    c18z3.onRenderFinish(0L, false);
                }
            }
            RelativeLayout relativeLayout = c18z0.e;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
            c18z0.addView(relativeLayout);
            splashAdLoadCallback.onLoadSuccess(c18z0);
        }
        this$0.LIZJ = c18z0;
    }
}
