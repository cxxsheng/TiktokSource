package com.ss.android.ugc.aweme.closefriends.impls;

import X.C0GU1;
import X.C0T35;
import X.InterfaceC1385270m2k;
import X.InterfaceC1385320m2p;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentCommonServiceImpl implements InterfaceC1385270m2k {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(201));

    @Override // X.InterfaceC1385270m2k
    public final InterfaceC1385320m2p LIZIZ() {
        return (InterfaceC1385320m2p) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1385270m2k
    public final C0GU1 LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return EffectPlatformExtension.LIZIZ(context, true, null);
    }

    @Override // X.InterfaceC1385270m2k
    public final void LIZLLL(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0T35.LIZIZ().LIZLLL(context);
    }

    @Override // X.InterfaceC1385270m2k
    public final C0GU1 createFontEffectPlatform(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0GU1 c0gu1CreateFontEffectPlatform = AVServiceImpl.LIZ().effectService().createFontEffectPlatform(context);
        Intrinsics.checkNotNullExpressionValue(c0gu1CreateFontEffectPlatform, "createFontEffectPlatform(...)");
        return c0gu1CreateFontEffectPlatform;
    }

    @Override // X.InterfaceC1385270m2k
    public final void LIZJ(final Function0 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            TransmitHandler transmitHandler = new TransmitHandler(validTopActivity.getMainLooper());
            QmiHandler.setName2(transmitHandler, "MomentCommonServiceImpl_overtimePostDelay");
            transmitHandler.postDelayed(new Runnable(runnable) { // from class: X.0m2j
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(runnable, "function");
                    this.a = runnable;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, 1000L);
        }
    }
}
