package com.bytedance.bdp.app.interactgame.process.ipc.host;

import android.content.Context;
import com.bytedance.bdp.app.interactgame.process.ipc.host.HostProcessBridge;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS40S2000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HostProcessBridge {
    public static final /* synthetic */ int LIZ = 0;

    public static InteractHostProcessProvider LIZIZ() {
        IpcInterface provider = HostProcessHelper.getProvider(InteractHostProcessProvider.class);
        Intrinsics.checkNotNullExpressionValue(provider, "getProvider(InteractHost…cessProvider::class.java)");
        return (InteractHostProcessProvider) provider;
    }

    @JvmStatic
    public static final void LIZJ(String eventName, String param) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(param, "param");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS40S2000000_11(eventName, param, 1));
    }

    @JvmStatic
    public static final void LIZLLL(final Context context, final String appId, final String schema, final String startMode) {
        String schema2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(startMode, "startMode");
        if (BdpPool.isOnMain()) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.head();
            builder.runnable(new Runnable() { // from class: X.0IqJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HostProcessBridge.LIZLLL(context, appId, schema, startMode);
                }
            });
            builder.onOWN();
            builder.start();
            return;
        }
        context.getApplicationContext();
        SchemaInfo.Builder builder2 = new SchemaInfo.Builder(schema);
        builder2.customField("bdp_launch_type", "restart");
        SchemaInfo schemaInfoBuild = builder2.build();
        InteractHostProcessProvider interactHostProcessProviderLIZIZ = LIZIZ();
        if (schemaInfoBuild != null && (schema2 = schemaInfoBuild.toSchema()) != null) {
            schema = schema2;
        }
        interactHostProcessProviderLIZIZ.restartApp(appId, schema, startMode);
    }

    @JvmStatic
    public static final void LIZ(final String str, final String str2, final boolean z, final boolean z2, final boolean z3, final IpcBaseCallback ipcBaseCallback) {
        final boolean z4 = false;
        BdpPool.execute(BdpTask.TaskType.IO, new Function0<Unit>() { // from class: com.bytedance.bdp.app.interactgame.process.ipc.host.HostProcessBridge$backAppAsync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                HostProcessBridge.LIZIZ().backAppAsync(z, str2, z4, z2, str, z3, ipcBaseCallback);
                return Unit.INSTANCE;
            }
        });
    }
}
