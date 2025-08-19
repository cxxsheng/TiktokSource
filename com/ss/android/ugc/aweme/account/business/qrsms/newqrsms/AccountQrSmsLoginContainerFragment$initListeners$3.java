package com.ss.android.ugc.aweme.account.business.qrsms.newqrsms;

import X.C0VB8;
import X.C0VLL;
import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final /* synthetic */ class AccountQrSmsLoginContainerFragment$initListeners$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public AccountQrSmsLoginContainerFragment$initListeners$3(Object obj) {
        super(0, obj, AccountQrSmsLoginContainerFragment.class, "showVoiceCodeTwiceConfirmDialog", "showVoiceCodeTwiceConfirmDialog()V", 0);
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
        AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment = (AccountQrSmsLoginContainerFragment) this.receiver;
        accountQrSmsLoginContainerFragment.getClass();
        C0VLL c0vll = C0VLL.LIZ;
        Context contextRequireContext = accountQrSmsLoginContainerFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0VB8 c0vb8 = accountQrSmsLoginContainerFragment.T1;
        if (c0vb8 == null || (mediatorLiveData = c0vb8.a) == null || (phoneNumber = mediatorLiveData.getValue()) == null) {
            phoneNumber = new PhoneNumberUtil.PhoneNumber();
        }
        ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(accountQrSmsLoginContainerFragment, 299);
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(accountQrSmsLoginContainerFragment, 326);
        c0vll.getClass();
        C0VLL.LIZLLL(contextRequireContext, accountQrSmsLoginContainerFragment, phoneNumber, aLambdaS903S0100000_19, aLambdaS850S0100000_19);
        AccountPhoneSmsView accountPhoneSmsViewMW = accountQrSmsLoginContainerFragment.MW();
        if (accountPhoneSmsViewMW != null) {
            accountPhoneSmsViewMW.clearFocus();
        }
    }
}
