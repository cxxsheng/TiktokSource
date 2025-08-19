package com.ss.android.ugc.aweme.account.business.network.errorhandler;

import X.C0V00;
import X.C0V73;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ForVoiceCodeVerificationErrorHandler extends C0V73 {
    public final Scene LIZIZ;
    public final Step LIZJ;

    @Override // X.C0V73
    public final boolean LIZ() {
        Serializable serializable;
        this.LIZ.startCountDown(0, AccountCountDownView.n);
        Bundle arguments = this.LIZ.getArguments();
        if (arguments != null && (serializable = arguments.getSerializable("phone_number")) != null) {
            BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
            String strLIZIZ = PhoneNumberUtil.LIZIZ((PhoneNumberUtil.PhoneNumber) serializable);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            NetworkHelper.LJJIJIIJI(baseAccountFlowFragment, new C0V00(strLIZIZ, this.LIZIZ, this.LIZJ, false, null, 56)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 159), 51)).LJIIL();
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForVoiceCodeVerificationErrorHandler(BaseAccountFlowFragment fragment, Scene scene, Step step) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZIZ = scene;
        this.LIZJ = step;
    }
}
