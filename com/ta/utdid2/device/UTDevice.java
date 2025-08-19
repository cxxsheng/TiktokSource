package com.ta.utdid2.device;

import android.content.Context;

/* loaded from: classes3.dex */
public class UTDevice {
    public static String getUtdid(Context context) {
        if (context == null) {
            return "ffffffffffffffffffffffff";
        }
        com.ta.a.a.a().a(context);
        return a.a().getUtdid(context);
    }
}
