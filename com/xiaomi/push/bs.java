package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.push.bv;

/* loaded from: classes3.dex */
public class bs extends bv.e {
    public CallbackRunnable _d_p;
    public String a;

    public bs(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.a = str2;
    }

    public static bs a(Context context, String str, gi giVar) {
        byte[] bArrA = ho.a(giVar);
        if (bArrA != null && bArrA.length > 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("status", (Integer) 0);
            contentValues.put(MiPushMessage.KEY_MESSAGE_ID, "");
            contentValues.put("messageItemId", giVar.d());
            contentValues.put("messageItem", bArrA);
            contentValues.put("appId", bm.a(context).b());
            contentValues.put("packageName", bm.a(context).m1265a());
            contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("uploadTimestamp", (Integer) 0);
            return new bs(str, contentValues, "a job build to insert message to db");
        }
        return null;
    }
}
