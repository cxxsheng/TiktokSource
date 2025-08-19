package com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces;

import X.C0V2B;
import X.C0VA4;
import X.InterfaceC795310V1q;
import X.InterfaceC795370V1w;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public interface ILoginType extends C0V2B {
    @Override // X.C0V2B
    /* synthetic */ int getType();

    void onCancel(int i, String str, Fragment fragment, Function0<Unit> function0);

    void onError(int i, String str, int i2, Fragment fragment, Function0<Unit> function0, Function1<? super Bundle, Unit> function1);

    void onSuccess(int i, ThirdPartyAuthInfo thirdPartyAuthInfo, C0VA4 c0va4, Fragment fragment, InterfaceC795370V1w interfaceC795370V1w, Function0<Unit> function0, InterfaceC795310V1q interfaceC795310V1q);
}
