package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.AnonymousClass0963;
import X.C1389190m94;
import X.C1399990mQU;
import X.InterfaceC1400080mQd;
import X.InterfaceC767750TxK;
import android.view.SurfaceView;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPlayerService;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPreviewData;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NLEPlayerPresenter extends QFragmentPresenter implements InterfaceC767750TxK {
    public final Lazy a;
    public final Lazy b;
    public InterfaceC1400080mQd c;
    public final TransmitHandler d;
    public boolean e;

    @Override // X.InterfaceC767750TxK
    public final void onFirstFrame() {
    }

    public final C1399990mQU LLJJL() {
        return (C1399990mQU) this.b.getValue();
    }

    public final C1389190m94 LLJL() {
        return (C1389190m94) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        InterfaceC1400080mQd interfaceC1400080mQd = this.c;
        if (interfaceC1400080mQd != null) {
            interfaceC1400080mQd.release();
        }
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
    }

    @Override // X.InterfaceC767750TxK
    public final void onPause() {
        LLJJL().c.postValue("");
        LLJJL().a = false;
    }

    @Override // X.InterfaceC767750TxK
    public final void onPlay() {
        LLJJL().b.postValue("");
        LLJJL().a = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEPlayerPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 682));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 681));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NLEPlayerPresenter_<init>_handler");
        this.d = transmitHandler;
    }

    @Override // X.InterfaceC767750TxK
    public final void LLILZIL(long j) {
        int iIntValue;
        InterfaceC1400080mQd interfaceC1400080mQd;
        long jLongValue;
        LLJJL().f.postValue(Integer.valueOf((int) j));
        Integer value = LLJL().p.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (PreviewTimeConfigStyle.LIZ()) {
            Long value2 = LLJJL().h.getValue();
            long jLongValue2 = 0;
            if (value2 != null) {
                jLongValue = value2.longValue();
            } else {
                jLongValue = 0;
            }
            Long value3 = LLJJL().g.getValue();
            if (value3 != null) {
                jLongValue2 = value3.longValue();
            }
            if (jLongValue2 <= j && j <= jLongValue) {
                return;
            }
            InterfaceC1400080mQd interfaceC1400080mQd2 = this.c;
            if (interfaceC1400080mQd2 != null) {
                interfaceC1400080mQd2.pause();
            }
            InterfaceC1400080mQd interfaceC1400080mQd3 = this.c;
            if (interfaceC1400080mQd3 == null) {
                return;
            }
            interfaceC1400080mQd3.seekTo(jLongValue2);
            return;
        }
        if (j <= iIntValue || (interfaceC1400080mQd = this.c) == null) {
            return;
        }
        interfaceC1400080mQd.pause();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        NLEPreviewData nLEPreviewData;
        if (hasBind() || (nLEPreviewData = LLJL().s) == null) {
            return;
        }
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.SurfaceView");
        SurfaceView surfaceView = (SurfaceView) view;
        NLEPlayerService.LIZ.getClass();
        InterfaceC1400080mQd interfaceC1400080mQdLIZ = NLEPlayerService.Companion.LIZIZ.getValue().LIZ(nLEPreviewData);
        if (interfaceC1400080mQdLIZ != null) {
            interfaceC1400080mQdLIZ.LIZ(surfaceView);
            interfaceC1400080mQdLIZ.LIZJ(this);
            this.c = interfaceC1400080mQdLIZ;
        }
        LLJJL().d.observe(getQContext().lifecycleOwner(), new AnonymousClass0963(new ALambdaS913S0100000_29(this, 515)));
        LLJJL().e.observe(getQContext().lifecycleOwner(), new AnonymousClass0963(new ALambdaS913S0100000_29(this, 516)));
        LLJJL().k.observe(getQContext().lifecycleOwner(), new AnonymousClass0963(new ALambdaS913S0100000_29(this, 517)));
        LLJJL().j.observe(getQContext().lifecycleOwner(), new AnonymousClass0963(new ALambdaS913S0100000_29(this, 518)));
        LLJL().p.observe(getQContext().lifecycleOwner(), new AnonymousClass0963(new ALambdaS913S0100000_29(this, 519)));
        InterfaceC1400080mQd interfaceC1400080mQd = this.c;
        if (interfaceC1400080mQd != null) {
            interfaceC1400080mQd.LIZIZ();
        }
        LLJJL().f.postValue(0);
        LLJL();
        if (PreviewTimeConfigStyle.LIZ()) {
            InterfaceC1400080mQd interfaceC1400080mQd2 = this.c;
            if (interfaceC1400080mQd2 != null) {
                interfaceC1400080mQd2.seekTo(LLJL().x);
            }
            InterfaceC1400080mQd interfaceC1400080mQd3 = this.c;
            if (interfaceC1400080mQd3 != null) {
                interfaceC1400080mQd3.pause();
            }
        }
    }
}
