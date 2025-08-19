package com.tt.miniapp.broadcast;

import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AppbrandBroadcastService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* loaded from: classes3.dex */
    public interface LightBroadcastReceiver {
        void onReceive(int i, Context context, Intent intent);
    }

    public abstract void onAppCreate();

    public abstract void registerReceiver(int i, LightBroadcastReceiver lightBroadcastReceiver);

    public abstract void unregisterReceiver(int i, LightBroadcastReceiver lightBroadcastReceiver);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppbrandBroadcastService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
