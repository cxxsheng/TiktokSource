package com.bytedance.android.livesdkapi.business;

import X.InterfaceC20721315w0;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public interface ILiveRenQiBaoService extends IService {
    void renQiBaoMonitor(String str, int i, JSONObject jSONObject);

    void showDialogContent(Dialog dialog, boolean z);

    Dialog showRenQiBaoDialog(Context context, Map<String, String> map, String str, InterfaceC20721315w0 interfaceC20721315w0);
}
