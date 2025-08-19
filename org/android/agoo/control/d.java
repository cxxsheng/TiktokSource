package org.android.agoo.control;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;
import org.android.agoo.common.Config;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ byte[] a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ AgooFactory c;

    @Override // java.lang.Runnable
    public void run() {
        String string;
        try {
            String str = new String(this.a, "utf-8");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("message = ");
            sb.append(str);
            ALog.i("AgooFactory", StringBuilderCache.release(sb), new Object[0]);
            JSONObject jSONObject = new JSONObject(str);
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "api");
            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "id");
            if (TextUtils.equals(string2, "agooReport")) {
                string = JSONObjectProtectorUtils.getString(jSONObject, "status");
            } else {
                string = null;
            }
            if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string)) {
                if (ALog.isPrintLog(ALog.Level.I)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateMsg data begin,api=");
                    sb2.append(string2);
                    sb2.append(",id=");
                    sb2.append(string3);
                    sb2.append(",status=");
                    sb2.append(string);
                    sb2.append(",reportTimes=");
                    sb2.append(Config.e(AgooFactory.mContext));
                    ALog.i("AgooFactory", StringBuilderCache.release(sb2), new Object[0]);
                }
                if (TextUtils.equals(string2, "agooReport")) {
                    if (TextUtils.equals(string, "4") && this.b) {
                        this.c.messageService.a(string3, ProfileManager.VERSION);
                    } else if ((TextUtils.equals(string, "8") || TextUtils.equals(string, GeckoXAdapter.DEFAULT_BUCKET_ID)) && this.b) {
                        this.c.messageService.a(string3, "100");
                    }
                }
            }
        } catch (Throwable th) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateMsg get data error,e=");
            sb3.append(th);
            ALog.e("AgooFactory", StringBuilderCache.release(sb3), new Object[0]);
        }
    }

    public d(AgooFactory agooFactory, byte[] bArr, boolean z) {
        this.c = agooFactory;
        this.a = bArr;
        this.b = z;
    }
}
