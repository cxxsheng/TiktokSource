package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.AAIDResult;
import com.huawei.hms.common.ApiException;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class a implements Callable<AAIDResult> {
    public Context a;

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AAIDResult call() throws ApiException {
        Context context = this.a;
        if (context != null) {
            String strC = b.c(context);
            AAIDResult aAIDResult = new AAIDResult();
            aAIDResult.setId(strC);
            return aAIDResult;
        }
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public a(Context context) {
        this.a = context;
    }
}
