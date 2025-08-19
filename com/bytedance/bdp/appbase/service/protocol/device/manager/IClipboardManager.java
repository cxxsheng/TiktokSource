package com.bytedance.bdp.appbase.service.protocol.device.manager;

import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;

/* loaded from: classes30.dex */
public interface IClipboardManager {
    void getClipboardData(SimpleDataFetchListener<String> simpleDataFetchListener);

    void setClipboardData(String str, SimpleOperateListener simpleOperateListener);
}
