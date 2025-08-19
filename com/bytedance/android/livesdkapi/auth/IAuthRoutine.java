package com.bytedance.android.livesdkapi.auth;

import X.InterfaceC1407980mdN;
import X.InterfaceC1407990mdO;
import X.InterfaceC1408000mdP;
import X.InterfaceC940090aSi;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.live.base.IService;

/* loaded from: classes25.dex */
public interface IAuthRoutine extends IService {
    void doDouyinAuth(Activity activity, InterfaceC1407980mdN interfaceC1407980mdN, String str);

    void getCurrentAccountPhoneNumber(InterfaceC940090aSi<String> interfaceC940090aSi);

    void isPhoneNumberUsedInDouyin(InterfaceC940090aSi<Boolean> interfaceC940090aSi);

    InterfaceC1408000mdP report();

    Dialog showDefaultAuthDialog(Context context, String str, InterfaceC1407990mdO interfaceC1407990mdO, boolean z, boolean z2);

    Dialog showDefaultPhoneNumberAuthDialog(Context context, String str, String str2, InterfaceC1407990mdO interfaceC1407990mdO);
}
