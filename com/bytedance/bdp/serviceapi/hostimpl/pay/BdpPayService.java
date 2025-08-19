package com.bytedance.bdp.serviceapi.hostimpl.pay;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.pay.model.WxMpPayParamEntity;

/* loaded from: classes3.dex */
public interface BdpPayService extends IBdpService {
    void doAliPay(Activity activity, String str, ClientPayListener clientPayListener, String str2);

    void doWXPay(Activity activity, WxMpPayParamEntity wxMpPayParamEntity, ClientPayListener clientPayListener);

    boolean isSupportAliPay();

    boolean isSupportWXPay();
}
