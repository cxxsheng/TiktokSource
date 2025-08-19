package com.ss.android.ugc.aweme.account.service;

import X.C802850VUq;
import com.aweme.account.wxauth.service.IWXMiniPayService;

/* loaded from: classes13.dex */
public final class WXMiniPayServiceDefaultImpl implements IWXMiniPayService {
    public static volatile WXMiniPayServiceDefaultImpl LIZ;

    public static WXMiniPayServiceDefaultImpl LIZJ() {
        if (LIZ == null) {
            synchronized (WXMiniPayServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new WXMiniPayServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.aweme.account.wxauth.service.IWXMiniPayService
    public final void LIZ() {
        C802850VUq.LIZIZ = false;
    }

    @Override // com.aweme.account.wxauth.service.IWXMiniPayService
    public final boolean LIZIZ() {
        return C802850VUq.LIZIZ;
    }
}
