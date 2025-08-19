package com.ss.android.ugc.aweme.detail.presenter;

import X.C1008460cEz;
import X.C410300Fw9;
import Y.ACallableS414S0100000_27;

/* loaded from: classes2.dex */
public class IMBatchDetailModel extends C410300Fw9 {
    public IMBatchDetailModel(int i) {
        super(i);
    }

    @Override // X.C410300Fw9, X.C0G80
    public boolean sendRequest(Object... objArr) {
        if (!checkParams(objArr)) {
            return false;
        }
        this.mIsLoading = true;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS414S0100000_27(objArr, 8), 0);
        return true;
    }
}
