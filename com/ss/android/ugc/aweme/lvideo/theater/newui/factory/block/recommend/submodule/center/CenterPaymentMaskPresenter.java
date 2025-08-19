package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.center;

import X.C09FV;
import X.C1684710tpi;
import X.C2383509Fm;
import X.C2384309Fu;
import X.InterfaceC1685090tqK;
import Y.AObjectS144S0100000_4;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class CenterPaymentMaskPresenter extends C09FV {
    public Bitmap d;

    public final ImageView b0() {
        return (ImageView) T(R.id.p_7_res_0x7f0a6be6);
    }

    public final ImageView c0() {
        return (ImageView) T(R.id.ndb);
    }

    public final DuxTextView d0() {
        return (DuxTextView) T(R.id._2zr_res_0x7f0abc1a);
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.a = null;
        e0();
        this.d = null;
    }

    public final void e0() {
        ImageView imageViewB0 = b0();
        if (imageViewB0 != null) {
            ViewExtensionsKt.makeGone(imageViewB0);
        }
        ImageView imageViewC0 = c0();
        if (imageViewC0 != null) {
            ViewExtensionsKt.makeGone(imageViewC0);
        }
        DuxTextView duxTextViewD0 = d0();
        if (duxTextViewD0 != null) {
            ViewExtensionsKt.makeGone(duxTextViewD0);
        }
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        MutableLiveData<Long> mutableLiveData;
        String str;
        Aweme aweme;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3;
        MutableLiveData<Long> mutableLiveData4;
        MutableLiveData<Pair<C1684710tpi, Bitmap>> mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6;
        StateFlow<C2384309Fu> stateFlow;
        MutableLiveData mutableLiveData7;
        MutableLiveData<Boolean> mutableLiveData8;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null && (mutableLiveData8 = holderRootVMU.k) != null) {
            X(mutableLiveData8, new AObjectS144S0100000_4(this, 221));
        }
        HolderRootVM holderRootVMU2 = U();
        String aid = null;
        if (holderRootVMU2 != null) {
            mutableLiveData = holderRootVMU2.j;
        } else {
            mutableLiveData = null;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 222));
        HolderRootVM holderRootVMU3 = U();
        if (holderRootVMU3 != null && (mutableLiveData7 = holderRootVMU3.b) != null) {
            X(mutableLiveData7, new AObjectS144S0100000_4(this, 223));
        }
        HolderRootVM holderRootVMU4 = U();
        if (holderRootVMU4 != null && (stateFlow = holderRootVMU4.e) != null) {
            Z(stateFlow, new CenterPaymentMaskPresenter$onBindInner$4(this, null));
        }
        HolderRootVM holderRootVMU5 = U();
        if (holderRootVMU5 != null && (mutableLiveData6 = holderRootVMU5.c) != null) {
            X(mutableLiveData6, new AObjectS144S0100000_4(this, 224));
        }
        HolderRootVM holderRootVMU6 = U();
        if (holderRootVMU6 != null && (mutableLiveData5 = holderRootVMU6.s) != null) {
            X(mutableLiveData5, new AObjectS144S0100000_4(this, 226));
        }
        HolderRootVM holderRootVMU7 = U();
        if (holderRootVMU7 != null && (mutableLiveData4 = holderRootVMU7.p) != null) {
            X(mutableLiveData4, new AObjectS144S0100000_4(this, 227));
        }
        HolderRootVM holderRootVMU8 = U();
        if (holderRootVMU8 != null && (mutableLiveData3 = holderRootVMU8.q) != null) {
            X(mutableLiveData3, new AObjectS144S0100000_4(this, 228));
        }
        HolderRootVM holderRootVMU9 = U();
        if (holderRootVMU9 != null && (mutableLiveData2 = holderRootVMU9.r) != null) {
            X(mutableLiveData2, new AObjectS144S0100000_4(this, 229));
        }
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL != null) {
            C2383509Fm c2383509Fm = this.b;
            if (c2383509Fm != null && (aweme = c2383509Fm.b) != null) {
                aid = aweme.getAid();
            }
            HolderRootVM holderRootVMU10 = U();
            if (holderRootVMU10 == null || (str = holderRootVMU10.o) == null) {
                str = "";
            }
            InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, str);
            if (interfaceC1685090tqKLJI != null) {
                interfaceC1685090tqKLJI.LJIL(b0());
            }
        }
    }
}
