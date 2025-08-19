package com.taobao.accs;

import android.content.Context;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.TaoBaseService;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IACCSManager {
    void bindApp(Context context, String str, String str2, String str3, IAgooAppReceiver iAgooAppReceiver);

    void sendBusinessAck(String str, String str2, String str3, short s, String str4, Map<Integer, String> map);

    String sendPushResponse(Context context, ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo);

    String sendRequest(Context context, ACCSManager.AccsRequest accsRequest);

    String sendRequest(Context context, ACCSManager.AccsRequest accsRequest, String str, boolean z);
}
