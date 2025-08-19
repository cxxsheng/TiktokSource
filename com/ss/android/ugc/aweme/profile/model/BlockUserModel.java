package com.ss.android.ugc.aweme.profile.model;

import X.C0G80;
import X.C1008460cEz;
import com.ss.android.ugc.aweme.profile.api.BlockApi;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class BlockUserModel extends C0G80<BlockStruct> {
    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 4) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        final String str = (String) objArr[0];
        final String str2 = (String) objArr[1];
        final int iIntValue = ((Integer) objArr[2]).intValue();
        final int iIntValue2 = ((Integer) objArr[3]).intValue();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.10X6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return BlockApi.LIZ(iIntValue, iIntValue2, str, str2, null);
            }
        }, 0);
        return true;
    }
}
