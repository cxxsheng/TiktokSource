package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0VB8;
import X.C0VLL;
import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final /* synthetic */ class AccountSmsInputCodeContainerFragment$initVoiceCodeView$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AccountSmsInputCodeContainerFragment$initVoiceCodeView$1(Object obj) {
        super(0, obj, AccountSmsInputCodeContainerFragment.class, "showVoiceCodeTwiceConfirmDialog", "showVoiceCodeTwiceConfirmDialog()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        PhoneNumberUtil.PhoneNumber phoneNumber;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment = (AccountSmsInputCodeContainerFragment) this.receiver;
        if (accountSmsInputCodeContainerFragment.KV()) {
            C0VLL c0vll = C0VLL.LIZ;
            Context contextRequireContext = accountSmsInputCodeContainerFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C0VB8 c0vb8 = accountSmsInputCodeContainerFragment.Z;
            if (c0vb8 == null || (mediatorLiveData = c0vb8.a) == null || (phoneNumber = mediatorLiveData.getValue()) == null) {
                phoneNumber = new PhoneNumberUtil.PhoneNumber();
            }
            ALambdaS144S1100000_19 aLambdaS144S1100000_19 = new ALambdaS144S1100000_19(accountSmsInputCodeContainerFragment, "收不到验证码", 19);
            ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(accountSmsInputCodeContainerFragment, 263);
            c0vll.getClass();
            C0VLL.LIZLLL(contextRequireContext, accountSmsInputCodeContainerFragment, phoneNumber, aLambdaS144S1100000_19, aLambdaS850S0100000_19);
        }
    }
}
