package com.taobao.accs;

import android.content.Context;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class ACCSClient {
    public static synchronized String init(Context context, AccsClientConfig accsClientConfig) {
        if (context != null && accsClientConfig != null) {
            GlobalClientInfo.setContext(context);
            ALog.d("ACCSClient", "init", "config", accsClientConfig);
        } else {
            throw new AccsException("init AccsClient params error");
        }
        return accsClientConfig.getTag();
    }
}
