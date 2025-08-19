package com.bytedance.mira.pm;

import X.BinderC458060Hqz;
import android.os.IBinder;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.BinderProvider;
import com.bytedance.mira.log.MiraLogger;

/* loaded from: classes3.dex */
public class PluginPackageManagerProvider extends BinderProvider {
    @Override // com.bytedance.mira.core.BinderProvider
    public IBinder onBind() {
        return new BinderC458060Hqz();
    }

    @Override // com.bytedance.mira.core.BinderProvider, android.content.ContentProvider
    public boolean onCreate() {
        MiraLogger.LIZ("mira/init", "PluginPackageManagerProvider onCreate");
        if (Mira.LIZ == null) {
            Mira.LIZ = getContext();
            return true;
        }
        return true;
    }
}
