package com.hihonor.push.sdk;

import com.hihonor.push.sdk.common.data.ApiException;

/* loaded from: classes3.dex */
public class a0 {
    public Void a(boolean z) throws ApiException {
        String str;
        try {
            if (!z) {
                str = "up_msg_turn_off_push";
            } else {
                str = "up_msg_turn_on_push";
            }
            g1 g1Var = new g1(str, null);
            g1Var.e = b.a();
            b.a(z.c.a(g1Var));
            return null;
        } catch (Exception e) {
            throw b.a(e);
        }
    }
}
