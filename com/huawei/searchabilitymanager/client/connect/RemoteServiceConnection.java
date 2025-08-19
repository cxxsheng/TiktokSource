package com.huawei.searchabilitymanager.client.connect;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.nb.searchmanager.utils.logger.DSLog;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class RemoteServiceConnection {
    public IBinder binder;
    public ConnectionListener connectListener;
    public ServiceConnection connection;
    public final Context context;
    public final String serviceAction;
    public final String serviceClassName;
    public final String servicePackageName;

    public boolean close() {
        this.context.unbindService(this.connection);
        this.binder = null;
        this.connectListener = null;
        return true;
    }

    private String getStringValueFromAGConnect(String str) {
        try {
            return AGConnectServicesConfig.fromContext(this.context).getString(str);
        } catch (Exception e) {
            DSLog.et("RemoteServiceConnection", "initAGConnectServicesConfig fails, reason: %s", new Object[]{e.getMessage()});
            try {
                AGConnectOptionsBuilder aGConnectOptionsBuilder = new AGConnectOptionsBuilder();
                aGConnectOptionsBuilder.setInputStream(this.context.getResources().getAssets().open("agconnect-services.json"));
                return aGConnectOptionsBuilder.build(this.context).getString(str);
            } catch (Exception e2) {
                DSLog.et("RemoteServiceConnection", "initAGConnectOptions fails, reason: %s", new Object[]{e2.getMessage()});
                return null;
            }
        }
    }

    public boolean open(ConnectionListener connectionListener) {
        String str;
        this.connectListener = connectionListener;
        String str2 = this.servicePackageName;
        if (str2 != null && (str = this.serviceClassName) != null) {
            Intent intentCreateExplicitIntent = createExplicitIntent(str2, str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String stringValueFromAGConnect = getStringValueFromAGConnect("client/app_id");
            String packageName = this.context.getPackageName();
            DSLog.it("RemoteServiceConnection", "latency for agConnection: %s", new Object[]{Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)});
            if (stringValueFromAGConnect != null && packageName != null) {
                intentCreateExplicitIntent.putExtra("appId", stringValueFromAGConnect);
                intentCreateExplicitIntent.putExtra("pkgName", packageName);
                intentCreateExplicitIntent.putExtra("src", "thirdApp");
                if (Build.VERSION.SDK_INT >= 29) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(packageName);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(System.currentTimeMillis());
                    intentCreateExplicitIntent.setIdentifier(StringBuilderCache.release(sb));
                }
                intentCreateExplicitIntent.setType("HOSP");
                try {
                    SearchServiceConnection searchServiceConnection = new SearchServiceConnection(this.binder, this.connectListener);
                    this.connection = searchServiceConnection;
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.context, intentCreateExplicitIntent, searchServiceConnection, 1)) {
                        return true;
                    }
                    DSLog.et("RemoteServiceConnection", "Failed to connect to search service.", new Object[0]);
                    return false;
                } catch (SecurityException unused) {
                    DSLog.et("RemoteServiceConnection", "Failed to bind search service.", new Object[0]);
                    return false;
                }
            }
            DSLog.et("RemoteServiceConnection", "Failed to get appId and pkgName, appId: %s, pkgName: %s", new Object[]{stringValueFromAGConnect, packageName});
            return false;
        }
        DSLog.et("RemoteServiceConnection", "Cannot create intent by action, should provide service package and service class name.", new Object[0]);
        DSLog.et("RemoteServiceConnection", "Failed to find the given search service action.", new Object[0]);
        return false;
    }

    private Intent createExplicitIntent(String str, String str2) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, str2));
        return intent;
    }

    public RemoteServiceConnection(Context context, String str, String str2) {
        this.context = context;
        this.servicePackageName = str;
        this.serviceClassName = str2;
        DSLog.it("RemoteServiceConnection", "create search ServiceConnection with package name", new Object[0]);
    }
}
