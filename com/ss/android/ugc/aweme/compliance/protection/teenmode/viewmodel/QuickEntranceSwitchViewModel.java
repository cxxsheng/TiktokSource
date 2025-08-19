package com.ss.android.ugc.aweme.compliance.protection.teenmode.viewmodel;

import X.C1314950kDK;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class QuickEntranceSwitchViewModel extends ViewModel {
    public final MutableLiveData<Boolean> a;
    public final TeenageModeApi b;
    public final String c;

    /* JADX WARN: Multi-variable type inference failed */
    public QuickEntranceSwitchViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Lazy lazy = TeenageEERefactorExp.LIZ;
        mutableLiveData.setValue(TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(226), AFLambdaS326S0000000_28.get$arr$(227)));
        this.a = mutableLiveData;
        TeenageModeApi.LIZ.getClass();
        this.b = C1314950kDK.LIZ();
        this.c = "teenmode_quick_switch";
    }
}
