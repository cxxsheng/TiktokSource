package com.bytedance.gamecenter.base.order;

import X.C11OP;
import X.C11OS;
import com.ss.android.downloadlib.addownload.model.OrderItem;

/* loaded from: classes35.dex */
public interface IOrderDownloader {

    public interface CurUserIdGetter {
        String getCurUserId();
    }

    boolean LIZ(OrderItem orderItem);

    void LIZIZ();

    CurUserIdGetter LIZJ();

    void LIZLLL(C11OP c11op);

    void LJ(SdkInitStatusEnum sdkInitStatusEnum);

    void LJFF(C11OS c11os);

    void registerCurUserIdGetter(CurUserIdGetter curUserIdGetter);

    void start();
}
