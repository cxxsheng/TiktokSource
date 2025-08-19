package com.bytedance.bdp.serviceapi.hostimpl.bpea;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.Map;

/* loaded from: classes3.dex */
public interface BdpBpeaAppJumpService extends BdpBpeaService {
    void startActivity(Activity activity, Intent intent, String str);

    void startActivity(Activity activity, Intent intent, String str, Map<String, ? extends Object> map);

    void startActivity(Context context, Intent intent, String str);

    void startActivity(Context context, Intent intent, String str, Map<String, ? extends Object> map);
}
