package com.ss.android.ugc.aweme.miniapp_impl.entrance;

import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController$installOnMainProcess$1;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginIpcService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MiniAppPluginIpcServiceImpl implements MiniAppPluginIpcService {
    public static volatile MiniAppPluginIpcServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(753));

    public static MiniAppPluginIpcServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (MiniAppPluginIpcServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MiniAppPluginIpcServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public final class WrappedCallback implements IpcBaseCallback<Boolean> {
        public final String LIZ;
        public final Lazy LIZIZ;
        public final /* synthetic */ MiniAppPluginIpcServiceImpl LIZJ;

        public final void addCallback(IpcBaseCallback<Boolean> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((List) this.LIZIZ.getValue()).add(callback);
        }

        public WrappedCallback(MiniAppPluginIpcServiceImpl miniAppPluginIpcServiceImpl, String packageName, IpcBaseCallback<Boolean> initialCallback) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(initialCallback, "initialCallback");
            this.LIZJ = miniAppPluginIpcServiceImpl;
            this.LIZ = packageName;
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(initialCallback, (IpcBaseCallback<Boolean>) 238));
        }

        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
        public void onResponse(int i, String str, Boolean bool) {
            MiniAppPluginIpcServiceImpl miniAppPluginIpcServiceImpl = this.LIZJ;
            synchronized (miniAppPluginIpcServiceImpl) {
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Plugin ");
            sb.append(this.LIZ);
            sb.append(" installation success: ");
            sb.append(bool);
            sb.append(", notifying ");
            sb.append(((List) this.LIZIZ.getValue()).size());
            sb.append(" callbacks");
            BdpLogger.i("MiniAppPluginIpcServiceImpl", StringBuilderCache.release(sb));
            Iterator it = ((List) this.LIZIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((IpcBaseCallback) it.next()).onResponse(i, str, bool);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginIpcService
    public final void LIZ(String packageName, MiniAppPluginController$installOnMainProcess$1 callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            if (((Map) this.LIZ.getValue()).containsKey(packageName)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Plugin ");
                sb.append(packageName);
                sb.append(" IPC installation already in progress, just add pending callback");
                BdpLogger.d("MiniAppPluginIpcServiceImpl", StringBuilderCache.release(sb));
                WrappedCallback wrappedCallback = (WrappedCallback) ((Map) this.LIZ.getValue()).get(packageName);
                if (wrappedCallback != null) {
                    wrappedCallback.addCallback(callback);
                }
                return;
            }
            WrappedCallback wrappedCallback2 = new WrappedCallback(this, packageName, callback);
            ((Map) this.LIZ.getValue()).put(packageName, wrappedCallback2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Triggering plugin ");
            sb2.append(packageName);
            sb2.append(" installation via IPC");
            BdpLogger.i("MiniAppPluginIpcServiceImpl", StringBuilderCache.release(sb2));
            ((MiniAppPluginIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MiniAppPluginIpcProvider.class)).installPluginOnMainProcess(packageName, false, wrappedCallback2);
        }
    }
}
