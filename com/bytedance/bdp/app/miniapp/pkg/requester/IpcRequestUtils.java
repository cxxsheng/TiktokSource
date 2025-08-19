package com.bytedance.bdp.app.miniapp.pkg.requester;

import android.app.Application;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.userecord.UsedRecordContextService$updateRecentlyUsedRecordInner$1$2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class IpcRequestUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(125));

    @RemoteInterface(implementClass = HostRequestImpl.class)
    public interface IHostRequest extends IpcInterface {
        @SyncIpc
        BdpResponse get(BdpRequest bdpRequest);
    }

    public static final class HostRequestImpl implements IHostRequest {
        @Override // com.bytedance.bdp.app.miniapp.pkg.requester.IpcRequestUtils.IHostRequest
        public BdpResponse get(BdpRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            BdpResponse bdpResponseRequest = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).request(BdpBaseApp.getApplication(), request);
            if (bdpResponseRequest != null && bdpResponseRequest.isSuccessful()) {
                bdpResponseRequest.getRawData();
            }
            return bdpResponseRequest;
        }
    }

    public static BdpResponse LIZIZ(BdpRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (!ProcessUtil.isMainProcess(application)) {
            try {
                Object value = LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-ipcRequestImpl>(...)");
                BdpResponse bdpResponse = ((IHostRequest) value).get(request);
                if (bdpResponse != null) {
                    return bdpResponse;
                }
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.req5.ipc5", "ipcre", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                BdpLogger.w("MiniAppMetaRequester", "#doIpcRequest catch err", e);
            }
        }
        return ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).request(application, request);
    }

    public static void LIZ(BdpRequest request, UsedRecordContextService$updateRecentlyUsedRecordInner$1$2 usedRecordContextService$updateRecentlyUsedRecordInner$1$2) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpRequestHelper.INSTANCE.generateRequestId();
        BdpPool.postIOQuickly(new ALambdaS536S0200000_11(request, usedRecordContextService$updateRecentlyUsedRecordInner$1$2, 26));
    }
}
