package com.bytedance.caijing.sdk.biz.redpacket.api;

import android.content.Context;
import com.android.ttcjpaysdk.base.service.ILynxCardCallbackAdapter;
import com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService;

/* loaded from: classes49.dex */
public interface CJRedPacketApiService extends CJCommonApiService {
    ICJLynxComponent getCJLynxComponent(Context context, String str, Object obj, ILynxCardCallbackAdapter iLynxCardCallbackAdapter);

    void registerFace(CJFaceLiveParams cJFaceLiveParams, CJFaceLiveListener cJFaceLiveListener);

    void unregisterFace();
}
