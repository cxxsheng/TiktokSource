package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C03WC;
import X.C1405340mZ7;
import X.C508230Jpi;
import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPublishDataComponent extends AbstractC1403370mVw {
    public IMomentPublishManager e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPublishDataComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJJLI().ea1().observe(lifecycleOwner, new C508230Jpi(new ALambdaS913S0100000_29(this, 254)), true);
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getMomentComponentService().LIZ();
        MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
        Disposable disposableSubscribe = momentPublishManager.observePublishFakeSuccess().subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 252), 41), new AConsumerS116S0100000_29(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPublishDataComponent$observePublishManager$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onPublishFake Error ");
                sb.append(th2);
                ALog.w("MomentFeedPublishCmp", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 41));
        if (disposableSubscribe != null) {
            C03WC.LIZ(disposableSubscribe, this.d);
        }
        Disposable disposableSubscribe2 = momentPublishManager.observePublishSuccess().subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 253), 41), new AConsumerS116S0100000_29(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPublishDataComponent$observePublishManager$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observePublishFinish: ");
                sb.append(th2);
                ALog.w("MomentFeedPublishCmp", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 41));
        if (disposableSubscribe2 != null) {
            C03WC.LIZ(disposableSubscribe2, this.d);
        }
        this.e = momentPublishManager;
    }
}
