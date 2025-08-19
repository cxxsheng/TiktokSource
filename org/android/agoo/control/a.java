package org.android.agoo.control;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;
import org.android.agoo.common.Config;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ byte[] a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AgooFactory c;

    @Override // java.lang.Runnable
    public void run() {
        try {
            String str = new String(this.a, "utf-8");
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 1) {
                String string = null;
                String string2 = null;
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0);
                if (jSONObject != null) {
                    string = JSONObjectProtectorUtils.getString(jSONObject, "i");
                    string2 = JSONObjectProtectorUtils.getString(jSONObject, "p");
                }
                if (ALog.isPrintLog(ALog.Level.I)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("saveMsg msgId:");
                    sb.append(string);
                    sb.append(",message=");
                    sb.append(str);
                    sb.append(",currentPack=");
                    sb.append(string2);
                    sb.append(",reportTimes=");
                    sb.append(Config.e(AgooFactory.mContext));
                    ALog.i("AgooFactory", StringBuilderCache.release(sb), new Object[0]);
                }
                if (!TextUtils.isEmpty(string2) && TextUtils.equals(string2, AgooFactory.mContext.getPackageName())) {
                    if (TextUtils.isEmpty(this.b)) {
                        this.c.messageService.a(string, str, "0");
                    } else {
                        this.c.messageService.a(string, str, this.b);
                    }
                }
            }
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveMsg fail:");
            sb2.append(th.toString());
            ALog.e("AgooFactory", StringBuilderCache.release(sb2), new Object[0]);
        }
    }

    public a(AgooFactory agooFactory, byte[] bArr, String str) {
        this.c = agooFactory;
        this.a = bArr;
        this.b = str;
    }
}
