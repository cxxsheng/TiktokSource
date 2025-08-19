package com.ss.android.ugc.aweme.miniapp.bdp.ipc;

import android.util.Log;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AwemePayIPCProviderImpl implements AwemePayIPCProvider {
    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.AwemePayIPCProvider
    public void destroyLynxModal(String containerId, IpcBaseCallback<String> callback) {
        LynxPayModalOnMainActivity.c.getClass();
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LynxPayModalOnMainActivity.BulletViewModal bulletViewModal = LynxPayModalOnMainActivity.g.get(containerId);
        if (bulletViewModal != null) {
            LynxPayModalOnMainActivity.Companion.LIZJ(bulletViewModal.LIZJ, "destroyLynxModal");
            callback.onResponse(100, null, null);
        } else {
            callback.onResponse(1, "containerId does not exist", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.AwemePayIPCProvider
    public void updateLynxModal(String containerId, JSONObject params, IpcBaseCallback<String> callback) {
        LynxPayModalOnMainActivity lynxPayModalOnMainActivity;
        LynxPayModalOnMainActivity.c.getClass();
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LynxPayModalOnMainActivity.BulletViewModal bulletViewModal = LynxPayModalOnMainActivity.g.get(containerId);
        if (bulletViewModal != null) {
            if (params.has("isShow")) {
                boolean zOptBoolean = params.optBoolean("isShow");
                Boolean bool = bulletViewModal.LIZ;
                if (bool == null) {
                    callback.onResponse(1, "containerId does not support params: isShow", null);
                    return;
                }
                if (Intrinsics.areEqual(bool, Boolean.valueOf(zOptBoolean))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("is already isShow:");
                    sb.append(zOptBoolean);
                    callback.onResponse(1, StringBuilderCache.release(sb), null);
                    return;
                }
                if (zOptBoolean) {
                    callback.onResponse(3, "show lynx now", null);
                    return;
                }
                WeakReference<LynxPayModalOnMainActivity> weakReference = LynxPayModalOnMainActivity.f.get(bulletViewModal.LIZJ);
                if (weakReference != null && (lynxPayModalOnMainActivity = weakReference.get()) != null) {
                    lynxPayModalOnMainActivity.finish();
                }
                callback.onResponse(100, "hide lynx now", null);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("containerId does not support params: ");
            sb2.append(params);
            callback.onResponse(1, StringBuilderCache.release(sb2), null);
            return;
        }
        callback.onResponse(1, "containerId does not exist", null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.AwemePayIPCProvider
    public void sendMsgToJsCore(String str, String str2, String str3, IpcBaseCallback<String> ipcBaseCallback) {
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (appContextByAppId != null) {
            ((InnerService) appContextByAppId.getService(InnerService.class)).sendMsgToJsCore(str2, str3);
            ipcBaseCallback.onResponse(100, null, null);
        } else {
            ipcBaseCallback.onResponse(1, "appContext is null", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.AwemePayIPCProvider
    public void sendLynxEvent(String str, String str2, String str3, @Callback IpcBaseCallback<String> ipcBaseCallback) {
        try {
            Event event = new Event(str, System.currentTimeMillis(), new ReadableMapImpl(new JSONObject(str3)));
            if (str2 != null) {
                event.setContainerID(str2);
            }
            EventCenter.enqueueEvent(event);
            ipcBaseCallback.onResponse(100, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.ip.awe100", "senlye", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(e);
            ipcBaseCallback.onResponse(1, stackTraceString, null);
            BdpLogger.e("AwemePayIPCProviderImpl", stackTraceString);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.AwemePayIPCProvider
    public void checkLynxNotExistAndGetContainerId(int i, String str, String str2, Integer num, String str3, @Callback IpcBaseCallback<String> ipcBaseCallback) throws InterruptedException {
        LynxPayModalOnMainActivity.c.LIZ(i, str, str2, num.intValue(), str3, ipcBaseCallback);
    }
}
