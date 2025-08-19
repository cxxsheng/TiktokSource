package com.hihonor.push.sdk;

import android.content.Intent;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class q0 implements Callable<HonorPushDataMsg> {
    public final Intent a;

    @Override // java.util.concurrent.Callable
    public HonorPushDataMsg call() throws IOException {
        Intent intent = this.a;
        if (intent != null) {
            long longExtra = 0;
            try {
                longExtra = intent.getLongExtra("msg_id", 0L);
            } catch (Exception e) {
                c.a("PassByMsgIntentParser", "parserMsgId", e);
            }
            try {
                byte[] byteArrayExtra = this.a.getByteArrayExtra("msg_content");
                if (byteArrayExtra != null && byteArrayExtra.length != 0) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayExtra);
                    InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream, new Inflater());
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[256];
                        while (true) {
                            int i = inflaterInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                        String string = byteArrayOutputStream.toString("UTF-8");
                        if (string != null) {
                            String strOptString = new JSONObject(string).optString("data");
                            if (!TextUtils.isEmpty(strOptString)) {
                                HonorPushDataMsg honorPushDataMsg = new HonorPushDataMsg();
                                honorPushDataMsg.setMsgId(longExtra);
                                honorPushDataMsg.setData(strOptString);
                                return honorPushDataMsg;
                            }
                        }
                    } catch (IOException e2) {
                        c.a("DeflateUtil", "unZipString", e2);
                        return null;
                    } finally {
                        b.a(byteArrayInputStream);
                        b.a(inflaterInputStream);
                        b.a(byteArrayOutputStream);
                    }
                }
            } catch (Exception e3) {
                c.a("PassByMsgIntentParser", "parseMsgContent", e3);
            }
        }
        return null;
    }

    public q0(Intent intent) {
        this.a = intent;
    }
}
