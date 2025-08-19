package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C05C3;
import X.C1402190mU2;
import X.C1402520mUZ;
import X.C1403900mWn;
import X.C1405340mZ7;
import X.C508200Jpf;
import X.C983003m5;
import X.InterfaceC1404880mYN;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsRouterConstant$EnterMethod;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class MomentPageDialogComponent extends AbstractC1403370mVw implements InterfaceC1404880mYN {
    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveCloseFriendsReachLimitEvent(C1402520mUZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageDialogComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Override // X.InterfaceC1404880mYN
    public final void LJJIZ(String str) {
        LJIILJJIL().LIZJ().LIZ(this.c, true, str);
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        C983003m5<Object> c983003m5;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1403900mWn c1403900mWnLIZ = LJIIIIZZ().LIZ().LIZ();
        if (c1403900mWnLIZ != null && (c983003m5 = c1403900mWnLIZ.a) != null) {
            c983003m5.observe(lifecycleOwner, new C508200Jpf(new ALambdaS913S0100000_29(this, 230)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveEmptyItemClickEvent(C05C3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LJIILJJIL().LIZJ().LIZ(this.c, true, null);
            return;
        }
        if (event.LIZIZ) {
            LJIIJ().setEnterMethodValue(CloseFriendsRouterConstant$EnterMethod.OTHER_CLICK.getValue());
            LJIILIIL().FL(null);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MomentPageDialogComponent_onReceiveEmptyItemClickEvent");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0mVF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLI().Sh1().scrollToPosition(0);
                }
            }, 200L);
            return;
        }
        if (!event.LIZJ) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_method", C1402190mU2.LIZ("momentEmptyPage"));
        bundle.putString("enter_from", LJIIJ().getEnterFrom());
        bundle.putString("guideEnterFrom", "momentEmptyPage");
        LJIILJJIL().LIZLLL().LIZ(activity(), bundle, true);
    }

    @Override // X.InterfaceC1404880mYN
    public final void LJLIIIL(Context context, Bundle bundle) {
        LJIILJJIL().LIZLLL().LIZ(context, bundle, true);
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }
}
