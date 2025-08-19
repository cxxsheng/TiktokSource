package com.ss.android.ugc.aweme.account.business.qrcode;

import X.C781540UeT;
import X.C781550UeU;
import X.C793650Uy0;
import X.C797950VBu;
import X.C798360VDj;
import X.InterfaceC797020V8f;
import Y.AConsumerS106S0100000_19;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.transformer.CheckQrCodeStatusTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.GetQrCodeTransformer;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class QrCodeLoginViewModel extends AndroidViewModel {
    public BaseAccountFlowFragment a;
    public InterfaceC797020V8f b;
    public String c;
    public QrCodeStatus d;
    public TransmitHandler e;
    public boolean f;

    public final void Yk1() {
        if (!this.f) {
            return;
        }
        C797950VBu c797950VBu = C798360VDj.LIZIZ;
        c797950VBu.LIZIZ();
        c797950VBu.LIZLLL();
        String str = this.c;
        if (str != null) {
            BaseAccountFlowFragment fragment = this.a;
            if (fragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                fragment = null;
            }
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            NetworkHelper.LJJIII(fragment, new CheckQrCodeStatusTransformer(fragment, str)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 281), 86)).LJIIL();
        }
    }

    public final boolean al1() {
        if (this.d == QrCodeStatus.CONFIRMED) {
            return false;
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.a;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment = null;
        }
        c793650Uy0.LJFF("enter_method", baseAccountFlowFragment.getEnterMethod());
        c793650Uy0.LJFF("enter_from", "login_pad");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_feedback_entrance", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel", "com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel", "onHelpClick", "()Z", "0");
        return true;
    }

    public final boolean cl1() {
        if (this.d == QrCodeStatus.CONFIRMED) {
            return false;
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.a;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment = null;
        }
        c793650Uy0.LIZLLL("enter_method", baseAccountFlowFragment.getEnterMethod());
        c793650Uy0.LIZ(0, "login_pad_type");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_phone_login", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel", "com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel", "onOtherLoginClick", "()Z", "0");
        return true;
    }

    public final void dl1() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.a;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment = null;
        }
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "qr_code"), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
    }

    public final void Zk1() {
        QrCodeStatus qrCodeStatus = this.d;
        if (qrCodeStatus != QrCodeStatus.FAILED && qrCodeStatus != QrCodeStatus.EXPIRED && qrCodeStatus != QrCodeStatus.REFUSED) {
            return;
        }
        el1(QrCodeStatus.LOADING);
        BaseAccountFlowFragment fragment = this.a;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            fragment = null;
        }
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        NetworkHelper.LJJIII(fragment, new GetQrCodeTransformer(fragment)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 282), 86)).LJIIL();
    }

    public final void onShow() {
        this.f = true;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.a;
        BaseAccountFlowFragment baseAccountFlowFragment2 = null;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountFlowFragment = null;
        }
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "qr_code")));
        BaseAccountFlowFragment baseAccountFlowFragment3 = this.a;
        if (baseAccountFlowFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
        } else {
            baseAccountFlowFragment2 = baseAccountFlowFragment3;
        }
        AccountMobHelper.LIZ(baseAccountFlowFragment2, c793650Uy0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel", "com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel", "onShow", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrCodeLoginViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.d = QrCodeStatus.FAILED;
    }

    public final void el1(QrCodeStatus qrCodeStatus) {
        if (this.f && this.d != qrCodeStatus) {
            this.d = qrCodeStatus;
            InterfaceC797020V8f interfaceC797020V8f = this.b;
            if (interfaceC797020V8f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mQrLoginView");
                interfaceC797020V8f = null;
            }
            interfaceC797020V8f.showQrCodeStatus(qrCodeStatus);
        }
    }

    public final boolean bl1(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (extra.has("check_qr_status")) {
            if (i > 0) {
                el1(QrCodeStatus.FAILED);
                return false;
            }
            TransmitHandler transmitHandler = this.e;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                Runnable runnable = new Runnable() { // from class: X.0V8d
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Yk1();
                    }
                };
                C781540UeT c781540UeTLIZIZ = C781550UeU.LIZIZ();
                if (c781540UeTLIZIZ.LIZIZ() <= 0) {
                    jLIZIZ = 1;
                } else {
                    jLIZIZ = c781540UeTLIZIZ.LIZIZ();
                }
                transmitHandler.postDelayed(runnable, jLIZIZ * 1000);
            }
            return true;
        }
        if (!extra.has("get_qr_code")) {
            return false;
        }
        this.c = null;
        el1(QrCodeStatus.FAILED);
        return true;
    }
}
