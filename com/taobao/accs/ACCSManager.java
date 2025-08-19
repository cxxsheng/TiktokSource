package com.taobao.accs;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.internal.ACCSManagerImpl;
import com.taobao.accs.utl.ALog;
import com.umeng.message.PushAgent;
import java.io.Serializable;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class ACCSManager {
    public static Map<String, IACCSManager> mAccsInstances = new ConcurrentHashMap(1);

    public static class AccsRequest implements Serializable {
        public String businessId;
        public byte[] data;
        public String dataId;
        public URL host;
        public String serviceId;
        public String tag;
        public String target;
        public String targetServiceName;
        public int timeout;

        public void setHost(URL url) {
            this.host = url;
        }

        public void setTag(String str) {
            this.tag = str;
        }

        public void setTarget(String str) {
            this.target = str;
        }

        public void setTargetServiceName(String str) {
            this.targetServiceName = str;
        }

        public AccsRequest(String str, byte[] bArr, String str2) {
            this.serviceId = str;
            this.data = bArr;
            this.dataId = str2;
        }

        public AccsRequest(String str, byte[] bArr, String str2, String str3, URL url, String str4) {
            this.serviceId = str;
            this.data = bArr;
            this.dataId = str2;
            this.target = str3;
            this.host = url;
            this.businessId = str4;
        }
    }

    public static IACCSManager getAccsInstance(Context context, String str) {
        IACCSManager aCCSManagerImpl;
        if (context == null) {
            context = GlobalClientInfo.getContext();
        }
        if (TextUtils.isEmpty(str)) {
            ALog.e("ACCSManager", "getAccsInstance param null", "configTag", str);
            try {
                PushAgent pushAgent = PushAgent.getInstance(context);
                pushAgent.register(pushAgent.getRegisterCallback());
            } catch (Throwable unused) {
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("|");
        sb.append(0);
        String strRelease = StringBuilderCache.release(sb);
        if (ALog.isPrintLog()) {
            ALog.d("ACCSManager", "getAccsInstance", "key", strRelease);
        }
        synchronized (ACCSManager.class) {
            aCCSManagerImpl = mAccsInstances.get(strRelease);
            if (aCCSManagerImpl == null) {
                try {
                    aCCSManagerImpl = new ACCSManagerImpl(context, str);
                    mAccsInstances.put(strRelease, aCCSManagerImpl);
                } catch (Exception e) {
                    ALog.e("ACCSManager", "createAccsInstance error", e.getMessage());
                }
            }
        }
        return aCCSManagerImpl;
    }
}
